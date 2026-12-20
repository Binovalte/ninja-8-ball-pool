package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class N1 extends View {
    public static final int OooOo = C1293ak.OooOOO.oO0oO00;

    @InterfaceC1485da
    public final C1851j5 OooOOoo;

    @InterfaceC3158oO0000O
    public int OooOo0;
    public int OooOo00;
    public int OooOo0O;
    public int OooOo0o;

    public N1(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public int getDividerColor() {
        return this.OooOo0;
    }

    @InterfaceC5553yi
    public int getDividerInsetEnd() {
        return this.OooOo0o;
    }

    @InterfaceC5553yi
    public int getDividerInsetStart() {
        return this.OooOo0O;
    }

    public int getDividerThickness() {
        return this.OooOo00;
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        int width;
        int i;
        super.onDraw(canvas);
        boolean z = C1864jG.Ooooo0o(this) == 1;
        int i2 = z ? this.OooOo0o : this.OooOo0O;
        if (z) {
            width = getWidth();
            i = this.OooOo0O;
        } else {
            width = getWidth();
            i = this.OooOo0o;
        }
        this.OooOOoo.setBounds(i2, 0, width - i, getBottom() - getTop());
        this.OooOOoo.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.OooOo00;
            if (i3 > 0 && measuredHeight != i3) {
                measuredHeight = i3;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(@InterfaceC3158oO0000O int i) {
        if (this.OooOo0 != i) {
            this.OooOo0 = i;
            this.OooOOoo.o00o0O(ColorStateList.valueOf(i));
            invalidate();
        }
    }

    public void setDividerColorResource(@InterfaceC4555ooOOOOoo int i) {
        setDividerColor(C3284oO0O0oO.OooO0oO(getContext(), i));
    }

    public void setDividerInsetEnd(@InterfaceC5553yi int i) {
        this.OooOo0o = i;
    }

    public void setDividerInsetEndResource(@InterfaceC3522oOO0o0oo int i) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerInsetStart(@InterfaceC5553yi int i) {
        this.OooOo0O = i;
    }

    public void setDividerInsetStartResource(@InterfaceC3522oOO0o0oo int i) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerThickness(@InterfaceC5553yi int i) {
        if (this.OooOo00 != i) {
            this.OooOo00 = i;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(@InterfaceC3522oOO0o0oo int i) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i));
    }

    public N1(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0OO0o);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public N1(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = OooOo;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.OooOOoo = new C1851j5();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oOOOO0OO, i, i2, new int[0]);
        this.OooOo00 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOOOO00O, getResources().getDimensionPixelSize(C1293ak.OooO0o.o0OOooO));
        this.OooOo0O = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.oOOOoo00, 0);
        this.OooOo0o = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.oOOOO00, 0);
        setDividerColor(C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oOOOO000).getDefaultColor());
        typedArrayOooOO0O.recycle();
    }
}
