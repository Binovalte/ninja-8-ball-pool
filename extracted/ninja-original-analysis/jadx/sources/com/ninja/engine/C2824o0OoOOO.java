package com.ninja.engine;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2824o0OoOOO implements InterfaceC0478Bm<ByteBuffer, Bitmap> {
    public final C3587oOOOO OooO00o;

    public C2824o0OoOOO(C3587oOOOO c3587oOOOO) {
        this.OooO00o = c3587oOOOO;
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da ByteBuffer byteBuffer, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooO0oo(byteBuffer, i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da C0466Bc c0466Bc) {
        return this.OooO00o.OooOo00(byteBuffer);
    }
}
