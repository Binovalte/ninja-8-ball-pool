package com.ninja.engine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3054o0oo0o00 extends CoordinatorLayout implements InterfaceC3059o0oo0oOo {

    @InterfaceC1485da
    public final C3056o0oo0o0o OoooOOo;

    public C3054o0oo0o00(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // com.ninja.engine.InterfaceC3059o0oo0oOo
    public void OooO00o() {
        this.OoooOOo.OooO00o();
    }

    @Override // com.ninja.engine.InterfaceC3059o0oo0oOo
    public void OooO0O0() {
        this.OoooOOo.OooO0O0();
    }

    @Override // com.ninja.engine.C3056o0oo0o0o.OooO00o
    public void OooO0OO(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.ninja.engine.C3056o0oo0o0o.OooO00o
    public boolean OooO0Oo() {
        return super.isOpaque();
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC3059o0oo0oOo
    public void draw(Canvas canvas) {
        C3056o0oo0o0o c3056o0oo0o0o = this.OoooOOo;
        if (c3056o0oo0o0o != null) {
            c3056o0oo0o0o.OooO0OO(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // com.ninja.engine.InterfaceC3059o0oo0oOo
    @InterfaceC0711Ka
    public Drawable getCircularRevealOverlayDrawable() {
        return this.OoooOOo.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC3059o0oo0oOo
    public int getCircularRevealScrimColor() {
        return this.OoooOOo.OooO0oo();
    }

    @Override // com.ninja.engine.InterfaceC3059o0oo0oOo
    @InterfaceC0711Ka
    public InterfaceC3059o0oo0oOo.C3061OooO0o0 getRevealInfo() {
        return this.OoooOOo.OooOO0();
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC3059o0oo0oOo
    public boolean isOpaque() {
        C3056o0oo0o0o c3056o0oo0o0o = this.OoooOOo;
        return c3056o0oo0o0o != null ? c3056o0oo0o0o.OooOO0o() : super.isOpaque();
    }

    @Override // com.ninja.engine.InterfaceC3059o0oo0oOo
    public void setCircularRevealOverlayDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.OoooOOo.OooOOO0(drawable);
    }

    @Override // com.ninja.engine.InterfaceC3059o0oo0oOo
    public void setCircularRevealScrimColor(@InterfaceC3158oO0000O int i) {
        this.OoooOOo.OooOOO(i);
    }

    @Override // com.ninja.engine.InterfaceC3059o0oo0oOo
    public void setRevealInfo(@InterfaceC0711Ka InterfaceC3059o0oo0oOo.C3061OooO0o0 c3061OooO0o0) {
        this.OoooOOo.OooOOOO(c3061OooO0o0);
    }

    public C3054o0oo0o00(@InterfaceC1485da Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OoooOOo = new C3056o0oo0o0o(this);
    }
}
