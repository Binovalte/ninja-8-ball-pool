package com.ninja.engine;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.o000o0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C2339o000o0o0 implements InterfaceC3335oO0OoO00 {
    public final InterfaceC3335oO0OoO00 OooO00o;
    public final float OooO0O0;

    public C2339o000o0o0(float f, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
        while (interfaceC3335oO0OoO00 instanceof C2339o000o0o0) {
            interfaceC3335oO0OoO00 = ((C2339o000o0o0) interfaceC3335oO0OoO00).OooO00o;
            f += ((C2339o000o0o0) interfaceC3335oO0OoO00).OooO0O0;
        }
        this.OooO00o = interfaceC3335oO0OoO00;
        this.OooO0O0 = f;
    }

    @Override // com.ninja.engine.InterfaceC3335oO0OoO00
    public float OooO00o(@InterfaceC1485da RectF rectF) {
        return Math.max(0.0f, this.OooO00o.OooO00o(rectF) + this.OooO0O0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2339o000o0o0)) {
            return false;
        }
        C2339o000o0o0 c2339o000o0o0 = (C2339o000o0o0) obj;
        return this.OooO00o.equals(c2339o000o0o0.OooO00o) && this.OooO0O0 == c2339o000o0o0.OooO0O0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.OooO00o, Float.valueOf(this.OooO0O0)});
    }
}
