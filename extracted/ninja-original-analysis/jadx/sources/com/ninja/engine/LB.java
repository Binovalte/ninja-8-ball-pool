package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class LB<A, B, C> implements Serializable {
    public final A OooOOoo;
    public final C OooOo0;
    public final B OooOo00;

    public LB(A a, B b, C c) {
        this.OooOOoo = a;
        this.OooOo00 = b;
        this.OooOo0 = c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LB OooO0o0(LB lb, Object obj, Object obj2, Object obj3, int i, Object obj4) {
        if ((i & 1) != 0) {
            obj = lb.OooOOoo;
        }
        if ((i & 2) != 0) {
            obj2 = lb.OooOo00;
        }
        if ((i & 4) != 0) {
            obj3 = lb.OooOo0;
        }
        return lb.OooO0Oo(obj, obj2, obj3);
    }

    public final A OooO00o() {
        return this.OooOOoo;
    }

    public final B OooO0O0() {
        return this.OooOo00;
    }

    public final C OooO0OO() {
        return this.OooOo0;
    }

    @InterfaceC1993ka
    public final LB<A, B, C> OooO0Oo(A a, B b, C c) {
        return new LB<>(a, b, c);
    }

    public final A OooO0o() {
        return this.OooOOoo;
    }

    public final B OooO0oO() {
        return this.OooOo00;
    }

    public final C OooO0oo() {
        return this.OooOo0;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LB)) {
            return false;
        }
        LB lb = (LB) obj;
        return C4897ooooo0.OooO0oO(this.OooOOoo, lb.OooOOoo) && C4897ooooo0.OooO0oO(this.OooOo00, lb.OooOo00) && C4897ooooo0.OooO0oO(this.OooOo0, lb.OooOo0);
    }

    public int hashCode() {
        A a = this.OooOOoo;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.OooOo00;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.OooOo0;
        return iHashCode2 + (c != null ? c.hashCode() : 0);
    }

    @InterfaceC1993ka
    public String toString() {
        return '(' + this.OooOOoo + ", " + this.OooOo00 + ", " + this.OooOo0 + ')';
    }
}
