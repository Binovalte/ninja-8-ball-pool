package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.r8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class C5067r8<T> {

    @InterfaceC0711Ka
    public T OooO00o;

    @InterfaceC0711Ka
    public T OooO0O0;

    public static boolean OooO00o(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public void OooO0O0(T t, T t2) {
        this.OooO00o = t;
        this.OooO0O0 = t2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2060ld)) {
            return false;
        }
        C2060ld c2060ld = (C2060ld) obj;
        return OooO00o(c2060ld.OooO00o, this.OooO00o) && OooO00o(c2060ld.OooO0O0, this.OooO0O0);
    }

    public int hashCode() {
        T t = this.OooO00o;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.OooO0O0;
        return iHashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.OooO00o) + " " + String.valueOf(this.OooO0O0) + "}";
    }
}
