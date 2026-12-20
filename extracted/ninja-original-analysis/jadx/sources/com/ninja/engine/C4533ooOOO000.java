package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOOO000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4533ooOOO000 implements Iterable<Long>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final OooO00o OooOo0O = new OooO00o(null);
    public final long OooOOoo;
    public final long OooOo0;
    public final long OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOO000$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final C4533ooOOO000 OooO00o(long j, long j2, long j3) {
            return new C4533ooOOO000(j, j2, j3);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C4533ooOOO000(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j3 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.OooOOoo = j;
        this.OooOo00 = C1631fi.OooO0Oo(j, j2, j3);
        this.OooOo0 = j3;
    }

    public final long OooO() {
        return this.OooOo00;
    }

    public final long OooO0oo() {
        return this.OooOOoo;
    }

    public final long OooOO0() {
        return this.OooOo0;
    }

    @Override // java.lang.Iterable
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public oOOO0O00 iterator() {
        return new C4535ooOOO00o(this.OooOOoo, this.OooOo00, this.OooOo0);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C4533ooOOO000) {
            if (!isEmpty() || !((C4533ooOOO000) obj).isEmpty()) {
                C4533ooOOO000 c4533ooOOO000 = (C4533ooOOO000) obj;
                if (this.OooOOoo != c4533ooOOO000.OooOOoo || this.OooOo00 != c4533ooOOO000.OooOo00 || this.OooOo0 != c4533ooOOO000.OooOo0) {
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
        long j = 31;
        long j2 = this.OooOOoo;
        long j3 = this.OooOo00;
        long j4 = j * (((j2 ^ (j2 >>> 32)) * j) + (j3 ^ (j3 >>> 32)));
        long j5 = this.OooOo0;
        return (int) (j4 + (j5 ^ (j5 >>> 32)));
    }

    public boolean isEmpty() {
        long j = this.OooOo0;
        long j2 = this.OooOOoo;
        long j3 = this.OooOo00;
        if (j > 0) {
            if (j2 <= j3) {
                return false;
            }
        } else if (j2 >= j3) {
            return false;
        }
        return true;
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb;
        long j;
        if (this.OooOo0 > 0) {
            sb = new StringBuilder();
            sb.append(this.OooOOoo);
            sb.append("..");
            sb.append(this.OooOo00);
            sb.append(" step ");
            j = this.OooOo0;
        } else {
            sb = new StringBuilder();
            sb.append(this.OooOOoo);
            sb.append(" downTo ");
            sb.append(this.OooOo00);
            sb.append(" step ");
            j = -this.OooOo0;
        }
        sb.append(j);
        return sb.toString();
    }
}
