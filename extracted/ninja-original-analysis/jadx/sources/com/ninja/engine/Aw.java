package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SubSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n1#2:681\n*E\n"})
public final class Aw<T> implements InterfaceC1367bq<T>, InterfaceC3651oOOOooo0<T> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;

    public static final class OooO00o implements Iterator<T>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T> OooOOoo;
        public final /* synthetic */ Aw<T> OooOo0;
        public int OooOo00;

        public OooO00o(Aw<T> aw) {
            this.OooOo0 = aw;
            this.OooOOoo = aw.OooO00o.iterator();
        }

        private final void OooO00o() {
            while (this.OooOo00 < this.OooOo0.OooO0O0 && this.OooOOoo.hasNext()) {
                this.OooOOoo.next();
                this.OooOo00++;
            }
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO0O0() {
            return this.OooOOoo;
        }

        public final int OooO0OO() {
            return this.OooOo00;
        }

        public final void OooO0o0(int i) {
            this.OooOo00 = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            OooO00o();
            return this.OooOo00 < this.OooOo0.OooO0OO && this.OooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            OooO00o();
            if (this.OooOo00 >= this.OooOo0.OooO0OO) {
                throw new NoSuchElementException();
            }
            this.OooOo00++;
            return this.OooOOoo.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Aw(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, int i, int i2) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = i;
        this.OooO0OO = i2;
        if (i < 0) {
            throw new IllegalArgumentException(("startIndex should be non-negative, but is " + i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + i2).toString());
        }
        if (i2 >= i) {
            return;
        }
        throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + i2 + " < " + i).toString());
    }

    @Override // com.ninja.engine.InterfaceC3651oOOOooo0
    @InterfaceC1993ka
    public InterfaceC1367bq<T> OooO00o(int i) {
        if (i >= OooO0o()) {
            return this;
        }
        InterfaceC1367bq<T> interfaceC1367bq = this.OooO00o;
        int i2 = this.OooO0O0;
        return new Aw(interfaceC1367bq, i2, i + i2);
    }

    @Override // com.ninja.engine.InterfaceC3651oOOOooo0
    @InterfaceC1993ka
    public InterfaceC1367bq<T> OooO0O0(int i) {
        return i >= OooO0o() ? C1775hq.OooO0oO() : new Aw(this.OooO00o, this.OooO0O0 + i, this.OooO0OO);
    }

    public final int OooO0o() {
        return this.OooO0OO - this.OooO0O0;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return new OooO00o(this);
    }
}
