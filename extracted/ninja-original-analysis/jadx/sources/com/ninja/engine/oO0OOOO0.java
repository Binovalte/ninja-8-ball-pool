package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class oO0OOOO0 {
    public final double OooO00o;
    public final double OooO0O0;
    public final double OooO0OO;
    public final double OooO0Oo;

    public oO0OOOO0(double d, double d2, double d3, double d4) {
        this.OooO00o = d;
        this.OooO0O0 = d2;
        this.OooO0OO = d3;
        this.OooO0Oo = d4;
    }

    public double OooO00o(double d) {
        if (d <= -1.0d) {
            return this.OooO00o;
        }
        if (d < 0.0d) {
            return C5585z5.OooO0Oo(this.OooO00o, this.OooO0O0, (d - (-1.0d)) / 1.0d);
        }
        if (d < 0.5d) {
            return C5585z5.OooO0Oo(this.OooO0O0, this.OooO0OO, (d - 0.0d) / 0.5d);
        }
        return d < 1.0d ? C5585z5.OooO0Oo(this.OooO0OO, this.OooO0Oo, (d - 0.5d) / 0.5d) : this.OooO0Oo;
    }
}
