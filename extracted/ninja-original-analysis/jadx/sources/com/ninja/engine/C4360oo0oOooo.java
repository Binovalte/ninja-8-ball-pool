package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0oOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4360oo0oOooo {
    public final float[] OooO00o;
    public final int[] OooO0O0;

    public C4360oo0oOooo(float[] fArr, int[] iArr) {
        this.OooO00o = fArr;
        this.OooO0O0 = iArr;
    }

    public int[] OooO00o() {
        return this.OooO0O0;
    }

    public float[] OooO0O0() {
        return this.OooO00o;
    }

    public int OooO0OO() {
        return this.OooO0O0.length;
    }

    public void OooO0Oo(C4360oo0oOooo c4360oo0oOooo, C4360oo0oOooo c4360oo0oOooo2, float f) {
        if (c4360oo0oOooo.OooO0O0.length == c4360oo0oOooo2.OooO0O0.length) {
            for (int i = 0; i < c4360oo0oOooo.OooO0O0.length; i++) {
                this.OooO00o[i] = A6.OooOO0O(c4360oo0oOooo.OooO00o[i], c4360oo0oOooo2.OooO00o[i], f);
                this.OooO0O0[i] = C4277oo0OoO0o.OooO0OO(f, c4360oo0oOooo.OooO0O0[i], c4360oo0oOooo2.OooO0O0[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + c4360oo0oOooo.OooO0O0.length + " vs " + c4360oo0oOooo2.OooO0O0.length + C5333v7.OooO0Oo);
    }
}
