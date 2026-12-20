package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.9")
@InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
public final class Hz<T> {
    public final T OooO00o;
    public final long OooO0O0;

    public Hz(T t, long j) {
        this.OooO00o = t;
        this.OooO0O0 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Hz OooO0Oo(Hz hz, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = hz.OooO00o;
        }
        if ((i & 2) != 0) {
            j = hz.OooO0O0;
        }
        return hz.OooO0OO(obj, j);
    }

    public final T OooO00o() {
        return this.OooO00o;
    }

    public final long OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC1993ka
    public final Hz<T> OooO0OO(T t, long j) {
        return new Hz<>(t, j, null);
    }

    public final T OooO0o() {
        return this.OooO00o;
    }

    public final long OooO0o0() {
        return this.OooO0O0;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Hz)) {
            return false;
        }
        Hz hz = (Hz) obj;
        return C4897ooooo0.OooO0oO(this.OooO00o, hz.OooO00o) && C3664oOOo00o0.OooOOo(this.OooO0O0, hz.OooO0O0);
    }

    public int hashCode() {
        T t = this.OooO00o;
        return ((t == null ? 0 : t.hashCode()) * 31) + C3664oOOo00o0.OoooOoO(this.OooO0O0);
    }

    @InterfaceC1993ka
    public String toString() {
        return "TimedValue(value=" + this.OooO00o + ", duration=" + ((Object) C3664oOOo00o0.o0ooOO0(this.OooO0O0)) + ')';
    }

    public /* synthetic */ Hz(Object obj, long j, C3469oOO000oo c3469oOO000oo) {
        this(obj, j);
    }
}
