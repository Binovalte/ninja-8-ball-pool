package com.ninja.engine;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2739o0OOOoO0 implements InterfaceC5371vm<Bitmap>, InterfaceC4619ooOo0o {
    public final Bitmap OooOOoo;
    public final InterfaceC2734o0OOOo0 OooOo00;

    public C2739o0OOOoO0(@InterfaceC1485da Bitmap bitmap, @InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        this.OooOOoo = (Bitmap) C1760hh.OooO0o(bitmap, "Bitmap must not be null");
        this.OooOo00 = (InterfaceC2734o0OOOo0) C1760hh.OooO0o(interfaceC2734o0OOOo0, "BitmapPool must not be null");
    }

    @InterfaceC0711Ka
    public static C2739o0OOOoO0 OooO0o0(@InterfaceC0711Ka Bitmap bitmap, @InterfaceC1485da InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        if (bitmap == null) {
            return null;
        }
        return new C2739o0OOOoO0(bitmap, interfaceC2734o0OOOo0);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public void OooO00o() {
        this.OooOo00.OooO0Oo(this.OooOOoo);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return C1465dF.OooO(this.OooOOoo);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Class<Bitmap> OooO0OO() {
        return Bitmap.class;
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC4619ooOo0o
    public void initialize() {
        this.OooOOoo.prepareToDraw();
    }
}
