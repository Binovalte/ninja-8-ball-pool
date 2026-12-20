package com.ninja.engine;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class Cv implements InterfaceC0478Bm<InputStream, Bitmap> {
    public final C3147oI OooO00o;
    public final InterfaceC2573o00oooOO OooO0O0;

    public Cv(C3147oI c3147oI, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO00o = c3147oI;
        this.OooO0O0 = interfaceC2573o00oooOO;
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da InputStream inputStream, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooO0Oo(inputStream, i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da InputStream inputStream, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return this.OooO00o.OooOO0o(inputStream, c0466Bc);
    }
}
