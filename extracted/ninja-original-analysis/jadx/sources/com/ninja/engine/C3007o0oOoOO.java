package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3007o0oOoOO implements Iterable<Character>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final OooO00o OooOo0O = new OooO00o(null);
    public final char OooOOoo;
    public final int OooOo0;
    public final char OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.o0oOoOO$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final C3007o0oOoOO OooO00o(char c, char c2, int i) {
            return new C3007o0oOoOO(c, c2, i);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C3007o0oOoOO(char c, char c2, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.OooOOoo = c;
        this.OooOo00 = (char) C1631fi.OooO0OO(c, c2, i);
        this.OooOo0 = i;
    }

    public final char OooO() {
        return this.OooOo00;
    }

    public final char OooO0oo() {
        return this.OooOOoo;
    }

    public final int OooOO0() {
        return this.OooOo0;
    }

    @Override // java.lang.Iterable
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public AbstractC3008o0oOoOO0 iterator() {
        return new C3009o0oOoOOO(this.OooOOoo, this.OooOo00, this.OooOo0);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C3007o0oOoOO) {
            if (!isEmpty() || !((C3007o0oOoOO) obj).isEmpty()) {
                C3007o0oOoOO c3007o0oOoOO = (C3007o0oOoOO) obj;
                if (this.OooOOoo != c3007o0oOoOO.OooOOoo || this.OooOo00 != c3007o0oOoOO.OooOo00 || this.OooOo0 != c3007o0oOoOO.OooOo0) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.OooOOoo * 31) + this.OooOo00) * 31) + this.OooOo0;
    }

    public boolean isEmpty() {
        if (this.OooOo0 > 0) {
            if (C4897ooooo0.OooOo00(this.OooOOoo, this.OooOo00) <= 0) {
                return false;
            }
        } else if (C4897ooooo0.OooOo00(this.OooOOoo, this.OooOo00) >= 0) {
            return false;
        }
        return true;
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb;
        int i;
        if (this.OooOo0 > 0) {
            sb = new StringBuilder();
            sb.append(this.OooOOoo);
            sb.append("..");
            sb.append(this.OooOo00);
            sb.append(" step ");
            i = this.OooOo0;
        } else {
            sb = new StringBuilder();
            sb.append(this.OooOOoo);
            sb.append(" downTo ");
            sb.append(this.OooOo00);
            sb.append(" step ");
            i = -this.OooOo0;
        }
        sb.append(i);
        return sb.toString();
    }
}
