package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: renamed from: com.ninja.engine.wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5429wm implements InterfaceC0478Bm<Uri, Bitmap> {
    public final C0524Dm OooO00o;
    public final InterfaceC2734o0OOOo0 OooO0O0;

    public C5429wm(C0524Dm c0524Dm, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        this.OooO00o = c0524Dm;
        this.OooO0O0 = interfaceC2734o0OOOo0;
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public InterfaceC5371vm<Bitmap> OooO00o(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        InterfaceC5371vm<Drawable> interfaceC5371vmOooO00o = this.OooO00o.OooO00o(uri, i, i2, c0466Bc);
        if (interfaceC5371vmOooO00o == null) {
            return null;
        }
        return C3611oOOOo0.OooO00o(this.OooO0O0, interfaceC5371vmOooO00o.get(), i, i2);
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da Uri uri, @InterfaceC1485da C0466Bc c0466Bc) {
        return "android.resource".equals(uri.getScheme());
    }
}
