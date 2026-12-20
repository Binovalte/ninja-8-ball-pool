package com.ninja.engine;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;

/* JADX INFO: renamed from: com.ninja.engine.xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5492xn extends Drawable {
    public static final int OooOOO = 3;
    public final Bitmap OooO00o;
    public int OooO0O0;
    public final BitmapShader OooO0o0;
    public float OooO0oO;
    public boolean OooOO0O;
    public int OooOO0o;
    public int OooOOO0;
    public int OooO0OO = 119;
    public final Paint OooO0Oo = new Paint(3);
    public final Matrix OooO0o = new Matrix();
    public final Rect OooO0oo = new Rect();
    public final RectF OooO = new RectF();
    public boolean OooOO0 = true;

    public AbstractC5492xn(Resources resources, Bitmap bitmap) {
        BitmapShader bitmapShader;
        this.OooO0O0 = 160;
        if (resources != null) {
            this.OooO0O0 = resources.getDisplayMetrics().densityDpi;
        }
        this.OooO00o = bitmap;
        if (bitmap != null) {
            OooO00o();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.OooOOO0 = -1;
            this.OooOO0o = -1;
            bitmapShader = null;
        }
        this.OooO0o0 = bitmapShader;
    }

    public static boolean OooOO0(float f) {
        return f > 0.05f;
    }

    public boolean OooO() {
        return this.OooOO0O;
    }

    public final void OooO00o() {
        this.OooOO0o = this.OooO00o.getScaledWidth(this.OooO0O0);
        this.OooOOO0 = this.OooO00o.getScaledHeight(this.OooO0O0);
    }

    @InterfaceC0711Ka
    public final Bitmap OooO0O0() {
        return this.OooO00o;
    }

    public float OooO0OO() {
        return this.OooO0oO;
    }

    public int OooO0Oo() {
        return this.OooO0OO;
    }

    public void OooO0o(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    @InterfaceC1485da
    public final Paint OooO0o0() {
        return this.OooO0Oo;
    }

    public boolean OooO0oO() {
        return this.OooO0Oo.isAntiAlias();
    }

    public boolean OooO0oo() {
        throw new UnsupportedOperationException();
    }

    public void OooOO0O(boolean z) {
        this.OooO0Oo.setAntiAlias(z);
        invalidateSelf();
    }

    public void OooOO0o(boolean z) {
        this.OooOO0O = z;
        this.OooOO0 = true;
        if (!z) {
            OooOOO0(0.0f);
            return;
        }
        OooOOoo();
        this.OooO0Oo.setShader(this.OooO0o0);
        invalidateSelf();
    }

    public void OooOOO(int i) {
        if (this.OooO0OO != i) {
            this.OooO0OO = i;
            this.OooOO0 = true;
            invalidateSelf();
        }
    }

    public void OooOOO0(float f) {
        Paint paint;
        BitmapShader bitmapShader;
        if (this.OooO0oO == f) {
            return;
        }
        this.OooOO0O = false;
        if (OooOO0(f)) {
            paint = this.OooO0Oo;
            bitmapShader = this.OooO0o0;
        } else {
            paint = this.OooO0Oo;
            bitmapShader = null;
        }
        paint.setShader(bitmapShader);
        this.OooO0oO = f;
        invalidateSelf();
    }

    public void OooOOOO(boolean z) {
        throw new UnsupportedOperationException();
    }

    public void OooOOOo(int i) {
        if (this.OooO0O0 != i) {
            if (i == 0) {
                i = 160;
            }
            this.OooO0O0 = i;
            if (this.OooO00o != null) {
                OooO00o();
            }
            invalidateSelf();
        }
    }

    public void OooOOo(@InterfaceC1485da DisplayMetrics displayMetrics) {
        OooOOOo(displayMetrics.densityDpi);
    }

    public void OooOOo0(@InterfaceC1485da Canvas canvas) {
        OooOOOo(canvas.getDensity());
    }

    public final void OooOOoo() {
        this.OooO0oO = Math.min(this.OooOOO0, this.OooOO0o) / 2;
    }

    public void OooOo00() {
        if (this.OooOO0) {
            if (this.OooOO0O) {
                int iMin = Math.min(this.OooOO0o, this.OooOOO0);
                OooO0o(this.OooO0OO, iMin, iMin, getBounds(), this.OooO0oo);
                int iMin2 = Math.min(this.OooO0oo.width(), this.OooO0oo.height());
                this.OooO0oo.inset(Math.max(0, (this.OooO0oo.width() - iMin2) / 2), Math.max(0, (this.OooO0oo.height() - iMin2) / 2));
                this.OooO0oO = iMin2 * 0.5f;
            } else {
                OooO0o(this.OooO0OO, this.OooOO0o, this.OooOOO0, getBounds(), this.OooO0oo);
            }
            this.OooO.set(this.OooO0oo);
            if (this.OooO0o0 != null) {
                Matrix matrix = this.OooO0o;
                RectF rectF = this.OooO;
                matrix.setTranslate(rectF.left, rectF.top);
                this.OooO0o.preScale(this.OooO.width() / this.OooO00o.getWidth(), this.OooO.height() / this.OooO00o.getHeight());
                this.OooO0o0.setLocalMatrix(this.OooO0o);
                this.OooO0Oo.setShader(this.OooO0o0);
            }
            this.OooOO0 = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        Bitmap bitmap = this.OooO00o;
        if (bitmap == null) {
            return;
        }
        OooOo00();
        if (this.OooO0Oo.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.OooO0oo, this.OooO0Oo);
            return;
        }
        RectF rectF = this.OooO;
        float f = this.OooO0oO;
        canvas.drawRoundRect(rectF, f, f, this.OooO0Oo);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.OooO0Oo.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.OooO0Oo.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.OooOOO0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.OooOO0o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.OooO0OO != 119 || this.OooOO0O || (bitmap = this.OooO00o) == null || bitmap.hasAlpha() || this.OooO0Oo.getAlpha() < 255 || OooOO0(this.OooO0oO)) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@InterfaceC1485da Rect rect) {
        super.onBoundsChange(rect);
        if (this.OooOO0O) {
            OooOOoo();
        }
        this.OooOO0 = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.OooO0Oo.getAlpha()) {
            this.OooO0Oo.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.OooO0Oo.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.OooO0Oo.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.OooO0Oo.setFilterBitmap(z);
        invalidateSelf();
    }
}
