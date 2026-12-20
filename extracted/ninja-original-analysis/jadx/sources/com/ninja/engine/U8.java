package com.ninja.engine;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class U8 implements Comparator<Comparable<? super Object>> {

    @InterfaceC1993ka
    public static final U8 OooO00o = new U8();

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public int compare(@InterfaceC1993ka Comparable<Object> comparable, @InterfaceC1993ka Comparable<Object> comparable2) {
        C4897ooooo0.OooOOOo(comparable, C5236td.OooO00o);
        C4897ooooo0.OooOOOo(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    @InterfaceC1993ka
    public final Comparator<Comparable<? super Object>> reversed() {
        return C2071ln.OooO00o;
    }
}
