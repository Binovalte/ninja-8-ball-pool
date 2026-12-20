package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o00ooOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2563o00ooOoO<T> implements Iterator<T>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public final T[] OooOOoo;
    public int OooOo00;

    public C2563o00ooOoO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "array");
        this.OooOOoo = tArr;
    }

    @InterfaceC1993ka
    public final T[] OooO00o() {
        return this.OooOOoo;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo00 < this.OooOOoo.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.OooOOoo;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.OooOo00--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
