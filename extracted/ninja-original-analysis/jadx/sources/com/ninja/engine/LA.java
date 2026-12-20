package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class LA<T, R> implements InterfaceC1367bq<R> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<T, R> OooO0O0;

    public static final class OooO00o implements Iterator<R>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T> OooOOoo;
        public final /* synthetic */ LA<T, R> OooOo00;

        public OooO00o(LA<T, R> la) {
            this.OooOo00 = la;
            this.OooOOoo = la.OooO00o.iterator();
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO00o() {
            return this.OooOOoo;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) this.OooOo00.OooO0O0.OooOoO(this.OooOOoo.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LA(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transformer");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = interfaceC4234oo0OO00;
    }

    @InterfaceC1993ka
    public final <E> InterfaceC1367bq<E> OooO0o0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super R, ? extends Iterator<? extends E>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "iterator");
        return new C3995oOoooO0o(this.OooO00o, this.OooO0O0, interfaceC4234oo0OO00);
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<R> iterator() {
        return new OooO00o(this);
    }
}
