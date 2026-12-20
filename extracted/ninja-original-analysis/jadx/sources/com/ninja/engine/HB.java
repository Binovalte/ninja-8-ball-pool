package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HB<T> implements Iterator<T>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<T, Iterator<T>> OooOOoo;

    @InterfaceC1993ka
    public Iterator<? extends T> OooOo0;

    @InterfaceC1993ka
    public final List<Iterator<T>> OooOo00 = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public HB(@InterfaceC1993ka Iterator<? extends T> it, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterator<? extends T>> interfaceC4234oo0OO00) {
        this.OooOOoo = interfaceC4234oo0OO00;
        this.OooOo0 = it;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void OooO00o(T t) {
        Iterator<T> itOooOoO = this.OooOOoo.OooOoO(t);
        if (itOooOoO != null && itOooOoO.hasNext()) {
            this.OooOo00.add((Iterator<T>) this.OooOo0);
            this.OooOo0 = itOooOoO;
        } else {
            while (!this.OooOo0.hasNext() && (!this.OooOo00.isEmpty())) {
                this.OooOo0 = (Iterator) C3124o0ooooo0.o00OO0O(this.OooOo00);
                C3115o0oooo.o00000oo(this.OooOo00);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooOo0.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        T next = this.OooOo0.next();
        OooO00o(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
