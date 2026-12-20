package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1519e1 {

    @InterfaceC1993ka
    public final String OooO00o;

    @InterfaceC1993ka
    public final C4661ooOoOoo OooO0O0;

    public C1519e1(@InterfaceC1993ka String str, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(str, "value");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        this.OooO00o = str;
        this.OooO0O0 = c4661ooOoOoo;
    }

    public static /* synthetic */ C1519e1 OooO0Oo(C1519e1 c1519e1, String str, C4661ooOoOoo c4661ooOoOoo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c1519e1.OooO00o;
        }
        if ((i & 2) != 0) {
            c4661ooOoOoo = c1519e1.OooO0O0;
        }
        return c1519e1.OooO0OO(str, c4661ooOoOoo);
    }

    @InterfaceC1993ka
    public final String OooO00o() {
        return this.OooO00o;
    }

    @InterfaceC1993ka
    public final C4661ooOoOoo OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC1993ka
    public final C1519e1 OooO0OO(@InterfaceC1993ka String str, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(str, "value");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        return new C1519e1(str, c4661ooOoOoo);
    }

    @InterfaceC1993ka
    public final String OooO0o() {
        return this.OooO00o;
    }

    @InterfaceC1993ka
    public final C4661ooOoOoo OooO0o0() {
        return this.OooO0O0;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1519e1)) {
            return false;
        }
        C1519e1 c1519e1 = (C1519e1) obj;
        return C4897ooooo0.OooO0oO(this.OooO00o, c1519e1.OooO00o) && C4897ooooo0.OooO0oO(this.OooO0O0, c1519e1.OooO0O0);
    }

    public int hashCode() {
        return (this.OooO00o.hashCode() * 31) + this.OooO0O0.hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return "MatchGroup(value=" + this.OooO00o + ", range=" + this.OooO0O0 + ')';
    }
}
