package com.ninja.engine;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.An, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0454An extends AbstractC2740o0OOOoOo {
    public static final String OooO0Oo = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";
    public static final byte[] OooO0o0 = OooO0Oo.getBytes(InterfaceC4889ooooOoO.OooO0O0);
    public final int OooO0OO;

    public C0454An(int i) {
        C1760hh.OooO0O0(i > 0, "roundingRadius must be greater than 0.");
        this.OooO0OO = i;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        messageDigest.update(OooO0o0);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.OooO0OO).array());
    }

    @Override // com.ninja.engine.AbstractC2740o0OOOoOo
    public Bitmap OooO0OO(@InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC1485da Bitmap bitmap, int i, int i2) {
        return IA.OooOOo0(interfaceC2734o0OOOo0, bitmap, this.OooO0OO);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        return (obj instanceof C0454An) && this.OooO0OO == ((C0454An) obj).OooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return C1465dF.OooOOo0(-569625254, C1465dF.OooOOOo(this.OooO0OO));
    }
}
