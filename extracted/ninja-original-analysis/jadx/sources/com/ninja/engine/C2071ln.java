package com.ninja.engine;

import java.util.Comparator;

/* JADX INFO: renamed from: com.ninja.engine.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2071ln implements Comparator<Comparable<? super Object>> {

    @InterfaceC1993ka
    public static final C2071ln OooO00o = new C2071ln();

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public int compare(@InterfaceC1993ka Comparable<Object> comparable, @InterfaceC1993ka Comparable<Object> comparable2) {
        C4897ooooo0.OooOOOo(comparable, C5236td.OooO00o);
        C4897ooooo0.OooOOOo(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    @InterfaceC1993ka
    public final Comparator<Comparable<? super Object>> reversed() {
        return U8.OooO00o;
    }
}
