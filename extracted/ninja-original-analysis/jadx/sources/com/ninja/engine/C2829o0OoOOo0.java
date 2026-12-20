package com.ninja.engine;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2829o0OoOOo0 implements InterfaceC0478Bm<ByteBuffer, Bitmap> {
    public final C3147oI OooO00o;

    public C2829o0OoOOo0(C3147oI c3147oI) {
        this.OooO00o = c3147oI;
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da ByteBuffer byteBuffer, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooO0Oo(C2832o0OoOo.OooO0oO(byteBuffer), i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooOOO0(byteBuffer, c0466Bc);
    }
}
