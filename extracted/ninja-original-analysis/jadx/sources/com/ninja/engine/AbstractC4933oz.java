package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.oz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4933oz<T> extends AbstractC4589ooOOoo<T> {
    public AbstractC4933oz(ImageView imageView) {
        super(imageView);
    }

    @Override // com.ninja.engine.AbstractC4589ooOOoo
    public void OooOoO0(@InterfaceC0711Ka T t) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.OooOo00).getLayoutParams();
        Drawable drawableOooOoOO = OooOoOO(t);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawableOooOoOO = new C3993oOoooO00(drawableOooOoOO, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.OooOo00).setImageDrawable(drawableOooOoOO);
    }

    public abstract Drawable OooOoOO(T t);

    @Deprecated
    public AbstractC4933oz(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
