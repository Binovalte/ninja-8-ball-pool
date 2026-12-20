package com.ninja.engine;

import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.oO0oOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3412oO0oOOoo implements InterfaceC4889ooooOoO {
    public final InterfaceC4889ooooOoO OooO0OO;
    public final InterfaceC4889ooooOoO OooO0Oo;

    public C3412oO0oOOoo(InterfaceC4889ooooOoO interfaceC4889ooooOoO, InterfaceC4889ooooOoO interfaceC4889ooooOoO2) {
        this.OooO0OO = interfaceC4889ooooOoO;
        this.OooO0Oo = interfaceC4889ooooOoO2;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        this.OooO0OO.OooO0O0(messageDigest);
        this.OooO0Oo.OooO0O0(messageDigest);
    }

    public InterfaceC4889ooooOoO OooO0OO() {
        return this.OooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (!(obj instanceof C3412oO0oOOoo)) {
            return false;
        }
        C3412oO0oOOoo c3412oO0oOOoo = (C3412oO0oOOoo) obj;
        return this.OooO0OO.equals(c3412oO0oOOoo.OooO0OO) && this.OooO0Oo.equals(c3412oO0oOOoo.OooO0Oo);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return (this.OooO0OO.hashCode() * 31) + this.OooO0Oo.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.OooO0OO + ", signature=" + this.OooO0Oo + '}';
    }
}
