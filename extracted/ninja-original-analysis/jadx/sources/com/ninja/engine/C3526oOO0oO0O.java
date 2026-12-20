package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3526oOO0oO0O extends C3496oOO0O0o0 {
    public int OooOOO0;

    public C3526oOO0oO0O(EI ei) {
        super(ei);
        this.OooO0o0 = ei instanceof C4502ooOO00O0 ? C3496oOO0O0o0.OooO00o.HORIZONTAL_DIMENSION : C3496oOO0O0o0.OooO00o.VERTICAL_DIMENSION;
    }

    @Override // com.ninja.engine.C3496oOO0O0o0
    public void OooO0o0(int i) {
        if (this.OooOO0) {
            return;
        }
        this.OooOO0 = true;
        this.OooO0oO = i;
        for (oOO0O0OO ooo0o0oo : this.OooOO0O) {
            ooo0o0oo.OooO00o(ooo0o0oo);
        }
    }
}
