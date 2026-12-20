package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.5")
@InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
public class AD implements Iterable<C5399wD>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final OooO00o OooOo0O = new OooO00o(null);
    public final long OooOOoo;
    public final long OooOo0;
    public final long OooOo00;

    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final AD OooO00o(long j, long j2, long j3) {
            return new AD(j, j2, j3, null);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public AD(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j3 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.OooOOoo = j;
        this.OooOo00 = GD.OooO0OO(j, j2, j3);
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

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof AD) {
            if (!isEmpty() || !((AD) obj).isEmpty()) {
                AD ad = (AD) obj;
                if (this.OooOOoo != ad.OooOOoo || this.OooOo00 != ad.OooOo00 || this.OooOo0 != ad.OooOo0) {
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
        long j = this.OooOOoo;
        int iOooOO0o = ((int) C5399wD.OooOO0o(j ^ C5399wD.OooOO0o(j >>> 32))) * 31;
        long j2 = this.OooOo00;
        int iOooOO0o2 = (iOooOO0o + ((int) C5399wD.OooOO0o(j2 ^ C5399wD.OooOO0o(j2 >>> 32)))) * 31;
        long j3 = this.OooOo0;
        return ((int) (j3 ^ (j3 >>> 32))) + iOooOO0o2;
    }

    public boolean isEmpty() {
        long j = this.OooOo0;
        int iCompare = Long.compare(this.OooOOoo ^ Long.MIN_VALUE, this.OooOo00 ^ Long.MIN_VALUE);
        if (j > 0) {
            if (iCompare <= 0) {
                return false;
            }
        } else if (iCompare >= 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    @InterfaceC1993ka
    public final Iterator<C5399wD> iterator() {
        return new BD(this.OooOOoo, this.OooOo00, this.OooOo0, null);
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb;
        long j;
        if (this.OooOo0 > 0) {
            sb = new StringBuilder();
            sb.append((Object) C5399wD.Oooooo0(this.OooOOoo));
            sb.append("..");
            sb.append((Object) C5399wD.Oooooo0(this.OooOo00));
            sb.append(" step ");
            j = this.OooOo0;
        } else {
            sb = new StringBuilder();
            sb.append((Object) C5399wD.Oooooo0(this.OooOOoo));
            sb.append(" downTo ");
            sb.append((Object) C5399wD.Oooooo0(this.OooOo00));
            sb.append(" step ");
            j = -this.OooOo0;
        }
        sb.append(j);
        return sb.toString();
    }

    public /* synthetic */ AD(long j, long j2, long j3, C3469oOO000oo c3469oOO000oo) {
        this(j, j2, j3);
    }
}
