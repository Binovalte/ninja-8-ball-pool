package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.tD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.5")
@InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
public class C5215tD implements Iterable<C4948pD>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public static final OooO00o OooOo0O = new OooO00o(null);
    public final int OooOOoo;
    public final int OooOo0;
    public final int OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.tD$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final C5215tD OooO00o(int i, int i2, int i3) {
            return new C5215tD(i, i2, i3, null);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C5215tD(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.OooOOoo = i;
        this.OooOo00 = GD.OooO0Oo(i, i2, i3);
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

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C5215tD) {
            if (!isEmpty() || !((C5215tD) obj).isEmpty()) {
                C5215tD c5215tD = (C5215tD) obj;
                if (this.OooOOoo != c5215tD.OooOOoo || this.OooOo00 != c5215tD.OooOo00 || this.OooOo0 != c5215tD.OooOo0) {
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
            if (Integer.compare(this.OooOOoo ^ Integer.MIN_VALUE, this.OooOo00 ^ Integer.MIN_VALUE) <= 0) {
                return false;
            }
        } else if (Integer.compare(this.OooOOoo ^ Integer.MIN_VALUE, this.OooOo00 ^ Integer.MIN_VALUE) >= 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    @InterfaceC1993ka
    public final Iterator<C4948pD> iterator() {
        return new C5273uD(this.OooOOoo, this.OooOo00, this.OooOo0, null);
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb;
        int i;
        if (this.OooOo0 > 0) {
            sb = new StringBuilder();
            sb.append((Object) C4948pD.Oooooo0(this.OooOOoo));
            sb.append("..");
            sb.append((Object) C4948pD.Oooooo0(this.OooOo00));
            sb.append(" step ");
            i = this.OooOo0;
        } else {
            sb = new StringBuilder();
            sb.append((Object) C4948pD.Oooooo0(this.OooOOoo));
            sb.append(" downTo ");
            sb.append((Object) C4948pD.Oooooo0(this.OooOo00));
            sb.append(" step ");
            i = -this.OooOo0;
        }
        sb.append(i);
        return sb.toString();
    }

    public /* synthetic */ C5215tD(int i, int i2, int i3, C3469oOO000oo c3469oOO000oo) {
        this(i, i2, i3);
    }
}
