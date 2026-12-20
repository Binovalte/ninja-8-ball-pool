package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2060ld<F, S> {
    public final F OooO00o;
    public final S OooO0O0;

    public C2060ld(F f, S s) {
        this.OooO00o = f;
        this.OooO0O0 = s;
    }

    @InterfaceC1485da
    public static <A, B> C2060ld<A, B> OooO00o(A a, B b) {
        return new C2060ld<>(a, b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2060ld)) {
            return false;
        }
        C2060ld c2060ld = (C2060ld) obj;
        return C5360vb.OooO00o(c2060ld.OooO00o, this.OooO00o) && C5360vb.OooO00o(c2060ld.OooO0O0, this.OooO0O0);
    }

    public int hashCode() {
        F f = this.OooO00o;
        int iHashCode = f == null ? 0 : f.hashCode();
        S s = this.OooO0O0;
        return iHashCode ^ (s != null ? s.hashCode() : 0);
    }

    @InterfaceC1485da
    public String toString() {
        return "Pair{" + this.OooO00o + " " + this.OooO0O0 + "}";
    }
}
