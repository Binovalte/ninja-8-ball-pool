package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.oo00OOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C4138oo00OOO0 extends ViewGroup {
    public int OooOOoo;
    public boolean OooOo0;
    public int OooOo00;
    public int OooOo0O;

    public C4138oo00OOO0(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static int OooO00o(int i, int i2, int i3) {
        if (i2 != Integer.MIN_VALUE) {
            return i2 != 1073741824 ? i3 : i;
        }
        return Math.min(i3, i);
    }

    public int OooO0O0(@InterfaceC1485da View view) {
        Object tag = view.getTag(C1293ak.C1297OooO0oo.o00o0);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public boolean OooO0OO() {
        return this.OooOo0;
    }

    public final void OooO0Oo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oO00Oo0o, 0, 0);
        this.OooOOoo = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oO00OoO0, 0);
        this.OooOo00 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oO00Oo, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getItemSpacing() {
        return this.OooOo00;
    }

    public int getLineSpacing() {
        return this.OooOOoo;
    }

    public int getRowCount() {
        return this.OooOo0O;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iOooO0O0;
        int iOooO0OO;
        if (getChildCount() == 0) {
            this.OooOo0O = 0;
            return;
        }
        this.OooOo0O = 1;
        boolean z2 = C1864jG.Ooooo0o(this) == 1;
        int paddingRight = z2 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z2 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i5 = (i3 - i) - paddingLeft;
        int measuredWidth = paddingRight;
        int i6 = paddingTop;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(C1293ak.C1297OooO0oo.o00o0, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iOooO0OO = Q0.OooO0OO(marginLayoutParams);
                    iOooO0O0 = Q0.OooO0O0(marginLayoutParams);
                } else {
                    iOooO0O0 = 0;
                    iOooO0OO = 0;
                }
                int measuredWidth2 = measuredWidth + iOooO0OO + childAt.getMeasuredWidth();
                if (!this.OooOo0 && measuredWidth2 > i5) {
                    i6 = this.OooOOoo + paddingTop;
                    this.OooOo0O++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(C1293ak.C1297OooO0oo.o00o0, Integer.valueOf(this.OooOo0O - 1));
                int i8 = measuredWidth + iOooO0OO;
                int measuredWidth3 = childAt.getMeasuredWidth() + i8;
                int measuredHeight = childAt.getMeasuredHeight() + i6;
                if (z2) {
                    i8 = i5 - measuredWidth3;
                    measuredWidth3 = (i5 - measuredWidth) - iOooO0OO;
                }
                childAt.layout(i8, i6, measuredWidth3, measuredHeight);
                measuredWidth += iOooO0OO + iOooO0O0 + childAt.getMeasuredWidth() + this.OooOo00;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i5 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i5 - getPaddingRight();
        int i6 = paddingTop;
        int i7 = 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i, i2);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i3 = marginLayoutParams.leftMargin;
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                int i9 = paddingLeft2;
                if (paddingLeft2 + i3 + childAt.getMeasuredWidth() <= paddingRight || OooO0OO()) {
                    paddingLeft = i9;
                } else {
                    paddingLeft = getPaddingLeft();
                    i6 = this.OooOOoo + paddingTop;
                }
                int measuredWidth = paddingLeft + i3 + childAt.getMeasuredWidth();
                int measuredHeight = i6 + childAt.getMeasuredHeight();
                if (measuredWidth > i7) {
                    i7 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i3 + i4 + childAt.getMeasuredWidth() + this.OooOo00;
                if (i8 == getChildCount() - 1) {
                    i7 += i4;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(OooO00o(size, mode, i7 + getPaddingRight()), OooO00o(size2, mode2, paddingTop + getPaddingBottom()));
    }

    public void setItemSpacing(int i) {
        this.OooOo00 = i;
    }

    public void setLineSpacing(int i) {
        this.OooOOoo = i;
    }

    public void setSingleLine(boolean z) {
        this.OooOo0 = z;
    }

    public C4138oo00OOO0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C4138oo00OOO0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0 = false;
        OooO0Oo(context, attributeSet);
    }

    @TargetApi(21)
    public C4138oo00OOO0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.OooOo0 = false;
        OooO0Oo(context, attributeSet);
    }
}
