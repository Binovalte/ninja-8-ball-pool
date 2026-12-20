package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.Gq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0605Gq extends ViewGroup {
    public final int OooOOoo;
    public final Rect OooOo;
    public int OooOo0;
    public int OooOo00;
    public Drawable OooOo0O;
    public final Rect OooOo0o;
    public boolean OooOoO;
    public int OooOoO0;
    public boolean OooOoOO;
    public int OooOoo;
    public final Paint OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public int Oooo;
    public float Oooo0;
    public float Oooo000;
    public float Oooo00O;
    public float Oooo00o;
    public float Oooo0O0;
    public float Oooo0OO;
    public int Oooo0o;
    public float Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;
    public HashMap OoooO00;

    /* JADX INFO: renamed from: com.ninja.engine.Gq$OooO00o */
    public static final class OooO00o extends ViewGroup.MarginLayoutParams {
        public int OooO00o;
        public static final C0067OooO00o OooO0OO = new C0067OooO00o(null);
        public static final int OooO0O0 = -1;

        /* JADX INFO: renamed from: com.ninja.engine.Gq$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0067OooO00o {
            public C0067OooO00o() {
            }

            public final int OooO00o() {
                return OooO00o.OooO0O0;
            }

            public /* synthetic */ C0067OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet) {
            super(context, attributeSet);
            C4897ooooo0.OooOOo0(context, "c");
            C0067OooO00o c0067OooO00o = OooO0OO;
            this.OooO00o = c0067OooO00o.OooO00o();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1570ek.C1575OooOO0o.o0O000);
            this.OooO00o = typedArrayObtainStyledAttributes.getInt(C1570ek.C1575OooOO0o.o0O000O, c0067OooO00o.OooO00o());
            typedArrayObtainStyledAttributes.recycle();
        }

        public final int OooO0O0() {
            return this.OooO00o;
        }

        public final void OooO0OO(int i) {
            this.OooO00o = i;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(@InterfaceC1993ka ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            C4897ooooo0.OooOOo0(layoutParams, ExecutorServiceC4317oo0o0OOO.OooOo00);
            this.OooO00o = OooO0OO.OooO00o();
        }
    }

    @InterfaceC4823oooOooOo
    public C0605Gq(@InterfaceC0687Ja Context context) {
        this(context, null, 0, 6, null);
    }

    private final int getPaddingBottomWithForeground() {
        return getPaddingBottom();
    }

    private final int getPaddingTopWithForeground() {
        return getPaddingTop();
    }

    private final float getShadowMarginMax() {
        Integer numO000oo00 = C2602o0O000o0.o000oo00(new int[]{this.Oooo0oO, this.Oooo0o, this.Oooo0oo, this.Oooo});
        if (numO000oo00 != null) {
            return numO000oo00.intValue();
        }
        return 0.0f;
    }

    public final void OooO() {
        OooOO0(getShadowRadius(), this.Oooo00O, this.Oooo00o, this.OooOoo);
    }

    public void OooO00o() {
        HashMap map = this.OoooO00;
        if (map != null) {
            map.clear();
        }
    }

    public View OooO0O0(int i) {
        if (this.OoooO00 == null) {
            this.OoooO00 = new HashMap();
        }
        View view = (View) this.OoooO00.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.OoooO00.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void OooO0OO(@InterfaceC0687Ja Canvas canvas) {
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            if (this.OooOoOO) {
                this.OooOoOO = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.OooOoO) {
                    this.OooOo0o.set(0, 0, right, bottom);
                } else {
                    this.OooOo0o.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.OooOoO0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), this.OooOo0o, this.OooOo);
                drawable.setBounds(this.OooOo);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public OooO00o generateLayoutParams(@InterfaceC1993ka AttributeSet attributeSet) {
        C4897ooooo0.OooOOo0(attributeSet, "attrs");
        Context context = getContext();
        C4897ooooo0.OooO0oo(context, "context");
        return new OooO00o(context, attributeSet);
    }

    public final void OooO0o(float f, float f2, float f3, float f4) {
        this.Oooo0 = f;
        this.Oooo0O0 = f2;
        this.Oooo0o0 = f3;
        this.Oooo0OO = f4;
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    public final void OooO0o0(int i, int i2, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8;
        int childCount = getChildCount();
        int paddingLeftWithForeground = getPaddingLeftWithForeground();
        int paddingRightWithForeground = (i3 - i) - getPaddingRightWithForeground();
        int paddingTopWithForeground = getPaddingTopWithForeground();
        int paddingBottomWithForeground = (i4 - i2) - getPaddingBottomWithForeground();
        int i9 = childCount - 1;
        if (i9 < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            View childAt = getChildAt(i10);
            C4897ooooo0.OooO0oo(childAt, "child");
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams == null) {
                    throw new WB("null cannot be cast to non-null type com.loopeer.shadow.ShadowView.LayoutParams");
                }
                OooO00o oooO00o = (OooO00o) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int iOooO0O0 = oooO00o.OooO0O0();
                if (iOooO0O0 == -1) {
                    iOooO0O0 = this.OooOOoo;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(iOooO0O0, getLayoutDirection());
                int i11 = iOooO0O0 & C2517o00oO00O.OooOOOO;
                int i12 = absoluteGravity & 7;
                if (i12 != 1) {
                    if (i12 == 3 || i12 != 5) {
                        i6 = ((ViewGroup.MarginLayoutParams) oooO00o).leftMargin + paddingLeftWithForeground + this.Oooo0oO;
                    } else if (z) {
                        i6 = 0;
                    } else {
                        i5 = (paddingRightWithForeground - measuredWidth) - ((ViewGroup.MarginLayoutParams) oooO00o).rightMargin;
                    }
                    if (i11 != 16) {
                        if (i11 == 48 && i11 == 80) {
                            i7 = (paddingBottomWithForeground - measuredHeight) - ((ViewGroup.MarginLayoutParams) oooO00o).bottomMargin;
                        } else {
                            i8 = ((ViewGroup.MarginLayoutParams) oooO00o).topMargin + paddingTopWithForeground + this.Oooo0o;
                        }
                        childAt.layout(i6, i8, measuredWidth + i6, measuredHeight + i8);
                    } else {
                        i7 = ((((((paddingBottomWithForeground - paddingTopWithForeground) - measuredHeight) / 2) + paddingTopWithForeground) + ((ViewGroup.MarginLayoutParams) oooO00o).topMargin) - ((ViewGroup.MarginLayoutParams) oooO00o).bottomMargin) + this.Oooo0o;
                    }
                    i8 = i7 - this.Oooo;
                    childAt.layout(i6, i8, measuredWidth + i6, measuredHeight + i8);
                } else {
                    i5 = ((((((paddingRightWithForeground - paddingLeftWithForeground) - measuredWidth) / 2) + paddingLeftWithForeground) + ((ViewGroup.MarginLayoutParams) oooO00o).leftMargin) - ((ViewGroup.MarginLayoutParams) oooO00o).rightMargin) + this.Oooo0oO;
                }
                i6 = i5 - this.Oooo0oo;
                if (i11 != 16) {
                    if (i11 == 48) {
                    }
                    i8 = ((ViewGroup.MarginLayoutParams) oooO00o).topMargin + paddingTopWithForeground + this.Oooo0o;
                    childAt.layout(i6, i8, measuredWidth + i6, measuredHeight + i8);
                } else {
                    i7 = ((((((paddingBottomWithForeground - paddingTopWithForeground) - measuredHeight) / 2) + paddingTopWithForeground) + ((ViewGroup.MarginLayoutParams) oooO00o).topMargin) - ((ViewGroup.MarginLayoutParams) oooO00o).bottomMargin) + this.Oooo0o;
                }
                i8 = i7 - this.Oooo;
                childAt.layout(i6, i8, measuredWidth + i6, measuredHeight + i8);
            }
            if (i10 == i9) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void OooO0oO(int i, int i2, int i3, int i4) {
        setShadowMarginLeft(i);
        setShadowMarginTop(i2);
        setShadowMarginRight(i3);
        setShadowMarginBottom(i4);
        requestLayout();
        invalidate();
    }

    public final void OooO0oo() {
        RippleDrawable rippleDrawable = (RippleDrawable) this.OooOo0O;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(ColorStateList.valueOf(this.OooOooO));
        }
    }

    public final void OooOO0(float f, float f2, float f3, int i) {
        this.OooOoo0.setShadowLayer(f, f2, f3, i);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(@InterfaceC1993ka ViewGroup.LayoutParams layoutParams) {
        C4897ooooo0.OooOOo0(layoutParams, "p");
        return layoutParams instanceof OooO00o;
    }

    @Override // android.view.View
    public void draw(@InterfaceC0687Ja Canvas canvas) {
        super.draw(canvas);
        if (canvas != null) {
            canvas.save();
            canvas.clipPath(C1368br.OooO00o.OooO00o(this.Oooo0oO, this.Oooo0o, getMeasuredWidth() - this.Oooo0oo, getMeasuredHeight() - this.Oooo, this.Oooo0, this.Oooo0O0, this.Oooo0o0, this.Oooo0OO));
            OooO0OO(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            if (!drawable.isStateful()) {
                drawable = null;
            }
            if (drawable != null) {
                drawable.setState(getDrawableState());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @InterfaceC1993ka
    public CharSequence getAccessibilityClassName() {
        String name = FrameLayout.class.getName();
        C4897ooooo0.OooO0oo(name, "FrameLayout::class.java.name");
        return name;
    }

    public final int getBackgroundClr() {
        return this.OooOooo;
    }

    public final float getCornerRadiusBL() {
        return this.Oooo0OO;
    }

    public final float getCornerRadiusBR() {
        return this.Oooo0o0;
    }

    public final float getCornerRadiusTL() {
        return this.Oooo0;
    }

    public final float getCornerRadiusTR() {
        return this.Oooo0O0;
    }

    @Override // android.view.View
    @InterfaceC0687Ja
    public Drawable getForeground() {
        return this.OooOo0O;
    }

    public final int getForegroundColor() {
        return this.OooOooO;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.OooOoO0;
    }

    public final int getPaddingLeftWithForeground() {
        return getPaddingLeft();
    }

    public final int getPaddingRightWithForeground() {
        return getPaddingRight();
    }

    public final int getShadowColor() {
        return this.OooOoo;
    }

    public final float getShadowDx() {
        return this.Oooo00O;
    }

    public final float getShadowDy() {
        return this.Oooo00o;
    }

    public final int getShadowMarginBottom() {
        return this.Oooo;
    }

    public final int getShadowMarginLeft() {
        return this.Oooo0oO;
    }

    public final int getShadowMarginRight() {
        return this.Oooo0oo;
    }

    public final int getShadowMarginTop() {
        return this.Oooo0o;
    }

    public final float getShadowRadius() {
        return (this.Oooo000 <= getShadowMarginMax() || getShadowMarginMax() == 0.0f) ? this.Oooo000 : getShadowMarginMax();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC0687Ja Canvas canvas) {
        super.onDraw(canvas);
        if (canvas != null) {
            Path pathOooO00o = C1368br.OooO00o.OooO00o(this.Oooo0oO, this.Oooo0o, getMeasuredWidth() - this.Oooo0oo, getMeasuredHeight() - this.Oooo, this.Oooo0, this.Oooo0O0, this.Oooo0o0, this.Oooo0OO);
            canvas.drawPath(pathOooO00o, this.OooOoo0);
            canvas.clipPath(pathOooO00o);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        OooO0o0(i, i2, i3, i4, false);
        if (z) {
            this.OooOoOO = z;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        int iCombineMeasuredStates;
        int i3 = 0;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        boolean z = getLayoutParams().width == -1;
        boolean z2 = getLayoutParams().height == -1;
        int iMakeMeasureSpec = z ? View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - this.Oooo0oo) - this.Oooo0oO, 1073741824) : i;
        int iMakeMeasureSpec2 = z2 ? View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.Oooo0o) - this.Oooo, 1073741824) : i2;
        View childAt = getChildAt(0);
        C4897ooooo0.OooO0oo(childAt, "child");
        if (childAt.getVisibility() != 8) {
            measureChildWithMargins(childAt, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams == null) {
                throw new WB("null cannot be cast to non-null type com.loopeer.shadow.ShadowView.LayoutParams");
            }
            OooO00o oooO00o = (OooO00o) layoutParams;
            int measuredWidth = childAt.getMeasuredWidth();
            if (!z) {
                measuredWidth = measuredWidth + this.Oooo0oO + this.Oooo0oo;
            }
            int iMax2 = Math.max(0, measuredWidth + ((ViewGroup.MarginLayoutParams) oooO00o).leftMargin + ((ViewGroup.MarginLayoutParams) oooO00o).rightMargin);
            int measuredHeight = childAt.getMeasuredHeight();
            if (!z2) {
                measuredHeight = measuredHeight + this.Oooo0o + this.Oooo;
            }
            iMax = Math.max(0, measuredHeight + ((ViewGroup.MarginLayoutParams) oooO00o).topMargin + ((ViewGroup.MarginLayoutParams) oooO00o).bottomMargin);
            iCombineMeasuredStates = View.combineMeasuredStates(0, childAt.getMeasuredState());
            i3 = iMax2;
        } else {
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        int paddingLeft = i3 + getPaddingLeft() + getPaddingRight();
        int iMax3 = Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight());
        int iMax4 = Math.max(paddingLeft, getSuggestedMinimumWidth());
        Drawable foreground = getForeground();
        if (foreground != null) {
            iMax3 = Math.max(iMax3, foreground.getMinimumHeight());
            iMax4 = Math.max(iMax4, foreground.getMinimumWidth());
        }
        if (!z) {
            i = iMakeMeasureSpec;
        }
        int iResolveSizeAndState = View.resolveSizeAndState(iMax4, i, iCombineMeasuredStates);
        if (!z2) {
            i2 = iMakeMeasureSpec2;
        }
        setMeasuredDimension(iResolveSizeAndState, View.resolveSizeAndState(iMax3, i2, iCombineMeasuredStates << 16));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.OooOoOO = true;
    }

    public final void setBackgroundClr(int i) {
        this.OooOooo = i;
        invalidate();
    }

    public final void setCornerRadiusBL(float f) {
        this.Oooo0OO = f;
    }

    public final void setCornerRadiusBR(float f) {
        this.Oooo0o0 = f;
    }

    public final void setCornerRadiusTL(float f) {
        this.Oooo0 = f;
    }

    public final void setCornerRadiusTR(float f) {
        this.Oooo0O0 = f;
    }

    @Override // android.view.View
    public void setForeground(@InterfaceC0687Ja Drawable drawable) {
        Drawable drawable2 = this.OooOo0O;
        if (drawable2 != null) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            unscheduleDrawable(this.OooOo0O);
        }
        this.OooOo0O = drawable;
        OooO0oo();
        if (drawable != null) {
            setWillNotDraw(false);
            drawable.setCallback(this);
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
            if (this.OooOoO0 == 119) {
                drawable.getPadding(new Rect());
            }
        }
        requestLayout();
        invalidate();
    }

    public final void setForegroundColor(int i) {
        this.OooOooO = i;
        OooO0oo();
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.OooOoO0 != i) {
            if ((8388615 & i) == 0) {
                i |= C4373oo0oo0oo.OooO0O0;
            }
            if ((i & C2517o00oO00O.OooOOOO) == 0) {
                i |= 48;
            }
            this.OooOoO0 = i;
            if (i == 119 && this.OooOo0O != null) {
                Rect rect = new Rect();
                Drawable drawable = this.OooOo0O;
                if (drawable != null) {
                    drawable.getPadding(rect);
                }
            }
            requestLayout();
        }
    }

    public final void setShadowColor(int i) {
        this.OooOoo = i;
        OooOO0(getShadowRadius(), this.Oooo00O, this.Oooo00o, i);
    }

    public final void setShadowDx(float f) {
        this.Oooo00O = f;
        OooOO0(getShadowRadius(), f, this.Oooo00o, this.OooOoo);
    }

    public final void setShadowDy(float f) {
        this.Oooo00o = f;
        OooOO0(getShadowRadius(), this.Oooo00O, f, this.OooOoo);
    }

    public final void setShadowMarginBottom(int i) {
        this.Oooo = i;
        OooO();
    }

    public final void setShadowMarginLeft(int i) {
        this.Oooo0oO = i;
        OooO();
    }

    public final void setShadowMarginRight(int i) {
        this.Oooo0oo = i;
        OooO();
    }

    public final void setShadowMarginTop(int i) {
        this.Oooo0o = i;
        OooO();
    }

    public final void setShadowRadius(float f) {
        float shadowMarginMax = (f <= getShadowMarginMax() || getShadowMarginMax() == 0.0f) ? f : getShadowMarginMax();
        this.Oooo000 = f;
        OooOO0(shadowMarginMax, this.Oooo00O, this.Oooo00o, this.OooOoo);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.View
    public boolean verifyDrawable(@InterfaceC1993ka Drawable drawable) {
        C4897ooooo0.OooOOo0(drawable, "who");
        return super.verifyDrawable(drawable) || drawable == this.OooOo0O;
    }

    @InterfaceC4823oooOooOo
    public C0605Gq(@InterfaceC0687Ja Context context, @InterfaceC0687Ja AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @Override // android.view.ViewGroup
    @InterfaceC1993ka
    public ViewGroup.LayoutParams generateLayoutParams(@InterfaceC1993ka ViewGroup.LayoutParams layoutParams) {
        C4897ooooo0.OooOOo0(layoutParams, "lp");
        return new OooO00o(layoutParams);
    }

    @InterfaceC4823oooOooOo
    public C0605Gq(@InterfaceC0687Ja Context context, @InterfaceC0687Ja AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = 8388659;
        this.OooOo00 = -1;
        this.OooOo0o = new Rect();
        this.OooOo = new Rect();
        this.OooOoO0 = 119;
        this.OooOoO = true;
        Paint paint = new Paint();
        this.OooOoo0 = paint;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1570ek.C1575OooOO0o.o00ooOo, i, 0);
        int i2 = C1570ek.C1575OooOO0o.o00oooOo;
        if (context == null) {
            C4897ooooo0.Oooo0o0();
        }
        setShadowColor(typedArrayObtainStyledAttributes.getColor(i2, C3284oO0O0oO.OooO0oO(context, C1570ek.C1571OooO0Oo.o0ooOOo)));
        setForegroundColor(typedArrayObtainStyledAttributes.getColor(C1570ek.C1575OooOO0o.o00oooOO, C3284oO0O0oO.OooO0oO(context, C1570ek.C1571OooO0Oo.o0ooOoO)));
        setBackgroundClr(typedArrayObtainStyledAttributes.getColor(C1570ek.C1575OooOO0o.o00ooOoo, -1));
        setShadowDx(typedArrayObtainStyledAttributes.getFloat(C1570ek.C1575OooOO0o.o00oooo0, 0.0f));
        setShadowDy(typedArrayObtainStyledAttributes.getFloat(C1570ek.C1575OooOO0o.o00oooo, 1.0f));
        setShadowRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o0O0000o, this.OooOo0));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C1570ek.C1575OooOO0o.o00ooOoO);
        if (drawable != null) {
            setForeground(drawable);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o00ooooO, this.OooOo00);
        if (dimensionPixelSize >= 0) {
            setShadowMarginTop(dimensionPixelSize);
            setShadowMarginLeft(dimensionPixelSize);
            setShadowMarginRight(dimensionPixelSize);
        } else {
            setShadowMarginTop(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o0O0000O, this.OooOo0));
            setShadowMarginLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o0, this.OooOo0));
            setShadowMarginRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o0O00000, this.OooOo0));
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o00ooooo, this.OooOo0);
        }
        setShadowMarginBottom(dimensionPixelSize);
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o00ooo00, this.OooOo00);
        if (dimensionPixelSize2 >= 0) {
            this.Oooo0 = dimensionPixelSize2;
            this.Oooo0O0 = dimensionPixelSize2;
            this.Oooo0OO = dimensionPixelSize2;
        } else {
            this.Oooo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o00ooo0o, this.OooOo0);
            this.Oooo0O0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o00oooO, this.OooOo0);
            this.Oooo0OO = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o00ooo0, this.OooOo0);
            dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1570ek.C1575OooOO0o.o00ooo0O, this.OooOo0);
        }
        this.Oooo0o0 = dimensionPixelSize2;
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(this.OooOooo);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        setLayerType(1, null);
        setWillNotDraw(false);
        setBackground(null);
    }

    @InterfaceC4823oooOooOo
    public /* synthetic */ C0605Gq(Context context, AttributeSet attributeSet, int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
