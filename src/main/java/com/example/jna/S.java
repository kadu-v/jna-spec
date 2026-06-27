package com.example.jna;

import com.sun.jna.Structure;
import com.sun.jna.Structure.FieldOrder;

@FieldOrder({ "a", "b" })
public final class S extends Structure implements Structure.ByValue {
    public int a;
    public boolean b;

    public S(int a, boolean b) {
        this.a = a;
        this.b = b;
    }
}
