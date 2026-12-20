package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.p6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4941p6<T1, T2, V> implements InterfaceC1367bq<V> {

    @InterfaceC1993ka
    public final InterfaceC1367bq<T1> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC1367bq<T2> OooO0O0;

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<T1, T2, V> OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.p6$OooO00o */
    public static final class OooO00o implements Iterator<V>, InterfaceC4855oooo0o0o {

        @InterfaceC1993ka
        public final Iterator<T1> OooOOoo;
        public final /* synthetic */ C4941p6<T1, T2, V> OooOo0;

        @InterfaceC1993ka
        public final Iterator<T2> OooOo00;

        public OooO00o(C4941p6<T1, T2, V> c4941p6) {
            this.OooOo0 = c4941p6;
            this.OooOOoo = c4941p6.OooO00o.iterator();
            this.OooOo00 = c4941p6.OooO0O0.iterator();
        }

        @InterfaceC1993ka
        public final Iterator<T1> OooO00o() {
            return this.OooOOoo;
        }

        @InterfaceC1993ka
        public final Iterator<T2> OooO0O0() {
            return this.OooOo00;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo.hasNext() && this.OooOo00.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return (V) this.OooOo0.OooO0OO.Ooooo00(this.OooOOoo.next(), this.OooOo00.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4941p6(@InterfaceC1993ka InterfaceC1367bq<? extends T1> interfaceC1367bq, @InterfaceC1993ka InterfaceC1367bq<? extends T2> interfaceC1367bq2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T1, ? super T2, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "sequence1");
        C4897ooooo0.OooOOOo(interfaceC1367bq2, "sequence2");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        this.OooO00o = interfaceC1367bq;
        this.OooO0O0 = interfaceC1367bq2;
        this.OooO0OO = interfaceC4244oo0OO0oo;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<V> iterator() {
        return new OooO00o(this);
    }
}
