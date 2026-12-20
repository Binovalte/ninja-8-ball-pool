package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public final class O0000O implements Comparable<O0000O> {
    public static final int OooOo = 255;

    @InterfaceC1993ka
    public static final OooO00o OooOo0o = new OooO00o(null);

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final O0000O OooOoO0 = O0000O0.OooO00o();
    public final int OooOOoo;
    public final int OooOo0;
    public final int OooOo00;
    public final int OooOo0O;

    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public O0000O(int i, int i2) {
        this(i, i2, 0);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public int compareTo(@InterfaceC1993ka O0000O o0000o) {
        C4897ooooo0.OooOOOo(o0000o, "other");
        return this.OooOo0O - o0000o.OooOo0O;
    }

    public final int OooO0Oo() {
        return this.OooOOoo;
    }

    public final int OooO0o() {
        return this.OooOo0;
    }

    public final int OooO0o0() {
        return this.OooOo00;
    }

    public final boolean OooO0oo(int i, int i2) {
        int i3 = this.OooOOoo;
        return i3 > i || (i3 == i && this.OooOo00 >= i2);
    }

    public final boolean OooOO0(int i, int i2, int i3) {
        int i4;
        int i5 = this.OooOOoo;
        return i5 > i || (i5 == i && ((i4 = this.OooOo00) > i2 || (i4 == i2 && this.OooOo0 >= i3)));
    }

    public final int OooOO0O(int i, int i2, int i3) {
        if (new C4661ooOoOoo(0, 255).OooOOO0(i) && new C4661ooOoOoo(0, 255).OooOOO0(i2) && new C4661ooOoOoo(0, 255).OooOOO0(i3)) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        O0000O o0000o = obj instanceof O0000O ? (O0000O) obj : null;
        return o0000o != null && this.OooOo0O == o0000o.OooOo0O;
    }

    public int hashCode() {
        return this.OooOo0O;
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.OooOOoo);
        sb.append('.');
        sb.append(this.OooOo00);
        sb.append('.');
        sb.append(this.OooOo0);
        return sb.toString();
    }

    public O0000O(int i, int i2, int i3) {
        this.OooOOoo = i;
        this.OooOo00 = i2;
        this.OooOo0 = i3;
        this.OooOo0O = OooOO0O(i, i2, i3);
    }
}
