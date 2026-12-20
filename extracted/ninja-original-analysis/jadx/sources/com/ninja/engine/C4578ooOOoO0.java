package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4578ooOOoO0 extends C2485o00o00o {
    public float OooOo;
    public C4580ooOOoO0O.OooO0OO OooOo0O;
    public float OooOo0o;
    public Path OooOoO;
    public float OooOoO0;
    public ViewOutlineProvider OooOoOO;
    public Drawable[] OooOoo;
    public RectF OooOoo0;
    public LayerDrawable OooOooO;
    public boolean OooOooo;
    public float Oooo0;
    public Drawable Oooo000;
    public Drawable Oooo00O;
    public float Oooo00o;
    public float Oooo0O0;
    public float Oooo0OO;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoO0$OooO00o */
    public class OooO00o extends ViewOutlineProvider {
        public OooO00o() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = C4578ooOOoO0.this.getWidth();
            int height = C4578ooOOoO0.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * C4578ooOOoO0.this.OooOo) / 2.0f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoO0$OooO0O0 */
    public class OooO0O0 extends ViewOutlineProvider {
        public OooO0O0() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, C4578ooOOoO0.this.getWidth(), C4578ooOOoO0.this.getHeight(), C4578ooOOoO0.this.OooOoO0);
        }
    }

    public C4578ooOOoO0(Context context) {
        super(context);
        this.OooOo0O = new C4580ooOOoO0O.OooO0OO();
        this.OooOo0o = 0.0f;
        this.OooOo = 0.0f;
        this.OooOoO0 = Float.NaN;
        this.OooOoo = new Drawable[2];
        this.OooOooo = true;
        this.Oooo000 = null;
        this.Oooo00O = null;
        this.Oooo00o = Float.NaN;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        OooO0OO(context, null);
    }

    private void setOverlay(boolean z) {
        this.OooOooo = z;
    }

    public final void OooO0OO(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOO0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.Oooo000 = typedArrayObtainStyledAttributes.getDrawable(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOO);
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOoo) {
                    this.OooOo0o = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoo0) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoOo) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOo) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoO0) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoO) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOo) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.OooOooo));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOo00) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.Oooo00o));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOo0) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.Oooo0));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOo0O) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.Oooo0OO));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOo0o) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.Oooo0O0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.Oooo00O = drawable;
            if (this.Oooo000 == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.Oooo00O = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.OooOoo;
                    Drawable drawableMutate = drawable2.mutate();
                    this.Oooo00O = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.OooOoo;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.Oooo00O = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.OooOoo[1] = this.Oooo000.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.OooOoo);
            this.OooOooO = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.OooOo0o * 255.0f));
            if (!this.OooOooo) {
                this.OooOooO.getDrawable(0).setAlpha((int) ((1.0f - this.OooOo0o) * 255.0f));
            }
            super.setImageDrawable(this.OooOooO);
        }
    }

    public final void OooO0Oo() {
        if (Float.isNaN(this.Oooo00o) && Float.isNaN(this.Oooo0) && Float.isNaN(this.Oooo0O0) && Float.isNaN(this.Oooo0OO)) {
            return;
        }
        float f = Float.isNaN(this.Oooo00o) ? 0.0f : this.Oooo00o;
        float f2 = Float.isNaN(this.Oooo0) ? 0.0f : this.Oooo0;
        float f3 = Float.isNaN(this.Oooo0O0) ? 1.0f : this.Oooo0O0;
        float f4 = Float.isNaN(this.Oooo0OO) ? 0.0f : this.Oooo0OO;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f5 = f3 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f5, f5);
        float f6 = intrinsicWidth * f5;
        float f7 = f5 * intrinsicHeight;
        matrix.postTranslate((((f * (width - f6)) + width) - f6) * 0.5f, (((f2 * (height - f7)) + height) - f7) * 0.5f);
        matrix.postRotate(f4, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void OooO0o0() {
        if (Float.isNaN(this.Oooo00o) && Float.isNaN(this.Oooo0) && Float.isNaN(this.Oooo0O0) && Float.isNaN(this.Oooo0OO)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            OooO0Oo();
        }
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.OooOo0O.OooO0o;
    }

    public float getCrossfade() {
        return this.OooOo0o;
    }

    public float getImagePanX() {
        return this.Oooo00o;
    }

    public float getImagePanY() {
        return this.Oooo0;
    }

    public float getImageRotate() {
        return this.Oooo0OO;
    }

    public float getImageZoom() {
        return this.Oooo0O0;
    }

    public float getRound() {
        return this.OooOoO0;
    }

    public float getRoundPercent() {
        return this.OooOo;
    }

    public float getSaturation() {
        return this.OooOo0O.OooO0o0;
    }

    public float getWarmth() {
        return this.OooOo0O.OooO0oO;
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        OooO0Oo();
    }

    public void setAltImageResource(int i) {
        Drawable drawableMutate = C2503o00o0o0O.OooO0O0(getContext(), i).mutate();
        this.Oooo000 = drawableMutate;
        Drawable[] drawableArr = this.OooOoo;
        drawableArr[0] = this.Oooo00O;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.OooOoo);
        this.OooOooO = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.OooOo0o);
    }

    public void setBrightness(float f) {
        C4580ooOOoO0O.OooO0OO oooO0OO = this.OooOo0O;
        oooO0OO.OooO0Oo = f;
        oooO0OO.OooO0OO(this);
    }

    public void setContrast(float f) {
        C4580ooOOoO0O.OooO0OO oooO0OO = this.OooOo0O;
        oooO0OO.OooO0o = f;
        oooO0OO.OooO0OO(this);
    }

    public void setCrossfade(float f) {
        this.OooOo0o = f;
        if (this.OooOoo != null) {
            if (!this.OooOooo) {
                this.OooOooO.getDrawable(0).setAlpha((int) ((1.0f - this.OooOo0o) * 255.0f));
            }
            this.OooOooO.getDrawable(1).setAlpha((int) (this.OooOo0o * 255.0f));
            super.setImageDrawable(this.OooOooO);
        }
    }

    @Override // com.ninja.engine.C2485o00o00o, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.Oooo000 == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.Oooo00O = drawableMutate;
        Drawable[] drawableArr = this.OooOoo;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.Oooo000;
        LayerDrawable layerDrawable = new LayerDrawable(this.OooOoo);
        this.OooOooO = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.OooOo0o);
    }

    public void setImagePanX(float f) {
        this.Oooo00o = f;
        OooO0o0();
    }

    public void setImagePanY(float f) {
        this.Oooo0 = f;
        OooO0o0();
    }

    @Override // com.ninja.engine.C2485o00o00o, android.widget.ImageView
    public void setImageResource(int i) {
        if (this.Oooo000 == null) {
            super.setImageResource(i);
            return;
        }
        Drawable drawableMutate = C2503o00o0o0O.OooO0O0(getContext(), i).mutate();
        this.Oooo00O = drawableMutate;
        Drawable[] drawableArr = this.OooOoo;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.Oooo000;
        LayerDrawable layerDrawable = new LayerDrawable(this.OooOoo);
        this.OooOooO = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.OooOo0o);
    }

    public void setImageRotate(float f) {
        this.Oooo0OO = f;
        OooO0o0();
    }

    public void setImageZoom(float f) {
        this.Oooo0O0 = f;
        OooO0o0();
    }

    @InterfaceC1300am(21)
    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.OooOoO0 = f;
            float f2 = this.OooOo;
            this.OooOo = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.OooOoO0 != f;
        this.OooOoO0 = f;
        if (f != 0.0f) {
            if (this.OooOoO == null) {
                this.OooOoO = new Path();
            }
            if (this.OooOoo0 == null) {
                this.OooOoo0 = new RectF();
            }
            if (this.OooOoOO == null) {
                OooO0O0 oooO0O0 = new OooO0O0();
                this.OooOoOO = oooO0O0;
                setOutlineProvider(oooO0O0);
            }
            setClipToOutline(true);
            this.OooOoo0.set(0.0f, 0.0f, getWidth(), getHeight());
            this.OooOoO.reset();
            Path path = this.OooOoO;
            RectF rectF = this.OooOoo0;
            float f3 = this.OooOoO0;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    @InterfaceC1300am(21)
    public void setRoundPercent(float f) {
        boolean z = this.OooOo != f;
        this.OooOo = f;
        if (f != 0.0f) {
            if (this.OooOoO == null) {
                this.OooOoO = new Path();
            }
            if (this.OooOoo0 == null) {
                this.OooOoo0 = new RectF();
            }
            if (this.OooOoOO == null) {
                OooO00o oooO00o = new OooO00o();
                this.OooOoOO = oooO00o;
                setOutlineProvider(oooO00o);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.OooOo) / 2.0f;
            this.OooOoo0.set(0.0f, 0.0f, width, height);
            this.OooOoO.reset();
            this.OooOoO.addRoundRect(this.OooOoo0, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        C4580ooOOoO0O.OooO0OO oooO0OO = this.OooOo0O;
        oooO0OO.OooO0o0 = f;
        oooO0OO.OooO0OO(this);
    }

    public void setWarmth(float f) {
        C4580ooOOoO0O.OooO0OO oooO0OO = this.OooOo0O;
        oooO0OO.OooO0oO = f;
        oooO0OO.OooO0OO(this);
    }

    public C4578ooOOoO0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo0O = new C4580ooOOoO0O.OooO0OO();
        this.OooOo0o = 0.0f;
        this.OooOo = 0.0f;
        this.OooOoO0 = Float.NaN;
        this.OooOoo = new Drawable[2];
        this.OooOooo = true;
        this.Oooo000 = null;
        this.Oooo00O = null;
        this.Oooo00o = Float.NaN;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        OooO0OO(context, attributeSet);
    }

    public C4578ooOOoO0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0O = new C4580ooOOoO0O.OooO0OO();
        this.OooOo0o = 0.0f;
        this.OooOo = 0.0f;
        this.OooOoO0 = Float.NaN;
        this.OooOoo = new Drawable[2];
        this.OooOooo = true;
        this.Oooo000 = null;
        this.Oooo00O = null;
        this.Oooo00o = Float.NaN;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        OooO0OO(context, attributeSet);
    }
}
