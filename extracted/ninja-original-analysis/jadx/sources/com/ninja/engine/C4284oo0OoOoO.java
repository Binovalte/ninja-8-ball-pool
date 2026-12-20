package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.oo0OoOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4284oo0OoOoO<T> implements InterfaceC1367bq<T> {

    @InterfaceC1993ka
    public final InterfaceC4236oo0OO00o<T> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<T, T> OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oo0OoOoO$OooO00o */
    public static final class OooO00o implements Iterator<T>, InterfaceC4855oooo0o0o {

        @InterfaceC0687Ja
        public T OooOOoo;
        public final /* synthetic */ C4284oo0OoOoO<T> OooOo0;
        public int OooOo00 = -2;

        public OooO00o(C4284oo0OoOoO<T> c4284oo0OoOoO) {
            this.OooOo0 = c4284oo0OoOoO;
        }

        private final void OooO00o() {
            T t;
            if (this.OooOo00 == -2) {
                t = (T) this.OooOo0.OooO00o.OooOO0O();
            } else {
                InterfaceC4234oo0OO00 interfaceC4234oo0OO00 = this.OooOo0.OooO0O0;
                T t2 = this.OooOOoo;
                C4897ooooo0.OooOOO0(t2);
                t = (T) interfaceC4234oo0OO00.OooOoO(t2);
            }
            this.OooOOoo = t;
            this.OooOo00 = t == null ? 0 : 1;
        }

        @InterfaceC0687Ja
        public final T OooO0O0() {
            return this.OooOOoo;
        }

        public final int OooO0OO() {
            return this.OooOo00;
        }

        public final void OooO0o0(@InterfaceC0687Ja T t) {
            this.OooOOoo = t;
        }

        public final void OooO0oO(int i) {
            this.OooOo00 = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.OooOo00 < 0) {
                OooO00o();
            }
            return this.OooOo00 == 1;
        }

        @Override // java.util.Iterator
        @InterfaceC1993ka
        public T next() {
            if (this.OooOo00 < 0) {
                OooO00o();
            }
            if (this.OooOo00 == 0) {
                throw new NoSuchElementException();
            }
            T t = this.OooOOoo;
            C4897ooooo0.OooOOO(t, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.OooOo00 = -1;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4284oo0OoOoO(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "getInitialValue");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "getNextValue");
        this.OooO00o = interfaceC4236oo0OO00o;
        this.OooO0O0 = interfaceC4234oo0OO00;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<T> iterator() {
        return new OooO00o(this);
    }
}
