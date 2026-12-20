package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.No, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0816No extends C3699oOOoO {
    public static final boolean OooOOoo = false;
    public double OooOOOo;
    public double OooOOo;
    public double OooOOo0;

    public C0816No(String str) {
        this.OooO00o = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.OooOOOo = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i = iIndexOf2 + 1;
        this.OooOOo0 = Double.parseDouble(str.substring(i, str.indexOf(44, i)).trim());
    }

    @Override // com.ninja.engine.C3699oOOoO
    public double OooO00o(double d) {
        return OooO0o0(d);
    }

    @Override // com.ninja.engine.C3699oOOoO
    public double OooO0O0(double d) {
        return OooO0Oo(d);
    }

    public final double OooO0Oo(double d) {
        double d2 = this.OooOOo0;
        if (d < d2) {
            double d3 = this.OooOOOo;
            return ((d3 * d2) * d2) / ((((d2 - d) * d3) + d) * ((d3 * (d2 - d)) + d));
        }
        double d4 = this.OooOOOo;
        return (((d2 - 1.0d) * d4) * (d2 - 1.0d)) / (((((-d4) * (d2 - d)) - d) + 1.0d) * ((((-d4) * (d2 - d)) - d) + 1.0d));
    }

    public final double OooO0o0(double d) {
        double d2 = this.OooOOo0;
        return d < d2 ? (d2 * d) / (d + (this.OooOOOo * (d2 - d))) : ((1.0d - d2) * (d - 1.0d)) / ((1.0d - d) - (this.OooOOOo * (d2 - d)));
    }
}
