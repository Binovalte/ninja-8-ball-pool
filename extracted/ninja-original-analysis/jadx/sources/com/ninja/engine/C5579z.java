package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5579z extends F<Float> {
    public C5579z() {
    }

    @Override // com.ninja.engine.F
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public Float OooO00o(C2084m<Float> c2084m) {
        return Float.valueOf(A6.OooOO0O(c2084m.OooO0oO().floatValue(), c2084m.OooO0O0().floatValue(), c2084m.OooO0OO()) + OooO0o0(c2084m).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Float OooO0o0(C2084m<Float> c2084m) {
        T t = this.OooO0OO;
        if (t != 0) {
            return (Float) t;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    public C5579z(@InterfaceC1485da Float f) {
        super(f);
    }
}
