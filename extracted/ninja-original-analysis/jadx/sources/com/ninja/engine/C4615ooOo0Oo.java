package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4615ooOo0Oo<T> {
    public final int OooO00o;
    public final T OooO0O0;

    public C4615ooOo0Oo(int i, T t) {
        this.OooO00o = i;
        this.OooO0O0 = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C4615ooOo0Oo OooO0Oo(C4615ooOo0Oo c4615ooOo0Oo, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = c4615ooOo0Oo.OooO00o;
        }
        if ((i2 & 2) != 0) {
            obj = c4615ooOo0Oo.OooO0O0;
        }
        return c4615ooOo0Oo.OooO0OO(i, obj);
    }

    public final int OooO00o() {
        return this.OooO00o;
    }

    public final T OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC1993ka
    public final C4615ooOo0Oo<T> OooO0OO(int i, T t) {
        return new C4615ooOo0Oo<>(i, t);
    }

    public final T OooO0o() {
        return this.OooO0O0;
    }

    public final int OooO0o0() {
        return this.OooO00o;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4615ooOo0Oo)) {
            return false;
        }
        C4615ooOo0Oo c4615ooOo0Oo = (C4615ooOo0Oo) obj;
        return this.OooO00o == c4615ooOo0Oo.OooO00o && C4897ooooo0.OooO0oO(this.OooO0O0, c4615ooOo0Oo.OooO0O0);
    }

    public int hashCode() {
        int i = this.OooO00o * 31;
        T t = this.OooO0O0;
        return i + (t == null ? 0 : t.hashCode());
    }

    @InterfaceC1993ka
    public String toString() {
        return "IndexedValue(index=" + this.OooO00o + ", value=" + this.OooO0O0 + ')';
    }
}
