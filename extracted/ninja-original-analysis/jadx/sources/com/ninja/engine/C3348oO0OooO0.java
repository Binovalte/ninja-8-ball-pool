package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0OooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C3348oO0OooO0 {
    public static final double OooO00o = 1.0d;
    public static final double OooO0O0 = 21.0d;
    public static final double OooO0OO = 3.0d;
    public static final double OooO0Oo = 4.5d;
    public static final double OooO0o = 0.04d;
    public static final double OooO0o0 = 7.0d;
    public static final double OooO0oO = 0.4d;

    public static double OooO00o(double d, double d2) {
        if (d >= 0.0d && d <= 100.0d) {
            double dOooOo00 = C3171oO000o.OooOo00(d);
            double d3 = ((dOooOo00 + 5.0d) / d2) - 5.0d;
            if (d3 >= 0.0d && d3 <= 100.0d) {
                double dOooO0o = OooO0o(dOooOo00, d3);
                double dAbs = Math.abs(dOooO0o - d2);
                if (dOooO0o < d2 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dOooOOOo = C3171oO000o.OooOOOo(d3) - 0.4d;
                if (dOooOOOo >= 0.0d && dOooOOOo <= 100.0d) {
                    return dOooOOOo;
                }
            }
        }
        return -1.0d;
    }

    public static double OooO0O0(double d, double d2) {
        return Math.max(0.0d, OooO00o(d, d2));
    }

    public static double OooO0OO(double d, double d2) {
        if (d >= 0.0d && d <= 100.0d) {
            double dOooOo00 = C3171oO000o.OooOo00(d);
            double d3 = ((dOooOo00 + 5.0d) * d2) - 5.0d;
            if (d3 >= 0.0d && d3 <= 100.0d) {
                double dOooO0o = OooO0o(d3, dOooOo00);
                double dAbs = Math.abs(dOooO0o - d2);
                if (dOooO0o < d2 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dOooOOOo = C3171oO000o.OooOOOo(d3) + 0.4d;
                if (dOooOOOo >= 0.0d && dOooOOOo <= 100.0d) {
                    return dOooOOOo;
                }
            }
        }
        return -1.0d;
    }

    public static double OooO0Oo(double d, double d2) {
        double dOooO0OO = OooO0OO(d, d2);
        if (dOooO0OO < 0.0d) {
            return 100.0d;
        }
        return dOooO0OO;
    }

    public static double OooO0o(double d, double d2) {
        double dMax = Math.max(d, d2);
        if (dMax != d2) {
            d = d2;
        }
        return (dMax + 5.0d) / (d + 5.0d);
    }

    public static double OooO0o0(double d, double d2) {
        return OooO0o(C3171oO000o.OooOo00(d), C3171oO000o.OooOo00(d2));
    }
}
