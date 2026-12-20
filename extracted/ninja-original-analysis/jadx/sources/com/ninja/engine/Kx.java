package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/TakeSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n1#2:681\n*E\n"})
public final class Kx<T> implements InterfaceC1367bq<T>, InterfaceC3651oOOOooo0<T> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;
    public final int OooO0O0;

    public static final class OooO00o implements Iterator<T>, InterfaceC4855oooo0o0o {
        public int OooOOoo;

        @InterfaceC1993ka
        public final Iterator<T> OooOo00;

        public OooO00o(Kx<T> kx) {
            this.OooOOoo = kx.OooO0O0;
            this.OooOo00 = kx.OooO00o.iterator();
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO00o() {
            return this.OooOo00;
        }

        public final int OooO0O0() {
            return this.OooOOoo;
        }

        public final void OooO0OO(int i) {
            this.OooOOoo = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo > 0 && this.OooOo00.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            int i = this.OooOOoo;
            if (i == 0) {
                throw new NoSuchElementException();
            }
            this.OooOOoo = i - 1;
            return this.OooOo00.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Kx(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // com.ninja.engine.InterfaceC3651oOOOooo0
    @InterfaceC1993ka
    public InterfaceC1367bq<T> OooO00o(int i) {
        return i >= this.OooO0O0 ? this : new Kx(this.OooO00o, i);
    }

    @Override // com.ninja.engine.InterfaceC3651oOOOooo0
    @InterfaceC1993ka
    public InterfaceC1367bq<T> OooO0O0(int i) {
        int i2 = this.OooO0O0;
        return i >= i2 ? C1775hq.OooO0oO() : new Aw(this.OooO00o, i, i2);
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return new OooO00o(this);
    }
}
