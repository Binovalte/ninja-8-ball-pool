package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3486oOO00oo extends C0455Ao {

    @InterfaceC1993ka
    public static final C3486oOO00oo OooOoOO = new C3486oOO00oo();

    public C3486oOO00oo() {
        super(C1443cy.OooO0OO, C1443cy.OooO0Oo, C1443cy.OooO0o0, C1443cy.OooO00o);
    }

    @Override // com.ninja.engine.C0455Ao, com.ninja.engine.AbstractC3848oOoOOOoO, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    public final void o0000oo0() {
        super.close();
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        return "Dispatchers.Default";
    }
}
