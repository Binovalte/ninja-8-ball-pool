package com.ninja.engine;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5246tn extends AbstractC2740o0OOOoOo {
    public static final String OooO0Oo = "com.bumptech.glide.load.resource.bitmap.Rotate";
    public static final byte[] OooO0o0 = OooO0Oo.getBytes(InterfaceC4889ooooOoO.OooO0O0);
    public final int OooO0OO;

    public C5246tn(int i) {
        this.OooO0OO = i;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        messageDigest.update(OooO0o0);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.OooO0OO).array());
    }

    @Override // com.ninja.engine.AbstractC2740o0OOOoOo
    public Bitmap OooO0OO(@InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC1485da Bitmap bitmap, int i, int i2) {
        return IA.OooOOO(bitmap, this.OooO0OO);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        return (obj instanceof C5246tn) && this.OooO0OO == ((C5246tn) obj).OooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return C1465dF.OooOOo0(-950519196, C1465dF.OooOOOo(this.OooO0OO));
    }
}
