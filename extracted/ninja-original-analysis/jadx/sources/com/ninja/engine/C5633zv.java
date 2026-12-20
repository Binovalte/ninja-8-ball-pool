package com.ninja.engine;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.zv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5633zv implements InterfaceC0478Bm<InputStream, Bitmap> {
    public final C2386o00O0o OooO00o;

    public C5633zv(C2386o00O0o c2386o00O0o) {
        this.OooO00o = c2386o00O0o;
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da InputStream inputStream, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooO00o(inputStream, i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooO0OO(inputStream, c0466Bc);
    }
}
