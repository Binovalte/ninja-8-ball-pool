package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0Oo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3324oO0Oo00 {
    public static C3324oO0Oo00 OooO0O0;
    public final InterfaceC3849oOoOOOoo OooO00o = new oOO00OOO();

    public static C3324oO0Oo00 OooO0O0() {
        if (OooO0O0 == null) {
            synchronized (C3324oO0Oo00.class) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new C3324oO0Oo00();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooO0O0;
    }

    public static void OooO0OO() {
        if (OooO0O0 != null) {
            OooO0O0 = null;
        }
    }

    public InterfaceC3849oOoOOOoo OooO00o() {
        return this.OooO00o;
    }
}
