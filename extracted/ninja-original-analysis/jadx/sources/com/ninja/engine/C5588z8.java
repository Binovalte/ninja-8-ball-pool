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

        /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n1726#2,3:1851\n363#3,6:1854\n373#3,3:1861\n376#3,9:1865\n363#3,6:1874\n373#3,3:1881\n376#3,9:1885\n633#3:1894\n634#3:1898\n636#3,2:1900\n638#3,4:1903\n642#3:1910\n643#3:1914\n644#3:1916\n645#3,4:1919\n651#3:1924\n652#3,8:1926\n1826#4:1860\n1688#4:1864\n1826#4:1880\n1688#4:1884\n1605#4,3:1895\n1619#4:1899\n1615#4:1902\n1795#4,3:1907\n1809#4,3:1911\n1733#4:1915\n1721#4:1917\n1715#4:1918\n1728#4:1923\n1818#4:1925\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1\n*L\n1358#1:1851,3\n1376#1:1854,6\n1376#1:1861,3\n1376#1:1865,9\n1398#1:1874,6\n1398#1:1881,3\n1398#1:1885,9\n1413#1:1894\n1413#1:1898\n1413#1:1900,2\n1413#1:1903,4\n1413#1:1910\n1413#1:1914\n1413#1:1916\n1413#1:1919,4\n1413#1:1924\n1413#1:1926,8\n1376#1:1860\n1376#1:1864\n1398#1:1880\n1398#1:1884\n1413#1:1895,3\n1413#1:1899\n1413#1:1902\n1413#1:1907,3\n1413#1:1911,3\n1413#1:1915\n1413#1:1917\n1413#1:1918\n1413#1:1923\n1413#1:1925\n*E\n"})
        public static final class C0153OooO00o implements Set<Map.Entry<K, V>>, InterfaceC4885ooooOOoO {
            public final /* synthetic */ C5588z8<K, V> OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            public static final class C0154OooO00o implements Iterator<Map.Entry<K, V>>, InterfaceC4856oooo0oO {

                @InterfaceC1993ka
                public Iterator<? extends Map.Entry<K, V>> OooOOoo;
                public final /* synthetic */ C5588z8<K, V> OooOo0;
                public int OooOo00 = -1;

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

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0155OooO00o(C5588z8<K, V> c5588z8, C0154OooO00o c0154OooO00o, InterfaceC3787oOo00OOO<? super C0155OooO00o> interfaceC3787oOo00OOO) {
                        super(2, interfaceC3787oOo00OOO);
                        this.OooOooo = c5588z8;
                        this.Oooo000 = c0154OooO00o;
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC1993ka
                    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                        C0155OooO00o c0155OooO00o = new C0155OooO00o(this.OooOooo, this.Oooo000, interfaceC3787oOo00OOO);
                        c0155OooO00o.OooOooO = obj;
                        return c0155OooO00o;
                    }

                    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
                    /* JADX WARN: Code duplicated, block: B:26:0x00bf  */
                    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:14:0x0070). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a7 -> B:20:0x00aa). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00ad -> B:22:0x00ae). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00bf -> B:27:0x00c0). Please report as a decompilation issue!!! */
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
                            Method dump skipped, instruction units count: 201
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C5588z8.OooO00o.C0153OooO00o.C0154OooO00o.C0155OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
                    }

                    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                    @InterfaceC0687Ja
                    /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
                    public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super Map.Entry<K, V>> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                        return ((C0155OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                    }
                }

                public C0154OooO00o(C5588z8<K, V> c5588z8) {
                    this.OooOo0 = c5588z8;
                    this.OooOOoo = C1639fq.OooO00o(new C0155OooO00o(c5588z8, this, null));
                }

                public final int OooO00o() {
                    return this.OooOo00;
                }

                @InterfaceC1993ka
                public final Iterator<Map.Entry<K, V>> OooO0O0() {
                    return this.OooOOoo;
                }

                @Override // java.util.Iterator
                @InterfaceC1993ka
                /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> next() {
                    return this.OooOOoo.next();
                }

                public final void OooO0o0(int i) {
                    this.OooOo00 = i;
                }

                public final void OooO0oO(@InterfaceC1993ka Iterator<? extends Map.Entry<K, V>> it) {
                    C4897ooooo0.OooOOOo(it, "<set-?>");
                    this.OooOOoo = it;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.OooOOoo.hasNext();
                }

                @Override // java.util.Iterator
                public void remove() {
                    int i = this.OooOo00;
                    if (i != -1) {
                        this.OooOo0.o00Ooo(i);
                        this.OooOo00 = -1;
                    }
                }
            }

            public C0153OooO00o(C5588z8<K, V> c5588z8) {
                this.OooOOoo = c5588z8;
            }

            @Override // java.util.Set, java.util.Collection
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public boolean add(@InterfaceC1993ka Map.Entry<K, V> entry) {
                C4897ooooo0.OooOOOo(entry, "element");
                throw new UnsupportedOperationException();
            }

            public boolean OooO0O0(@InterfaceC1993ka Map.Entry<K, V> entry) {
                C4897ooooo0.OooOOOo(entry, "element");
                return C4897ooooo0.OooO0oO(this.OooOOoo.OooOOOo(entry.getKey()), entry.getValue());
            }

            public int OooO0OO() {
                return this.OooOOoo.OooO0o0;
            }

            public boolean OooO0o0(@InterfaceC1993ka Map.Entry<K, V> entry) {
                int iNumberOfTrailingZeros;
                C4897ooooo0.OooOOOo(entry, "element");
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                K key = entry.getKey();
                int iHashCode = (key != null ? key.hashCode() : 0) * C5431wo.OooOO0;
                int i = iHashCode ^ (iHashCode << 16);
                int i2 = i & 127;
                int i3 = c5588z8.OooO0Oo;
                int i4 = (i >>> 7) & i3;
                int i5 = 0;
                loop0: while (true) {
                    long[] jArr = c5588z8.OooO00o;
                    int i6 = i4 >> 3;
                    int i7 = (i4 & 7) << 3;
                    long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
                    long j2 = (((long) i2) * C5431wo.OooOO0O) ^ j;
                    for (long j3 = (~j2) & (j2 - C5431wo.OooOO0O) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                        if (C4897ooooo0.OooO0oO(c5588z8.OooO0O0[iNumberOfTrailingZeros], key)) {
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
                if (iNumberOfTrailingZeros < 0 || !C4897ooooo0.OooO0oO(this.OooOOoo.OooO0OO[iNumberOfTrailingZeros], entry.getValue())) {
                    return false;
                }
                this.OooOOoo.o00Ooo(iNumberOfTrailingZeros);
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(@InterfaceC1993ka Collection<? extends Map.Entry<K, V>> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.OooOOoo.Oooo0OO();
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ boolean contains(Object obj) {
                if (YB.Oooo0(obj)) {
                    return OooO0O0((Map.Entry) obj);
                }
                return false;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!C4897ooooo0.OooO0oO(c5588z8.OooOOOo((K) entry.getKey()), entry.getValue())) {
                        return false;
                    }
                }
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
            public final /* bridge */ boolean remove(Object obj) {
                if (YB.Oooo0(obj)) {
                    return OooO0o0((Map.Entry) obj);
                }
                return false;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                boolean z;
                C4897ooooo0.OooOOOo(collection, "elements");
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                long[] jArr = c5588z8.OooO00o;
                int length = jArr.length - 2;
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
                                    Iterator<? extends Object> it = collection.iterator();
                                    while (it.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it.next();
                                        if (C4897ooooo0.OooO0oO(entry.getKey(), c5588z8.OooO0O0[i4]) && C4897ooooo0.OooO0oO(entry.getValue(), c5588z8.OooO0OO[i4])) {
                                            c5588z8.o00Ooo(i4);
                                            z2 = true;
                                            break;
                                        }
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
                } else {
                    z = false;
                }
                return z;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                boolean z;
                C4897ooooo0.OooOOOo(collection, "elements");
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                long[] jArr = c5588z8.OooO00o;
                int length = jArr.length - 2;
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
                                    Iterator<? extends Object> it = collection.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            c5588z8.o00Ooo(i4);
                                            z2 = true;
                                            break;
                                        }
                                        Map.Entry entry = (Map.Entry) it.next();
                                        if (C4897ooooo0.OooO0oO(entry.getKey(), c5588z8.OooO0O0[i4]) && C4897ooooo0.OooO0oO(entry.getValue(), c5588z8.OooO0OO[i4])) {
                                            break;
                                        }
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
                } else {
                    z = false;
                }
                return z;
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
            public <T> T[] toArray(T[] tArr) {
                C4897ooooo0.OooOOOo(tArr, "array");
                return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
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
                public int OooOo00 = -1;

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

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0157OooO00o(C5588z8<K, V> c5588z8, InterfaceC3787oOo00OOO<? super C0157OooO00o> interfaceC3787oOo00OOO) {
                        super(2, interfaceC3787oOo00OOO);
                        this.OooOoo = c5588z8;
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC1993ka
                    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                        C0157OooO00o c0157OooO00o = new C0157OooO00o(this.OooOoo, interfaceC3787oOo00OOO);
                        c0157OooO00o.OooOoo0 = obj;
                        return c0157OooO00o;
                    }

                    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:21:0x008f A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
                    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:23:0x0095). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0063). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:20:0x008c). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0089 -> B:20:0x008c). Please report as a decompilation issue!!! */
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
                            int r2 = r0.OooOoOO
                            r3 = 0
                            r4 = 8
                            r5 = 1
                            if (r2 == 0) goto L2e
                            if (r2 != r5) goto L26
                            int r2 = r0.OooOoO0
                            int r6 = r0.OooOo
                            long r7 = r0.OooOoO
                            int r9 = r0.OooOo0o
                            int r10 = r0.OooOo0O
                            java.lang.Object r11 = r0.OooOo0
                            long[] r11 = (long[]) r11
                            java.lang.Object r12 = r0.OooOoo0
                            com.ninja.engine.dq r12 = (com.ninja.engine.AbstractC1505dq) r12
                            com.ninja.engine.C1301an.OooOOO(r22)
                            goto L8c
                        L26:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r2)
                            throw r1
                        L2e:
                            com.ninja.engine.C1301an.OooOOO(r22)
                            java.lang.Object r2 = r0.OooOoo0
                            com.ninja.engine.dq r2 = (com.ninja.engine.AbstractC1505dq) r2
                            com.ninja.engine.z8<K, V> r6 = r0.OooOoo
                            long[] r6 = r6.OooO00o
                            int r7 = r6.length
                            int r7 = r7 + (-2)
                            if (r7 < 0) goto L9a
                            r8 = 0
                        L3f:
                            r9 = r6[r8]
                            long r11 = ~r9
                            r13 = 7
                            long r11 = r11 << r13
                            long r11 = r11 & r9
                            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                            long r11 = r11 & r13
                            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                            if (r15 == 0) goto L95
                            int r11 = r8 - r7
                            int r11 = ~r11
                            int r11 = r11 >>> 31
                            int r11 = 8 - r11
                            r12 = r2
                            r2 = 0
                            r18 = r11
                            r11 = r6
                            r6 = r18
                            r19 = r9
                            r10 = r7
                            r9 = r8
                            r7 = r19
                        L63:
                            if (r2 >= r6) goto L8f
                            r13 = 255(0xff, double:1.26E-321)
                            long r13 = r13 & r7
                            r15 = 128(0x80, double:6.3E-322)
                            int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                            if (r17 >= 0) goto L8c
                            int r13 = r9 << 3
                            int r13 = r13 + r2
                            java.lang.Integer r13 = com.ninja.engine.C2971o0oOo000.OooO0o(r13)
                            r0.OooOoo0 = r12
                            r0.OooOo0 = r11
                            r0.OooOo0O = r10
                            r0.OooOo0o = r9
                            r0.OooOoO = r7
                            r0.OooOo = r6
                            r0.OooOoO0 = r2
                            r0.OooOoOO = r5
                            java.lang.Object r13 = r12.OooO00o(r13, r0)
                            if (r13 != r1) goto L8c
                            return r1
                        L8c:
                            long r7 = r7 >> r4
                            int r2 = r2 + r5
                            goto L63
                        L8f:
                            if (r6 != r4) goto L9a
                            r8 = r9
                            r7 = r10
                            r6 = r11
                            r2 = r12
                        L95:
                            if (r8 == r7) goto L9a
                            int r8 = r8 + 1
                            goto L3f
                        L9a:
                            com.ninja.engine.hE r1 = com.ninja.engine.C1736hE.OooO00o
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C5588z8.OooO00o.OooO0O0.C0156OooO00o.C0157OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
                    }

                    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                    @InterfaceC0687Ja
                    /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
                    public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super Integer> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                        return ((C0157OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                    }
                }

                public C0156OooO00o(C5588z8<K, V> c5588z8) {
                    this.OooOo0 = c5588z8;
                    this.OooOOoo = C1639fq.OooO00o(new C0157OooO00o(c5588z8, null));
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.OooOOoo.hasNext();
                }

                @Override // java.util.Iterator
                public K next() {
                    int iIntValue = this.OooOOoo.next().intValue();
                    this.OooOo00 = iIntValue;
                    return (K) this.OooOo0.OooO0O0[iIntValue];
                }

                @Override // java.util.Iterator
                public void remove() {
                    int i = this.OooOo00;
                    if (i >= 0) {
                        this.OooOo0.o00Ooo(i);
                        this.OooOo00 = -1;
                    }
                }
            }

            public OooO0O0(C5588z8<K, V> c5588z8) {
                this.OooOOoo = c5588z8;
            }

            public int OooO00o() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(K k) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(@InterfaceC1993ka Collection<? extends K> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.OooOOoo.Oooo0OO();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object obj) {
                return this.OooOOoo.OooO0oO(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    if (!c5588z8.OooO0oO((K) it.next())) {
                        return false;
                    }
                }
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
            public boolean remove(Object obj) {
                int iNumberOfTrailingZeros;
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                int iHashCode = (obj != null ? obj.hashCode() : 0) * C5431wo.OooOO0;
                int i = iHashCode ^ (iHashCode << 16);
                int i2 = i & 127;
                int i3 = c5588z8.OooO0Oo;
                int i4 = (i >>> 7) & i3;
                int i5 = 0;
                loop0: while (true) {
                    long[] jArr = c5588z8.OooO00o;
                    int i6 = i4 >> 3;
                    int i7 = (i4 & 7) << 3;
                    long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
                    long j2 = (((long) i2) * C5431wo.OooOO0O) ^ j;
                    for (long j3 = (~j2) & (j2 - C5431wo.OooOO0O) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                        if (C4897ooooo0.OooO0oO(c5588z8.OooO0O0[iNumberOfTrailingZeros], obj)) {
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
                if (iNumberOfTrailingZeros < 0) {
                    return false;
                }
                this.OooOOoo.o00Ooo(iNumberOfTrailingZeros);
                return true;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                long[] jArr = c5588z8.OooO00o;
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
                                    if (C3124o0ooooo0.o000o00o(collection, c5588z8.OooO0O0[i4])) {
                                        c5588z8.o00Ooo(i4);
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

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                long[] jArr = c5588z8.OooO00o;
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
                                    if (!C3124o0ooooo0.o000o00o(collection, c5588z8.OooO0O0[i4])) {
                                        c5588z8.o00Ooo(i4);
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

        /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO0OO */
        @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n363#2,6:1871\n373#2,3:1878\n376#2,9:1882\n363#2,6:1891\n373#2,3:1898\n376#2,9:1902\n1826#3:1857\n1688#3:1861\n1826#3:1877\n1688#3:1881\n1826#3:1897\n1688#3:1901\n1726#4,3:1911\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1\n*L\n1546#1:1851,6\n1546#1:1858,3\n1546#1:1862,9\n1557#1:1871,6\n1557#1:1878,3\n1557#1:1882,9\n1567#1:1891,6\n1567#1:1898,3\n1567#1:1902,9\n1546#1:1857\n1546#1:1861\n1557#1:1877\n1557#1:1881\n1567#1:1897\n1567#1:1901\n1577#1:1911,3\n*E\n"})
        public static final class OooO0OO implements Collection<V>, InterfaceC4852oooo0o {
            public final /* synthetic */ C5588z8<K, V> OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.z8$OooO00o$OooO0OO$OooO00o, reason: collision with other inner class name */
            public static final class C0158OooO00o implements Iterator<V>, InterfaceC4856oooo0oO {

                @InterfaceC1993ka
                public final Iterator<Integer> OooOOoo;
                public final /* synthetic */ C5588z8<K, V> OooOo0;
                public int OooOo00 = -1;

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

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0159OooO00o(C5588z8<K, V> c5588z8, InterfaceC3787oOo00OOO<? super C0159OooO00o> interfaceC3787oOo00OOO) {
                        super(2, interfaceC3787oOo00OOO);
                        this.OooOoo = c5588z8;
                    }

                    @Override // com.ninja.engine.AbstractC2685o0O0oooo
                    @InterfaceC1993ka
                    public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                        C0159OooO00o c0159OooO00o = new C0159OooO00o(this.OooOoo, interfaceC3787oOo00OOO);
                        c0159OooO00o.OooOoo0 = obj;
                        return c0159OooO00o;
                    }

                    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
                    /* JADX WARN: Code duplicated, block: B:21:0x008f A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
                    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:23:0x0095). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0063). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:20:0x008c). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0089 -> B:20:0x008c). Please report as a decompilation issue!!! */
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
                            int r2 = r0.OooOoOO
                            r3 = 0
                            r4 = 8
                            r5 = 1
                            if (r2 == 0) goto L2e
                            if (r2 != r5) goto L26
                            int r2 = r0.OooOoO0
                            int r6 = r0.OooOo
                            long r7 = r0.OooOoO
                            int r9 = r0.OooOo0o
                            int r10 = r0.OooOo0O
                            java.lang.Object r11 = r0.OooOo0
                            long[] r11 = (long[]) r11
                            java.lang.Object r12 = r0.OooOoo0
                            com.ninja.engine.dq r12 = (com.ninja.engine.AbstractC1505dq) r12
                            com.ninja.engine.C1301an.OooOOO(r22)
                            goto L8c
                        L26:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r2)
                            throw r1
                        L2e:
                            com.ninja.engine.C1301an.OooOOO(r22)
                            java.lang.Object r2 = r0.OooOoo0
                            com.ninja.engine.dq r2 = (com.ninja.engine.AbstractC1505dq) r2
                            com.ninja.engine.z8<K, V> r6 = r0.OooOoo
                            long[] r6 = r6.OooO00o
                            int r7 = r6.length
                            int r7 = r7 + (-2)
                            if (r7 < 0) goto L9a
                            r8 = 0
                        L3f:
                            r9 = r6[r8]
                            long r11 = ~r9
                            r13 = 7
                            long r11 = r11 << r13
                            long r11 = r11 & r9
                            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                            long r11 = r11 & r13
                            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                            if (r15 == 0) goto L95
                            int r11 = r8 - r7
                            int r11 = ~r11
                            int r11 = r11 >>> 31
                            int r11 = 8 - r11
                            r12 = r2
                            r2 = 0
                            r18 = r11
                            r11 = r6
                            r6 = r18
                            r19 = r9
                            r10 = r7
                            r9 = r8
                            r7 = r19
                        L63:
                            if (r2 >= r6) goto L8f
                            r13 = 255(0xff, double:1.26E-321)
                            long r13 = r13 & r7
                            r15 = 128(0x80, double:6.3E-322)
                            int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                            if (r17 >= 0) goto L8c
                            int r13 = r9 << 3
                            int r13 = r13 + r2
                            java.lang.Integer r13 = com.ninja.engine.C2971o0oOo000.OooO0o(r13)
                            r0.OooOoo0 = r12
                            r0.OooOo0 = r11
                            r0.OooOo0O = r10
                            r0.OooOo0o = r9
                            r0.OooOoO = r7
                            r0.OooOo = r6
                            r0.OooOoO0 = r2
                            r0.OooOoOO = r5
                            java.lang.Object r13 = r12.OooO00o(r13, r0)
                            if (r13 != r1) goto L8c
                            return r1
                        L8c:
                            long r7 = r7 >> r4
                            int r2 = r2 + r5
                            goto L63
                        L8f:
                            if (r6 != r4) goto L9a
                            r8 = r9
                            r7 = r10
                            r6 = r11
                            r2 = r12
                        L95:
                            if (r8 == r7) goto L9a
                            int r8 = r8 + 1
                            goto L3f
                        L9a:
                            com.ninja.engine.hE r1 = com.ninja.engine.C1736hE.OooO00o
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C5588z8.OooO00o.OooO0OO.C0158OooO00o.C0159OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
                    }

                    @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                    @InterfaceC0687Ja
                    /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
                    public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super Integer> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                        return ((C0159OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                    }
                }

                public C0158OooO00o(C5588z8<K, V> c5588z8) {
                    this.OooOo0 = c5588z8;
                    this.OooOOoo = C1639fq.OooO00o(new C0159OooO00o(c5588z8, null));
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.OooOOoo.hasNext();
                }

                @Override // java.util.Iterator
                public V next() {
                    int iIntValue = this.OooOOoo.next().intValue();
                    this.OooOo00 = iIntValue;
                    return (V) this.OooOo0.OooO0OO[iIntValue];
                }

                @Override // java.util.Iterator
                public void remove() {
                    int i = this.OooOo00;
                    if (i >= 0) {
                        this.OooOo0.o00Ooo(i);
                        this.OooOo00 = -1;
                    }
                }
            }

            public OooO0OO(C5588z8<K, V> c5588z8) {
                this.OooOOoo = c5588z8;
            }

            public int OooO00o() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Collection
            public boolean add(V v) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public boolean addAll(@InterfaceC1993ka Collection<? extends V> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                throw new UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public void clear() {
                this.OooOOoo.Oooo0OO();
            }

            @Override // java.util.Collection
            public boolean contains(Object obj) {
                return this.OooOOoo.OooO0oo(obj);
            }

            @Override // java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    if (!c5588z8.OooO0oo((V) it.next())) {
                        return false;
                    }
                }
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
            public boolean remove(Object obj) {
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                long[] jArr = c5588z8.OooO00o;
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
                                    if (C4897ooooo0.OooO0oO(c5588z8.OooO0OO[i4], obj)) {
                                        c5588z8.o00Ooo(i4);
                                        return true;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                            }
                        }
                        if (i != length) {
                            i++;
                        }
                    }
                }
                return false;
            }

            @Override // java.util.Collection
            public boolean removeAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                long[] jArr = c5588z8.OooO00o;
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
                                    if (C3124o0ooooo0.o000o00o(collection, c5588z8.OooO0OO[i4])) {
                                        c5588z8.o00Ooo(i4);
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

            @Override // java.util.Collection
            public boolean retainAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                C5588z8<K, V> c5588z8 = this.OooOOoo;
                long[] jArr = c5588z8.OooO00o;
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
                                    if (!C3124o0ooooo0.o000o00o(collection, c5588z8.OooO0OO[i4])) {
                                        c5588z8.o00Ooo(i4);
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

            @Override // java.util.Collection
            public final /* bridge */ int size() {
                return OooO00o();
            }

            @Override // java.util.Collection
            public Object[] toArray() {
                return C3107o0oooO0O.OooO00o(this);
            }

            @Override // java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                C4897ooooo0.OooOOOo(tArr, "array");
                return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
            }
        }

        public OooO00o() {
            super();
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o
        @InterfaceC1993ka
        public Set<Map.Entry<K, V>> OooO00o() {
            return new C0153OooO00o(C5588z8.this);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o
        @InterfaceC1993ka
        public Set<K> OooO0O0() {
            return new OooO0O0(C5588z8.this);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o
        @InterfaceC1993ka
        public Collection<V> OooO0o0() {
            return new OooO0OO(C5588z8.this);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o, java.util.Map
        public void clear() {
            C5588z8.this.Oooo0OO();
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o, java.util.Map
        @InterfaceC0687Ja
        public V put(K k, V v) {
            return C5588z8.this.OooooOO(k, v);
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o, java.util.Map
        public void putAll(@InterfaceC1993ka Map<? extends K, ? extends V> map) {
            C4897ooooo0.OooOOOo(map, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }

        @Override // com.ninja.engine.AbstractC5373vo.OooO00o, java.util.Map
        @InterfaceC0687Ja
        public V remove(Object obj) {
            return C5588z8.this.o0OoOo0(obj);
        }
    }

    public C5588z8() {
        this(0, 1, null);
    }

    public final void Oooo() {
        this.OooO0o = C5431wo.OooOOOO(OooOOo0()) - this.OooO0o0;
    }

    public final void Oooo0() {
        o00o0O((this.OooO0Oo <= 8 || Long.compare(C5399wD.OooOO0o(C5399wD.OooOO0o((long) this.OooO0o0) * 32) ^ Long.MIN_VALUE, C5399wD.OooOO0o(C5399wD.OooOO0o((long) this.OooO0Oo) * 25) ^ Long.MIN_VALUE) > 0) ? C5431wo.OooOo0o(this.OooO0Oo) : this.OooO0Oo);
    }

    @InterfaceC1993ka
    public final Map<K, V> Oooo0O0() {
        return new OooO00o();
    }

    public final void Oooo0OO() {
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
        C2602o0O000o0.o000Oo0o(this.OooO0OO, null, 0, this.OooO0Oo);
        C2602o0O000o0.o000Oo0o(this.OooO0O0, null, 0, this.OooO0Oo);
        Oooo();
    }

    public final int Oooo0o(int i) {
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

    public final V Oooo0o0(K k, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "computeBlock");
        int iOooo0oO = Oooo0oO(k);
        boolean z = iOooo0oO < 0;
        V vOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(k, z ? null : this.OooO0OO[iOooo0oO]);
        if (z) {
            int i = ~iOooo0oO;
            this.OooO0O0[i] = k;
            this.OooO0OO[i] = vOoooo00;
        } else {
            this.OooO0OO[iOooo0oO] = vOoooo00;
        }
        return vOoooo00;
    }

    @InterfaceC5299ui
    public final int Oooo0oO(K k) {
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
                int iOooo0o = Oooo0o(i2);
                if (this.OooO0o == 0 && ((this.OooO00o[iOooo0o >> 3] >> ((iOooo0o & 7) << 3)) & 255) != 254) {
                    Oooo0();
                    iOooo0o = Oooo0o(i2);
                }
                this.OooO0o0++;
                int i10 = this.OooO0o;
                long[] jArr2 = this.OooO00o;
                int i11 = iOooo0o >> 3;
                long j5 = jArr2[i11];
                int i12 = (iOooo0o & 7) << 3;
                this.OooO0o = i10 - (((j5 >> i12) & 255) == 128 ? 1 : 0);
                jArr2[i11] = (j5 & (~(255 << i12))) | (j2 << i12);
                int i13 = this.OooO0Oo;
                int i14 = ((iOooo0o - 7) & i13) + (i13 & 7);
                int i15 = i14 >> 3;
                int i16 = (i14 & 7) << 3;
                jArr2[i15] = ((~(255 << i16)) & jArr2[i15]) | (j2 << i16);
                return ~iOooo0o;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
            i3 = i9;
        }
    }

    public final V Oooo0oo(K k, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends V> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        V vOooOOOo = OooOOOo(k);
        if (vOooOOOo != null) {
            return vOooOOOo;
        }
        V vOooOO0O = interfaceC4236oo0OO00o.OooOO0O();
        o00ooo(k, vOooOO0O);
        return vOooOO0O;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooO(@InterfaceC1993ka AbstractC5493xo<K> abstractC5493xo) {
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
                        o0OoOo0(objArr[(i << 3) + i3]);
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

    public final void OoooO0(int i) {
        int iMax = i > 0 ? Math.max(7, C5431wo.OooOo(i)) : 0;
        this.OooO0Oo = iMax;
        OoooO00(iMax);
        this.OooO0O0 = new Object[iMax];
        this.OooO0OO = new Object[iMax];
    }

    public final void OoooO00(int i) {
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
        Oooo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooO0O(@InterfaceC1993ka AbstractC4967pb<K> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, C0269OooOOo.OooO0oo);
        Object[] objArr = abstractC4967pb.OooO00o;
        int i = abstractC4967pb.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            o0OoOo0(objArr[i2]);
        }
    }

    public final void OoooOO0(@InterfaceC1993ka InterfaceC1367bq<? extends K> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, C0269OooOOo.OooO0oo);
        Iterator<? extends K> it = interfaceC1367bq.iterator();
        while (it.hasNext()) {
            o0OoOo0(it.next());
        }
    }

    public final void OoooOOO(K k) {
        o0OoOo0(k);
    }

    public final void OoooOOo(@InterfaceC1993ka K[] kArr) {
        C4897ooooo0.OooOOOo(kArr, C0269OooOOo.OooO0oo);
        for (K k : kArr) {
            o0OoOo0(k);
        }
    }

    public final void OoooOo0(@InterfaceC1993ka C1996kd<? extends K, ? extends V> c1996kd) {
        C4897ooooo0.OooOOOo(c1996kd, "pair");
        o00ooo(c1996kd.OooO0o0(), c1996kd.OooO0o());
    }

    public final void OoooOoO(@InterfaceC1993ka AbstractC5373vo<K, V> abstractC5373vo) {
        C4897ooooo0.OooOOOo(abstractC5373vo, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OooooOo(abstractC5373vo);
    }

    public final void OoooOoo(@InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "pairs");
        Oooooo0(interfaceC1367bq);
    }

    public final void Ooooo00(@InterfaceC1993ka Iterable<? extends C1996kd<? extends K, ? extends V>> iterable) {
        C4897ooooo0.OooOOOo(iterable, "pairs");
        Oooooo(iterable);
    }

    public final void Ooooo0o(@InterfaceC1993ka Map<K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        OoooooO(map);
    }

    public final void OooooO0(@InterfaceC1993ka C1996kd<? extends K, ? extends V>[] c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        Ooooooo(c1996kdArr);
    }

    @InterfaceC0687Ja
    public final V OooooOO(K k, V v) {
        int iOooo0oO = Oooo0oO(k);
        if (iOooo0oO < 0) {
            iOooo0oO = ~iOooo0oO;
        }
        Object[] objArr = this.OooO0OO;
        V v2 = (V) objArr[iOooo0oO];
        this.OooO0O0[iOooo0oO] = k;
        objArr[iOooo0oO] = v;
        return v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OooooOo(@InterfaceC1993ka AbstractC5373vo<K, V> abstractC5373vo) {
        C4897ooooo0.OooOOOo(abstractC5373vo, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        Object[] objArr = abstractC5373vo.OooO0O0;
        Object[] objArr2 = abstractC5373vo.OooO0OO;
        long[] jArr = abstractC5373vo.OooO00o;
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
                        o00ooo(objArr[i4], objArr2[i4]);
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

    public final void Oooooo(@InterfaceC1993ka Iterable<? extends C1996kd<? extends K, ? extends V>> iterable) {
        C4897ooooo0.OooOOOo(iterable, "pairs");
        for (C1996kd<? extends K, ? extends V> c1996kd : iterable) {
            o00ooo(c1996kd.OooO00o(), c1996kd.OooO0O0());
        }
    }

    public final void Oooooo0(@InterfaceC1993ka InterfaceC1367bq<? extends C1996kd<? extends K, ? extends V>> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "pairs");
        for (C1996kd<? extends K, ? extends V> c1996kd : interfaceC1367bq) {
            o00ooo(c1996kd.OooO00o(), c1996kd.OooO0O0());
        }
    }

    public final void OoooooO(@InterfaceC1993ka Map<K, ? extends V> map) {
        C4897ooooo0.OooOOOo(map, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO);
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            o00ooo(entry.getKey(), entry.getValue());
        }
    }

    public final void Ooooooo(@InterfaceC1993ka C1996kd<? extends K, ? extends V>[] c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        for (C1996kd<? extends K, ? extends V> c1996kd : c1996kdArr) {
            o00ooo(c1996kd.OooO00o(), c1996kd.OooO0O0());
        }
    }

    public final void o000oOoO(@InterfaceC1993ka Iterable<? extends K> iterable) {
        C4897ooooo0.OooOOOo(iterable, C0269OooOOo.OooO0oo);
        Iterator<? extends K> it = iterable.iterator();
        while (it.hasNext()) {
            o0OoOo0(it.next());
        }
    }

    public final void o00O0O() {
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

    public final void o00Oo0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Boolean> interfaceC4244oo0OO0oo) {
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
                        if (interfaceC4244oo0OO0oo.Ooooo00(this.OooO0O0[i4], this.OooO0OO[i4]).booleanValue()) {
                            o00Ooo(i4);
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

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final V o00Ooo(int i) {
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
        Object[] objArr = this.OooO0OO;
        V v = (V) objArr[i];
        objArr[i] = null;
        return v;
    }

    public final void o00o0O(int i) {
        int i2;
        long[] jArr = this.OooO00o;
        Object[] objArr = this.OooO0O0;
        Object[] objArr2 = this.OooO0OO;
        int i3 = this.OooO0Oo;
        OoooO0(i);
        Object[] objArr3 = this.OooO0O0;
        Object[] objArr4 = this.OooO0OO;
        int i4 = 0;
        while (i4 < i3) {
            if (((jArr[i4 >> 3] >> ((i4 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i4];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * C5431wo.OooOO0;
                int i5 = iHashCode ^ (iHashCode << 16);
                int iOooo0o = Oooo0o(i5 >>> 7);
                long j = i5 & 127;
                long[] jArr2 = this.OooO00o;
                int i6 = iOooo0o >> 3;
                int i7 = (iOooo0o & 7) << 3;
                i2 = i4;
                jArr2[i6] = (jArr2[i6] & (~(255 << i7))) | (j << i7);
                int i8 = this.OooO0Oo;
                int i9 = ((iOooo0o - 7) & i8) + (i8 & 7);
                int i10 = i9 >> 3;
                int i11 = (i9 & 7) << 3;
                jArr2[i10] = (jArr2[i10] & (~(255 << i11))) | (j << i11);
                objArr3[iOooo0o] = obj;
                objArr4[iOooo0o] = objArr2[i2];
            } else {
                i2 = i4;
            }
            i4 = i2 + 1;
        }
    }

    public final void o00oO0o(int i, long j) {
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

    public final void o00ooo(K k, V v) {
        int iOooo0oO = Oooo0oO(k);
        if (iOooo0oO < 0) {
            iOooo0oO = ~iOooo0oO;
        }
        this.OooO0O0[iOooo0oO] = k;
        this.OooO0OO[iOooo0oO] = v;
    }

    @InterfaceC0687Ja
    public final V o0OoOo0(K k) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (k != null ? k.hashCode() : 0) * C5431wo.OooOO0;
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.OooO0Oo;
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
                if (C4897ooooo0.OooO0oO(this.OooO0O0[iNumberOfTrailingZeros], k)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i += 8;
            i5 = i6 + i;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return o00Ooo(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final int oo000o() {
        int i = this.OooO0Oo;
        int iOooOo = C5431wo.OooOo(C5431wo.OooOoO(this.OooO0o0));
        if (iOooOo >= i) {
            return 0;
        }
        o00o0O(iOooOo);
        return i - this.OooO0Oo;
    }

    public final boolean ooOO(K k, V v) {
        int iNumberOfTrailingZeros;
        int iHashCode = (k != null ? k.hashCode() : 0) * C5431wo.OooOO0;
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.OooO0Oo;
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
                if (C4897ooooo0.OooO0oO(this.OooO0O0[iNumberOfTrailingZeros], k)) {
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
        if (iNumberOfTrailingZeros < 0 || !C4897ooooo0.OooO0oO(this.OooO0OO[iNumberOfTrailingZeros], v)) {
            return false;
        }
        o00Ooo(iNumberOfTrailingZeros);
        return true;
    }

    public C5588z8(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        OoooO0(C5431wo.OooOoO(i));
    }

    public /* synthetic */ C5588z8(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 6 : i);
    }
}
