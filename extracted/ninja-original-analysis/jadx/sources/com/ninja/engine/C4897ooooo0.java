package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.ooooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4897ooooo0 {

    /* JADX INFO: renamed from: com.ninja.engine.ooooo0$OooO00o */
    @InterfaceC5048qt(version = "1.4")
    public static class OooO00o {
    }

    public static void OooO(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) OooOoOO(new IllegalStateException(str)));
        }
    }

    @InterfaceC5048qt(version = "1.1")
    public static boolean OooO00o(double d, Double d2) {
        return d2 != null && d == d2.doubleValue();
    }

    @InterfaceC5048qt(version = "1.1")
    public static boolean OooO0O0(float f, Float f2) {
        return f2 != null && f == f2.floatValue();
    }

    @InterfaceC5048qt(version = "1.1")
    public static boolean OooO0OO(Double d, double d2) {
        return d != null && d.doubleValue() == d2;
    }

    @InterfaceC5048qt(version = "1.1")
    public static boolean OooO0Oo(Double d, Double d2) {
        if (d == null) {
            if (d2 != null) {
                return false;
            }
        } else if (d2 == null || d.doubleValue() != d2.doubleValue()) {
            return false;
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.1")
    public static boolean OooO0o(Float f, Float f2) {
        if (f == null) {
            if (f2 != null) {
                return false;
            }
        } else if (f2 == null || f.floatValue() != f2.floatValue()) {
            return false;
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.1")
    public static boolean OooO0o0(Float f, float f2) {
        return f != null && f.floatValue() == f2;
    }

    public static boolean OooO0oO(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static void OooO0oo(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) OooOoOO(new IllegalStateException(str + " must not be null")));
    }

    public static void OooOO0(Object obj, String str, String str2) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) OooOoOO(new IllegalStateException("Field specified as non-null is null: " + str + "." + str2)));
    }

    public static void OooOO0O(String str) throws ClassNotFoundException {
        String strReplace = str.replace('/', '.');
        try {
            Class.forName(strReplace);
        } catch (ClassNotFoundException e) {
            throw ((ClassNotFoundException) OooOoOO(new ClassNotFoundException("Class " + strReplace + " is not found. Please update the Kotlin runtime to the latest version", e)));
        }
    }

    public static void OooOO0o(String str, String str2) throws ClassNotFoundException {
        String strReplace = str.replace('/', '.');
        try {
            Class.forName(strReplace);
        } catch (ClassNotFoundException e) {
            throw ((ClassNotFoundException) OooOoOO(new ClassNotFoundException("Class " + strReplace + " is not found: this code requires the Kotlin runtime of version at least " + str2, e)));
        }
    }

    public static void OooOOO(Object obj, String str) {
        if (obj == null) {
            Oooo0OO(str);
        }
    }

    public static void OooOOO0(Object obj) {
        if (obj == null) {
            Oooo0O0();
        }
    }

    public static void OooOOOO(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) OooOoOO(new NullPointerException(str + " must not be null")));
    }

    public static void OooOOOo(Object obj, String str) {
        if (obj == null) {
            Oooo0oo(str);
        }
    }

    public static void OooOOo(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) OooOoOO(new IllegalStateException(str)));
        }
    }

    public static void OooOOo0(Object obj, String str) {
        if (obj == null) {
            Oooo0oO(str);
        }
    }

    public static void OooOOoo(Object obj, String str, String str2) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) OooOoOO(new IllegalStateException("Method specified as non-null returned null: " + str + "." + str2)));
    }

    public static void OooOo(String str) {
        OoooO00(str);
    }

    public static int OooOo0(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static int OooOo00(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static String OooOo0O(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = C4897ooooo0.class.getName();
        int i = 0;
        while (!stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        while (stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        StackTraceElement stackTraceElement = stackTrace[i];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    public static void OooOo0o() {
        Oooo();
    }

    public static void OooOoO(int i, String str, String str2) {
        OoooO00(str2);
    }

    public static void OooOoO0(int i, String str) {
        Oooo();
    }

    public static <T extends Throwable> T OooOoOO(T t) {
        return (T) OooOoo0(t, C4897ooooo0.class.getName());
    }

    public static String OooOoo(String str, Object obj) {
        return str + obj;
    }

    public static <T extends Throwable> T OooOoo0(T t, String str) {
        StackTraceElement[] stackTrace = t.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        t.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        return t;
    }

    public static void OooOooO() {
        throw ((AssertionError) OooOoOO(new AssertionError()));
    }

    public static void OooOooo(String str) {
        throw ((AssertionError) OooOoOO(new AssertionError(str)));
    }

    public static void Oooo() {
        OoooO00("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void Oooo0(String str) {
        throw ((IllegalStateException) OooOoOO(new IllegalStateException(str)));
    }

    public static void Oooo000() {
        throw ((IllegalArgumentException) OooOoOO(new IllegalArgumentException()));
    }

    public static void Oooo00O(String str) {
        throw ((IllegalArgumentException) OooOoOO(new IllegalArgumentException(str)));
    }

    public static void Oooo00o() {
        throw ((IllegalStateException) OooOoOO(new IllegalStateException()));
    }

    @InterfaceC5048qt(version = "1.4")
    public static void Oooo0O0() {
        throw ((NullPointerException) OooOoOO(new NullPointerException()));
    }

    @InterfaceC5048qt(version = "1.4")
    public static void Oooo0OO(String str) {
        throw ((NullPointerException) OooOoOO(new NullPointerException(str)));
    }

    public static void Oooo0o(String str) {
        throw ((O00000O) OooOoOO(new O00000O(str)));
    }

    public static void Oooo0o0() {
        throw ((O00000O) OooOoOO(new O00000O()));
    }

    public static void Oooo0oO(String str) {
        throw ((IllegalArgumentException) OooOoOO(new IllegalArgumentException(OooOo0O(str))));
    }

    public static void Oooo0oo(String str) {
        throw ((NullPointerException) OooOoOO(new NullPointerException(OooOo0O(str))));
    }

    public static void OoooO0(String str) {
        throw ((C1606fE) OooOoOO(new C1606fE(str)));
    }

    public static void OoooO00(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void OoooO0O(String str) {
        OoooO0("lateinit property " + str + " has not been initialized");
    }
}
