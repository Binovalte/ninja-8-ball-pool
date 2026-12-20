package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2128mc implements InterfaceC2197nc<Float> {
    public final float OooOOoo;
    public final float OooOo00;

    public C2128mc(float f, float f2) {
        this.OooOOoo = f;
        this.OooOo00 = f2;
    }

    private final boolean OooO0oO(float f, float f2) {
        return f <= f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooO0OO(((Number) comparable).floatValue());
    }

    public boolean OooO0OO(float f) {
        return f >= this.OooOOoo && f < this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public Float OooO0o0() {
        return Float.valueOf(this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public Float OooO0O0() {
        return Float.valueOf(this.OooOOoo);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C2128mc) {
            if (!isEmpty() || !((C2128mc) obj).isEmpty()) {
                C2128mc c2128mc = (C2128mc) obj;
                if (this.OooOOoo != c2128mc.OooOOoo || this.OooOo00 != c2128mc.OooOo00) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.floatToIntBits(this.OooOOoo) * 31) + Float.floatToIntBits(this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return this.OooOOoo >= this.OooOo00;
    }

    @InterfaceC1993ka
    public String toString() {
        return this.OooOOoo + "..<" + this.OooOo00;
    }
}
