package com.ninja.engine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.Eq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C0561Eq extends C3631oOOOoOo {
    public static final double Oooo0O0 = Math.cos(Math.toRadians(45.0d));
    public static final float Oooo0OO = 1.5f;
    public static final float Oooo0o = 0.5f;
    public static final float Oooo0o0 = 0.25f;
    public static final float Oooo0oO = 1.0f;
    public Path OooOo;

    @InterfaceC1485da
    public final Paint OooOo0;

    @InterfaceC1485da
    public final Paint OooOo00;

    @InterfaceC1485da
    public final RectF OooOo0O;
    public float OooOo0o;
    public float OooOoO;
    public float OooOoO0;
    public float OooOoOO;
    public boolean OooOoo;
    public float OooOoo0;
    public final int OooOooO;
    public final int OooOooo;
    public boolean Oooo0;
    public final int Oooo000;
    public boolean Oooo00O;
    public float Oooo00o;

    public C0561Eq(Context context, Drawable drawable, float f, float f2, float f3) {
        super(drawable);
        this.OooOoo = true;
        this.Oooo00O = true;
        this.Oooo0 = false;
        this.OooOooO = C3284oO0O0oO.OooO0oO(context, C1293ak.C1295OooO0o0.oo0o0Oo);
        this.OooOooo = C3284oO0O0oO.OooO0oO(context, C1293ak.C1295OooO0o0.o0OO00O);
        this.Oooo000 = C3284oO0O0oO.OooO0oO(context, C1293ak.C1295OooO0o0.o0Oo0oo);
        Paint paint = new Paint(5);
        this.OooOo00 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.OooOo0o = Math.round(f);
        this.OooOo0O = new RectF();
        Paint paint2 = new Paint(paint);
        this.OooOo0 = paint2;
        paint2.setAntiAlias(false);
        OooOOo(f2, f3);
    }

    public static float OooO0o(float f, float f2, boolean z) {
        float f3 = f * 1.5f;
        return z ? (float) (((double) f3) + ((1.0d - Oooo0O0) * ((double) f2))) : f3;
    }

    public static float OooO0o0(float f, float f2, boolean z) {
        return z ? (float) (((double) f) + ((1.0d - Oooo0O0) * ((double) f2))) : f;
    }

    public static int OooOOoo(float f) {
        int iRound = Math.round(f);
        return iRound % 2 == 1 ? iRound - 1 : iRound;
    }

    public float OooO() {
        return this.OooOoO;
    }

    public final void OooO0OO(@InterfaceC1485da Rect rect) {
        float f = this.OooOoO;
        float f2 = 1.5f * f;
        this.OooOo0O.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        Drawable drawableOooO00o = OooO00o();
        RectF rectF = this.OooOo0O;
        drawableOooO00o.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        OooO0Oo();
    }

    public final void OooO0Oo() {
        float f = this.OooOo0o;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.OooOoOO;
        rectF2.inset(-f2, -f2);
        Path path = this.OooOo;
        if (path == null) {
            this.OooOo = new Path();
        } else {
            path.reset();
        }
        this.OooOo.setFillType(Path.FillType.EVEN_ODD);
        this.OooOo.moveTo(-this.OooOo0o, 0.0f);
        this.OooOo.rLineTo(-this.OooOoOO, 0.0f);
        this.OooOo.arcTo(rectF2, 180.0f, 90.0f, false);
        this.OooOo.arcTo(rectF, 270.0f, -90.0f, false);
        this.OooOo.close();
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.OooOo0o / f3;
            this.OooOo00.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.OooOooO, this.OooOooo, this.Oooo000}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.OooOo0.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.OooOooO, this.OooOooo, this.Oooo000}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.OooOo0.setAntiAlias(false);
    }

    public final void OooO0oO(@InterfaceC1485da Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(this.Oooo00o, this.OooOo0O.centerX(), this.OooOo0O.centerY());
        float f = this.OooOo0o;
        float f2 = (-f) - this.OooOoOO;
        float f3 = f * 2.0f;
        boolean z = this.OooOo0O.width() - f3 > 0.0f;
        boolean z2 = this.OooOo0O.height() - f3 > 0.0f;
        float f4 = this.OooOoo0;
        float f5 = f / ((f4 - (0.5f * f4)) + f);
        float f6 = f / ((f4 - (0.25f * f4)) + f);
        float f7 = f / ((f4 - (f4 * 1.0f)) + f);
        int iSave2 = canvas.save();
        RectF rectF = this.OooOo0O;
        canvas.translate(rectF.left + f, rectF.top + f);
        canvas.scale(f5, f6);
        canvas.drawPath(this.OooOo, this.OooOo00);
        if (z) {
            canvas.scale(1.0f / f5, 1.0f);
            canvas.drawRect(0.0f, f2, this.OooOo0O.width() - f3, -this.OooOo0o, this.OooOo0);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        RectF rectF2 = this.OooOo0O;
        canvas.translate(rectF2.right - f, rectF2.bottom - f);
        canvas.scale(f5, f7);
        canvas.rotate(180.0f);
        canvas.drawPath(this.OooOo, this.OooOo00);
        if (z) {
            canvas.scale(1.0f / f5, 1.0f);
            canvas.drawRect(0.0f, f2, this.OooOo0O.width() - f3, (-this.OooOo0o) + this.OooOoOO, this.OooOo0);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        RectF rectF3 = this.OooOo0O;
        canvas.translate(rectF3.left + f, rectF3.bottom - f);
        canvas.scale(f5, r6);
        canvas.rotate(270.0f);
        canvas.drawPath(this.OooOo, this.OooOo00);
        if (z2) {
            canvas.scale(1.0f / f7, 1.0f);
            canvas.drawRect(0.0f, f2, this.OooOo0O.height() - f3, -this.OooOo0o, this.OooOo0);
        }
        canvas.restoreToCount(iSave4);
        int iSave5 = canvas.save();
        RectF rectF4 = this.OooOo0O;
        canvas.translate(rectF4.right - f, rectF4.top + f);
        canvas.scale(f5, f6);
        canvas.rotate(90.0f);
        canvas.drawPath(this.OooOo, this.OooOo00);
        if (z2) {
            canvas.scale(1.0f / f6, 1.0f);
            canvas.drawRect(0.0f, f2, this.OooOo0O.height() - f3, -this.OooOo0o, this.OooOo0);
        }
        canvas.restoreToCount(iSave5);
        canvas.restoreToCount(iSave);
    }

    public float OooO0oo() {
        return this.OooOo0o;
    }

    public float OooOO0() {
        float f = this.OooOoO;
        return (Math.max(f, this.OooOo0o + ((f * 1.5f) / 2.0f)) * 2.0f) + (this.OooOoO * 1.5f * 2.0f);
    }

    public float OooOO0O() {
        float f = this.OooOoO;
        return (Math.max(f, this.OooOo0o + (f / 2.0f)) * 2.0f) + (this.OooOoO * 2.0f);
    }

    public float OooOO0o() {
        return this.OooOoo0;
    }

    public void OooOOO(float f) {
        float fRound = Math.round(f);
        if (this.OooOo0o == fRound) {
            return;
        }
        this.OooOo0o = fRound;
        this.OooOoo = true;
        invalidateSelf();
    }

    public void OooOOO0(boolean z) {
        this.Oooo00O = z;
        invalidateSelf();
    }

    public void OooOOOO(float f) {
        OooOOo(this.OooOoo0, f);
    }

    public final void OooOOOo(float f) {
        if (this.Oooo00o != f) {
            this.Oooo00o = f;
            invalidateSelf();
        }
    }

    public void OooOOo(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        float fOooOOoo = OooOOoo(f);
        float fOooOOoo2 = OooOOoo(f2);
        if (fOooOOoo > fOooOOoo2) {
            if (!this.Oooo0) {
                this.Oooo0 = true;
            }
            fOooOOoo = fOooOOoo2;
        }
        if (this.OooOoo0 == fOooOOoo && this.OooOoO == fOooOOoo2) {
            return;
        }
        this.OooOoo0 = fOooOOoo;
        this.OooOoO = fOooOOoo2;
        this.OooOoOO = Math.round(fOooOOoo * 1.5f);
        this.OooOoO0 = fOooOOoo2;
        this.OooOoo = true;
        invalidateSelf();
    }

    public void OooOOo0(float f) {
        OooOOo(f, this.OooOoO);
    }

    @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        if (this.OooOoo) {
            OooO0OO(getBounds());
            this.OooOoo = false;
        }
        OooO0oO(canvas);
        super.draw(canvas);
    }

    @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
    public boolean getPadding(@InterfaceC1485da Rect rect) {
        int iCeil = (int) Math.ceil(OooO0o(this.OooOoO, this.OooOo0o, this.Oooo00O));
        int iCeil2 = (int) Math.ceil(OooO0o0(this.OooOoO, this.OooOo0o, this.Oooo00O));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.OooOoo = true;
    }

    @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.OooOo00.setAlpha(i);
        this.OooOo0.setAlpha(i);
    }
}
