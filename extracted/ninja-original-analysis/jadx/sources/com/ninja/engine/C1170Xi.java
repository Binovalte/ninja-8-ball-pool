package com.ninja.engine;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C1170Xi implements InterfaceC1051Si {
    public static final int OooO = 35937;
    public static final int OooO0oO = 5;
    public static final int OooO0oo = 33;
    public int[] OooO00o;
    public int[] OooO0O0;
    public int[] OooO0OO;
    public int[] OooO0Oo;
    public OooO0O0[] OooO0o;
    public double[] OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.Xi$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC1171OooO0Oo.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC1171OooO0Oo.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC1171OooO0Oo.GREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC1171OooO0Oo.BLUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Xi$OooO0O0 */
    public static final class OooO0O0 {
        public int OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;

        public OooO0O0() {
            this.OooO00o = 0;
            this.OooO0O0 = 0;
            this.OooO0OO = 0;
            this.OooO0Oo = 0;
            this.OooO0o0 = 0;
            this.OooO0o = 0;
            this.OooO0oO = 0;
        }

        public /* synthetic */ OooO0O0(OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Xi$OooO0OO */
    public static final class OooO0OO {
        public int OooO00o;

        public OooO0OO(int i, int i2) {
            this.OooO00o = i2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Xi$OooO0Oo, reason: case insensitive filesystem */
    public enum EnumC1171OooO0Oo {
        RED,
        GREEN,
        BLUE
    }

    /* JADX INFO: renamed from: com.ninja.engine.Xi$OooO0o0, reason: case insensitive filesystem */
    public static final class C1172OooO0o0 {
        public int OooO00o;
        public double OooO0O0;

        public C1172OooO0o0(int i, double d) {
            this.OooO00o = i;
            this.OooO0O0 = d;
        }
    }

    public static int OooO0O0(OooO0O0 oooO0O0, EnumC1171OooO0Oo enumC1171OooO0Oo, int[] iArr) {
        int i;
        int i2;
        int i3 = OooO00o.OooO00o[enumC1171OooO0Oo.ordinal()];
        if (i3 == 1) {
            i = (-iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0Oo, oooO0O0.OooO0o)]) + iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0Oo, oooO0O0.OooO0o0)] + iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o)];
            i2 = iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o0)];
        } else if (i3 == 2) {
            i = (-iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0o)]) + iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0o0)] + iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o)];
            i2 = iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o0)];
        } else {
            if (i3 != 3) {
                throw new IllegalArgumentException("unexpected direction " + enumC1171OooO0Oo);
            }
            i = (-iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0Oo, oooO0O0.OooO0o0)]) + iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0o0)] + iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0Oo, oooO0O0.OooO0o0)];
            i2 = iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o0)];
        }
        return i - i2;
    }

    public static int OooO0oo(int i, int i2, int i3) {
        return (i << 10) + (i << 6) + i + (i2 << 5) + i2 + i3;
    }

    public static int OooOO0(OooO0O0 oooO0O0, EnumC1171OooO0Oo enumC1171OooO0Oo, int i, int[] iArr) {
        int i2;
        int i3;
        int i4 = OooO00o.OooO00o[enumC1171OooO0Oo.ordinal()];
        if (i4 == 1) {
            i2 = (iArr[OooO0oo(i, oooO0O0.OooO0Oo, oooO0O0.OooO0o)] - iArr[OooO0oo(i, oooO0O0.OooO0Oo, oooO0O0.OooO0o0)]) - iArr[OooO0oo(i, oooO0O0.OooO0OO, oooO0O0.OooO0o)];
            i3 = iArr[OooO0oo(i, oooO0O0.OooO0OO, oooO0O0.OooO0o0)];
        } else if (i4 == 2) {
            i2 = (iArr[OooO0oo(oooO0O0.OooO0O0, i, oooO0O0.OooO0o)] - iArr[OooO0oo(oooO0O0.OooO0O0, i, oooO0O0.OooO0o0)]) - iArr[OooO0oo(oooO0O0.OooO00o, i, oooO0O0.OooO0o)];
            i3 = iArr[OooO0oo(oooO0O0.OooO00o, i, oooO0O0.OooO0o0)];
        } else {
            if (i4 != 3) {
                throw new IllegalArgumentException("unexpected direction " + enumC1171OooO0Oo);
            }
            i2 = (iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0Oo, i)] - iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0OO, i)]) - iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0Oo, i)];
            i3 = iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, i)];
        }
        return i2 + i3;
    }

    public static int OooOO0o(OooO0O0 oooO0O0, int[] iArr) {
        return ((((((iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0Oo, oooO0O0.OooO0o)] - iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0Oo, oooO0O0.OooO0o0)]) - iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0o)]) + iArr[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0o0)]) - iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0Oo, oooO0O0.OooO0o)]) + iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0Oo, oooO0O0.OooO0o0)]) + iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o)]) - iArr[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o0)];
    }

    public C1172OooO0o0 OooO(OooO0O0 oooO0O0, EnumC1171OooO0Oo enumC1171OooO0Oo, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        C1170Xi c1170Xi = this;
        OooO0O0 oooO0O1 = oooO0O0;
        EnumC1171OooO0Oo enumC1171OooO0Oo2 = enumC1171OooO0Oo;
        int iOooO0O0 = OooO0O0(oooO0O1, enumC1171OooO0Oo2, c1170Xi.OooO0O0);
        int iOooO0O1 = OooO0O0(oooO0O1, enumC1171OooO0Oo2, c1170Xi.OooO0OO);
        int iOooO0O2 = OooO0O0(oooO0O1, enumC1171OooO0Oo2, c1170Xi.OooO0Oo);
        int iOooO0O3 = OooO0O0(oooO0O1, enumC1171OooO0Oo2, c1170Xi.OooO00o);
        double d = 0.0d;
        int i8 = -1;
        int i9 = i;
        while (i9 < i2) {
            int iOooOO0 = OooOO0(oooO0O1, enumC1171OooO0Oo2, i9, c1170Xi.OooO0O0) + iOooO0O0;
            int iOooOO1 = OooOO0(oooO0O1, enumC1171OooO0Oo2, i9, c1170Xi.OooO0OO) + iOooO0O1;
            int iOooOO2 = OooOO0(oooO0O1, enumC1171OooO0Oo2, i9, c1170Xi.OooO0Oo) + iOooO0O2;
            int iOooOO3 = OooOO0(oooO0O1, enumC1171OooO0Oo2, i9, c1170Xi.OooO00o) + iOooO0O3;
            if (iOooOO3 == 0) {
                i7 = iOooO0O0;
            } else {
                i7 = iOooO0O0;
                double d2 = ((double) (((iOooOO0 * iOooOO0) + (iOooOO1 * iOooOO1)) + (iOooOO2 * iOooOO2))) / ((double) iOooOO3);
                int i10 = i3 - iOooOO0;
                int i11 = i4 - iOooOO1;
                int i12 = i5 - iOooOO2;
                int i13 = i6 - iOooOO3;
                if (i13 != 0) {
                    double d3 = d2 + (((double) (((i10 * i10) + (i11 * i11)) + (i12 * i12))) / ((double) i13));
                    if (d3 > d) {
                        d = d3;
                        i8 = i9;
                    }
                }
            }
            i9++;
            c1170Xi = this;
            oooO0O1 = oooO0O0;
            enumC1171OooO0Oo2 = enumC1171OooO0Oo;
            iOooO0O0 = i7;
        }
        return new C1172OooO0o0(i8, d);
    }

    @Override // com.ninja.engine.InterfaceC1051Si
    public C1125Vi OooO00o(int[] iArr, int i) {
        OooO0OO(new C1101Ui().OooO00o(iArr, i).OooO00o);
        OooO0o0();
        List<Integer> listOooO0o = OooO0o(OooO0Oo(i).OooO00o);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Integer num : listOooO0o) {
            num.intValue();
            linkedHashMap.put(num, 0);
        }
        return new C1125Vi(linkedHashMap);
    }

    public void OooO0OO(Map<Integer, Integer> map) {
        this.OooO00o = new int[OooO];
        this.OooO0O0 = new int[OooO];
        this.OooO0OO = new int[OooO];
        this.OooO0Oo = new int[OooO];
        this.OooO0o0 = new double[OooO];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int iOooOOo0 = C3171oO000o.OooOOo0(iIntValue);
            int iOooO = C3171oO000o.OooO(iIntValue);
            int iOooO0oO = C3171oO000o.OooO0oO(iIntValue);
            int iOooO0oo = OooO0oo((iOooOOo0 >> 3) + 1, (iOooO >> 3) + 1, (iOooO0oO >> 3) + 1);
            int[] iArr = this.OooO00o;
            iArr[iOooO0oo] = iArr[iOooO0oo] + iIntValue2;
            int[] iArr2 = this.OooO0O0;
            iArr2[iOooO0oo] = iArr2[iOooO0oo] + (iOooOOo0 * iIntValue2);
            int[] iArr3 = this.OooO0OO;
            iArr3[iOooO0oo] = iArr3[iOooO0oo] + (iOooO * iIntValue2);
            int[] iArr4 = this.OooO0Oo;
            iArr4[iOooO0oo] = iArr4[iOooO0oo] + (iOooO0oO * iIntValue2);
            double[] dArr = this.OooO0o0;
            dArr[iOooO0oo] = dArr[iOooO0oo] + ((double) (iIntValue2 * ((iOooOOo0 * iOooOOo0) + (iOooO * iOooO) + (iOooO0oO * iOooO0oO))));
        }
    }

    public OooO0OO OooO0Oo(int i) {
        int i2;
        this.OooO0o = new OooO0O0[i];
        for (int i3 = 0; i3 < i; i3++) {
            this.OooO0o[i3] = new OooO0O0(null);
        }
        double[] dArr = new double[i];
        OooO0O0 oooO0O0 = this.OooO0o[0];
        oooO0O0.OooO0O0 = 32;
        oooO0O0.OooO0Oo = 32;
        oooO0O0.OooO0o = 32;
        int i4 = 1;
        int i5 = 0;
        while (i4 < i) {
            OooO0O0[] oooO0O0Arr = this.OooO0o;
            if (OooO0oO(oooO0O0Arr[i5], oooO0O0Arr[i4]).booleanValue()) {
                OooO0O0 oooO0O1 = this.OooO0o[i5];
                dArr[i5] = oooO0O1.OooO0oO > 1 ? OooOO0O(oooO0O1) : 0.0d;
                OooO0O0 oooO0O2 = this.OooO0o[i4];
                dArr[i4] = oooO0O2.OooO0oO > 1 ? OooOO0O(oooO0O2) : 0.0d;
            } else {
                dArr[i5] = 0.0d;
                i4--;
            }
            double d = dArr[0];
            int i6 = 0;
            for (int i7 = 1; i7 <= i4; i7++) {
                double d2 = dArr[i7];
                if (d2 > d) {
                    i6 = i7;
                    d = d2;
                }
            }
            if (d <= 0.0d) {
                i2 = i4 + 1;
                return new OooO0OO(i, i2);
            }
            i4++;
            i5 = i6;
        }
        i2 = i;
        return new OooO0OO(i, i2);
    }

    public List<Integer> OooO0o(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            OooO0O0 oooO0O0 = this.OooO0o[i2];
            int iOooOO0o = OooOO0o(oooO0O0, this.OooO00o);
            if (iOooOO0o > 0) {
                int iOooOO0o2 = OooOO0o(oooO0O0, this.OooO0O0) / iOooOO0o;
                int iOooOO0o3 = OooOO0o(oooO0O0, this.OooO0OO) / iOooOO0o;
                arrayList.add(Integer.valueOf(((OooOO0o(oooO0O0, this.OooO0Oo) / iOooOO0o) & 255) | ((iOooOO0o2 & 255) << 16) | C1864jG.OooOoO0 | ((iOooOO0o3 & 255) << 8)));
            }
        }
        return arrayList;
    }

    public void OooO0o0() {
        int i = 1;
        while (true) {
            int i2 = 33;
            if (i >= 33) {
                return;
            }
            int[] iArr = new int[33];
            int[] iArr2 = new int[33];
            int[] iArr3 = new int[33];
            int[] iArr4 = new int[33];
            double[] dArr = new double[33];
            int i3 = 1;
            while (i3 < i2) {
                int i4 = 0;
                double d = 0.0d;
                int i5 = 1;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i5 < i2) {
                    int iOooO0oo = OooO0oo(i, i3, i5);
                    int i9 = i4 + this.OooO00o[iOooO0oo];
                    i6 += this.OooO0O0[iOooO0oo];
                    i7 += this.OooO0OO[iOooO0oo];
                    i8 += this.OooO0Oo[iOooO0oo];
                    d += this.OooO0o0[iOooO0oo];
                    iArr[i5] = iArr[i5] + i9;
                    iArr2[i5] = iArr2[i5] + i6;
                    iArr3[i5] = iArr3[i5] + i7;
                    iArr4[i5] = iArr4[i5] + i8;
                    dArr[i5] = dArr[i5] + d;
                    int iOooO0oo2 = OooO0oo(i - 1, i3, i5);
                    int[] iArr5 = this.OooO00o;
                    iArr5[iOooO0oo] = iArr5[iOooO0oo2] + iArr[i5];
                    int[] iArr6 = this.OooO0O0;
                    iArr6[iOooO0oo] = iArr6[iOooO0oo2] + iArr2[i5];
                    int[] iArr7 = this.OooO0OO;
                    iArr7[iOooO0oo] = iArr7[iOooO0oo2] + iArr3[i5];
                    int[] iArr8 = this.OooO0Oo;
                    iArr8[iOooO0oo] = iArr8[iOooO0oo2] + iArr4[i5];
                    double[] dArr2 = this.OooO0o0;
                    dArr2[iOooO0oo] = dArr2[iOooO0oo2] + dArr[i5];
                    i5++;
                    i4 = i9;
                    i2 = 33;
                }
                i3++;
                i2 = 33;
            }
            i++;
        }
    }

    public Boolean OooO0oO(OooO0O0 oooO0O0, OooO0O0 oooO0O1) {
        int i;
        int i2;
        int iOooOO0o = OooOO0o(oooO0O0, this.OooO0O0);
        int iOooOO0o2 = OooOO0o(oooO0O0, this.OooO0OO);
        int iOooOO0o3 = OooOO0o(oooO0O0, this.OooO0Oo);
        int iOooOO0o4 = OooOO0o(oooO0O0, this.OooO00o);
        EnumC1171OooO0Oo enumC1171OooO0Oo = EnumC1171OooO0Oo.RED;
        C1172OooO0o0 c1172OooO0o0OooO = OooO(oooO0O0, enumC1171OooO0Oo, oooO0O0.OooO00o + 1, oooO0O0.OooO0O0, iOooOO0o, iOooOO0o2, iOooOO0o3, iOooOO0o4);
        EnumC1171OooO0Oo enumC1171OooO0Oo2 = EnumC1171OooO0Oo.GREEN;
        C1172OooO0o0 c1172OooO0o0OooO2 = OooO(oooO0O0, enumC1171OooO0Oo2, oooO0O0.OooO0OO + 1, oooO0O0.OooO0Oo, iOooOO0o, iOooOO0o2, iOooOO0o3, iOooOO0o4);
        EnumC1171OooO0Oo enumC1171OooO0Oo3 = EnumC1171OooO0Oo.BLUE;
        C1172OooO0o0 c1172OooO0o0OooO3 = OooO(oooO0O0, enumC1171OooO0Oo3, oooO0O0.OooO0o0 + 1, oooO0O0.OooO0o, iOooOO0o, iOooOO0o2, iOooOO0o3, iOooOO0o4);
        double d = c1172OooO0o0OooO.OooO0O0;
        double d2 = c1172OooO0o0OooO2.OooO0O0;
        double d3 = c1172OooO0o0OooO3.OooO0O0;
        if (d < d2 || d < d3) {
            enumC1171OooO0Oo = (d2 < d || d2 < d3) ? enumC1171OooO0Oo3 : enumC1171OooO0Oo2;
        } else if (c1172OooO0o0OooO.OooO00o < 0) {
            return Boolean.FALSE;
        }
        oooO0O1.OooO0O0 = oooO0O0.OooO0O0;
        oooO0O1.OooO0Oo = oooO0O0.OooO0Oo;
        oooO0O1.OooO0o = oooO0O0.OooO0o;
        int i3 = OooO00o.OooO00o[enumC1171OooO0Oo.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                i = c1172OooO0o0OooO2.OooO00o;
                oooO0O0.OooO0Oo = i;
                oooO0O1.OooO00o = oooO0O0.OooO00o;
            } else if (i3 == 3) {
                i2 = c1172OooO0o0OooO3.OooO00o;
                oooO0O0.OooO0o = i2;
                oooO0O1.OooO00o = oooO0O0.OooO00o;
                oooO0O1.OooO0OO = oooO0O0.OooO0OO;
                oooO0O1.OooO0o0 = i2;
            }
            oooO0O0.OooO0oO = (oooO0O0.OooO0O0 - oooO0O0.OooO00o) * (oooO0O0.OooO0Oo - oooO0O0.OooO0OO) * (oooO0O0.OooO0o - oooO0O0.OooO0o0);
            oooO0O1.OooO0oO = (oooO0O1.OooO0O0 - oooO0O1.OooO00o) * (oooO0O1.OooO0Oo - oooO0O1.OooO0OO) * (oooO0O1.OooO0o - oooO0O1.OooO0o0);
            return Boolean.TRUE;
        }
        int i4 = c1172OooO0o0OooO.OooO00o;
        oooO0O0.OooO0O0 = i4;
        oooO0O1.OooO00o = i4;
        i = oooO0O0.OooO0OO;
        oooO0O1.OooO0OO = i;
        i2 = oooO0O0.OooO0o0;
        oooO0O1.OooO0o0 = i2;
        oooO0O0.OooO0oO = (oooO0O0.OooO0O0 - oooO0O0.OooO00o) * (oooO0O0.OooO0Oo - oooO0O0.OooO0OO) * (oooO0O0.OooO0o - oooO0O0.OooO0o0);
        oooO0O1.OooO0oO = (oooO0O1.OooO0O0 - oooO0O1.OooO00o) * (oooO0O1.OooO0Oo - oooO0O1.OooO0OO) * (oooO0O1.OooO0o - oooO0O1.OooO0o0);
        return Boolean.TRUE;
    }

    public double OooOO0O(OooO0O0 oooO0O0) {
        int iOooOO0o = OooOO0o(oooO0O0, this.OooO0O0);
        int iOooOO0o2 = OooOO0o(oooO0O0, this.OooO0OO);
        int iOooOO0o3 = OooOO0o(oooO0O0, this.OooO0Oo);
        return (((((((this.OooO0o0[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0Oo, oooO0O0.OooO0o)] - this.OooO0o0[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0Oo, oooO0O0.OooO0o0)]) - this.OooO0o0[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0o)]) + this.OooO0o0[OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0o0)]) - this.OooO0o0[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0Oo, oooO0O0.OooO0o)]) + this.OooO0o0[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0Oo, oooO0O0.OooO0o0)]) + this.OooO0o0[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o)]) - this.OooO0o0[OooO0oo(oooO0O0.OooO00o, oooO0O0.OooO0OO, oooO0O0.OooO0o0)]) - (((double) (((iOooOO0o * iOooOO0o) + (iOooOO0o2 * iOooOO0o2)) + (iOooOO0o3 * iOooOO0o3))) / ((double) OooOO0o(oooO0O0, this.OooO00o)));
    }
}
