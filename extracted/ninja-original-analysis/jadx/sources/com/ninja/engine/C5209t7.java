package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.ninja.engine.t7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5209t7 extends D6 {
    public static final String Oooo0OO = "MotionTelltales";
    public Paint OooOooO;
    public C2092m7 OooOooo;
    public int Oooo0;
    public float[] Oooo000;
    public Matrix Oooo00O;
    public int Oooo00o;
    public float Oooo0O0;

    public C5209t7(Context context) {
        super(context);
        this.OooOooO = new Paint();
        this.Oooo000 = new float[2];
        this.Oooo00O = new Matrix();
        this.Oooo00o = 0;
        this.Oooo0 = -65281;
        this.Oooo0O0 = 0.25f;
        OooO00o(context, null);
    }

    public final void OooO00o(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo00o);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo00oO) {
                    this.Oooo0 = typedArrayObtainStyledAttributes.getColor(index, this.Oooo0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0) {
                    this.Oooo00o = typedArrayObtainStyledAttributes.getInt(index, this.Oooo00o);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo00oo) {
                    this.Oooo0O0 = typedArrayObtainStyledAttributes.getFloat(index, this.Oooo0O0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.OooOooO.setColor(this.Oooo0);
        this.OooOooO.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ninja.engine.D6, android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.Oooo00O);
        if (this.OooOooo == null) {
            ViewParent parent = getParent();
            if (parent instanceof C2092m7) {
                this.OooOooo = (C2092m7) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i = 0; i < 5; i++) {
            float f = fArr[i];
            for (int i2 = 0; i2 < 5; i2++) {
                float f2 = fArr[i2];
                this.OooOooo.o00000Oo(this, f2, f, this.Oooo000, this.Oooo00o);
                this.Oooo00O.mapVectors(this.Oooo000);
                float f3 = width * f2;
                float f4 = height * f;
                float[] fArr2 = this.Oooo000;
                float f5 = fArr2[0];
                float f6 = this.Oooo0O0;
                float f7 = f4 - (fArr2[1] * f6);
                this.Oooo00O.mapVectors(fArr2);
                canvas.drawLine(f3, f4, f3 - (f5 * f6), f7, this.OooOooO);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.OooOo = charSequence.toString();
        requestLayout();
    }

    public C5209t7(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOooO = new Paint();
        this.Oooo000 = new float[2];
        this.Oooo00O = new Matrix();
        this.Oooo00o = 0;
        this.Oooo0 = -65281;
        this.Oooo0O0 = 0.25f;
        OooO00o(context, attributeSet);
    }

    public C5209t7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOooO = new Paint();
        this.Oooo000 = new float[2];
        this.Oooo00O = new Matrix();
        this.Oooo00o = 0;
        this.Oooo0 = -65281;
        this.Oooo0O0 = 0.25f;
        OooO00o(context, attributeSet);
    }
}
