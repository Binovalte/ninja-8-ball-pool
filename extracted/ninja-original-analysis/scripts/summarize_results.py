#!/usr/bin/env python3
"""Summarize native library artifacts and Ghidra decompilation coverage."""
from __future__ import annotations
import csv
import hashlib
import subprocess
from pathlib import Path

BASE = Path('/root/ninja-original-analysis')
APKLIBS = BASE / 'apk_contents/lib/arm64-v8a'
DEC = BASE / 'native/decrypted'
GHIDRA = BASE / 'native/ghidra'
REPORTS = BASE / 'native/reports'

LIBS = [
    ('libTDataMaster', DEC / 'libTDataMaster.so', APKLIBS / 'libTDataMaster.so'),
    ('libhelpshiftlistener', DEC / 'libhelpshiftlistener.so', APKLIBS / 'libhelpshiftlistener.so'),
    ('libst-engine', DEC / 'libst-engine.so', APKLIBS / 'libst-engine.so'),
    ('libnative-lib', APKLIBS / 'libnative-lib.so', None),
    ('libninja', APKLIBS / 'libninja.so', None),
    ('libglide-webp', APKLIBS / 'libglide-webp.so', None),
]

def sha256(p: Path) -> str:
    h = hashlib.sha256()
    with p.open('rb') as f:
        for chunk in iter(lambda: f.read(1024 * 1024), b''):
            h.update(chunk)
    return h.hexdigest()

def cmd_out(args):
    try:
        return subprocess.check_output(args, text=True, stderr=subprocess.DEVNULL)
    except Exception:
        return ''

rows = []
for name, path, stored in LIBS:
    row = {
        'library': name,
        'analysis_file': str(path.relative_to(BASE)),
        'size': path.stat().st_size,
        'sha256': sha256(path),
        'stored_size': stored.stat().st_size if stored and stored.exists() else '',
        'stored_sha256': sha256(stored) if stored and stored.exists() else '',
        'needed': ';'.join(sorted({
            line.split('[')[1].split(']')[0]
            for line in cmd_out(['readelf', '-d', str(path)]).splitlines()
            if '(NEEDED)' in line and '[' in line
        })),
        'jni_exports': 0,
        'java_export_names': '',
        'defined_dynamic_symbols': 0,
        'strings_unique': 0,
        'ghidra_functions': '',
        'ghidra_decompiled_ok': '',
        'ghidra_decompile_failed': '',
        'ghidra_decompiled_bytes': '',
    }
    exp_file = REPORTS / f'{name}.jni_exports.txt'
    if exp_file.exists():
        lines = [l for l in exp_file.read_text().splitlines() if l.strip()]
        # Count lines that have a defined symbol record; names in last field.
        names = [l.split()[-1] for l in lines]
        row['java_export_names'] = ';'.join(names)
        row['jni_exports'] = sum(1 for n in names if n.startswith('Java_') or n == 'JNI_OnLoad')
    ds = REPORTS / f'{name}.defined_dynsymbols.txt'
    if ds.exists():
        row['defined_dynamic_symbols'] = sum(1 for l in ds.read_text().splitlines() if l.strip())
    st = REPORTS / f'{name}.strings.txt'
    if st.exists():
        row['strings_unique'] = sum(1 for l in st.read_text().splitlines() if l.strip())
    gdir = GHIDRA / name
    ft = gdir / 'functions.tsv'
    if ft.exists():
        with ft.open() as f:
            n = sum(1 for _ in csv.DictReader(f, delimiter='\t'))
        row['ghidra_functions'] = n
    meta = gdir / 'decompilation_metadata.tsv'
    if meta.exists():
        with meta.open() as f:
            recs = list(csv.DictReader(f, delimiter='\t'))
        ok = sum(1 for r in recs if r['status'] == 'ok')
        row['ghidra_decompiled_ok'] = ok
        row['ghidra_decompile_failed'] = len(recs) - ok
    cfile = gdir / 'decompiled.c'
    if cfile.exists():
        row['ghidra_decompiled_bytes'] = cfile.stat().st_size
    rows.append(row)

out = REPORTS / 'summary.tsv'
with out.open('w', newline='') as f:
    w = csv.DictWriter(f, fieldnames=list(rows[0].keys()), delimiter='\t')
    w.writeheader()
    w.writerows(rows)

print(f'wrote {out}')
for r in rows:
    print('\t'.join(str(r[k]) for k in ['library','needed','jni_exports','defined_dynamic_symbols','ghidra_functions','ghidra_decompiled_ok','ghidra_decompile_failed','ghidra_decompiled_bytes']))
