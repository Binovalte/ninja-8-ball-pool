package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: renamed from: com.ninja.engine.sG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(18)
public class C5156sG implements InterfaceC5218tG {
    public final ViewGroupOverlay OooO00o;

    public C5156sG(@InterfaceC1485da ViewGroup viewGroup) {
        this.OooO00o = viewGroup.getOverlay();
    }

    @Override // com.ninja.engine.MG
    public void OooO00o(@InterfaceC1485da Drawable drawable) {
        this.OooO00o.add(drawable);
    }

    @Override // com.ninja.engine.MG
    public void OooO0O0(@InterfaceC1485da Drawable drawable) {
        this.OooO00o.remove(drawable);
    }

    @Override // com.ninja.engine.InterfaceC5218tG
    public void OooO0OO(@InterfaceC1485da View view) {
        this.OooO00o.add(view);
    }

    @Override // com.ninja.engine.InterfaceC5218tG
    public void OooO0Oo(@InterfaceC1485da View view) {
        this.OooO00o.remove(view);
    }
}
