package com.ninja.engine;

import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4015ob implements InterfaceC4889ooooOoO {
    public final Object OooO0OO;

    public C4015ob(@InterfaceC1485da Object obj) {
        this.OooO0OO = C1760hh.OooO0o0(obj);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        messageDigest.update(this.OooO0OO.toString().getBytes(InterfaceC4889ooooOoO.OooO0O0));
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (obj instanceof C4015ob) {
            return this.OooO0OO.equals(((C4015ob) obj).OooO0OO);
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return this.OooO0OO.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.OooO0OO + '}';
    }
}
