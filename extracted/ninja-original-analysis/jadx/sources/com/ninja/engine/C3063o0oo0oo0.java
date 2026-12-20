package com.ninja.engine;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C3063o0oo0oo0 implements InterfaceC3335oO0OoO00 {
    public final float OooO00o;

    public C3063o0oo0oo0(float f) {
        this.OooO00o = f;
    }

    @InterfaceC1485da
    public static C3063o0oo0oo0 OooO0O0(@InterfaceC1485da C0876OooOOoo c0876OooOOoo) {
        return new C3063o0oo0oo0(c0876OooOOoo.OooO0O0());
    }

    public static float OooO0OO(@InterfaceC1485da RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // com.ninja.engine.InterfaceC3335oO0OoO00
    public float OooO00o(@InterfaceC1485da RectF rectF) {
        return Math.min(this.OooO00o, OooO0OO(rectF));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3063o0oo0oo0) && this.OooO00o == ((C3063o0oo0oo0) obj).OooO00o;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.OooO00o)});
    }
}
