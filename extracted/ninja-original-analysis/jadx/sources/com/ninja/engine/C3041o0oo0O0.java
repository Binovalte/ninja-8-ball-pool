package com.ninja.engine;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3041o0oo0O0 extends AbstractC2740o0OOOoOo {
    public static final int OooO0OO = 1;
    public static final String OooO0Oo = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1";
    public static final byte[] OooO0o0 = OooO0Oo.getBytes(InterfaceC4889ooooOoO.OooO0O0);

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        messageDigest.update(OooO0o0);
    }

    @Override // com.ninja.engine.AbstractC2740o0OOOoOo
    public Bitmap OooO0OO(@InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC1485da Bitmap bitmap, int i, int i2) {
        return IA.OooO0Oo(interfaceC2734o0OOOo0, bitmap, i, i2);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        return obj instanceof C3041o0oo0O0;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return 1101716364;
    }
}
