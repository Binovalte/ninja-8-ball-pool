package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.o000o0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.4")
public class C2337o000o0Oo implements InterfaceC4250oo0OOo, Serializable {
    public final Object OooOOoo;
    public final int OooOo;
    public final String OooOo0;
    public final Class OooOo00;
    public final String OooOo0O;
    public final boolean OooOo0o;
    public final int OooOoO0;

    public C2337o000o0Oo(int i, Class cls, String str, String str2, int i2) {
        this(i, AbstractC2876o0o000O.OooOoO0, cls, str, str2, i2);
    }

    public InterfaceC4854oooo0o00 OooO0OO() {
        Class cls = this.OooOo00;
        if (cls == null) {
            return null;
        }
        return this.OooOo0o ? C1906jl.OooO0oO(cls) : C1906jl.OooO0Oo(cls);
    }

    @Override // com.ninja.engine.InterfaceC4250oo0OOo
    public int OooO0o() {
        return this.OooOo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2337o000o0Oo)) {
            return false;
        }
        C2337o000o0Oo c2337o000o0Oo = (C2337o000o0Oo) obj;
        return this.OooOo0o == c2337o000o0Oo.OooOo0o && this.OooOo == c2337o000o0Oo.OooOo && this.OooOoO0 == c2337o000o0Oo.OooOoO0 && C4897ooooo0.OooO0oO(this.OooOOoo, c2337o000o0Oo.OooOOoo) && C4897ooooo0.OooO0oO(this.OooOo00, c2337o000o0Oo.OooOo00) && this.OooOo0.equals(c2337o000o0Oo.OooOo0) && this.OooOo0O.equals(c2337o000o0Oo.OooOo0O);
    }

    public int hashCode() {
        Object obj = this.OooOOoo;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.OooOo00;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.OooOo0.hashCode()) * 31) + this.OooOo0O.hashCode()) * 31) + (this.OooOo0o ? 1231 : 1237)) * 31) + this.OooOo) * 31) + this.OooOoO0;
    }

    public String toString() {
        return C1906jl.OooOo0o(this);
    }

    public C2337o000o0Oo(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.OooOOoo = obj;
        this.OooOo00 = cls;
        this.OooOo0 = str;
        this.OooOo0O = str2;
        this.OooOo0o = (i2 & 1) == 1;
        this.OooOo = i;
        this.OooOoO0 = i2 >> 1;
    }
}
