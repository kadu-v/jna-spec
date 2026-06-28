# JNA Java-C FFI Sample

This project demonstrates calling C functions from Java with JNA.

## Requirements

- JDK 17 or newer
- Gradle, or a local Gradle wrapper if one is later added
- `make` and `cc` available on `PATH`
- macOS or Linux

You can also run everything in the included Dev Container. The container installs JDK 17, Gradle, and a C compiler.

## Run

```sh
gradle run
```

The default native build mode uses C99:

```sh
gradle run -PnativeMode=c99
```

To compile the C source as C89 without C99 `stdbool.h`, use the C89 mode:

```sh
gradle run -PnativeMode=c89
```

You can also build only the native library with Make:

```sh
make c99
make c89
```

## Boolean struct fields

This sample intentionally shows a tricky JNA case: C `bool` fields inside structs do not always match Java `boolean` fields.

In C99 mode, `bool` comes from `stdbool.h` and is backed by C's `_Bool`. In many ABIs that field is 1 byte. JNA's default struct mapping for Java `boolean`, however, may not match that native layout the way you expect when the value is embedded in a struct. As a result, a struct like this can produce surprising values:

```c
struct T {
    bool b1;
    bool b2;
};
```

For example, calling `T(true, false)` from Java may be printed by C as:

```text
g() called with struct T: b1=true, b2=true
```

This is a layout issue. A more robust JNA mapping for C `bool` struct fields is to use explicit 1-byte fields on the Java side, such as `byte`, and convert Java booleans manually.

The C89 build mode avoids `stdbool.h` by defining `bool` in this project, but the Java/JNA struct-field mapping problem is still something to be aware of whenever native boolean fields are part of a struct.

## Run in Dev Container

Open this repository in a Dev Container, or build and run the container manually:

```sh
docker build -t jna-spec .devcontainer
docker run --rm -v "$PWD:/workspaces/jna-spec" -w /workspaces/jna-spec jna-spec gradle run
```

The `compileNative` Gradle task calls `make` to build `native/sample.c` into `build/native`, then the Java application loads it through JNA.

Expected output:

```text
Calling S(42, true)
f() called with struct S: a=42, b=true
Calling S(100, false)
f() called with struct S: a=100, b=false
Calling T(true, false)
g() called with struct T: b1=true, b2=true
Calling T(false, true)
g() called with struct T: b1=false, b2=false
```
