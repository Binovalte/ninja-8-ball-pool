package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(18)
public class LG implements MG {
    public final ViewOverlay OooO00o;

    public LG(@InterfaceC1485da View view) {
        this.OooO00o = view.getOverlay();
    }

    @Override // com.ninja.engine.MG
    public void OooO00o(@InterfaceC1485da Drawable drawable) {
        this.OooO00o.add(drawable);
    }

    @Override // com.ninja.engine.MG
    public void OooO0O0(@InterfaceC1485da Drawable drawable) {
        this.OooO00o.remove(drawable);
    }
}
