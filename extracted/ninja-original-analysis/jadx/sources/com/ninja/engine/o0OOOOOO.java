package com.ninja.engine;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class o0OOOOOO extends AbstractC4589ooOOoo<Bitmap> {
    public o0OOOOOO(ImageView imageView) {
        super(imageView);
    }

    @Override // com.ninja.engine.AbstractC4589ooOOoo
    /* JADX INFO: renamed from: OooOoOO, reason: merged with bridge method [inline-methods] */
    public void OooOoO0(Bitmap bitmap) {
        ((ImageView) this.OooOo00).setImageBitmap(bitmap);
    }

    @Deprecated
    public o0OOOOOO(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
