package com.ninja.engine;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oOo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3793oOo00o implements InterfaceC4889ooooOoO {
    public final Map<Class<?>, EA<?>> OooO;
    public final Object OooO0OO;
    public final int OooO0Oo;
    public final Class<?> OooO0o;
    public final int OooO0o0;
    public final Class<?> OooO0oO;
    public final InterfaceC4889ooooOoO OooO0oo;
    public final C0466Bc OooOO0;
    public int OooOO0O;

    public C3793oOo00o(Object obj, InterfaceC4889ooooOoO interfaceC4889ooooOoO, int i, int i2, Map<Class<?>, EA<?>> map, Class<?> cls, Class<?> cls2, C0466Bc c0466Bc) {
        this.OooO0OO = C1760hh.OooO0o0(obj);
        this.OooO0oo = (InterfaceC4889ooooOoO) C1760hh.OooO0o(interfaceC4889ooooOoO, "Signature must not be null");
        this.OooO0Oo = i;
        this.OooO0o0 = i2;
        this.OooO = (Map) C1760hh.OooO0o0(map);
        this.OooO0o = (Class) C1760hh.OooO0o(cls, "Resource class must not be null");
        this.OooO0oO = (Class) C1760hh.OooO0o(cls2, "Transcode class must not be null");
        this.OooOO0 = (C0466Bc) C1760hh.OooO0o0(c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (!(obj instanceof C3793oOo00o)) {
            return false;
        }
        C3793oOo00o c3793oOo00o = (C3793oOo00o) obj;
        return this.OooO0OO.equals(c3793oOo00o.OooO0OO) && this.OooO0oo.equals(c3793oOo00o.OooO0oo) && this.OooO0o0 == c3793oOo00o.OooO0o0 && this.OooO0Oo == c3793oOo00o.OooO0Oo && this.OooO.equals(c3793oOo00o.OooO) && this.OooO0o.equals(c3793oOo00o.OooO0o) && this.OooO0oO.equals(c3793oOo00o.OooO0oO) && this.OooOO0.equals(c3793oOo00o.OooOO0);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        if (this.OooOO0O == 0) {
            int iHashCode = this.OooO0OO.hashCode();
            this.OooOO0O = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.OooO0oo.hashCode()) * 31) + this.OooO0Oo) * 31) + this.OooO0o0;
            this.OooOO0O = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.OooO.hashCode();
            this.OooOO0O = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.OooO0o.hashCode();
            this.OooOO0O = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.OooO0oO.hashCode();
            this.OooOO0O = iHashCode5;
            this.OooOO0O = (iHashCode5 * 31) + this.OooOO0.hashCode();
        }
        return this.OooOO0O;
    }

    public String toString() {
        return "EngineKey{model=" + this.OooO0OO + ", width=" + this.OooO0Oo + ", height=" + this.OooO0o0 + ", resourceClass=" + this.OooO0o + ", transcodeClass=" + this.OooO0oO + ", signature=" + this.OooO0oo + ", hashCode=" + this.OooOO0O + ", transformations=" + this.OooO + ", options=" + this.OooOO0 + '}';
    }
}
