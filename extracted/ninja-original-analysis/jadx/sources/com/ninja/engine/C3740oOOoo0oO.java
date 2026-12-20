package com.ninja.engine;

import android.annotation.SuppressLint;
import android.text.Editable;

/* JADX INFO: renamed from: com.ninja.engine.oOOoo0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3740oOOoo0oO extends Editable.Factory {
    public static final Object OooO00o = new Object();

    @InterfaceC4385oo0ooo("INSTANCE_LOCK")
    public static volatile Editable.Factory OooO0O0;

    @InterfaceC0711Ka
    public static Class<?> OooO0OO;

    @SuppressLint({"PrivateApi"})
    public C3740oOOoo0oO() {
        try {
            OooO0OO = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C3740oOOoo0oO.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (OooO0O0 == null) {
            synchronized (OooO00o) {
                try {
                    if (OooO0O0 == null) {
                        OooO0O0 = new C3740oOOoo0oO();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooO0O0;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@InterfaceC1485da CharSequence charSequence) {
        Class<?> cls = OooO0OO;
        return cls != null ? C1715gu.OooO0OO(cls, charSequence) : super.newEditable(charSequence);
    }
}
