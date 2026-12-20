package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nFloatFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatFloatMap.kt\nandroidx/collection/MutableFloatFloatMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 FloatFloatMap.kt\nandroidx/collection/FloatFloatMap\n+ 5 FloatSet.kt\nandroidx/collection/FloatSet\n+ 6 FloatList.kt\nandroidx/collection/FloatList\n+ 7 FloatSet.kt\nandroidx/collection/FloatSetKt\n*L\n1#1,1047:1\n1037#1,2:1134\n1041#1,5:1142\n1037#1,2:1173\n1041#1,5:1181\n1037#1,2:1198\n1041#1,5:1206\n1037#1,2:1212\n1041#1,5:1220\n1#2:1048\n1672#3,6:1049\n1826#3:1065\n1688#3:1069\n1826#3:1087\n1688#3:1091\n1826#3:1112\n1688#3:1116\n1672#3,6:1136\n1672#3,6:1147\n1615#3:1156\n1619#3:1157\n1795#3,3:1158\n1809#3,3:1161\n1733#3:1164\n1721#3:1165\n1715#3:1166\n1728#3:1167\n1818#3:1168\n1682#3:1169\n1661#3:1170\n1680#3:1171\n1661#3:1172\n1672#3,6:1175\n1795#3,3:1186\n1826#3:1189\n1715#3:1190\n1685#3:1191\n1661#3:1192\n1615#3:1196\n1619#3:1197\n1672#3,6:1200\n1661#3:1211\n1672#3,6:1214\n1672#3,6:1225\n1672#3,6:1231\n385#4,4:1055\n357#4,6:1059\n367#4,3:1066\n370#4,2:1070\n389#4,2:1072\n373#4,6:1074\n391#4:1080\n357#4,6:1081\n367#4,3:1088\n370#4,9:1092\n262#5,4:1101\n232#5,7:1105\n243#5,3:1113\n246#5,2:1117\n266#5,2:1119\n249#5,6:1121\n268#5:1127\n253#6,6:1128\n849#7,3:1153\n849#7,3:1193\n*S KotlinDebug\n*F\n+ 1 FloatFloatMap.kt\nandroidx/collection/MutableFloatFloatMap\n*L\n875#1:1134,2\n875#1:1142,5\n933#1:1173,2\n933#1:1181,5\n1007#1:1198,2\n1007#1:1206,5\n1023#1:1212,2\n1023#1:1220,5\n711#1:1049,6\n789#1:1065\n789#1:1069\n828#1:1087\n828#1:1091\n855#1:1112\n855#1:1116\n875#1:1136,6\n885#1:1147,6\n899#1:1156\n900#1:1157\n907#1:1158,3\n908#1:1161,3\n909#1:1164\n910#1:1165\n910#1:1166\n914#1:1167\n917#1:1168\n926#1:1169\n926#1:1170\n932#1:1171\n932#1:1172\n933#1:1175,6\n948#1:1186,3\n949#1:1189\n951#1:1190\n1002#1:1191\n1002#1:1192\n1005#1:1196\n1007#1:1197\n1007#1:1200,6\n1021#1:1211\n1023#1:1214,6\n1038#1:1225,6\n1044#1:1231,6\n789#1:1055,4\n789#1:1059,6\n789#1:1066,3\n789#1:1070,2\n789#1:1072,2\n789#1:1074,6\n789#1:1080\n828#1:1081,6\n828#1:1088,3\n828#1:1092,9\n855#1:1101,4\n855#1:1105,7\n855#1:1113,3\n855#1:1117,2\n855#1:1119,2\n855#1:1121,6\n855#1:1127\n864#1:1128,6\n898#1:1153,3\n1004#1:1193,3\n*E\n"})
public final class Q7 extends AbstractC4006oOooooo {
    public int OooO0o;

    public Q7() {
        this(0, 1, null);
    }

    public final void Oooo() {
        this.OooO0o0 = 0;
        long[] jArr = this.OooO00o;
        if (jArr != C5431wo.OooO0o0) {
            C2602o0O000o0.o000o00(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.OooO00o;
            int i = this.OooO0Oo;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        OoooO();
    }

    public final void Oooo0oo() {
        if (this.OooO0Oo <= 8 || Long.compare(C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0o0) * 32) ^ Long.MIN_VALUE, C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0Oo) * 25) ^ Long.MIN_VALUE) > 0) {
            Ooooooo(C5431wo.OooOo0o(this.OooO0Oo));
        } else {
            Oooooo0();
        }
    }

    public final void OoooO() {
        this.OooO0o = C5431wo.OooOOOO(OooOOOO()) - this.OooO0o0;
    }

    public final int OoooO0(float f) {
        int iFloatToIntBits = Float.floatToIntBits(f) * C5431wo.OooOO0;
        int i = iFloatToIntBits ^ (iFloatToIntBits << 16);
        int i2 = i >>> 7;
        int i3 = i & 127;
        int i4 = this.OooO0Oo;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.OooO00o;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = i3;
            int i9 = i6;
            long j3 = j ^ (j2 * C5431wo.OooOO0O);
            for (long j4 = (~j3) & (j3 - C5431wo.OooOO0O) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.OooO0O0[iNumberOfTrailingZeros] == f) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j) << 6) & j & (-9187201950435737472L)) != 0) {
                int iOoooO00 = OoooO00(i2);
                if (this.OooO0o == 0 && ((this.OooO00o[iOoooO00 >> 3] >> ((iOoooO00 & 7) << 3)) & 255) != 254) {
                    Oooo0oo();
                    iOoooO00 = OoooO00(i2);
                }
                this.OooO0o0++;
                int i10 = this.OooO0o;
                long[] jArr2 = this.OooO00o;
                int i11 = iOoooO00 >> 3;
                long j5 = jArr2[i11];
                int i12 = (iOoooO00 & 7) << 3;
                this.OooO0o = i10 - (((j5 >> i12) & 255) == 128 ? 1 : 0);
                jArr2[i11] = (j5 & (~(255 << i12))) | (j2 << i12);
                int i13 = this.OooO0Oo;
                int i14 = ((iOoooO00 - 7) & i13) + (i13 & 7);
                int i15 = i14 >> 3;
                int i16 = (i14 & 7) << 3;
                jArr2[i15] = ((~(255 << i16)) & jArr2[i15]) | (j2 << i16);
                return ~iOoooO00;
            }
            i6 = i9 + 8;
            i5 = (i5 + i6) & i4;
        }
    }

    public final int OoooO00(int i) {
        int i2 = this.OooO0Oo;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.OooO00o;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final float OoooO0O(float f, @InterfaceC1993ka InterfaceC4236oo0OO00o<Float> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        int iOooO = OooO(f);
        if (iOooO >= 0) {
            return this.OooO0OO[iOooO];
        }
        float fFloatValue = interfaceC4236oo0OO00o.OooOO0O().floatValue();
        Ooooo0o(f, fFloatValue);
        return fFloatValue;
    }

    public final void OoooOO0(int i) {
        long[] jArr;
        if (i == 0) {
            jArr = C5431wo.OooO0o0;
        } else {
            jArr = new long[((i + 15) & (-8)) >> 3];
            C2602o0O000o0.o000o00(jArr, -9187201950435737472L, 0, 0, 6, null);
        }
        this.OooO00o = jArr;
        int i2 = i >> 3;
        long j = 255 << ((i & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        OoooO();
    }

    public final void OoooOOO(float f) {
        OooooOO(f);
    }

    public final void OoooOOo(@InterfaceC1993ka AbstractC4047oo0000o0 abstractC4047oo0000o0) {
        C4897ooooo0.OooOOOo(abstractC4047oo0000o0, C0269OooOOo.OooO0oo);
        float[] fArr = abstractC4047oo0000o0.OooO00o;
        int i = abstractC4047oo0000o0.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            OooooOO(fArr[i2]);
        }
    }

    public final void OoooOo0(@InterfaceC1993ka AbstractC4057oo000OOo abstractC4057oo000OOo) {
        C4897ooooo0.OooOOOo(abstractC4057oo000OOo, C0269OooOOo.OooO0oo);
        float[] fArr = abstractC4057oo000OOo.OooO0O0;
        long[] jArr = abstractC4057oo000OOo.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        OooooOO(fArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void OoooOoO(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, C0269OooOOo.OooO0oo);
        for (float f : fArr) {
            OooooOO(f);
        }
    }

    public final void OoooOoo(@InterfaceC1993ka AbstractC4006oOooooo abstractC4006oOooooo) {
        C4897ooooo0.OooOOOo(abstractC4006oOooooo, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OooooO0(abstractC4006oOooooo);
    }

    public final float Ooooo00(float f, float f2, float f3) {
        int iOoooO0 = OoooO0(f);
        if (iOoooO0 < 0) {
            iOoooO0 = ~iOoooO0;
        } else {
            f3 = this.OooO0OO[iOoooO0];
        }
        this.OooO0O0[iOoooO0] = f;
        this.OooO0OO[iOoooO0] = f2;
        return f3;
    }

    public final void Ooooo0o(float f, float f2) {
        o0OoOo0(f, f2);
    }

    public final void OooooO0(@InterfaceC1993ka AbstractC4006oOooooo abstractC4006oOooooo) {
        C4897ooooo0.OooOOOo(abstractC4006oOooooo, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        float[] fArr = abstractC4006oOooooo.OooO0O0;
        float[] fArr2 = abstractC4006oOooooo.OooO0OO;
        long[] jArr = abstractC4006oOooooo.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        o0OoOo0(fArr[i4], fArr2[i4]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void OooooOO(float f) {
        int iOooO = OooO(f);
        if (iOooO >= 0) {
            OoooooO(iOooO);
        }
    }

    public final boolean OooooOo(float f, float f2) {
        int iOooO = OooO(f);
        if (iOooO < 0 || this.OooO0OO[iOooO] != f2) {
            return false;
        }
        OoooooO(iOooO);
        return true;
    }

    public final void Oooooo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super Float, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        if (interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(this.OooO0O0[i4]), Float.valueOf(this.OooO0OO[i4])).booleanValue()) {
                            OoooooO(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void Oooooo0() {
        long[] jArr = this.OooO00o;
        int i = this.OooO0Oo;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = i3 >> 3;
            int i5 = (i3 & 7) << 3;
            if (((jArr[i4] >> i5) & 255) == 254) {
                long[] jArr2 = this.OooO00o;
                jArr2[i4] = (128 << i5) | (jArr2[i4] & (~(255 << i5)));
                int i6 = this.OooO0Oo;
                int i7 = ((i3 - 7) & i6) + (i6 & 7);
                int i8 = i7 >> 3;
                int i9 = (i7 & 7) << 3;
                jArr2[i8] = ((~(255 << i9)) & jArr2[i8]) | (128 << i9);
                i2++;
            }
        }
        this.OooO0o += i2;
    }

    @InterfaceC5299ui
    public final void OoooooO(int i) {
        this.OooO0o0--;
        long[] jArr = this.OooO00o;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (254 << i3);
        int i4 = this.OooO0Oo;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (jArr[i6] & (~(255 << i7))) | (254 << i7);
    }

    public final void Ooooooo(int i) {
        long[] jArr = this.OooO00o;
        float[] fArr = this.OooO0O0;
        float[] fArr2 = this.OooO0OO;
        int i2 = this.OooO0Oo;
        o000oOoO(i);
        float[] fArr3 = this.OooO0O0;
        float[] fArr4 = this.OooO0OO;
        int i3 = 0;
        while (i3 < i2) {
            if (((jArr[i3 >> 3] >> ((i3 & 7) << 3)) & 255) < 128) {
                float f = fArr[i3];
                int iFloatToIntBits = Float.floatToIntBits(f) * C5431wo.OooOO0;
                int i4 = iFloatToIntBits ^ (iFloatToIntBits << 16);
                int iOoooO00 = OoooO00(i4 >>> 7);
                long j = i4 & 127;
                long[] jArr2 = this.OooO00o;
                int i5 = iOoooO00 >> 3;
                int i6 = (iOoooO00 & 7) << 3;
                jArr2[i5] = (jArr2[i5] & (~(255 << i6))) | (j << i6);
                int i7 = this.OooO0Oo;
                int i8 = ((iOoooO00 - 7) & i7) + (i7 & 7);
                int i9 = i8 >> 3;
                int i10 = (i8 & 7) << 3;
                jArr2[i9] = ((~(255 << i10)) & jArr2[i9]) | (j << i10);
                fArr3[iOoooO00] = f;
                fArr4[iOoooO00] = fArr2[i3];
            }
            i3++;
            jArr = jArr;
            fArr = fArr;
        }
    }

    public final void o000oOoO(int i) {
        int iMax = i > 0 ? Math.max(7, C5431wo.OooOo(i)) : 0;
        this.OooO0Oo = iMax;
        OoooOO0(iMax);
        this.OooO0O0 = new float[iMax];
        this.OooO0OO = new float[iMax];
    }

    public final void o00O0O(int i, long j) {
        long[] jArr = this.OooO00o;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (j << i3);
        int i4 = this.OooO0Oo;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (j << i7) | (jArr[i6] & (~(255 << i7)));
    }

    public final void o0OoOo0(float f, float f2) {
        int iOoooO0 = OoooO0(f);
        if (iOoooO0 < 0) {
            iOoooO0 = ~iOoooO0;
        }
        this.OooO0O0[iOoooO0] = f;
        this.OooO0OO[iOoooO0] = f2;
    }

    public final int ooOO() {
        int i = this.OooO0Oo;
        int iOooOo = C5431wo.OooOo(C5431wo.OooOoO(this.OooO0o0));
        if (iOooOo >= i) {
            return 0;
        }
        Ooooooo(iOooOo);
        return i - this.OooO0Oo;
    }

    public Q7(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        o000oOoO(C5431wo.OooOoO(i));
    }

    public /* synthetic */ Q7(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 6 : i);
    }
}
