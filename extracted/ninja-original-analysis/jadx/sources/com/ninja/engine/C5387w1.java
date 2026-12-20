package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5387w1 extends CardView implements Checkable, InterfaceC1436cr {
    public static final int Oooo = 8388693;
    public static final String Oooo0OO = "MaterialCardView";
    public static final int Oooo0o = 8388659;
    public static final String Oooo0o0 = "androidx.cardview.widget.CardView";
    public static final int Oooo0oO = 8388691;
    public static final int Oooo0oo = 8388661;
    public boolean OooOoo;

    @InterfaceC1485da
    public final C5581z1 OooOoo0;
    public boolean OooOooO;
    public boolean OooOooo;
    public OooO0O0 Oooo000;
    public static final int[] Oooo00O = {android.R.attr.state_checkable};
    public static final int[] Oooo00o = {android.R.attr.state_checked};
    public static final int[] Oooo0 = {C1293ak.OooO0OO.oO0OOOoo};
    public static final int Oooo0O0 = C1293ak.OooOOO.oO0OOo0;

    /* JADX INFO: renamed from: com.ninja.engine.w1$OooO00o */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    /* JADX INFO: renamed from: com.ninja.engine.w1$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o(C5387w1 c5387w1, boolean z);
    }

    public C5387w1(Context context) {
        this(context, null);
    }

    @InterfaceC1485da
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.OooOoo0.OooOO0o().getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    public void OooO0oo(int i, int i2, int i3, int i4) {
        this.OooOoo0.Ooooo0o(i, i2, i3, i4);
    }

    public final void OooOO0() {
        if (Build.VERSION.SDK_INT > 26) {
            this.OooOoo0.OooOO0O();
        }
    }

    public boolean OooOO0O() {
        C5581z1 c5581z1 = this.OooOoo0;
        return c5581z1 != null && c5581z1.Oooo000();
    }

    public boolean OooOO0o() {
        return this.OooOooo;
    }

    public void OooOOO0(int i, int i2, int i3, int i4) {
        super.OooO0oo(i, i2, i3, i4);
    }

    @Override // androidx.cardview.widget.CardView
    @InterfaceC1485da
    public ColorStateList getCardBackgroundColor() {
        return this.OooOoo0.OooOOO0();
    }

    @InterfaceC1485da
    public ColorStateList getCardForegroundColor() {
        return this.OooOoo0.OooOOO();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @InterfaceC0711Ka
    public Drawable getCheckedIcon() {
        return this.OooOoo0.OooOOOO();
    }

    public int getCheckedIconGravity() {
        return this.OooOoo0.OooOOOo();
    }

    @InterfaceC3525oOO0oO00
    public int getCheckedIconMargin() {
        return this.OooOoo0.OooOOo0();
    }

    @InterfaceC3525oOO0oO00
    public int getCheckedIconSize() {
        return this.OooOoo0.OooOOo();
    }

    @InterfaceC0711Ka
    public ColorStateList getCheckedIconTint() {
        return this.OooOoo0.OooOOoo();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.OooOoo0.OooOoo().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.OooOoo0.OooOoo().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.OooOoo0.OooOoo().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.OooOoo0.OooOoo().top;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float getProgress() {
        return this.OooOoo0.OooOo0o();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.OooOoo0.OooOo0();
    }

    public ColorStateList getRippleColor() {
        return this.OooOoo0.OooOo();
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        return this.OooOoo0.OooOoO0();
    }

    @InterfaceC3158oO0000O
    @Deprecated
    public int getStrokeColor() {
        return this.OooOoo0.OooOoO();
    }

    @InterfaceC0711Ka
    public ColorStateList getStrokeColorStateList() {
        return this.OooOoo0.OooOoOO();
    }

    @InterfaceC3525oOO0oO00
    public int getStrokeWidth() {
        return this.OooOoo0.OooOoo0();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.OooOooO;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.OooOoo0.Oooooo0();
        C1952k5.OooO0o(this, this.OooOoo0.OooOO0o());
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (OooOO0O()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Oooo00O);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Oooo00o);
        }
        if (OooOO0o()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Oooo0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Oooo0o0);
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Oooo0o0);
        accessibilityNodeInfo.setCheckable(OooOO0O());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.OooOoo0.Oooo0OO(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.OooOoo) {
            if (!this.OooOoo0.OooOooo()) {
                this.OooOoo0.Oooo0o0(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@InterfaceC3158oO0000O int i) {
        this.OooOoo0.Oooo0o(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.OooOoo0.OoooooO();
    }

    public void setCardForegroundColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo0.Oooo0oO(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.OooOoo0.Oooo0oo(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.OooOooO != z) {
            toggle();
        }
    }

    public void setCheckedIcon(@InterfaceC0711Ka Drawable drawable) {
        this.OooOoo0.OoooO0(drawable);
    }

    public void setCheckedIconGravity(int i) {
        if (this.OooOoo0.OooOOOo() != i) {
            this.OooOoo0.OoooO0O(i);
        }
    }

    public void setCheckedIconMargin(@InterfaceC3525oOO0oO00 int i) {
        this.OooOoo0.OoooO(i);
    }

    public void setCheckedIconMarginResource(@InterfaceC3522oOO0o0oo int i) {
        if (i != -1) {
            this.OooOoo0.OoooO(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(@InterfaceC3612oOOOo00 int i) {
        this.OooOoo0.OoooO0(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setCheckedIconSize(@InterfaceC3525oOO0oO00 int i) {
        this.OooOoo0.OoooOO0(i);
    }

    public void setCheckedIconSizeResource(@InterfaceC3522oOO0o0oo int i) {
        if (i != 0) {
            this.OooOoo0.OoooOO0(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo0.o000oOoO(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        C5581z1 c5581z1 = this.OooOoo0;
        if (c5581z1 != null) {
            c5581z1.Oooooo0();
        }
    }

    public void setDragged(boolean z) {
        if (this.OooOooo != z) {
            this.OooOooo = z;
            refreshDrawableState();
            OooOO0();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.OooOoo0.o0OoOo0();
    }

    public void setOnCheckedChangeListener(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        this.Oooo000 = oooO0O0;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.OooOoo0.o0OoOo0();
        this.OooOoo0.Oooooo();
    }

    public void setProgress(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooOoo0.OoooOOo(f);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.OooOoo0.OoooOOO(f);
    }

    public void setRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo0.OoooOo0(colorStateList);
    }

    public void setRippleColorResource(@InterfaceC4555ooOOOOoo int i) {
        this.OooOoo0.OoooOo0(C2503o00o0o0O.OooO00o(getContext(), i));
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        setClipToOutline(c0668Iq.OooOo0(getBoundsAsRectF()));
        this.OooOoo0.OoooOoO(c0668Iq);
    }

    public void setStrokeColor(@InterfaceC3158oO0000O int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(@InterfaceC3525oOO0oO00 int i) {
        this.OooOoo0.Ooooo00(i);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.OooOoo0.o0OoOo0();
        this.OooOoo0.Oooooo();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (OooOO0O() && isEnabled()) {
            this.OooOooO = !this.OooOooO;
            refreshDrawableState();
            OooOO0();
            this.OooOoo0.OoooO00(this.OooOooO, true);
            OooO0O0 oooO0O0 = this.Oooo000;
            if (oooO0O0 != null) {
                oooO0O0.OooO00o(this, this.OooOooO);
            }
        }
    }

    public C5387w1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0ooo);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo0.Oooo0o(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.OooOoo0.OoooOoo(colorStateList);
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5387w1(Context context, AttributeSet attributeSet, int i) {
        int i2 = Oooo0O0;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOooO = false;
        this.OooOooo = false;
        this.OooOoo = true;
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(getContext(), attributeSet, C1293ak.OooOOOO.oOOO00, i, i2, new int[0]);
        C5581z1 c5581z1 = new C5581z1(this, attributeSet, i, i2);
        this.OooOoo0 = c5581z1;
        c5581z1.Oooo0o(super.getCardBackgroundColor());
        c5581z1.Ooooo0o(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c5581z1.Oooo0O0(typedArrayOooOO0O);
        typedArrayOooOO0O.recycle();
    }
}
