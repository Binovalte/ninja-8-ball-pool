package com.ninja.engine;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.Wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C1150Wi {
    public static final int OooO00o = 10;
    public static final double OooO0O0 = 3.0d;

    /* JADX INFO: renamed from: com.ninja.engine.Wi$OooO00o */
    public static final class OooO00o implements Comparable<OooO00o> {
        public int OooOOoo = -1;
        public double OooOo00 = -1.0d;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public int compareTo(OooO00o oooO00o) {
            return Double.valueOf(this.OooOo00).compareTo(Double.valueOf(oooO00o.OooOo00));
        }
    }

    public static Map<Integer, Integer> OooO00o(int[] iArr, int[] iArr2, int i) {
        int[] iArr3;
        int i2;
        int i3;
        Integer numValueOf;
        int iValueOf;
        int i4 = 1;
        Random random = new Random(272008L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        double[][] dArr = new double[iArr.length][];
        int[] iArr4 = new int[iArr.length];
        C5035qg c5035qg = new C5035qg();
        int i5 = 0;
        for (int i6 : iArr) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i6));
            if (num == null) {
                dArr[i5] = c5035qg.OooO0OO(i6);
                iArr4[i5] = i6;
                i5++;
                numValueOf = Integer.valueOf(i6);
                iValueOf = 1;
            } else {
                numValueOf = Integer.valueOf(i6);
                iValueOf = Integer.valueOf(num.intValue() + 1);
            }
            linkedHashMap.put(numValueOf, iValueOf);
        }
        int[] iArr5 = new int[i5];
        for (int i7 = 0; i7 < i5; i7++) {
            iArr5[i7] = ((Integer) linkedHashMap.get(Integer.valueOf(iArr4[i7]))).intValue();
        }
        int iMin = Math.min(i, i5);
        if (iArr2.length != 0) {
            iMin = Math.min(iMin, iArr2.length);
        }
        double[][] dArr2 = new double[iMin][];
        int i8 = 0;
        for (int i9 = 0; i9 < iArr2.length; i9++) {
            dArr2[i9] = c5035qg.OooO0OO(iArr2[i9]);
            i8++;
        }
        int i10 = iMin - i8;
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
            }
        }
        int[] iArr6 = new int[i5];
        for (int i12 = 0; i12 < i5; i12++) {
            iArr6[i12] = random.nextInt(iMin);
        }
        int[][] iArr7 = new int[iMin][];
        for (int i13 = 0; i13 < iMin; i13++) {
            iArr7[i13] = new int[iMin];
        }
        OooO00o[][] oooO00oArr = new OooO00o[iMin][];
        for (int i14 = 0; i14 < iMin; i14++) {
            oooO00oArr[i14] = new OooO00o[iMin];
            for (int i15 = 0; i15 < iMin; i15++) {
                oooO00oArr[i14][i15] = new OooO00o();
            }
        }
        int[] iArr8 = new int[iMin];
        int i16 = 0;
        while (true) {
            if (i16 >= 10) {
                iArr3 = iArr8;
                break;
            }
            int i17 = 0;
            while (i17 < iMin) {
                int i18 = i17 + 1;
                int i19 = i18;
                while (i19 < iMin) {
                    int[] iArr9 = iArr8;
                    double dOooO00o = c5035qg.OooO00o(dArr2[i17], dArr2[i19]);
                    OooO00o oooO00o = oooO00oArr[i19][i17];
                    oooO00o.OooOo00 = dOooO00o;
                    oooO00o.OooOOoo = i17;
                    OooO00o oooO00o2 = oooO00oArr[i17][i19];
                    oooO00o2.OooOo00 = dOooO00o;
                    oooO00o2.OooOOoo = i19;
                    i4 = 1;
                    i19++;
                    iArr8 = iArr9;
                    i16 = i16;
                }
                int[] iArr10 = iArr8;
                int i20 = i16;
                Arrays.sort(oooO00oArr[i17]);
                for (int i21 = 0; i21 < iMin; i21 += i4) {
                    iArr7[i17][i21] = oooO00oArr[i17][i21].OooOOoo;
                }
                iArr8 = iArr10;
                i16 = i20;
                i17 = i18;
            }
            int[] iArr11 = iArr8;
            int i22 = i16;
            int i23 = 0;
            int i24 = 0;
            while (i23 < i5) {
                double[] dArr3 = dArr[i23];
                int i25 = iArr6[i23];
                double dOooO00o2 = c5035qg.OooO00o(dArr3, dArr2[i25]);
                int[][] iArr12 = iArr7;
                double d = dOooO00o2;
                int i26 = -1;
                int i27 = 0;
                while (i27 < iMin) {
                    OooO00o[][] oooO00oArr2 = oooO00oArr;
                    int i28 = i5;
                    if (oooO00oArr[i25][i27].OooOo00 < 4.0d * dOooO00o2) {
                        double dOooO00o3 = c5035qg.OooO00o(dArr3, dArr2[i27]);
                        if (dOooO00o3 < d) {
                            d = dOooO00o3;
                            i26 = i27;
                        }
                    }
                    i27++;
                    i5 = i28;
                    oooO00oArr = oooO00oArr2;
                }
                OooO00o[][] oooO00oArr3 = oooO00oArr;
                int i29 = i5;
                if (i26 != -1 && Math.abs(Math.sqrt(d) - Math.sqrt(dOooO00o2)) > 3.0d) {
                    i24++;
                    iArr6[i23] = i26;
                }
                i23++;
                iArr7 = iArr12;
                i5 = i29;
                oooO00oArr = oooO00oArr3;
            }
            int[][] iArr13 = iArr7;
            OooO00o[][] oooO00oArr4 = oooO00oArr;
            int i30 = i5;
            if (i24 == 0 && i22 != 0) {
                iArr3 = iArr11;
                break;
            }
            double[] dArr4 = new double[iMin];
            double[] dArr5 = new double[iMin];
            double[] dArr6 = new double[iMin];
            char c = 0;
            Arrays.fill(iArr11, 0);
            int i31 = 0;
            while (true) {
                i2 = i30;
                if (i31 >= i2) {
                    break;
                }
                int i32 = iArr6[i31];
                double[] dArr7 = dArr[i31];
                int i33 = iArr5[i31];
                iArr11[i32] = iArr11[i32] + i33;
                double d2 = dArr4[i32];
                double d3 = dArr7[c];
                int[] iArr14 = iArr5;
                double d4 = i33;
                dArr4[i32] = d2 + (d3 * d4);
                dArr5[i32] = dArr5[i32] + (dArr7[1] * d4);
                dArr6[i32] = dArr6[i32] + (dArr7[2] * d4);
                i31++;
                iArr5 = iArr14;
                iArr6 = iArr6;
                c = 0;
                i30 = i2;
            }
            int[] iArr15 = iArr5;
            int[] iArr16 = iArr6;
            int i34 = 0;
            while (i34 < iMin) {
                int i35 = iArr11[i34];
                if (i35 == 0) {
                    dArr2[i34] = new double[]{0.0d, 0.0d, 0.0d};
                    i3 = 1;
                } else {
                    double d5 = i35;
                    double d6 = dArr4[i34] / d5;
                    double d7 = dArr5[i34] / d5;
                    double d8 = dArr6[i34] / d5;
                    double[] dArr8 = dArr2[i34];
                    dArr8[0] = d6;
                    i3 = 1;
                    dArr8[1] = d7;
                    dArr8[2] = d8;
                }
                i34 += i3;
            }
            i16 = i22 + 1;
            iArr5 = iArr15;
            iArr8 = iArr11;
            i5 = i2;
            iArr7 = iArr13;
            iArr6 = iArr16;
            oooO00oArr = oooO00oArr4;
            i4 = 1;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i36 = 0; i36 < iMin; i36++) {
            int i37 = iArr3[i36];
            if (i37 != 0) {
                int iOooO0O0 = c5035qg.OooO0O0(dArr2[i36]);
                if (!linkedHashMap2.containsKey(Integer.valueOf(iOooO0O0))) {
                    linkedHashMap2.put(Integer.valueOf(iOooO0O0), Integer.valueOf(i37));
                }
            }
        }
        return linkedHashMap2;
    }
}
