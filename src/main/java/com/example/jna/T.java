package com.example.jna;

import com.sun.jna.Structure;
import com.sun.jna.Structure.FieldOrder;

@FieldOrder({ "b1", "b2" })
public final class T extends Structure implements Structure.ByValue {
    public boolean b1;
    public boolean b2;

    public T(boolean b1, boolean b2) {
        this.b1 = b1;
        this.b2 = b2;
    }
}
