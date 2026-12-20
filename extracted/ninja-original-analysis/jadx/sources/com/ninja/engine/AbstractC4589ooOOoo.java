package com.ninja.engine;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4589ooOOoo<Z> extends AbstractC1471dH<ImageView, Z> implements InterfaceC1733hB.OooO00o {

    @InterfaceC0711Ka
    public Animatable OooOoo0;

    public AbstractC4589ooOOoo(ImageView imageView) {
        super(imageView);
    }

    @Override // com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.InterfaceC2873o0o00000
    public void OooO0O0() {
        Animatable animatable = this.OooOoo0;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.ninja.engine.InterfaceC1733hB.OooO00o
    public void OooO0OO(Drawable drawable) {
        ((ImageView) this.OooOo00).setImageDrawable(drawable);
    }

    @Override // com.ninja.engine.InterfaceC1733hB.OooO00o
    @InterfaceC0711Ka
    public Drawable OooO0Oo() {
        return ((ImageView) this.OooOo00).getDrawable();
    }

    @Override // com.ninja.engine.Nx
    public void OooOO0O(@InterfaceC1485da Z z, @InterfaceC0711Ka InterfaceC1733hB<? super Z> interfaceC1733hB) {
        if (interfaceC1733hB == null || !interfaceC1733hB.OooO00o(z, this)) {
            OooOoO(z);
        } else {
            OooOo(z);
        }
    }

    @Override // com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.Nx
    public void OooOO0o(@InterfaceC0711Ka Drawable drawable) {
        super.OooOO0o(drawable);
        OooOoO(null);
        OooO0OO(drawable);
    }

    @Override // com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.InterfaceC2873o0o00000
    public void OooOOO0() {
        Animatable animatable = this.OooOoo0;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // com.ninja.engine.AbstractC1471dH, com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.Nx
    public void OooOOo0(@InterfaceC0711Ka Drawable drawable) {
        super.OooOOo0(drawable);
        OooOoO(null);
        OooO0OO(drawable);
    }

    public final void OooOo(@InterfaceC0711Ka Z z) {
        if (!(z instanceof Animatable)) {
            this.OooOoo0 = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.OooOoo0 = animatable;
        animatable.start();
    }

    @Override // com.ninja.engine.AbstractC1471dH, com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.Nx
    public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
        super.OooOo00(drawable);
        Animatable animatable = this.OooOoo0;
        if (animatable != null) {
            animatable.stop();
        }
        OooOoO(null);
        OooO0OO(drawable);
    }

    public final void OooOoO(@InterfaceC0711Ka Z z) {
        OooOoO0(z);
        OooOo(z);
    }

    public abstract void OooOoO0(@InterfaceC0711Ka Z z);

    @Deprecated
    public AbstractC4589ooOOoo(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
