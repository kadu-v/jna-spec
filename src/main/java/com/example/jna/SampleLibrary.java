package com.example.jna;

import com.sun.jna.Library;
import com.sun.jna.Native;

public interface SampleLibrary extends Library {
    SampleLibrary INSTANCE = Native.load("sample", SampleLibrary.class);

    void f(S s);

    void g(T t);
}
