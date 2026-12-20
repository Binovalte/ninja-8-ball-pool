package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0ooOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3091o0ooOoo implements InterfaceC3095o0ooo000<Double> {
    public final double OooOOoo;
    public final double OooOo00;

    public C3091o0ooOoo(double d, double d2) {
        this.OooOOoo = d;
        this.OooOo00 = d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC3095o0ooo000, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooO0Oo(((Number) comparable).doubleValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC3095o0ooo000
    public /* bridge */ /* synthetic */ boolean OooO0OO(Comparable comparable, Comparable comparable2) {
        return OooO0oo(((Number) comparable).doubleValue(), ((Number) comparable2).doubleValue());
    }

    public boolean OooO0Oo(double d) {
        return d >= this.OooOOoo && d <= this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public Double OooO0O0() {
        return Double.valueOf(this.OooOOoo);
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public Double OooO0oO() {
        return Double.valueOf(this.OooOo00);
    }

    public boolean OooO0oo(double d, double d2) {
        return d <= d2;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C3091o0ooOoo) {
            if (!isEmpty() || !((C3091o0ooOoo) obj).isEmpty()) {
                C3091o0ooOoo c3091o0ooOoo = (C3091o0ooOoo) obj;
                if (this.OooOOoo != c3091o0ooOoo.OooOOoo || this.OooOo00 != c3091o0ooOoo.OooOo00) {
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

    @Override // com.ninja.engine.InterfaceC3095o0ooo000, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return this.OooOOoo > this.OooOo00;
    }

    @InterfaceC1993ka
    public String toString() {
        return this.OooOOoo + ".." + this.OooOo00;
    }
}
