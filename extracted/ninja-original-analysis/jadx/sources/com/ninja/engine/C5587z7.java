package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.z7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5587z7 {
    public Class<?> OooO00o;
    public Class<?> OooO0O0;
    public Class<?> OooO0OO;

    public C5587z7() {
    }

    public void OooO00o(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2) {
        OooO0O0(cls, cls2, null);
    }

    public void OooO0O0(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2, @InterfaceC0711Ka Class<?> cls3) {
        this.OooO00o = cls;
        this.OooO0O0 = cls2;
        this.OooO0OO = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C5587z7 c5587z7 = (C5587z7) obj;
        return this.OooO00o.equals(c5587z7.OooO00o) && this.OooO0O0.equals(c5587z7.OooO0O0) && C1465dF.OooO0o0(this.OooO0OO, c5587z7.OooO0OO);
    }

    public int hashCode() {
        int iHashCode = ((this.OooO00o.hashCode() * 31) + this.OooO0O0.hashCode()) * 31;
        Class<?> cls = this.OooO0OO;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.OooO00o + ", second=" + this.OooO0O0 + '}';
    }

    public C5587z7(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2) {
        OooO00o(cls, cls2);
    }

    public C5587z7(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2, @InterfaceC0711Ka Class<?> cls3) {
        OooO0O0(cls, cls2, cls3);
    }
}
