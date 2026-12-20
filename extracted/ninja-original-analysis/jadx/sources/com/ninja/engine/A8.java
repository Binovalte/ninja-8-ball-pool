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

        /* JADX INFO: renamed from: com.ninja.engine.A8$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0062OooO00o implements Iterator<E>, InterfaceC4856oooo0oO {
            public int OooOOoo = -1;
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0063OooO00o(A8<E> a8, C0062OooO00o c0062OooO00o, InterfaceC3787oOo00OOO<? super C0063OooO00o> interfaceC3787oOo00OOO) {
                    super(2, interfaceC3787oOo00OOO);
                    this.OooOooo = a8;
                    this.Oooo000 = c0062OooO00o;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                    C0063OooO00o c0063OooO00o = new C0063OooO00o(this.OooOooo, this.Oooo000, interfaceC3787oOo00OOO);
                    c0063OooO00o.OooOooO = obj;
                    return c0063OooO00o;
                }

                /* JADX WARN: Code duplicated, block: B:13:0x0059  */
                /* JADX WARN: Code duplicated, block: B:21:0x00a2 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:22:0x00a4  */
                /* JADX WARN: Code duplicated, block: B:24:0x00af  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0057 -> B:23:0x00ad). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006f). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0078 -> B:20:0x009f). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x009c -> B:20:0x009f). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @com.ninja.engine.InterfaceC0687Ja
                public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r24) {
                    /*
                        r23 = this;
                        r0 = r23
                        java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                        int r2 = r0.OooOoo
                        r4 = 8
                        r5 = 1
                        if (r2 == 0) goto L36
                        if (r2 != r5) goto L2e
                        int r2 = r0.OooOoOO
                        int r6 = r0.OooOoO
                        long r7 = r0.OooOoo0
                        int r9 = r0.OooOoO0
                        int r10 = r0.OooOo
                        java.lang.Object r11 = r0.OooOo0o
                        long[] r11 = (long[]) r11
                        java.lang.Object r12 = r0.OooOo0O
                        com.ninja.engine.A8 r12 = (com.ninja.engine.A8) r12
                        java.lang.Object r13 = r0.OooOo0
                        com.ninja.engine.A8$OooO00o$OooO00o r13 = (com.ninja.engine.A8.OooO00o.C0062OooO00o) r13
                        java.lang.Object r14 = r0.OooOooO
                        com.ninja.engine.dq r14 = (com.ninja.engine.AbstractC1505dq) r14
                        com.ninja.engine.C1301an.OooOOO(r24)
                        goto L9f
                    L2e:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r2)
                        throw r1
                    L36:
                        com.ninja.engine.C1301an.OooOOO(r24)
                        java.lang.Object r2 = r0.OooOooO
                        com.ninja.engine.dq r2 = (com.ninja.engine.AbstractC1505dq) r2
                        com.ninja.engine.A8<E> r6 = r0.OooOooo
                        com.ninja.engine.A8$OooO00o$OooO00o r7 = r0.Oooo000
                        long[] r8 = r6.OooO00o
                        int r9 = r8.length
                        int r9 = r9 + (-2)
                        if (r9 < 0) goto Lb2
                        r10 = 0
                    L49:
                        r11 = r8[r10]
                        long r13 = ~r11
                        r15 = 7
                        long r13 = r13 << r15
                        long r13 = r13 & r11
                        r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                        long r13 = r13 & r15
                        int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                        if (r17 == 0) goto Lad
                        int r13 = r10 - r9
                        int r13 = ~r13
                        int r13 = r13 >>> 31
                        int r13 = 8 - r13
                        r14 = r2
                        r2 = 0
                        r20 = r11
                        r12 = r6
                        r11 = r8
                        r6 = r13
                        r13 = r7
                        r7 = r20
                        r22 = r10
                        r10 = r9
                        r9 = r22
                    L6f:
                        if (r2 >= r6) goto La2
                        r15 = 255(0xff, double:1.26E-321)
                        long r15 = r15 & r7
                        r17 = 128(0x80, double:6.3E-322)
                        int r19 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                        if (r19 >= 0) goto L9f
                        int r15 = r9 << 3
                        int r15 = r15 + r2
                        r13.OooO0OO(r15)
                        java.lang.Object[] r3 = r12.OooO0O0
                        r3 = r3[r15]
                        r0.OooOooO = r14
                        r0.OooOo0 = r13
                        r0.OooOo0O = r12
                        r0.OooOo0o = r11
                        r0.OooOo = r10
                        r0.OooOoO0 = r9
                        r0.OooOoo0 = r7
                        r0.OooOoO = r6
                        r0.OooOoOO = r2
                        r0.OooOoo = r5
                        java.lang.Object r3 = r14.OooO00o(r3, r0)
                        if (r3 != r1) goto L9f
                        return r1
                    L9f:
                        long r7 = r7 >> r4
                        int r2 = r2 + r5
                        goto L6f
                    La2:
                        if (r6 != r4) goto Lb2
                        r8 = r11
                        r6 = r12
                        r7 = r13
                        r2 = r14
                        r20 = r10
                        r10 = r9
                        r9 = r20
                    Lad:
                        if (r10 == r9) goto Lb2
                        int r10 = r10 + 1
                        goto L49
                    Lb2:
                        com.ninja.engine.hE r1 = com.ninja.engine.C1736hE.OooO00o
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.A8.OooO00o.C0062OooO00o.C0063OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                @InterfaceC0687Ja
                /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
                public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super E> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    return ((C0063OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                }
            }

            public C0062OooO00o(A8<E> a8) {
                this.OooOo0 = a8;
                this.OooOo00 = C1639fq.OooO00o(new C0063OooO00o(a8, this, null));
            }

            public final int OooO00o() {
                return this.OooOOoo;
            }

            @InterfaceC1993ka
            public final Iterator<E> OooO0O0() {
                return this.OooOo00;
            }

            public final void OooO0OO(int i) {
                this.OooOOoo = i;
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
                int i = this.OooOOoo;
                if (i != -1) {
                    this.OooOo0.Ooooooo(i);
                    this.OooOOoo = -1;
                }
            }
        }

        public OooO00o() {
            super();
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean add(E e) {
            return A8.this.OooOoo(e);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean addAll(@InterfaceC1993ka Collection<? extends E> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            return A8.this.Oooo00O(collection);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public void clear() {
            A8.this.Oooo0OO();
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<E> iterator() {
            return new C0062OooO00o(A8.this);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            return A8.this.Ooooo0o(obj);
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            int iOooOOo0 = A8.this.OooOOo0();
            Iterator<? extends Object> it = collection.iterator();
            while (it.hasNext()) {
                A8.this.OoooOO0((E) it.next());
            }
            return iOooOOo0 != A8.this.OooOOo0();
        }

        @Override // com.ninja.engine.AbstractC5493xo.OooO00o, java.util.Set, java.util.Collection
        public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
            C4897ooooo0.OooOOOo(collection, "elements");
            A8<E> a8 = A8.this;
            long[] jArr = a8.OooO00o;
            int length = jArr.length - 2;
            boolean z = false;
            if (length >= 0) {
                int i = 0;
                boolean z2 = false;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                if (!collection.contains(a8.OooO0O0[i4])) {
                                    a8.Ooooooo(i4);
                                    z2 = true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            return z2;
                        }
                    }
                    if (i != length) {
                        i++;
                    } else {
                        z = z2;
                    }
                }
            }
            return z;
        }
    }

    public A8() {
        this(0, 1, null);
    }

    public final boolean OooOoo(E e) {
        int iOooOOo0 = OooOOo0();
        this.OooO0O0[Oooo0o0(e)] = e;
        return OooOOo0() != iOooOOo0;
    }

    public final boolean OooOooO(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        int iOooOOo0 = OooOOo0();
        OoooOOO(abstractC4967pb);
        return iOooOOo0 != OooOOo0();
    }

    public final boolean OooOooo(@InterfaceC1993ka AbstractC5493xo<E> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, "elements");
        int iOooOOo0 = OooOOo0();
        OoooOOo(abstractC5493xo);
        return iOooOOo0 != OooOOo0();
    }

    public final void Oooo(int i) {
        int iMax = i > 0 ? Math.max(7, C5431wo.OooOo(i)) : 0;
        this.OooO0OO = iMax;
        Oooo0oo(iMax);
        this.OooO0O0 = new Object[iMax];
    }

    public final void Oooo0() {
        if (this.OooO0OO <= 8 || Long.compare(C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0Oo) * 32) ^ Long.MIN_VALUE, C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0OO) * 25) ^ Long.MIN_VALUE) > 0) {
            ooOO(C5431wo.OooOo0o(this.OooO0OO));
        } else {
            OoooooO();
        }
    }

    public final boolean Oooo000(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        int iOooOOo0 = OooOOo0();
        OoooOo0(interfaceC1367bq);
        return iOooOOo0 != OooOOo0();
    }

    public final boolean Oooo00O(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        int iOooOOo0 = OooOOo0();
        OoooOoO(iterable);
        return iOooOOo0 != OooOOo0();
    }

    public final boolean Oooo00o(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        int iOooOOo0 = OooOOo0();
        Ooooo00(eArr);
        return iOooOOo0 != OooOOo0();
    }

    @InterfaceC1993ka
    public final Set<E> Oooo0O0() {
        return new OooO00o();
    }

    public final void Oooo0OO() {
        this.OooO0Oo = 0;
        long[] jArr = this.OooO00o;
        if (jArr != C5431wo.OooO0o0) {
            C2602o0O000o0.o000o00(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.OooO00o;
            int i = this.OooO0OO;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        C2602o0O000o0.o000Oo0o(this.OooO0O0, null, 0, this.OooO0OO);
        Oooo0oO();
    }

    public final int Oooo0o(int i) {
        int i2 = this.OooO0OO;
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

    public final int Oooo0o0(E e) {
        int iHashCode = (e != null ? e.hashCode() : 0) * C5431wo.OooOO0;
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i >>> 7;
        int i3 = i & 127;
        int i4 = this.OooO0OO;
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
                if (C4897ooooo0.OooO0oO(this.OooO0O0[iNumberOfTrailingZeros], e)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j) << 6) & j & (-9187201950435737472L)) != 0) {
                int iOooo0o = Oooo0o(i2);
                if (this.OooO0o0 == 0 && ((this.OooO00o[iOooo0o >> 3] >> ((iOooo0o & 7) << 3)) & 255) != 254) {
                    Oooo0();
                    iOooo0o = Oooo0o(i2);
                }
                this.OooO0Oo++;
                int i10 = this.OooO0o0;
                long[] jArr2 = this.OooO00o;
                int i11 = iOooo0o >> 3;
                long j5 = jArr2[i11];
                int i12 = (iOooo0o & 7) << 3;
                this.OooO0o0 = i10 - (((j5 >> i12) & 255) == 128 ? 1 : 0);
                jArr2[i11] = (j5 & (~(255 << i12))) | (j2 << i12);
                int i13 = this.OooO0OO;
                int i14 = ((iOooo0o - 7) & i13) + (i13 & 7);
                int i15 = i14 >> 3;
                int i16 = (i14 & 7) << 3;
                jArr2[i15] = ((~(255 << i16)) & jArr2[i15]) | (j2 << i16);
                return iOooo0o;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
            i3 = i9;
        }
    }

    public final void Oooo0oO() {
        this.OooO0o0 = C5431wo.OooOOOO(OooOOO()) - this.OooO0Oo;
    }

    public final void Oooo0oo(int i) {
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
        Oooo0oO();
    }

    public final void OoooO(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            OoooOO0(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooO0(@InterfaceC1993ka AbstractC5493xo<E> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, "elements");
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
                        OoooOO0(objArr[(i << 3) + i3]);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooO00(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        Object[] objArr = abstractC4967pb.OooO00o;
        int i = abstractC4967pb.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            OoooOO0(objArr[i2]);
        }
    }

    public final void OoooO0O(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        Iterator<? extends E> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            OoooOO0(it.next());
        }
    }

    public final void OoooOO0(E e) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (e != null ? e.hashCode() : 0) * C5431wo.OooOO0;
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.OooO0OO;
        int i5 = i2 >>> 7;
        loop0: while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.OooO00o;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (((long) i3) * C5431wo.OooOO0O) ^ j;
            for (long j3 = (~j2) & (j2 - C5431wo.OooOO0O) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (C4897ooooo0.OooO0oO(this.OooO0O0[iNumberOfTrailingZeros], e)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i += 8;
                i5 = i6 + i;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            Ooooooo(iNumberOfTrailingZeros);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooOOO(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        Object[] objArr = abstractC4967pb.OooO00o;
        int i = abstractC4967pb.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            OoooOoo(objArr[i2]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooOOo(@InterfaceC1993ka AbstractC5493xo<E> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, "elements");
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
                        OoooOoo(objArr[(i << 3) + i3]);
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

    public final void OoooOo0(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        Iterator<? extends E> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            OoooOoo(it.next());
        }
    }

    public final void OoooOoO(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            OoooOoo(it.next());
        }
    }

    public final void OoooOoo(E e) {
        this.OooO0O0[Oooo0o0(e)] = e;
    }

    public final void Ooooo00(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        for (E e : eArr) {
            OoooOoo(e);
        }
    }

    public final boolean Ooooo0o(E e) {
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
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            Ooooooo(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final boolean OooooO0(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        int iOooOOo0 = OooOOo0();
        OoooO00(abstractC4967pb);
        return iOooOOo0 != OooOOo0();
    }

    public final boolean OooooOO(@InterfaceC1993ka AbstractC5493xo<E> abstractC5493xo) {
        C4897ooooo0.OooOOOo(abstractC5493xo, "elements");
        int iOooOOo0 = OooOOo0();
        OoooO0(abstractC5493xo);
        return iOooOOo0 != OooOOo0();
    }

    public final boolean OooooOo(@InterfaceC1993ka InterfaceC1367bq<? extends E> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "elements");
        int iOooOOo0 = OooOOo0();
        OoooO0O(interfaceC1367bq);
        return iOooOOo0 != OooOOo0();
    }

    public final boolean Oooooo(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        int iOooOOo0 = OooOOo0();
        o000oOoO(eArr);
        return iOooOOo0 != OooOOo0();
    }

    public final boolean Oooooo0(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        int iOooOOo0 = OooOOo0();
        OoooO(iterable);
        return iOooOOo0 != OooOOo0();
    }

    public final void OoooooO() {
        long[] jArr = this.OooO00o;
        int i = this.OooO0OO;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = i3 >> 3;
            int i5 = (i3 & 7) << 3;
            if (((jArr[i4] >> i5) & 255) == 254) {
                long[] jArr2 = this.OooO00o;
                jArr2[i4] = (128 << i5) | (jArr2[i4] & (~(255 << i5)));
                int i6 = this.OooO0OO;
                int i7 = ((i3 - 7) & i6) + (i6 & 7);
                int i8 = i7 >> 3;
                int i9 = (i7 & 7) << 3;
                jArr2[i8] = ((~(255 << i9)) & jArr2[i8]) | (128 << i9);
                i2++;
            }
        }
        this.OooO0o0 += i2;
    }

    @InterfaceC5299ui
    public final void Ooooooo(int i) {
        this.OooO0Oo--;
        long[] jArr = this.OooO00o;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (254 << i3);
        int i4 = this.OooO0OO;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        this.OooO0O0[i] = null;
    }

    public final void o000oOoO(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        for (E e : eArr) {
            OoooOO0(e);
        }
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int o00O0O() {
        int i = this.OooO0OO;
        int iOooOo = C5431wo.OooOo(C5431wo.OooOoO(this.OooO0Oo));
        if (iOooOo >= i) {
            return 0;
        }
        ooOO(iOooOo);
        return i - this.OooO0OO;
    }

    public final void o00Oo0(int i, long j) {
        long[] jArr = this.OooO00o;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (j << i3);
        int i4 = this.OooO0OO;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (j << i7) | (jArr[i6] & (~(255 << i7)));
    }

    public final void o0OoOo0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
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
                        int i4 = (i << 3) + i3;
                        if (interfaceC4234oo0OO00.OooOoO(objArr[i4]).booleanValue()) {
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

    public final void ooOO(int i) {
        long[] jArr = this.OooO00o;
        Object[] objArr = this.OooO0O0;
        int i2 = this.OooO0OO;
        Oooo(i);
        Object[] objArr2 = this.OooO0O0;
        for (int i3 = 0; i3 < i2; i3++) {
            if (((jArr[i3 >> 3] >> ((i3 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i3];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * C5431wo.OooOO0;
                int i4 = iHashCode ^ (iHashCode << 16);
                int iOooo0o = Oooo0o(i4 >>> 7);
                long j = i4 & 127;
                long[] jArr2 = this.OooO00o;
                int i5 = iOooo0o >> 3;
                int i6 = (iOooo0o & 7) << 3;
                jArr2[i5] = (jArr2[i5] & (~(255 << i6))) | (j << i6);
                int i7 = this.OooO0OO;
                int i8 = ((iOooo0o - 7) & i7) + (i7 & 7);
                int i9 = i8 >> 3;
                int i10 = (i8 & 7) << 3;
                jArr2[i9] = ((~(255 << i10)) & jArr2[i9]) | (j << i10);
                objArr2[iOooo0o] = obj;
            }
        }
    }

    public A8(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        Oooo(C5431wo.OooOoO(i));
    }

    public /* synthetic */ A8(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 6 : i);
    }
}
