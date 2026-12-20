package com.ninja.engine;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.ninja.engine.on, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4033on<T> extends AbstractC0888OooOoo<T> {

    @InterfaceC1993ka
    public final List<T> OooOo0;

    /* JADX INFO: renamed from: com.ninja.engine.on$OooO00o */
    public static final class OooO00o implements ListIterator<T>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final ListIterator<T> OooOOoo;
        public final /* synthetic */ C4033on<T> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(C4033on<? extends T> c4033on, int i) {
            this.OooOo00 = c4033on;
            this.OooOOoo = c4033on.OooOo0.listIterator(C3120o0ooooO0.o0000o0(c4033on, i));
        }

        @InterfaceC1993ka
        public final ListIterator<T> OooO00o() {
            return this.OooOOoo;
        }

        @Override // java.util.ListIterator
        public void add(T t) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(T t) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4033on(@InterfaceC1993ka List<? extends T> list) {
        C4897ooooo0.OooOOOo(list, "delegate");
        this.OooOo0 = list;
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
    public int OooO00o() {
        return this.OooOo0.size();
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
    public T get(int i) {
        return this.OooOo0.get(C3120o0ooooO0.o0000Oo(this, i));
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection, java.lang.Iterable
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
    @InterfaceC1993ka
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
    @InterfaceC1993ka
    public ListIterator<T> listIterator(int i) {
        return new OooO00o(this, i);
    }
}
