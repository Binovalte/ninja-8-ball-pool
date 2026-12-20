package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class A extends F<Integer> {
    @Override // com.ninja.engine.F
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public Integer OooO00o(C2084m<Integer> c2084m) {
        return Integer.valueOf(A6.OooOO0o(c2084m.OooO0oO().intValue(), c2084m.OooO0O0().intValue(), c2084m.OooO0OO()) + OooO0o0(c2084m).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Integer OooO0o0(C2084m<Integer> c2084m) {
        T t = this.OooO0OO;
        if (t != 0) {
            return (Integer) t;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }
}
