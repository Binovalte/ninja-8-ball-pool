package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o00oooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2572o00oooO {
    @InterfaceC1993ka
    public static final <K, V> C2569o00ooo0o<K, V> OooO00o() {
        return new C2569o00ooo0o<>();
    }

    @InterfaceC1993ka
    public static final <K, V> C2569o00ooo0o<K, V> OooO0O0(@InterfaceC1993ka C1996kd<? extends K, ? extends V>... c1996kdArr) {
        C4897ooooo0.OooOOOo(c1996kdArr, "pairs");
        C2569o00ooo0o<K, V> c2569o00ooo0o = new C2569o00ooo0o<>(c1996kdArr.length);
        for (C1996kd<? extends K, ? extends V> c1996kd : c1996kdArr) {
            c2569o00ooo0o.put(c1996kd.OooO0o0(), c1996kd.OooO0o());
        }
        return c2569o00ooo0o;
    }
}
