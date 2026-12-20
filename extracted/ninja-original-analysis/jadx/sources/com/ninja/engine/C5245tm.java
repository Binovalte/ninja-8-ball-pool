package com.ninja.engine;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.ninja.engine.tm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5245tm<T> {

    @InterfaceC1993ka
    private volatile AtomicReferenceArray<T> array;

    public C5245tm(int i) {
        this.array = new AtomicReferenceArray<>(i);
    }

    public final int OooO00o() {
        return this.array.length();
    }

    @InterfaceC0687Ja
    public final T OooO0O0(int i) {
        AtomicReferenceArray<T> atomicReferenceArray = this.array;
        if (i < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i);
        }
        return null;
    }

    public final void OooO0OO(int i, @InterfaceC0687Ja T t) {
        AtomicReferenceArray<T> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i < length) {
            atomicReferenceArray.set(i, t);
            return;
        }
        AtomicReferenceArray<T> atomicReferenceArray2 = new AtomicReferenceArray<>(C0555Ek.OooOo0(i + 1, length * 2));
        for (int i2 = 0; i2 < length; i2++) {
            atomicReferenceArray2.set(i2, atomicReferenceArray.get(i2));
        }
        atomicReferenceArray2.set(i, t);
        this.array = atomicReferenceArray2;
    }
}
