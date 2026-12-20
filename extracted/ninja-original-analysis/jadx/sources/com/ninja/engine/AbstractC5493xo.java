package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.xo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1100:1\n267#1,4:1101\n237#1,7:1105\n248#1,3:1113\n251#1,2:1117\n272#1,2:1119\n254#1,6:1121\n274#1:1127\n267#1,4:1128\n237#1,7:1132\n248#1,3:1140\n251#1,2:1144\n272#1,2:1146\n254#1,6:1148\n274#1:1154\n267#1,4:1155\n237#1,7:1159\n248#1,3:1167\n251#1,2:1171\n272#1,2:1173\n254#1,6:1175\n274#1:1181\n237#1,7:1184\n248#1,3:1192\n251#1,9:1196\n267#1,4:1205\n237#1,7:1209\n248#1,3:1217\n251#1,2:1221\n272#1,2:1223\n254#1,6:1225\n274#1:1231\n267#1,4:1232\n237#1,7:1236\n248#1,3:1244\n251#1,2:1248\n272#1,2:1250\n254#1,6:1252\n274#1:1258\n267#1,4:1259\n237#1,7:1263\n248#1,3:1271\n251#1,2:1275\n272#1,2:1277\n254#1,6:1279\n274#1:1285\n433#1:1286\n434#1:1290\n436#1,2:1292\n438#1,3:1295\n441#1:1301\n442#1:1305\n443#1:1307\n444#1,4:1310\n450#1:1315\n451#1,8:1317\n267#1,4:1325\n237#1,7:1329\n248#1,3:1337\n251#1,2:1341\n272#1,2:1343\n254#1,6:1345\n274#1:1351\n267#1,4:1352\n237#1,7:1356\n248#1,3:1364\n251#1,2:1368\n272#1,2:1370\n254#1,6:1372\n274#1:1378\n267#1,4:1379\n237#1,7:1383\n248#1,3:1391\n251#1,2:1395\n272#1,2:1397\n254#1,6:1399\n274#1:1405\n1826#2:1112\n1688#2:1116\n1826#2:1139\n1688#2:1143\n1826#2:1166\n1688#2:1170\n1826#2:1182\n1688#2:1183\n1826#2:1191\n1688#2:1195\n1826#2:1216\n1688#2:1220\n1826#2:1243\n1688#2:1247\n1826#2:1270\n1688#2:1274\n1605#2,3:1287\n1619#2:1291\n1615#2:1294\n1795#2,3:1298\n1809#2,3:1302\n1733#2:1306\n1721#2:1308\n1715#2:1309\n1728#2:1314\n1818#2:1316\n1826#2:1336\n1688#2:1340\n1826#2:1363\n1688#2:1367\n1826#2:1390\n1688#2:1394\n1605#2,3:1406\n1619#2:1409\n1615#2:1410\n1795#2,3:1411\n1809#2,3:1414\n1733#2:1417\n1721#2:1418\n1715#2:1419\n1728#2:1420\n1818#2:1421\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n201#1:1101,4\n201#1:1105,7\n201#1:1113,3\n201#1:1117,2\n201#1:1119,2\n201#1:1121,6\n201#1:1127\n214#1:1128,4\n214#1:1132,7\n214#1:1140,3\n214#1:1144,2\n214#1:1146,2\n214#1:1148,6\n214#1:1154\n227#1:1155,4\n227#1:1159,7\n227#1:1167,3\n227#1:1171,2\n227#1:1173,2\n227#1:1175,6\n227#1:1181\n270#1:1184,7\n270#1:1192,3\n270#1:1196,9\n284#1:1205,4\n284#1:1209,7\n284#1:1217,3\n284#1:1221,2\n284#1:1223,2\n284#1:1225,6\n284#1:1231\n297#1:1232,4\n297#1:1236,7\n297#1:1244,3\n297#1:1248,2\n297#1:1250,2\n297#1:1252,6\n297#1:1258\n318#1:1259,4\n318#1:1263,7\n318#1:1271,3\n318#1:1275,2\n318#1:1277,2\n318#1:1279,6\n318#1:1285\n329#1:1286\n329#1:1290\n329#1:1292,2\n329#1:1295,3\n329#1:1301\n329#1:1305\n329#1:1307\n329#1:1310,4\n329#1:1315\n329#1:1317,8\n352#1:1325,4\n352#1:1329,7\n352#1:1337,3\n352#1:1341,2\n352#1:1343,2\n352#1:1345,6\n352#1:1351\n378#1:1352,4\n378#1:1356,7\n378#1:1364,3\n378#1:1368,2\n378#1:1370,2\n378#1:1372,6\n378#1:1378\n407#1:1379,4\n407#1:1383,7\n407#1:1391,3\n407#1:1395,2\n407#1:1397,2\n407#1:1399,6\n407#1:1405\n201#1:1112\n201#1:1116\n214#1:1139\n214#1:1143\n227#1:1166\n227#1:1170\n243#1:1182\n250#1:1183\n270#1:1191\n270#1:1195\n284#1:1216\n284#1:1220\n297#1:1243\n297#1:1247\n318#1:1270\n318#1:1274\n329#1:1287,3\n329#1:1291\n329#1:1294\n329#1:1298,3\n329#1:1302,3\n329#1:1306\n329#1:1308\n329#1:1309\n329#1:1314\n329#1:1316\n352#1:1336\n352#1:1340\n378#1:1363\n378#1:1367\n407#1:1390\n407#1:1394\n433#1:1406,3\n434#1:1409\n437#1:1410\n440#1:1411,3\n441#1:1414,3\n442#1:1417\n443#1:1418\n443#1:1419\n447#1:1420\n450#1:1421\n*E\n"})
public abstract class AbstractC5493xo<E> {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public long[] OooO00o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public Object[] OooO0O0;

    @InterfaceC4816oooOoo0
    public int OooO0OO;

    @InterfaceC4816oooOoo0
    public int OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.xo$OooO00o */
    @InterfaceC1585eu({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSet$SetWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1100:1\n1855#2,2:1101\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSet$SetWrapper\n*L\n478#1:1101,2\n*E\n"})
    public class OooO00o implements Set<E>, InterfaceC4855oooo0o0o {

        /* JADX INFO: renamed from: com.ninja.engine.xo$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC1585eu({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSet$SetWrapper$iterator$1\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1100:1\n267#2,4:1101\n237#2,7:1105\n248#2,3:1113\n251#2,2:1117\n272#2,2:1119\n254#2,6:1121\n274#2:1127\n1826#3:1112\n1688#3:1116\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSet$SetWrapper$iterator$1\n*L\n494#1:1101,4\n494#1:1105,7\n494#1:1113,3\n494#1:1117,2\n494#1:1119,2\n494#1:1121,6\n494#1:1127\n494#1:1112\n494#1:1116\n*E\n"})
        @InterfaceC3445oO0oooO0(c = "androidx.collection.ScatterSet$SetWrapper$iterator$1", f = "ScatterSet.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {495}, m = "invokeSuspend", n = {"$this$iterator", "k$iv", "m$iv$iv", "lastIndex$iv$iv", "i$iv$iv", "slot$iv$iv", "bitCount$iv$iv", "j$iv$iv"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
        public static final class C0152OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super E>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public int OooOo;
            public Object OooOo0;
            public Object OooOo0O;
            public int OooOo0o;
            public int OooOoO;
            public int OooOoO0;
            public long OooOoOO;
            public /* synthetic */ Object OooOoo;
            public int OooOoo0;
            public final /* synthetic */ AbstractC5493xo<E> OooOooO;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0152OooO00o(AbstractC5493xo<E> abstractC5493xo, InterfaceC3787oOo00OOO<? super C0152OooO00o> interfaceC3787oOo00OOO) {
                super(2, interfaceC3787oOo00OOO);
                this.OooOooO = abstractC5493xo;
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                C0152OooO00o c0152OooO00o = new C0152OooO00o(this.OooOooO, interfaceC3787oOo00OOO);
                c0152OooO00o.OooOoo = obj;
                return c0152OooO00o;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0055  */
            /* JADX WARN: Code duplicated, block: B:21:0x0092 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:22:0x0094  */
            /* JADX WARN: Code duplicated, block: B:24:0x009a  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0053 -> B:23:0x0098). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0055 -> B:14:0x0066). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006f -> B:20:0x008f). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008c -> B:20:0x008f). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @com.ninja.engine.InterfaceC0687Ja
            public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r22) {
                /*
                    r21 = this;
                    r0 = r21
                    java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                    int r2 = r0.OooOoo0
                    r3 = 0
                    r4 = 8
                    r5 = 1
                    if (r2 == 0) goto L32
                    if (r2 != r5) goto L2a
                    int r2 = r0.OooOoO
                    int r6 = r0.OooOoO0
                    long r7 = r0.OooOoOO
                    int r9 = r0.OooOo
                    int r10 = r0.OooOo0o
                    java.lang.Object r11 = r0.OooOo0O
                    long[] r11 = (long[]) r11
                    java.lang.Object r12 = r0.OooOo0
                    java.lang.Object[] r12 = (java.lang.Object[]) r12
                    java.lang.Object r13 = r0.OooOoo
                    com.ninja.engine.dq r13 = (com.ninja.engine.AbstractC1505dq) r13
                    com.ninja.engine.C1301an.OooOOO(r22)
                    goto L8f
                L2a:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
                L32:
                    com.ninja.engine.C1301an.OooOOO(r22)
                    java.lang.Object r2 = r0.OooOoo
                    com.ninja.engine.dq r2 = (com.ninja.engine.AbstractC1505dq) r2
                    com.ninja.engine.xo<E> r6 = r0.OooOooO
                    java.lang.Object[] r7 = r6.OooO0O0
                    long[] r6 = r6.OooO00o
                    int r8 = r6.length
                    int r8 = r8 + (-2)
                    if (r8 < 0) goto L9d
                    r9 = 0
                L45:
                    r10 = r6[r9]
                    long r12 = ~r10
                    r14 = 7
                    long r12 = r12 << r14
                    long r12 = r12 & r10
                    r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                    long r12 = r12 & r14
                    int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                    if (r16 == 0) goto L98
                    int r12 = r9 - r8
                    int r12 = ~r12
                    int r12 = r12 >>> 31
                    int r12 = 8 - r12
                    r13 = r2
                    r2 = 0
                    r19 = r10
                    r11 = r6
                    r10 = r8
                    r6 = r12
                    r12 = r7
                    r7 = r19
                L66:
                    if (r2 >= r6) goto L92
                    r14 = 255(0xff, double:1.26E-321)
                    long r14 = r14 & r7
                    r16 = 128(0x80, double:6.3E-322)
                    int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                    if (r18 >= 0) goto L8f
                    int r14 = r9 << 3
                    int r14 = r14 + r2
                    r14 = r12[r14]
                    r0.OooOoo = r13
                    r0.OooOo0 = r12
                    r0.OooOo0O = r11
                    r0.OooOo0o = r10
                    r0.OooOo = r9
                    r0.OooOoOO = r7
                    r0.OooOoO0 = r6
                    r0.OooOoO = r2
                    r0.OooOoo0 = r5
                    java.lang.Object r14 = r13.OooO00o(r14, r0)
                    if (r14 != r1) goto L8f
                    return r1
                L8f:
                    long r7 = r7 >> r4
                    int r2 = r2 + r5
                    goto L66
                L92:
                    if (r6 != r4) goto L9d
                    r8 = r10
                    r6 = r11
                    r7 = r12
                    r2 = r13
                L98:
                    if (r9 == r8) goto L9d
                    int r9 = r9 + 1
                    goto L45
                L9d:
                    com.ninja.engine.hE r1 = com.ninja.engine.C1736hE.OooO00o
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.AbstractC5493xo.OooO00o.C0152OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
            public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super E> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                return ((C0152OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
            }
        }

        public OooO00o() {
        }

        public int OooO00o() {
            return AbstractC5493xo.this.OooO0Oo;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC5493xo.this.OooO0o0(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            AbstractC5493xo<E> abstractC5493xo = AbstractC5493xo.this;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!abstractC5493xo.OooO0o0((E) it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC5493xo.this.OooOOo();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<E> iterator() {
            return C1639fq.OooO00o(new C0152OooO00o(AbstractC5493xo.this, null));
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public final /* bridge */ int size() {
            return OooO00o();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return C3107o0oooO0O.OooO00o(this);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            C4897ooooo0.OooOOOo(tArr, "array");
            return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xo$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<E, CharSequence> {
        public final /* synthetic */ AbstractC5493xo<E> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(AbstractC5493xo<E> abstractC5493xo) {
            super(1);
            this.OooOo00 = abstractC5493xo;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final CharSequence OooOoO(E e) {
            return e == this.OooOo00 ? "(this)" : String.valueOf(e);
        }
    }

    public AbstractC5493xo() {
        this.OooO00o = C5431wo.OooO0o0;
        this.OooO0O0 = C4554ooOOOOoO.OooO0OO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String OooOoOO(AbstractC5493xo abstractC5493xo, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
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
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return abstractC5493xo.OooOoO(charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x003e A[LOOP:0: B:5:0x000b->B:16:0x003e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0041 A[SYNTHETIC] */
    public final E OooO() {
        Object[] objArr = this.OooO0O0;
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
                            return (E) objArr[(i << 3) + i3];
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
        throw new NoSuchElementException("The ScatterSet is empty");
    }

    public final boolean OooO00o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO0O0;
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
                    if ((255 & j) < 128 && !interfaceC4234oo0OO00.OooOoO(objArr[(i << 3) + i3]).booleanValue()) {
                        return false;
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
        return this.OooO0Oo != 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0054 A[LOOP:0: B:5:0x0014->B:18:0x0054, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[SYNTHETIC] */
    public final boolean OooO0OO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO0O0;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && interfaceC4234oo0OO00.OooOoO(objArr[(i << 3) + i3]).booleanValue()) {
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

    @InterfaceC1993ka
    public final Set<E> OooO0Oo() {
        return new OooO00o();
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooO0o() {
        return OooOOo0();
    }

    public final boolean OooO0o0(E e) {
        int iNumberOfTrailingZeros;
        int iHashCode = (e != null ? e.hashCode() : 0) * C5431wo.OooOO0;
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.OooO0OO;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.OooO00o;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (((long) i2) * C5431wo.OooOO0O) ^ j;
            for (long j3 = (~j2) & (j2 - C5431wo.OooOO0O) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (C4897ooooo0.OooO0oO(this.OooO0O0[iNumberOfTrailingZeros], e)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooO0oO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO0O0;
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
                        if ((255 & j) < 128 && interfaceC4234oo0OO00.OooOoO(objArr[(i2 << 3) + i5]).booleanValue()) {
                            i3++;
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

    public final int OooO0oo(E e) {
        int i = 0;
        int iHashCode = (e != null ? e.hashCode() : 0) * C5431wo.OooOO0;
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.OooO0OO;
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
                if (C4897ooooo0.OooO0oO(this.OooO0O0[iNumberOfTrailingZeros], e)) {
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

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:5:0x0014->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v4, types: [E, java.lang.Object] */
    public final E OooOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO0O0;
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
                            ?? r12 = (Object) objArr[(i << 3) + i3];
                            if (interfaceC4234oo0OO00.OooOoO(r12).booleanValue()) {
                                return r12;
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
        throw new NoSuchElementException("Could not find a match");
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [E, java.lang.Object] */
    @InterfaceC0687Ja
    public final E OooOO0O(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO0O0;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        ?? r12 = (Object) objArr[(i << 3) + i3];
                        if (interfaceC4234oo0OO00.OooOoO(r12).booleanValue()) {
                            return r12;
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return null;
                }
            }
            if (i == length) {
                return null;
            }
            i++;
        }
    }

    public final void OooOO0o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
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

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooOOO() {
        return this.OooO0OO;
    }

    @InterfaceC5299ui
    public final void OooOOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, C1736hE> interfaceC4234oo0OO00) {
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

    public final boolean OooOOo() {
        return this.OooO0Oo == 0;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooOOo0() {
        return this.OooO0Oo;
    }

    public final boolean OooOOoo() {
        return this.OooO0Oo != 0;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return OooOoOO(this, charSequence, charSequence2, charSequence3, i, null, null, 48, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        return OooOoOO(this, charSequence, null, null, 0, null, null, 62, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo00() {
        return OooOoOO(this, null, null, null, 0, null, null, 63, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        return OooOoOO(this, charSequence, charSequence2, null, 0, null, null, 60, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo0o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return OooOoOO(this, charSequence, charSequence2, charSequence3, 0, null, null, 56, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr = this.OooO0O0;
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
                int i4 = 8;
                int i5 = 8 - ((~(i2 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((j & 255) < 128) {
                        Object obj = objArr[(i2 << 3) + i6];
                        if (i3 == i) {
                            sb.append(charSequence4);
                            break loop0;
                        }
                        if (i3 != 0) {
                            sb.append(charSequence);
                        }
                        if (interfaceC4234oo0OO00 == null) {
                            sb.append(obj);
                        } else {
                            sb.append(interfaceC4234oo0OO00.OooOoO(obj));
                        }
                        i3++;
                        i4 = 8;
                    }
                    j >>= i4;
                }
                if (i5 == i4) {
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
    public final String OooOoO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        return OooOoOO(this, charSequence, charSequence2, charSequence3, i, charSequence4, null, 32, null);
    }

    public final boolean OooOoo0() {
        return this.OooO0Oo == 0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[LOOP:0: B:14:0x0025->B:26:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC5493xo)) {
            return false;
        }
        AbstractC5493xo abstractC5493xo = (AbstractC5493xo) obj;
        if (abstractC5493xo.OooOOo0() != OooOOo0()) {
            return false;
        }
        Object[] objArr = this.OooO0O0;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !abstractC5493xo.OooO0o0(objArr[(i << 3) + i3])) {
                            return false;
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
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iHashCode = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i2 << 3) + i4];
                            iHashCode += obj != null ? obj.hashCode() : 0;
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return iHashCode;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    i = iHashCode;
                }
            }
        }
        return i;
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOoOO(this, null, "[", "]", 0, null, new OooO0O0(this), 25, null);
    }

    public /* synthetic */ AbstractC5493xo(C3469oOO000oo c3469oOO000oo) {
        this();
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOOO() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOOo() {
    }
}
