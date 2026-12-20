# Ninja Engine APK — Static Recovery & Analysis

This directory contains the combined static extraction, decompilation, and native analysis of `/root/ninja.apk`.

> **Original artifact status:** `/root/ninja.apk` was not modified. Final SHA-256 recheck matches the initial value.

## Original Artifact

| Field | Value |
|---|---|
| Path | `/root/ninja.apk` |
| Size | 14,038,148 bytes |
| SHA-256 | `1fc77a4f9cb54c4293655f08013f59c72a91097342b97783dac27703e5808065` |
| Package | `com.ninja.engine` |
| Version | `2.1.0` (versionCode `2`) |
| minSdk / targetSdk | 21 / 34 |
| Compile SDK | 35 |
| Native ABI present | `arm64-v8a` only |

The decoded manifest contains **60** `uses-permission`, **157** `activity`, **102** `service`, **2** `receiver`, and **54** `provider` entries. The application class is `com.ninja.engine.app.App`.

## Tooling

| Tool | Version / use |
|---|---|
| REA | `open_binary` / `extract_artifact` / evidence export / `close_binary` |
| APKTool | 3.0.3-dirty — manifest, resources, smali, assets, originals |
| JADX | 1.5.7 — Java decompilation (`-r --show-bad-code -j 4`), plus single-class simple fallback |
| Ghidra | 12.2 — analysis and decompiler export for all six ARM64 ELF libraries |
| Java | OpenJDK 25.0.5.1 |
| Python | 3.12.3 |
| GNU readelf | 2.42 |
| Host | Linux 6.17.0-PRoot-Distro, `aarch64` |

Environment details are recorded in `logs/environment.txt`.

## Directory Layout

| Path | Contents |
|---|---|
| `apk_contents/` | Raw APK extraction from REA: 1,014 regular files, including `classes.dex`, `classes2.dex`, manifest, resources, assets, plaintext originals, and the six stored native libraries |
| `apktool-decoded/` | Full APKTool decode: 13,237 files total, including decoded `AndroidManifest.xml`, `res/`, 12,007 `.smali` files, 22 assets, originals, and 104 `unknown/` files (including 41 plaintext Java/Kotlin files) |
| `apktool/build/apk/` | Pre-existing partial APKTool workspace, preserved untouched |
| `jadx/sources/` | JADX decompiled Java sources: 5,710 `.java` files |
| `jadx/simple_fallback/` | Simple-mode fallback for the 36 classes that hit JADX errors |
| `jadx/error_classes.txt` | Classes that encountered errors in the primary JADX run |
| `jadx/simple_fallback_results.txt` | Per-class fallback exit codes and output paths |
| `native/decrypted/` | Decrypted ELF copies of the three packed libraries |
| `native/reports/` | Per-library ELF, symbol, JNI export, string, and Ghidra summary reports |
| `native/ghidra/<library>/` | `functions.tsv`, `decompilation_metadata.tsv`, and `decompiled.c` for each library |
| `rea/evidence_bundle.json` | Exported REA evidence bundle (2,699,312 bytes, 5 records, 0 unknowns) |
| `scripts/` | Reproducible decryption, Ghidra export, report generation, and summary scripts |
| `logs/` | APKTool, JADX, and environment logs |

## APK Contents and Source Recovery

### DEX / Smali / Java

- `classes.dex`: 7,896,092 bytes
- `classes2.dex`: 2,330,964 bytes
- APKTool produced 12,007 `.smali` files across `smali/` and `smali_classes2/`, providing authoritative bytecode where source decompilation is incomplete.
- Primary JADX output contains 5,710 Java files. The run logged 115 errors; 36 classes contain JADX error markers (84 embedded `JADX ERROR` occurrences and 84 `Method not decompiled` occurrences).
- A per-class JADX simple-mode fallback was generated for all 36 affected classes (18 returned `rc=0`, 18 returned `rc=3`). The fallback still contains 14 files / 25 embedded error markers and 2 files / 3 `Method not decompiled` markers, but recovers additional method bodies.
- Because JADX was run with `--no-res`, Java resource extraction was left to APKTool; all decoded resources are under `apktool-decoded/res/`.

### Plaintext Files Preserved in the APK

The APK stores 41 plaintext Java/Kotlin source files, primarily under `com/downloader/` and `com/loopeer/shadow/`. They are present in:

- `apk_contents/com/...`
- `apktool-decoded/unknown/com/...`

The APK also contains Kotlin built-in metadata under `apk_contents/kotlin/`.

### Manifest, Resources, and Assets

- Decoded manifest: `apktool-decoded/AndroidManifest.xml`
- Raw manifest: `apk_contents/AndroidManifest.xml`
- Decoded resources: `apktool-decoded/res/` (1,092 files)
- Raw resources: `apk_contents/res/`
- Assets: 22 files including `junit.jar`, `empty.jar`, baseline profiles, and UI images under `apktool-decoded/assets/` and `apk_contents/assets/`

### REA Evidence

REA extracted the APK into `apk_contents/` and exported:

- Evidence IDs:
  - `ev_42f425483b5494fa6a46f64026e537cfa42753260606ba81446d160a15146013`
  - `ev_1a1e61072e554cf37b0f2869fc692d297686ace189bc725d6ae58fc57499e647`
- Bundle: `rea/evidence_bundle.json` (2,699,312 bytes, 5 records, 0 unknowns)
- The REA binary session was closed cleanly with `close_binary`.

## Native Library Recovery

All six bundled libraries are `arm64-v8a` ELF shared objects. Three were stored packed and were decoded for analysis; the stored bytes under `apk_contents/lib/arm64-v8a/` were not replaced.

| Library | Stored state | Decrypted / analysis SHA-256 | JNI exports | Ghidra functions (decompiled) |
|---|---|---|---:|---:|
| `libTDataMaster.so` | packed | `3709af22129bf3768256d18a57a5ee48f3f66a693ec9c0525304704e5abca7b3` | 0 | 2,398 (1,762) |
| `libhelpshiftlistener.so` | packed | `cc99f140c7182b93f6b3c7dc5b7d6e03b069aab722db40decd56cd090fe452e3` | 0 | 2,176 (1,614) |
| `libst-engine.so` | packed | `c3070b84798f796b3478a4ebba79e2ef1e33b650fd7d32eb28ebec9b171f1e27` | 0 | 2,397 (1,759) |
| `libnative-lib.so` | plaintext ELF | `422e55b13df252d7f47058b85f67857d8a156eea2541e86f7fbc1746e052e185` | 15 | 3,762 (2,666) |
| `libninja.so` | plaintext ELF | `da8d17d89f41322e942a89c512024c09e37ff532c77c59ec3675507fdd69a862` | 1 | 498 (359) |
| `libglide-webp.so` | plaintext ELF | `e9fe0a985ee336a8d67e65841d95e7cba4a4f8202fefdad18d881ba46213ccbe` | 1 | 636 (395) |

- Ghidra decompiled all selected non-thunk functions with **0 failures** (8,555 functions decompiled in total).
- Each library has `functions.tsv`, `decompilation_metadata.tsv`, and `decompiled.c` under `native/ghidra/<library>/`.
- Any function with a thunk record is a small stub, not an omitted non-trivial function.
- Detailed findings and per-library notes are in `native/reports/native_findings.md`; machine-readable summary is `native/reports/summary.tsv`.

### Packing / Decryption

The three packed libraries use an 11-byte repeating additive cipher, recovered from zero regions and verified by round-trip encoding:

```text
plain[i] = (cipher[i] - key[(i - 461) % 11]) & 0xff
key = d0 88 9a 86 ec 66 dc 64 70 f2 ce
```

Script: `scripts/decrypt_packed_libs.py`.

| Library | Stored SHA-256 |
|---|---|
| `libTDataMaster.so` | `81f895cdefdc9d7384782dd22d82ae41bb30e4fffd37cbd626f16380d917a72a` |
| `libhelpshiftlistener.so` | `2636b4afd4fdeb71c15f013ba5fa2bb3a32a43735c3959b63d47fc83cc2e8a80` |
| `libst-engine.so` | `02a221d0d0974309bcbe26100f2daa587b46012f4a25baa01a1d0e3c1dbd0c27` |

### Native Coverage Limits

- Native output is Ghidra decompiler pseudocode, not original C/C++ source; function names such as `FUN_001...` and reconstructed types are approximate.
- Inline string construction and indirect calls remain only partially resolved.
- No runtime execution, dynamic unpacking, or device instrumentation was performed.

## Reproducibility

Key scripts:

```bash
python3 scripts/decrypt_packed_libs.py       # verify decoding and write native/decrypted/
bash scripts/make_native_reports.sh          # regenerate ELF/JNI/string reports
python3 scripts/summarize_results.py         # regenerate native/reports/summary.tsv
```

Ghidra helpers:

- `scripts/DisableSlowAnalyzers.java` — pre-analysis script used to skip slow nonessential analyzers during inventory.
- `scripts/ExportGhidraDecompilation.java` — exports `functions.tsv`, `decompilation_metadata.tsv`, and `decompiled.c`.

Example Ghidra invocation used for decompilation:

```bash
/root/ghidra/support/analyzeHeadless \
  /tmp/opencode/ghidra-projects/<library> proj \
  -process <library>.so \
  -scriptPath /root/ninja-original-analysis/scripts \
  -postScript ExportGhidraDecompilation.java \
  /root/ninja-original-analysis/native/ghidra/<library> all
```

The retained Ghidra projects are under `/tmp/opencode/ghidra-projects/` and are not part of this analysis directory.

## Integrity

- `checksums.sha256` contains SHA-256 hashes for all files under `/root/ninja-original-analysis/` except itself.
- Verify the original APK at any time with:

```bash
sha256sum /root/ninja.apk
# expected: 1fc77a4f9cb54c4293655f08013f59c72a91097342b97783dac27703e5808065
```
