package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public class O00000OO extends Error {
    public O00000OO() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public O00000OO(@InterfaceC0687Ja String str) {
        super(str);
    }

    public O00000OO(@InterfaceC0687Ja String str, @InterfaceC0687Ja Throwable th) {
        super(str, th);
    }

    public O00000OO(@InterfaceC0687Ja Throwable th) {
        super(th);
    }
}
