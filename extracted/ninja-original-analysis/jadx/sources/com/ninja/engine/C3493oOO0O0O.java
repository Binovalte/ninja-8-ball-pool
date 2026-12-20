package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.oOO0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3493oOO0O0O implements InterfaceC1367bq<C4661ooOoOoo> {

    @InterfaceC1993ka
    public final CharSequence OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;

    @InterfaceC1993ka
    public final InterfaceC4244oo0OO0oo<CharSequence, Integer, C1996kd<Integer, Integer>> OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.oOO0O0O$OooO00o */
    public static final class OooO00o implements Iterator<C4661ooOoOoo>, InterfaceC4855oooo0o0o {
        public int OooOOoo = -1;
        public int OooOo0;
        public int OooOo00;

        @InterfaceC0687Ja
        public C4661ooOoOoo OooOo0O;
        public int OooOo0o;

        public OooO00o() {
            int iOooo0 = C0555Ek.Oooo0(C3493oOO0O0O.this.OooO0O0, 0, C3493oOO0O0O.this.OooO00o.length());
            this.OooOo00 = iOooo0;
            this.OooOo0 = iOooo0;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:19:0x0094  */
        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        private final void OooO00o() {
            C1996kd c1996kd;
            C4661ooOoOoo c4661ooOoOoo;
            if (this.OooOo0 < 0) {
                this.OooOOoo = 0;
                this.OooOo0O = null;
                return;
            }
            int i = -1;
            if (C3493oOO0O0O.this.OooO0OO > 0) {
                int i2 = this.OooOo0o + 1;
                this.OooOo0o = i2;
                if (i2 >= C3493oOO0O0O.this.OooO0OO) {
                    c4661ooOoOoo = new C4661ooOoOoo(this.OooOo00, C5051qw.o00O0oo0(C3493oOO0O0O.this.OooO00o));
                    this.OooOo0O = c4661ooOoOoo;
                } else if (this.OooOo0 > C3493oOO0O0O.this.OooO00o.length() && (c1996kd = (C1996kd) C3493oOO0O0O.this.OooO0Oo.Ooooo00(C3493oOO0O0O.this.OooO00o, Integer.valueOf(this.OooOo0))) != null) {
                    int iIntValue = ((Number) c1996kd.OooO00o()).intValue();
                    int iIntValue2 = ((Number) c1996kd.OooO0O0()).intValue();
                    this.OooOo0O = C0555Ek.o000o00o(this.OooOo00, iIntValue);
                    int i3 = iIntValue + iIntValue2;
                    this.OooOo00 = i3;
                    i = i3 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    c4661ooOoOoo = new C4661ooOoOoo(this.OooOo00, C5051qw.o00O0oo0(C3493oOO0O0O.this.OooO00o));
                    this.OooOo0O = c4661ooOoOoo;
                }
            } else {
                if (this.OooOo0 > C3493oOO0O0O.this.OooO00o.length()) {
                    c4661ooOoOoo = new C4661ooOoOoo(this.OooOo00, C5051qw.o00O0oo0(C3493oOO0O0O.this.OooO00o));
                } else {
                    int iIntValue3 = ((Number) c1996kd.OooO00o()).intValue();
                    int iIntValue4 = ((Number) c1996kd.OooO0O0()).intValue();
                    this.OooOo0O = C0555Ek.o000o00o(this.OooOo00, iIntValue3);
                    int i4 = iIntValue3 + iIntValue4;
                    this.OooOo00 = i4;
                    i = i4 + (iIntValue4 == 0 ? 1 : 0);
                }
                this.OooOo0O = c4661ooOoOoo;
            }
            this.OooOo0 = i;
            this.OooOOoo = 1;
        }

        @Override // java.util.Iterator
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
        public C4661ooOoOoo next() {
            if (this.OooOOoo == -1) {
                OooO00o();
            }
            if (this.OooOOoo == 0) {
                throw new NoSuchElementException();
            }
            C4661ooOoOoo c4661ooOoOoo = this.OooOo0O;
            C4897ooooo0.OooOOO(c4661ooOoOoo, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.OooOo0O = null;
            this.OooOOoo = -1;
            return c4661ooOoOoo;
        }

        public final int OooO0O0() {
            return this.OooOo0o;
        }

        public final int OooO0OO() {
            return this.OooOo00;
        }

        @InterfaceC0687Ja
        public final C4661ooOoOoo OooO0o0() {
            return this.OooOo0O;
        }

        public final int OooO0oO() {
            return this.OooOo0;
        }

        public final int OooO0oo() {
            return this.OooOOoo;
        }

        public final void OooOO0(int i) {
            this.OooOo0o = i;
        }

        public final void OooOO0O(int i) {
            this.OooOo00 = i;
        }

        public final void OooOO0o(@InterfaceC0687Ja C4661ooOoOoo c4661ooOoOoo) {
            this.OooOo0O = c4661ooOoOoo;
        }

        public final void OooOOO(int i) {
            this.OooOOoo = i;
        }

        public final void OooOOO0(int i) {
            this.OooOo0 = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.OooOOoo == -1) {
                OooO00o();
            }
            return this.OooOOoo == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3493oOO0O0O(@InterfaceC1993ka CharSequence charSequence, int i, int i2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super CharSequence, ? super Integer, C1996kd<Integer, Integer>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(charSequence, "input");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "getNextMatch");
        this.OooO00o = charSequence;
        this.OooO0O0 = i;
        this.OooO0OO = i2;
        this.OooO0Oo = interfaceC4244oo0OO0oo;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<C4661ooOoOoo> iterator() {
        return new OooO00o();
    }
}
