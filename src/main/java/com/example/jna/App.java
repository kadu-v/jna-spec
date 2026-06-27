package com.example.jna;

public final class App {
    private App() {
    }

    public static void main(String[] args) {
        SampleLibrary lib = SampleLibrary.INSTANCE;

        // Ok
        printCall("Calling S(42, true)");
        S s = new S(42, true);
        lib.f(s);
        printCall("");

        printCall("Calling S(100, false)");
        S s2 = new S(100, false);
        lib.f(s2);
        printCall("");

        // Bad
        printCall("Calling T(true, false)");
        T t = new T(true, false);
        lib.g(t);
        printCall("");

        printCall("Calling T(false, true)");
        T t2 = new T(false, true);
        lib.g(t2);
        printCall("");
    }

    private static void printCall(String message) {
        System.out.println(message);
        System.out.flush();
    }
}
