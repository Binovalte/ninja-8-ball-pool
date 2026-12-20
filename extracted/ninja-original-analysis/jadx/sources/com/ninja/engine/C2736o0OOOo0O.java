package com.ninja.engine;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2736o0OOOo0O implements InterfaceC2734o0OOOo0 {
    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public void OooO0Oo(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    @InterfaceC1485da
    public Bitmap OooO0o(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public long OooO0o0() {
        return 0L;
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    @InterfaceC1485da
    public Bitmap OooO0oO(int i, int i2, Bitmap.Config config) {
        return OooO0o(i, i2, config);
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public void OooO0O0() {
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public void OooO00o(int i) {
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public void OooO0OO(float f) {
    }
}
