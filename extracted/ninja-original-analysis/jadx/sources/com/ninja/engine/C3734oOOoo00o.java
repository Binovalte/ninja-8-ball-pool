package com.ninja.engine;

import android.content.Context;
import android.graphics.Color;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOOoo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3734oOOoo00o {
    public static final float OooO0o = 4.5f;
    public static final float OooO0oO = 2.0f;
    public static final int OooO0oo = (int) Math.round(5.1000000000000005d);
    public final boolean OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;
    public final int OooO0Oo;
    public final float OooO0o0;

    public C3734oOOoo00o(@InterfaceC1485da Context context) {
        this(C2086m1.OooO0O0(context, C1293ak.OooO0OO.o0O000oo, false), H1.OooO0O0(context, C1293ak.OooO0OO.o0ooOoOO, 0), H1.OooO0O0(context, C1293ak.OooO0OO.o0O000o, 0), H1.OooO0O0(context, C1293ak.OooO0OO.o00OoOO, 0), context.getResources().getDisplayMetrics().density);
    }

    public float OooO(@InterfaceC1485da View view) {
        return C5013qH.OooOOOo(view);
    }

    public int OooO00o(float f) {
        return Math.round(OooO0O0(f) * 255.0f);
    }

    public float OooO0O0(float f) {
        float f2 = this.OooO0o0;
        if (f2 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    @InterfaceC3158oO0000O
    public int OooO0OO(@InterfaceC3158oO0000O int i, float f) {
        int i2;
        float fOooO0O0 = OooO0O0(f);
        int iAlpha = Color.alpha(i);
        int iOooOo00 = H1.OooOo00(C3179oO000o0o.OooOooO(i, 255), this.OooO0O0, fOooO0O0);
        if (fOooO0O0 > 0.0f && (i2 = this.OooO0OO) != 0) {
            iOooOo00 = H1.OooOOoo(iOooOo00, C3179oO000o0o.OooOooO(i2, OooO0oo));
        }
        return C3179oO000o0o.OooOooO(iOooOo00, iAlpha);
    }

    @InterfaceC3158oO0000O
    public int OooO0Oo(@InterfaceC3158oO0000O int i, float f, @InterfaceC1485da View view) {
        return OooO0OO(i, f + OooO(view));
    }

    @InterfaceC3158oO0000O
    public int OooO0o(@InterfaceC3158oO0000O int i, float f, @InterfaceC1485da View view) {
        return OooO0o0(i, f + OooO(view));
    }

    @InterfaceC3158oO0000O
    public int OooO0o0(@InterfaceC3158oO0000O int i, float f) {
        return (this.OooO00o && OooOOO0(i)) ? OooO0OO(i, f) : i;
    }

    @InterfaceC3158oO0000O
    public int OooO0oO(float f) {
        return OooO0o0(this.OooO0Oo, f);
    }

    @InterfaceC3158oO0000O
    public int OooO0oo(float f, @InterfaceC1485da View view) {
        return OooO0oO(f + OooO(view));
    }

    @InterfaceC3158oO0000O
    public int OooOO0() {
        return this.OooO0O0;
    }

    @InterfaceC3158oO0000O
    public int OooOO0O() {
        return this.OooO0Oo;
    }

    public boolean OooOO0o() {
        return this.OooO00o;
    }

    public final boolean OooOOO0(@InterfaceC3158oO0000O int i) {
        return C3179oO000o0o.OooOooO(i, 255) == this.OooO0Oo;
    }

    public C3734oOOoo00o(boolean z, @InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC3158oO0000O int i3, float f) {
        this.OooO00o = z;
        this.OooO0O0 = i;
        this.OooO0OO = i2;
        this.OooO0Oo = i3;
        this.OooO0o0 = f;
    }
}
