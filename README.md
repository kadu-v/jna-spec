# JNA Java-C FFI Sample

This project demonstrates calling C functions from Java with JNA.

## Requirements

- JDK 17 or newer
- Gradle, or a local Gradle wrapper if one is later added
- `cc` available on `PATH`
- macOS or Linux

You can also run everything in the included Dev Container. The container installs JDK 17, Gradle, and a C compiler.

## Run

```sh
gradle run
```

## Run in Dev Container

Open this repository in a Dev Container, or build and run the container manually:

```sh
docker build -t jna-spec .devcontainer
docker run --rm -v "$PWD:/workspaces/jna-spec" -w /workspaces/jna-spec jna-spec gradle run
```

The `compileNative` Gradle task builds `native/sample.c` into `build/native`, then the Java application loads it through JNA.

Expected output:

```text
Calling f() from native library with struct S...
f() called with struct S: a=42, b=true
```
