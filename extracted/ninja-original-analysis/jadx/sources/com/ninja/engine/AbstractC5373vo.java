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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0149OooO00o(AbstractC5373vo<K, V> abstractC5373vo, InterfaceC3787oOo00OOO<? super C0149OooO00o> interfaceC3787oOo00OOO) {
                    super(2, interfaceC3787oOo00OOO);
                    this.OooOooO = abstractC5373vo;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                    C0149OooO00o c0149OooO00o = new C0149OooO00o(this.OooOooO, interfaceC3787oOo00OOO);
                    c0149OooO00o.OooOoo = obj;
                    return c0149OooO00o;
                }

                /* JADX WARN: Code duplicated, block: B:13:0x0053  */
                /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
                /* JADX WARN: Code duplicated, block: B:26:0x00af  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:14:0x0067). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0070 -> B:20:0x009b). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0098 -> B:20:0x009b). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ab -> B:25:0x00ad). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @com.ninja.engine.InterfaceC0687Ja
                public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r23) {
                    /*
                        r22 = this;
                        r0 = r22
                        java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                        int r2 = r0.OooOoo0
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
                        com.ninja.engine.vo r12 = (com.ninja.engine.AbstractC5373vo) r12
                        java.lang.Object r13 = r0.OooOoo
                        com.ninja.engine.dq r13 = (com.ninja.engine.AbstractC1505dq) r13
                        com.ninja.engine.C1301an.OooOOO(r23)
                        goto L9b
                    L2a:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r2)
                        throw r1
                    L32:
                        com.ninja.engine.C1301an.OooOOO(r23)
                        java.lang.Object r2 = r0.OooOoo
                        com.ninja.engine.dq r2 = (com.ninja.engine.AbstractC1505dq) r2
                        com.ninja.engine.vo<K, V> r6 = r0.OooOooO
                        long[] r7 = r6.OooO00o
                        int r8 = r7.length
                        int r8 = r8 + (-2)
                        if (r8 < 0) goto Lb4
                        r9 = 0
                    L43:
                        r10 = r7[r9]
                        long r12 = ~r10
                        r14 = 7
                        long r12 = r12 << r14
                        long r12 = r12 & r10
                        r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                        long r12 = r12 & r14
                        int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                        if (r16 == 0) goto Lab
                        int r12 = r9 - r8
                        int r12 = ~r12
                        int r12 = r12 >>> 31
                        int r12 = 8 - r12
                        r13 = r2
                        r2 = 0
                        r19 = r12
                        r12 = r6
                        r6 = r19
                        r20 = r10
                        r11 = r7
                        r10 = r8
                        r7 = r20
                    L67:
                        if (r2 >= r6) goto La2
                        r14 = 255(0xff, double:1.26E-321)
                        long r14 = r14 & r7
                        r16 = 128(0x80, double:6.3E-322)
                        int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                        if (r18 >= 0) goto L9b
                        int r14 = r9 << 3
                        int r14 = r14 + r2
                        com.ninja.engine.E0 r15 = new com.ninja.engine.E0
                        java.lang.Object[] r3 = r12.OooO0O0
                        r3 = r3[r14]
                        java.lang.Object[] r4 = r12.OooO0OO
                        r4 = r4[r14]
                        r15.<init>(r3, r4)
                        r0.OooOoo = r13
                        r0.OooOo0 = r12
                        r0.OooOo0O = r11
                        r0.OooOo0o = r10
                        r0.OooOo = r9
                        r0.OooOoOO = r7
                        r0.OooOoO0 = r6
                        r0.OooOoO = r2
                        r0.OooOoo0 = r5
                        java.lang.Object r3 = r13.OooO00o(r15, r0)
                        if (r3 != r1) goto L9b
                        return r1
                    L9b:
                        r3 = 8
                        long r7 = r7 >> r3
                        int r2 = r2 + r5
                        r4 = 8
                        goto L67
                    La2:
                        r3 = 8
                        if (r6 != r3) goto Lb4
                        r8 = r10
                        r7 = r11
                        r6 = r12
                        r2 = r13
                        goto Lad
                    Lab:
                        r3 = 8
                    Lad:
                        if (r9 == r8) goto Lb4
                        int r9 = r9 + 1
                        r4 = 8
                        goto L43
                    Lb4:
                        com.ninja.engine.hE r1 = com.ninja.engine.C1736hE.OooO00o
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.AbstractC5373vo.OooO00o.C0148OooO00o.C0149OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                @InterfaceC0687Ja
                /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
                public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super Map.Entry<? extends K, ? extends V>> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    return ((C0149OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                }
            }

            public C0148OooO00o(AbstractC5373vo<K, V> abstractC5373vo) {
                this.OooOOoo = abstractC5373vo;
            }

            public boolean OooO00o(Map.Entry<? extends K, ? extends V> entry) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            public boolean OooO0O0(@InterfaceC1993ka Map.Entry<? extends K, ? extends V> entry) {
                C4897ooooo0.OooOOOo(entry, "element");
                return C4897ooooo0.OooO0oO(this.OooOOoo.OooOOOo(entry.getKey()), entry.getValue());
            }

            public int OooO0OO() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Set, java.util.Collection
            public /* bridge */ /* synthetic */ boolean add(Object obj) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public final /* bridge */ boolean contains(Object obj) {
                if (obj instanceof Map.Entry) {
                    return OooO0O0((Map.Entry) obj);
                }
                return false;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                AbstractC5373vo<K, V> abstractC5373vo = this.OooOOoo;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!C4897ooooo0.OooO0oO(abstractC5373vo.OooOOOo((K) entry.getKey()), entry.getValue())) {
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
                return C1639fq.OooO00o(new C0149OooO00o(this.OooOOoo, null));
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0150OooO00o(AbstractC5373vo<K, V> abstractC5373vo, InterfaceC3787oOo00OOO<? super C0150OooO00o> interfaceC3787oOo00OOO) {
                    super(2, interfaceC3787oOo00OOO);
                    this.OooOooO = abstractC5373vo;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                    C0150OooO00o c0150OooO00o = new C0150OooO00o(this.OooOooO, interfaceC3787oOo00OOO);
                    c0150OooO00o.OooOoo = obj;
                    return c0150OooO00o;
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
                        com.ninja.engine.vo<K, V> r6 = r0.OooOooO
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
                    throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.AbstractC5373vo.OooO00o.OooO0O0.C0150OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                @InterfaceC0687Ja
                /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
                public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super K> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    return ((C0150OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                }
            }

            public OooO0O0(AbstractC5373vo<K, V> abstractC5373vo) {
                this.OooOOoo = abstractC5373vo;
            }

            public int OooO00o() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(K k) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(Collection<? extends K> collection) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(Object obj) {
                return this.OooOOoo.OooO0oO(obj);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                AbstractC5373vo<K, V> abstractC5373vo = this.OooOOoo;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    if (!abstractC5373vo.OooO0oO((K) it.next())) {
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
                return C1639fq.OooO00o(new C0150OooO00o(this.OooOOoo, null));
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0151OooO00o(AbstractC5373vo<K, V> abstractC5373vo, InterfaceC3787oOo00OOO<? super C0151OooO00o> interfaceC3787oOo00OOO) {
                    super(2, interfaceC3787oOo00OOO);
                    this.OooOooO = abstractC5373vo;
                }

                @Override // com.ninja.engine.AbstractC2685o0O0oooo
                @InterfaceC1993ka
                public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
                    C0151OooO00o c0151OooO00o = new C0151OooO00o(this.OooOooO, interfaceC3787oOo00OOO);
                    c0151OooO00o.OooOoo = obj;
                    return c0151OooO00o;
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
                        com.ninja.engine.vo<K, V> r6 = r0.OooOooO
                        java.lang.Object[] r7 = r6.OooO0OO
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
                    throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.AbstractC5373vo.OooO00o.OooO0OO.C0151OooO00o.Oooo00O(java.lang.Object):java.lang.Object");
                }

                @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
                @InterfaceC0687Ja
                /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
                public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super V> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                    return ((C0151OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
                }
            }

            public OooO0OO(AbstractC5373vo<K, V> abstractC5373vo) {
                this.OooOOoo = abstractC5373vo;
            }

            public int OooO00o() {
                return this.OooOOoo.OooO0o0;
            }

            @Override // java.util.Collection
            public boolean add(V v) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean addAll(Collection<? extends V> collection) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public void clear() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean contains(Object obj) {
                return this.OooOOoo.OooO0oo(obj);
            }

            @Override // java.util.Collection
            public boolean containsAll(@InterfaceC1993ka Collection<? extends Object> collection) {
                C4897ooooo0.OooOOOo(collection, "elements");
                Collection<? extends Object> collection2 = collection;
                AbstractC5373vo<K, V> abstractC5373vo = this.OooOOoo;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator<T> it = collection2.iterator();
                while (it.hasNext()) {
                    if (!abstractC5373vo.OooO0oo((V) it.next())) {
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
                return C1639fq.OooO00o(new C0151OooO00o(this.OooOOoo, null));
            }

            @Override // java.util.Collection
            public boolean remove(Object obj) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean removeAll(Collection<? extends Object> collection) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean removeIf(Predicate<? super V> predicate) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Collection
            public boolean retainAll(Collection<? extends Object> collection) {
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
            public <T> T[] toArray(T[] tArr) {
                C4897ooooo0.OooOOOo(tArr, "array");
                return (T[]) C3107o0oooO0O.OooO0O0(this, tArr);
            }
        }

        public OooO00o() {
        }

        @InterfaceC1993ka
        public Set<Map.Entry<K, V>> OooO00o() {
            return new C0148OooO00o(AbstractC5373vo.this);
        }

        @InterfaceC1993ka
        public Set<K> OooO0O0() {
            return new OooO0O0(AbstractC5373vo.this);
        }

        public int OooO0OO() {
            return AbstractC5373vo.this.OooO0o0;
        }

        @InterfaceC1993ka
        public Collection<V> OooO0o0() {
            return new OooO0OO(AbstractC5373vo.this);
        }

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V compute(K k, BiFunction<? super K, ? super V, ? extends V> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V computeIfAbsent(K k, Function<? super K, ? extends V> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V computeIfPresent(K k, BiFunction<? super K, ? super V, ? extends V> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return AbstractC5373vo.this.OooO0oO(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return AbstractC5373vo.this.OooO0oo(obj);
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
            return OooO00o();
        }

        @Override // java.util.Map
        @InterfaceC0687Ja
        public V get(Object obj) {
            return AbstractC5373vo.this.OooOOOo(obj);
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return AbstractC5373vo.this.OooOo();
        }

        @Override // java.util.Map
        public final /* bridge */ Set<K> keySet() {
            return OooO0O0();
        }

        @Override // java.util.Map
        public V merge(K k, V v, BiFunction<? super V, ? super V, ? extends V> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V put(K k, V v) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V putIfAbsent(K k, V v) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public V replace(K k, V v) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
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
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean replace(K k, V v, V v2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public AbstractC5373vo() {
        this.OooO00o = C5431wo.OooO0o0;
        Object[] objArr = C4554ooOOOOoO.OooO0OO;
        this.OooO0O0 = objArr;
        this.OooO0OO = objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String Oooo00O(AbstractC5373vo abstractC5373vo, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i2, Object obj) {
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
            interfaceC4244oo0OO0oo = null;
        }
        return abstractC5373vo.Oooo000(charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4244oo0OO0oo);
    }

    public final int OooO() {
        return OooOo0O();
    }

    public final boolean OooO00o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        Object[] objArr = this.OooO0O0;
        Object[] objArr2 = this.OooO0OO;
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
                        if (!interfaceC4244oo0OO0oo.Ooooo00(objArr[i4], objArr2[i4]).booleanValue()) {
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

    /* JADX WARN: Code duplicated, block: B:17:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[LOOP:0: B:5:0x0016->B:18:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[SYNTHETIC] */
    public final boolean OooO0OO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        Object[] objArr = this.OooO0O0;
        Object[] objArr2 = this.OooO0OO;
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
                            if (interfaceC4244oo0OO0oo.Ooooo00(objArr[i4], objArr2[i4]).booleanValue()) {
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

    @InterfaceC1993ka
    public final String OooO0Oo() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        sb.append("metadata=[");
        int iOooOOo0 = OooOOo0();
        for (int i = 0; i < iOooOOo0; i++) {
            long j = (this.OooO00o[i >> 3] >> ((i & 7) << 3)) & 255;
            if (j == 128) {
                str = "Empty";
            } else {
                if (j == 254) {
                    str = "Deleted";
                } else {
                    sb.append(j);
                }
                sb.append(", ");
            }
            sb.append(str);
            sb.append(", ");
        }
        sb.append("], ");
        sb.append("keys=[");
        int length = this.OooO0O0.length;
        for (int i2 = 0; i2 < length; i2++) {
            sb.append(this.OooO0O0[i2]);
            sb.append(", ");
        }
        sb.append("], ");
        sb.append("values=[");
        int length2 = this.OooO0OO.length;
        for (int i3 = 0; i3 < length2; i3++) {
            sb.append(this.OooO0OO[i3]);
            sb.append(", ");
        }
        sb.append("]");
        sb.append('}');
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final boolean OooO0o(K k) {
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
        return iNumberOfTrailingZeros >= 0;
    }

    @InterfaceC1993ka
    public final Map<K, V> OooO0o0() {
        return new OooO00o();
    }

    public final boolean OooO0oO(K k) {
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
        return iNumberOfTrailingZeros >= 0;
    }

    public final boolean OooO0oo(V v) {
        Object[] objArr = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && C4897ooooo0.OooO0oO(v, objArr[(i << 3) + i3])) {
                            return true;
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

    public final int OooOO0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        Object[] objArr = this.OooO0O0;
        Object[] objArr2 = this.OooO0OO;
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
                            if (interfaceC4244oo0OO0oo.Ooooo00(objArr[i6], objArr2[i6]).booleanValue()) {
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

    public final int OooOO0O(K k) {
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

    public final void OooOO0o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        Object[] objArr = this.OooO0O0;
        Object[] objArr2 = this.OooO0OO;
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
                        interfaceC4244oo0OO0oo.Ooooo00(objArr[i4], objArr2[i4]);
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

    public final void OooOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super K, C1736hE> interfaceC4234oo0OO00) {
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

    public final void OooOOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super V, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        Object[] objArr = this.OooO0OO;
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

    @InterfaceC0687Ja
    public final V OooOOOo(K k) {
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
            return (V) this.OooO0OO[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final int OooOOo0() {
        return this.OooO0Oo;
    }

    public final boolean OooOo() {
        return this.OooO0o0 == 0;
    }

    public final V OooOo0(K k, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends V> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        V vOooOOOo = OooOOOo(k);
        return vOooOOOo == null ? interfaceC4236oo0OO00o.OooOO0O() : vOooOOOo;
    }

    public final V OooOo00(K k, V v) {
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
        return iNumberOfTrailingZeros >= 0 ? (V) this.OooO0OO[iNumberOfTrailingZeros] : v;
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
        return this.OooO0o0 != 0;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoOO(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        return Oooo00O(this, charSequence, null, null, 0, null, null, 62, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return Oooo00O(this, charSequence, charSequence2, charSequence3, 0, null, null, 56, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOoo0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        return Oooo00O(this, charSequence, charSequence2, null, 0, null, null, 60, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return Oooo00O(this, charSequence, charSequence2, charSequence3, i, null, null, 48, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        return Oooo00O(this, charSequence, charSequence2, charSequence3, i, charSequence4, null, 32, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo000(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4244oo0OO0oo<? super K, ? super V, ? extends CharSequence> interfaceC4244oo0OO0oo) {
        Object[] objArr;
        Object[] objArr2;
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr3 = this.OooO0O0;
        Object[] objArr4 = this.OooO0OO;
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
                        Object obj = objArr3[i7];
                        Object obj2 = objArr4[i7];
                        if (i3 == i) {
                            sb.append(charSequence4);
                            break loop0;
                        }
                        if (i3 != 0) {
                            sb.append(charSequence);
                        }
                        if (interfaceC4244oo0OO0oo == null) {
                            sb.append(obj);
                            sb.append('=');
                            sb.append(obj2);
                        } else {
                            sb.append(interfaceC4244oo0OO0oo.Ooooo00(obj, obj2));
                        }
                        i3++;
                    }
                    j >>= 8;
                    i6++;
                    objArr4 = objArr4;
                    objArr3 = objArr3;
                }
                objArr = objArr3;
                objArr2 = objArr4;
                if (i5 == 8) {
                }
                sb.append(charSequence3);
                break;
            }
            objArr = objArr3;
            objArr2 = objArr4;
            if (i4 == length) {
                sb.append(charSequence3);
                break;
            }
            i2 = i4 + 1;
            objArr4 = objArr2;
            objArr3 = objArr;
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final boolean Oooo00o() {
        return this.OooO0o0 == 0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[LOOP:0: B:14:0x0027->B:33:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0078 A[EDGE_INSN: B:35:0x0078->B:34:0x0078 BREAK  A[LOOP:0: B:14:0x0027->B:33:0x0075], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC5373vo)) {
            return false;
        }
        AbstractC5373vo abstractC5373vo = (AbstractC5373vo) obj;
        if (abstractC5373vo.OooOo0O() != OooOo0O()) {
            return false;
        }
        Object[] objArr = this.OooO0O0;
        Object[] objArr2 = this.OooO0OO;
        long[] jArr = this.OooO00o;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            Object obj3 = objArr2[i4];
                            if (obj3 == null) {
                                if (abstractC5373vo.OooOOOo(obj2) != null || !abstractC5373vo.OooO0oO(obj2)) {
                                    return false;
                                }
                            } else if (!C4897ooooo0.OooO0oO(obj3, abstractC5373vo.OooOOOo(obj2))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = this.OooO0O0;
        Object[] objArr2 = this.OooO0OO;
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
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            iHashCode += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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

    /* JADX WARN: Code duplicated, block: B:26:0x007a A[DONT_INVERT, PHI: r8
      0x007a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x0031, B:25:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x007c A[LOOP:0: B:9:0x0023->B:27:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[EDGE_INSN: B:31:0x007f->B:28:0x007f BREAK  A[LOOP:0: B:9:0x0023->B:27:0x007c], SYNTHETIC] */
    @InterfaceC1993ka
    public String toString() {
        if (OooOo()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        Object[] objArr = this.OooO0O0;
        Object[] objArr2 = this.OooO0OO;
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
                            Object obj2 = objArr2[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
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

    public /* synthetic */ AbstractC5373vo(C3469oOO000oo c3469oOO000oo) {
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
