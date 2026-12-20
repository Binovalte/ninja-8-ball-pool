package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class oOOOOoO0 implements InterfaceC0699Jm<Drawable, byte[]> {
    public final InterfaceC2734o0OOOo0 OooO00o;
    public final InterfaceC0699Jm<Bitmap, byte[]> OooO0O0;
    public final InterfaceC0699Jm<C4304oo0o00O0, byte[]> OooO0OO;

    public oOOOOoO0(@InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, @InterfaceC1485da InterfaceC0699Jm<Bitmap, byte[]> interfaceC0699Jm, @InterfaceC1485da InterfaceC0699Jm<C4304oo0o00O0, byte[]> interfaceC0699Jm2) {
        this.OooO00o = interfaceC2734o0OOOo0;
        this.OooO0O0 = interfaceC0699Jm;
        this.OooO0OO = interfaceC0699Jm2;
    }

    @Override // com.ninja.engine.InterfaceC0699Jm
    @InterfaceC0711Ka
    public InterfaceC5371vm<byte[]> OooO00o(@InterfaceC1485da InterfaceC5371vm<Drawable> interfaceC5371vm, @InterfaceC1485da C0466Bc c0466Bc) {
        Drawable drawable = interfaceC5371vm.get();
        if (drawable instanceof BitmapDrawable) {
            return this.OooO0O0.OooO00o(C2739o0OOOoO0.OooO0o0(((BitmapDrawable) drawable).getBitmap(), this.OooO00o), c0466Bc);
        }
        if (drawable instanceof C4304oo0o00O0) {
            return this.OooO0OO.OooO00o(OooO0O0(interfaceC5371vm), c0466Bc);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1485da
    public static InterfaceC5371vm<C4304oo0o00O0> OooO0O0(@InterfaceC1485da InterfaceC5371vm<Drawable> interfaceC5371vm) {
        return interfaceC5371vm;
    }
}
