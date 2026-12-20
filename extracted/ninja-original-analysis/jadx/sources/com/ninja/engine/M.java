package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    @InterfaceC1585eu({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCacheKt$lruCache$1\n*L\n1#1,355:1\n*E\n"})
    public static final class OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo<Object, Object, Integer> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Integer Ooooo00(@InterfaceC1993ka Object obj, @InterfaceC1993ka Object obj2) {
            C4897ooooo0.OooOOOo(obj, "<anonymous parameter 0>");
            C4897ooooo0.OooOOOo(obj2, "<anonymous parameter 1>");
            return 1;
        }
    }

    @InterfaceC1585eu({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCacheKt$lruCache$2\n*L\n1#1,355:1\n*E\n"})
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Object, Object> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        public final Object OooOoO(@InterfaceC1993ka Object obj) {
            C4897ooooo0.OooOOOo(obj, "it");
            return null;
        }
    }

    @InterfaceC1585eu({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCacheKt$lruCache$3\n*L\n1#1,355:1\n*E\n"})
    public static final class OooO0OO extends O000OO0O implements InterfaceC4247oo0OOOo<Boolean, Object, Object, Object, C1736hE> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(4);
        }

        public final void OooO0OO(boolean z, @InterfaceC1993ka Object obj, @InterfaceC1993ka Object obj2, @InterfaceC0687Ja Object obj3) {
            C4897ooooo0.OooOOOo(obj, "<anonymous parameter 1>");
            C4897ooooo0.OooOOOo(obj2, "<anonymous parameter 2>");
        }

        @Override // com.ninja.engine.InterfaceC4247oo0OOOo
        public /* bridge */ /* synthetic */ C1736hE Oooo0o0(Boolean bool, Object obj, Object obj2, Object obj3) {
            OooO0OO(bool.booleanValue(), obj, obj2, obj3);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: com.ninja.engine.M$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCacheKt$lruCache$4\n*L\n1#1,355:1\n*E\n"})
    public static final class C0763OooO0Oo<K, V> extends K<K, V> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<K, V, Integer> OooOO0;
        public final /* synthetic */ InterfaceC4234oo0OO00<K, V> OooOO0O;
        public final /* synthetic */ InterfaceC4247oo0OOOo<Boolean, K, V, V, C1736hE> OooOO0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0763OooO0Oo(int i, InterfaceC4244oo0OO0oo<? super K, ? super V, Integer> interfaceC4244oo0OO0oo, InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00, InterfaceC4247oo0OOOo<? super Boolean, ? super K, ? super V, ? super V, C1736hE> interfaceC4247oo0OOOo) {
            super(i);
            this.OooOO0 = interfaceC4244oo0OO0oo;
            this.OooOO0O = interfaceC4234oo0OO00;
            this.OooOO0o = interfaceC4247oo0OOOo;
        }

        @Override // com.ninja.engine.K
        @InterfaceC0687Ja
        public V OooO00o(@InterfaceC1993ka K k) {
            C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
            return this.OooOO0O.OooOoO(k);
        }

        @Override // com.ninja.engine.K
        public void OooO0OO(boolean z, @InterfaceC1993ka K k, @InterfaceC1993ka V v, @InterfaceC0687Ja V v2) {
            C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
            C4897ooooo0.OooOOOo(v, "oldValue");
            this.OooOO0o.Oooo0o0(Boolean.valueOf(z), k, v, v2);
        }

        @Override // com.ninja.engine.K
        public int OooOOOo(@InterfaceC1993ka K k, @InterfaceC1993ka V v) {
            C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
            C4897ooooo0.OooOOOo(v, "value");
            return this.OooOO0.Ooooo00(k, v).intValue();
        }
    }

    @InterfaceC1993ka
    public static final <K, V> K<K, V> OooO00o(int i, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Integer> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super Boolean, ? super K, ? super V, ? super V, C1736hE> interfaceC4247oo0OOOo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "sizeOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "create");
        C4897ooooo0.OooOOOo(interfaceC4247oo0OOOo, "onEntryRemoved");
        return new C0763OooO0Oo(i, interfaceC4244oo0OO0oo, interfaceC4234oo0OO00, interfaceC4247oo0OOOo);
    }

    public static /* synthetic */ K OooO0O0(int i, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            interfaceC4244oo0OO0oo = OooO00o.OooOo00;
        }
        if ((i2 & 4) != 0) {
            interfaceC4234oo0OO00 = OooO0O0.OooOo00;
        }
        if ((i2 & 8) != 0) {
            interfaceC4247oo0OOOo = OooO0OO.OooOo00;
        }
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "sizeOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "create");
        C4897ooooo0.OooOOOo(interfaceC4247oo0OOOo, "onEntryRemoved");
        return new C0763OooO0Oo(i, interfaceC4244oo0OO0oo, interfaceC4234oo0OO00, interfaceC4247oo0OOOo);
    }
}
