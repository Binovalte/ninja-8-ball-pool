package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes.dex */
public class V6 extends C2431o00Oo000 {
    public Path OooOo;
    public float OooOo0O;
    public float OooOo0o;
    public RectF OooOoO;
    public ViewOutlineProvider OooOoO0;

    public class OooO00o extends ViewOutlineProvider {
        public OooO00o() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = V6.this.getWidth();
            int height = V6.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * V6.this.OooOo0O) / 2.0f);
        }
    }

    public class OooO0O0 extends ViewOutlineProvider {
        public OooO0O0() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, V6.this.getWidth(), V6.this.getHeight(), V6.this.OooOo0o);
        }
    }

    public V6(Context context) {
        super(context);
        this.OooOo0O = 0.0f;
        this.OooOo0o = Float.NaN;
        OooO0OO(context, null);
    }

    private void OooO0OO(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOOO0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoO0) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoO) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.OooOo0o;
    }

    public float getRoundPercent() {
        return this.OooOo0O;
    }

    @InterfaceC1300am(21)
    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.OooOo0o = f;
            float f2 = this.OooOo0O;
            this.OooOo0O = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.OooOo0o != f;
        this.OooOo0o = f;
        if (f != 0.0f) {
            if (this.OooOo == null) {
                this.OooOo = new Path();
            }
            if (this.OooOoO == null) {
                this.OooOoO = new RectF();
            }
            if (this.OooOoO0 == null) {
                OooO0O0 oooO0O0 = new OooO0O0();
                this.OooOoO0 = oooO0O0;
                setOutlineProvider(oooO0O0);
            }
            setClipToOutline(true);
            this.OooOoO.set(0.0f, 0.0f, getWidth(), getHeight());
            this.OooOo.reset();
            Path path = this.OooOo;
            RectF rectF = this.OooOoO;
            float f3 = this.OooOo0o;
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
        boolean z = this.OooOo0O != f;
        this.OooOo0O = f;
        if (f != 0.0f) {
            if (this.OooOo == null) {
                this.OooOo = new Path();
            }
            if (this.OooOoO == null) {
                this.OooOoO = new RectF();
            }
            if (this.OooOoO0 == null) {
                OooO00o oooO00o = new OooO00o();
                this.OooOoO0 = oooO00o;
                setOutlineProvider(oooO00o);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.OooOo0O) / 2.0f;
            this.OooOoO.set(0.0f, 0.0f, width, height);
            this.OooOo.reset();
            this.OooOo.addRoundRect(this.OooOoO, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public V6(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo0O = 0.0f;
        this.OooOo0o = Float.NaN;
        OooO0OO(context, attributeSet);
    }

    public V6(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0O = 0.0f;
        this.OooOo0o = Float.NaN;
        OooO0OO(context, attributeSet);
    }
}
