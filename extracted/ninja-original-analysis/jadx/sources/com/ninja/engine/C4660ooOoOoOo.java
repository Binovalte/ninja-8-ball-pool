package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4660ooOoOoOo implements Iterable<Integer>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final OooO00o OooOo0O = new OooO00o(null);
    public final int OooOOoo;
    public final int OooOo0;
    public final int OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.ooOoOoOo$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final C4660ooOoOoOo OooO00o(int i, int i2, int i3) {
            return new C4660ooOoOoOo(i, i2, i3);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C4660ooOoOoOo(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.OooOOoo = i;
        this.OooOo00 = C1631fi.OooO0OO(i, i2, i3);
        this.OooOo0 = i3;
    }

    public final int OooO() {
        return this.OooOo00;
    }

    public final int OooO0oo() {
        return this.OooOOoo;
    }

    public final int OooOO0() {
        return this.OooOo0;
    }

    @Override // java.lang.Iterable
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public AbstractC4652ooOoOOoO iterator() {
        return new C4662ooOoOoo0(this.OooOOoo, this.OooOo00, this.OooOo0);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C4660ooOoOoOo) {
            if (!isEmpty() || !((C4660ooOoOoOo) obj).isEmpty()) {
                C4660ooOoOoOo c4660ooOoOoOo = (C4660ooOoOoOo) obj;
                if (this.OooOOoo != c4660ooOoOoOo.OooOOoo || this.OooOo00 != c4660ooOoOoOo.OooOo00 || this.OooOo0 != c4660ooOoOoOo.OooOo0) {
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
            if (this.OooOOoo <= this.OooOo00) {
                return false;
            }
        } else if (this.OooOOoo >= this.OooOo00) {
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
