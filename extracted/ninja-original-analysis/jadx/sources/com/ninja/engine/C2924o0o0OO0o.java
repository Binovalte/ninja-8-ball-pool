package com.ninja.engine;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2924o0o0OO0o extends AbstractC2740o0OOOoOo {
    public static final String OooO0OO = "com.bumptech.glide.load.resource.bitmap.CenterInside";
    public static final byte[] OooO0Oo = OooO0OO.getBytes(InterfaceC4889ooooOoO.OooO0O0);

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        messageDigest.update(OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC2740o0OOOoOo
    public Bitmap OooO0OO(@InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC1485da Bitmap bitmap, int i, int i2) {
        return IA.OooO0OO(interfaceC2734o0OOOo0, bitmap, i, i2);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        return obj instanceof C2924o0o0OO0o;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return -670243078;
    }
}
