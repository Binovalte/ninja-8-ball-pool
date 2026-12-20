package com.ninja.engine;

import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0oooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "CollectionsJDK8Kt")
public final class C3111o0oooOOo {
    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final <K, V> V OooO00o(Map<? extends K, ? extends V> map, K k, V v) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return (V) map.getOrDefault(k, v);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final <K, V> boolean OooO0O0(Map<? extends K, ? extends V> map, K k, V v) {
        C4897ooooo0.OooOOOo(map, "<this>");
        return YB.OooOO0O(map).remove(k, v);
    }
}
