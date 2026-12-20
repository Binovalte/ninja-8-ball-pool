package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nIndexBasedArrayIterator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndexBasedArrayIterator.kt\nandroidx/collection/IndexBasedArrayIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public abstract class AbstractC4616ooOo0Oo0<T> implements Iterator<T>, InterfaceC4856oooo0oO {
    public int OooOOoo;
    public boolean OooOo0;
    public int OooOo00;

    public AbstractC4616ooOo0Oo0(int i) {
        this.OooOOoo = i;
    }

    public abstract T OooO00o(int i);

    public abstract void OooO0O0(int i);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo00 < this.OooOOoo;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T tOooO00o = OooO00o(this.OooOo00);
        this.OooOo00++;
        this.OooOo0 = true;
        return tOooO00o;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.OooOo0) {
            throw new IllegalStateException("Call next() before removing an element.".toString());
        }
        int i = this.OooOo00 - 1;
        this.OooOo00 = i;
        OooO0O0(i);
        this.OooOOoo--;
        this.OooOo0 = false;
    }
}
