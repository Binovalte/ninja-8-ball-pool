package com.ninja.engine;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.OooOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0876OooOOoo implements InterfaceC3335oO0OoO00 {
    public final float OooO00o;

    public C0876OooOOoo(float f) {
        this.OooO00o = f;
    }

    @Override // com.ninja.engine.InterfaceC3335oO0OoO00
    public float OooO00o(@InterfaceC1485da RectF rectF) {
        return this.OooO00o;
    }

    public float OooO0O0() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0876OooOOoo) && this.OooO00o == ((C0876OooOOoo) obj).OooO00o;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.OooO00o)});
    }
}
