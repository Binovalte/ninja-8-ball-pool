package com.ninja.engine;

import android.util.SizeF;

/* JADX INFO: renamed from: com.ninja.engine.Bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0485Bt {
    public final float OooO00o;
    public final float OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.Bt$OooO00o */
    @InterfaceC1300am(21)
    public static final class OooO00o {
        @InterfaceC1485da
        public static SizeF OooO00o(@InterfaceC1485da C0485Bt c0485Bt) {
            C1827ih.OooOO0o(c0485Bt);
            return new SizeF(c0485Bt.OooO0O0(), c0485Bt.OooO00o());
        }

        @InterfaceC1485da
        public static C0485Bt OooO0O0(@InterfaceC1485da SizeF sizeF) {
            C1827ih.OooOO0o(sizeF);
            return new C0485Bt(sizeF.getWidth(), sizeF.getHeight());
        }
    }

    public C0485Bt(float f, float f2) {
        this.OooO00o = C1827ih.OooO0Oo(f, "width");
        this.OooO0O0 = C1827ih.OooO0Oo(f2, "height");
    }

    @InterfaceC1300am(21)
    @InterfaceC1485da
    public static C0485Bt OooO0Oo(@InterfaceC1485da SizeF sizeF) {
        return OooO00o.OooO0O0(sizeF);
    }

    public float OooO00o() {
        return this.OooO0O0;
    }

    public float OooO0O0() {
        return this.OooO00o;
    }

    @InterfaceC1300am(21)
    @InterfaceC1485da
    public SizeF OooO0OO() {
        return OooO00o.OooO00o(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0485Bt)) {
            return false;
        }
        C0485Bt c0485Bt = (C0485Bt) obj;
        return c0485Bt.OooO00o == this.OooO00o && c0485Bt.OooO0O0 == this.OooO0O0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.OooO00o) ^ Float.floatToIntBits(this.OooO0O0);
    }

    @InterfaceC1485da
    public String toString() {
        return this.OooO00o + "x" + this.OooO0O0;
    }
}
