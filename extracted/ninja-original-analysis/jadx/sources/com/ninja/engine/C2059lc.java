package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2059lc implements InterfaceC2197nc<Double> {
    public final double OooOOoo;
    public final double OooOo00;

    public C2059lc(double d, double d2) {
        this.OooOOoo = d;
        this.OooOo00 = d2;
    }

    private final boolean OooO0oO(double d, double d2) {
        return d <= d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooO0OO(((Number) comparable).doubleValue());
    }

    public boolean OooO0OO(double d) {
        return d >= this.OooOOoo && d < this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public Double OooO0o0() {
        return Double.valueOf(this.OooOo00);
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public Double OooO0O0() {
        return Double.valueOf(this.OooOOoo);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C2059lc) {
            if (!isEmpty() || !((C2059lc) obj).isEmpty()) {
                C2059lc c2059lc = (C2059lc) obj;
                if (this.OooOOoo != c2059lc.OooOOoo || this.OooOo00 != c2059lc.OooOo00) {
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
        return (C3083o0ooOO0o.OooO00o(this.OooOOoo) * 31) + C3083o0ooOO0o.OooO00o(this.OooOo00);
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
