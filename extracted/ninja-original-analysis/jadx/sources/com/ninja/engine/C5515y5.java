package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.y5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C5515y5 extends C5449x5 {
    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooO(double d) {
        return Math.acos(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooO0OO(double d, double d2) {
        return Math.IEEEremainder(d, d2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooO0Oo(float f, float f2) {
        return (float) Math.IEEEremainder(f, f2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooO0o(float f) {
        return Math.abs(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooO0o0(double d) {
        return Math.abs(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final int OooO0oO(int i) {
        return Math.abs(i);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final long OooO0oo(long j) {
        return Math.abs(j);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOO0(float f) {
        return (float) Math.acos(f);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final double OooOO0O(double d) {
        if (d < 1.0d) {
            return Double.NaN;
        }
        if (d > C3300oO0OO0oO.OooO0o) {
            return Math.log(d) + C3300oO0OO0oO.OooO0O0;
        }
        double d2 = 1;
        double d3 = d - d2;
        if (d3 >= C3300oO0OO0oO.OooO0o0) {
            return Math.log(d + Math.sqrt((d * d) - d2));
        }
        double dSqrt = Math.sqrt(d3);
        if (dSqrt >= C3300oO0OO0oO.OooO0Oo) {
            dSqrt -= ((dSqrt * dSqrt) * dSqrt) / ((double) 12);
        }
        return dSqrt * Math.sqrt(2.0d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOO0o(float f) {
        return (float) OooOO0O(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOOO(float f) {
        return (float) Math.asin(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooOOO0(double d) {
        return Math.asin(d);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final double OooOOOO(double d) {
        double dSqrt;
        double d2 = C3300oO0OO0oO.OooO0o0;
        if (d < d2) {
            if (d <= (-d2)) {
                return -OooOOOO(-d);
            }
            return Math.abs(d) >= C3300oO0OO0oO.OooO0Oo ? d - (((d * d) * d) / ((double) 6)) : d;
        }
        if (d <= C3300oO0OO0oO.OooO0oO) {
            dSqrt = Math.sqrt((d * d) + ((double) 1));
        } else {
            if (d > C3300oO0OO0oO.OooO0o) {
                return Math.log(d) + C3300oO0OO0oO.OooO0O0;
            }
            d *= (double) 2;
            dSqrt = ((double) 1) / d;
        }
        return Math.log(d + dSqrt);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOOOo(float f) {
        return (float) OooOOOO(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOOo(float f) {
        return (float) Math.atan(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooOOo0(double d) {
        return Math.atan(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooOOoo(double d, double d2) {
        return Math.atan2(d, d2);
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final float OooOo(float f) {
        return (float) Math.cbrt(f);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final double OooOo0(double d) {
        if (Math.abs(d) < C3300oO0OO0oO.OooO0o0) {
            return Math.abs(d) > C3300oO0OO0oO.OooO0Oo ? d + (((d * d) * d) / ((double) 3)) : d;
        }
        double d2 = 1;
        return Math.log((d2 + d) / (d2 - d)) / ((double) 2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOo00(float f, float f2) {
        return (float) Math.atan2(f, f2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOo0O(float f) {
        return (float) OooOo0(f);
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final double OooOo0o(double d) {
        return Math.cbrt(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOoO(float f) {
        return (float) Math.ceil(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooOoO0(double d) {
        return Math.ceil(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooOoOO(double d) {
        return Math.cos(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooOoo(double d) {
        return Math.cosh(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOoo0(float f) {
        return (float) Math.cos(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooOooO(float f) {
        return (float) Math.cosh(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooOooo(double d) {
        return Math.exp(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double Oooo0(double d) {
        return Math.floor(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float Oooo000(float f) {
        return (float) Math.exp(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double Oooo00O(double d) {
        return Math.expm1(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float Oooo00o(float f) {
        return (float) Math.expm1(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float Oooo0O0(float f) {
        return (float) Math.floor(f);
    }

    public static final double Oooo0OO(double d) {
        return Math.abs(d);
    }

    public static final int Oooo0o(int i) {
        return Math.abs(i);
    }

    public static final float Oooo0o0(float f) {
        return Math.abs(f);
    }

    public static final long Oooo0oO(long j) {
        return Math.abs(j);
    }

    public static final float OoooO(float f) {
        return Math.signum(f);
    }

    public static final double OoooO0O(double d) {
        return Math.signum(d);
    }

    public static int OoooOO0(int i) {
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    public static final double OoooOoo(double d) {
        return Math.ulp(d);
    }

    public static final float Ooooo00(float f) {
        return Math.ulp(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OooooOO(double d, double d2) {
        return Math.hypot(d, d2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float OooooOo(float f, float f2) {
        return (float) Math.hypot(f, f2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float Oooooo(float f) {
        return (float) Math.log(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double Oooooo0(double d) {
        return Math.log(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double OoooooO(double d) {
        return Math.log1p(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float Ooooooo(float f) {
        return (float) Math.log1p(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0000(float f) {
        return Math.signum(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o00000(float f, float f2) {
        return (float) Math.pow(f, f2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o000000(float f) {
        return Math.nextUp(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o000000O(double d, double d2) {
        return Math.pow(d, d2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o000000o(double d, int i) {
        return Math.pow(d, i);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o00000O(double d) {
        return Math.rint(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o00000O0(float f, int i) {
        return (float) Math.pow(f, i);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o00000OO(float f) {
        return (float) Math.rint(f);
    }

    @InterfaceC5048qt(version = "1.2")
    public static int o00000Oo(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final int o00000o0(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final long o00000oO(float f) {
        return o0000Ooo(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o00000oo(double d) {
        return Math.signum(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0000O(double d) {
        return Math.tan(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0000O0(float f) {
        return (float) Math.sinh(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0000O00(double d) {
        return Math.sin(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0000O0O(double d) {
        return Math.sqrt(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0000OO(double d) {
        return Math.tanh(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0000OO0(float f) {
        return (float) Math.tan(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0000OOO(float f) {
        return (float) Math.tanh(f);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final double o0000OOo(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            return d;
        }
        return d > 0.0d ? Math.floor(d) : Math.ceil(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0000Oo(double d, double d2) {
        return Math.copySign(d, d2);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final float o0000Oo0(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return f;
        }
        return (float) (f > 0.0f ? Math.floor(f) : Math.ceil(f));
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0000OoO(double d, int i) {
        return Math.copySign(d, i);
    }

    @InterfaceC5048qt(version = "1.2")
    public static long o0000Ooo(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0000o0(float f, float f2) {
        return Math.copySign(f, f2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0000o0O(float f, int i) {
        return Math.copySign(f, i);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0000oO(double d) {
        return Math.sinh(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0000oo(float f) {
        return (float) Math.sin(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o000OO(float f) {
        return (float) Math.sqrt(f);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o000OOo(double d) {
        return Math.nextUp(d);
    }

    public static int o000oOoO(long j) {
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o00O0O(double d) {
        return Math.log10(d);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o00Oo0(float f) {
        return (float) Math.log10(f);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final double o00Ooo(double d) {
        return Math.log(d) / C3300oO0OO0oO.OooO0O0;
    }

    @InterfaceC5048qt(version = "1.2")
    public static final float o00o0O(float f) {
        return (float) (Math.log(f) / C3300oO0OO0oO.OooO0O0);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final long o00oO0O(long j, long j2) {
        return Math.max(j, j2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final int o00oO0o(int i, int i2) {
        return Math.max(i, i2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o00ooo(double d, double d2) {
        return Math.max(d, d2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0O0O00(float f, float f2) {
        return Math.nextAfter(f, f2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0OO00O(float f) {
        return Math.nextAfter(f, Double.NEGATIVE_INFINITY);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final long o0OOO0o(long j, long j2) {
        return Math.min(j, j2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0Oo0oo(double d) {
        return Math.nextAfter(d, Double.NEGATIVE_INFINITY);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final double o0OoOo0(double d, double d2) {
        if (d2 <= 0.0d || d2 == 1.0d) {
            return Double.NaN;
        }
        return Math.log(d) / Math.log(d2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double o0ooOO0(double d, double d2) {
        return Math.min(d, d2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float o0ooOOo(float f, float f2) {
        return Math.min(f, f2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final int o0ooOoO(int i, int i2) {
        return Math.min(i, i2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final float oo000o(float f, float f2) {
        return Math.max(f, f2);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final double oo0o0Oo(double d, double d2) {
        return Math.nextAfter(d, d2);
    }

    @InterfaceC5048qt(version = "1.2")
    public static final float ooOO(float f, float f2) {
        if (f2 <= 0.0f || f2 == 1.0f) {
            return Float.NaN;
        }
        return (float) (Math.log(f) / Math.log(f2));
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void Oooo(float f) {
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void Oooo0oo(double d) {
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void OoooO0(long j) {
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void OoooO00(int i) {
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void OoooOOO(double d) {
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void OoooOOo(float f) {
    }

    @InterfaceC5048qt(version = "1.2")
    public static /* synthetic */ void OoooOo0(int i) {
    }

    @InterfaceC5048qt(version = "1.2")
    public static /* synthetic */ void OoooOoO(long j) {
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void Ooooo0o(double d) {
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void OooooO0(float f) {
    }
}
