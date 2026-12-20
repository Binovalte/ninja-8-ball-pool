package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C3915oOoo0O extends Drawable {
    public final Drawable OooO00o;
    public final Drawable OooO0O0;
    public final float[] OooO0OO;
    public float OooO0Oo;

    public C3915oOoo0O(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Drawable drawable2) {
        this.OooO00o = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.OooO0O0 = drawableMutate;
        drawableMutate.setAlpha(0);
        this.OooO0OO = new float[2];
    }

    public void OooO00o(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        if (this.OooO0Oo != f) {
            this.OooO0Oo = f;
            C3919oOoo0OO.OooO00o(f, this.OooO0OO);
            this.OooO00o.setAlpha((int) (this.OooO0OO[0] * 255.0f));
            this.OooO0O0.setAlpha((int) (this.OooO0OO[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        this.OooO00o.draw(canvas);
        this.OooO0O0.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.OooO00o.getIntrinsicHeight(), this.OooO0O0.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.OooO00o.getIntrinsicWidth(), this.OooO0O0.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.OooO00o.getMinimumHeight(), this.OooO0O0.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.OooO00o.getMinimumWidth(), this.OooO0O0.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.OooO00o.isStateful() || this.OooO0O0.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.OooO0Oo <= 0.5f) {
            this.OooO00o.setAlpha(i);
            this.OooO0O0.setAlpha(0);
        } else {
            this.OooO00o.setAlpha(0);
            this.OooO0O0.setAlpha(i);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.OooO00o.setBounds(i, i2, i3, i4);
        this.OooO0O0.setBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
        this.OooO00o.setColorFilter(colorFilter);
        this.OooO0O0.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.OooO00o.setState(iArr) || this.OooO0O0.setState(iArr);
    }
}
