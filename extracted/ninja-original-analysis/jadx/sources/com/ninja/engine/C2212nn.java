package com.ninja.engine;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.ninja.engine.nn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2212nn<T> extends AbstractC0898Oooo00o<T> {

    @InterfaceC1993ka
    public final List<T> OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.nn$OooO00o */
    public static final class OooO00o implements ListIterator<T>, InterfaceC4859oooo0oOo {

        @InterfaceC1993ka
        public final ListIterator<T> OooOOoo;
        public final /* synthetic */ C2212nn<T> OooOo00;

        public OooO00o(C2212nn<T> c2212nn, int i) {
            this.OooOo00 = c2212nn;
            this.OooOOoo = c2212nn.OooOOoo.listIterator(C3120o0ooooO0.o0000o0(c2212nn, i));
        }

        @InterfaceC1993ka
        public final ListIterator<T> OooO00o() {
            return this.OooOOoo;
        }

        @Override // java.util.ListIterator
        public void add(T t) {
            this.OooOOoo.add(t);
            this.OooOOoo.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.OooOOoo.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            return this.OooOOoo.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return C3120o0ooooO0.o0000OoO(this.OooOo00, this.OooOOoo.previousIndex());
        }

        @Override // java.util.ListIterator
        public T previous() {
            return this.OooOOoo.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return C3120o0ooooO0.o0000OoO(this.OooOo00, this.OooOOoo.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.OooOOoo.remove();
        }

        @Override // java.util.ListIterator
        public void set(T t) {
            this.OooOOoo.set(t);
        }
    }

    public C2212nn(@InterfaceC1993ka List<T> list) {
        C4897ooooo0.OooOOOo(list, "delegate");
        this.OooOOoo = list;
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o
    public int OooO00o() {
        return this.OooOOoo.size();
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o
    public T OooO0O0(int i) {
        return this.OooOOoo.remove(C3120o0ooooO0.o0000Oo(this, i));
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o, java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        this.OooOOoo.add(C3120o0ooooO0.o0000o0(this, i), t);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.OooOOoo.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.OooOOoo.get(C3120o0ooooO0.o0000Oo(this, i));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @InterfaceC1993ka
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // com.ninja.engine.AbstractC0898Oooo00o, java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        return this.OooOOoo.set(C3120o0ooooO0.o0000Oo(this, i), t);
    }

    @Override // java.util.AbstractList, java.util.List
    @InterfaceC1993ka
    public ListIterator<T> listIterator(int i) {
        return new OooO00o(this, i);
    }
}
