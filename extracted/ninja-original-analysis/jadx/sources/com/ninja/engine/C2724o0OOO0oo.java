package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.o0OOO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2724o0OOO0oo implements InterfaceC0557Em<BitmapDrawable> {
    public final InterfaceC2734o0OOOo0 OooO00o;
    public final InterfaceC0557Em<Bitmap> OooO0O0;

    public C2724o0OOO0oo(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC0557Em<Bitmap> interfaceC0557Em) {
        this.OooO00o = interfaceC2734o0OOOo0;
        this.OooO0O0 = interfaceC0557Em;
    }

    @Override // com.ninja.engine.InterfaceC0557Em
    @InterfaceC1485da
    public EnumC3764oOOooooO OooO00o(@InterfaceC1485da C0466Bc c0466Bc) {
        return this.OooO0O0.OooO00o(c0466Bc);
    }

    @Override // com.ninja.engine.InterfaceC3767oOo0000
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da InterfaceC5371vm<BitmapDrawable> interfaceC5371vm, @InterfaceC1485da File file, @InterfaceC1485da C0466Bc c0466Bc) {
        return this.OooO0O0.OooO0O0((Bitmap) new C2739o0OOOoO0(interfaceC5371vm.get().getBitmap(), this.OooO00o), file, c0466Bc);
    }
}
