#!/usr/bin/env bash
# Generate static metadata/symbol/string reports for all six ARM64 libraries.
set -u
BASE=/root/ninja-original-analysis
REP=$BASE/native/reports
mkdir -p "$REP"
APKLIBS=$BASE/apk_contents/lib/arm64-v8a
DEC=$BASE/native/decrypted

describe_one() {
  local name="$1" file="$2" original="$3"
  local prefix="$REP/$name"
  {
    echo "name: $name"
    echo "analysis_file: $file"
    if [ -n "$original" ]; then echo "stored_apk_file: $original"; fi
    echo "analysis_file_size: $(stat -c %s "$file")"
    echo "analysis_file_sha256: $(sha256sum "$file" | awk '{print $1}')"
    if [ -n "$original" ]; then
      echo "stored_apk_size: $(stat -c %s "$original")"
      echo "stored_apk_sha256: $(sha256sum "$original" | awk '{print $1}')"
      echo "stored_apk_file_type: $(file -b "$original")"
    fi
    echo "analysis_file_type: $(file -b "$file")"
    echo
    echo "## readelf -h"
    readelf -h "$file" 2>&1
    echo
    echo "## readelf -d (NEEDED/SONAME/BIND_NOW/FLAGS)"
    readelf -d "$file" 2>&1 | grep -E 'NEEDED|SONAME|FLAGS|BIND_NOW|RELRO' || true
    echo
    echo "## readelf -S (sections)"
    readelf -SW "$file" 2>&1
    echo
    echo "## readelf -Ws (defined exported dynamic symbols)"
    readelf -Ws "$file" 2>&1
  } > "$prefix.elf.txt"

  nm -D --defined-only "$file" 2>/dev/null | sort -k3 > "$prefix.defined_dynsymbols.txt" || true
  nm -D --defined-only "$file" 2>/dev/null | grep -E ' (Java_|JNI_OnLoad|RegisterNatives$)' | sort -k3 > "$prefix.jni_exports.txt" || true
  strings -n 6 "$file" | sort -u > "$prefix.strings.txt"
  grep -Ei 'http|https|api\.|\.com|\.net|token|key|encrypt|decrypt|sign|native|engine|root|frida|magisk|emulat|hook|debug|proxy|xposed|ssl|pin|/proc/|/data/|/system/|checker|security|device|install|package|vm|qemu|genymotion|bluestacks|vbox' "$prefix.strings.txt" \
    | grep -Ev '^_Z|NSt6__ndk1|^[A-Za-z0-9_]+\.(cpp|cc|c|h|hpp)$' > "$prefix.interesting_strings.txt" || true
}

describe_one libTDataMaster "$DEC/libTDataMaster.so" "$APKLIBS/libTDataMaster.so"
describe_one libhelpshiftlistener "$DEC/libhelpshiftlistener.so" "$APKLIBS/libhelpshiftlistener.so"
describe_one libst-engine "$DEC/libst-engine.so" "$APKLIBS/libst-engine.so"
describe_one libnative-lib "$APKLIBS/libnative-lib.so" ""
describe_one libninja "$APKLIBS/libninja.so" ""
describe_one libglide-webp "$APKLIBS/libglide-webp.so" ""

echo "NATIVE_STATIC_REPORTS_DONE"
wc -l "$REP"/*.txt | tail -30
