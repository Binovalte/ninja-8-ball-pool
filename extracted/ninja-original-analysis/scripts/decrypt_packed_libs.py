#!/usr/bin/env python3
"""Recover the three additive-11-byte-obfuscated ARM64 libraries in the APK.

Observation from the original files:
  - They are not ELF files and have byte entropy around 7.4.
  - The same 11-byte ciphertext pattern appears repeatedly beginning at file
    offset 461 in each file. This is consistent with a repeating additive
    keystream over long zero-filled ELF regions (for example, padding).
  - Treating the 11-byte pattern as the keystream and subtracting it from the
    ciphertext recovers a valid ELF64 AArch64 shared object with a coherent
    ELF header, section table, dynamic table, and code.

The keystream phase relative to offset 0 is the rotation shown below, which is
equivalent to base_key[(i - 461) % 11] where the 461-offset keystream is
d0 88 9a 86 ec 66 dc 64 70 f2 ce.

This script is read-only with respect to the APK and source library files.
"""
from __future__ import annotations

import argparse
import hashlib
from pathlib import Path

# Eleven-byte additive keystream at file offset 0 (period 11).
KEYSTREAM_AT_ZERO = bytes.fromhex("88 9a 86 ec 66 dc 64 70 f2 ce d0")
NAMES = ("libTDataMaster.so", "libhelpshiftlistener.so", "libst-engine.so")


def decrypt(data: bytes) -> bytes:
    n = len(KEYSTREAM_AT_ZERO)
    return bytes((b - KEYSTREAM_AT_ZERO[i % n]) & 0xFF for i, b in enumerate(data))


def encrypt(plain: bytes) -> bytes:
    n = len(KEYSTREAM_AT_ZERO)
    return bytes((b + KEYSTREAM_AT_ZERO[i % n]) & 0xFF for i, b in enumerate(plain))


def sha256(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def main() -> None:
    ap = argparse.ArgumentParser()
    ap.add_argument("input_dir", type=Path, help="directory containing the three .so files from the APK")
    ap.add_argument("output_dir", type=Path, help="directory to write decrypted ELF files")
    args = ap.parse_args()
    args.output_dir.mkdir(parents=True, exist_ok=True)
    for name in NAMES:
        src = args.input_dir / name
        blob = src.read_bytes()
        plain = decrypt(blob)
        if plain[:4] != b"\x7fELF":
            raise SystemExit(f"decryption did not yield ELF for {name}")
        if encrypt(plain) != blob:
            raise SystemExit(f"round-trip failed for {name}")
        dst = args.output_dir / name
        dst.write_bytes(plain)
        print(f"{name}: encrypted_sha256={sha256(blob)} decrypted_sha256={sha256(plain)} bytes={len(plain)}")


if __name__ == "__main__":
    main()
