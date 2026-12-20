package com.ninja.engine;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.ninja.engine.oO00oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3235oO00oO0<T> implements InterfaceC1367bq<T> {

    @InterfaceC1993ka
    public final AtomicReference<InterfaceC1367bq<T>> OooO00o;

    public C3235oO00oO0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        this.OooO00o = new AtomicReference<>(interfaceC1367bq);
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        InterfaceC1367bq<T> andSet = this.OooO00o.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
