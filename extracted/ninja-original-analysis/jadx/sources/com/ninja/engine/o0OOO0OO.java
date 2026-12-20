package com.ninja.engine;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class o0OOO0OO implements InterfaceC0699Jm<Bitmap, byte[]> {
    public final Bitmap.CompressFormat OooO00o;
    public final int OooO0O0;

    public o0OOO0OO() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // com.ninja.engine.InterfaceC0699Jm
    @InterfaceC0711Ka
    public InterfaceC5371vm<byte[]> OooO00o(@InterfaceC1485da InterfaceC5371vm<Bitmap> interfaceC5371vm, @InterfaceC1485da C0466Bc c0466Bc) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        interfaceC5371vm.get().compress(this.OooO00o, this.OooO0O0, byteArrayOutputStream);
        interfaceC5371vm.OooO00o();
        return new C3014o0oOoOoo(byteArrayOutputStream.toByteArray());
    }

    public o0OOO0OO(@InterfaceC1485da Bitmap.CompressFormat compressFormat, int i) {
        this.OooO00o = compressFormat;
        this.OooO0O0 = i;
    }
}
