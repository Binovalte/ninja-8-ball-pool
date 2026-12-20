package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 7 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,1100:1\n1018#1,2:1285\n1022#1,5:1293\n1018#1,2:1324\n1022#1,5:1332\n1018#1,2:1349\n1022#1,5:1357\n1018#1,2:1363\n1022#1,5:1371\n1#2:1101\n1672#3,6:1102\n1826#3:1125\n1688#3:1129\n1605#3,3:1148\n1619#3:1152\n1615#3:1155\n1795#3,3:1159\n1809#3,3:1163\n1733#3:1167\n1721#3:1169\n1715#3:1170\n1728#3:1175\n1818#3:1177\n1605#3,3:1187\n1619#3:1191\n1615#3:1194\n1795#3,3:1198\n1809#3,3:1202\n1733#3:1206\n1721#3:1208\n1715#3:1209\n1728#3:1214\n1818#3:1216\n1826#3:1242\n1688#3:1246\n1826#3:1271\n1688#3:1275\n1672#3,6:1287\n1672#3,6:1298\n1605#3,3:1304\n1615#3:1307\n1619#3:1308\n1795#3,3:1309\n1809#3,3:1312\n1733#3:1315\n1721#3:1316\n1715#3:1317\n1728#3:1318\n1818#3:1319\n1682#3:1320\n1661#3:1321\n1680#3:1322\n1661#3:1323\n1672#3,6:1326\n1795#3,3:1337\n1826#3:1340\n1715#3:1341\n1685#3:1342\n1661#3:1343\n1605#3,3:1344\n1615#3:1347\n1619#3:1348\n1672#3,6:1351\n1661#3:1362\n1672#3,6:1365\n1672#3,6:1376\n1672#3,6:1382\n13579#4,2:1108\n13579#4,2:1225\n1855#5,2:1110\n1855#5,2:1229\n1295#6,2:1112\n1295#6,2:1227\n267#7,4:1114\n237#7,7:1118\n248#7,3:1126\n251#7,2:1130\n272#7,2:1132\n254#7,6:1134\n274#7:1140\n433#7:1147\n434#7:1151\n436#7,2:1153\n438#7,3:1156\n441#7:1162\n442#7:1166\n443#7:1168\n444#7,4:1171\n450#7:1176\n451#7,8:1178\n433#7:1186\n434#7:1190\n436#7,2:1192\n438#7,3:1195\n441#7:1201\n442#7:1205\n443#7:1207\n444#7,4:1210\n450#7:1215\n451#7,8:1217\n267#7,4:1231\n237#7,7:1235\n248#7,3:1243\n251#7,2:1247\n272#7,2:1249\n254#7,6:1251\n274#7:1257\n237#7,7:1264\n248#7,3:1272\n251#7,9:1276\n305#8,6:1141\n305#8,6:1258\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n*L\n857#1:1285,2\n857#1:1293,5\n917#1:1324,2\n917#1:1332,5\n989#1:1349,2\n989#1:1357,5\n1004#1:1363,2\n1004#1:1371,5\n567#1:1102,6\n692#1:1125\n692#1:1129\n714#1:1148,3\n714#1:1152\n714#1:1155\n714#1:1159,3\n714#1:1163,3\n714#1:1167\n714#1:1169\n714#1:1170\n714#1:1175\n714#1:1177\n727#1:1187,3\n727#1:1191\n727#1:1194\n727#1:1198,3\n727#1:1202,3\n727#1:1206\n727#1:1208\n727#1:1209\n727#1:1214\n727#1:1216\n823#1:1242\n823#1:1246\n843#1:1271\n843#1:1275\n857#1:1287,6\n868#1:1298,6\n882#1:1304,3\n883#1:1307\n884#1:1308\n891#1:1309,3\n892#1:1312,3\n893#1:1315\n894#1:1316\n894#1:1317\n898#1:1318\n901#1:1319\n910#1:1320\n910#1:1321\n916#1:1322\n916#1:1323\n917#1:1326,6\n931#1:1337,3\n932#1:1340\n934#1:1341\n984#1:1342\n984#1:1343\n986#1:1344,3\n987#1:1347\n989#1:1348\n989#1:1351,6\n1002#1:1362\n1004#1:1365,6\n1019#1:1376,6\n1025#1:1382,6\n662#1:1108,2\n793#1:1225,2\n672#1:1110,2\n813#1:1229,2\n682#1:1112,2\n803#1:1227,2\n692#1:1114,4\n692#1:1118,7\n692#1:1126,3\n692#1:1130,2\n692#1:1132,2\n692#1:1134,6\n692#1:1140\n714#1:1147\n714#1:1151\n714#1:1153,2\n714#1:1156,3\n714#1:1162\n714#1:1166\n714#1:1168\n714#1:1171,4\n714#1:1176\n714#1:1178,8\n727#1:1186\n727#1:1190\n727#1:1192,2\n727#1:1195,3\n727#1:1201\n727#1:1205\n727#1:1207\n727#1:1210,4\n727#1:1215\n727#1:1217,8\n823#1:1231,4\n823#1:1235,7\n823#1:1243,3\n823#1:1247,2\n823#1:1249,2\n823#1:1251,6\n823#1:1257\n843#1:1264,7\n843#1:1272,3\n843#1:1276,9\n702#1:1141,6\n833#1:1258,6\n*E\n"})
public final class A8<E> extends AbstractC5493xo<E> {
    public int OooO0o0;

    @InterfaceC1585eu({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableScatterSet$MutableSetWrapper\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1100:1\n237#2,7:1101\n248#2,3:1109\n251#2,9:1113\n1826#3:1108\n1688#3:1112\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableScatterSet$MutableSetWrapper\n*L\n1080#1:1101,7\n1080#1:1109,3\n1080#1:1113,9\n1080#1:1108\n1080#1:1112\n*E\n"})
    public final class OooO00o extends AbstractC5493xo<E>.OooO00o implements Set<E>, InterfaceC4885ooooOOoO {
        public final /* synthetic */ A8<E> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.A8$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0062OooO00o implements Iterator<E>, InterfaceC4856oooo0oO {
            public int OooOOoo;
            public final /* synthetic */ A8<E> OooOo0;

            @InterfaceC1993ka
            public final Iterator<E> OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.A8$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC1585eu({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1100:1\n237#2,7:1101\n248#2,3:1109\n251#2,9:1113\n1826#3:1108\n1688#3:1112\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1\n*L\n1057#1:1101,7\n1057#1:1109,3\n1057#1:1113,9\n1057#1:1108\n1057#1:1112\n*E\n"})
            @InterfaceC3445oO0oooO0(c = "androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1060}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
            public static final class C0063OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super E>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                public int OooOo;
                public Object OooOo0;
                public Object OooOo0O;
                public Object OooOo0o;
                public int OooOoO;
                public int OooOoO0;
                public int OooOoOO;
                public int OooOoo;
                public long OooOoo0;
                public /* synthetic */ Object OooOooO;
                public final /* synthetic */ A8<E> OooOooo;
                public final /* synthetic */ C0062OooO00o Oooo000;

                public C0063OooO00o(A8<E> r1, C0062OooO00o r2, InterfaceC3787oOo00OOO<? super C0063OooO00o> r3) {
                    this.OooOooo = r1;
                    this.Oooo000 = r2;
                    super(2, r3);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
                    C0063OooO00o r0 = new C0063OooO00o(this.OooOooo, this.Oooo000, r5);
                    r0.OooOooO = r4;
                    return r0;
                }

                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0057 -> B:23:0x00ad). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006f). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0078 -> B:20:0x009f). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x009c -> B:20:0x009f). Please report as a decompilation issue!!! */
                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object r24) {
                    Object r1 = C4886ooooOo.OooOO0o();
                    int r2 = this.OooOoo;
                    if (r2 == 0) goto L8;
                    if (r2 != 1) goto L7;
                    int r3 = this.OooOoOO;
                    int r6 = this.OooOoO;
                    long r7 = this.OooOoo0;
                    int r9 = this.OooOoO0;
                    int r10 = this.OooOo;
                    long[] r11 = (long[]) this.OooOo0o;
                    A8<E> r12 = (A8) this.OooOo0O;
                    C0062OooO00o r13 = (C0062OooO00o) this.OooOo0;
                    AbstractC1505dq r14 = (AbstractC1505dq) this.OooOooO;
                    C1301an.OooOOO(r24);
                L20:
                    r7 = r7 >> 8;
                    r3 = r3 + 1;
                L14:
                    if (r3 < r6) goto L16;
                    if (r6 != 8) goto L26;
                    long[] r8 = r11;
                    A8<E> r15 = r12;
                    C0062OooO00o r16 = r13;
                    AbstractC1505dq r4 = r14;
                    int r20 = r10;
                    int r17 = r9;
                    int r18 = r20;
                L23:
                    if (r17 == r18) goto L26;
                    r17 = r17 + 1;
                L11:
                    long r19 = r8[r17];
                    if (((((~r19) << 7) & r19) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
                    r14 = r4;
                    r3 = 0;
                    r12 = r15;
                    r11 = r8;
                    r6 = 8 - ((~(r17 - r18)) >>> 31);
                    r13 = r16;
                    r7 = r19;
                    int r22 = r17;
                    r10 = r18;
                    r9 = r22;
                L26:
                    return C1736hE.OooO00o;
                L16:
                    if ((255 & r7) >= 128) goto L20;
                    int r110 = (r9 << 3) + r3;
                    r13.OooO0OO(r110);
                    Object r5 = r12.OooO0O0[r110];
                    this.OooOooO = r14;
                    this.OooOo0 = r13;
                    this.OooOo0O = r12;
                    this.OooOo0o = r11;
                    this.OooOo = r10;
                    this.OooOoO0 = r9;
                    this.OooOoo0 = r7;
                    this.OooOoO = r6;
                    this.OooOoOO = r3;
                    this.OooOoo = 1;
                    if (r14.OooO00o(r5, this) != r1) goto L20;
                    return r1;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L8:
                    C1301an.OooOOO(r24);
                    r4 = (AbstractC1505dq) this.OooOooO;
                    r15 = this.OooOooo;
                    r16 = this.Oooo000;
                    r8 = r15.OooO00o;
                    r18 = r8.length - 2;
                    if (r18 < 0) goto L26;
                    r17 = 0;
                    goto L11
                }

                @InterfaceC0687Ja
                public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super E> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return ((C0063OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return Oooo0oo((AbstractC1505dq) r1, r2);
                }
            }

            public C0062OooO00o(A8<E> r3) {
                this.OooOo0 = r3;
                this.OooOOoo = -1;
                this.OooOo00 = C1581eq.OooO00o(new C0063OooO00o(r3, this, null));
            }

            public final int OooO00o() {
                return this.OooOOoo;
            }

            @InterfaceC1993ka
            public final Iterator<E> OooO0O0() {
                return this.OooOo00;
            }

            public final void OooO0OO(int r1) {
                this.OooOOoo = r1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.OooOo00.hasNext();
            }

            @Override // java.util.Iterator
            public E next() {
                return this.OooOo00.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                int r0 = this.OooOOoo;
                if (r0 == (-1)) goto L6;
                this.OooOo0.Ooooooo(r0);
                this.OooOOoo = -1;
                return;
            }
        }

        public OooO00o(A8 r1) {
            this.OooOo00 = r1;
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean add(E r2) {
            return this.OooOo00.OooOoo(r2);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean addAll(@InterfaceC1993ka Collection<? extends E> r2) {
            C4897ooooo0.OooOOOo(r2, "elements");
            return this.OooOo00.Oooo00O(r2);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public void clear() {
            this.OooOo00.Oooo0OO();
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<E> iterator() {
            return new C0062OooO00o(this.OooOo00);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean remove(Object r2) {
            return this.OooOo00.Ooooo0o(r2);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> r4) {
            C4897ooooo0.OooOOOo(r4, "elements");
            int r0 = this.OooOo00.OooOOo0();
            Iterator<? extends Object> r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L7;
            Object r1 = r5.next();
            this.OooOo00.OoooOO0((E) r1);
            goto L4
        L7:
            if (r0 == this.OooOo00.OooOOo0()) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> r19) {
            C4897ooooo0.OooOOOo(r19, "elements");
            A8<E> r2 = this.OooOo00;
            long[] r3 = r2.OooO00o;
            int r4 = r3.length - 2;
            boolean r5 = false;
            if (r4 < 0) goto L20;
            int r6 = 0;
            boolean r7 = false;
        L5:
            long r8 = r3[r6];
            if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
            int r10 = 8 - ((~(r6 - r4)) >>> 31);
            int r12 = 0;
        L8:
            if (r12 >= r10) goto L15;
            if ((255 & r8) >= 128) goto L14;
            int r13 = (r6 << 3) + r12;
            if (r19.contains(r2.OooO0O0[r13]) == true) goto L14;
            r2.Ooooooo(r13);
            r7 = true;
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
    }

    public A8() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public final boolean OooOoo(E r4) {
        int r0 = OooOOo0();
        int r1 = Oooo0o0(r4);
        this.OooO0O0[r1] = r4;
        if (OooOOo0() == r0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean OooOooO(@InterfaceC1993ka AbstractC4967pb<E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        OoooOOO(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean OooOooo(@InterfaceC1993ka AbstractC5493xo<E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        OoooOOo(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final void Oooo(int r2) {
        if (r2 <= 0) goto L4;
        int r3 = Math.max(7, C5431wo.OooOo(r2));
    L5:
        this.OooO0OO = r3;
        Oooo0oo(r3);
        this.OooO0O0 = new Object[r3];
        return;
    L4:
        r3 = 0;
        goto L5
    }

    public final void Oooo0() {
        if (this.OooO0OO > 8) goto L5;
    L7:
        ooOO(C5431wo.OooOo0o(this.OooO0OO));
        return;
    L5:
        if (P7.OooO00o(C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0Oo) * 32), C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0OO) * 25)) > 0) goto L7;
        OoooooO();
    }

    public final boolean Oooo000(@InterfaceC1993ka InterfaceC1367bq<? extends E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        OoooOo0(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean Oooo00O(@InterfaceC1993ka Iterable<? extends E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        OoooOoO(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean Oooo00o(@InterfaceC1993ka E[] r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        Ooooo00(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    @InterfaceC1993ka
    public final Set<E> Oooo0O0() {
        return new OooO00o(this);
    }

    public final void Oooo0OO() {
        this.OooO0Oo = 0;
        long[] r1 = this.OooO00o;
        if (r1 == C5431wo.OooO0o0) goto L5;
        C2840o0OoOoOo.o000o00(r1, -9187201950435737472L, 0, 0, 6, null);
        long[] r2 = this.OooO00o;
        int r3 = this.OooO0OO;
        int r4 = r3 >> 3;
        long r6 = 255 << ((r3 & 7) << 3);
        r2[r4] = (r2[r4] & (~r6)) | r6;
    L5:
        C2840o0OoOoOo.o000Oo0o(this.OooO0O0, null, 0, this.OooO0OO);
        Oooo0oO();
    }

    public final int Oooo0o(int r10) {
        int r0 = this.OooO0OO;
        int r11 = r10 & r0;
        int r1 = 0;
    L3:
        long[] r2 = this.OooO00o;
        int r3 = r11 >> 3;
        int r4 = (r11 & 7) << 3;
        long r5 = ((r2[r3 + 1] << (64 - r4)) & ((-r4) >> 63)) | (r2[r3] >>> r4);
        long r6 = (r5 & ((~r5) << 7)) & (-9187201950435737472L);
        if (r6 != 0) goto L6;
        r1 = r1 + 8;
        r11 = (r11 + r1) & r0;
        goto L3
    L6:
        return (r11 + (Long.numberOfTrailingZeros(r6) >> 3)) & r0;
    }

    public final int Oooo0o0(E r21) {
        if (r21 == null) goto L5;
        int r3 = r21.hashCode();
    L6:
        int r4 = r3 * C5431wo.OooOO0;
        int r5 = r4 ^ (r4 << 16);
        int r6 = r5 >>> 7;
        int r7 = r5 & 127;
        int r8 = this.OooO0OO;
        int r9 = r6 & r8;
        int r10 = 0;
    L7:
        long[] r11 = this.OooO00o;
        int r12 = r9 >> 3;
        int r13 = (r9 & 7) << 3;
        long r14 = ((r11[r12 + 1] << (64 - r13)) & ((-r13) >> 63)) | (r11[r12] >>> r13);
        long r15 = r7;
        int r18 = r7;
        long r2 = r14 ^ (r15 * C5431wo.OooOO0O);
        long r16 = ((~r2) & (r2 - C5431wo.OooOO0O)) & (-9187201950435737472L);
    L9:
        if (r16 == 0) goto L15;
        int r17 = (r9 + (Long.numberOfTrailingZeros(r16) >> 3)) & r8;
        if (C4897ooooo0.OooO0oO(this.OooO0O0[r17], r21) == true) goto L12;
        r16 = r16 & (r16 - 1);
        goto L9
    L12:
        return r17;
    L15:
        if (((((~r14) << 6) & r14) & (-9187201950435737472L)) != 0) goto L16;
        r10 = r10 + 8;
        r9 = (r9 + r10) & r8;
        r7 = r18;
        goto L7
    L16:
        int r1 = Oooo0o(r6);
        if (this.OooO0o0 == 0) goto L19;
    L22:
        this.OooO0Oo++;
        int r19 = this.OooO0o0;
        long[] r20 = this.OooO00o;
        int r22 = r1 >> 3;
        long r23 = r20[r22];
        int r24 = (r1 & 7) << 3;
        if (((r23 >> r24) & 255) != 128) goto L25;
        int r110 = 1;
    L26:
        this.OooO0o0 = r19 - r110;
        r20[r22] = (r23 & (~(255 << r24))) | (r15 << r24);
        int r25 = this.OooO0OO;
        int r26 = ((r1 - 7) & r25) + (r25 & 7);
        int r27 = r26 >> 3;
        int r28 = (r26 & 7) << 3;
        r20[r27] = ((~(255 << r28)) & r20[r27]) | (r15 << r28);
        return r1;
    L25:
        r110 = 0;
        goto L26
    L19:
        if (((this.OooO00o[r1 >> 3] >> ((r1 & 7) << 3)) & 255) == 254) goto L22;
        Oooo0();
        r1 = Oooo0o(r6);
        goto L22
    L5:
        r3 = 0;
        goto L6
    }

    public final void Oooo0oO() {
        this.OooO0o0 = C5431wo.OooOOOO(OooOOO()) - this.OooO0Oo;
    }

    public final void Oooo0oo(int r9) {
        if (r9 != 0) goto L4;
        long[] r0 = C5431wo.OooO0o0;
    L5:
        this.OooO00o = r0;
        int r1 = r9 >> 3;
        long r4 = 255 << ((r9 & 7) << 3);
        r0[r1] = (r0[r1] & (~r4)) | r4;
        Oooo0oO();
        return;
    L4:
        r0 = new long[((r9 + 15) & (-8)) >> 3];
        C2840o0OoOoOo.o000o00(r0, -9187201950435737472L, 0, 0, 6, null);
        goto L5
    }

    public final void OoooO(@InterfaceC1993ka Iterable<? extends E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        OoooOO0(r3.next());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooO0(@InterfaceC1993ka AbstractC5493xo<E> r15) {
        C4897ooooo0.OooOOOo(r15, "elements");
        Object[] r0 = r15.OooO0O0;
        long[] r16 = r15.OooO00o;
        int r1 = r16.length - 2;
        if (r1 < 0) goto L16;
        int r3 = 0;
    L5:
        long r4 = r16[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r4) >= 128) goto L12;
        OoooOO0(r0[(r3 << 3) + r8]);
    L12:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L13:
        if (r6 == 8) goto L14;
        return;
    L14:
        if (r3 == r1) goto L23;
        r3 = r3 + 1;
        goto L5
    L23:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooO00(@InterfaceC1993ka AbstractC4967pb<E> r4) {
        C4897ooooo0.OooOOOo(r4, "elements");
        Object[] r0 = r4.OooO00o;
        int r5 = r4.OooO0O0;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        OoooOO0(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void OoooO0O(@InterfaceC1993ka InterfaceC1367bq<? extends E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        OoooOO0(r3.next());
        goto L4
    }

    public final void OoooOO0(E r14) {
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
        if (C4897ooooo0.OooO0oO(this.OooO0O0[r15], r14) == true) goto L17;
        r13 = r13 & (r13 - 1);
    L17:
        if (r15 < 0) goto L24;
        Ooooooo(r15);
        return;
    L24:
        return;
    L15:
        if (((r11 & ((~r11) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r0 = r0 + 8;
        r6 = r7 + r0;
        goto L7
    L16:
        r15 = -1;
        goto L17
    L5:
        r1 = 0;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooOOO(@InterfaceC1993ka AbstractC4967pb<E> r4) {
        C4897ooooo0.OooOOOo(r4, "elements");
        Object[] r0 = r4.OooO00o;
        int r5 = r4.OooO0O0;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        OoooOoo(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooOOo(@InterfaceC1993ka AbstractC5493xo<E> r15) {
        C4897ooooo0.OooOOOo(r15, "elements");
        Object[] r0 = r15.OooO0O0;
        long[] r16 = r15.OooO00o;
        int r1 = r16.length - 2;
        if (r1 < 0) goto L16;
        int r3 = 0;
    L5:
        long r4 = r16[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r4) >= 128) goto L12;
        OoooOoo(r0[(r3 << 3) + r8]);
    L12:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L13:
        if (r6 == 8) goto L14;
        return;
    L14:
        if (r3 == r1) goto L23;
        r3 = r3 + 1;
        goto L5
    L23:
        return;
    }

    public final void OoooOo0(@InterfaceC1993ka InterfaceC1367bq<? extends E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        OoooOoo(r3.next());
        goto L4
    }

    public final void OoooOoO(@InterfaceC1993ka Iterable<? extends E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        OoooOoo(r3.next());
        goto L4
    }

    public final void OoooOoo(E r3) {
        int r0 = Oooo0o0(r3);
        this.OooO0O0[r0] = r3;
    }

    public final void Ooooo00(@InterfaceC1993ka E[] r4) {
        C4897ooooo0.OooOOOo(r4, "elements");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        OoooOoo(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final boolean Ooooo0o(E r18) {
        boolean r2 = false;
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
        if (r16 < 0) goto L19;
        r2 = true;
    L19:
        if (r2 == false) goto L21;
        Ooooooo(r16);
    L21:
        return r2;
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

    public final boolean OooooO0(@InterfaceC1993ka AbstractC4967pb<E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        OoooO00(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean OooooOO(@InterfaceC1993ka AbstractC5493xo<E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        OoooO0(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean OooooOo(@InterfaceC1993ka InterfaceC1367bq<? extends E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        OoooO0O(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean Oooooo(@InterfaceC1993ka E[] r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        o000oOoO(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean Oooooo0(@InterfaceC1993ka Iterable<? extends E> r2) {
        C4897ooooo0.OooOOOo(r2, "elements");
        int r0 = OooOOo0();
        OoooO(r2);
        if (r0 == OooOOo0()) goto L5;
        return true;
    L5:
        return false;
    }

    public final void OoooooO() {
        long[] r0 = this.OooO00o;
        int r1 = this.OooO0OO;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L8;
        int r4 = r2 >> 3;
        int r7 = (r2 & 7) << 3;
        if (((r0[r4] >> r7) & 255) != 254) goto L7;
        long[] r5 = this.OooO00o;
        r5[r4] = (128 << r7) | (r5[r4] & (~(255 << r7)));
        int r6 = this.OooO0OO;
        int r8 = ((r2 - 7) & r6) + (r6 & 7);
        int r9 = r8 >> 3;
        int r10 = (r8 & 7) << 3;
        r5[r9] = ((~(255 << r10)) & r5[r9]) | (128 << r10);
        r3 = r3 + 1;
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        this.OooO0o0 += r3;
    }

    @InterfaceC5299ui
    public final void Ooooooo(int r12) {
        this.OooO0Oo--;
        long[] r0 = this.OooO00o;
        int r1 = r12 >> 3;
        int r2 = (r12 & 7) << 3;
        r0[r1] = (r0[r1] & (~(255 << r2))) | (254 << r2);
        int r3 = this.OooO0OO;
        int r4 = ((r12 - 7) & r3) + (r3 & 7);
        int r5 = r4 >> 3;
        int r6 = (r4 & 7) << 3;
        r0[r5] = (r0[r5] & (~(255 << r6))) | (254 << r6);
        this.OooO0O0[r12] = null;
    }

    public final void o000oOoO(@InterfaceC1993ka E[] r4) {
        C4897ooooo0.OooOOOo(r4, "elements");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        OoooOO0(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int o00O0O() {
        int r0 = this.OooO0OO;
        int r1 = C5431wo.OooOo(C5431wo.OooOoO(this.OooO0Oo));
        if (r1 >= r0) goto L6;
        ooOO(r1);
        return r0 - this.OooO0OO;
    L6:
        return 0;
    }

    public final void o00Oo0(int r10, long r11) {
        long[] r0 = this.OooO00o;
        int r1 = r10 >> 3;
        int r2 = (r10 & 7) << 3;
        r0[r1] = (r0[r1] & (~(255 << r2))) | (r11 << r2);
        int r3 = this.OooO0OO;
        int r12 = ((r10 - 7) & r3) + (r3 & 7);
        int r4 = r12 >> 3;
        int r13 = (r12 & 7) << 3;
        r0[r4] = (r11 << r13) | (r0[r4] & (~(255 << r13)));
    }

    public final void o0OoOo0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> r18) {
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
        int r12 = (r6 << 3) + r11;
        if (r18.OooOoO(r2[r12]).booleanValue() == false) goto L14;
        Ooooooo(r12);
    L14:
        r7 = r7 >> 8;
        r11 = r11 + 1;
        goto L8
    L15:
        if (r9 == 8) goto L16;
        return;
    L16:
        if (r6 == r4) goto L26;
        r6 = r6 + 1;
        goto L5
    L26:
        return;
    }

    public final void ooOO(int r20) {
        long[] r1 = this.OooO00o;
        Object[] r2 = this.OooO0O0;
        int r3 = this.OooO0OO;
        Oooo(r20);
        Object[] r4 = this.OooO0O0;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L13;
        if (((r1[r6 >> 3] >> ((r6 & 7) << 3)) & 255) >= 128) goto L12;
        Object r7 = r2[r6];
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = r8 * C5431wo.OooOO0;
        int r10 = r9 ^ (r9 << 16);
        int r11 = Oooo0o(r10 >>> 7);
        long r12 = r10 & 127;
        long[] r13 = this.OooO00o;
        int r14 = r11 >> 3;
        int r15 = (r11 & 7) << 3;
        r13[r14] = (r13[r14] & (~(255 << r15))) | (r12 << r15);
        int r5 = this.OooO0OO;
        int r16 = ((r11 - 7) & r5) + (r5 & 7);
        int r17 = r16 >> 3;
        int r18 = (r16 & 7) << 3;
        r13[r17] = ((~(255 << r18)) & r13[r17]) | (r12 << r18);
        r4[r11] = r7;
        goto L12
    L9:
        r8 = 0;
    L12:
        r6 = r6 + 1;
        goto L3
    }

    public A8(int r2) {
        super(null);
        if (r2 < 0) goto L7;
        Oooo(C5431wo.OooOoO(r2));
        return;
    L7:
        throw new IllegalArgumentException("Capacity must be a positive value.".toString());
    }

    public /* synthetic */ A8(int r1, int r2, C3469oOO000oo r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 6;
    L5:
        this(r1);
    }
}
