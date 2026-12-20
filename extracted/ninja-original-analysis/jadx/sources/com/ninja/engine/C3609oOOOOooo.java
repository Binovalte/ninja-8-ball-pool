package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3609oOOOOooo extends AbstractC4589ooOOoo<Drawable> {
    public C3609oOOOOooo(ImageView imageView) {
        super(imageView);
    }

    @Override // com.ninja.engine.AbstractC4589ooOOoo
    /* JADX INFO: renamed from: OooOoOO, reason: merged with bridge method [inline-methods] */
    public void OooOoO0(@InterfaceC0711Ka Drawable drawable) {
        ((ImageView) this.OooOo00).setImageDrawable(drawable);
    }

    @Deprecated
    public C3609oOOOOooo(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
