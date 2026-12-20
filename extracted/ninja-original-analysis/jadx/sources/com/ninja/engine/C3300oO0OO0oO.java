package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0OO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3300oO0OO0oO {

    @InterfaceC1993ka
    public static final C3300oO0OO0oO OooO00o = new C3300oO0OO0oO();

    @InterfaceC4816oooOoo0
    public static final double OooO0O0 = Math.log(2.0d);

    @InterfaceC4816oooOoo0
    public static final double OooO0OO;

    @InterfaceC4816oooOoo0
    public static final double OooO0Oo;

    @InterfaceC4816oooOoo0
    public static final double OooO0o;

    @InterfaceC4816oooOoo0
    public static final double OooO0o0;

    @InterfaceC4816oooOoo0
    public static final double OooO0oO;

    static {
        double dUlp = Math.ulp(1.0d);
        OooO0OO = dUlp;
        double dSqrt = Math.sqrt(dUlp);
        OooO0Oo = dSqrt;
        double dSqrt2 = Math.sqrt(dSqrt);
        OooO0o0 = dSqrt2;
        double d = 1;
        OooO0o = d / dSqrt;
        OooO0oO = d / dSqrt2;
    }
}
