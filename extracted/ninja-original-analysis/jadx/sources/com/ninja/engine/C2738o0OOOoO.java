package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2738o0OOOoO extends AbstractC4933oz<Bitmap> {
    public C2738o0OOOoO(ImageView imageView) {
        super(imageView);
    }

    @Override // com.ninja.engine.AbstractC4933oz
    /* JADX INFO: renamed from: OooOoo0, reason: merged with bridge method [inline-methods] */
    public Drawable OooOoOO(Bitmap bitmap) {
        return new BitmapDrawable(((ImageView) this.OooOo00).getResources(), bitmap);
    }

    @Deprecated
    public C2738o0OOOoO(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
