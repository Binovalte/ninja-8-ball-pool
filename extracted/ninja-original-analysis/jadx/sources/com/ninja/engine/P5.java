package com.ninja.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class P5 implements InterfaceC4889ooooOoO {

    @InterfaceC1485da
    public final String OooO0OO;
    public final long OooO0Oo;
    public final int OooO0o0;

    public P5(@InterfaceC0711Ka String str, long j, int i) {
        this.OooO0OO = str == null ? "" : str;
        this.OooO0Oo = j;
        this.OooO0o0 = i;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.OooO0Oo).putInt(this.OooO0o0).array());
        messageDigest.update(this.OooO0OO.getBytes(InterfaceC4889ooooOoO.OooO0O0));
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        P5 p5 = (P5) obj;
        return this.OooO0Oo == p5.OooO0Oo && this.OooO0o0 == p5.OooO0o0 && this.OooO0OO.equals(p5.OooO0OO);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        int iHashCode = this.OooO0OO.hashCode() * 31;
        long j = this.OooO0Oo;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.OooO0o0;
    }
}
