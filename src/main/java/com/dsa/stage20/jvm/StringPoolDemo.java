package com.dsa.stage20.jvm;

public final class StringPoolDemo {

    private StringPoolDemo() {
    }

    public static boolean literalsShareReference() {
        String first = "java";
        String second = "java";
        return first == second;
    }

    public static boolean newStringCreatesSeparateObject() {
        String literal = "java";
        String constructed = new String("java");
        return literal != constructed;
    }

    public static boolean internReturnsPooledReference() {
        String constructed = new String("java");
        return constructed.intern() == "java";
    }

    public static boolean internIsIdempotent() {
        String constructed = new String(new char[] {'j', 'a', 'v', 'a'});
        return constructed.intern() == constructed.intern();
    }

    public static boolean dynamicStringMatchesLiteralOnlyByContent() {
        String dynamic = new String(new char[] {'j', 'a', 'v', 'a'});
        return dynamic.equals("java") && dynamic != "java";
    }
}
