package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.n8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nObjectFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/MutableObjectFloatMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n1#1,1074:1\n1064#1,2:1155\n1068#1,5:1163\n1064#1,2:1194\n1068#1,5:1202\n1064#1,2:1219\n1068#1,5:1227\n1064#1,2:1233\n1068#1,5:1241\n1#2:1075\n1672#3,6:1076\n1826#3:1092\n1688#3:1096\n1826#3:1114\n1688#3:1118\n1826#3:1139\n1688#3:1143\n1672#3,6:1157\n1672#3,6:1168\n1605#3,3:1174\n1615#3:1177\n1619#3:1178\n1795#3,3:1179\n1809#3,3:1182\n1733#3:1185\n1721#3:1186\n1715#3:1187\n1728#3:1188\n1818#3:1189\n1682#3:1190\n1661#3:1191\n1680#3:1192\n1661#3:1193\n1672#3,6:1196\n1795#3,3:1207\n1826#3:1210\n1715#3:1211\n1685#3:1212\n1661#3:1213\n1605#3,3:1214\n1615#3:1217\n1619#3:1218\n1672#3,6:1221\n1661#3:1232\n1672#3,6:1235\n1672#3,6:1246\n1672#3,6:1252\n401#4,4:1082\n373#4,6:1086\n383#4,3:1093\n386#4,2:1097\n406#4,2:1099\n389#4,6:1101\n408#4:1107\n373#4,6:1108\n383#4,3:1115\n386#4,9:1119\n267#5,4:1128\n237#5,7:1132\n248#5,3:1140\n251#5,2:1144\n272#5,2:1146\n254#5,6:1148\n274#5:1154\n*S KotlinDebug\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/MutableObjectFloatMap\n*L\n900#1:1155,2\n900#1:1163,5\n960#1:1194,2\n960#1:1202,5\n1034#1:1219,2\n1034#1:1227,5\n1050#1:1233,2\n1050#1:1241,5\n728#1:1076,6\n804#1:1092\n804#1:1096\n843#1:1114\n843#1:1118\n889#1:1139\n889#1:1143\n900#1:1157,6\n911#1:1168,6\n925#1:1174,3\n926#1:1177\n927#1:1178\n934#1:1179,3\n935#1:1182,3\n936#1:1185\n937#1:1186\n937#1:1187\n941#1:1188\n944#1:1189\n953#1:1190\n953#1:1191\n959#1:1192\n959#1:1193\n960#1:1196,6\n975#1:1207,3\n976#1:1210\n978#1:1211\n1029#1:1212\n1029#1:1213\n1031#1:1214,3\n1032#1:1217\n1034#1:1218\n1034#1:1221,6\n1048#1:1232\n1050#1:1235,6\n1065#1:1246,6\n1071#1:1252,6\n804#1:1082,4\n804#1:1086,6\n804#1:1093,3\n804#1:1097,2\n804#1:1099,2\n804#1:1101,6\n804#1:1107\n843#1:1108,6\n843#1:1115,3\n843#1:1119,9\n889#1:1128,4\n889#1:1132,7\n889#1:1140,3\n889#1:1144,2\n889#1:1146,2\n889#1:1148,6\n889#1:1154\n*E\n"})
public final class C2165n8<K> extends AbstractC1994kb<K> {
    public int OooO0o;

    public C2165n8() {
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
        C2602o0O000o0.o000Oo0o(this.OooO0O0, null, 0, this.OooO0Oo);
        OoooO();
    }

    public final void Oooo0oo() {
        if (this.OooO0Oo <= 8 || Long.compare(C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0o0) * 32) ^ Long.MIN_VALUE, C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0Oo) * 25) ^ Long.MIN_VALUE) > 0) {
            o0OoOo0(C5431wo.OooOo0o(this.OooO0Oo));
        } else {
            Oooooo();
        }
    }

    public final void OoooO() {
        this.OooO0o = C5431wo.OooOOOO(OooOOOO()) - this.OooO0o0;
    }

    public final int OoooO0(K k) {
        int iHashCode = (k != null ? k.hashCode() : 0) * C5431wo.OooOO0;
        int i = iHashCode ^ (iHashCode << 16);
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
            int i9 = i3;
            long j3 = j ^ (j2 * C5431wo.OooOO0O);
            for (long j4 = (~j3) & (j3 - C5431wo.OooOO0O) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iNumberOfTrailingZeros = (i5 + (Long.numberOfTrailingZeros(j4) >> 3)) & i4;
                if (C4897ooooo0.OooO0oO(this.OooO0O0[iNumberOfTrailingZeros], k)) {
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
            i6 += 8;
            i5 = (i5 + i6) & i4;
            i3 = i9;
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

    public final float OoooO0O(K k, @InterfaceC1993ka InterfaceC4236oo0OO00o<Float> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        int iOooO = OooO(k);
        if (iOooO >= 0) {
            return this.OooO0OO[iOooO];
        }
        float fFloatValue = interfaceC4236oo0OO00o.OooOO0O().floatValue();
        ooOO(k, fFloatValue);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooOOO(@InterfaceC1993ka AbstractC5493xo<K> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, C0269OooOOo.OooO0oo);
        Object[] objArr = abstractC5493xo.OooO0O0;
        long[] jArr = abstractC5493xo.OooO00o;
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
                        OooooOo(objArr[(i << 3) + i3]);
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

    public final void OoooOOo(@InterfaceC1993ka InterfaceC1367bq<? extends K> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, C0269OooOOo.OooO0oo);
        Iterator<? extends K> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            OooooOo(it.next());
        }
    }

    public final void OoooOo0(@InterfaceC1993ka Iterable<? extends K> iterable) {
        C4897ooooo0.OooOOOo(iterable, C0269OooOOo.OooO0oo);
        Iterator<? extends K> it = iterable.iterator();
        while (it.hasNext()) {
            OooooOo(it.next());
        }
    }

    public final void OoooOoO(K k) {
        OooooOo(k);
    }

    public final void OoooOoo(@InterfaceC1993ka K[] kArr) {
        C4897ooooo0.OooOOOo(kArr, C0269OooOOo.OooO0oo);
        for (K k : kArr) {
            OooooOo(k);
        }
    }

    public final void Ooooo00(@InterfaceC1993ka AbstractC1994kb<K> abstractC1994kb) {
        C4897ooooo0.OooOOOo(abstractC1994kb, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OooooOO(abstractC1994kb);
    }

    public final float Ooooo0o(K k, float f, float f2) {
        int iOoooO0 = OoooO0(k);
        if (iOoooO0 < 0) {
            iOoooO0 = ~iOoooO0;
        } else {
            f2 = this.OooO0OO[iOoooO0];
        }
        this.OooO0O0[iOoooO0] = k;
        this.OooO0OO[iOoooO0] = f;
        return f2;
    }

    public final void OooooO0(K k, float f) {
        ooOO(k, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OooooOO(@InterfaceC1993ka AbstractC1994kb<K> abstractC1994kb) {
        C4897ooooo0.OooOOOo(abstractC1994kb, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        Object[] objArr = abstractC1994kb.OooO0O0;
        float[] fArr = abstractC1994kb.OooO0OO;
        long[] jArr = abstractC1994kb.OooO00o;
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
                        ooOO(objArr[i4], fArr[i4]);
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

    public final void OooooOo(K k) {
        int iOooO = OooO(k);
        if (iOooO >= 0) {
            Ooooooo(iOooO);
        }
    }

    public final void Oooooo() {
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

    public final boolean Oooooo0(K k, float f) {
        int iOooO = OooO(k);
        if (iOooO < 0 || this.OooO0OO[iOooO] != f) {
            return false;
        }
        Ooooooo(iOooO);
        return true;
    }

    public final void OoooooO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, Boolean> interfaceC4244oo0OO0oo) {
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
                        if (interfaceC4244oo0OO0oo.Ooooo00(this.OooO0O0[i4], Float.valueOf(this.OooO0OO[i4])).booleanValue()) {
                            Ooooooo(i4);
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

    @InterfaceC5299ui
    public final void Ooooooo(int i) {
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
        this.OooO0O0[i] = null;
    }

    public final void o000oOoO(int i) {
        int iMax = i > 0 ? Math.max(7, C5431wo.OooOo(i)) : 0;
        this.OooO0Oo = iMax;
        OoooOO0(iMax);
        this.OooO0O0 = new Object[iMax];
        this.OooO0OO = new float[iMax];
    }

    public final int o00O0O() {
        int i = this.OooO0Oo;
        int iOooOo = C5431wo.OooOo(C5431wo.OooOoO(this.OooO0o0));
        if (iOooOo >= i) {
            return 0;
        }
        o0OoOo0(iOooOo);
        return i - this.OooO0Oo;
    }

    public final void o00Oo0(int i, long j) {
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

    public final void o0OoOo0(int i) {
        int i2;
        long[] jArr = this.OooO00o;
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        int i3 = this.OooO0Oo;
        o000oOoO(i);
        Object[] objArr2 = this.OooO0O0;
        float[] fArr2 = this.OooO0OO;
        int i4 = 0;
        while (i4 < i3) {
            if (((jArr[i4 >> 3] >> ((i4 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i4];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * C5431wo.OooOO0;
                int i5 = iHashCode ^ (iHashCode << 16);
                int iOoooO00 = OoooO00(i5 >>> 7);
                long j = i5 & 127;
                long[] jArr2 = this.OooO00o;
                int i6 = iOoooO00 >> 3;
                int i7 = (iOoooO00 & 7) << 3;
                i2 = i4;
                jArr2[i6] = (jArr2[i6] & (~(255 << i7))) | (j << i7);
                int i8 = this.OooO0Oo;
                int i9 = ((iOoooO00 - 7) & i8) + (i8 & 7);
                int i10 = i9 >> 3;
                int i11 = (i9 & 7) << 3;
                jArr2[i10] = (jArr2[i10] & (~(255 << i11))) | (j << i11);
                objArr2[iOoooO00] = obj;
                fArr2[iOoooO00] = fArr[i2];
            } else {
                i2 = i4;
            }
            i4 = i2 + 1;
        }
    }

    public final void ooOO(K k, float f) {
        int iOoooO0 = OoooO0(k);
        if (iOoooO0 < 0) {
            iOoooO0 = ~iOoooO0;
        }
        this.OooO0O0[iOoooO0] = k;
        this.OooO0OO[iOoooO0] = f;
    }

    public C2165n8(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        o000oOoO(C5431wo.OooOoO(i));
    }

    public /* synthetic */ C2165n8(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 6 : i);
    }
}
