package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.ninja.engine.vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n633#1:1851\n634#1:1855\n636#1,2:1857\n638#1,4:1860\n642#1:1867\n643#1:1871\n644#1:1873\n645#1,4:1876\n651#1:1881\n652#1,8:1883\n633#1:1891\n634#1:1895\n636#1,2:1897\n638#1,4:1900\n642#1:1907\n643#1:1911\n644#1:1913\n645#1,4:1916\n651#1:1921\n652#1,8:1923\n363#1,6:1933\n373#1,3:1940\n376#1,9:1944\n363#1,6:1953\n373#1,3:1960\n376#1,9:1964\n363#1,6:1973\n373#1,3:1980\n376#1,9:1984\n391#1,4:1993\n363#1,6:1997\n373#1,3:2004\n376#1,2:2008\n396#1,2:2010\n379#1,6:2012\n398#1:2018\n391#1,4:2019\n363#1,6:2023\n373#1,3:2030\n376#1,2:2034\n396#1,2:2036\n379#1,6:2038\n398#1:2044\n391#1,4:2045\n363#1,6:2049\n373#1,3:2056\n376#1,2:2060\n396#1,2:2062\n379#1,6:2064\n398#1:2070\n633#1:2071\n634#1:2075\n636#1,2:2077\n638#1,4:2080\n642#1:2087\n643#1:2091\n644#1:2093\n645#1,4:2096\n651#1:2101\n652#1,8:2103\n633#1:2111\n634#1:2115\n636#1,2:2117\n638#1,4:2120\n642#1:2127\n643#1:2131\n644#1:2133\n645#1,4:2136\n651#1:2141\n652#1,8:2143\n418#1,3:2151\n363#1,6:2154\n373#1,3:2161\n376#1,2:2165\n422#1,2:2167\n379#1,6:2169\n424#1:2175\n391#1,4:2176\n363#1,6:2180\n373#1,3:2187\n376#1,2:2191\n396#1,2:2193\n379#1,6:2195\n398#1:2201\n391#1,4:2202\n363#1,6:2206\n373#1,3:2213\n376#1,2:2217\n396#1,2:2219\n379#1,6:2221\n398#1:2227\n391#1,4:2228\n363#1,6:2232\n373#1,3:2239\n376#1,2:2243\n396#1,2:2245\n379#1,6:2247\n398#1:2253\n391#1,4:2254\n363#1,6:2258\n373#1,3:2265\n376#1,2:2269\n396#1,2:2271\n379#1,6:2273\n398#1:2279\n1605#2,3:1852\n1619#2:1856\n1615#2:1859\n1795#2,3:1864\n1809#2,3:1868\n1733#2:1872\n1721#2:1874\n1715#2:1875\n1728#2:1880\n1818#2:1882\n1605#2,3:1892\n1619#2:1896\n1615#2:1899\n1795#2,3:1904\n1809#2,3:1908\n1733#2:1912\n1721#2:1914\n1715#2:1915\n1728#2:1920\n1818#2:1922\n1826#2:1931\n1688#2:1932\n1826#2:1939\n1688#2:1943\n1826#2:1959\n1688#2:1963\n1826#2:1979\n1688#2:1983\n1826#2:2003\n1688#2:2007\n1826#2:2029\n1688#2:2033\n1826#2:2055\n1688#2:2059\n1605#2,3:2072\n1619#2:2076\n1615#2:2079\n1795#2,3:2084\n1809#2,3:2088\n1733#2:2092\n1721#2:2094\n1715#2:2095\n1728#2:2100\n1818#2:2102\n1605#2,3:2112\n1619#2:2116\n1615#2:2119\n1795#2,3:2124\n1809#2,3:2128\n1733#2:2132\n1721#2:2134\n1715#2:2135\n1728#2:2140\n1818#2:2142\n1826#2:2160\n1688#2:2164\n1826#2:2186\n1688#2:2190\n1826#2:2212\n1688#2:2216\n1826#2:2238\n1688#2:2242\n1826#2:2264\n1688#2:2268\n1661#2:2280\n1605#2,3:2281\n1619#2:2284\n1615#2:2285\n1795#2,3:2286\n1809#2,3:2289\n1733#2:2292\n1721#2:2293\n1715#2:2294\n1728#2:2295\n1818#2:2296\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap\n*L\n330#1:1851\n330#1:1855\n330#1:1857,2\n330#1:1860,4\n330#1:1867\n330#1:1871\n330#1:1873\n330#1:1876,4\n330#1:1881\n330#1:1883,8\n340#1:1891\n340#1:1895\n340#1:1897,2\n340#1:1900,4\n340#1:1907\n340#1:1911\n340#1:1913\n340#1:1916,4\n340#1:1921\n340#1:1923,8\n394#1:1933,6\n394#1:1940,3\n394#1:1944,9\n407#1:1953,6\n407#1:1960,3\n407#1:1964,9\n420#1:1973,6\n420#1:1980,3\n420#1:1984,9\n430#1:1993,4\n430#1:1997,6\n430#1:2004,3\n430#1:2008,2\n430#1:2010,2\n430#1:2012,6\n430#1:2018\n440#1:2019,4\n440#1:2023,6\n440#1:2030,3\n440#1:2034,2\n440#1:2036,2\n440#1:2038,6\n440#1:2044\n456#1:2045,4\n456#1:2049,6\n456#1:2056,3\n456#1:2060,2\n456#1:2062,2\n456#1:2064,6\n456#1:2070\n466#1:2071\n466#1:2075\n466#1:2077,2\n466#1:2080,4\n466#1:2087\n466#1:2091\n466#1:2093\n466#1:2096,4\n466#1:2101\n466#1:2103,8\n472#1:2111\n472#1:2115\n472#1:2117,2\n472#1:2120,4\n472#1:2127\n472#1:2131\n472#1:2133\n472#1:2136,4\n472#1:2141\n472#1:2143,8\n479#1:2151,3\n479#1:2154,6\n479#1:2161,3\n479#1:2165,2\n479#1:2167,2\n479#1:2169,6\n479#1:2175\n506#1:2176,4\n506#1:2180,6\n506#1:2187,3\n506#1:2191,2\n506#1:2193,2\n506#1:2195,6\n506#1:2201\n533#1:2202,4\n533#1:2206,6\n533#1:2213,3\n533#1:2217,2\n533#1:2219,2\n533#1:2221,6\n533#1:2227\n562#1:2228,4\n562#1:2232,6\n562#1:2239,3\n562#1:2243,2\n562#1:2245,2\n562#1:2247,6\n562#1:2253\n588#1:2254,4\n588#1:2258,6\n588#1:2265,3\n588#1:2269,2\n588#1:2271,2\n588#1:2273,6\n588#1:2279\n330#1:1852,3\n330#1:1856\n330#1:1859\n330#1:1864,3\n330#1:1868,3\n330#1:1872\n330#1:1874\n330#1:1875\n330#1:1880\n330#1:1882\n340#1:1892,3\n340#1:1896\n340#1:1899\n340#1:1904,3\n340#1:1908,3\n340#1:1912\n340#1:1914\n340#1:1915\n340#1:1920\n340#1:1922\n368#1:1931\n375#1:1932\n394#1:1939\n394#1:1943\n407#1:1959\n407#1:1963\n420#1:1979\n420#1:1983\n430#1:2003\n430#1:2007\n440#1:2029\n440#1:2033\n456#1:2055\n456#1:2059\n466#1:2072,3\n466#1:2076\n466#1:2079\n466#1:2084,3\n466#1:2088,3\n466#1:2092\n466#1:2094\n466#1:2095\n466#1:2100\n466#1:2102\n472#1:2112,3\n472#1:2116\n472#1:2119\n472#1:2124,3\n472#1:2128,3\n472#1:2132\n472#1:2134\n472#1:2135\n472#1:2140\n472#1:2142\n479#1:2160\n479#1:2164\n506#1:2186\n506#1:2190\n533#1:2212\n533#1:2216\n562#1:2238\n562#1:2242\n588#1:2264\n588#1:2268\n605#1:2280\n633#1:2281,3\n634#1:2284\n637#1:2285\n641#1:2286,3\n642#1:2289,3\n643#1:2292\n644#1:2293\n644#1:2294\n648#1:2295\n651#1:2296\n*E\n"})
public abstract class AbstractC5373vo<K, V> {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public long[] OooO00o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public Object[] OooO0O0;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public Object[] OooO0OO;

    @InterfaceC4816oooOoo0
    public int OooO0Oo;

    @InterfaceC4816oooOoo0
    public int OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.vo$OooO00o */
    public class OooO00o implements Map<K, V>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ AbstractC5373vo<K, V> OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.vo$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$entries$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1850:1\n1726#2,3:1851\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$entries$1\n*L\n712#1:1851,3\n*E\n"})
        public static final class C0148OooO00o implements Set<Map.Entry<? extends K, ? extends V>>, InterfaceC4855oooo0o0o {
            public final /* synthetic */ AbstractC5373vo<K, V> OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.vo$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$entries$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n1826#3:1857\n1688#3:1861\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$entries$1$iterator$1\n*L\n699#1:1851,6\n699#1:1858,3\n699#1:1862,9\n699#1:1857\n699#1:1861\n*E\n"})
            @InterfaceC3445oO0oooO0(c = "androidx.collection.ScatterMap$MapWrapper$entries$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0O}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
            public static final class C0149OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super Map.Entry<? extends K, ? extends V>>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                public int OooOo;
                public Object OooOo0;
                public Object OooOo0O;
                public int OooOo0o;
                public int OooOoO;
                public int OooOoO0;
                public long OooOoOO;
                public /* synthetic */ Object OooOoo;
                public int OooOoo0;
                public final /* synthetic */ AbstractC5373vo<K, V> OooOooO;

                public C0149OooO00o(AbstractC5373vo<K, V> r1, InterfaceC3787oOo00OOO<? super C0149OooO00o> r2) {
                    this.OooOooO = r1;
                    super(2, r2);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                    C0149OooO00o r0 = new C0149OooO00o(this.OooOooO, r4);
                    r0.OooOoo = r3;
                    return r0;
                }

                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:14:0x0067). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0070 -> B:20:0x009b). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0098 -> B:20:0x009b). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ab -> B:25:0x00ad). Please report as a decompilation issue!!! */
                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC0687Ja
                public final Object Oooo00O(@InterfaceC1993ka Object r23) {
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
                    AbstractC5373vo<K, V> r12 = (AbstractC5373vo) this.OooOo0;
                    AbstractC1505dq r13 = (AbstractC1505dq) this.OooOoo;
                    C1301an.OooOOO(r23);
                L20:
                    r7 = r7 >> 8;
                    r3 = r3 + 1;
                L14:
                    if (r3 >= r6) goto L22;
                    if ((255 & r7) >= 128) goto L20;
                    int r14 = (r9 << 3) + r3;
                    E0 r15 = new E0(r12.OooO0O0[r14], r12.OooO0OO[r14]);
                    this.OooOoo = r13;
                    this.OooOo0 = r12;
                    this.OooOo0O = r11;
                    this.OooOo0o = r10;
                    this.OooOo = r9;
                    this.OooOoOO = r7;
                    this.OooOoO0 = r6;
                    this.OooOoO = r3;
                    this.OooOoo0 = 1;
                    if (r13.OooO00o(r15, this) != r1) goto L20;
                    return r1;
                L22:
                    if (r6 != 8) goto L28;
                    int r8 = r10;
                    long[] r16 = r11;
                    AbstractC5373vo<K, V> r17 = r12;
                    AbstractC1505dq r4 = r13;
                L25:
                    if (r9 == r8) goto L28;
                    r9 = r9 + 1;
                L11:
                    long r18 = r16[r9];
                    if (((((~r18) << 7) & r18) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L25;
                    r13 = r4;
                    r3 = 0;
                    r12 = r17;
                    r6 = 8 - ((~(r9 - r8)) >>> 31);
                    r11 = r16;
                    r10 = r8;
                    r7 = r18;
                L28:
                    return C1736hE.OooO00o;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L8:
                    C1301an.OooOOO(r23);
                    r4 = (AbstractC1505dq) this.OooOoo;
                    r17 = this.OooOooO;
                    r16 = r17.OooO00o;
                    r8 = r16.length - 2;
                    if (r8 < 0) goto L28;
                    r9 = 0;
                    goto L11
                }

                @InterfaceC0687Ja
                public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super Map.Entry<? extends K, ? extends V>> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return ((C0149OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return Oooo0oo((AbstractC1505dq) r1, r2);
                }
            }

            public C0148OooO00o(AbstractC5373vo<K, V> r1) {
                this.OooOOoo = r1;
            }

            public boolean OooO00o(Map.Entry<? extends K, ? extends V> r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            public boolean OooO0O0(@InterfaceC1993ka Map.Entry<? extends K, ? extends V> r3) {
                C4897ooooo0.OooOOOo(r3, "element");
                return C4897ooooo0.OooO0oO(this.OooOOoo.OooOOOo(r3.getKey()), r3.getValue());
            }

            public int OooO0OO() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Set, java.util.Collection
            public /* bridge */ /* synthetic */ boolean add(Object r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection<? extends Map.Entry<? extends K, ? extends V>> r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ boolean contains(Object r2) {
                if ((r2 instanceof Map.Entry) == true) goto L7;
                return false;
            L7:
                return OooO0O0((Map.Entry) r2);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> r5) {
                C4897ooooo0.OooOOOo(r5, "elements");
                Collection<? extends Object> r6 = r5;
                AbstractC5373vo<K, V> r0 = this.OooOOoo;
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
                return C1581eq.OooO00o(new C0149OooO00o(this.OooOOoo, null));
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

        /* JADX INFO: renamed from: com.ninja.engine.vo$OooO00o$OooO0O0 */
        @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$keys$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1850:1\n1726#2,3:1851\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$keys$1\n*L\n731#1:1851,3\n*E\n"})
        public static final class OooO0O0 implements Set<K>, InterfaceC4855oooo0o0o {
            public final /* synthetic */ AbstractC5373vo<K, V> OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.vo$OooO00o$OooO0O0$OooO00o, reason: collision with other inner class name */
            @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$keys$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n405#2,3:1851\n363#2,6:1854\n373#2,3:1861\n376#2,2:1865\n409#2,2:1867\n379#2,6:1869\n411#2:1875\n1826#3:1860\n1688#3:1864\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$keys$1$iterator$1\n*L\n725#1:1851,3\n725#1:1854,6\n725#1:1861,3\n725#1:1865,2\n725#1:1867,2\n725#1:1869,6\n725#1:1875\n725#1:1860\n725#1:1864\n*E\n"})
            @InterfaceC3445oO0oooO0(c = "androidx.collection.ScatterMap$MapWrapper$keys$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {726}, m = "invokeSuspend", n = {"$this$iterator", "k$iv", "m$iv$iv", "lastIndex$iv$iv", "i$iv$iv", "slot$iv$iv", "bitCount$iv$iv", "j$iv$iv"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
            public static final class C0150OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super K>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                public int OooOo;
                public Object OooOo0;
                public Object OooOo0O;
                public int OooOo0o;
                public int OooOoO;
                public int OooOoO0;
                public long OooOoOO;
                public /* synthetic */ Object OooOoo;
                public int OooOoo0;
                public final /* synthetic */ AbstractC5373vo<K, V> OooOooO;

                public C0150OooO00o(AbstractC5373vo<K, V> r1, InterfaceC3787oOo00OOO<? super C0150OooO00o> r2) {
                    this.OooOooO = r1;
                    super(2, r2);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                    C0150OooO00o r0 = new C0150OooO00o(this.OooOooO, r4);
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
                    AbstractC5373vo<K, V> r18 = this.OooOooO;
                    r15 = r18.OooO0O0;
                    r14 = r18.OooO00o;
                    r8 = r14.length - 2;
                    if (r8 < 0) goto L26;
                    r9 = 0;
                    goto L11
                }

                @InterfaceC0687Ja
                public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super K> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return ((C0150OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return Oooo0oo((AbstractC1505dq) r1, r2);
                }
            }

            public OooO0O0(AbstractC5373vo<K, V> r1) {
                this.OooOOoo = r1;
            }

            public int OooO00o() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(K r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection<? extends K> r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object r2) {
                return this.OooOOoo.OooO0oO(r2);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> r4) {
                C4897ooooo0.OooOOOo(r4, "elements");
                Collection<? extends Object> r5 = r4;
                AbstractC5373vo<K, V> r0 = this.OooOOoo;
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
                return C1581eq.OooO00o(new C0150OooO00o(this.OooOOoo, null));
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

        /* JADX INFO: renamed from: com.ninja.engine.vo$OooO00o$OooO0OO */
        @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$values$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1850:1\n1726#2,3:1851\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$values$1\n*L\n749#1:1851,3\n*E\n"})
        public static final class OooO0OO implements Collection<V>, InterfaceC4855oooo0o0o {
            public final /* synthetic */ AbstractC5373vo<K, V> OooOOoo;

            /* JADX INFO: renamed from: com.ninja.engine.vo$OooO00o$OooO0OO$OooO00o, reason: collision with other inner class name */
            @InterfaceC1585eu({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$values$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n418#2,3:1851\n363#2,6:1854\n373#2,3:1861\n376#2,2:1865\n422#2,2:1867\n379#2,6:1869\n424#2:1875\n1826#3:1860\n1688#3:1864\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$values$1$iterator$1\n*L\n743#1:1851,3\n743#1:1854,6\n743#1:1861,3\n743#1:1865,2\n743#1:1867,2\n743#1:1869,6\n743#1:1875\n743#1:1860\n743#1:1864\n*E\n"})
            @InterfaceC3445oO0oooO0(c = "androidx.collection.ScatterMap$MapWrapper$values$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {744}, m = "invokeSuspend", n = {"$this$iterator", "v$iv", "m$iv$iv", "lastIndex$iv$iv", "i$iv$iv", "slot$iv$iv", "bitCount$iv$iv", "j$iv$iv"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
            public static final class C0151OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super V>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
                public int OooOo;
                public Object OooOo0;
                public Object OooOo0O;
                public int OooOo0o;
                public int OooOoO;
                public int OooOoO0;
                public long OooOoOO;
                public /* synthetic */ Object OooOoo;
                public int OooOoo0;
                public final /* synthetic */ AbstractC5373vo<K, V> OooOooO;

                public C0151OooO00o(AbstractC5373vo<K, V> r1, InterfaceC3787oOo00OOO<? super C0151OooO00o> r2) {
                    this.OooOooO = r1;
                    super(2, r2);
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
                    C0151OooO00o r0 = new C0151OooO00o(this.OooOooO, r4);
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
                    AbstractC5373vo<K, V> r18 = this.OooOooO;
                    r15 = r18.OooO0OO;
                    r14 = r18.OooO00o;
                    r8 = r14.length - 2;
                    if (r8 < 0) goto L26;
                    r9 = 0;
                    goto L11
                }

                @InterfaceC0687Ja
                public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super V> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return ((C0151OooO00o) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                public /* bridge */ /* synthetic */ Object Ooooo00(Object r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
                    return Oooo0oo((AbstractC1505dq) r1, r2);
                }
            }

            public OooO0OO(AbstractC5373vo<K, V> r1) {
                this.OooOOoo = r1;
            }

            public int OooO00o() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Collection
            public boolean add(V r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean addAll(Collection<? extends V> r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public void clear() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean contains(Object r2) {
                return this.OooOOoo.OooO0oo(r2);
            }

            @Override // java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> r4) {
                C4897ooooo0.OooOOOo(r4, "elements");
                Collection<? extends Object> r5 = r4;
                AbstractC5373vo<K, V> r0 = this.OooOOoo;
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
                return C1581eq.OooO00o(new C0151OooO00o(this.OooOOoo, null));
            }

            @Override // java.util.Collection
            public boolean remove(Object r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean removeAll(Collection<? extends Object> r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean removeIf(Predicate<? super V> r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean retainAll(Collection<? extends Object> r2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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

        public OooO00o(AbstractC5373vo r1) {
            this.OooOOoo = r1;
        }

        @InterfaceC1993ka
        public Set<Map.Entry<K, V>> OooO00o() {
            return new C0148OooO00o(this.OooOOoo);
        }

        @InterfaceC1993ka
        public Set<K> OooO0O0() {
            return new OooO0O0(this.OooOOoo);
        }

        public int OooO0OO() {
            return this.OooOOoo.OooO0o0;
        }

        @InterfaceC1993ka
        public Collection<V> OooO0o0() {
            return new OooO0OO(this.OooOOoo);
        }

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V compute(K r1, BiFunction<? super K, ? super V, ? extends V> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V computeIfAbsent(K r1, Function<? super K, ? extends V> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V computeIfPresent(K r1, BiFunction<? super K, ? super V, ? extends V> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean containsKey(Object r2) {
            return this.OooOOoo.OooO0oO(r2);
        }

        @Override // java.util.Map
        public boolean containsValue(Object r2) {
            return this.OooOOoo.OooO0oo(r2);
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
            return OooO00o();
        }

        @Override // java.util.Map
        @InterfaceC0687Ja
        public V get(Object r2) {
            return this.OooOOoo.OooOOOo(r2);
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.OooOOoo.OooOo();
        }

        @Override // java.util.Map
        public final /* bridge */ Set<K> keySet() {
            return OooO0O0();
        }

        @Override // java.util.Map
        public V merge(K r1, V r2, BiFunction<? super V, ? super V, ? extends V> r3) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V put(K r1, V r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V putIfAbsent(K r1, V r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V remove(Object r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V replace(K r1, V r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super K, ? super V, ? extends V> r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ int size() {
            return OooO0OO();
        }

        @Override // java.util.Map
        public final /* bridge */ Collection<V> values() {
            return OooO0o0();
        }

        @Override // java.util.Map
        public boolean remove(Object r1, Object r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean replace(K r1, V r2, V r3) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public AbstractC5373vo() {
        this.OooO00o = C5431wo.OooO0o0;
        Object[] r0 = C4554ooOOOOoO.OooO0OO;
        this.OooO0O0 = r0;
        this.OooO0OO = r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String Oooo00O(AbstractC5373vo r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, InterfaceC4244oo0OO0oo r10, int r11, Object r12) {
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
        InterfaceC4244oo0OO0oo r3 = r10;
        return r4.Oooo000(r5, r13, r0, r1, r2, r3);
    L17:
        r1 = r8;
        goto L19
    L9:
        r13 = r6;
        goto L11
    L27:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final int OooO() {
        return OooOo0O();
    }

    public final boolean OooO00o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Boolean> r19) {
        C4897ooooo0.OooOOOo(r19, "predicate");
        Object[] r2 = this.OooO0O0;
        Object[] r3 = this.OooO0OO;
        long[] r4 = this.OooO00o;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L18;
        int r7 = 0;
    L5:
        long r8 = r4[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r10 = 8 - ((~(r7 - r5)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L15;
        if ((255 & r8) >= 128) goto L14;
        int r13 = (r7 << 3) + r12;
        if (r19.Ooooo00(r2[r13], r3[r13]).booleanValue() == true) goto L14;
        return false;
    L14:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L15:
        if (r10 == 8) goto L16;
        return true;
    L16:
        if (r7 == r5) goto L26;
        r7 = r7 + 1;
        goto L5
    L26:
        return true;
    L18:
        return true;
    }

    public final boolean OooO0O0() {
        if (this.OooO0o0 == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean OooO0OO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Boolean> r19) {
        C4897ooooo0.OooOOOo(r19, "predicate");
        Object[] r2 = this.OooO0O0;
        Object[] r3 = this.OooO0OO;
        long[] r4 = this.OooO00o;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L19;
        int r7 = 0;
    L5:
        long r8 = r4[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L17;
        int r10 = 8 - ((~(r7 - r5)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L16;
        if ((255 & r8) >= 128) goto L15;
        int r13 = (r7 << 3) + r12;
        if (r19.Ooooo00(r2[r13], r3[r13]).booleanValue() == false) goto L15;
        return true;
    L15:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L16:
        if (r10 != 8) goto L19;
    L17:
        if (r7 == r5) goto L19;
        r7 = r7 + 1;
    L19:
        return false;
    }

    @InterfaceC1993ka
    public final String OooO0Oo() {
        StringBuilder r0 = new StringBuilder();
        r0.append('{');
        r0.append("metadata=[");
        int r1 = OooOOo0();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L14;
        long r5 = (this.OooO00o[r3 >> 3] >> ((r3 & 7) << 3)) & 255;
        if (r5 != 128) goto L10;
        String r6 = "Empty";
    L8:
        r0.append(r6);
    L13:
        r0.append(", ");
        r3 = r3 + 1;
        goto L4
    L10:
        if (r5 != 254) goto L12;
        r6 = "Deleted";
        goto L8
    L12:
        r0.append(r5);
        goto L13
    L14:
        r0.append("], ");
        r0.append("keys=[");
        int r4 = this.OooO0O0.length;
        int r7 = 0;
    L15:
        if (r7 >= r4) goto L17;
        r0.append(this.OooO0O0[r7]);
        r0.append(", ");
        r7 = r7 + 1;
        goto L15
    L17:
        r0.append("], ");
        r0.append("values=[");
        int r8 = this.OooO0OO.length;
    L18:
        if (r2 >= r8) goto L20;
        r0.append(this.OooO0OO[r2]);
        r0.append(", ");
        r2 = r2 + 1;
        goto L18
    L20:
        r0.append("]");
        r0.append('}');
        String r9 = r0.toString();
        C4897ooooo0.OooOOOO(r9, "StringBuilder().apply(builderAction).toString()");
        return r9;
    }

    public final boolean OooO0o(K r18) {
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

    @InterfaceC1993ka
    public final Map<K, V> OooO0o0() {
        return new OooO00o(this);
    }

    public final boolean OooO0oO(K r18) {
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

    public final boolean OooO0oo(V r17) {
        Object[] r1 = this.OooO0OO;
        long[] r2 = this.OooO00o;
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
        if (C4897ooooo0.OooO0oO(r17, r1[(r5 << 3) + r10]) == false) goto L16;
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

    public final int OooOO0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Boolean> r20) {
        C4897ooooo0.OooOOOo(r20, "predicate");
        Object[] r2 = this.OooO0O0;
        Object[] r3 = this.OooO0OO;
        long[] r4 = this.OooO00o;
        int r5 = r4.length - 2;
        int r6 = 0;
        if (r5 < 0) goto L20;
        int r7 = 0;
        int r8 = 0;
    L5:
        long r9 = r4[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r11 = 8 - ((~(r7 - r5)) >>> 31);
        int r13 = 0;
    L8:
        if (r13 >= r11) goto L15;
        if ((255 & r9) >= 128) goto L14;
        int r14 = (r7 << 3) + r13;
        if (r20.Ooooo00(r2[r14], r3[r14]).booleanValue() == false) goto L14;
        r8 = r8 + 1;
    L14:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L8
    L15:
        if (r11 == 8) goto L16;
        return r8;
    L16:
        if (r7 == r5) goto L18;
        r7 = r7 + 1;
        goto L5
    L18:
        r6 = r8;
    L20:
        return r6;
    }

    public final int OooOO0O(K r14) {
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

    public final void OooOO0o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, C1736hE> r19) {
        C4897ooooo0.OooOOOo(r19, "block");
        Object[] r2 = this.OooO0O0;
        Object[] r3 = this.OooO0OO;
        long[] r4 = this.OooO00o;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L16;
        int r7 = 0;
    L5:
        long r8 = r4[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r10 = 8 - ((~(r7 - r5)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L13;
        if ((255 & r8) >= 128) goto L12;
        int r13 = (r7 << 3) + r12;
        r19.Ooooo00(r2[r13], r3[r13]);
    L12:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L13:
        if (r10 == 8) goto L14;
        return;
    L14:
        if (r7 == r5) goto L23;
        r7 = r7 + 1;
        goto L5
    L23:
        return;
    }

    public final void OooOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super K, C1736hE> r18) {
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

    public final void OooOOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super V, C1736hE> r18) {
        C4897ooooo0.OooOOOo(r18, "block");
        Object[] r2 = this.OooO0OO;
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

    @InterfaceC0687Ja
    public final V OooOOOo(K r14) {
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
        if (r15 >= 0) goto L25;
        return null;
    L25:
        return (V) this.OooO0OO[r15];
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

    public final int OooOOo0() {
        return this.OooO0Oo;
    }

    public final boolean OooOo() {
        if (this.OooO0o0 != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final V OooOo0(K r2, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends V> r3) {
        C4897ooooo0.OooOOOo(r3, "defaultValue");
        V r4 = OooOOOo(r2);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return r3.OooOO0O();
    }

    public final V OooOo00(K r14, V r15) {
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
        int r16 = ((Long.numberOfTrailingZeros(r13) >> 3) + r7) & r5;
        if (C4897ooooo0.OooO0oO(this.OooO0O0[r16], r14) == true) goto L17;
        r13 = r13 & (r13 - 1);
    L17:
        if (r16 >= 0) goto L19;
        return r15;
    L19:
        return (V) this.OooO0OO[r16];
    L15:
        if (((r11 & ((~r11) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r0 = r0 + 8;
        r6 = r7 + r0;
        goto L7
    L16:
        r16 = -1;
        goto L17
    L5:
        r1 = 0;
        goto L6
    }

    public final int OooOo0O() {
        return this.OooO0o0;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoO() {
        return Oooo00O(this, null, null, null, 0, null, null, 63, null);
    }

    public final boolean OooOoO0() {
        if (this.OooO0o0 == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoOO(@InterfaceC1993ka CharSequence r11) {
        C4897ooooo0.OooOOOo(r11, "separator");
        return Oooo00O(this, r11, null, null, 0, null, null, 62, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoo(@InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12, @InterfaceC1993ka CharSequence r13) {
        C4897ooooo0.OooOOOo(r11, "separator");
        C4897ooooo0.OooOOOo(r12, "prefix");
        C4897ooooo0.OooOOOo(r13, "postfix");
        return Oooo00O(this, r11, r12, r13, 0, null, null, 56, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoo0(@InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12) {
        C4897ooooo0.OooOOOo(r11, "separator");
        C4897ooooo0.OooOOOo(r12, "prefix");
        return Oooo00O(this, r11, r12, null, 0, null, null, 60, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooO(@InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12, @InterfaceC1993ka CharSequence r13, int r14) {
        C4897ooooo0.OooOOOo(r11, "separator");
        C4897ooooo0.OooOOOo(r12, "prefix");
        C4897ooooo0.OooOOOo(r13, "postfix");
        return Oooo00O(this, r11, r12, r13, r14, null, null, 48, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooo(@InterfaceC1993ka CharSequence r11, @InterfaceC1993ka CharSequence r12, @InterfaceC1993ka CharSequence r13, int r14, @InterfaceC1993ka CharSequence r15) {
        C4897ooooo0.OooOOOo(r11, "separator");
        C4897ooooo0.OooOOOo(r12, "prefix");
        C4897ooooo0.OooOOOo(r13, "postfix");
        C4897ooooo0.OooOOOo(r15, "truncated");
        return Oooo00O(this, r11, r12, r13, r14, r15, null, 32, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo000(@InterfaceC1993ka CharSequence r23, @InterfaceC1993ka CharSequence r24, @InterfaceC1993ka CharSequence r25, int r26, @InterfaceC1993ka CharSequence r27, @InterfaceC0687Ja InterfaceC4244oo0OO0oo<? super K, ? super V, ? extends CharSequence> r28) {
        C4897ooooo0.OooOOOo(r23, "separator");
        C4897ooooo0.OooOOOo(r24, "prefix");
        C4897ooooo0.OooOOOo(r25, "postfix");
        C4897ooooo0.OooOOOo(r27, "truncated");
        StringBuilder r6 = new StringBuilder();
        r6.append(r24);
        Object[] r2 = this.OooO0O0;
        Object[] r7 = this.OooO0OO;
        long[] r8 = this.OooO00o;
        int r9 = r8.length - 2;
        if (r9 < 0) goto L29;
        int r11 = 0;
        int r12 = 0;
    L5:
        long r13 = r8[r11];
        int r15 = r11;
        if (((((~r13) << 7) & r13) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r10 = 8 - ((~(r15 - r9)) >>> 31);
        int r14 = 0;
    L8:
        if (r14 >= r10) goto L23;
        if ((r13 & 255) >= 128) goto L22;
        int r17 = (r15 << 3) + r14;
        Object r0 = r2[r17];
        Object r3 = r7[r17];
        if (r12 == r26) goto L13;
        if (r12 == 0) goto L16;
        r6.append(r23);
    L16:
        if (r28 != null) goto L18;
        r6.append(r0);
        r6.append('=');
        r6.append(r3);
    L19:
        r12 = r12 + 1;
        goto L22
    L18:
        r6.append(r28.Ooooo00(r0, r3));
        goto L19
    L13:
        r6.append(r27);
    L30:
        String r1 = r6.toString();
        C4897ooooo0.OooOOOO(r1, "StringBuilder().apply(builderAction).toString()");
        return r1;
    L22:
        r13 = r13 >> 8;
        r14 = r14 + 1;
        r7 = r7;
        r2 = r2;
        goto L8
    L23:
        Object[] r18 = r2;
        Object[] r19 = r7;
        if (r10 != 8) goto L29;
    L27:
        if (r15 == r9) goto L29;
        r11 = r15 + 1;
        r7 = r19;
        r2 = r18;
        goto L5
    L26:
        r18 = r2;
        r19 = r7;
    L29:
        r6.append(r25);
        goto L30
    }

    public final boolean Oooo00o() {
        if (this.OooO0o0 != 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(@InterfaceC0687Ja Object r20) {
        if (r20 != this) goto L6;
        return true;
    L6:
        if ((r20 instanceof AbstractC5373vo) == true) goto L8;
        return false;
    L8:
        AbstractC5373vo r1 = (AbstractC5373vo) r20;
        if (r1.OooOo0O() == OooOo0O()) goto L11;
        return false;
    L11:
        Object[] r3 = this.OooO0O0;
        Object[] r5 = this.OooO0OO;
        long[] r6 = this.OooO00o;
        int r7 = r6.length - 2;
        if (r7 < 0) goto L34;
        int r8 = 0;
    L14:
        long r9 = r6[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L32;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
        int r13 = 0;
    L17:
        if (r13 >= r11) goto L31;
        if ((255 & r9) >= 128) goto L30;
        int r14 = (r8 << 3) + r13;
        Object r15 = r3[r14];
        Object r16 = r5[r14];
        if (r16 != null) goto L28;
        if (r1.OooOOOo(r15) != null) goto L26;
        if (r1.OooO0oO(r15) == true) goto L30;
    L26:
        return false;
    L28:
        if (C4897ooooo0.OooO0oO(r16, r1.OooOOOo(r15)) == true) goto L30;
        return false;
    L30:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L17
    L31:
        if (r11 != 8) goto L34;
    L32:
        if (r8 == r7) goto L34;
        r8 = r8 + 1;
    L34:
        return true;
    }

    public int hashCode() {
        Object[] r1 = this.OooO0O0;
        Object[] r2 = this.OooO0OO;
        long[] r3 = this.OooO00o;
        int r4 = r3.length - 2;
        int r5 = 0;
        if (r4 < 0) goto L25;
        int r6 = 0;
        int r7 = 0;
    L5:
        long r8 = r3[r6];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L21;
        int r10 = 8 - ((~(r6 - r4)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L20;
        if ((255 & r8) >= 128) goto L19;
        int r13 = (r6 << 3) + r12;
        Object r14 = r1[r13];
        Object r15 = r2[r13];
        if (r14 == null) goto L14;
        int r16 = r14.hashCode();
    L15:
        if (r15 == null) goto L17;
        int r17 = r15.hashCode();
    L18:
        r7 = r7 + (r17 ^ r16);
        goto L19
    L17:
        r17 = 0;
        goto L18
    L14:
        r16 = 0;
    L19:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L20:
        if (r10 == 8) goto L21;
        return r7;
    L21:
        if (r6 == r4) goto L23;
        r6 = r6 + 1;
        goto L5
    L23:
        r5 = r7;
    L25:
        return r5;
    }

    @InterfaceC1993ka
    public String toString() {
        if (OooOo() == false) goto L6;
        return "{}";
    L6:
        StringBuilder r1 = new StringBuilder();
        r1.append('{');
        Object[] r2 = this.OooO0O0;
        Object[] r3 = this.OooO0OO;
        long[] r4 = this.OooO00o;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L28;
        int r7 = 0;
        int r8 = 0;
    L9:
        long r9 = r4[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r11 = 8 - ((~(r7 - r5)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L25;
        if ((255 & r9) >= 128) goto L24;
        int r14 = (r7 << 3) + r13;
        Object r15 = r2[r14];
        Object r16 = r3[r14];
        if (r15 != this) goto L18;
        r15 = "(this)";
    L18:
        r1.append(r15);
        r1.append("=");
        if (r16 != this) goto L21;
        r16 = "(this)";
    L21:
        r1.append(r16);
        r8 = r8 + 1;
        if (r8 >= this.OooO0o0) goto L24;
        r1.append(',');
        r1.append(' ');
    L24:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L12
    L25:
        if (r11 != 8) goto L28;
    L26:
        if (r7 == r5) goto L28;
        r7 = r7 + 1;
    L28:
        r1.append('}');
        String r6 = r1.toString();
        C4897ooooo0.OooOOOO(r6, "s.append('}').toString()");
        return r6;
    }

    public /* synthetic */ AbstractC5373vo(C3469oOO000oo r1) {
        this();
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOo() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOOoo() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo0o() {
    }
}
