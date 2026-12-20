package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ox, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4931ox {
    public static final int OooO00o = Runtime.getRuntime().availableProcessors();

    public static final int OooO00o() {
        return OooO00o;
    }

    @InterfaceC0687Ja
    public static final String OooO0O0(@InterfaceC1993ka String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
