package com.ninja.engine;

import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "MapAccessorsKt")
public final class C5580z0 {
    @InterfaceC4629ooOoO0
    public static final <V, V1 extends V> V1 OooO00o(Map<? super String, ? extends V> map, Object obj, InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        return (V1) K0.OooO00o(map, interfaceC4867ooooO00o.getName());
    }

    @InterfaceC4821oooOooO0(name = "getVar")
    @InterfaceC4629ooOoO0
    public static final <V, V1 extends V> V1 OooO0O0(Map<? super String, ? extends V> map, Object obj, InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        return (V1) K0.OooO00o(map, interfaceC4867ooooO00o.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final <V> void OooO0OO(Map<? super String, ? super V> map, Object obj, InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o, V v) {
        C4897ooooo0.OooOOOo(map, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        map.put(interfaceC4867ooooO00o.getName(), v);
    }
}
