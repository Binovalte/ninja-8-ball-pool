package com.ninja.engine;

import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public final class C1413cd implements InterfaceC3062o0oo0oo {

    @InterfaceC1993ka
    public final Class<?> OooOOoo;

    @InterfaceC1993ka
    public final String OooOo00;

    public C1413cd(@InterfaceC1993ka Class<?> cls, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(cls, "jClass");
        C4897ooooo0.OooOOOo(str, "moduleName");
        this.OooOOoo = cls;
        this.OooOo00 = str;
    }

    @Override // com.ninja.engine.InterfaceC4854oooo0o00
    @InterfaceC1993ka
    public Collection<InterfaceC4847oooo0OOo<?>> OooO() {
        throw new O00000OO();
    }

    @Override // com.ninja.engine.InterfaceC3062o0oo0oo
    @InterfaceC1993ka
    public Class<?> OooOOOO() {
        return this.OooOOoo;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        return (obj instanceof C1413cd) && C4897ooooo0.OooO0oO(OooOOOO(), ((C1413cd) obj).OooOOOO());
    }

    public int hashCode() {
        return OooOOOO().hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOOOO().toString() + C1906jl.OooO0O0;
    }
}
