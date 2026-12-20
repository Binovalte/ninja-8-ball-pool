package com.ninja.engine;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class N<K, V> {

    @InterfaceC1993ka
    public final LinkedHashMap<K, V> OooO00o;

    public N() {
        this(0, 0.0f, 3, null);
    }

    @InterfaceC0687Ja
    public final V OooO00o(@InterfaceC1993ka K k) {
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        return this.OooO00o.get(k);
    }

    @InterfaceC1993ka
    public final Set<Map.Entry<K, V>> OooO0O0() {
        Set<Map.Entry<K, V>> setEntrySet = this.OooO00o.entrySet();
        C4897ooooo0.OooOOOO(setEntrySet, "map.entries");
        return setEntrySet;
    }

    public final boolean OooO0OO() {
        return this.OooO00o.isEmpty();
    }

    @InterfaceC0687Ja
    public final V OooO0Oo(@InterfaceC1993ka K k, @InterfaceC1993ka V v) {
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(v, "value");
        return this.OooO00o.put(k, v);
    }

    @InterfaceC0687Ja
    public final V OooO0o0(@InterfaceC1993ka K k) {
        C4897ooooo0.OooOOOo(k, C1167Xf.OooOO0);
        return this.OooO00o.remove(k);
    }

    public N(int i, float f) {
        this.OooO00o = new LinkedHashMap<>(i, f, true);
    }

    public /* synthetic */ N(int i, float f, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 16 : i, (i2 & 2) != 0 ? 0.75f : f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N(@InterfaceC1993ka N<? extends K, V> n) {
        this(0, 0.0f, 3, null);
        C4897ooooo0.OooOOOo(n, "original");
        for (Map.Entry<? extends K, V> entry : n.OooO0O0()) {
            OooO0Oo(entry.getKey(), entry.getValue());
        }
    }
}
