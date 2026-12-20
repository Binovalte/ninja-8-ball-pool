package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C5306un extends Drawable {
    public PorterDuffColorFilter OooO;
    public float OooO00o;
    public final RectF OooO0OO;
    public final Rect OooO0Oo;
    public float OooO0o0;
    public ColorStateList OooO0oo;
    public ColorStateList OooOO0;
    public boolean OooO0o = false;
    public boolean OooO0oO = true;
    public PorterDuff.Mode OooOO0O = PorterDuff.Mode.SRC_IN;
    public final Paint OooO0O0 = new Paint(5);

    public C5306un(ColorStateList colorStateList, float f) {
        this.OooO00o = f;
        OooO0o0(colorStateList);
        this.OooO0OO = new RectF();
        this.OooO0Oo = new Rect();
    }

    public final void OooO(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.OooO0OO.set(rect.left, rect.top, rect.right, rect.bottom);
        this.OooO0Oo.set(rect);
        if (this.OooO0o) {
            this.OooO0Oo.inset((int) Math.ceil(C5372vn.OooO0OO(this.OooO0o0, this.OooO00o, this.OooO0oO)), (int) Math.ceil(C5372vn.OooO0Oo(this.OooO0o0, this.OooO00o, this.OooO0oO)));
            this.OooO0OO.set(this.OooO0Oo);
        }
    }

    public final PorterDuffColorFilter OooO00o(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public ColorStateList OooO0O0() {
        return this.OooO0oo;
    }

    public float OooO0OO() {
        return this.OooO0o0;
    }

    public float OooO0Oo() {
        return this.OooO00o;
    }

    public void OooO0o(@InterfaceC0711Ka ColorStateList colorStateList) {
        OooO0o0(colorStateList);
        invalidateSelf();
    }

    public final void OooO0o0(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.OooO0oo = colorStateList;
        this.OooO0O0.setColor(colorStateList.getColorForState(getState(), this.OooO0oo.getDefaultColor()));
    }

    public void OooO0oO(float f, boolean z, boolean z2) {
        if (f == this.OooO0o0 && this.OooO0o == z && this.OooO0oO == z2) {
            return;
        }
        this.OooO0o0 = f;
        this.OooO0o = z;
        this.OooO0oO = z2;
        OooO(null);
        invalidateSelf();
    }

    public void OooO0oo(float f) {
        if (f == this.OooO00o) {
            return;
        }
        this.OooO00o = f;
        OooO(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.OooO0O0;
        if (this.OooO == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.OooO);
            z = true;
        }
        RectF rectF = this.OooO0OO;
        float f = this.OooO00o;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.OooO0Oo, this.OooO00o);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.OooOO0;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.OooO0oo) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        OooO(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.OooO0oo;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.OooO0O0.getColor();
        if (z) {
            this.OooO0O0.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.OooOO0;
        if (colorStateList2 == null || (mode = this.OooOO0O) == null) {
            return z;
        }
        this.OooO = OooO00o(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.OooO0O0.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.OooO0O0.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.OooOO0 = colorStateList;
        this.OooO = OooO00o(colorStateList, this.OooOO0O);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.OooOO0O = mode;
        this.OooO = OooO00o(this.OooOO0, mode);
        invalidateSelf();
    }
}
