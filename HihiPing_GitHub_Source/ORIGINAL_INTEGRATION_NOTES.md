# HihiPing source + Hi.zip resource bundle

## Included
- `java_src/`: original HihiPing Java source, copied without modifying existing classes.
- `assets/Hi_resource_pack/`: all files from `Hi.zip`, preserved with their original relative paths, including `AndroidManifest.xml`, `resources.arsc`, and all `res/*` entries.

## Important compatibility note
The resource bundle is not a normal Android `res/` source tree. Its resource files use obfuscated directory names such as `res/aa`, `res/ac`, `res/ad`, etc., and its `resources.arsc` refers to those obfuscated paths. Android's resource compiler expects valid resource-type directories (such as `drawable`, `layout`, `values`, `mipmap`, and `xml`). Simply copying these files into the source `res/` directory will not compile and can break resource IDs or cause runtime crashes.

The bundle is therefore preserved under `assets/Hi_resource_pack/` rather than falsely presented as compiled/integrated Android resources. This keeps every original resource available for the next decoding/mapping step while leaving the existing Java source unchanged.

## Required next step for a runnable UI integration
Decode/reconstruct the resource table and map each obfuscated file path and resource ID to valid Android resource names, then update the Java `R` references and app manifest/build configuration. This archive alone does not claim that the Hi.zip UI is already active in the app.
