package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;

/* JADX INFO: renamed from: com.ninja.engine.h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLongLongMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongLongMap.kt\nandroidx/collection/MutableLongLongMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 LongLongMap.kt\nandroidx/collection/LongLongMap\n+ 5 LongSet.kt\nandroidx/collection/LongSet\n+ 6 LongList.kt\nandroidx/collection/LongList\n+ 7 LongSet.kt\nandroidx/collection/LongSetKt\n*L\n1#1,1047:1\n1037#1,2:1134\n1041#1,5:1142\n1037#1,2:1173\n1041#1,5:1181\n1037#1,2:1198\n1041#1,5:1206\n1037#1,2:1212\n1041#1,5:1220\n1#2:1048\n1672#3,6:1049\n1826#3:1065\n1688#3:1069\n1826#3:1087\n1688#3:1091\n1826#3:1112\n1688#3:1116\n1672#3,6:1136\n1672#3,6:1147\n1615#3:1156\n1619#3:1157\n1795#3,3:1158\n1809#3,3:1161\n1733#3:1164\n1721#3:1165\n1715#3:1166\n1728#3:1167\n1818#3:1168\n1682#3:1169\n1661#3:1170\n1680#3:1171\n1661#3:1172\n1672#3,6:1175\n1795#3,3:1186\n1826#3:1189\n1715#3:1190\n1685#3:1191\n1661#3:1192\n1615#3:1196\n1619#3:1197\n1672#3,6:1200\n1661#3:1211\n1672#3,6:1214\n1672#3,6:1225\n1672#3,6:1231\n385#4,4:1055\n357#4,6:1059\n367#4,3:1066\n370#4,2:1070\n389#4,2:1072\n373#4,6:1074\n391#4:1080\n357#4,6:1081\n367#4,3:1088\n370#4,9:1092\n262#5,4:1101\n232#5,7:1105\n243#5,3:1113\n246#5,2:1117\n266#5,2:1119\n249#5,6:1121\n268#5:1127\n253#6,6:1128\n849#7,3:1153\n849#7,3:1193\n*S KotlinDebug\n*F\n+ 1 LongLongMap.kt\nandroidx/collection/MutableLongLongMap\n*L\n875#1:1134,2\n875#1:1142,5\n933#1:1173,2\n933#1:1181,5\n1007#1:1198,2\n1007#1:1206,5\n1023#1:1212,2\n1023#1:1220,5\n711#1:1049,6\n789#1:1065\n789#1:1069\n828#1:1087\n828#1:1091\n855#1:1112\n855#1:1116\n875#1:1136,6\n885#1:1147,6\n899#1:1156\n900#1:1157\n907#1:1158,3\n908#1:1161,3\n909#1:1164\n910#1:1165\n910#1:1166\n914#1:1167\n917#1:1168\n926#1:1169\n926#1:1170\n932#1:1171\n932#1:1172\n933#1:1175,6\n948#1:1186,3\n949#1:1189\n951#1:1190\n1002#1:1191\n1002#1:1192\n1005#1:1196\n1007#1:1197\n1007#1:1200,6\n1021#1:1211\n1023#1:1214,6\n1038#1:1225,6\n1044#1:1231,6\n789#1:1055,4\n789#1:1059,6\n789#1:1066,3\n789#1:1070,2\n789#1:1072,2\n789#1:1074,6\n789#1:1080\n828#1:1081,6\n828#1:1088,3\n828#1:1092,9\n855#1:1101,4\n855#1:1105,7\n855#1:1113,3\n855#1:1117,2\n855#1:1119,2\n855#1:1121,6\n855#1:1127\n864#1:1128,6\n898#1:1153,3\n1004#1:1193,3\n*E\n"})
public final class C1730h8 extends AbstractC3574oOOO0Oo0 {
    public int OooO0o;

    public C1730h8() {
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

    public final int OoooO0(long j) {
        int iOooO00o = C4038oo00000.OooO00o(j) * C5431wo.OooOO0;
        int i = iOooO00o ^ (iOooO00o << 16);
        int i2 = i >>> 7;
        int i3 = i & 127;
        int i4 = this.OooO0Oo;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.OooO00o;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = i3;
            int i9 = i6;
            long j4 = j2 ^ (j3 * C5431wo.OooOO0O);
            for (long j5 = (~j4) & (j4 - C5431wo.OooOO0O) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                if (this.OooO0O0[iNumberOfTrailingZeros] == j) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j2) << 6) & j2 & (-9187201950435737472L)) != 0) {
                int iOoooO00 = OoooO00(i2);
                if (this.OooO0o == 0 && ((this.OooO00o[iOoooO00 >> 3] >> ((iOoooO00 & 7) << 3)) & 255) != 254) {
                    Oooo0oo();
                    iOoooO00 = OoooO00(i2);
                }
                this.OooO0o0++;
                int i10 = this.OooO0o;
                long[] jArr2 = this.OooO00o;
                int i11 = iOoooO00 >> 3;
                long j6 = jArr2[i11];
                int i12 = (iOoooO00 & 7) << 3;
                this.OooO0o = i10 - (((j6 >> i12) & 255) == 128 ? 1 : 0);
                jArr2[i11] = (j6 & (~(255 << i12))) | (j3 << i12);
                int i13 = this.OooO0Oo;
                int i14 = ((iOoooO00 - 7) & i13) + (i13 & 7);
                int i15 = i14 >> 3;
                int i16 = (i14 & 7) << 3;
                jArr2[i15] = ((~(255 << i16)) & jArr2[i15]) | (j3 << i16);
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

    public final long OoooO0O(long j, @InterfaceC1993ka InterfaceC4236oo0OO00o<Long> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        int iOooO = OooO(j);
        if (iOooO >= 0) {
            return this.OooO0OO[iOooO];
        }
        long jLongValue = interfaceC4236oo0OO00o.OooOO0O().longValue();
        Ooooo0o(j, jLongValue);
        return jLongValue;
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

    public final void OoooOOO(long j) {
        OooooOO(j);
    }

    public final void OoooOOo(@InterfaceC1993ka oOOO0O0O oooo0o0o) {
        C4897ooooo0.OooOOOo(oooo0o0o, C0269OooOOo.OooO0oo);
        long[] jArr = oooo0o0o.OooO00o;
        int i = oooo0o0o.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            OooooOO(jArr[i2]);
        }
    }

    public final void OoooOo0(@InterfaceC1993ka AbstractC4815oooOoo abstractC4815oooOoo) {
        C4897ooooo0.OooOOOo(abstractC4815oooOoo, C0269OooOOo.OooO0oo);
        long[] jArr = abstractC4815oooOoo.OooO0O0;
        long[] jArr2 = abstractC4815oooOoo.OooO00o;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr2[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        OooooOO(jArr[(i << 3) + i3]);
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

    public final void OoooOoO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, C0269OooOOo.OooO0oo);
        for (long j : jArr) {
            OooooOO(j);
        }
    }

    public final void OoooOoo(@InterfaceC1993ka AbstractC3574oOOO0Oo0 abstractC3574oOOO0Oo0) {
        C4897ooooo0.OooOOOo(abstractC3574oOOO0Oo0, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OooooO0(abstractC3574oOOO0Oo0);
    }

    public final long Ooooo00(long j, long j2, long j3) {
        int iOoooO0 = OoooO0(j);
        if (iOoooO0 < 0) {
            iOoooO0 = ~iOoooO0;
        } else {
            j3 = this.OooO0OO[iOoooO0];
        }
        this.OooO0O0[iOoooO0] = j;
        this.OooO0OO[iOoooO0] = j2;
        return j3;
    }

    public final void Ooooo0o(long j, long j2) {
        o0OoOo0(j, j2);
    }

    public final void OooooO0(@InterfaceC1993ka AbstractC3574oOOO0Oo0 abstractC3574oOOO0Oo0) {
        C4897ooooo0.OooOOOo(abstractC3574oOOO0Oo0, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        long[] jArr = abstractC3574oOOO0Oo0.OooO0O0;
        long[] jArr2 = abstractC3574oOOO0Oo0.OooO0OO;
        long[] jArr3 = abstractC3574oOOO0Oo0.OooO00o;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr3[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        o0OoOo0(jArr[i4], jArr2[i4]);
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

    public final void OooooOO(long j) {
        int iOooO = OooO(j);
        if (iOooO >= 0) {
            OoooooO(iOooO);
        }
    }

    public final boolean OooooOo(long j, long j2) {
        int iOooO = OooO(j);
        if (iOooO < 0 || this.OooO0OO[iOooO] != j2) {
            return false;
        }
        OoooooO(iOooO);
        return true;
    }

    public final void Oooooo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, Boolean> interfaceC4244oo0OO0oo) {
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
                        if (interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(this.OooO0O0[i4]), Long.valueOf(this.OooO0OO[i4])).booleanValue()) {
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
        long[] jArr2 = this.OooO0O0;
        long[] jArr3 = this.OooO0OO;
        int i2 = this.OooO0Oo;
        o000oOoO(i);
        long[] jArr4 = this.OooO0O0;
        long[] jArr5 = this.OooO0OO;
        int i3 = 0;
        while (i3 < i2) {
            if (((jArr[i3 >> 3] >> ((i3 & 7) << 3)) & 255) < 128) {
                long j = jArr2[i3];
                int iOooO00o = C4038oo00000.OooO00o(j) * C5431wo.OooOO0;
                int i4 = iOooO00o ^ (iOooO00o << 16);
                int iOoooO00 = OoooO00(i4 >>> 7);
                long j2 = i4 & 127;
                long[] jArr6 = this.OooO00o;
                int i5 = iOoooO00 >> 3;
                int i6 = (iOoooO00 & 7) << 3;
                jArr6[i5] = (jArr6[i5] & (~(255 << i6))) | (j2 << i6);
                int i7 = this.OooO0Oo;
                int i8 = ((iOoooO00 - 7) & i7) + (i7 & 7);
                int i9 = i8 >> 3;
                int i10 = (i8 & 7) << 3;
                jArr6[i9] = (jArr6[i9] & (~(255 << i10))) | (j2 << i10);
                jArr4[iOoooO00] = j;
                jArr5[iOoooO00] = jArr3[i3];
            }
            i3++;
            jArr = jArr;
            jArr2 = jArr2;
        }
    }

    public final void o000oOoO(int i) {
        int iMax = i > 0 ? Math.max(7, C5431wo.OooOo(i)) : 0;
        this.OooO0Oo = iMax;
        OoooOO0(iMax);
        this.OooO0O0 = new long[iMax];
        this.OooO0OO = new long[iMax];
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

    public final void o0OoOo0(long j, long j2) {
        int iOoooO0 = OoooO0(j);
        if (iOoooO0 < 0) {
            iOoooO0 = ~iOoooO0;
        }
        this.OooO0O0[iOoooO0] = j;
        this.OooO0OO[iOoooO0] = j2;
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

    public C1730h8(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        o000oOoO(C5431wo.OooOoO(i));
    }

    public /* synthetic */ C1730h8(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 6 : i);
    }
}
