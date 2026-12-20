package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo00oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2784o0Oo00oO extends Drawable {
    public static final float OooOOo0 = 1.3333f;

    @InterfaceC3158oO0000O
    public int OooO;

    @InterfaceC1485da
    public final Paint OooO0O0;

    @InterfaceC3525oOO0oO00
    public float OooO0oo;

    @InterfaceC3158oO0000O
    public int OooOO0;

    @InterfaceC3158oO0000O
    public int OooOO0O;

    @InterfaceC3158oO0000O
    public int OooOO0o;

    @InterfaceC3158oO0000O
    public int OooOOO0;
    public C0668Iq OooOOOO;

    @InterfaceC0711Ka
    public ColorStateList OooOOOo;
    public final C0703Jq OooO00o = C0703Jq.OooOO0O();
    public final Path OooO0OO = new Path();
    public final Rect OooO0Oo = new Rect();
    public final RectF OooO0o0 = new RectF();
    public final RectF OooO0o = new RectF();
    public final OooO0O0 OooO0oO = new OooO0O0();
    public boolean OooOOO = true;

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo00oO$OooO0O0 */
    public class OooO0O0 extends Drawable.ConstantState {
        public OooO0O0() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable() {
            return C2784o0Oo00oO.this;
        }
    }

    public C2784o0Oo00oO(C0668Iq c0668Iq) {
        this.OooOOOO = c0668Iq;
        Paint paint = new Paint(1);
        this.OooO0O0 = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @InterfaceC1485da
    public final Shader OooO00o() {
        Rect rect = this.OooO0Oo;
        copyBounds(rect);
        float fHeight = this.OooO0oo / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{C3179oO000o0o.OooOo0O(this.OooO, this.OooOOO0), C3179oO000o0o.OooOo0O(this.OooOO0, this.OooOOO0), C3179oO000o0o.OooOo0O(C3179oO000o0o.OooOooO(this.OooOO0, 0), this.OooOOO0), C3179oO000o0o.OooOo0O(C3179oO000o0o.OooOooO(this.OooOO0o, 0), this.OooOOO0), C3179oO000o0o.OooOo0O(this.OooOO0o, this.OooOOO0), C3179oO000o0o.OooOo0O(this.OooOO0O, this.OooOOO0)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    @InterfaceC1485da
    public RectF OooO0O0() {
        this.OooO0o.set(getBounds());
        return this.OooO0o;
    }

    public C0668Iq OooO0OO() {
        return this.OooOOOO;
    }

    public void OooO0Oo(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.OooOOO0 = colorStateList.getColorForState(getState(), this.OooOOO0);
        }
        this.OooOOOo = colorStateList;
        this.OooOOO = true;
        invalidateSelf();
    }

    public void OooO0o(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC3158oO0000O int i3, @InterfaceC3158oO0000O int i4) {
        this.OooO = i;
        this.OooOO0 = i2;
        this.OooOO0O = i3;
        this.OooOO0o = i4;
    }

    public void OooO0o0(@InterfaceC3525oOO0oO00 float f) {
        if (this.OooO0oo != f) {
            this.OooO0oo = f;
            this.OooO0O0.setStrokeWidth(f * 1.3333f);
            this.OooOOO = true;
            invalidateSelf();
        }
    }

    public void OooO0oO(C0668Iq c0668Iq) {
        this.OooOOOO = c0668Iq;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        if (this.OooOOO) {
            this.OooO0O0.setShader(OooO00o());
            this.OooOOO = false;
        }
        float strokeWidth = this.OooO0O0.getStrokeWidth() / 2.0f;
        copyBounds(this.OooO0Oo);
        this.OooO0o0.set(this.OooO0Oo);
        float fMin = Math.min(this.OooOOOO.OooOOo().OooO00o(OooO0O0()), this.OooO0o0.width() / 2.0f);
        if (this.OooOOOO.OooOo0(OooO0O0())) {
            this.OooO0o0.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.OooO0o0, fMin, fMin, this.OooO0O0);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC0711Ka
    public Drawable.ConstantState getConstantState() {
        return this.OooO0oO;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.OooO0oo > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@InterfaceC1485da Outline outline) {
        if (this.OooOOOO.OooOo0(OooO0O0())) {
            outline.setRoundRect(getBounds(), this.OooOOOO.OooOOo().OooO00o(OooO0O0()));
        } else {
            copyBounds(this.OooO0Oo);
            this.OooO0o0.set(this.OooO0Oo);
            this.OooO00o.OooO0Oo(this.OooOOOO, 1.0f, this.OooO0o0, this.OooO0OO);
            C3630oOOOoOOo.OooOO0o(outline, this.OooO0OO);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@InterfaceC1485da Rect rect) {
        if (!this.OooOOOO.OooOo0(OooO0O0())) {
            return true;
        }
        int iRound = Math.round(this.OooO0oo);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.OooOOOo;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.OooOOO = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.OooOOOo;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.OooOOO0)) != this.OooOOO0) {
            this.OooOOO = true;
            this.OooOOO0 = colorForState;
        }
        if (this.OooOOO) {
            invalidateSelf();
        }
        return this.OooOOO;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i) {
        this.OooO0O0.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
        this.OooO0O0.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
