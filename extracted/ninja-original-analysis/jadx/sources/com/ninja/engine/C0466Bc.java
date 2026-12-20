package com.ninja.engine;

import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.Bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0466Bc implements InterfaceC4889ooooOoO {
    public final C2569o00ooo0o<C5293uc<?>, Object> OooO0OO = new C2949o0o0o00O();

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void OooO0oO(@InterfaceC1485da C5293uc<T> c5293uc, @InterfaceC1485da Object obj, @InterfaceC1485da MessageDigest messageDigest) {
        c5293uc.OooO0oo(obj, messageDigest);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        for (int i = 0; i < this.OooO0OO.size(); i++) {
            OooO0oO(this.OooO0OO.OooO(i), this.OooO0OO.OooOOO0(i), messageDigest);
        }
    }

    @InterfaceC0711Ka
    public <T> T OooO0OO(@InterfaceC1485da C5293uc<T> c5293uc) {
        return this.OooO0OO.containsKey(c5293uc) ? (T) this.OooO0OO.get(c5293uc) : c5293uc.OooO0Oo();
    }

    public void OooO0Oo(@InterfaceC1485da C0466Bc c0466Bc) {
        this.OooO0OO.OooOO0(c0466Bc.OooO0OO);
    }

    @InterfaceC1485da
    public <T> C0466Bc OooO0o(@InterfaceC1485da C5293uc<T> c5293uc, @InterfaceC1485da T t) {
        this.OooO0OO.put(c5293uc, t);
        return this;
    }

    public C0466Bc OooO0o0(@InterfaceC1485da C5293uc<?> c5293uc) {
        this.OooO0OO.remove(c5293uc);
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (obj instanceof C0466Bc) {
            return this.OooO0OO.equals(((C0466Bc) obj).OooO0OO);
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return this.OooO0OO.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.OooO0OO + '}';
    }
}
