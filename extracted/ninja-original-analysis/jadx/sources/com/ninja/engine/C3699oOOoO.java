package com.ninja.engine;

import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3699oOOoO {
    public static final String OooO0OO = "cubic(0.4, 0.0, 0.2, 1)";
    public static final String OooO0Oo = "cubic(0.4, 0.05, 0.8, 0.7)";
    public static final String OooO0o = "cubic(1, 1, 0, 0)";
    public static final String OooO0o0 = "cubic(0.0, 0.0, 0.2, 0.95)";
    public static final String OooO0oO = "cubic(0.36, 0, 0.66, -0.56)";
    public static final String OooO0oo = "cubic(0.34, 1.56, 0.64, 1)";
    public static final String OooOOO = "overshoot";
    public static final String OooOOO0 = "anticipate";
    public String OooO00o = "identity";
    public static C3699oOOoO OooO0O0 = new C3699oOOoO();
    public static final String OooOO0O = "standard";
    public static final String OooOO0 = "accelerate";
    public static final String OooO = "decelerate";
    public static final String OooOO0o = "linear";
    public static String[] OooOOOO = {OooOO0O, OooOO0, OooO, OooOO0o};

    /* JADX INFO: renamed from: com.ninja.engine.oOOoO$OooO00o */
    public static class OooO00o extends C3699oOOoO {
        public static double OooOo0 = 1.0E-4d;
        public static double OooOo00 = 0.01d;
        public double OooOOOo;
        public double OooOOo;
        public double OooOOo0;
        public double OooOOoo;

        public OooO00o(double d, double d2, double d3, double d4) {
            OooO0oo(d, d2, d3, d4);
        }

        @Override // com.ninja.engine.C3699oOOoO
        public double OooO00o(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > OooOo00) {
                d2 *= 0.5d;
                d3 = OooO0o(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double dOooO0o = OooO0o(d4);
            double d5 = d3 + d2;
            double dOooO0o2 = OooO0o(d5);
            double dOooO0oO = OooO0oO(d4);
            return (((OooO0oO(d5) - dOooO0oO) * (d - dOooO0o)) / (dOooO0o2 - dOooO0o)) + dOooO0oO;
        }

        @Override // com.ninja.engine.C3699oOOoO
        public double OooO0O0(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > OooOo0) {
                d2 *= 0.5d;
                d3 = OooO0o(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (OooO0oO(d5) - OooO0oO(d4)) / (OooO0o(d5) - OooO0o(d4));
        }

        public final double OooO0Oo(double d) {
            double d2 = 1.0d - d;
            double d3 = this.OooOOOo;
            double d4 = this.OooOOo;
            return (d2 * 3.0d * d2 * d3) + (d2 * 6.0d * d * (d4 - d3)) + (3.0d * d * d * (1.0d - d4));
        }

        public final double OooO0o(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.OooOOOo * d2 * d3 * d) + (this.OooOOo * d3 * d * d) + (d * d * d);
        }

        public final double OooO0o0(double d) {
            double d2 = 1.0d - d;
            double d3 = this.OooOOo0;
            double d4 = this.OooOOoo;
            return (d2 * 3.0d * d2 * d3) + (d2 * 6.0d * d * (d4 - d3)) + (3.0d * d * d * (1.0d - d4));
        }

        public final double OooO0oO(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.OooOOo0 * d2 * d3 * d) + (this.OooOOoo * d3 * d * d) + (d * d * d);
        }

        public void OooO0oo(double d, double d2, double d3, double d4) {
            this.OooOOOo = d;
            this.OooOOo0 = d2;
            this.OooOOo = d3;
            this.OooOOoo = d4;
        }

        public OooO00o(String str) {
            this.OooO00o = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.OooOOOo = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i);
            this.OooOOo0 = Double.parseDouble(str.substring(i, iIndexOf3).trim());
            int i2 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i2);
            this.OooOOo = Double.parseDouble(str.substring(i2, iIndexOf4).trim());
            int i3 = iIndexOf4 + 1;
            this.OooOOoo = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }
    }

    public static C3699oOOoO OooO0OO(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new OooO00o(str);
        }
        if (str.startsWith("spline")) {
            return new C5380vv(str);
        }
        if (str.startsWith("Schlick")) {
            return new C0816No(str);
        }
        switch (str) {
            case "accelerate":
                return new OooO00o(OooO0Oo);
            case "decelerate":
                return new OooO00o(OooO0o0);
            case "anticipate":
                return new OooO00o(OooO0oO);
            case "linear":
                return new OooO00o(OooO0o);
            case "overshoot":
                return new OooO00o(OooO0oo);
            case "standard":
                return new OooO00o(OooO0OO);
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(OooOOOO));
                return OooO0O0;
        }
    }

    public double OooO0O0(double d) {
        return 1.0d;
    }

    public String toString() {
        return this.OooO00o;
    }

    public double OooO00o(double d) {
        return d;
    }
}
