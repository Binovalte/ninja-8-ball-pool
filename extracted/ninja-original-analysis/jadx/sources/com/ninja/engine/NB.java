package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    public static final float OooO = -0.10471976f;
    public static NB OooO0Oo = null;
    public static final int OooO0o = 1;
    public static final int OooO0o0 = 0;
    public static final float OooO0oO = 0.017453292f;
    public static final float OooO0oo = 9.0E-4f;
    public static final float OooOO0 = 0.0334196f;
    public static final float OooOO0O = 3.49066E-4f;
    public static final float OooOO0o = 5.236E-6f;
    public static final long OooOOO = 946728000000L;
    public static final float OooOOO0 = 0.4092797f;
    public long OooO00o;
    public long OooO0O0;
    public int OooO0OO;

    public static NB OooO0O0() {
        if (OooO0Oo == null) {
            OooO0Oo = new NB();
        }
        return OooO0Oo;
    }

    public void OooO00o(long j, double d, double d2) {
        float f = (j - OooOOO) / 8.64E7f;
        float f2 = (0.01720197f * f) + 6.24006f;
        double d3 = f2;
        double dSin = (Math.sin(d3) * 0.03341960161924362d) + d3 + (Math.sin(2.0f * f2) * 3.4906598739326E-4d) + (Math.sin(f2 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d4 = (-d2) / 360.0d;
        double dRound = ((double) (Math.round(((double) (f - 9.0E-4f)) - d4) + 9.0E-4f)) + d4 + (Math.sin(d3) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d5 = 0.01745329238474369d * d;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d5) * Math.sin(dAsin))) / (Math.cos(d5) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.OooO0OO = 1;
        } else {
            if (dSin2 > -1.0d) {
                double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
                this.OooO00o = Math.round((dRound + dAcos) * 8.64E7d) + OooOOO;
                long jRound = Math.round((dRound - dAcos) * 8.64E7d) + OooOOO;
                this.OooO0O0 = jRound;
                if (jRound >= j || this.OooO00o <= j) {
                    this.OooO0OO = 1;
                    return;
                } else {
                    this.OooO0OO = 0;
                    return;
                }
            }
            this.OooO0OO = 0;
        }
        this.OooO00o = -1L;
        this.OooO0O0 = -1L;
    }
}
