package com.ninja.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.ym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5565ym implements InterfaceC4889ooooOoO {
    public static final J<Class<?>, byte[]> OooOO0O = new J<>(50);
    public final C0466Bc OooO;
    public final InterfaceC2573o00oooOO OooO0OO;
    public final InterfaceC4889ooooOoO OooO0Oo;
    public final int OooO0o;
    public final InterfaceC4889ooooOoO OooO0o0;
    public final int OooO0oO;
    public final Class<?> OooO0oo;
    public final EA<?> OooOO0;

    public C5565ym(InterfaceC2573o00oooOO interfaceC2573o00oooOO, InterfaceC4889ooooOoO interfaceC4889ooooOoO, InterfaceC4889ooooOoO interfaceC4889ooooOoO2, int i, int i2, EA<?> ea, Class<?> cls, C0466Bc c0466Bc) {
        this.OooO0OO = interfaceC2573o00oooOO;
        this.OooO0Oo = interfaceC4889ooooOoO;
        this.OooO0o0 = interfaceC4889ooooOoO2;
        this.OooO0o = i;
        this.OooO0oO = i2;
        this.OooOO0 = ea;
        this.OooO0oo = cls;
        this.OooO = c0466Bc;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.OooO0OO.OooO0OO(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.OooO0o).putInt(this.OooO0oO).array();
        this.OooO0o0.OooO0O0(messageDigest);
        this.OooO0Oo.OooO0O0(messageDigest);
        messageDigest.update(bArr);
        EA<?> ea = this.OooOO0;
        if (ea != null) {
            ea.OooO0O0(messageDigest);
        }
        this.OooO.OooO0O0(messageDigest);
        messageDigest.update(OooO0OO());
        this.OooO0OO.OooO0Oo(bArr);
    }

    public final byte[] OooO0OO() {
        J<Class<?>, byte[]> j = OooOO0O;
        byte[] bArrOooOO0O = j.OooOO0O(this.OooO0oo);
        if (bArrOooOO0O != null) {
            return bArrOooOO0O;
        }
        byte[] bytes = this.OooO0oo.getName().getBytes(InterfaceC4889ooooOoO.OooO0O0);
        j.OooOOOO(this.OooO0oo, bytes);
        return bytes;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (!(obj instanceof C5565ym)) {
            return false;
        }
        C5565ym c5565ym = (C5565ym) obj;
        return this.OooO0oO == c5565ym.OooO0oO && this.OooO0o == c5565ym.OooO0o && C1465dF.OooO0o0(this.OooOO0, c5565ym.OooOO0) && this.OooO0oo.equals(c5565ym.OooO0oo) && this.OooO0Oo.equals(c5565ym.OooO0Oo) && this.OooO0o0.equals(c5565ym.OooO0o0) && this.OooO.equals(c5565ym.OooO);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        int iHashCode = (((((this.OooO0Oo.hashCode() * 31) + this.OooO0o0.hashCode()) * 31) + this.OooO0o) * 31) + this.OooO0oO;
        EA<?> ea = this.OooOO0;
        if (ea != null) {
            iHashCode = (iHashCode * 31) + ea.hashCode();
        }
        return (((iHashCode * 31) + this.OooO0oo.hashCode()) * 31) + this.OooO.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.OooO0Oo + ", signature=" + this.OooO0o0 + ", width=" + this.OooO0o + ", height=" + this.OooO0oO + ", decodedResourceClass=" + this.OooO0oo + ", transformation='" + this.OooOO0 + "', options=" + this.OooO + '}';
    }
}
