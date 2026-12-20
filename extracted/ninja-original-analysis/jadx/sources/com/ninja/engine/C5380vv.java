package com.ninja.engine;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.vv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5380vv extends C3699oOOoO {
    public static final boolean OooOOo0 = false;
    public R6 OooOOOo;

    public C5380vv(String str) {
        this.OooO00o = str;
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i = 0;
        while (iIndexOf2 != -1) {
            dArr[i] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i++;
        }
        dArr[i] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        this.OooOOOo = OooO0o0(Arrays.copyOf(dArr, i + 1));
    }

    public static R6 OooO0Oo(String str) {
        String[] strArrSplit = str.split("\\s+");
        int length = strArrSplit.length;
        double[] dArr = new double[length];
        for (int i = 0; i < length; i++) {
            dArr[i] = Double.parseDouble(strArrSplit[i]);
        }
        return OooO0o0(dArr);
    }

    public static R6 OooO0o0(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i = 0; i < dArr.length; i++) {
            double d2 = dArr[i];
            int i2 = i + length2;
            dArr2[i2][0] = d2;
            double d3 = ((double) i) * d;
            dArr3[i2] = d3;
            if (i > 0) {
                int i3 = (length2 * 2) + i;
                dArr2[i3][0] = d2 + 1.0d;
                dArr3[i3] = d3 + 1.0d;
                int i4 = i - 1;
                dArr2[i4][0] = (d2 - 1.0d) - d;
                dArr3[i4] = (d3 - 1.0d) - d;
            }
        }
        R6 r6 = new R6(dArr3, dArr2);
        PrintStream printStream = System.out;
        printStream.println(" 0 " + r6.OooO0OO(0.0d, 0));
        printStream.println(" 1 " + r6.OooO0OO(1.0d, 0));
        return r6;
    }

    @Override // com.ninja.engine.C3699oOOoO
    public double OooO00o(double d) {
        return this.OooOOOo.OooO0OO(d, 0);
    }

    @Override // com.ninja.engine.C3699oOOoO
    public double OooO0O0(double d) {
        return this.OooOOOo.OooO0o(d, 0);
    }
}
