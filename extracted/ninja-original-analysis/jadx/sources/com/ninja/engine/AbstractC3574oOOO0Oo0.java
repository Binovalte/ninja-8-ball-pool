package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLongLongMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongLongMap.kt\nandroidx/collection/LongLongMap\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 3 LongSet.kt\nandroidx/collection/LongSetKt\n*L\n1#1,1047:1\n357#1,6:1050\n367#1,3:1057\n370#1,9:1061\n357#1,6:1070\n367#1,3:1077\n370#1,9:1081\n357#1,6:1090\n367#1,3:1097\n370#1,9:1101\n385#1,4:1110\n357#1,6:1114\n367#1,3:1121\n370#1,2:1125\n389#1,2:1127\n373#1,6:1129\n391#1:1135\n385#1,4:1136\n357#1,6:1140\n367#1,3:1147\n370#1,2:1151\n389#1,2:1153\n373#1,6:1155\n391#1:1161\n385#1,4:1162\n357#1,6:1166\n367#1,3:1173\n370#1,2:1177\n389#1,2:1179\n373#1,6:1181\n391#1:1187\n410#1,3:1188\n357#1,6:1191\n367#1,3:1198\n370#1,2:1202\n413#1,2:1204\n373#1,6:1206\n415#1:1212\n385#1,4:1213\n357#1,6:1217\n367#1,3:1224\n370#1,2:1228\n389#1,2:1230\n373#1,6:1232\n391#1:1238\n385#1,4:1239\n357#1,6:1243\n367#1,3:1250\n370#1,2:1254\n389#1,2:1256\n373#1,6:1258\n391#1:1264\n385#1,4:1265\n357#1,6:1269\n367#1,3:1276\n370#1,2:1280\n389#1,2:1282\n373#1,6:1284\n391#1:1290\n385#1,4:1291\n357#1,6:1295\n367#1,3:1302\n370#1,2:1306\n389#1,2:1308\n373#1,6:1310\n391#1:1316\n385#1,4:1317\n357#1,6:1321\n367#1,3:1328\n370#1,2:1332\n389#1,2:1334\n373#1,6:1336\n391#1:1342\n385#1,4:1343\n357#1,6:1347\n367#1,3:1354\n370#1,2:1358\n389#1,2:1360\n373#1,6:1362\n391#1:1368\n519#1,11:1385\n385#1,4:1396\n357#1,6:1400\n367#1,3:1407\n370#1,2:1411\n389#1:1413\n530#1,10:1414\n390#1:1424\n373#1,6:1425\n391#1:1431\n540#1,2:1432\n519#1,11:1434\n385#1,4:1445\n357#1,6:1449\n367#1,3:1456\n370#1,2:1460\n389#1:1462\n530#1,10:1463\n390#1:1473\n373#1,6:1474\n391#1:1480\n540#1,2:1481\n519#1,11:1483\n385#1,4:1494\n357#1,6:1498\n367#1,3:1505\n370#1,2:1509\n389#1:1511\n530#1,10:1512\n390#1:1522\n373#1,6:1523\n391#1:1529\n540#1,2:1530\n519#1,11:1532\n385#1,4:1543\n357#1,6:1547\n367#1,3:1554\n370#1,2:1558\n389#1:1560\n530#1,10:1561\n390#1:1571\n373#1,6:1572\n391#1:1578\n540#1,2:1579\n519#1,11:1581\n385#1,4:1592\n357#1,6:1596\n367#1,3:1603\n370#1,2:1607\n389#1:1609\n530#1,10:1610\n390#1:1620\n373#1,6:1621\n391#1:1627\n540#1,2:1628\n1826#2:1048\n1688#2:1049\n1826#2:1056\n1688#2:1060\n1826#2:1076\n1688#2:1080\n1826#2:1096\n1688#2:1100\n1826#2:1120\n1688#2:1124\n1826#2:1146\n1688#2:1150\n1826#2:1172\n1688#2:1176\n1826#2:1197\n1688#2:1201\n1826#2:1223\n1688#2:1227\n1826#2:1249\n1688#2:1253\n1826#2:1275\n1688#2:1279\n1826#2:1301\n1688#2:1305\n1826#2:1327\n1688#2:1331\n1826#2:1353\n1688#2:1357\n1619#2:1372\n1615#2:1373\n1795#2,3:1374\n1809#2,3:1377\n1733#2:1380\n1721#2:1381\n1715#2:1382\n1728#2:1383\n1818#2:1384\n1826#2:1406\n1688#2:1410\n1826#2:1455\n1688#2:1459\n1826#2:1504\n1688#2:1508\n1826#2:1553\n1688#2:1557\n1826#2:1602\n1688#2:1606\n849#3,3:1369\n*S KotlinDebug\n*F\n+ 1 LongLongMap.kt\nandroidx/collection/LongLongMap\n*L\n388#1:1050,6\n388#1:1057,3\n388#1:1061,9\n400#1:1070,6\n400#1:1077,3\n400#1:1081,9\n412#1:1090,6\n412#1:1097,3\n412#1:1101,9\n421#1:1110,4\n421#1:1114,6\n421#1:1121,3\n421#1:1125,2\n421#1:1127,2\n421#1:1129,6\n421#1:1135\n431#1:1136,4\n431#1:1140,6\n431#1:1147,3\n431#1:1151,2\n431#1:1153,2\n431#1:1155,6\n431#1:1161\n447#1:1162,4\n447#1:1166,6\n447#1:1173,3\n447#1:1177,2\n447#1:1179,2\n447#1:1181,6\n447#1:1187\n470#1:1188,3\n470#1:1191,6\n470#1:1198,3\n470#1:1202,2\n470#1:1204,2\n470#1:1206,6\n470#1:1212\n494#1:1213,4\n494#1:1217,6\n494#1:1224,3\n494#1:1228,2\n494#1:1230,2\n494#1:1232,6\n494#1:1238\n529#1:1239,4\n529#1:1243,6\n529#1:1250,3\n529#1:1254,2\n529#1:1256,2\n529#1:1258,6\n529#1:1264\n529#1:1265,4\n529#1:1269,6\n529#1:1276,3\n529#1:1280,2\n529#1:1282,2\n529#1:1284,6\n529#1:1290\n550#1:1291,4\n550#1:1295,6\n550#1:1302,3\n550#1:1306,2\n550#1:1308,2\n550#1:1310,6\n550#1:1316\n576#1:1317,4\n576#1:1321,6\n576#1:1328,3\n576#1:1332,2\n576#1:1334,2\n576#1:1336,6\n576#1:1342\n598#1:1343,4\n598#1:1347,6\n598#1:1354,3\n598#1:1358,2\n598#1:1360,2\n598#1:1362,6\n598#1:1368\n-1#1:1385,11\n-1#1:1396,4\n-1#1:1400,6\n-1#1:1407,3\n-1#1:1411,2\n-1#1:1413\n-1#1:1414,10\n-1#1:1424\n-1#1:1425,6\n-1#1:1431\n-1#1:1432,2\n-1#1:1434,11\n-1#1:1445,4\n-1#1:1449,6\n-1#1:1456,3\n-1#1:1460,2\n-1#1:1462\n-1#1:1463,10\n-1#1:1473\n-1#1:1474,6\n-1#1:1480\n-1#1:1481,2\n-1#1:1483,11\n-1#1:1494,4\n-1#1:1498,6\n-1#1:1505,3\n-1#1:1509,2\n-1#1:1511\n-1#1:1512,10\n-1#1:1522\n-1#1:1523,6\n-1#1:1529\n-1#1:1530,2\n-1#1:1532,11\n-1#1:1543,4\n-1#1:1547,6\n-1#1:1554,3\n-1#1:1558,2\n-1#1:1560\n-1#1:1561,10\n-1#1:1571\n-1#1:1572,6\n-1#1:1578\n-1#1:1579,2\n-1#1:1581,11\n-1#1:1592,4\n-1#1:1596,6\n-1#1:1603,3\n-1#1:1607,2\n-1#1:1609\n-1#1:1610,10\n-1#1:1620\n-1#1:1621,6\n-1#1:1627\n-1#1:1628,2\n362#1:1048\n369#1:1049\n388#1:1056\n388#1:1060\n400#1:1076\n400#1:1080\n412#1:1096\n412#1:1100\n421#1:1120\n421#1:1124\n431#1:1146\n431#1:1150\n447#1:1172\n447#1:1176\n470#1:1197\n470#1:1201\n494#1:1223\n494#1:1227\n529#1:1249\n529#1:1253\n529#1:1275\n529#1:1279\n550#1:1301\n550#1:1305\n576#1:1327\n576#1:1331\n598#1:1353\n598#1:1357\n618#1:1372\n621#1:1373\n625#1:1374,3\n626#1:1377,3\n627#1:1380\n628#1:1381\n628#1:1382\n632#1:1383\n635#1:1384\n-1#1:1406\n-1#1:1410\n-1#1:1455\n-1#1:1459\n-1#1:1504\n-1#1:1508\n-1#1:1553\n-1#1:1557\n-1#1:1602\n-1#1:1606\n617#1:1369,3\n*E\n"})
public abstract class AbstractC3574oOOO0Oo0 {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public long[] OooO00o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public long[] OooO0O0;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public long[] OooO0OO;

    @InterfaceC4816oooOoo0
    public int OooO0Oo;

    @InterfaceC4816oooOoo0
    public int OooO0o0;

    public AbstractC3574oOOO0Oo0() {
        this.OooO00o = C5431wo.OooO0o0;
        this.OooO0O0 = OOOOOO0.OooO0O0();
        this.OooO0OO = OOOOOO0.OooO0O0();
    }

    public static /* synthetic */ String Oooo0o(AbstractC3574oOOO0Oo0 abstractC3574oOOO0Oo0, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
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
        long[] jArr2 = abstractC3574oOOO0Oo0.OooO0O0;
        long[] jArr3 = abstractC3574oOOO0Oo0.OooO0OO;
        long[] jArr4 = abstractC3574oOOO0Oo0.OooO00o;
        int length = jArr4.length - 2;
        if (length < 0) {
            sb.append(charSequence7);
            break;
        }
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            long j = jArr4[i4];
            int i6 = i4;
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((j & 255) < 128) {
                        int i9 = (i6 << 3) + i8;
                        long j2 = jArr2[i9];
                        long j3 = jArr3[i9];
                        if (i5 == i3) {
                            sb.append(charSequence8);
                            break loop0;
                        }
                        if (i5 != 0) {
                            sb.append(charSequence5);
                        }
                        sb.append((CharSequence) interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(j2), Long.valueOf(j3)));
                        i5++;
                    }
                    j >>= 8;
                    i8++;
                    jArr4 = jArr4;
                }
                jArr = jArr4;
                if (i7 == 8) {
                }
                sb.append(charSequence7);
                break;
            }
            jArr = jArr4;
            if (i6 == length) {
                sb.append(charSequence7);
                break;
            }
            i4 = i6 + 1;
            jArr4 = jArr;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static /* synthetic */ String Oooo0o0(AbstractC3574oOOO0Oo0 abstractC3574oOOO0Oo0, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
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
        return abstractC3574oOOO0Oo0.Oooo0(charSequence, charSequence5, charSequence6, i3, charSequence4);
    }

    @InterfaceC5299ui
    public final int OooO(long j) {
        int iOooO00o = C4038oo00000.OooO00o(j) * C5431wo.OooOO0;
        int i = iOooO00o ^ (iOooO00o << 16);
        int i2 = i & 127;
        int i3 = this.OooO0Oo;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.OooO00o;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j2 = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j3 = (((long) i2) * C5431wo.OooOO0O) ^ j2;
            for (long j4 = (~j3) & (j3 - C5431wo.OooOO0O) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i4) & i3;
                if (this.OooO0O0[iNumberOfTrailingZeros] == j) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public final boolean OooO00o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr3[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        if (!interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i4]), Long.valueOf(jArr2[i4])).booleanValue()) {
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

    /* JADX WARN: Code duplicated, block: B:17:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060 A[LOOP:0: B:5:0x0016->B:18:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[SYNTHETIC] */
    public final boolean OooO0OO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr3[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i4]), Long.valueOf(jArr2[i4])).booleanValue()) {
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

    public final boolean OooO0Oo(long j) {
        return OooO(j) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:5:0x000d->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    public final boolean OooO0o(long j) {
        long[] jArr = this.OooO0OO;
        long[] jArr2 = this.OooO00o;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j2 = jArr2[i];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j2) < 128 && j == jArr[(i << 3) + i3]) {
                            return true;
                        }
                        j2 >>= 8;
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

    public final boolean OooO0o0(long j) {
        return OooO(j) >= 0;
    }

    public final int OooO0oO() {
        return OooOo00();
    }

    public final int OooO0oo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr3[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            if (interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i6]), Long.valueOf(jArr2[i6])).booleanValue()) {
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

    public final void OooOO0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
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
                        interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i4]), Long.valueOf(jArr2[i4]));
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

    public final void OooOO0o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO00o;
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
                        interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[(i << 3) + i3]));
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

    public final long OooOOO(long j) {
        int iOooO = OooO(j);
        if (iOooO >= 0) {
            return this.OooO0OO[iOooO];
        }
        throw new NoSuchElementException("Cannot find value for key " + j);
    }

    public final void OooOOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        long[] jArr = this.OooO0OO;
        long[] jArr2 = this.OooO00o;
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
                        interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[(i << 3) + i3]));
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

    public final long OooOOo(long j, long j2) {
        int iOooO = OooO(j);
        return iOooO >= 0 ? this.OooO0OO[iOooO] : j2;
    }

    public final long OooOOoo(long j, @InterfaceC1993ka InterfaceC4236oo0OO00o<Long> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        int iOooO = OooO(j);
        return iOooO < 0 ? interfaceC4236oo0OO00o.OooOO0O().longValue() : this.OooO0OO[iOooO];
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

    /* JADX WARN: Code duplicated, block: B:20:0x007d A[DONT_INVERT, PHI: r10
      0x007d: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:6:0x002e, B:19:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x007f A[LOOP:0: B:5:0x0020->B:21:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoOO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "");
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr3[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j & 255) < 128) {
                        int i5 = (i << 3) + i4;
                        long j2 = jArr[i5];
                        long j3 = jArr2[i5];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(j2), Long.valueOf(j3)));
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

    /* JADX WARN: Code duplicated, block: B:20:0x0087 A[DONT_INVERT, PHI: r11
      0x0087: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:6:0x0038, B:19:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0089 A[LOOP:0: B:5:0x0027->B:21:0x0089, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x008e A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "");
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr3[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j & 255) < 128) {
                        int i5 = (i << 3) + i4;
                        long j2 = jArr[i5];
                        long j3 = jArr2[i5];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append(charSequence);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(j2), Long.valueOf(j3)));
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

    /* JADX WARN: Code duplicated, block: B:21:0x0087 A[DONT_INVERT, PHI: r10
      0x0087: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:6:0x003a, B:20:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0089 A[LOOP:0: B:5:0x002c->B:22:0x0089, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        String str;
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length < 0) {
            str = "";
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr3[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j & 255) < 128) {
                        int i5 = (i << 3) + i4;
                        long j2 = jArr[i5];
                        long j3 = jArr2[i5];
                        if (i2 == -1) {
                            str = "...";
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append(charSequence);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(j2), Long.valueOf(j3)));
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
        long[] jArr;
        long[] jArr2;
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        long[] jArr3 = this.OooO0O0;
        long[] jArr4 = this.OooO0OO;
        long[] jArr5 = this.OooO00o;
        int length = jArr5.length - 2;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr5[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            long j2 = jArr3[i6];
                            long j3 = jArr4[i6];
                            if (i3 == i) {
                                sb.append(charSequence4);
                            } else {
                                if (i3 != 0) {
                                    sb.append(charSequence);
                                }
                                sb.append(j2);
                                sb.append('=');
                                sb.append(j3);
                                i3++;
                            }
                        }
                        j >>= 8;
                        i5++;
                        jArr5 = jArr5;
                        length = length;
                        jArr3 = jArr3;
                    }
                    jArr = jArr3;
                    jArr2 = jArr5;
                    int i7 = length;
                    if (i4 != 8) {
                        break;
                    }
                    length = i7;
                } else {
                    jArr = jArr3;
                    jArr2 = jArr5;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                jArr5 = jArr2;
                jArr3 = jArr;
            }
            sb.append(charSequence3);
        } else {
            sb.append(charSequence3);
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

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo00o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        CharSequence charSequence4 = charSequence;
        C4897ooooo0.OooOOOo(charSequence4, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length < 0) {
            sb.append(charSequence3);
            break;
        }
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            long j = jArr3[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j & 255) < 128) {
                        int i6 = (i2 << 3) + i5;
                        long j2 = jArr[i6];
                        long j3 = jArr2[i6];
                        if (i3 == i) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i3 != 0) {
                            sb.append(charSequence4);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(j2), Long.valueOf(j3)));
                        i3++;
                    }
                    j >>= 8;
                    i5++;
                    charSequence4 = charSequence;
                }
                if (i4 == 8) {
                }
                sb.append(charSequence3);
                break;
            }
            if (i2 == length) {
                sb.append(charSequence3);
                break;
            }
            i2++;
            charSequence4 = charSequence;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009a A[PHI: r12
      0x009a: PHI (r12v2 int) = (r12v1 int), (r12v3 int) binds: [B:6:0x004c, B:19:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x009d A[LOOP:0: B:5:0x003a->B:22:0x009d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a4 A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0O0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        CharSequence charSequence5 = charSequence;
        C4897ooooo0.OooOOOo(charSequence5, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length < 0) {
            sb.append(charSequence3);
            break;
        }
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            long j = jArr3[i2];
            int i4 = i2;
            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                if (i4 == length) {
                    sb.append(charSequence3);
                    break;
                }
                i2 = i4 + 1;
                charSequence5 = charSequence;
            } else {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j & 255) < 128) {
                        int i7 = (i4 << 3) + i6;
                        long j2 = jArr[i7];
                        long j3 = jArr2[i7];
                        if (i3 == i) {
                            sb.append(charSequence4);
                            break loop0;
                        }
                        if (i3 != 0) {
                            sb.append(charSequence5);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(j2), Long.valueOf(j3)));
                        i3++;
                    }
                    j >>= 8;
                    i6++;
                    charSequence5 = charSequence;
                }
                if (i5 == 8) {
                    if (i4 == length) {
                        i2 = i4 + 1;
                        charSequence5 = charSequence;
                    }
                }
                sb.append(charSequence3);
                break;
            }
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0093 A[DONT_INVERT, PHI: r11
      0x0093: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:6:0x0044, B:19:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0095 A[LOOP:0: B:5:0x0033->B:21:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x009a A[SYNTHETIC] */
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length < 0) {
            sb.append(charSequence3);
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr3[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j & 255) < 128) {
                        int i5 = (i << 3) + i4;
                        long j2 = jArr[i5];
                        long j3 = jArr2[i5];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append(charSequence);
                        }
                        sb.append(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(j2), Long.valueOf(j3)));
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

    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0069 A[LOOP:0: B:14:0x0027->B:28:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x006c A[SYNTHETIC] */
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3574oOOO0Oo0)) {
            return false;
        }
        AbstractC3574oOOO0Oo0 abstractC3574oOOO0Oo0 = (AbstractC3574oOOO0Oo0) obj;
        if (abstractC3574oOOO0Oo0.OooOo00() != OooOo00()) {
            return false;
        }
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr3[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            if (jArr2[i5] != abstractC3574oOOO0Oo0.OooOOO(jArr[i5])) {
                                return false;
                            }
                            i2 = 8;
                        }
                        j >>= i2;
                    }
                    if (i3 == i2) {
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
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iOooO00o = 0;
            while (true) {
                long j = jArr3[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            iOooO00o += C4038oo00000.OooO00o(jArr[i5]) ^ C4038oo00000.OooO00o(jArr2[i5]);
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return iOooO00o;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    i = iOooO00o;
                }
            }
        }
        return i;
    }

    @InterfaceC1993ka
    public String toString() {
        int i;
        int i2;
        int i3;
        if (OooOo()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        long[] jArr = this.OooO0O0;
        long[] jArr2 = this.OooO0OO;
        long[] jArr3 = this.OooO00o;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                long j = jArr3[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((255 & j) < 128) {
                            int i8 = (i4 << 3) + i7;
                            i2 = i4;
                            long j2 = jArr[i8];
                            i3 = i7;
                            long j3 = jArr2[i8];
                            sb.append(j2);
                            sb.append("=");
                            sb.append(j3);
                            i5++;
                            if (i5 < this.OooO0o0) {
                                sb.append(',');
                                sb.append(' ');
                            }
                        } else {
                            i2 = i4;
                            i3 = i7;
                        }
                        j >>= 8;
                        i7 = i3 + 1;
                        i4 = i2;
                    }
                    int i9 = i4;
                    if (i6 != 8) {
                        break;
                    }
                    i = i9;
                } else {
                    i = i4;
                }
                if (i == length) {
                    break;
                }
                i4 = i + 1;
            }
        }
        sb.append('}');
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "s.append('}').toString()");
        return string;
    }

    public /* synthetic */ AbstractC3574oOOO0Oo0(C3469oOO000oo c3469oOO000oo) {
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
