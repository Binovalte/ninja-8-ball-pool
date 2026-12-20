package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class D6 extends View {
    public Paint OooOOoo;
    public String OooOo;
    public Paint OooOo0;
    public Paint OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;
    public int OooOoO;
    public Rect OooOoO0;
    public int OooOoOO;
    public int OooOoo;
    public int OooOoo0;

    public D6(Context context) {
        super(context);
        this.OooOOoo = new Paint();
        this.OooOo00 = new Paint();
        this.OooOo0 = new Paint();
        this.OooOo0O = true;
        this.OooOo0o = true;
        this.OooOo = null;
        this.OooOoO0 = new Rect();
        this.OooOoO = Color.argb(255, 0, 0, 0);
        this.OooOoOO = Color.argb(255, 200, 200, 200);
        this.OooOoo0 = Color.argb(255, 50, 50, 50);
        this.OooOoo = 4;
        OooO00o(context, null);
    }

    private void OooO00o(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0O0oO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0Oo) {
                    this.OooOo = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0O) {
                    this.OooOo0O = typedArrayObtainStyledAttributes.getBoolean(index, this.OooOo0O);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0O0oo) {
                    this.OooOoO = typedArrayObtainStyledAttributes.getColor(index, this.OooOoO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OO) {
                    this.OooOoo0 = typedArrayObtainStyledAttributes.getColor(index, this.OooOoo0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooo) {
                    this.OooOoOO = typedArrayObtainStyledAttributes.getColor(index, this.OooOoOO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0OoO0) {
                    this.OooOo0o = typedArrayObtainStyledAttributes.getBoolean(index, this.OooOo0o);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.OooOo == null) {
            try {
                this.OooOo = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.OooOOoo.setColor(this.OooOoO);
        this.OooOOoo.setAntiAlias(true);
        this.OooOo00.setColor(this.OooOoOO);
        this.OooOo00.setAntiAlias(true);
        this.OooOo0.setColor(this.OooOoo0);
        this.OooOoo = Math.round(this.OooOoo * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.OooOo0O) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.OooOOoo);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.OooOOoo);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.OooOOoo);
            canvas.drawLine(f, 0.0f, f, f2, this.OooOOoo);
            canvas.drawLine(f, f2, 0.0f, f2, this.OooOOoo);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.OooOOoo);
        }
        String str = this.OooOo;
        if (str == null || !this.OooOo0o) {
            return;
        }
        this.OooOo00.getTextBounds(str, 0, str.length(), this.OooOoO0);
        float fWidth = (width - this.OooOoO0.width()) / 2.0f;
        float fHeight = ((height - this.OooOoO0.height()) / 2.0f) + this.OooOoO0.height();
        this.OooOoO0.offset((int) fWidth, (int) fHeight);
        Rect rect = this.OooOoO0;
        int i = rect.left;
        int i2 = this.OooOoo;
        rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
        canvas.drawRect(this.OooOoO0, this.OooOo0);
        canvas.drawText(this.OooOo, fWidth, fHeight, this.OooOo00);
    }

    public D6(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = new Paint();
        this.OooOo00 = new Paint();
        this.OooOo0 = new Paint();
        this.OooOo0O = true;
        this.OooOo0o = true;
        this.OooOo = null;
        this.OooOoO0 = new Rect();
        this.OooOoO = Color.argb(255, 0, 0, 0);
        this.OooOoOO = Color.argb(255, 200, 200, 200);
        this.OooOoo0 = Color.argb(255, 50, 50, 50);
        this.OooOoo = 4;
        OooO00o(context, attributeSet);
    }

    public D6(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new Paint();
        this.OooOo00 = new Paint();
        this.OooOo0 = new Paint();
        this.OooOo0O = true;
        this.OooOo0o = true;
        this.OooOo = null;
        this.OooOoO0 = new Rect();
        this.OooOoO = Color.argb(255, 0, 0, 0);
        this.OooOoOO = Color.argb(255, 200, 200, 200);
        this.OooOoo0 = Color.argb(255, 50, 50, 50);
        this.OooOoo = 4;
        OooO00o(context, attributeSet);
    }
}
