# Native Library Findings

The APK contains six `arm64-v8a` ELF shared objects. Static ELF reports, string/symbol inventories, Ghidra function inventories, and Ghidra decompiler pseudocode are stored alongside this file under `native/`.

## Coverage Summary

| Library | Analyzed artifact | SHA-256 | JNI exports | Ghidra functions (decompiled) | Notes |
|---|---|---|---|---:|---|
| `libTDataMaster.so` | `native/decrypted/libTDataMaster.so` | `3709af22129bf3768256d18a57a5ee48f3f66a693ec9c0525304704e5abca7b3` | 0 | 2,398 (1,762) | Stored packed; decoded for analysis |
| `libhelpshiftlistener.so` | `native/decrypted/libhelpshiftlistener.so` | `cc99f140c7182b93f6b3c7dc5b7d6e03b069aab722db40decd56cd090fe452e3` | 0 | 2,176 (1,614) | Stored packed; decoded for analysis |
| `libst-engine.so` | `native/decrypted/libst-engine.so` | `c3070b84798f796b3478a4ebba79e2ef1e33b650fd7d32eb28ebec9b171f1e27` | 0 | 2,397 (1,759) | Stored packed; decoded for analysis |
| `libnative-lib.so` | `apk_contents/lib/arm64-v8a/libnative-lib.so` | `422e55b13df252d7f47058b85f67857d8a156eea2541e86f7fbc1746e052e185` | 15 | 3,762 (2,666) | Main JNI/engine library; libsodium-style crypto exports |
| `libninja.so` | `apk_contents/lib/arm64-v8a/libninja.so` | `da8d17d89f41322e942a89c512024c09e37ff532c77c59ec3675507fdd69a862` | 1 | 498 (359) | Hidden-API / NativeCore support strings |
| `libglide-webp.so` | `apk_contents/lib/arm64-v8a/libglide-webp.so` | `e9fe0a985ee336a8d67e65841d95e7cba4a4f8202fefdad18d881ba46213ccbe` | 1 | 636 (395) | Glide WebP integration |

- Ghidra 12.2 decompiled all selected non-thunk functions with **0 failures**.
- `functions.tsv` lists every function, including thunks; `decompilation_metadata.tsv` records per-function decompilation status.
- `decompiled.c` contains the combined Ghidra decompiler output for each library.
- Ghidra addresses use image base `0x100000`; ELF file offsets are generally `Ghidra address - 0x100000` for these objects.

## Packed Libraries

The stored `libTDataMaster.so`, `libhelpshiftlistener.so`, and `libst-engine.so` are not directly loadable ELF files. They use a repeating 11-byte additive cipher:

```text
plain[i] = (cipher[i] - key[(i - 461) % 11]) & 0xff
key = d0 88 9a 86 ec 66 dc 64 70 f2 ce
```

The decoder is `scripts/decrypt_packed_libs.py`; round-trip encoding was verified. Decrypted ELFs are written only to `native/decrypted/`; the stored files in `apk_contents/lib/arm64-v8a/` remain untouched.

| Library | Stored SHA-256 (encoded) | Decrypted SHA-256 |
|---|---|---|
| `libTDataMaster.so` | `81f895cdefdc9d7384782dd22d82ae41bb30e4fffd37cbd626f16380d917a72a` | `3709af22129bf3768256d18a57a5ee48f3f66a693ec9c0525304704e5abca7b3` |
| `libhelpshiftlistener.so` | `2636b4afd4fdeb71c15f013ba5fa2bb3a32a43735c3959b63d47fc83cc2e8a80` | `cc99f140c7182b93f6b3c7dc5b7d6e03b069aab722db40decd56cd090fe452e3` |
| `libst-engine.so` | `02a221d0d0974309bcbe26100f2daa587b46012f4a25baa01a1d0e3c1dbd0c27` | `c3070b84798f796b3478a4ebba79e2ef1e33b650fd7d32eb28ebec9b171f1e27` |

## Notable Static Findings

### `libnative-lib.so`

- Exports `JNI_OnLoad` and 14 `Java_*` JNI entry points:
  - `Java_com_app_framework_core_NativeCore_*`: `startEngine`, `startEnginePrefetch`, `isEngineCached`, `engineStatus`
  - `Java_com_ninja_engine_MainActivity_*`: `getURL`, `getApplicationInfo`, `generateTokenKey`
  - `Java_com_ninja_engine_encryption_EncryptorInstance_*`: `TextDecryptor`, `addExternalProtectedSurface`, `decryptOpenSSL256bit`, `getProtectedData`, `get_1XxX_1data`, `get_1XxX_1converter_1data`
  - `Java_com_ninja_engine_services_DisplayScreenLayout_setRecorderWindowLayoutParams`
- `JNI_OnLoad` is large (14,856 bytes) and references library names (`libst-engine.so`, `libTDataMaster.so`, `libhelpshiftlistener.so`, `libninja.so`, `libglide-webp.so`), APK/zip and certificate metadata (`DigestAlgorithms`, `signerInfos`, `certificates-[optional]`, `with zip entry file`, `JOKER`), and `/proc/self/cmdline` / `/proc/self/maps`. It contains failure paths that call `exit(0)`, consistent with anti-tamper/integrity checks.
- `generateTokenKey` constructs a 32-character string from the 67-character alphabet `ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%`.
- `getProtectedData` returns the literal value `egsfgsdgfh==`.
- Native strings expose API-looking paths and literals including `http://api.sultandx.com:8880`, `/v1/nonce`, `/v1/offsets`, `/v1/autoplay`, `/v1/session`, `/v1/snooker`, `/v1/engine`, `_ninja/v1/session-key`, `/code_cache/engine`, `/data/media`, `com.ninja.engine`, and `/proc/self/task/%s/comm`.
- Static dynamic exports include a large libsodium-compatible surface (`sodium_init`, `crypto_*`, `crypto_sign_*`, `crypto_aead_*`, etc.).

### `libninja.so`

- Only dynamic JNI export is `JNI_OnLoad`, which calls internal routines `FUN_001154f8` and `FUN_00116ee8`.
- Strings include `art::VMRuntime::setHiddenApiExemptions`, `com/app/framework/core/NativeCore`, `addIORule`, `disableHiddenApi`, `disableResourceLoading`, `enableIO`, and `hideXposed`. These indicate the library participates in NativeCore native-method setup and hidden-API/Xposed-related handling.

### Packed libraries (`libTDataMaster`, `libhelpshiftlistener`, `libst-engine`)

- All three expose C++ `onLoad` and Vigenere helpers (`encrypt_vigenere`/`decrypt_vigenere`, `encrypt`/`decrypt`).
- `libTDataMaster.so` has an `onLoad` wrapper that invokes `checker_io_hooking_apk()` and `checker_emulater()`. The checks parse `/proc/self/cmdline` and `/proc/self/maps`; helper functions include `get_apk_source_path` and `get_native_libraries_path`.
- `libhelpshiftlistener.so` starts `listener_thread` via `pthread_create` from `onLoad`; the thread reads `/proc/self/cmdline` and inspects filesystem entries.
- `libst-engine.so` starts `st_engine_thread` (11,752-byte function) via `pthread_create` from `onLoad`; it also reads `/proc/self/cmdline` and `/proc/self/maps`.
- These libraries are heavily C++-template/obfuscation-heavy and share code patterns. They have **0** dynamic `Java_*`/`JNI_OnLoad` exports, so interaction with Java is indirect or through the engine libraries.

### `libglide-webp.so`

- Third-party Glide WebP decoder.
- `JNI_OnLoad` references `com/bumptech/glide/integration/webp/WebpBitmapFactory`, `createBitmap`, `(IILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;`, and `setOutDimensions`.

## Native Coverage Limits

- Ghidra pseudocode is a reconstruction, not original C/C++ source; auto-generated names such as `FUN_001...` and incomplete types should be treated as analysis aids.
- Inline runtime string construction, indirect calls, and JNI dispatch obscure some higher-level control flow. Static strings and function boundaries are preserved in the reports.
- No dynamic execution or runtime unpacking was performed, so runtime-only strings or behavior may remain hidden.
