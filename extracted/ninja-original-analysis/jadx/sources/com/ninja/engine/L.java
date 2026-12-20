package com.ninja.engine;

import android.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    public static final class OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo<Object, Object, Integer> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Integer Ooooo00(Object obj, Object obj2) {
            return 1;
        }
    }

    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Object, Object> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public final Object OooOoO(Object obj) {
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: com.ninja.engine.L$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0733OooO0Oo<K, V> extends LruCache<K, V> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<K, V, Integer> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<K, V> OooO0O0;
        public final /* synthetic */ InterfaceC4247oo0OOOo<Boolean, K, V, V, C1736hE> OooO0OO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0733OooO0Oo(int i, InterfaceC4244oo0OO0oo<? super K, ? super V, Integer> interfaceC4244oo0OO0oo, InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00, InterfaceC4247oo0OOOo<? super Boolean, ? super K, ? super V, ? super V, C1736hE> interfaceC4247oo0OOOo) {
            super(i);
            this.OooO00o = interfaceC4244oo0OO0oo;
            this.OooO0O0 = interfaceC4234oo0OO00;
            this.OooO0OO = interfaceC4247oo0OOOo;
        }

        @Override // android.util.LruCache
        public V create(K k) {
            return this.OooO0O0.OooOoO(k);
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean z, K k, V v, V v2) {
            this.OooO0OO.Oooo0o0(Boolean.valueOf(z), k, v, v2);
        }

        @Override // android.util.LruCache
        public int sizeOf(K k, V v) {
            return this.OooO00o.Ooooo00(k, v).intValue();
        }
    }

    @InterfaceC1993ka
    public static final <K, V> LruCache<K, V> OooO00o(int i, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super K, ? super V, Integer> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super Boolean, ? super K, ? super V, ? super V, C1736hE> interfaceC4247oo0OOOo) {
        return new C0733OooO0Oo(i, interfaceC4244oo0OO0oo, interfaceC4234oo0OO00, interfaceC4247oo0OOOo);
    }

    public static /* synthetic */ LruCache OooO0O0(int i, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            interfaceC4244oo0OO0oo = OooO00o.OooOo00;
        }
        if ((i2 & 4) != 0) {
            interfaceC4234oo0OO00 = OooO0O0.OooOo00;
        }
        if ((i2 & 8) != 0) {
            interfaceC4247oo0OOOo = OooO0OO.OooOo00;
        }
        return new C0733OooO0Oo(i, interfaceC4244oo0OO0oo, interfaceC4234oo0OO00, interfaceC4247oo0OOOo);
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4247oo0OOOo<Boolean, Object, Object, Object, C1736hE> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(4);
        }

        @Override // com.ninja.engine.InterfaceC4247oo0OOOo
        public /* bridge */ /* synthetic */ C1736hE Oooo0o0(Boolean bool, Object obj, Object obj2, Object obj3) {
            OooO0OO(bool.booleanValue(), obj, obj2, obj3);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(boolean z, Object obj, Object obj2, Object obj3) {
        }
    }
}
