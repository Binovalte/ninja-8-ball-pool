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
        public final /* synthetic */ AbstractC5493xo<E> OooOOoo;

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

            public C0152OooO00o(AbstractC5493xo<E> r1, InterfaceC3787oOo00OOO<? super C0152OooO00o> r2) {
                this.OooOooO = r1;
                super(2, r2);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC1993ka
            public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                C0152OooO00o r0 = new C0152OooO00o(this.OooOooO, r4);
                r0.OooOoo = r3;
                return r0;
            }

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0053 -> B:23:0x0098). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0055 -> B:14:0x0066). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006f -> B:20:0x008f). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008c -> B:20:0x008f). Please report as a decompilation issue!!! */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object r22) {
                Object r1 = C4886ooooOo.OooOO0o();
                int r2 = this.OooOoo0;
                if (r2 == 0) goto L8;
                if (r2 != 1) goto L7;
                int r3 = this.OooOoO;
                int r6 = this.OooOoO0;
                long r7 = this.OooOoOO;
                int r9 = this.OooOo;
                int r10 = this.OooOo0o;
                long[] r11 = (long[]) this.OooOo0O;
                Object[] r12 = (Object[]) this.OooOo0;
                AbstractC1505dq r13 = (AbstractC1505dq) this.OooOoo;
                C1301an.OooOOO(r22);
            L20:
                r7 = r7 >> 8;
                r3 = r3 + 1;
            L14:
                if (r3 < r6) goto L16;
                if (r6 != 8) goto L26;
                int r8 = r10;
                long[] r14 = r11;
                Object[] r15 = r12;
                AbstractC1505dq r4 = r13;
            L23:
                if (r9 == r8) goto L26;
                r9 = r9 + 1;
            L11:
                long r16 = r14[r9];
                if (((((~r16) << 7) & r16) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
                r13 = r4;
                r3 = 0;
                r11 = r14;
                r10 = r8;
                r6 = 8 - ((~(r9 - r8)) >>> 31);
                r12 = r15;
                r7 = r16;
            L26:
                return C1736hE.OooO00o;
            L16:
                if ((255 & r7) >= 128) goto L20;
                Object r17 = r12[(r9 << 3) + r3];
                this.OooOoo = r13;
                this.OooOo0 = r12;
                this.OooOo0O = r11;
                this.OooOo0o = r10;
                this.OooOo = r9;
                this.OooOoOO = r7;
                this.OooOoO0 = r6;
                this.OooOoO = r3;
                this.OooOoo0 = 1;
                if (r13.OooO00o(r17, this) != r1) goto L20;
                return r1;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                C1301an.OooOOO(r22);
                r4 = (AbstractC1505dq) this.OooOoo;
                AbstractC5493xo<E> r18 = this.OooOooO;
                r15 = r18.OooO0O0;
                r14 = r18.OooO00o;
                r8 = r14.length - 2;
                if (r8 < 0) goto L26;
                r9 = 0;
                goto L11
            }

            @InterfaceC0687Ja
            public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super E> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return ((C0152OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                return Oooo0oo((AbstractC1505dq) r1, r2);
            }
        }

        public OooO00o(AbstractC5493xo r1) {
            this.OooOOoo = r1;
        }

        public int OooO00o() {
            return this.OooOOoo.OooO0Oo;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(E r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends E> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object r2) {
            return this.OooOOoo.OooO0o0(r2);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> r3) {
            C4897ooooo0.OooOOOo(r3, "elements");
            AbstractC5493xo<E> r0 = this.OooOOoo;
            Iterator<T> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L9;
            if (r0.OooO0o0((E) r4.next()) == true) goto L4;
            return false;
        L9:
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return this.OooOOoo.OooOOo();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<E> iterator() {
            return C1581eq.OooO00o(new C0152OooO00o(this.OooOOoo, null));
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<? extends Object> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<? extends Object> r2) {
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
        public <T> T[] toArray(T[] r2) {
            C4897ooooo0.OooOOOo(r2, "array");
            return (T[]) C3107o0oooO0O.OooO0O0(this, r2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xo$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<E, CharSequence> {
        public final /* synthetic */ AbstractC5493xo<E> OooOo00;

        public OooO0O0(AbstractC5493xo<E> r1) {
            this.OooOo00 = r1;
            super(1);
        }

        @InterfaceC1993ka
        public final CharSequence OooO0OO(E r2) {
            if (r2 != this.OooOo00) goto L6;
            return "(this)";
        L6:
            return String.valueOf(r2);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ CharSequence OooOoO(Object r1) {
            return OooO0OO(r1);
        }
    }

    public AbstractC5493xo() {
        this.OooO00o = C5431wo.OooO0o0;
        this.OooO0O0 = C4554ooOOOOoO.OooO0OO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String OooOoOO(AbstractC5493xo r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, InterfaceC4234oo0OO00 r10, int r11, Object r12) {
        if (r12 != null) goto L27;
        if ((r11 & 1) == 0) goto L6;
        r5 = ", ";
    L6:
        CharSequence r0 = "";
        if ((r11 & 2) == 0) goto L9;
        CharSequence r13 = "";
    L11:
        if ((r11 & 4) != 0) goto L15;
        r0 = r7;
    L15:
        if ((r11 & 8) == 0) goto L17;
        int r1 = -1;
    L19:
        if ((r11 & 16) == 0) goto L21;
        r9 = "...";
    L21:
        CharSequence r2 = r9;
        if ((r11 & 32) == 0) goto L24;
        r10 = null;
    L24:
        InterfaceC4234oo0OO00 r3 = r10;
        return r4.OooOoO(r5, r13, r0, r1, r2, r3);
    L17:
        r1 = r8;
        goto L19
    L9:
        r13 = r6;
        goto L11
    L27:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final E OooO() {
        Object[] r0 = this.OooO0O0;
        long[] r1 = this.OooO00o;
        int r2 = r1.length - 2;
        if (r2 < 0) goto L18;
        int r4 = 0;
    L5:
        long r5 = r1[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L15;
        int r7 = 8 - ((~(r4 - r2)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L14;
        if ((255 & r5) < 128) goto L12;
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L8
    L12:
        return (E) r0[(r4 << 3) + r9];
    L14:
        if (r7 != 8) goto L18;
    L15:
        if (r4 == r2) goto L18;
        r4 = r4 + 1;
    L18:
        throw new NoSuchElementException("The ScatterSet is empty");
    }

    public final boolean OooO00o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> r18) {
        C4897ooooo0.OooOOOo(r18, "predicate");
        Object[] r2 = this.OooO0O0;
        long[] r3 = this.OooO00o;
        int r4 = r3.length - 2;
        if (r4 < 0) goto L18;
        int r6 = 0;
    L5:
        long r7 = r3[r6];
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r9 = 8 - ((~(r6 - r4)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L15;
        if ((255 & r7) >= 128) goto L14;
        if (r18.OooOoO(r2[(r6 << 3) + r11]).booleanValue() == true) goto L14;
        return false;
    L14:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L15:
        if (r9 == 8) goto L16;
        return true;
    L16:
        if (r6 == r4) goto L26;
        r6 = r6 + 1;
        goto L5
    L26:
        return true;
    L18:
        return true;
    }

    public final boolean OooO0O0() {
        if (this.OooO0Oo == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean OooO0OO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> r18) {
        C4897ooooo0.OooOOOo(r18, "predicate");
        Object[] r2 = this.OooO0O0;
        long[] r3 = this.OooO00o;
        int r4 = r3.length - 2;
        if (r4 < 0) goto L19;
        int r6 = 0;
    L5:
        long r7 = r3[r6];
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L17;
        int r9 = 8 - ((~(r6 - r4)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L16;
        if ((255 & r7) >= 128) goto L15;
        if (r18.OooOoO(r2[(r6 << 3) + r11]).booleanValue() == false) goto L15;
        return true;
    L15:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L16:
        if (r9 != 8) goto L19;
    L17:
        if (r6 == r4) goto L19;
        r6 = r6 + 1;
    L19:
        return false;
    }

    @InterfaceC1993ka
    public final Set<E> OooO0Oo() {
        return new OooO00o(this);
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooO0o() {
        return OooOOo0();
    }

    public final boolean OooO0o0(E r18) {
        if (r18 == null) goto L5;
        int r3 = r18.hashCode();
    L6:
        int r4 = r3 * C5431wo.OooOO0;
        int r5 = r4 ^ (r4 << 16);
        int r6 = r5 & 127;
        int r7 = this.OooO0OO;
        int r8 = (r5 >>> 7) & r7;
        int r9 = 0;
    L7:
        long[] r10 = this.OooO00o;
        int r11 = r8 >> 3;
        int r12 = (r8 & 7) << 3;
        long r13 = ((r10[r11 + 1] << (64 - r12)) & ((-r12) >> 63)) | (r10[r11] >>> r12);
        long r14 = (((long) r6) * C5431wo.OooOO0O) ^ r13;
        long r15 = ((~r14) & (r14 - C5431wo.OooOO0O)) & (-9187201950435737472L);
    L9:
        if (r15 == 0) goto L15;
        int r16 = ((Long.numberOfTrailingZeros(r15) >> 3) + r8) & r7;
        if (C4897ooooo0.OooO0oO(this.OooO0O0[r16], r18) == true) goto L17;
        r15 = r15 & (r15 - 1);
    L17:
        if (r16 < 0) goto L24;
        return true;
    L24:
        return false;
    L15:
        if (((r13 & ((~r13) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r9 = r9 + 8;
        r8 = (r8 + r9) & r7;
        goto L7
    L16:
        r16 = -1;
        goto L17
    L5:
        r3 = 0;
        goto L6
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooO0oO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> r19) {
        C4897ooooo0.OooOOOo(r19, "predicate");
        Object[] r2 = this.OooO0O0;
        long[] r3 = this.OooO00o;
        int r4 = r3.length - 2;
        int r5 = 0;
        if (r4 < 0) goto L20;
        int r6 = 0;
        int r7 = 0;
    L5:
        long r8 = r3[r6];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r10 = 8 - ((~(r6 - r4)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L15;
        if ((255 & r8) >= 128) goto L14;
        if (r19.OooOoO(r2[(r6 << 3) + r12]).booleanValue() == false) goto L14;
        r7 = r7 + 1;
    L14:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L15:
        if (r10 == 8) goto L16;
        return r7;
    L16:
        if (r6 == r4) goto L18;
        r6 = r6 + 1;
        goto L5
    L18:
        r5 = r7;
    L20:
        return r5;
    }

    public final int OooO0oo(E r14) {
        int r0 = 0;
        if (r14 == null) goto L5;
        int r1 = r14.hashCode();
    L6:
        int r2 = r1 * C5431wo.OooOO0;
        int r3 = r2 ^ (r2 << 16);
        int r4 = r3 & 127;
        int r5 = this.OooO0OO;
        int r6 = r3 >>> 7;
    L7:
        int r7 = r6 & r5;
        long[] r8 = this.OooO00o;
        int r9 = r7 >> 3;
        int r10 = (r7 & 7) << 3;
        long r11 = ((r8[r9 + 1] << (64 - r10)) & ((-r10) >> 63)) | (r8[r9] >>> r10);
        long r12 = (((long) r4) * C5431wo.OooOO0O) ^ r11;
        long r13 = ((~r12) & (r12 - C5431wo.OooOO0O)) & (-9187201950435737472L);
    L9:
        if (r13 == 0) goto L15;
        int r15 = ((Long.numberOfTrailingZeros(r13) >> 3) + r7) & r5;
        if (C4897ooooo0.OooO0oO(this.OooO0O0[r15], r14) == true) goto L12;
        r13 = r13 & (r13 - 1);
        goto L9
    L12:
        return r15;
    L15:
        if (((r11 & ((~r11) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r0 = r0 + 8;
        r6 = r7 + r0;
        goto L7
    L16:
        return -1;
    L5:
        r1 = 0;
        goto L6
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [E, java.lang.Object] */
    public final E OooOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> r18) {
        C4897ooooo0.OooOOOo(r18, "predicate");
        Object[] r2 = this.OooO0O0;
        long[] r3 = this.OooO00o;
        int r4 = r3.length - 2;
        if (r4 < 0) goto L19;
        int r6 = 0;
    L5:
        long r7 = r3[r6];
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r9 = 8 - ((~(r6 - r4)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L15;
        if ((255 & r7) >= 128) goto L14;
        ?? r12 = (Object) r2[(r6 << 3) + r11];
        if (r18.OooOoO(r12).booleanValue() == false) goto L14;
        return r12;
    L14:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L15:
        if (r9 != 8) goto L19;
    L16:
        if (r6 == r4) goto L19;
        r6 = r6 + 1;
    L19:
        throw new NoSuchElementException("Could not find a match");
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [E, java.lang.Object] */
    @InterfaceC0687Ja
    public final E OooOO0O(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> r18) {
        C4897ooooo0.OooOOOo(r18, "predicate");
        Object[] r2 = this.OooO0O0;
        long[] r3 = this.OooO00o;
        int r4 = r3.length - 2;
        if (r4 < 0) goto L18;
        int r6 = 0;
    L5:
        long r7 = r3[r6];
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r9 = 8 - ((~(r6 - r4)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L15;
        if ((255 & r7) >= 128) goto L14;
        ?? r12 = (Object) r2[(r6 << 3) + r11];
        if (r18.OooOoO(r12).booleanValue() == false) goto L14;
        return r12;
    L14:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L15:
        if (r9 == 8) goto L16;
        return null;
    L16:
        if (r6 == r4) goto L26;
        r6 = r6 + 1;
        goto L5
    L26:
        return null;
    L18:
        return null;
    }

    public final void OooOO0o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> r18) {
        C4897ooooo0.OooOOOo(r18, "block");
        Object[] r2 = this.OooO0O0;
        long[] r3 = this.OooO00o;
        int r4 = r3.length - 2;
        if (r4 < 0) goto L16;
        int r6 = 0;
    L5:
        long r7 = r3[r6];
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r9 = 8 - ((~(r6 - r4)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L13;
        if ((255 & r7) >= 128) goto L12;
        r18.OooOoO(r2[(r6 << 3) + r11]);
    L12:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L13:
        if (r9 == 8) goto L14;
        return;
    L14:
        if (r6 == r4) goto L23;
        r6 = r6 + 1;
        goto L5
    L23:
        return;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooOOO() {
        return this.OooO0OO;
    }

    @InterfaceC5299ui
    public final void OooOOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, C1736hE> r15) {
        C4897ooooo0.OooOOOo(r15, "block");
        long[] r0 = this.OooO00o;
        int r1 = r0.length - 2;
        if (r1 < 0) goto L17;
        int r3 = 0;
    L5:
        long r4 = r0[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L15;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r4) >= 128) goto L12;
        r15.OooOoO(Integer.valueOf((r3 << 3) + r8));
    L12:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L13:
        if (r6 == 8) goto L15;
        return;
    L15:
        if (r3 == r1) goto L23;
        r3 = r3 + 1;
        goto L5
    L23:
        return;
    }

    public final boolean OooOOo() {
        if (this.OooO0Oo != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooOOo0() {
        return this.OooO0Oo;
    }

    public final boolean OooOOoo() {
        if (this.OooO0Oo == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo(@InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12, @InterfaceC1993ka CharSequence r13, int r14) {
        C4897ooooo0.OooOOOo(r11, "separator");
        C4897ooooo0.OooOOOo(r12, "prefix");
        C4897ooooo0.OooOOOo(r13, "postfix");
        return OooOoOO(this, r11, r12, r13, r14, null, null, 48, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo0(@InterfaceC1993ka CharSequence r11) {
        C4897ooooo0.OooOOOo(r11, "separator");
        return OooOoOO(this, r11, null, null, 0, null, null, 62, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo00() {
        return OooOoOO(this, null, null, null, 0, null, null, 63, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo0O(@InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12) {
        C4897ooooo0.OooOOOo(r11, "separator");
        C4897ooooo0.OooOOOo(r12, "prefix");
        return OooOoOO(this, r11, r12, null, 0, null, null, 60, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOo0o(@InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12, @InterfaceC1993ka CharSequence r13) {
        C4897ooooo0.OooOOOo(r11, "separator");
        C4897ooooo0.OooOOOo(r12, "prefix");
        C4897ooooo0.OooOOOo(r13, "postfix");
        return OooOoOO(this, r11, r12, r13, 0, null, null, 56, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoO(@InterfaceC1993ka CharSequence r22, @InterfaceC1993ka CharSequence r23, @InterfaceC1993ka CharSequence r24, int r25, @InterfaceC1993ka CharSequence r26, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, ? extends CharSequence> r27) {
        C4897ooooo0.OooOOOo(r22, "separator");
        C4897ooooo0.OooOOOo(r23, "prefix");
        C4897ooooo0.OooOOOo(r24, "postfix");
        C4897ooooo0.OooOOOo(r26, "truncated");
        StringBuilder r6 = new StringBuilder();
        r6.append(r23);
        Object[] r2 = this.OooO0O0;
        long[] r7 = this.OooO00o;
        int r8 = r7.length - 2;
        if (r8 < 0) goto L28;
        int r10 = 0;
        int r11 = 0;
    L5:
        long r12 = r7[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r14) goto L23;
        if ((r12 & 255) >= 128) goto L21;
        Object r16 = r2[(r10 << 3) + r9];
        if (r11 == r25) goto L13;
        if (r11 == 0) goto L16;
        r6.append(r22);
    L16:
        if (r27 != null) goto L18;
        r6.append(r16);
    L19:
        r11 = r11 + 1;
        r15 = 8;
        goto L21
    L18:
        r6.append(r27.OooOoO(r16));
        goto L19
    L13:
        r6.append(r26);
    L29:
        String r0 = r6.toString();
        C4897ooooo0.OooOOOO(r0, "StringBuilder().apply(builderAction).toString()");
        return r0;
    L21:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        goto L8
    L23:
        if (r14 != r15) goto L28;
    L26:
        if (r10 == r8) goto L28;
        r10 = r10 + 1;
    L28:
        r6.append(r24);
        goto L29
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoO0(@InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12, @InterfaceC1993ka CharSequence r13, int r14, @InterfaceC1993ka CharSequence r15) {
        C4897ooooo0.OooOOOo(r11, "separator");
        C4897ooooo0.OooOOOo(r12, "prefix");
        C4897ooooo0.OooOOOo(r13, "postfix");
        C4897ooooo0.OooOOOo(r15, "truncated");
        return OooOoOO(this, r11, r12, r13, r14, r15, null, 32, null);
    }

    public final boolean OooOoo0() {
        if (this.OooO0Oo != 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(@InterfaceC0687Ja Object r19) {
        if (r19 != this) goto L6;
        return true;
    L6:
        if ((r19 instanceof AbstractC5493xo) == true) goto L8;
        return false;
    L8:
        AbstractC5493xo r1 = (AbstractC5493xo) r19;
        if (r1.OooOOo0() == OooOOo0()) goto L11;
        return false;
    L11:
        Object[] r3 = this.OooO0O0;
        long[] r5 = this.OooO00o;
        int r6 = r5.length - 2;
        if (r6 < 0) goto L27;
        int r7 = 0;
    L14:
        long r8 = r5[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L25;
        int r10 = 8 - ((~(r7 - r6)) >>> 31);
        int r12 = 0;
    L17:
        if (r12 >= r10) goto L24;
        if ((255 & r8) >= 128) goto L23;
        if (r1.OooO0o0(r3[(r7 << 3) + r12]) == true) goto L23;
        return false;
    L23:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L17
    L24:
        if (r10 != 8) goto L27;
    L25:
        if (r7 == r6) goto L27;
        r7 = r7 + 1;
    L27:
        return true;
    }

    public int hashCode() {
        Object[] r1 = this.OooO0O0;
        long[] r2 = this.OooO00o;
        int r3 = r2.length - 2;
        int r4 = 0;
        if (r3 < 0) goto L22;
        int r5 = 0;
        int r6 = 0;
    L5:
        long r7 = r2[r5];
        if (((((~r7) << 7) & r7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L18;
        int r9 = 8 - ((~(r5 - r3)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r9) goto L17;
        if ((255 & r7) >= 128) goto L16;
        Object r12 = r1[(r5 << 3) + r11];
        if (r12 == null) goto L14;
        int r13 = r12.hashCode();
    L15:
        r6 = r6 + r13;
        goto L16
    L14:
        r13 = 0;
    L16:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L17:
        if (r9 == 8) goto L18;
        return r6;
    L18:
        if (r5 == r3) goto L20;
        r5 = r5 + 1;
        goto L5
    L20:
        r4 = r6;
    L22:
        return r4;
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOoOO(this, null, "[", "]", 0, null, new OooO0O0(this), 25, null);
    }

    public /* synthetic */ AbstractC5493xo(C3469oOO000oo r1) {
        this();
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOOO() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOOo() {
    }
}
