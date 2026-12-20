package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2740o0OOOoOo implements EA<Bitmap> {
    @Override // com.ninja.engine.EA
    @InterfaceC1485da
    public final InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da InterfaceC5371vm<Bitmap> interfaceC5371vm, int i, int i2) {
        if (!C1465dF.OooOo(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0OooO0oo = com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oo();
        Bitmap bitmap = interfaceC5371vm.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapOooO0OO = OooO0OO(interfaceC2734o0OOOo0OooO0oo, bitmap, i, i2);
        return bitmap.equals(bitmapOooO0OO) ? interfaceC5371vm : C2739o0OOOoO0.OooO0o0(bitmapOooO0OO, interfaceC2734o0OOOo0OooO0oo);
    }

    public abstract Bitmap OooO0OO(@InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC1485da Bitmap bitmap, int i, int i2);
}
