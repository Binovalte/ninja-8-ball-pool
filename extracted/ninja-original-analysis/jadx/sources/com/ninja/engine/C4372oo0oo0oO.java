package com.ninja.engine;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4372oo0oo0oO extends AbstractC2740o0OOOoOo {
    public static final String OooO0oO = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";
    public static final byte[] OooO0oo = OooO0oO.getBytes(InterfaceC4889ooooOoO.OooO0O0);
    public final float OooO0OO;
    public final float OooO0Oo;
    public final float OooO0o;
    public final float OooO0o0;

    public C4372oo0oo0oO(float f, float f2, float f3, float f4) {
        this.OooO0OO = f;
        this.OooO0Oo = f2;
        this.OooO0o0 = f3;
        this.OooO0o = f4;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        messageDigest.update(OooO0oo);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.OooO0OO).putFloat(this.OooO0Oo).putFloat(this.OooO0o0).putFloat(this.OooO0o).array());
    }

    @Override // com.ninja.engine.AbstractC2740o0OOOoOo
    public Bitmap OooO0OO(@InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC1485da Bitmap bitmap, int i, int i2) {
        return IA.OooOOOo(interfaceC2734o0OOOo0, bitmap, this.OooO0OO, this.OooO0Oo, this.OooO0o0, this.OooO0o);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (!(obj instanceof C4372oo0oo0oO)) {
            return false;
        }
        C4372oo0oo0oO c4372oo0oo0oO = (C4372oo0oo0oO) obj;
        return this.OooO0OO == c4372oo0oo0oO.OooO0OO && this.OooO0Oo == c4372oo0oo0oO.OooO0Oo && this.OooO0o0 == c4372oo0oo0oO.OooO0o0 && this.OooO0o == c4372oo0oo0oO.OooO0o;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return C1465dF.OooOOOO(this.OooO0o, C1465dF.OooOOOO(this.OooO0o0, C1465dF.OooOOOO(this.OooO0Oo, C1465dF.OooOOo0(-2013597734, C1465dF.OooOOO(this.OooO0OO)))));
    }
}
