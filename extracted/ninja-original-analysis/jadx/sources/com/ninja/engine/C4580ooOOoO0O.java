package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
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

/* JADX INFO: renamed from: com.ninja.engine.ooOOoO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4580ooOOoO0O extends C2477o00o0 {
    public Drawable OooOo;
    public OooO0OO OooOo0O;
    public boolean OooOo0o;
    public float OooOoO;
    public Drawable OooOoO0;
    public float OooOoOO;
    public Path OooOoo;
    public float OooOoo0;
    public ViewOutlineProvider OooOooO;
    public RectF OooOooo;
    public float Oooo0;
    public Drawable[] Oooo000;
    public LayerDrawable Oooo00O;
    public float Oooo00o;
    public float Oooo0O0;
    public float Oooo0OO;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoO0O$OooO00o */
    public class OooO00o extends ViewOutlineProvider {
        public OooO00o() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = C4580ooOOoO0O.this.getWidth();
            int height = C4580ooOOoO0O.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * C4580ooOOoO0O.this.OooOoOO) / 2.0f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoO0O$OooO0O0 */
    public class OooO0O0 extends ViewOutlineProvider {
        public OooO0O0() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, C4580ooOOoO0O.this.getWidth(), C4580ooOOoO0O.this.getHeight(), C4580ooOOoO0O.this.OooOoo0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOoO0O$OooO0OO */
    public static class OooO0OO {
        public float[] OooO00o = new float[20];
        public ColorMatrix OooO0O0 = new ColorMatrix();
        public ColorMatrix OooO0OO = new ColorMatrix();
        public float OooO0Oo = 1.0f;
        public float OooO0o0 = 1.0f;
        public float OooO0o = 1.0f;
        public float OooO0oO = 1.0f;

        public final void OooO00o(float f) {
            float[] fArr = this.OooO00o;
            fArr[0] = f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        public final void OooO0O0(float f) {
            float f2 = 1.0f - f;
            float f3 = 0.2999f * f2;
            float f4 = 0.587f * f2;
            float f5 = f2 * 0.114f;
            float[] fArr = this.OooO00o;
            fArr[0] = f3 + f;
            fArr[1] = f4;
            fArr[2] = f5;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f3;
            fArr[6] = f4 + f;
            fArr[7] = f5;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f3;
            fArr[11] = f4;
            fArr[12] = f5 + f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        public void OooO0OO(ImageView imageView) {
            boolean z;
            this.OooO0O0.reset();
            float f = this.OooO0o0;
            boolean z2 = true;
            if (f != 1.0f) {
                OooO0O0(f);
                this.OooO0O0.set(this.OooO00o);
                z = true;
            } else {
                z = false;
            }
            float f2 = this.OooO0o;
            if (f2 != 1.0f) {
                this.OooO0OO.setScale(f2, f2, f2, 1.0f);
                this.OooO0O0.postConcat(this.OooO0OO);
                z = true;
            }
            float f3 = this.OooO0oO;
            if (f3 != 1.0f) {
                OooO0Oo(f3);
                this.OooO0OO.set(this.OooO00o);
                this.OooO0O0.postConcat(this.OooO0OO);
                z = true;
            }
            float f4 = this.OooO0Oo;
            if (f4 != 1.0f) {
                OooO00o(f4);
                this.OooO0OO.set(this.OooO00o);
                this.OooO0O0.postConcat(this.OooO0OO);
            } else {
                z2 = z;
            }
            if (z2) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.OooO0O0));
            } else {
                imageView.clearColorFilter();
            }
        }

        public final void OooO0Oo(float f) {
            float fLog;
            float fPow;
            float fLog2;
            if (f <= 0.0f) {
                f = 0.01f;
            }
            float f2 = (5000.0f / f) / 100.0f;
            if (f2 > 66.0f) {
                double d = f2 - 60.0f;
                fPow = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d, 0.07551485300064087d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f2)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f2 < 66.0f) {
                fLog2 = f2 > 19.0f ? (((float) Math.log(f2 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                fLog2 = 255.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            float[] fArr = this.OooO00o;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }
    }

    public C4580ooOOoO0O(Context context) {
        super(context);
        this.OooOo0O = new OooO0OO();
        this.OooOo0o = true;
        this.OooOo = null;
        this.OooOoO0 = null;
        this.OooOoO = 0.0f;
        this.OooOoOO = 0.0f;
        this.OooOoo0 = Float.NaN;
        this.Oooo000 = new Drawable[2];
        this.Oooo00o = Float.NaN;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        OooO0o0(context, null);
    }

    private void OooO0o() {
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

    private void OooO0o0(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOO0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.OooOo = typedArrayObtainStyledAttributes.getDrawable(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOO);
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOoo) {
                    this.OooOoO = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoo0) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoOo) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOo) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOOo) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoO0) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoO) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOo) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.OooOo0o));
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
            this.OooOoO0 = drawable;
            if (this.OooOo == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.OooOoO0 = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.Oooo000;
                    Drawable drawableMutate = drawable2.mutate();
                    this.OooOoO0 = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.Oooo000;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.OooOoO0 = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.Oooo000[1] = this.OooOo.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.Oooo000);
            this.Oooo00O = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.OooOoO * 255.0f));
            if (!this.OooOo0o) {
                this.Oooo00O.getDrawable(0).setAlpha((int) ((1.0f - this.OooOoO) * 255.0f));
            }
            super.setImageDrawable(this.Oooo00O);
        }
    }

    private void OooO0oO() {
        if (Float.isNaN(this.Oooo00o) && Float.isNaN(this.Oooo0) && Float.isNaN(this.Oooo0O0) && Float.isNaN(this.Oooo0OO)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            OooO0o();
        }
    }

    private void setOverlay(boolean z) {
        this.OooOo0o = z;
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.OooOo0O.OooO0Oo;
    }

    public float getContrast() {
        return this.OooOo0O.OooO0o;
    }

    public float getCrossfade() {
        return this.OooOoO;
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
        return this.OooOoo0;
    }

    public float getRoundPercent() {
        return this.OooOoOO;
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
        OooO0o();
    }

    public void setAltImageDrawable(Drawable drawable) {
        Drawable drawableMutate = drawable.mutate();
        this.OooOo = drawableMutate;
        Drawable[] drawableArr = this.Oooo000;
        drawableArr[0] = this.OooOoO0;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.Oooo000);
        this.Oooo00O = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.OooOoO);
    }

    public void setAltImageResource(int i) {
        Drawable drawableOooO0O0 = C2503o00o0o0O.OooO0O0(getContext(), i);
        this.OooOo = drawableOooO0O0;
        setAltImageDrawable(drawableOooO0O0);
    }

    public void setBrightness(float f) {
        OooO0OO oooO0OO = this.OooOo0O;
        oooO0OO.OooO0Oo = f;
        oooO0OO.OooO0OO(this);
    }

    public void setContrast(float f) {
        OooO0OO oooO0OO = this.OooOo0O;
        oooO0OO.OooO0o = f;
        oooO0OO.OooO0OO(this);
    }

    public void setCrossfade(float f) {
        this.OooOoO = f;
        if (this.Oooo000 != null) {
            if (!this.OooOo0o) {
                this.Oooo00O.getDrawable(0).setAlpha((int) ((1.0f - this.OooOoO) * 255.0f));
            }
            this.Oooo00O.getDrawable(1).setAlpha((int) (this.OooOoO * 255.0f));
            super.setImageDrawable(this.Oooo00O);
        }
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.OooOo == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.OooOoO0 = drawableMutate;
        Drawable[] drawableArr = this.Oooo000;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.OooOo;
        LayerDrawable layerDrawable = new LayerDrawable(this.Oooo000);
        this.Oooo00O = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.OooOoO);
    }

    public void setImagePanX(float f) {
        this.Oooo00o = f;
        OooO0oO();
    }

    public void setImagePanY(float f) {
        this.Oooo0 = f;
        OooO0oO();
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageResource(int i) {
        if (this.OooOo == null) {
            super.setImageResource(i);
            return;
        }
        Drawable drawableMutate = C2503o00o0o0O.OooO0O0(getContext(), i).mutate();
        this.OooOoO0 = drawableMutate;
        Drawable[] drawableArr = this.Oooo000;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.OooOo;
        LayerDrawable layerDrawable = new LayerDrawable(this.Oooo000);
        this.Oooo00O = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.OooOoO);
    }

    public void setImageRotate(float f) {
        this.Oooo0OO = f;
        OooO0oO();
    }

    public void setImageZoom(float f) {
        this.Oooo0O0 = f;
        OooO0oO();
    }

    @InterfaceC1300am(21)
    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.OooOoo0 = f;
            float f2 = this.OooOoOO;
            this.OooOoOO = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.OooOoo0 != f;
        this.OooOoo0 = f;
        if (f != 0.0f) {
            if (this.OooOoo == null) {
                this.OooOoo = new Path();
            }
            if (this.OooOooo == null) {
                this.OooOooo = new RectF();
            }
            if (this.OooOooO == null) {
                OooO0O0 oooO0O0 = new OooO0O0();
                this.OooOooO = oooO0O0;
                setOutlineProvider(oooO0O0);
            }
            setClipToOutline(true);
            this.OooOooo.set(0.0f, 0.0f, getWidth(), getHeight());
            this.OooOoo.reset();
            Path path = this.OooOoo;
            RectF rectF = this.OooOooo;
            float f3 = this.OooOoo0;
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
        boolean z = this.OooOoOO != f;
        this.OooOoOO = f;
        if (f != 0.0f) {
            if (this.OooOoo == null) {
                this.OooOoo = new Path();
            }
            if (this.OooOooo == null) {
                this.OooOooo = new RectF();
            }
            if (this.OooOooO == null) {
                OooO00o oooO00o = new OooO00o();
                this.OooOooO = oooO00o;
                setOutlineProvider(oooO00o);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.OooOoOO) / 2.0f;
            this.OooOooo.set(0.0f, 0.0f, width, height);
            this.OooOoo.reset();
            this.OooOoo.addRoundRect(this.OooOooo, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        OooO0OO oooO0OO = this.OooOo0O;
        oooO0OO.OooO0o0 = f;
        oooO0OO.OooO0OO(this);
    }

    public void setWarmth(float f) {
        OooO0OO oooO0OO = this.OooOo0O;
        oooO0OO.OooO0oO = f;
        oooO0OO.OooO0OO(this);
    }

    public C4580ooOOoO0O(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo0O = new OooO0OO();
        this.OooOo0o = true;
        this.OooOo = null;
        this.OooOoO0 = null;
        this.OooOoO = 0.0f;
        this.OooOoOO = 0.0f;
        this.OooOoo0 = Float.NaN;
        this.Oooo000 = new Drawable[2];
        this.Oooo00o = Float.NaN;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        OooO0o0(context, attributeSet);
    }

    public C4580ooOOoO0O(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0O = new OooO0OO();
        this.OooOo0o = true;
        this.OooOo = null;
        this.OooOoO0 = null;
        this.OooOoO = 0.0f;
        this.OooOoOO = 0.0f;
        this.OooOoo0 = Float.NaN;
        this.Oooo000 = new Drawable[2];
        this.Oooo00o = Float.NaN;
        this.Oooo0 = Float.NaN;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = Float.NaN;
        OooO0o0(context, attributeSet);
    }
}
