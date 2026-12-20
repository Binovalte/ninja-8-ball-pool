package com.ninja.engine;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5490xl implements InterfaceC3335oO0OoO00 {
    public final float OooO00o;

    public C5490xl(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooO00o = f;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public static C5490xl OooO0O0(@InterfaceC1485da RectF rectF, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
        return interfaceC3335oO0OoO00 instanceof C5490xl ? (C5490xl) interfaceC3335oO0OoO00 : new C5490xl(interfaceC3335oO0OoO00.OooO00o(rectF) / OooO0OO(rectF));
    }

    private static float OooO0OO(@InterfaceC1485da RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // com.ninja.engine.InterfaceC3335oO0OoO00
    public float OooO00o(@InterfaceC1485da RectF rectF) {
        return this.OooO00o * OooO0OO(rectF);
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooO0Oo() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5490xl) && this.OooO00o == ((C5490xl) obj).OooO00o;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.OooO00o)});
    }
}
