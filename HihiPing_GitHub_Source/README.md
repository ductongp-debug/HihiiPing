# HihiPing combined source + decoded resource pack

This archive combines the supplied `Hihi java.zip` and `Hi_decoded_partial.zip` in one directory tree.

## Contents
- `app/src/main/java/`: 804 decompiled Java files from the supplied Java archive.
- `app/src/main/assets/Hi_resource_pack/`: decoded partial resource pack, preserving original obfuscated resource paths and `resources.arsc`.
- `DECODED_AndroidManifest.xml`: decoded manifest retained for inspection only; it is not yet validated as the active app manifest.

## Build status: NOT READY
This is a preservation/integration bundle, not a verified Android Gradle project. The supplied Java files are decompiler output and contain non-Java pseudo instructions (for example `v0 = ...`, `result = ...`, and decompiler comments embedded in expressions). The archive also has no Gradle wrapper, Gradle build files, active source manifest, or native `.so` libraries. The resource table is still binary and the resource paths remain obfuscated. A normal GitHub Actions Android build will fail until these are reconstructed from the original working APK or valid original source.

Do not treat the decoded manifest as a drop-in manifest: resource IDs and resource names have not been reconciled.
