package com.ninja.engine;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: renamed from: com.ninja.engine.wn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C5430wn extends AbstractC5492xn {
    public C5430wn(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // com.ninja.engine.AbstractC5492xn
    public void OooO0o(int i, int i2, int i3, Rect rect, Rect rect2) {
        Gravity.apply(i, i2, i3, rect, rect2, 0);
    }

    @Override // com.ninja.engine.AbstractC5492xn
    public boolean OooO0oo() {
        Bitmap bitmap = this.OooO00o;
        return bitmap != null && bitmap.hasMipMap();
    }

    @Override // com.ninja.engine.AbstractC5492xn
    public void OooOOOO(boolean z) {
        Bitmap bitmap = this.OooO00o;
        if (bitmap != null) {
            bitmap.setHasMipMap(z);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@InterfaceC1485da Outline outline) {
        OooOo00();
        outline.setRoundRect(this.OooO0oo, OooO0OO());
    }
}
