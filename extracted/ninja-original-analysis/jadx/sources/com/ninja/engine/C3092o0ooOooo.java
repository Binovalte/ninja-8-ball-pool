package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0ooOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3092o0ooOooo implements InterfaceC3095o0ooo000<Float> {
    public final float OooOOoo;
    public final float OooOo00;

    public C3092o0ooOooo(float f, float f2) {
        this.OooOOoo = f;
        this.OooOo00 = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC3095o0ooo000, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooO0Oo(((Number) comparable).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC3095o0ooo000
    public /* bridge */ /* synthetic */ boolean OooO0OO(Comparable comparable, Comparable comparable2) {
        return OooO0oo(((Number) comparable).floatValue(), ((Number) comparable2).floatValue());
    }

    public boolean OooO0Oo(float f) {
        return f >= this.OooOOoo && f <= this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public Float OooO0O0() {
        return Float.valueOf(this.OooOOoo);
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public Float OooO0oO() {
        return Float.valueOf(this.OooOo00);
    }

    public boolean OooO0oo(float f, float f2) {
        return f <= f2;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C3092o0ooOooo) {
            if (!isEmpty() || !((C3092o0ooOooo) obj).isEmpty()) {
                C3092o0ooOooo c3092o0ooOooo = (C3092o0ooOooo) obj;
                if (this.OooOOoo != c3092o0ooOooo.OooOOoo || this.OooOo00 != c3092o0ooOooo.OooOo00) {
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

    @Override // com.ninja.engine.InterfaceC3095o0ooo000, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return this.OooOOoo > this.OooOo00;
    }

    @InterfaceC1993ka
    public String toString() {
        return this.OooOOoo + ".." + this.OooOo00;
    }
}
