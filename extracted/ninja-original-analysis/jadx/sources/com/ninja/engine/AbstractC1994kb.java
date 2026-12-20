package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nObjectFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1074:1\n373#1,6:1077\n383#1,3:1084\n386#1,9:1088\n373#1,6:1097\n383#1,3:1104\n386#1,9:1108\n373#1,6:1117\n383#1,3:1124\n386#1,9:1128\n401#1,4:1137\n373#1,6:1141\n383#1,3:1148\n386#1,2:1152\n406#1,2:1154\n389#1,6:1156\n408#1:1162\n401#1,4:1163\n373#1,6:1167\n383#1,3:1174\n386#1,2:1178\n406#1,2:1180\n389#1,6:1182\n408#1:1188\n401#1,4:1189\n373#1,6:1193\n383#1,3:1200\n386#1,2:1204\n406#1,2:1206\n389#1,6:1208\n408#1:1214\n428#1,3:1215\n373#1,6:1218\n383#1,3:1225\n386#1,2:1229\n431#1,2:1231\n389#1,6:1233\n433#1:1239\n401#1,4:1240\n373#1,6:1244\n383#1,3:1251\n386#1,2:1255\n406#1,2:1257\n389#1,6:1259\n408#1:1265\n401#1,4:1266\n373#1,6:1270\n383#1,3:1277\n386#1,2:1281\n406#1,2:1283\n389#1,6:1285\n408#1:1291\n401#1,4:1292\n373#1,6:1296\n383#1,3:1303\n386#1,2:1307\n406#1,2:1309\n389#1,6:1311\n408#1:1317\n401#1,4:1318\n373#1,6:1322\n383#1,3:1329\n386#1,2:1333\n406#1,2:1335\n389#1,6:1337\n408#1:1343\n401#1,4:1344\n373#1,6:1348\n383#1,3:1355\n386#1,2:1359\n406#1,2:1361\n389#1,6:1363\n408#1:1369\n401#1,4:1370\n373#1,6:1374\n383#1,3:1381\n386#1,2:1385\n406#1,2:1387\n389#1,6:1389\n408#1:1395\n537#1,11:1412\n401#1,4:1423\n373#1,6:1427\n383#1,3:1434\n386#1,2:1438\n406#1:1440\n548#1,10:1441\n407#1:1451\n389#1,6:1452\n408#1:1458\n558#1,2:1459\n537#1,11:1461\n401#1,4:1472\n373#1,6:1476\n383#1,3:1483\n386#1,2:1487\n406#1:1489\n548#1,10:1490\n407#1:1500\n389#1,6:1501\n408#1:1507\n558#1,2:1508\n537#1,11:1510\n401#1,4:1521\n373#1,6:1525\n383#1,3:1532\n386#1,2:1536\n406#1:1538\n548#1,10:1539\n407#1:1549\n389#1,6:1550\n408#1:1556\n558#1,2:1557\n537#1,11:1559\n401#1,4:1570\n373#1,6:1574\n383#1,3:1581\n386#1,2:1585\n406#1:1587\n548#1,10:1588\n407#1:1598\n389#1,6:1599\n408#1:1605\n558#1,2:1606\n537#1,11:1608\n401#1,4:1619\n373#1,6:1623\n383#1,3:1630\n386#1,2:1634\n406#1:1636\n548#1,10:1637\n407#1:1647\n389#1,6:1648\n408#1:1654\n558#1,2:1655\n1826#2:1075\n1688#2:1076\n1826#2:1083\n1688#2:1087\n1826#2:1103\n1688#2:1107\n1826#2:1123\n1688#2:1127\n1826#2:1147\n1688#2:1151\n1826#2:1173\n1688#2:1177\n1826#2:1199\n1688#2:1203\n1826#2:1224\n1688#2:1228\n1826#2:1250\n1688#2:1254\n1826#2:1276\n1688#2:1280\n1826#2:1302\n1688#2:1306\n1826#2:1328\n1688#2:1332\n1826#2:1354\n1688#2:1358\n1826#2:1380\n1688#2:1384\n1605#2,3:1396\n1619#2:1399\n1615#2:1400\n1795#2,3:1401\n1809#2,3:1404\n1733#2:1407\n1721#2:1408\n1715#2:1409\n1728#2:1410\n1818#2:1411\n1826#2:1433\n1688#2:1437\n1826#2:1482\n1688#2:1486\n1826#2:1531\n1688#2:1535\n1826#2:1580\n1688#2:1584\n1826#2:1629\n1688#2:1633\n*S KotlinDebug\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n*L\n404#1:1077,6\n404#1:1084,3\n404#1:1088,9\n417#1:1097,6\n417#1:1104,3\n417#1:1108,9\n430#1:1117,6\n430#1:1124,3\n430#1:1128,9\n439#1:1137,4\n439#1:1141,6\n439#1:1148,3\n439#1:1152,2\n439#1:1154,2\n439#1:1156,6\n439#1:1162\n449#1:1163,4\n449#1:1167,6\n449#1:1174,3\n449#1:1178,2\n449#1:1180,2\n449#1:1182,6\n449#1:1188\n465#1:1189,4\n465#1:1193,6\n465#1:1200,3\n465#1:1204,2\n465#1:1206,2\n465#1:1208,6\n465#1:1214\n488#1:1215,3\n488#1:1218,6\n488#1:1225,3\n488#1:1229,2\n488#1:1231,2\n488#1:1233,6\n488#1:1239\n512#1:1240,4\n512#1:1244,6\n512#1:1251,3\n512#1:1255,2\n512#1:1257,2\n512#1:1259,6\n512#1:1265\n547#1:1266,4\n547#1:1270,6\n547#1:1277,3\n547#1:1281,2\n547#1:1283,2\n547#1:1285,6\n547#1:1291\n547#1:1292,4\n547#1:1296,6\n547#1:1303,3\n547#1:1307,2\n547#1:1309,2\n547#1:1311,6\n547#1:1317\n568#1:1318,4\n568#1:1322,6\n568#1:1329,3\n568#1:1333,2\n568#1:1335,2\n568#1:1337,6\n568#1:1343\n597#1:1344,4\n597#1:1348,6\n597#1:1355,3\n597#1:1359,2\n597#1:1361,2\n597#1:1363,6\n597#1:1369\n619#1:1370,4\n619#1:1374,6\n619#1:1381,3\n619#1:1385,2\n619#1:1387,2\n619#1:1389,6\n619#1:1395\n-1#1:1412,11\n-1#1:1423,4\n-1#1:1427,6\n-1#1:1434,3\n-1#1:1438,2\n-1#1:1440\n-1#1:1441,10\n-1#1:1451\n-1#1:1452,6\n-1#1:1458\n-1#1:1459,2\n-1#1:1461,11\n-1#1:1472,4\n-1#1:1476,6\n-1#1:1483,3\n-1#1:1487,2\n-1#1:1489\n-1#1:1490,10\n-1#1:1500\n-1#1:1501,6\n-1#1:1507\n-1#1:1508,2\n-1#1:1510,11\n-1#1:1521,4\n-1#1:1525,6\n-1#1:1532,3\n-1#1:1536,2\n-1#1:1538\n-1#1:1539,10\n-1#1:1549\n-1#1:1550,6\n-1#1:1556\n-1#1:1557,2\n-1#1:1559,11\n-1#1:1570,4\n-1#1:1574,6\n-1#1:1581,3\n-1#1:1585,2\n-1#1:1587\n-1#1:1588,10\n-1#1:1598\n-1#1:1599,6\n-1#1:1605\n-1#1:1606,2\n-1#1:1608,11\n-1#1:1619,4\n-1#1:1623,6\n-1#1:1630,3\n-1#1:1634,2\n-1#1:1636\n-1#1:1637,10\n-1#1:1647\n-1#1:1648,6\n-1#1:1654\n-1#1:1655,2\n378#1:1075\n385#1:1076\n404#1:1083\n404#1:1087\n417#1:1103\n417#1:1107\n430#1:1123\n430#1:1127\n439#1:1147\n439#1:1151\n449#1:1173\n449#1:1177\n465#1:1199\n465#1:1203\n488#1:1224\n488#1:1228\n512#1:1250\n512#1:1254\n547#1:1276\n547#1:1280\n547#1:1302\n547#1:1306\n568#1:1328\n568#1:1332\n597#1:1354\n597#1:1358\n619#1:1380\n619#1:1384\n638#1:1396,3\n639#1:1399\n642#1:1400\n646#1:1401,3\n647#1:1404,3\n648#1:1407\n649#1:1408\n649#1:1409\n653#1:1410\n656#1:1411\n-1#1:1433\n-1#1:1437\n-1#1:1482\n-1#1:1486\n-1#1:1531\n-1#1:1535\n-1#1:1580\n-1#1:1584\n-1#1:1629\n-1#1:1633\n*E\n"})
public abstract class AbstractC1994kb<K> {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public long[] OooO00o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public Object[] OooO0O0;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public float[] OooO0OO;

    @InterfaceC4816oooOoo0
    public int OooO0Oo;

    @InterfaceC4816oooOoo0
    public int OooO0o0;

    public AbstractC1994kb() {
        this.OooO00o = C5431wo.OooO0o0;
        this.OooO0O0 = C4554ooOOOOoO.OooO0OO;
        this.OooO0OO = C4058oo000Oo.OooO0oO();
    }

    public static /* synthetic */ String Oooo0o(AbstractC1994kb abstractC1994kb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
        long[] jArr;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        CharSequence charSequence5 = (i2 & 1) != 0 ? ", " : charSequence;
        CharSequence charSequence6 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence7 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        CharSequence charSequence8 = (i2 & 16) != 0 ? "..." : charSequence4;
        C4897ooooo0.OooOOOo(charSequence5, "separator");
        C4897ooooo0.OooOOOo(charSequence6, "prefix");
        C4897ooooo0.OooOOOo(charSequence7, "postfix");
        C4897ooooo0.OooOOOo(charSequence8, "truncated");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence6);
        Object[] objArr = abstractC1994kb.OooO0O0;
        float[] fArr = abstractC1994kb.OooO0OO;
        long[] jArr2 = abstractC1994kb.OooO00o;
        int length = jArr2.length - 2;
        if (length < 0) {
            sb.append(charSequence7);
            break;
        }
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            long j = jArr2[i4];
            int i6 = i4;
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((j & 255) < 128) {
                        int i9 = (i6 << 3) + i8;
                        Object obj2 = objArr[i9];
                        float f = fArr[i9];
                        if (i5 == i3) {
                            sb.append(charSequence8);
                            break loop0;
                        }
                        if (i5 != 0) {
                            sb.append(charSequence5);
                        }
                        sb.append((CharSequence) interfaceC4244oo0OO0oo.Ooooo00(obj2, Float.valueOf(f)));
                        i5++;
                    }
                    j >>= 8;
                    i8++;
                    jArr2 = jArr2;
                }
                jArr = jArr2;
                if (i7 == 8) {
                }
                sb.append(charSequence7);
                break;
            }
            jArr = jArr2;
            if (i6 == length) {
                sb.append(charSequence7);
                break;
            }
            i4 = i6 + 1;
            jArr2 = jArr;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static /* synthetic */ String Oooo0o0(AbstractC1994kb abstractC1994kb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        return abstractC1994kb.Oooo0(charSequence, charSequence5, charSequence6, i3, charSequence4);
    }

    @InterfaceC5299ui
    public final int OooO(K k) {
        int i = 0;
        int iHashCode = (k != null ? k.hashCode() : 0) * C5431wo.OooOO0;
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.OooO0Oo;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.OooO00o;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * C5431wo.OooOO0O) ^ j;
            for (long j3 = (~j2) & (j2 - C5431wo.OooOO0O) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (C4897ooooo0.OooO0oO(this.OooO0O0[iNumberOfTrailingZeros], k)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final boolean OooO00o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        if (!interfaceC4244oo0OO0oo.Ooooo00(objArr[i4], Float.valueOf(fArr[i4])).booleanValue()) {
                            return false;
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean OooO0O0() {
        return this.OooO0o0 != 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x005c A[LOOP:0: B:5:0x0016->B:18:0x005c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f A[SYNTHETIC] */
    public final boolean OooO0OO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (interfaceC4244oo0OO0oo.Ooooo00(objArr[i4], Float.valueOf(fArr[i4])).booleanValue()) {
                                return true;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        return false;
    }

    public final boolean OooO0Oo(K k) {
        return OooO(k) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:5:0x000d->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    public final boolean OooO0o(float f) {
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && f == fArr[(i << 3) + i3]) {
                            return true;
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        return false;
    }

    public final boolean OooO0o0(K k) {
        return OooO(k) >= 0;
    }

    public final int OooO0oO() {
        return OooOo00();
    }

    public final int OooO0oo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            if (interfaceC4244oo0OO0oo.Ooooo00(objArr[i6], Float.valueOf(fArr[i6])).booleanValue()) {
                                i3++;
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        return i3;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    i = i3;
                }
            }
        }
        return i;
    }

    public final void OooOO0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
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
                        interfaceC4244oo0OO0oo.Ooooo00(objArr[i4], Float.valueOf(fArr[i4]));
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
    public final void OooOO0O(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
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
                        interfaceC4234oo0OO00.OooOoO(Integer.valueOf((i << 3) + i3));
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

    public final void OooOO0o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super K, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        Object[] objArr = this.OooO0O0;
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
                        interfaceC4234oo0OO00.OooOoO(objArr[(i << 3) + i3]);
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

    public final float OooOOO(K k) {
        int iOooO = OooO(k);
        if (iOooO >= 0) {
            return this.OooO0OO[iOooO];
        }
        throw new NoSuchElementException("There is no key " + k + " in the map");
    }

    public final void OooOOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        float[] fArr = this.OooO0OO;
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
                        interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[(i << 3) + i3]));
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

    public final int OooOOOO() {
        return this.OooO0Oo;
    }

    public final float OooOOo(K k, float f) {
        int iOooO = OooO(k);
        return iOooO >= 0 ? this.OooO0OO[iOooO] : f;
    }

    public final float OooOOoo(K k, @InterfaceC1993ka InterfaceC4236oo0OO00o<Float> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        int iOooO = OooO(k);
        return iOooO >= 0 ? this.OooO0OO[iOooO] : interfaceC4236oo0OO00o.OooOO0O().floatValue();
    }

    public final boolean OooOo() {
        return this.OooO0o0 == 0;
    }

    public final int OooOo00() {
        return this.OooO0o0;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoO() {
        return Oooo0o0(this, null, null, null, 0, null, 31, null);
    }

    public final boolean OooOoO0() {
        return this.OooO0o0 != 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0079 A[DONT_INVERT, PHI: r10
      0x0079: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:6:0x002e, B:19:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x007b A[LOOP:0: B:5:0x0020->B:21:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x007e A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoOO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "");
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j & 255) < 128) {
                        int i5 = (i << 3) + i4;
                        Object obj = objArr[i5];
                        float f = fArr[i5];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(obj, Float.valueOf(f)));
                        i2++;
                    }
                    j >>= 8;
                }
                if (i3 == 8) {
                    if (i == length) {
                        i++;
                    }
                }
                sb.append((CharSequence) "");
                break;
            }
            if (i == length) {
                sb.append((CharSequence) "");
                break;
            }
            i++;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0083 A[DONT_INVERT, PHI: r11
      0x0083: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:6:0x0038, B:19:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0085 A[LOOP:0: B:5:0x0027->B:21:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x008a A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "");
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j & 255) < 128) {
                        int i5 = (i << 3) + i4;
                        Object obj = objArr[i5];
                        float f = fArr[i5];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append(charSequence);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(obj, Float.valueOf(f)));
                        i2++;
                    }
                    j >>= 8;
                }
                if (i3 == 8) {
                    if (i == length) {
                        i++;
                    }
                }
                sb.append((CharSequence) "");
                break;
            }
            if (i == length) {
                sb.append((CharSequence) "");
                break;
            }
            i++;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoo0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        return Oooo0o0(this, charSequence, null, null, 0, null, 30, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        return Oooo0o0(this, charSequence, charSequence2, null, 0, null, 28, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0083 A[DONT_INVERT, PHI: r10
      0x0083: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:6:0x003a, B:20:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0085 A[LOOP:0: B:5:0x002c->B:22:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        String str;
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            str = "";
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j & 255) < 128) {
                        int i5 = (i << 3) + i4;
                        Object obj = objArr[i5];
                        float f = fArr[i5];
                        if (i2 == -1) {
                            str = "...";
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append(charSequence);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(obj, Float.valueOf(f)));
                        i2++;
                    }
                    j >>= 8;
                }
                if (i3 == 8) {
                    if (i == length) {
                        i++;
                    }
                }
                str = "";
                break;
            }
            if (i == length) {
                str = "";
                break;
            }
            i++;
        }
        sb.append((CharSequence) str);
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4) {
        Object[] objArr;
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr2 = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append(charSequence3);
            break;
        }
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j & 255) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = objArr2[i6];
                        float f = fArr[i6];
                        if (i3 == i) {
                            sb.append(charSequence4);
                            break loop0;
                        }
                        if (i3 != 0) {
                            sb.append(charSequence);
                        }
                        sb.append(obj);
                        sb.append('=');
                        sb.append(f);
                        i3++;
                    }
                    j >>= 8;
                    i5++;
                    objArr2 = objArr2;
                }
                objArr = objArr2;
                if (i4 == 8) {
                }
                sb.append(charSequence3);
                break;
            }
            objArr = objArr2;
            if (i2 == length) {
                sb.append(charSequence3);
                break;
            }
            i2++;
            objArr2 = objArr;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo000(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return Oooo0o0(this, charSequence, charSequence2, charSequence3, 0, null, 24, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo00O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return Oooo0o0(this, charSequence, charSequence2, charSequence3, i, null, 16, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0090 A[DONT_INVERT, PHI: r11
      0x0090: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:6:0x0044, B:19:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0092 A[LOOP:0: B:5:0x0033->B:21:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0097 A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo00o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append(charSequence3);
            break;
        }
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((j & 255) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = objArr[i6];
                        float f = fArr[i6];
                        if (i3 == i) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i3 != 0) {
                            sb.append(charSequence);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(obj, Float.valueOf(f)));
                        i3++;
                    }
                    j >>= 8;
                }
                if (i4 == 8) {
                    if (i2 == length) {
                        i2++;
                    }
                }
                sb.append(charSequence3);
                break;
            }
            if (i2 == length) {
                sb.append(charSequence3);
                break;
            }
            i2++;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0O0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        Object[] objArr;
        CharSequence charSequence5 = charSequence;
        C4897ooooo0.OooOOOo(charSequence5, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr2 = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append(charSequence3);
            break;
        }
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            long j = jArr[i2];
            int i4 = i2;
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j & 255) < 128) {
                        int i7 = (i4 << 3) + i6;
                        Object obj = objArr2[i7];
                        float f = fArr[i7];
                        if (i3 == i) {
                            sb.append(charSequence4);
                            break loop0;
                        }
                        if (i3 != 0) {
                            sb.append(charSequence5);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(obj, Float.valueOf(f)));
                        i3++;
                    }
                    j >>= 8;
                    i6++;
                    charSequence5 = charSequence;
                    objArr2 = objArr2;
                }
                objArr = objArr2;
                if (i5 == 8) {
                }
                sb.append(charSequence3);
                break;
            }
            objArr = objArr2;
            if (i4 == length) {
                sb.append(charSequence3);
                break;
            }
            i2 = i4 + 1;
            charSequence5 = charSequence;
            objArr2 = objArr;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008f A[DONT_INVERT, PHI: r11
      0x008f: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:6:0x0044, B:19:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[LOOP:0: B:5:0x0033->B:21:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0096 A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super Float, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append(charSequence3);
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j & 255) < 128) {
                        int i5 = (i << 3) + i4;
                        Object obj = objArr[i5];
                        float f = fArr[i5];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append(charSequence);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(obj, Float.valueOf(f)));
                        i2++;
                    }
                    j >>= 8;
                }
                if (i3 == 8) {
                    if (i == length) {
                        i++;
                    }
                }
                sb.append(charSequence3);
                break;
            }
            if (i == length) {
                sb.append(charSequence3);
                break;
            }
            i++;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final boolean Oooo0oO() {
        return this.OooO0o0 == 0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0065 A[LOOP:0: B:14:0x0027->B:27:0x0065, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1994kb)) {
            return false;
        }
        AbstractC1994kb abstractC1994kb = (AbstractC1994kb) obj;
        if (abstractC1994kb.OooOo00() != OooOo00()) {
            return false;
        }
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (fArr[i4] != abstractC1994kb.OooOOO(objArr[i4])) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iFloatToIntBits = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            iFloatToIntBits += Float.floatToIntBits(fArr[i5]) ^ (obj != null ? obj.hashCode() : 0);
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return iFloatToIntBits;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    i = iFloatToIntBits;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0074 A[DONT_INVERT, PHI: r8
      0x0074: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x0031, B:22:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[LOOP:0: B:9:0x0023->B:24:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0079 A[EDGE_INSN: B:28:0x0079->B:25:0x0079 BREAK  A[LOOP:0: B:9:0x0023->B:24:0x0076], SYNTHETIC] */
    @InterfaceC1993ka
    public String toString() {
        if (OooOo()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        Object[] objArr = this.OooO0O0;
        float[] fArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            Object obj = objArr[i5];
                            float f = fArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(f);
                            i2++;
                            if (i2 < this.OooO0o0) {
                                sb.append(',');
                                sb.append(' ');
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "s.append('}').toString()");
        return string;
    }

    public /* synthetic */ AbstractC1994kb(C3469oOO000oo c3469oOO000oo) {
        this();
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOOo() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOo0() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo0() {
    }

    public static /* synthetic */ void OooOo0O() {
    }

    public static /* synthetic */ void OooOo0o() {
    }
}
