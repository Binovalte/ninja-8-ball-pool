package com.ninja.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C3927oOoo0o0<K, V> extends C1363bo<K, V> {
    public final HashMap<K, C1363bo.OooO0OO<K, V>> OooOo0o = new HashMap<>();

    @InterfaceC0711Ka
    public Map.Entry<K, V> OooO(K k) {
        if (contains(k)) {
            return this.OooOo0o.get(k).OooOo0O;
        }
        return null;
    }

    @Override // com.ninja.engine.C1363bo
    @InterfaceC0711Ka
    public C1363bo.OooO0OO<K, V> OooO0OO(K k) {
        return this.OooOo0o.get(k);
    }

    @Override // com.ninja.engine.C1363bo
    public V OooO0oO(@InterfaceC1485da K k, @InterfaceC1485da V v) {
        C1363bo.OooO0OO<K, V> OooO0OO = OooO0OO(k);
        if (OooO0OO != null) {
            return OooO0OO.OooOo00;
        }
        this.OooOo0o.put(k, OooO0o(k, v));
        return null;
    }

    @Override // com.ninja.engine.C1363bo
    public V OooO0oo(@InterfaceC1485da K k) {
        V v = (V) super.OooO0oo(k);
        this.OooOo0o.remove(k);
        return v;
    }

    public boolean contains(K k) {
        return this.OooOo0o.containsKey(k);
    }
}
