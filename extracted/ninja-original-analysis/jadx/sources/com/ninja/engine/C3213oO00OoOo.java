package com.ninja.engine;

import android.content.Context;

/* JADX INFO: renamed from: com.ninja.engine.oO00OoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3213oO00OoOo {
    public static final C3213oO00OoOo OooO0o = new C3213oO00OoOo();
    public int OooO00o;
    public int OooO0O0;
    public String OooO0OO;
    public InterfaceC4504ooOO00Oo OooO0Oo;
    public InterfaceC3425oO0oo OooO0o0;

    public static C3213oO00OoOo OooO0Oo() {
        return OooO0o;
    }

    public int OooO00o() {
        if (this.OooO0O0 == 0) {
            synchronized (C3213oO00OoOo.class) {
                try {
                    if (this.OooO0O0 == 0) {
                        this.OooO0O0 = 20000;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.OooO0O0;
    }

    public InterfaceC3425oO0oo OooO0O0() {
        if (this.OooO0o0 == null) {
            synchronized (C3213oO00OoOo.class) {
                try {
                    if (this.OooO0o0 == null) {
                        this.OooO0o0 = new V9();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.OooO0o0;
    }

    public InterfaceC4504ooOO00Oo OooO0OO() {
        if (this.OooO0Oo == null) {
            synchronized (C3213oO00OoOo.class) {
                try {
                    if (this.OooO0Oo == null) {
                        this.OooO0Oo = new C3473oOO00OOo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.OooO0Oo.clone();
    }

    public String OooO0o() {
        if (this.OooO0OO == null) {
            synchronized (C3213oO00OoOo.class) {
                try {
                    if (this.OooO0OO == null) {
                        this.OooO0OO = C3217oO00o.OooO0o0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.OooO0OO;
    }

    public int OooO0o0() {
        if (this.OooO00o == 0) {
            synchronized (C3213oO00OoOo.class) {
                try {
                    if (this.OooO00o == 0) {
                        this.OooO00o = 20000;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.OooO00o;
    }

    public void OooO0oO(Context context, C1065Tc c1065Tc) {
        this.OooO00o = c1065Tc.OooO0OO();
        this.OooO0O0 = c1065Tc.OooO00o();
        this.OooO0OO = c1065Tc.OooO0Oo();
        this.OooO0Oo = c1065Tc.OooO0O0();
        this.OooO0o0 = c1065Tc.OooO0o0() ? new C2526o00oOOOo(context) : new V9();
        if (c1065Tc.OooO0o0()) {
            C1042Sc.OooO0Oo(30);
        }
    }
}
