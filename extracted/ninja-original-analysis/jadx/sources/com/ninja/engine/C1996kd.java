package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1996kd<A, B> implements Serializable {
    public final A OooOOoo;
    public final B OooOo00;

    public C1996kd(A a, B b) {
        this.OooOOoo = a;
        this.OooOo00 = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C1996kd OooO0Oo(C1996kd c1996kd, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = c1996kd.OooOOoo;
        }
        if ((i & 2) != 0) {
            obj2 = c1996kd.OooOo00;
        }
        return c1996kd.OooO0OO(obj, obj2);
    }

    public final A OooO00o() {
        return this.OooOOoo;
    }

    public final B OooO0O0() {
        return this.OooOo00;
    }

    @InterfaceC1993ka
    public final C1996kd<A, B> OooO0OO(A a, B b) {
        return new C1996kd<>(a, b);
    }

    public final B OooO0o() {
        return this.OooOo00;
    }

    public final A OooO0o0() {
        return this.OooOOoo;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1996kd)) {
            return false;
        }
        C1996kd c1996kd = (C1996kd) obj;
        return C4897ooooo0.OooO0oO(this.OooOOoo, c1996kd.OooOOoo) && C4897ooooo0.OooO0oO(this.OooOo00, c1996kd.OooOo00);
    }

    public int hashCode() {
        A a = this.OooOOoo;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.OooOo00;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    @InterfaceC1993ka
    public String toString() {
        return '(' + this.OooOOoo + ", " + this.OooOo00 + ')';
    }
}
