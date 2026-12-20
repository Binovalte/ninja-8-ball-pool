package com.ninja.engine;

import androidx.lifecycle.C0269OooOOo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.z8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,1850:1\n1284#1,2:2019\n1288#1,5:2027\n1284#1,2:2058\n1288#1,5:2066\n1284#1,2:2083\n1288#1,5:2091\n1284#1,2:2097\n1288#1,5:2105\n1#2:1851\n1672#3,6:1852\n1826#3:1870\n1688#3:1874\n1605#3,3:1887\n1619#3:1891\n1615#3:1894\n1795#3,3:1899\n1809#3,3:1903\n1733#3:1907\n1721#3:1909\n1715#3:1910\n1728#3:1915\n1818#3:1917\n1605#3,3:1927\n1619#3:1931\n1615#3:1934\n1795#3,3:1939\n1809#3,3:1943\n1733#3:1947\n1721#3:1949\n1715#3:1950\n1728#3:1955\n1818#3:1957\n1826#3:1972\n1688#3:1976\n1826#3:1997\n1688#3:2001\n1672#3,6:2021\n1672#3,6:2032\n1605#3,3:2038\n1615#3:2041\n1619#3:2042\n1795#3,3:2043\n1809#3,3:2046\n1733#3:2049\n1721#3:2050\n1715#3:2051\n1728#3:2052\n1818#3:2053\n1682#3:2054\n1661#3:2055\n1680#3:2056\n1661#3:2057\n1672#3,6:2060\n1795#3,3:2071\n1826#3:2074\n1715#3:2075\n1685#3:2076\n1661#3:2077\n1605#3,3:2078\n1615#3:2081\n1619#3:2082\n1672#3,6:2085\n1661#3:2096\n1672#3,6:2099\n1672#3,6:2110\n1672#3,6:2116\n215#4,2:1858\n391#5,4:1860\n363#5,6:1864\n373#5,3:1871\n376#5,2:1875\n396#5,2:1877\n379#5,6:1879\n398#5:1885\n633#5:1886\n634#5:1890\n636#5,2:1892\n638#5,4:1895\n642#5:1902\n643#5:1906\n644#5:1908\n645#5,4:1911\n651#5:1916\n652#5,8:1918\n633#5:1926\n634#5:1930\n636#5,2:1932\n638#5,4:1935\n642#5:1942\n643#5:1946\n644#5:1948\n645#5,4:1951\n651#5:1956\n652#5,8:1958\n363#5,6:1966\n373#5,3:1973\n376#5,9:1977\n267#6,4:1986\n237#6,7:1990\n248#6,3:1998\n251#6,2:2002\n272#6,2:2004\n254#6,6:2006\n274#6:2012\n305#7,6:2013\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n*L\n1113#1:2019,2\n1113#1:2027,5\n1180#1:2058,2\n1180#1:2066,5\n1254#1:2083,2\n1254#1:2091,5\n1270#1:2097,2\n1270#1:2105,5\n848#1:1852,6\n972#1:1870\n972#1:1874\n1021#1:1887,3\n1021#1:1891\n1021#1:1894\n1021#1:1899,3\n1021#1:1903,3\n1021#1:1907\n1021#1:1909\n1021#1:1910\n1021#1:1915\n1021#1:1917\n1033#1:1927,3\n1033#1:1931\n1033#1:1934\n1033#1:1939,3\n1033#1:1943,3\n1033#1:1947\n1033#1:1949\n1033#1:1950\n1033#1:1955\n1033#1:1957\n1047#1:1972\n1047#1:1976\n1093#1:1997\n1093#1:2001\n1113#1:2021,6\n1129#1:2032,6\n1145#1:2038,3\n1146#1:2041\n1147#1:2042\n1154#1:2043,3\n1155#1:2046,3\n1156#1:2049\n1157#1:2050\n1157#1:2051\n1161#1:2052\n1164#1:2053\n1173#1:2054\n1173#1:2055\n1179#1:2056\n1179#1:2057\n1180#1:2060,6\n1195#1:2071,3\n1196#1:2074\n1198#1:2075\n1249#1:2076\n1249#1:2077\n1251#1:2078,3\n1252#1:2081\n1254#1:2082\n1254#1:2085,6\n1268#1:2096\n1270#1:2099,6\n1285#1:2110,6\n1291#1:2116,6\n963#1:1858,2\n972#1:1860,4\n972#1:1864,6\n972#1:1871,3\n972#1:1875,2\n972#1:1877,2\n972#1:1879,6\n972#1:1885\n1021#1:1886\n1021#1:1890\n1021#1:1892,2\n1021#1:1895,4\n1021#1:1902\n1021#1:1906\n1021#1:1908\n1021#1:1911,4\n1021#1:1916\n1021#1:1918,8\n1033#1:1926\n1033#1:1930\n1033#1:1932,2\n1033#1:1935,4\n1033#1:1942\n1033#1:1946\n1033#1:1948\n1033#1:1951,4\n1033#1:1956\n1033#1:1958,8\n1047#1:1966,6\n1047#1:1973,3\n1047#1:1977,9\n1093#1:1986,4\n1093#1:1990,7\n1093#1:1998,3\n1093#1:2002,2\n1093#1:2004,2\n1093#1:2006,6\n1093#1:2012\n1102#1:2013,6\n*E\n"})
public final class C5588z8<K, V> extends AbstractC5373vo<K, V> {
    public int OooO0o;

    /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o */
    @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1850:1\n215#2,2:1851\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper\n*L\n1590#1:1851,2\n*E\n"})
    public final class OooO00o extends AbstractC5373vo<K, V>.OooO00o implements Map<K, V>, InterfaceC4861oooo0oo0 {
        public final /* synthetic */ C5588z8<K, V> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n1726#2,3:1851\n363#3,6:1854\n373#3,3:1861\n376#3,9:1865\n363#3,6:1874\n373#3,3:1881\n376#3,9:1885\n633#3:1894\n634#3:1898\n636#3,2:1900\n638#3,4:1903\n642#3:1910\n643#3:1914\n644#3:1916\n645#3,4:1919\n651#3:1924\n652#3,8:1926\n1826#4:1860\n1688#4:1864\n1826#4:1880\n1688#4:1884\n1605#4,3:1895\n1619#4:1899\n1615#4:1902\n1795#4,3:1907\n1809#4,3:1911\n1733#4:1915\n1721#4:1917\n1715#4:1918\n1728#4:1923\n1818#4:1925\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1\n*L\n1358#1:1851,3\n1376#1:1854,6\n1376#1:1861,3\n1376#1:1865,9\n1398#1:1874,6\n1398#1:1881,3\n1398#1:1885,9\n1413#1:1894\n1413#1:1898\n1413#1:1900,2\n1413#1:1903,4\n1413#1:1910\n1413#1:1914\n1413#1:1916\n1413#1:1919,4\n1413#1:1924\n1413#1:1926,8\n1376#1:1860\n1376#1:1864\n1398#1:1880\n1398#1:1884\n1413#1:1895,3\n1413#1:1899\n1413#1:1902\n1413#1:1907,3\n1413#1:1911,3\n1413#1:1915\n1413#1:1917\n1413#1:1918\n1413#1:1923\n1413#1:1925\n*E\n"})
        public static final class C0153OooO00o implements Set<Map.Entry<K, V>>, InterfaceC4885ooooOOoO {
            public final /* synthetic */ C5588z8<K, V> OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            public static final class C0154OooO00o implements Iterator<Map.Entry<K, V>>, InterfaceC4856oooo0oO {

                @InterfaceC1993ka
                public Iterator<? extends Map.Entry<K, V>> OooOOoo;
                public final /* synthetic */ C5588z8<K, V> OooOo0;
                public int OooOo00;

                /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
                @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n1826#3:1857\n1688#3:1861\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1\n*L\n1326#1:1851,6\n1326#1:1858,3\n1326#1:1862,9\n1326#1:1857\n1326#1:1861\n*E\n"})
                @InterfaceC3445oO0oooO0(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1328}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
                public static final class C0155OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super Map.Entry<K, V>>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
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
                    public final /* synthetic */ C5588z8<K, V> OooOooo;
                    public final /* synthetic */ C0154OooO00o Oooo000;

                    public C0155OooO00o(C5588z8<K, V> r1, C0154OooO00o r2, InterfaceC3787oOo00OOO<? super C0155OooO00o> r3) {
                        this.OooOooo = r1;
                        this.Oooo000 = r2;
                        super(2, r3);
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC1993ka
                    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r4, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r5) {
                        C0155OooO00o r0 = new C0155OooO00o(this.OooOooo, this.Oooo000, r5);
                        r0.OooOooO = r4;
                        return r0;
                    }

                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:14:0x0070). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a7 -> B:20:0x00aa). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00ad -> B:22:0x00ae). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00bf -> B:27:0x00c0). Please report as a decompilation issue!!! */
                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC0687Ja
                    public final Object Oooo00O(@InterfaceC1993ka Object r24) {
                        Object r1 = C4886ooooOo.OooOO0o();
                        int r2 = this.OooOoo;
                        int r4 = 8;
                        if (r2 == 0) goto L8;
                        if (r2 != 1) goto L7;
                        int r3 = this.OooOoOO;
                        int r6 = this.OooOoO;
                        long r7 = this.OooOoo0;
                        int r9 = this.OooOoO0;
                        int r10 = this.OooOo;
                        long[] r11 = (long[]) this.OooOo0o;
                        C5588z8<K, V> r12 = (C5588z8) this.OooOo0O;
                        C0154OooO00o r13 = (C0154OooO00o) this.OooOo0;
                        AbstractC1505dq r14 = (AbstractC1505dq) this.OooOooO;
                        C1301an.OooOOO(r24);
                        int r5 = 1;
                    L20:
                        r4 = 8;
                    L22:
                        r7 = r7 >> r4;
                        r3 = r3 + r5;
                    L14:
                        if (r3 >= r6) goto L24;
                        if ((255 & r7) >= 128) goto L21;
                        r13.OooO0o0((r9 << 3) + r3);
                        C1955k8 r15 = new C1955k8(r12.OooO0O0, r12.OooO0OO, r13.OooO00o());
                        this.OooOooO = r14;
                        this.OooOo0 = r13;
                        this.OooOo0O = r12;
                        this.OooOo0o = r11;
                        this.OooOo = r10;
                        this.OooOoO0 = r9;
                        this.OooOoo0 = r7;
                        this.OooOoO = r6;
                        this.OooOoOO = r3;
                        r5 = 1;
                        this.OooOoo = 1;
                        if (r14.OooO00o(r15, this) != r1) goto L20;
                        return r1;
                    L21:
                        r5 = 1;
                        goto L22
                    L24:
                        if (r6 != r4) goto L30;
                        long[] r8 = r11;
                        C5588z8<K, V> r16 = r12;
                        C0154OooO00o r17 = r13;
                        AbstractC1505dq r18 = r14;
                        int r20 = r10;
                        int r19 = r9;
                        int r21 = r20;
                    L27:
                        if (r19 == r21) goto L30;
                        r19 = r19 + 1;
                    L11:
                        long r110 = r8[r19];
                        if (((((~r110) << 7) & r110) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L27;
                        r14 = r18;
                        r3 = 0;
                        r12 = r16;
                        r11 = r8;
                        r6 = 8 - ((~(r19 - r21)) >>> 31);
                        r13 = r17;
                        r7 = r110;
                        int r22 = r19;
                        r10 = r21;
                        r9 = r22;
                    L30:
                        return C1736hE.OooO00o;
                    L7:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    L8:
                        C1301an.OooOOO(r24);
                        r18 = (AbstractC1505dq) this.OooOooO;
                        r16 = this.OooOooo;
                        r17 = this.Oooo000;
                        r8 = r16.OooO00o;
                        r21 = r8.length - 2;
                        if (r21 < 0) goto L30;
                        r19 = 0;
                        goto L11
                    }

                    @InterfaceC0687Ja
                    public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super Map.Entry<K, V>> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                        return ((C0155OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
                    }

                    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                    public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                        return Oooo0oo((AbstractC1505dq) r1, r2);
                    }
                }

                public C0154OooO00o(C5588z8<K, V> r3) {
                    this.OooOo0 = r3;
                    this.OooOo00 = -1;
                    this.OooOOoo = C1581eq.OooO00o(new C0155OooO00o(r3, this, null));
                }

                public final int OooO00o() {
                    return this.OooOo00;
                }

                @InterfaceC1993ka
                public final Iterator<Map.Entry<K, V>> OooO0O0() {
                    return this.OooOOoo;
                }

                @InterfaceC1993ka
                public Map.Entry<K, V> OooO0OO() {
                    return this.OooOOoo.next();
                }

                public final void OooO0o0(int r1) {
                    this.OooOo00 = r1;
                }

                public final void OooO0oO(@InterfaceC1993ka Iterator<? extends Map.Entry<K, V>> r2) {
                    C4897ooooo0.OooOOOo(r2, "<set-?>");
                    this.OooOOoo = r2;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.OooOOoo.hasNext();
                }

                @Override // java.util.Iterator
                public /* bridge */ /* synthetic */ Object next() {
                    return OooO0OO();
                }

                @Override // java.util.Iterator
                public void remove() {
                    int r0 = this.OooOo00;
                    if (r0 == (-1)) goto L6;
                    this.OooOo0.o00Ooo(r0);
                    this.OooOo00 = -1;
                    return;
                }
            }

            public C0153OooO00o(C5588z8<K, V> r1) {
                this.OooOOoo = r1;
            }

            public boolean OooO00o(@InterfaceC1993ka Map.Entry<K, V> r2) {
                C4897ooooo0.OooOOOo(r2, "element");
                throw new UnsupportedOperationException();
            }

            public boolean OooO0O0(@InterfaceC1993ka Map.Entry<K, V> r3) {
                C4897ooooo0.OooOOOo(r3, "element");
                return C4897ooooo0.OooO0oO(this.OooOOoo.OooOOOo(r3.getKey()), r3.getValue());
            }

            public int OooO0OO() {
                return this.OooOOoo.OooO0o0;
            }

            public boolean OooO0o0(@InterfaceC1993ka Map.Entry<K, V> r20) {
                C4897ooooo0.OooOOOo(r20, "element");
                C5588z8<K, V> r1 = this.OooOOoo;
                K r3 = r20.getKey();
                if (r3 == null) goto L5;
                int r5 = r3.hashCode();
            L6:
                int r6 = r5 * C5431wo.OooOO0;
                int r7 = r6 ^ (r6 << 16);
                int r8 = r7 & 127;
                int r9 = r1.OooO0Oo;
                int r10 = (r7 >>> 7) & r9;
                int r11 = 0;
            L7:
                long[] r12 = r1.OooO00o;
                int r13 = r10 >> 3;
                int r14 = (r10 & 7) << 3;
                long r15 = ((r12[r13 + 1] << (64 - r14)) & ((-r14) >> 63)) | (r12[r13] >>> r14);
                long r16 = (((long) r8) * C5431wo.OooOO0O) ^ r15;
                long r17 = ((~r16) & (r16 - C5431wo.OooOO0O)) & (-9187201950435737472L);
            L9:
                if (r17 == 0) goto L15;
                int r18 = ((Long.numberOfTrailingZeros(r17) >> 3) + r10) & r9;
                if (C4897ooooo0.OooO0oO(r1.OooO0O0[r18], r3) == true) goto L17;
                r17 = r17 & (r17 - 1);
            L17:
                if (r18 >= 0) goto L19;
                return false;
            L19:
                if (C4897ooooo0.OooO0oO(this.OooOOoo.OooO0OO[r18], r20.getValue()) == false) goto L28;
                this.OooOOoo.o00Ooo(r18);
                return true;
            L28:
                return false;
            L15:
                if (((r15 & ((~r15) << 6)) & (-9187201950435737472L)) != 0) goto L16;
                r11 = r11 + 8;
                r10 = (r10 + r11) & r9;
                goto L7
            L16:
                r18 = -1;
                goto L17
            L5:
                r5 = 0;
                goto L6
            }

            @Override // java.util.Set, java.util.Collection
            public /* bridge */ /* synthetic */ boolean add(Object r1) {
                return OooO00o((Map.Entry) r1);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(@InterfaceC1993ka Collection<? extends Map.Entry<K, V>> r2) {
                C4897ooooo0.OooOOOo(r2, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.OooOOoo.Oooo0OO();
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ boolean contains(Object r2) {
                if (YB.Oooo0(r2) == true) goto L7;
                return false;
            L7:
                return OooO0O0((Map.Entry) r2);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> r5) {
                C4897ooooo0.OooOOOo(r5, "elements");
                Collection<? extends Object> r6 = r5;
                C5588z8<K, V> r0 = this.OooOOoo;
                if (r6.isEmpty() == true) goto L15;
                Iterator<T> r7 = r6.iterator();
            L7:
                if (r7.hasNext() == false) goto L16;
                Map.Entry r1 = (Map.Entry) r7.next();
                if (C4897ooooo0.OooO0oO(r0.OooOOOo((K) r1.getKey()), r1.getValue()) == true) goto L7;
                return false;
            L16:
                return true;
            L15:
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.OooOOoo.OooOo();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            @InterfaceC1993ka
            public Iterator<Map.Entry<K, V>> iterator() {
                return new C0154OooO00o(this.OooOOoo);
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ boolean remove(Object r2) {
                if (YB.Oooo0(r2) == true) goto L7;
                return false;
            L7:
                return OooO0o0((Map.Entry) r2);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> r19) {
                C4897ooooo0.OooOOOo(r19, "elements");
                C5588z8<K, V> r2 = this.OooOOoo;
                long[] r3 = r2.OooO00o;
                int r4 = r3.length - 2;
                if (r4 < 0) goto L26;
                int r6 = 0;
                boolean r7 = false;
            L5:
                long r8 = r3[r6];
                if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
                int r10 = 8 - ((~(r6 - r4)) >>> 31);
                int r12 = 0;
            L8:
                if (r12 >= r10) goto L22;
                if ((255 & r8) >= 128) goto L20;
                int r13 = (r6 << 3) + r12;
                Iterator<? extends Object> r14 = r19.iterator();
            L13:
                if (r14.hasNext() == false) goto L20;
                Map.Entry r15 = (Map.Entry) r14.next();
                if (C4897ooooo0.OooO0oO(r15.getKey(), r2.OooO0O0[r13]) == false) goto L13;
                if (C4897ooooo0.OooO0oO(r15.getValue(), r2.OooO0OO[r13]) == false) goto L13;
                r2.o00Ooo(r13);
                r7 = true;
            L20:
                r8 = r8 >> 8;
                r12 = r12 + 1;
                goto L8
            L22:
                if (r10 == 8) goto L23;
                return r7;
            L23:
                if (r6 == r4) goto L25;
                r6 = r6 + 1;
                goto L5
            L25:
                boolean r5 = r7;
            L28:
                return r5;
            L26:
                r5 = false;
                goto L28
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> r19) {
                C4897ooooo0.OooOOOo(r19, "elements");
                C5588z8<K, V> r2 = this.OooOOoo;
                long[] r3 = r2.OooO00o;
                int r4 = r3.length - 2;
                if (r4 < 0) goto L27;
                int r6 = 0;
                boolean r7 = false;
            L5:
                long r8 = r3[r6];
                if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L24;
                int r10 = 8 - ((~(r6 - r4)) >>> 31);
                int r12 = 0;
            L8:
                if (r12 >= r10) goto L23;
                if ((255 & r8) >= 128) goto L21;
                int r13 = (r6 << 3) + r12;
                Iterator<? extends Object> r14 = r19.iterator();
            L13:
                if (r14.hasNext() == false) goto L20;
                Map.Entry r15 = (Map.Entry) r14.next();
                if (C4897ooooo0.OooO0oO(r15.getKey(), r2.OooO0O0[r13]) == false) goto L13;
                if (C4897ooooo0.OooO0oO(r15.getValue(), r2.OooO0OO[r13]) == false) goto L13;
            L20:
                r2.o00Ooo(r13);
                r7 = true;
            L21:
                r8 = r8 >> 8;
                r12 = r12 + 1;
                goto L8
            L23:
                if (r10 == 8) goto L24;
                return r7;
            L24:
                if (r6 == r4) goto L26;
                r6 = r6 + 1;
                goto L5
            L26:
                boolean r5 = r7;
            L29:
                return r5;
            L27:
                r5 = false;
                goto L29
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ int size() {
                return OooO0OO();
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

        /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO0O0 */
        @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n363#2,6:1871\n373#2,3:1878\n376#2,9:1882\n633#2:1891\n634#2:1895\n636#2,2:1897\n638#2,4:1900\n642#2:1907\n643#2:1911\n644#2:1913\n645#2,4:1916\n651#2:1921\n652#2,8:1923\n1826#3:1857\n1688#3:1861\n1826#3:1877\n1688#3:1881\n1605#3,3:1892\n1619#3:1896\n1615#3:1899\n1795#3,3:1904\n1809#3,3:1908\n1733#3:1912\n1721#3:1914\n1715#3:1915\n1728#3:1920\n1818#3:1922\n1726#4,3:1931\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1\n*L\n1466#1:1851,6\n1466#1:1858,3\n1466#1:1862,9\n1477#1:1871,6\n1477#1:1878,3\n1477#1:1882,9\n1487#1:1891\n1487#1:1895\n1487#1:1897,2\n1487#1:1900,4\n1487#1:1907\n1487#1:1911\n1487#1:1913\n1487#1:1916,4\n1487#1:1921\n1487#1:1923,8\n1466#1:1857\n1466#1:1861\n1477#1:1877\n1477#1:1881\n1487#1:1892,3\n1487#1:1896\n1487#1:1899\n1487#1:1904,3\n1487#1:1908,3\n1487#1:1912\n1487#1:1914\n1487#1:1915\n1487#1:1920\n1487#1:1922\n1496#1:1931,3\n*E\n"})
        public static final class OooO0O0 implements Set<K>, InterfaceC4885ooooOOoO {
            public final /* synthetic */ C5588z8<K, V> OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO0O0$OooO00o, reason: collision with other inner class name */
            public static final class C0156OooO00o implements Iterator<K>, InterfaceC4856oooo0oO {

                @InterfaceC1993ka
                public final Iterator<Integer> OooOOoo;
                public final /* synthetic */ C5588z8<K, V> OooOo0;
                public int OooOo00;

                /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO0O0$OooO00o$OooO00o, reason: collision with other inner class name */
                @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n1826#3:1857\n1688#3:1861\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1\n*L\n1430#1:1851,6\n1430#1:1858,3\n1430#1:1862,9\n1430#1:1857\n1430#1:1861\n*E\n"})
                @InterfaceC3445oO0oooO0(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1431}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$1", "I$0", "I$1", "J$0", "I$2", "I$3"})
                public static final class C0157OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super Integer>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                    public int OooOo;
                    public Object OooOo0;
                    public int OooOo0O;
                    public int OooOo0o;
                    public long OooOoO;
                    public int OooOoO0;
                    public int OooOoOO;
                    public final /* synthetic */ C5588z8<K, V> OooOoo;
                    public /* synthetic */ Object OooOoo0;

                    public C0157OooO00o(C5588z8<K, V> r1, InterfaceC3787oOo00OOO<? super C0157OooO00o> r2) {
                        this.OooOoo = r1;
                        super(2, r2);
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC1993ka
                    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                        C0157OooO00o r0 = new C0157OooO00o(this.OooOoo, r4);
                        r0.OooOoo0 = r3;
                        return r0;
                    }

                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:23:0x0095). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0063). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:20:0x008c). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0089 -> B:20:0x008c). Please report as a decompilation issue!!! */
                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC0687Ja
                    public final Object Oooo00O(@InterfaceC1993ka Object r22) {
                        Object r1 = C4886ooooOo.OooOO0o();
                        int r2 = this.OooOoOO;
                        if (r2 == 0) goto L8;
                        if (r2 != 1) goto L7;
                        int r3 = this.OooOoO0;
                        int r6 = this.OooOo;
                        long r7 = this.OooOoO;
                        int r9 = this.OooOo0o;
                        int r10 = this.OooOo0O;
                        long[] r11 = (long[]) this.OooOo0;
                        AbstractC1505dq r12 = (AbstractC1505dq) this.OooOoo0;
                        C1301an.OooOOO(r22);
                    L20:
                        r7 = r7 >> 8;
                        r3 = r3 + 1;
                    L14:
                        if (r3 < r6) goto L16;
                        if (r6 != 8) goto L26;
                        int r8 = r9;
                        int r13 = r10;
                        long[] r14 = r11;
                        AbstractC1505dq r4 = r12;
                    L23:
                        if (r8 == r13) goto L26;
                        r8 = r8 + 1;
                    L11:
                        long r15 = r14[r8];
                        if (((((~r15) << 7) & r15) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
                        r12 = r4;
                        r3 = 0;
                        r11 = r14;
                        r6 = 8 - ((~(r8 - r13)) >>> 31);
                        r10 = r13;
                        r9 = r8;
                        r7 = r15;
                    L26:
                        return C1736hE.OooO00o;
                    L16:
                        if ((255 & r7) >= 128) goto L20;
                        Integer r16 = C2971o0oOo000.OooO0o((r9 << 3) + r3);
                        this.OooOoo0 = r12;
                        this.OooOo0 = r11;
                        this.OooOo0O = r10;
                        this.OooOo0o = r9;
                        this.OooOoO = r7;
                        this.OooOo = r6;
                        this.OooOoO0 = r3;
                        this.OooOoOO = 1;
                        if (r12.OooO00o(r16, this) != r1) goto L20;
                        return r1;
                    L7:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    L8:
                        C1301an.OooOOO(r22);
                        r4 = (AbstractC1505dq) this.OooOoo0;
                        r14 = this.OooOoo.OooO00o;
                        r13 = r14.length - 2;
                        if (r13 < 0) goto L26;
                        r8 = 0;
                        goto L11
                    }

                    @InterfaceC0687Ja
                    public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super Integer> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                        return ((C0157OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
                    }

                    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                    public /* bridge */ /* synthetic */ Object Ooooo00(AbstractC1505dq<? super Integer> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                        return Oooo0oo(r1, r2);
                    }
                }

                public C0156OooO00o(C5588z8<K, V> r3) {
                    this.OooOo0 = r3;
                    this.OooOOoo = C1581eq.OooO00o(new C0157OooO00o(r3, null));
                    this.OooOo00 = -1;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.OooOOoo.hasNext();
                }

                @Override // java.util.Iterator
                public K next() {
                    int r0 = this.OooOOoo.next().intValue();
                    this.OooOo00 = r0;
                    return (K) this.OooOo0.OooO0O0[r0];
                }

                @Override // java.util.Iterator
                public void remove() {
                    int r0 = this.OooOo00;
                    if (r0 < 0) goto L6;
                    this.OooOo0.o00Ooo(r0);
                    this.OooOo00 = -1;
                    return;
                }
            }

            public OooO0O0(C5588z8<K, V> r1) {
                this.OooOOoo = r1;
            }

            public int OooO00o() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(K r1) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(@InterfaceC1993ka Collection<? extends K> r2) {
                C4897ooooo0.OooOOOo(r2, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.OooOOoo.Oooo0OO();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object r2) {
                return this.OooOOoo.OooO0oO(r2);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> r4) {
                C4897ooooo0.OooOOOo(r4, "elements");
                Collection<? extends Object> r5 = r4;
                C5588z8<K, V> r0 = this.OooOOoo;
                if (r5.isEmpty() == true) goto L15;
                Iterator<T> r6 = r5.iterator();
            L7:
                if (r6.hasNext() == false) goto L16;
                if (r0.OooO0oO((K) r6.next()) == true) goto L7;
                return false;
            L16:
                return true;
            L15:
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.OooOOoo.OooOo();
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            @InterfaceC1993ka
            public Iterator<K> iterator() {
                return new C0156OooO00o(this.OooOOoo);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean remove(Object r19) {
                C5588z8<K, V> r2 = this.OooOOoo;
                if (r19 == null) goto L5;
                int r4 = r19.hashCode();
            L6:
                int r5 = r4 * C5431wo.OooOO0;
                int r6 = r5 ^ (r5 << 16);
                int r7 = r6 & 127;
                int r8 = r2.OooO0Oo;
                int r9 = (r6 >>> 7) & r8;
                int r10 = 0;
            L7:
                long[] r11 = r2.OooO00o;
                int r12 = r9 >> 3;
                int r13 = (r9 & 7) << 3;
                long r14 = ((r11[r12 + 1] << (64 - r13)) & ((-r13) >> 63)) | (r11[r12] >>> r13);
                long r15 = (((long) r7) * C5431wo.OooOO0O) ^ r14;
                long r16 = ((~r15) & (r15 - C5431wo.OooOO0O)) & (-9187201950435737472L);
            L9:
                if (r16 == 0) goto L15;
                int r17 = ((Long.numberOfTrailingZeros(r16) >> 3) + r9) & r8;
                if (C4897ooooo0.OooO0oO(r2.OooO0O0[r17], r19) == true) goto L17;
                r16 = r16 & (r16 - 1);
            L17:
                if (r17 < 0) goto L20;
                this.OooOOoo.o00Ooo(r17);
                return true;
            L20:
                return false;
            L15:
                if (((r14 & ((~r14) << 6)) & (-9187201950435737472L)) != 0) goto L16;
                r10 = r10 + 8;
                r9 = (r9 + r10) & r8;
                goto L7
            L16:
                r17 = -1;
                goto L17
            L5:
                r4 = 0;
                goto L6
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> r19) {
                C4897ooooo0.OooOOOo(r19, "elements");
                C5588z8<K, V> r2 = this.OooOOoo;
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
                if (C3113o0oooOo0.o000o00o(r19, r2.OooO0O0[r13]) == false) goto L14;
                r2.o00Ooo(r13);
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

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> r19) {
                C4897ooooo0.OooOOOo(r19, "elements");
                C5588z8<K, V> r2 = this.OooOOoo;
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
                if (C3113o0oooOo0.o000o00o(r19, r2.OooO0O0[r13]) == true) goto L14;
                r2.o00Ooo(r13);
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

        /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO0OO */
        @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n363#2,6:1871\n373#2,3:1878\n376#2,9:1882\n363#2,6:1891\n373#2,3:1898\n376#2,9:1902\n1826#3:1857\n1688#3:1861\n1826#3:1877\n1688#3:1881\n1826#3:1897\n1688#3:1901\n1726#4,3:1911\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1\n*L\n1546#1:1851,6\n1546#1:1858,3\n1546#1:1862,9\n1557#1:1871,6\n1557#1:1878,3\n1557#1:1882,9\n1567#1:1891,6\n1567#1:1898,3\n1567#1:1902,9\n1546#1:1857\n1546#1:1861\n1557#1:1877\n1557#1:1881\n1567#1:1897\n1567#1:1901\n1577#1:1911,3\n*E\n"})
        public static final class OooO0OO implements Collection<V>, InterfaceC4852oooo0o {
            public final /* synthetic */ C5588z8<K, V> OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO0OO$OooO00o, reason: collision with other inner class name */
            public static final class C0158OooO00o implements Iterator<V>, InterfaceC4856oooo0oO {

                @InterfaceC1993ka
                public final Iterator<Integer> OooOOoo;
                public final /* synthetic */ C5588z8<K, V> OooOo0;
                public int OooOo00;

                /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO0OO$OooO00o$OooO00o, reason: collision with other inner class name */
                @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n1826#3:1857\n1688#3:1861\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1\n*L\n1510#1:1851,6\n1510#1:1858,3\n1510#1:1862,9\n1510#1:1857\n1510#1:1861\n*E\n"})
                @InterfaceC3445oO0oooO0(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1511}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$1", "I$0", "I$1", "J$0", "I$2", "I$3"})
                public static final class C0159OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super Integer>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                    public int OooOo;
                    public Object OooOo0;
                    public int OooOo0O;
                    public int OooOo0o;
                    public long OooOoO;
                    public int OooOoO0;
                    public int OooOoOO;
                    public final /* synthetic */ C5588z8<K, V> OooOoo;
                    public /* synthetic */ Object OooOoo0;

                    public C0159OooO00o(C5588z8<K, V> r1, InterfaceC3787oOo00OOO<? super C0159OooO00o> r2) {
                        this.OooOoo = r1;
                        super(2, r2);
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC1993ka
                    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                        C0159OooO00o r0 = new C0159OooO00o(this.OooOoo, r4);
                        r0.OooOoo0 = r3;
                        return r0;
                    }

                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:23:0x0095). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0063). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:20:0x008c). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0089 -> B:20:0x008c). Please report as a decompilation issue!!! */
                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC0687Ja
                    public final Object Oooo00O(@InterfaceC1993ka Object r22) {
                        Object r1 = C4886ooooOo.OooOO0o();
                        int r2 = this.OooOoOO;
                        if (r2 == 0) goto L8;
                        if (r2 != 1) goto L7;
                        int r3 = this.OooOoO0;
                        int r6 = this.OooOo;
                        long r7 = this.OooOoO;
                        int r9 = this.OooOo0o;
                        int r10 = this.OooOo0O;
                        long[] r11 = (long[]) this.OooOo0;
                        AbstractC1505dq r12 = (AbstractC1505dq) this.OooOoo0;
                        C1301an.OooOOO(r22);
                    L20:
                        r7 = r7 >> 8;
                        r3 = r3 + 1;
                    L14:
                        if (r3 < r6) goto L16;
                        if (r6 != 8) goto L26;
                        int r8 = r9;
                        int r13 = r10;
                        long[] r14 = r11;
                        AbstractC1505dq r4 = r12;
                    L23:
                        if (r8 == r13) goto L26;
                        r8 = r8 + 1;
                    L11:
                        long r15 = r14[r8];
                        if (((((~r15) << 7) & r15) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
                        r12 = r4;
                        r3 = 0;
                        r11 = r14;
                        r6 = 8 - ((~(r8 - r13)) >>> 31);
                        r10 = r13;
                        r9 = r8;
                        r7 = r15;
                    L26:
                        return C1736hE.OooO00o;
                    L16:
                        if ((255 & r7) >= 128) goto L20;
                        Integer r16 = C2971o0oOo000.OooO0o((r9 << 3) + r3);
                        this.OooOoo0 = r12;
                        this.OooOo0 = r11;
                        this.OooOo0O = r10;
                        this.OooOo0o = r9;
                        this.OooOoO = r7;
                        this.OooOo = r6;
                        this.OooOoO0 = r3;
                        this.OooOoOO = 1;
                        if (r12.OooO00o(r16, this) != r1) goto L20;
                        return r1;
                    L7:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    L8:
                        C1301an.OooOOO(r22);
                        r4 = (AbstractC1505dq) this.OooOoo0;
                        r14 = this.OooOoo.OooO00o;
                        r13 = r14.length - 2;
                        if (r13 < 0) goto L26;
                        r8 = 0;
                        goto L11
                    }

                    @InterfaceC0687Ja
                    public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super Integer> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                        return ((C0159OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
                    }

                    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                    public /* bridge */ /* synthetic */ Object Ooooo00(AbstractC1505dq<? super Integer> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                        return Oooo0oo(r1, r2);
                    }
                }

                public C0158OooO00o(C5588z8<K, V> r3) {
                    this.OooOo0 = r3;
                    this.OooOOoo = C1581eq.OooO00o(new C0159OooO00o(r3, null));
                    this.OooOo00 = -1;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.OooOOoo.hasNext();
                }

                @Override // java.util.Iterator
                public V next() {
                    int r0 = this.OooOOoo.next().intValue();
                    this.OooOo00 = r0;
                    return (V) this.OooOo0.OooO0OO[r0];
                }

                @Override // java.util.Iterator
                public void remove() {
                    int r0 = this.OooOo00;
                    if (r0 < 0) goto L6;
                    this.OooOo0.o00Ooo(r0);
                    this.OooOo00 = -1;
                    return;
                }
            }

            public OooO0OO(C5588z8<K, V> r1) {
                this.OooOOoo = r1;
            }

            public int OooO00o() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Collection
            public boolean add(V r1) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public boolean addAll(@InterfaceC1993ka Collection<? extends V> r2) {
                C4897ooooo0.OooOOOo(r2, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public void clear() {
                this.OooOOoo.Oooo0OO();
            }

            @Override // java.util.Collection
            public boolean contains(Object r2) {
                return this.OooOOoo.OooO0oo(r2);
            }

            @Override // java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> r4) {
                C4897ooooo0.OooOOOo(r4, "elements");
                Collection<? extends Object> r5 = r4;
                C5588z8<K, V> r0 = this.OooOOoo;
                if (r5.isEmpty() == true) goto L15;
                Iterator<T> r6 = r5.iterator();
            L7:
                if (r6.hasNext() == false) goto L16;
                if (r0.OooO0oo((V) r6.next()) == true) goto L7;
                return false;
            L16:
                return true;
            L15:
                return true;
            }

            @Override // java.util.Collection
            public boolean isEmpty() {
                return this.OooOOoo.OooOo();
            }

            @Override // java.util.Collection, java.lang.Iterable
            @InterfaceC1993ka
            public Iterator<V> iterator() {
                return new C0158OooO00o(this.OooOOoo);
            }

            @Override // java.util.Collection
            public boolean remove(Object r17) {
                C5588z8<K, V> r1 = this.OooOOoo;
                long[] r2 = r1.OooO00o;
                int r3 = r2.length - 2;
                if (r3 < 0) goto L23;
                int r5 = 0;
            L5:
                long r6 = r2[r5];
                if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L21;
                int r8 = 8 - ((~(r5 - r3)) >>> 31);
                int r10 = 0;
            L8:
                if (r10 >= r8) goto L18;
                if ((255 & r6) >= 128) goto L16;
                int r11 = (r5 << 3) + r10;
                if (C4897ooooo0.OooO0oO(r1.OooO0OO[r11], r17) == false) goto L16;
                r1.o00Ooo(r11);
                return true;
            L16:
                r6 = r6 >> 8;
                r10 = r10 + 1;
                goto L8
            L18:
                if (r8 != 8) goto L23;
            L21:
                if (r5 == r3) goto L23;
                r5 = r5 + 1;
            L23:
                return false;
            }

            @Override // java.util.Collection
            public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> r19) {
                C4897ooooo0.OooOOOo(r19, "elements");
                C5588z8<K, V> r2 = this.OooOOoo;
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
                if (C3113o0oooOo0.o000o00o(r19, r2.OooO0OO[r13]) == false) goto L14;
                r2.o00Ooo(r13);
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

            @Override // java.util.Collection
            public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> r19) {
                C4897ooooo0.OooOOOo(r19, "elements");
                C5588z8<K, V> r2 = this.OooOOoo;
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
                if (C3113o0oooOo0.o000o00o(r19, r2.OooO0OO[r13]) == true) goto L14;
                r2.o00Ooo(r13);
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

            @Override // java.util.Collection
            public final /* bridge */ int size() {
                return OooO00o();
            }

            @Override // java.util.Collection
            public Object[] toArray() {
                return C3107o0oooO0O.OooO00o(this);
            }

            @Override // java.util.Collection
            public <T> T[] toArray(T[] r2) {
                C4897ooooo0.OooOOOo(r2, "array");
                return (T[]) C3107o0oooO0O.OooO0O0(this, r2);
            }
        }

        public OooO00o(C5588z8 r1) {
            this.OooOo00 = r1;
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o
        @InterfaceC1993ka
        public Set<Map.Entry<K, V>> OooO00o() {
            return new C0153OooO00o(this.OooOo00);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o
        @InterfaceC1993ka
        public Set<K> OooO0O0() {
            return new OooO0O0(this.OooOo00);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o
        @InterfaceC1993ka
        public Collection<V> OooO0o0() {
            return new OooO0OO(this.OooOo00);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o, java.util.Map
        public void clear() {
            this.OooOo00.Oooo0OO();
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o, java.util.Map
        @InterfaceC0687Ja
        public V put(K r2, V r3) {
            return this.OooOo00.OooooOO(r2, r3);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o, java.util.Map
        public void putAll(@InterfaceC1993ka Map<? extends K, ? extends V> r3) {
            C4897ooooo0.OooOOOo(r3, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
            Iterator<Map.Entry<? extends K, ? extends V>> r4 = r3.entrySet().iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            Map.Entry<? extends K, ? extends V> r0 = r4.next();
            put(r0.getKey(), r0.getValue());
            goto L4
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o, java.util.Map
        @InterfaceC0687Ja
        public V remove(Object r2) {
            return this.OooOo00.o0OoOo0(r2);
        }
    }

    public C5588z8() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public final void Oooo() {
        this.OooO0o = C5431wo.OooOOOO(OooOOo0()) - this.OooO0o0;
    }

    public final void Oooo0() {
        if (this.OooO0Oo > 8) goto L5;
    L8:
        int r0 = C5431wo.OooOo0o(this.OooO0Oo);
    L7:
        o00o0O(r0);
        return;
    L5:
        if (P7.OooO00o(C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0o0) * 32), C5399wD.OooOO0o(C5399wD.OooOO0o(this.OooO0Oo) * 25)) > 0) goto L8;
        r0 = this.OooO0Oo;
        goto L7
    }

    @InterfaceC1993ka
    public final Map<K, V> Oooo0O0() {
        return new OooO00o(this);
    }

    public final void Oooo0OO() {
        this.OooO0o0 = 0;
        long[] r1 = this.OooO00o;
        if (r1 == C5431wo.OooO0o0) goto L5;
        C2840o0OoOoOo.o000o00(r1, -9187201950435737472L, 0, 0, 6, null);
        long[] r2 = this.OooO00o;
        int r3 = this.OooO0Oo;
        int r4 = r3 >> 3;
        long r6 = 255 << ((r3 & 7) << 3);
        r2[r4] = (r2[r4] & (~r6)) | r6;
    L5:
        C2840o0OoOoOo.o000Oo0o(this.OooO0OO, null, 0, this.OooO0Oo);
        C2840o0OoOoOo.o000Oo0o(this.OooO0O0, null, 0, this.OooO0Oo);
        Oooo();
    }

    public final int Oooo0o(int r10) {
        int r0 = this.OooO0Oo;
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

    public final V Oooo0o0(K r4, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, ? extends V> r5) {
        C4897ooooo0.OooOOOo(r5, "computeBlock");
        int r0 = Oooo0oO(r4);
        if (r0 >= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        Object r2 = null;
    L9:
        V r6 = r5.Ooooo00(r4, r2);
        if (r1 == false) goto L12;
        int r3 = ~r0;
        this.OooO0O0[r3] = r4;
        this.OooO0OO[r3] = r6;
    L13:
        return r6;
    L12:
        this.OooO0OO[r0] = r6;
        goto L13
    L8:
        r2 = this.OooO0OO[r0];
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    @InterfaceC5299ui
    public final int Oooo0oO(K r21) {
        if (r21 == null) goto L5;
        int r3 = r21.hashCode();
    L6:
        int r4 = r3 * C5431wo.OooOO0;
        int r5 = r4 ^ (r4 << 16);
        int r6 = r5 >>> 7;
        int r7 = r5 & 127;
        int r8 = this.OooO0Oo;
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
        if (this.OooO0o == 0) goto L19;
    L22:
        this.OooO0o0++;
        int r19 = this.OooO0o;
        long[] r20 = this.OooO00o;
        int r22 = r1 >> 3;
        long r23 = r20[r22];
        int r24 = (r1 & 7) << 3;
        if (((r23 >> r24) & 255) != 128) goto L25;
        int r110 = 1;
    L26:
        this.OooO0o = r19 - r110;
        r20[r22] = (r23 & (~(255 << r24))) | (r15 << r24);
        int r25 = this.OooO0Oo;
        int r26 = ((r1 - 7) & r25) + (r25 & 7);
        int r27 = r26 >> 3;
        int r28 = (r26 & 7) << 3;
        r20[r27] = ((~(255 << r28)) & r20[r27]) | (r15 << r28);
        return ~r1;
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

    public final V Oooo0oo(K r2, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends V> r3) {
        C4897ooooo0.OooOOOo(r3, "defaultValue");
        V r0 = OooOOOo(r2);
        if (r0 != null) goto L6;
        V r1 = r3.OooOO0O();
        o00ooo(r2, r1);
        return r1;
    L6:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooO(@InterfaceC1993ka AbstractC5493xo<K> r15) {
        C4897ooooo0.OooOOOo(r15, C0269OooOOo.OooO0oo);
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
        o0OoOo0(r0[(r3 << 3) + r8]);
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

    public final void OoooO0(int r2) {
        if (r2 <= 0) goto L4;
        int r3 = Math.max(7, C5431wo.OooOo(r2));
    L5:
        this.OooO0Oo = r3;
        OoooO00(r3);
        this.OooO0O0 = new Object[r3];
        this.OooO0OO = new Object[r3];
        return;
    L4:
        r3 = 0;
        goto L5
    }

    public final void OoooO00(int r9) {
        if (r9 != 0) goto L4;
        long[] r0 = C5431wo.OooO0o0;
    L5:
        this.OooO00o = r0;
        int r1 = r9 >> 3;
        long r4 = 255 << ((r9 & 7) << 3);
        r0[r1] = (r0[r1] & (~r4)) | r4;
        Oooo();
        return;
    L4:
        r0 = new long[((r9 + 15) & (-8)) >> 3];
        C2840o0OoOoOo.o000o00(r0, -9187201950435737472L, 0, 0, 6, null);
        goto L5
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooO0O(@InterfaceC1993ka AbstractC4967pb<K> r4) {
        C4897ooooo0.OooOOOo(r4, C0269OooOOo.OooO0oo);
        Object[] r0 = r4.OooO00o;
        int r5 = r4.OooO0O0;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        o0OoOo0(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void OoooOO0(@InterfaceC1993ka InterfaceC1367bq<? extends K> r2) {
        C4897ooooo0.OooOOOo(r2, C0269OooOOo.OooO0oo);
        Iterator<? extends K> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        o0OoOo0(r3.next());
        goto L4
    }

    public final void OoooOOO(K r1) {
        o0OoOo0(r1);
    }

    public final void OoooOOo(@InterfaceC1993ka K[] r4) {
        C4897ooooo0.OooOOOo(r4, C0269OooOOo.OooO0oo);
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        o0OoOo0(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void OoooOo0(@InterfaceC1993ka C1996kd<? extends K, ? extends V> r2) {
        C4897ooooo0.OooOOOo(r2, "pair");
        o00ooo(r2.OooO0o0(), r2.OooO0o());
    }

    public final void OoooOoO(@InterfaceC1993ka AbstractC5373vo<K, V> r2) {
        C4897ooooo0.OooOOOo(r2, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OooooOo(r2);
    }

    public final void OoooOoo(@InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> r2) {
        C4897ooooo0.OooOOOo(r2, "pairs");
        Oooooo0(r2);
    }

    public final void Ooooo00(@InterfaceC1993ka Iterable<? extends C1996kd<? extends K, ? extends V>> r2) {
        C4897ooooo0.OooOOOo(r2, "pairs");
        Oooooo(r2);
    }

    public final void Ooooo0o(@InterfaceC1993ka Map<K, ? extends V> r2) {
        C4897ooooo0.OooOOOo(r2, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OoooooO(r2);
    }

    public final void OooooO0(@InterfaceC1993ka C1996kd<? extends K, ? extends V>[] r2) {
        C4897ooooo0.OooOOOo(r2, "pairs");
        Ooooooo(r2);
    }

    @InterfaceC0687Ja
    public final V OooooOO(K r5, V r6) {
        int r0 = Oooo0oO(r5);
        if (r0 >= 0) goto L5;
        r0 = ~r0;
    L5:
        Object[] r1 = this.OooO0OO;
        V r2 = (V) r1[r0];
        this.OooO0O0[r0] = r5;
        r1[r0] = r6;
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OooooOo(@InterfaceC1993ka AbstractC5373vo<K, V> r17) {
        C4897ooooo0.OooOOOo(r17, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        Object[] r1 = r17.OooO0O0;
        Object[] r2 = r17.OooO0OO;
        long[] r0 = r17.OooO00o;
        int r3 = r0.length - 2;
        if (r3 < 0) goto L21;
        int r5 = 0;
    L5:
        long r6 = r0[r5];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L18;
        int r8 = 8 - ((~(r5 - r3)) >>> 31);
        int r10 = 0;
    L8:
        if (r10 >= r8) goto L15;
        if ((255 & r6) >= 128) goto L13;
        int r11 = (r5 << 3) + r10;
        o00ooo(r1[r11], r2[r11]);
    L13:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L8
    L15:
        if (r8 == 8) goto L18;
        return;
    L18:
        if (r5 == r3) goto L28;
        r5 = r5 + 1;
        goto L5
    L28:
        return;
    }

    public final void Oooooo(@InterfaceC1993ka Iterable<? extends C1996kd<? extends K, ? extends V>> r3) {
        C4897ooooo0.OooOOOo(r3, "pairs");
        Iterator<? extends C1996kd<? extends K, ? extends V>> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C1996kd<? extends K, ? extends V> r0 = r4.next();
        o00ooo(r0.OooO00o(), r0.OooO0O0());
        goto L4
    }

    public final void Oooooo0(@InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> r3) {
        C4897ooooo0.OooOOOo(r3, "pairs");
        Iterator<? extends C1996kd<? extends K, ? extends V>> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C1996kd<? extends K, ? extends V> r0 = r4.next();
        o00ooo(r0.OooO00o(), r0.OooO0O0());
        goto L4
    }

    public final void OoooooO(@InterfaceC1993ka Map<K, ? extends V> r3) {
        C4897ooooo0.OooOOOo(r3, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        Iterator<Map.Entry<K, ? extends V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<K, ? extends V> r0 = r4.next();
        o00ooo(r0.getKey(), r0.getValue());
        goto L4
    }

    public final void Ooooooo(@InterfaceC1993ka C1996kd<? extends K, ? extends V>[] r5) {
        C4897ooooo0.OooOOOo(r5, "pairs");
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        C1996kd<? extends K, ? extends V> r2 = r5[r1];
        o00ooo(r2.OooO00o(), r2.OooO0O0());
        r1 = r1 + 1;
        goto L3
    }

    public final void o000oOoO(@InterfaceC1993ka Iterable<? extends K> r2) {
        C4897ooooo0.OooOOOo(r2, C0269OooOOo.OooO0oo);
        Iterator<? extends K> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        o0OoOo0(r3.next());
        goto L4
    }

    public final void o00O0O() {
        long[] r0 = this.OooO00o;
        int r1 = this.OooO0Oo;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L8;
        int r4 = r2 >> 3;
        int r7 = (r2 & 7) << 3;
        if (((r0[r4] >> r7) & 255) != 254) goto L7;
        long[] r5 = this.OooO00o;
        r5[r4] = (128 << r7) | (r5[r4] & (~(255 << r7)));
        int r6 = this.OooO0Oo;
        int r8 = ((r2 - 7) & r6) + (r6 & 7);
        int r9 = r8 >> 3;
        int r10 = (r8 & 7) << 3;
        r5[r9] = ((~(255 << r10)) & r5[r9]) | (128 << r10);
        r3 = r3 + 1;
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        this.OooO0o += r3;
    }

    public final void o00Oo0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Boolean> r15) {
        C4897ooooo0.OooOOOo(r15, "predicate");
        long[] r0 = this.OooO00o;
        int r1 = r0.length - 2;
        if (r1 < 0) goto L18;
        int r3 = 0;
    L5:
        long r4 = r0[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L15;
        if ((255 & r4) >= 128) goto L14;
        int r9 = (r3 << 3) + r8;
        if (r15.Ooooo00(this.OooO0O0[r9], this.OooO0OO[r9]).booleanValue() == false) goto L14;
        o00Ooo(r9);
    L14:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L15:
        if (r6 == 8) goto L16;
        return;
    L16:
        if (r3 == r1) goto L26;
        r3 = r3 + 1;
        goto L5
    L26:
        return;
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final V o00Ooo(int r12) {
        this.OooO0o0--;
        long[] r0 = this.OooO00o;
        int r1 = r12 >> 3;
        int r2 = (r12 & 7) << 3;
        r0[r1] = (r0[r1] & (~(255 << r2))) | (254 << r2);
        int r3 = this.OooO0Oo;
        int r4 = ((r12 - 7) & r3) + (r3 & 7);
        int r5 = r4 >> 3;
        int r6 = (r4 & 7) << 3;
        r0[r5] = (r0[r5] & (~(255 << r6))) | (254 << r6);
        this.OooO0O0[r12] = null;
        Object[] r7 = this.OooO0OO;
        V r8 = (V) r7[r12];
        r7[r12] = null;
        return r8;
    }

    public final void o00o0O(int r22) {
        long[] r1 = this.OooO00o;
        Object[] r2 = this.OooO0O0;
        Object[] r3 = this.OooO0OO;
        int r4 = this.OooO0Oo;
        OoooO0(r22);
        Object[] r5 = this.OooO0O0;
        Object[] r6 = this.OooO0OO;
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L13;
        if (((r1[r8 >> 3] >> ((r8 & 7) << 3)) & 255) >= 128) goto L11;
        Object r9 = r2[r8];
        if (r9 == null) goto L9;
        int r10 = r9.hashCode();
    L10:
        int r11 = r10 * C5431wo.OooOO0;
        int r12 = r11 ^ (r11 << 16);
        int r13 = Oooo0o(r12 >>> 7);
        long r14 = r12 & 127;
        long[] r15 = this.OooO00o;
        int r16 = r13 >> 3;
        int r17 = (r13 & 7) << 3;
        int r20 = r8;
        r15[r16] = (r15[r16] & (~(255 << r17))) | (r14 << r17);
        int r7 = this.OooO0Oo;
        int r18 = ((r13 - 7) & r7) + (r7 & 7);
        int r19 = r18 >> 3;
        int r21 = (r18 & 7) << 3;
        r15[r19] = (r15[r19] & (~(255 << r21))) | (r14 << r21);
        r5[r13] = r9;
        r6[r13] = r3[r20];
    L12:
        r8 = r20 + 1;
        goto L3
    L9:
        r10 = 0;
        goto L10
    L11:
        r20 = r8;
        goto L12
    }

    public final void o00oO0o(int r10, long r11) {
        long[] r0 = this.OooO00o;
        int r1 = r10 >> 3;
        int r2 = (r10 & 7) << 3;
        r0[r1] = (r0[r1] & (~(255 << r2))) | (r11 << r2);
        int r3 = this.OooO0Oo;
        int r12 = ((r10 - 7) & r3) + (r3 & 7);
        int r4 = r12 >> 3;
        int r13 = (r12 & 7) << 3;
        r0[r4] = (r11 << r13) | (r0[r4] & (~(255 << r13)));
    }

    public final void o00ooo(K r3, V r4) {
        int r0 = Oooo0oO(r3);
        if (r0 >= 0) goto L5;
        r0 = ~r0;
    L5:
        this.OooO0O0[r0] = r3;
        this.OooO0OO[r0] = r4;
    }

    @InterfaceC0687Ja
    public final V o0OoOo0(K r14) {
        int r0 = 0;
        if (r14 == null) goto L5;
        int r1 = r14.hashCode();
    L6:
        int r2 = r1 * C5431wo.OooOO0;
        int r3 = r2 ^ (r2 << 16);
        int r4 = r3 & 127;
        int r5 = this.OooO0Oo;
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
        if (r15 >= 0) goto L19;
        return null;
    L19:
        return o00Ooo(r15);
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

    public final int oo000o() {
        int r0 = this.OooO0Oo;
        int r1 = C5431wo.OooOo(C5431wo.OooOoO(this.OooO0o0));
        if (r1 >= r0) goto L6;
        o00o0O(r1);
        return r0 - this.OooO0Oo;
    L6:
        return 0;
    }

    public final boolean ooOO(K r18, V r19) {
        if (r18 == null) goto L5;
        int r3 = r18.hashCode();
    L6:
        int r4 = r3 * C5431wo.OooOO0;
        int r5 = r4 ^ (r4 << 16);
        int r6 = r5 & 127;
        int r7 = this.OooO0Oo;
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
        if (r16 >= 0) goto L19;
    L22:
        return false;
    L19:
        if (C4897ooooo0.OooO0oO(this.OooO0OO[r16], r19) == false) goto L22;
        o00Ooo(r16);
        return true;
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

    public C5588z8(int r2) {
        super(null);
        if (r2 < 0) goto L7;
        OoooO0(C5431wo.OooOoO(r2));
        return;
    L7:
        throw new IllegalArgumentException("Capacity must be a positive value.".toString());
    }

    public /* synthetic */ C5588z8(int r1, int r2, C3469oOO000oo r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 6;
    L5:
        this(r1);
    }
}
