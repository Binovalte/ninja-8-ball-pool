package com.ninja.engine;

import java.util.Comparator;

/* JADX INFO: renamed from: com.ninja.engine.mn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2143mn<T> implements Comparator<T> {

    @InterfaceC1993ka
    public final Comparator<T> OooO00o;

    public C2143mn(@InterfaceC1993ka Comparator<T> comparator) {
        C4897ooooo0.OooOOOo(comparator, "comparator");
        this.OooO00o = comparator;
    }

    @InterfaceC1993ka
    public final Comparator<T> OooO00o() {
        return this.OooO00o;
    }

    @Override // java.util.Comparator
    public int compare(T t, T t2) {
        return this.OooO00o.compare(t2, t);
    }

    @Override // java.util.Comparator
    @InterfaceC1993ka
    public final Comparator<T> reversed() {
        return this.OooO00o;
    }
}
