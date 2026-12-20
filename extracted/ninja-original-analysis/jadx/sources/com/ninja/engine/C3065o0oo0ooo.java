package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3065o0oo0ooo {
    public static Class<?> classReady(Class<?> cls) {
        String strValue;
        InterfaceC2643o0O0OoO0 interfaceC2643o0O0OoO0 = (InterfaceC2643o0O0OoO0) cls.getAnnotation(InterfaceC2643o0O0OoO0.class);
        if (interfaceC2643o0O0OoO0 != null) {
            strValue = interfaceC2643o0O0OoO0.value();
        } else {
            InterfaceC2638o0O0Oo interfaceC2638o0O0Oo = (InterfaceC2638o0O0Oo) cls.getAnnotation(InterfaceC2638o0O0Oo.class);
            if (interfaceC2638o0O0Oo != null) {
                return interfaceC2638o0O0Oo.value();
            }
            InterfaceC2648o0O0Oooo interfaceC2648o0O0Oooo = (InterfaceC2648o0O0Oooo) cls.getAnnotation(InterfaceC2648o0O0Oooo.class);
            if (interfaceC2648o0O0Oooo == null) {
                return null;
            }
            strValue = interfaceC2648o0O0Oooo.value();
        }
        return classReady(strValue);
    }

    private static Class<?> classReady(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
