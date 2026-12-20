package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public final class BD implements Iterator<C5399wD>, InterfaceC4855oooo0o0o {
    public final long OooOOoo;
    public final long OooOo0;
    public boolean OooOo00;
    public long OooOo0O;

    public BD(long j, long j2, long j3) {
        this.OooOOoo = j2;
        boolean z = false;
        int iCompare = Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
        if (j3 <= 0 ? iCompare >= 0 : iCompare <= 0) {
            z = true;
        }
        this.OooOo00 = z;
        this.OooOo0 = C5399wD.OooOO0o(j3);
        this.OooOo0O = this.OooOo00 ? j : j2;
    }

    public long OooO00o() {
        long j = this.OooOo0O;
        if (j != this.OooOOoo) {
            this.OooOo0O = C5399wD.OooOO0o(this.OooOo0 + j);
        } else {
            if (!this.OooOo00) {
                throw new NoSuchElementException();
            }
            this.OooOo00 = false;
        }
        return j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo00;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ C5399wD next() {
        return C5399wD.OooO0Oo(OooO00o());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* synthetic */ BD(long j, long j2, long j3, C3469oOO000oo c3469oOO000oo) {
        this(j, j2, j3);
    }
}
