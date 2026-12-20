package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5372vn extends Drawable {
    public static final float OooOOo = 1.5f;
    public static final double OooOOo0 = Math.cos(Math.toRadians(45.0d));
    public static OooO00o OooOOoo;
    public float OooO;
    public final int OooO00o;
    public Paint OooO0OO;
    public Paint OooO0Oo;
    public float OooO0o;
    public final RectF OooO0o0;
    public Path OooO0oO;
    public float OooO0oo;
    public float OooOO0;
    public ColorStateList OooOO0O;
    public final int OooOOO;
    public final int OooOOO0;
    public boolean OooOO0o = true;
    public boolean OooOOOO = true;
    public boolean OooOOOo = false;
    public Paint OooO0O0 = new Paint(5);

    /* JADX INFO: renamed from: com.ninja.engine.vn$OooO00o */
    public interface OooO00o {
        void OooO00o(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    public C5372vn(Resources resources, ColorStateList colorStateList, float f, float f2, float f3) {
        this.OooOOO0 = resources.getColor(C1699gk.OooO0O0.OooO0Oo);
        this.OooOOO = resources.getColor(C1699gk.OooO0O0.OooO0OO);
        this.OooO00o = resources.getDimensionPixelSize(C1699gk.OooO0OO.OooO00o);
        OooOOO(colorStateList);
        Paint paint = new Paint(5);
        this.OooO0OO = paint;
        paint.setStyle(Paint.Style.FILL);
        this.OooO0o = (int) (f + 0.5f);
        this.OooO0o0 = new RectF();
        Paint paint2 = new Paint(this.OooO0OO);
        this.OooO0Oo = paint2;
        paint2.setAntiAlias(false);
        OooOOoo(f2, f3);
    }

    public static float OooO0OO(float f, float f2, boolean z) {
        return z ? (float) (((double) f) + ((1.0d - OooOOo0) * ((double) f2))) : f;
    }

    public static float OooO0Oo(float f, float f2, boolean z) {
        float f3 = f * 1.5f;
        return z ? (float) (((double) f3) + ((1.0d - OooOOo0) * ((double) f2))) : f3;
    }

    public float OooO() {
        return this.OooO0oo;
    }

    public final void OooO00o(Rect rect) {
        float f = this.OooO0oo;
        float f2 = 1.5f * f;
        this.OooO0o0.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        OooO0O0();
    }

    public final void OooO0O0() {
        float f = this.OooO0o;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.OooO;
        rectF2.inset(-f2, -f2);
        Path path = this.OooO0oO;
        if (path == null) {
            this.OooO0oO = new Path();
        } else {
            path.reset();
        }
        this.OooO0oO.setFillType(Path.FillType.EVEN_ODD);
        this.OooO0oO.moveTo(-this.OooO0o, 0.0f);
        this.OooO0oO.rLineTo(-this.OooO, 0.0f);
        this.OooO0oO.arcTo(rectF2, 180.0f, 90.0f, false);
        this.OooO0oO.arcTo(rectF, 270.0f, -90.0f, false);
        this.OooO0oO.close();
        float f3 = this.OooO0o;
        float f4 = f3 / (this.OooO + f3);
        Paint paint = this.OooO0OO;
        float f5 = this.OooO0o + this.OooO;
        int i = this.OooOOO0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.OooOOO}, new float[]{0.0f, f4, 1.0f}, tileMode));
        Paint paint2 = this.OooO0Oo;
        float f6 = this.OooO0o;
        float f7 = this.OooO;
        float f8 = (-f6) + f7;
        float f9 = (-f6) - f7;
        int i2 = this.OooOOO0;
        paint2.setShader(new LinearGradient(0.0f, f8, 0.0f, f9, new int[]{i2, i2, this.OooOOO}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        this.OooO0Oo.setAntiAlias(false);
    }

    public ColorStateList OooO0o() {
        return this.OooOO0O;
    }

    public final void OooO0o0(Canvas canvas) {
        float f = this.OooO0o;
        float f2 = (-f) - this.OooO;
        float f3 = f + this.OooO00o + (this.OooOO0 / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.OooO0o0.width() - f4 > 0.0f;
        boolean z2 = this.OooO0o0.height() - f4 > 0.0f;
        int iSave = canvas.save();
        RectF rectF = this.OooO0o0;
        canvas.translate(rectF.left + f3, rectF.top + f3);
        canvas.drawPath(this.OooO0oO, this.OooO0OO);
        if (z) {
            canvas.drawRect(0.0f, f2, this.OooO0o0.width() - f4, -this.OooO0o, this.OooO0Oo);
        }
        canvas.restoreToCount(iSave);
        int iSave2 = canvas.save();
        RectF rectF2 = this.OooO0o0;
        canvas.translate(rectF2.right - f3, rectF2.bottom - f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.OooO0oO, this.OooO0OO);
        if (z) {
            canvas.drawRect(0.0f, f2, this.OooO0o0.width() - f4, (-this.OooO0o) + this.OooO, this.OooO0Oo);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        RectF rectF3 = this.OooO0o0;
        canvas.translate(rectF3.left + f3, rectF3.bottom - f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.OooO0oO, this.OooO0OO);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.OooO0o0.height() - f4, -this.OooO0o, this.OooO0Oo);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        RectF rectF4 = this.OooO0o0;
        canvas.translate(rectF4.right - f3, rectF4.top + f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.OooO0oO, this.OooO0OO);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.OooO0o0.height() - f4, -this.OooO0o, this.OooO0Oo);
        }
        canvas.restoreToCount(iSave4);
    }

    public float OooO0oO() {
        return this.OooO0o;
    }

    public void OooO0oo(Rect rect) {
        getPadding(rect);
    }

    public float OooOO0() {
        float f = this.OooO0oo;
        return (Math.max(f, this.OooO0o + this.OooO00o + ((f * 1.5f) / 2.0f)) * 2.0f) + (((this.OooO0oo * 1.5f) + this.OooO00o) * 2.0f);
    }

    public float OooOO0O() {
        float f = this.OooO0oo;
        return (Math.max(f, this.OooO0o + this.OooO00o + (f / 2.0f)) * 2.0f) + ((this.OooO0oo + this.OooO00o) * 2.0f);
    }

    public float OooOO0o() {
        return this.OooOO0;
    }

    public final void OooOOO(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.OooOO0O = colorStateList;
        this.OooO0O0.setColor(colorStateList.getColorForState(getState(), this.OooOO0O.getDefaultColor()));
    }

    public void OooOOO0(boolean z) {
        this.OooOOOO = z;
        invalidateSelf();
    }

    public void OooOOOO(@InterfaceC0711Ka ColorStateList colorStateList) {
        OooOOO(colorStateList);
        invalidateSelf();
    }

    public void OooOOOo(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
        }
        float f2 = (int) (f + 0.5f);
        if (this.OooO0o == f2) {
            return;
        }
        this.OooO0o = f2;
        this.OooOO0o = true;
        invalidateSelf();
    }

    public void OooOOo(float f) {
        OooOOoo(f, this.OooO0oo);
    }

    public void OooOOo0(float f) {
        OooOOoo(this.OooOO0, f);
    }

    public final void OooOOoo(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
        float fOooOo00 = OooOo00(f);
        float fOooOo01 = OooOo00(f2);
        if (fOooOo00 > fOooOo01) {
            if (!this.OooOOOo) {
                this.OooOOOo = true;
            }
            fOooOo00 = fOooOo01;
        }
        if (this.OooOO0 == fOooOo00 && this.OooO0oo == fOooOo01) {
            return;
        }
        this.OooOO0 = fOooOo00;
        this.OooO0oo = fOooOo01;
        this.OooO = (int) ((fOooOo00 * 1.5f) + this.OooO00o + 0.5f);
        this.OooOO0o = true;
        invalidateSelf();
    }

    public final int OooOo00(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.OooOO0o) {
            OooO00o(getBounds());
            this.OooOO0o = false;
        }
        canvas.translate(0.0f, this.OooOO0 / 2.0f);
        OooO0o0(canvas);
        canvas.translate(0.0f, (-this.OooOO0) / 2.0f);
        OooOOoo.OooO00o(canvas, this.OooO0o0, this.OooO0o, this.OooO0O0);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(OooO0Oo(this.OooO0oo, this.OooO0o, this.OooOOOO));
        int iCeil2 = (int) Math.ceil(OooO0OO(this.OooO0oo, this.OooO0o, this.OooOOOO));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.OooOO0O;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.OooOO0o = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.OooOO0O;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.OooO0O0.getColor() == colorForState) {
            return false;
        }
        this.OooO0O0.setColor(colorForState);
        this.OooOO0o = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.OooO0O0.setAlpha(i);
        this.OooO0OO.setAlpha(i);
        this.OooO0Oo.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.OooO0O0.setColorFilter(colorFilter);
    }
}
