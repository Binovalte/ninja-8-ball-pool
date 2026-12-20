package com.ninja.engine;

import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3322oO0Oo {
    public float OooO00o;
    public float OooO0O0;

    public static int[] OooO00o(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            iArr2[i] = iArr[i] * 2;
        }
        return iArr2;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public static float OooO0O0(float f, float f2, float f3) {
        return 1.0f - ((f - f3) / (f2 - f3));
    }

    public void OooO(float f) {
        this.OooO00o = f;
    }

    public float OooO0OO() {
        return this.OooO0O0;
    }

    public float OooO0Oo() {
        return this.OooO00o;
    }

    public boolean OooO0o() {
        return true;
    }

    public void OooO0o0(Context context) {
        float fOooO0oo = this.OooO00o;
        if (fOooO0oo <= 0.0f) {
            fOooO0oo = com.google.android.material.carousel.OooO00o.OooO0oo(context);
        }
        this.OooO00o = fOooO0oo;
        float fOooO0oO = this.OooO0O0;
        if (fOooO0oO <= 0.0f) {
            fOooO0oO = com.google.android.material.carousel.OooO00o.OooO0oO(context);
        }
        this.OooO0O0 = fOooO0oO;
    }

    public abstract com.google.android.material.carousel.OooO0O0 OooO0oO(@InterfaceC1485da InterfaceC2916o0o0O0OO interfaceC2916o0o0O0OO, @InterfaceC1485da View view);

    public void OooO0oo(float f) {
        this.OooO0O0 = f;
    }

    public boolean OooOO0(InterfaceC2916o0o0O0OO interfaceC2916o0o0O0OO, int i) {
        return false;
    }
}
