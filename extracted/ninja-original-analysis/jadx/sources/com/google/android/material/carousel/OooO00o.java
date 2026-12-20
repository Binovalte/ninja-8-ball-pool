package com.google.android.material.carousel;

import android.content.Context;
import com.ninja.engine.AbstractC3322oO0Oo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C2552o00oo0oO;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public final class OooO00o {
    public static int OooO(int[] iArr) {
        int i = Integer.MIN_VALUE;
        for (int i2 : iArr) {
            if (i2 > i) {
                i = i2;
            }
        }
        return i;
    }

    public static float OooO00o(float f, float f2, int i) {
        return f + (Math.max(0, i - 1) * f2);
    }

    public static float OooO0O0(float f, float f2, int i) {
        return i > 0 ? f + (f2 / 2.0f) : f;
    }

    public static OooO0O0 OooO0OO(@InterfaceC1485da Context context, float f, float f2, @InterfaceC1485da C2552o00oo0oO c2552o00oo0oO) {
        float f3;
        float fMin = Math.min(OooO0o(context) + f, c2552o00oo0oO.OooO0o);
        float f4 = fMin / 2.0f;
        float f5 = 0.0f - f4;
        float fOooO0O0 = OooO0O0(0.0f, c2552o00oo0oO.OooO0O0, c2552o00oo0oO.OooO0OO);
        float fOooOO0 = OooOO0(0.0f, OooO00o(fOooO0O0, c2552o00oo0oO.OooO0O0, (int) Math.floor(c2552o00oo0oO.OooO0OO / 2.0f)), c2552o00oo0oO.OooO0O0, c2552o00oo0oO.OooO0OO);
        float fOooO0O1 = OooO0O0(fOooOO0, c2552o00oo0oO.OooO0o0, c2552o00oo0oO.OooO0Oo);
        float fOooOO1 = OooOO0(fOooOO0, OooO00o(fOooO0O1, c2552o00oo0oO.OooO0o0, (int) Math.floor(c2552o00oo0oO.OooO0Oo / 2.0f)), c2552o00oo0oO.OooO0o0, c2552o00oo0oO.OooO0Oo);
        float fOooO0O2 = OooO0O0(fOooOO1, c2552o00oo0oO.OooO0o, c2552o00oo0oO.OooO0oO);
        float fOooOO2 = OooOO0(fOooOO1, OooO00o(fOooO0O2, c2552o00oo0oO.OooO0o, c2552o00oo0oO.OooO0oO), c2552o00oo0oO.OooO0o, c2552o00oo0oO.OooO0oO);
        float fOooO0O3 = OooO0O0(fOooOO2, c2552o00oo0oO.OooO0o0, c2552o00oo0oO.OooO0Oo);
        float fOooO0O4 = OooO0O0(OooOO0(fOooOO2, OooO00o(fOooO0O3, c2552o00oo0oO.OooO0o0, (int) Math.ceil(c2552o00oo0oO.OooO0Oo / 2.0f)), c2552o00oo0oO.OooO0o0, c2552o00oo0oO.OooO0Oo), c2552o00oo0oO.OooO0O0, c2552o00oo0oO.OooO0OO);
        float f6 = f4 + f2;
        float fOooO0O5 = AbstractC3322oO0Oo.OooO0O0(fMin, c2552o00oo0oO.OooO0o, f);
        float fOooO0O6 = AbstractC3322oO0Oo.OooO0O0(c2552o00oo0oO.OooO0O0, c2552o00oo0oO.OooO0o, f);
        float fOooO0O7 = AbstractC3322oO0Oo.OooO0O0(c2552o00oo0oO.OooO0o0, c2552o00oo0oO.OooO0o, f);
        OooO0O0.C0049OooO0O0 c0049OooO0O0OooO00o = new OooO0O0.C0049OooO0O0(c2552o00oo0oO.OooO0o, f2).OooO00o(f5, fOooO0O5, fMin);
        int i = c2552o00oo0oO.OooO0OO;
        if (i > 0) {
            c0049OooO0O0OooO00o.OooO0oO(fOooO0O0, fOooO0O6, c2552o00oo0oO.OooO0O0, (int) Math.floor(i / 2.0f));
        }
        int i2 = c2552o00oo0oO.OooO0Oo;
        if (i2 > 0) {
            c0049OooO0O0OooO00o.OooO0oO(fOooO0O1, fOooO0O7, c2552o00oo0oO.OooO0o0, (int) Math.floor(i2 / 2.0f));
        }
        c0049OooO0O0OooO00o.OooO0oo(fOooO0O2, 0.0f, c2552o00oo0oO.OooO0o, c2552o00oo0oO.OooO0oO, true);
        int i3 = c2552o00oo0oO.OooO0Oo;
        if (i3 > 0) {
            f3 = 2.0f;
            c0049OooO0O0OooO00o.OooO0oO(fOooO0O3, fOooO0O7, c2552o00oo0oO.OooO0o0, (int) Math.ceil(i3 / 2.0f));
        } else {
            f3 = 2.0f;
        }
        int i4 = c2552o00oo0oO.OooO0OO;
        if (i4 > 0) {
            c0049OooO0O0OooO00o.OooO0oO(fOooO0O4, fOooO0O6, c2552o00oo0oO.OooO0O0, (int) Math.ceil(i4 / f3));
        }
        c0049OooO0O0OooO00o.OooO00o(f6, fOooO0O5, fMin);
        return c0049OooO0O0OooO00o.OooO();
    }

    public static OooO0O0 OooO0Oo(@InterfaceC1485da Context context, float f, float f2, @InterfaceC1485da C2552o00oo0oO c2552o00oo0oO, int i) {
        return i == 1 ? OooO0OO(context, f, f2, c2552o00oo0oO) : OooO0o0(context, f, f2, c2552o00oo0oO);
    }

    public static float OooO0o(@InterfaceC1485da Context context) {
        return context.getResources().getDimension(C1293ak.OooO0o.oOooo0o);
    }

    public static OooO0O0 OooO0o0(@InterfaceC1485da Context context, float f, float f2, @InterfaceC1485da C2552o00oo0oO c2552o00oo0oO) {
        float fMin = Math.min(OooO0o(context) + f, c2552o00oo0oO.OooO0o);
        float f3 = fMin / 2.0f;
        float f4 = 0.0f - f3;
        float fOooO0O0 = OooO0O0(0.0f, c2552o00oo0oO.OooO0o, c2552o00oo0oO.OooO0oO);
        float fOooOO0 = OooOO0(0.0f, OooO00o(fOooO0O0, c2552o00oo0oO.OooO0o, c2552o00oo0oO.OooO0oO), c2552o00oo0oO.OooO0o, c2552o00oo0oO.OooO0oO);
        float fOooO0O1 = OooO0O0(fOooOO0, c2552o00oo0oO.OooO0o0, c2552o00oo0oO.OooO0Oo);
        float fOooO0O2 = OooO0O0(OooOO0(fOooOO0, fOooO0O1, c2552o00oo0oO.OooO0o0, c2552o00oo0oO.OooO0Oo), c2552o00oo0oO.OooO0O0, c2552o00oo0oO.OooO0OO);
        float f5 = f3 + f2;
        float fOooO0O3 = AbstractC3322oO0Oo.OooO0O0(fMin, c2552o00oo0oO.OooO0o, f);
        float fOooO0O4 = AbstractC3322oO0Oo.OooO0O0(c2552o00oo0oO.OooO0O0, c2552o00oo0oO.OooO0o, f);
        float fOooO0O5 = AbstractC3322oO0Oo.OooO0O0(c2552o00oo0oO.OooO0o0, c2552o00oo0oO.OooO0o, f);
        OooO0O0.C0049OooO0O0 c0049OooO0O0OooO0oo = new OooO0O0.C0049OooO0O0(c2552o00oo0oO.OooO0o, f2).OooO00o(f4, fOooO0O3, fMin).OooO0oo(fOooO0O0, 0.0f, c2552o00oo0oO.OooO0o, c2552o00oo0oO.OooO0oO, true);
        if (c2552o00oo0oO.OooO0Oo > 0) {
            c0049OooO0O0OooO0oo.OooO0O0(fOooO0O1, fOooO0O5, c2552o00oo0oO.OooO0o0);
        }
        int i = c2552o00oo0oO.OooO0OO;
        if (i > 0) {
            c0049OooO0O0OooO0oo.OooO0oO(fOooO0O2, fOooO0O4, c2552o00oo0oO.OooO0O0, i);
        }
        c0049OooO0O0OooO0oo.OooO00o(f5, fOooO0O3, fMin);
        return c0049OooO0O0OooO0oo.OooO();
    }

    public static float OooO0oO(@InterfaceC1485da Context context) {
        return context.getResources().getDimension(C1293ak.OooO0o.o00OOOo);
    }

    public static float OooO0oo(@InterfaceC1485da Context context) {
        return context.getResources().getDimension(C1293ak.OooO0o.o00OOOoO);
    }

    public static float OooOO0(float f, float f2, float f3, int i) {
        return i > 0 ? f2 + (f3 / 2.0f) : f;
    }
}
