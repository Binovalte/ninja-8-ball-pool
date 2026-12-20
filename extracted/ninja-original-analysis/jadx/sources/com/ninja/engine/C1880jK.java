package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.jK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1880jK extends Drawable.ConstantState {
    public int OooO00o;
    public Drawable.ConstantState OooO0O0;
    public ColorStateList OooO0OO;
    public PorterDuff.Mode OooO0Oo;

    public C1880jK(@InterfaceC0711Ka C1880jK c1880jK) {
        this.OooO0OO = null;
        this.OooO0Oo = C1742hK.OooOoO0;
        if (c1880jK != null) {
            this.OooO00o = c1880jK.OooO00o;
            this.OooO0O0 = c1880jK.OooO0O0;
            this.OooO0OO = c1880jK.OooO0OO;
            this.OooO0Oo = c1880jK.OooO0Oo;
        }
    }

    public boolean OooO00o() {
        return this.OooO0O0 != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.OooO00o;
        Drawable.ConstantState constantState = this.OooO0O0;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    @InterfaceC1485da
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    @InterfaceC1485da
    public Drawable newDrawable(@InterfaceC0711Ka Resources resources) {
        return new C1810iK(this, resources);
    }
}
