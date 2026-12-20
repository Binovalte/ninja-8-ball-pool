package com.ninja.engine;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1560ea extends AbstractC3614oOOOo00O<Drawable> {
    public C1560ea(Drawable drawable) {
        super(drawable);
    }

    @InterfaceC0711Ka
    public static InterfaceC5371vm<Drawable> OooO0o0(@InterfaceC0711Ka Drawable drawable) {
        if (drawable != null) {
            return new C1560ea(drawable);
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return Math.max(1, this.OooOOoo.getIntrinsicWidth() * this.OooOOoo.getIntrinsicHeight() * 4);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Class<Drawable> OooO0OO() {
        return this.OooOOoo.getClass();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public void OooO00o() {
    }
}
