package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class KA<T, R> implements InterfaceC1367bq<R> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<Integer, T, R> OooO0O0;

    public static final class OooO00o implements Iterator<R>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T> OooOOoo;
        public final /* synthetic */ KA<T, R> OooOo0;
        public int OooOo00;

        public OooO00o(KA<T, R> ka) {
            this.OooOo0 = ka;
            this.OooOOoo = ka.OooO00o.iterator();
        }

        public final int OooO00o() {
            return this.OooOo00;
        }

        @InterfaceC1993ka
        public final Iterator<T> OooO0O0() {
            return this.OooOOoo;
        }

        public final void OooO0OO(int i) {
            this.OooOo00 = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOo0.OooO0O0;
            int i = this.OooOo00;
            this.OooOo00 = i + 1;
            if (i < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            return (R) interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), this.OooOOoo.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KA(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transformer");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = interfaceC4244oo0OO0oo;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<R> iterator() {
        return new OooO00o(this);
    }
}
