package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.ninja.engine.AbstractC3879oOoOoO;
import com.ninja.engine.AbstractC5136ry;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1952k5;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2435o00Oo0Oo;
import com.ninja.engine.C3037o0oo00oo;
import com.ninja.engine.C4991py;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5090ra;
import com.ninja.engine.C5118rg;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5146s7;
import com.ninja.engine.C5184sn;
import com.ninja.engine.F1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1436cr;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC2405o00OO000;
import com.ninja.engine.InterfaceC2770o0OOooO;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC3522oOO0o0oo;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4555ooOOOOoo;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.Ry;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends C2435o00Oo0Oo implements com.google.android.material.chip.OooO00o.InterfaceC0050OooO00o, InterfaceC1436cr, F1<Chip> {
    public static final String Oooo = "Chip";
    public static final int OoooO0 = 0;
    public static final int OoooO0O = 1;
    public static final String OoooOOO = "http://schemas.android.com/apk/res/android";
    public static final int OoooOOo = 48;
    public static final String OoooOo0 = "android.widget.Button";
    public static final String OoooOoO = "android.widget.RadioButton";
    public static final String OoooOoo = "android.view.View";

    @InterfaceC0711Ka
    public InsetDrawable OooOo;

    @InterfaceC0711Ka
    public com.google.android.material.chip.OooO00o OooOo0o;

    @InterfaceC0711Ka
    public View.OnClickListener OooOoO;

    @InterfaceC0711Ka
    public RippleDrawable OooOoO0;

    @InterfaceC0711Ka
    public CompoundButton.OnCheckedChangeListener OooOoOO;
    public boolean OooOoo;

    @InterfaceC0711Ka
    public F1.OooO00o<Chip> OooOoo0;
    public boolean OooOooO;
    public boolean OooOooo;

    @InterfaceC3525oOO0oO00(unit = 1)
    public int Oooo0;
    public boolean Oooo000;
    public boolean Oooo00O;
    public int Oooo00o;

    @InterfaceC0711Ka
    public CharSequence Oooo0O0;

    @InterfaceC1485da
    public final OooO0OO Oooo0OO;
    public final Rect Oooo0o;
    public boolean Oooo0o0;
    public final RectF Oooo0oO;
    public final AbstractC5136ry Oooo0oo;
    public static final int OoooO00 = C1293ak.OooOOO.oO0Oo00;
    public static final Rect OoooO = new Rect();
    public static final int[] OoooOO0 = {R.attr.state_selected};
    public static final int[] o000oOoO = {R.attr.state_checkable};

    public class OooO00o extends AbstractC5136ry {
        public OooO00o() {
        }

        @Override // com.ninja.engine.AbstractC5136ry
        public void OooO00o(int i) {
        }

        @Override // com.ninja.engine.AbstractC5136ry
        public void OooO0O0(@InterfaceC1485da Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            chip.setText(chip.OooOo0o.o00OOooo() ? Chip.this.OooOo0o.o000Ooo0() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class OooO0O0 extends ViewOutlineProvider {
        public OooO0O0() {
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, @InterfaceC1485da Outline outline) {
            if (Chip.this.OooOo0o != null) {
                Chip.this.OooOo0o.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    public class OooO0OO extends AbstractC3879oOoOoO {
        public OooO0OO(Chip chip) {
            super(chip);
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public int OooOoo(float f, float f2) {
            return (Chip.this.OooOOO() && Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public void OooOooO(@InterfaceC1485da List<Integer> list) {
            list.add(0);
            if (Chip.this.OooOOO() && Chip.this.OooOo() && Chip.this.OooOoO != null) {
                list.add(1);
            }
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public boolean Oooo0oO(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i == 0) {
                return Chip.this.performClick();
            }
            if (i == 1) {
                return Chip.this.OooOoO();
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public void OoooO0(int i, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            if (i != 1) {
                c2247o0000OOO.o000O000("");
                c2247o0000OOO.o0000OoO(Chip.OoooO);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                closeIconContentDescription = Chip.this.getContext().getString(C1293ak.OooOOO0.o0000OOO, TextUtils.isEmpty(text) ? "" : text).trim();
            }
            c2247o0000OOO.o000O000(closeIconContentDescription);
            c2247o0000OOO.o0000OoO(Chip.this.getCloseIconTouchBoundsInt());
            c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.OooOO0);
            c2247o0000OOO.o000O00(Chip.this.isEnabled());
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public void OoooO00(@InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            c2247o0000OOO.o0000o(Chip.this.OooOOo());
            c2247o0000OOO.o0000oOo(Chip.this.isClickable());
            c2247o0000OOO.o0000oOO(Chip.this.getAccessibilityClassName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                c2247o0000OOO.o000o0o(text);
            } else {
                c2247o0000OOO.o000O000(text);
            }
        }

        @Override // com.ninja.engine.AbstractC3879oOoOoO
        public void OoooO0O(int i, boolean z) {
            if (i == 1) {
                Chip.this.Oooo000 = z;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    private void Oooo0(@InterfaceC0711Ka AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", C5090ra.C5111OooOoOO.OooOoo);
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", C5090ra.C5111OooOoOO.Oooo0, 8388627);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC1485da
    public RectF getCloseIconTouchBounds() {
        this.Oooo0oO.setEmpty();
        if (OooOOO() && this.OooOoO != null) {
            this.OooOo0o.o000OO0o(this.Oooo0oO);
        }
        return this.Oooo0oO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC1485da
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.Oooo0o.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.Oooo0o;
    }

    @InterfaceC0711Ka
    private C4991py getTextAppearance() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000OooO();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.OooOooo != z) {
            this.OooOooo = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.OooOooO != z) {
            this.OooOooO = z;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.OooO00o.InterfaceC0050OooO00o
    public void OooO00o() {
        OooOO0o(this.Oooo0);
        requestLayout();
        invalidateOutline();
    }

    public final void OooOO0(@InterfaceC1485da com.google.android.material.chip.OooO00o oooO00o) {
        oooO00o.o00OO00O(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    @InterfaceC1485da
    public final int[] OooOO0O() {
        ?? IsEnabled = isEnabled();
        int i = IsEnabled;
        if (this.Oooo000) {
            i = IsEnabled + 1;
        }
        int i2 = i;
        if (this.OooOooo) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.OooOooO) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (isChecked()) {
            i4 = i3 + 1;
        }
        int[] iArr = new int[i4];
        int i5 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i5 = 1;
        }
        if (this.Oooo000) {
            iArr[i5] = 16842908;
            i5++;
        }
        if (this.OooOooo) {
            iArr[i5] = 16843623;
            i5++;
        }
        if (this.OooOooO) {
            iArr[i5] = 16842919;
            i5++;
        }
        if (isChecked()) {
            iArr[i5] = 16842913;
        }
        return iArr;
    }

    public boolean OooOO0o(@InterfaceC3525oOO0oO00 int i) {
        this.Oooo0 = i;
        if (!OooOoo0()) {
            if (this.OooOo != null) {
                OooOoOO();
            } else {
                OooOooo();
            }
            return false;
        }
        int iMax = Math.max(0, i - this.OooOo0o.getIntrinsicHeight());
        int iMax2 = Math.max(0, i - this.OooOo0o.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.OooOo != null) {
                OooOoOO();
            } else {
                OooOooo();
            }
            return false;
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.OooOo != null) {
            Rect rect = new Rect();
            this.OooOo.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                OooOooo();
                return true;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        OooOOo0(i2, i3, i2, i3);
        OooOooo();
        return true;
    }

    public final boolean OooOOO() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        return (oooO00o == null || oooO00o.o000O0O0() == null) ? false : true;
    }

    public final void OooOOO0() {
        if (getBackgroundDrawable() == this.OooOo && this.OooOo0o.getCallback() == null) {
            this.OooOo0o.setCallback(this.OooOo);
        }
    }

    public final void OooOOOO(Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.o0OoOoOo, i, OoooO00, new int[0]);
        this.Oooo00O = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0OO0O, false);
        this.Oooo0 = (int) Math.ceil(typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.o0O00o, (float) Math.ceil(C5013qH.OooO(getContext(), 48))));
        typedArrayOooOO0O.recycle();
    }

    public final void OooOOOo() {
        setOutlineProvider(new OooO0O0());
    }

    public boolean OooOOo() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        return oooO00o != null && oooO00o.oooo00o();
    }

    public final void OooOOo0(int i, int i2, int i3, int i4) {
        this.OooOo = new InsetDrawable((Drawable) this.OooOo0o, i, i2, i3, i4);
    }

    @Deprecated
    public boolean OooOOoo() {
        return OooOo00();
    }

    public boolean OooOo() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        return oooO00o != null && oooO00o.o000o0oO();
    }

    @Deprecated
    public boolean OooOo0() {
        return OooOo0O();
    }

    public boolean OooOo00() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        return oooO00o != null && oooO00o.o000o0O();
    }

    public boolean OooOo0O() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        return oooO00o != null && oooO00o.o000o0Oo();
    }

    @Deprecated
    public boolean OooOo0o() {
        return OooOo();
    }

    @InterfaceC2877o0o000O0
    public boolean OooOoO() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.OooOoO;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        if (this.Oooo0o0) {
            this.Oooo0OO.OoooOo0(1, 1);
        }
        return z;
    }

    public final /* synthetic */ void OooOoO0(CompoundButton compoundButton, boolean z) {
        F1.OooO00o<Chip> oooO00o = this.OooOoo0;
        if (oooO00o != null) {
            oooO00o.OooO00o(this, z);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.OooOoOO;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
    }

    public final void OooOoOO() {
        if (this.OooOo != null) {
            this.OooOo = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            OooOooo();
        }
    }

    public final void OooOoo(@InterfaceC0711Ka com.google.android.material.chip.OooO00o oooO00o) {
        if (oooO00o != null) {
            oooO00o.o00OO00O(null);
        }
    }

    public boolean OooOoo0() {
        return this.Oooo00O;
    }

    public final void OooOooO() {
        boolean z;
        if (OooOOO() && OooOo() && this.OooOoO != null) {
            C1864jG.o000OOO(this, this.Oooo0OO);
            z = true;
        } else {
            C1864jG.o000OOO(this, null);
            z = false;
        }
        this.Oooo0o0 = z;
    }

    public final void OooOooo() {
        if (C5184sn.OooO00o) {
            Oooo000();
            return;
        }
        this.OooOo0o.o00OOooO(true);
        C1864jG.o000OoOo(this, getBackgroundDrawable());
        Oooo00O();
        OooOOO0();
    }

    public final void Oooo000() {
        this.OooOoO0 = new RippleDrawable(C5184sn.OooO0o0(this.OooOo0o.o000OoOO()), getBackgroundDrawable(), null);
        this.OooOo0o.o00OOooO(false);
        C1864jG.o000OoOo(this, this.OooOoO0);
        Oooo00O();
    }

    public final void Oooo00O() {
        com.google.android.material.chip.OooO00o oooO00o;
        if (TextUtils.isEmpty(getText()) || (oooO00o = this.OooOo0o) == null) {
            return;
        }
        int iO000O0o = (int) (oooO00o.o000O0o() + this.OooOo0o.o000Oooo() + this.OooOo0o.o0000O());
        int iO000O00O = (int) (this.OooOo0o.o000O00O() + this.OooOo0o.o000o000() + this.OooOo0o.o0000oO());
        if (this.OooOo != null) {
            Rect rect = new Rect();
            this.OooOo.getPadding(rect);
            iO000O00O += rect.left;
            iO000O0o += rect.right;
        }
        C1864jG.o000ooO(this, iO000O00O, getPaddingTop(), iO000O0o, getPaddingBottom());
    }

    public final void Oooo00o() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            paint.drawableState = oooO00o.getState();
        }
        C4991py textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.OooOOO(getContext(), paint, this.Oooo0oo);
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@InterfaceC1485da MotionEvent motionEvent) {
        if (this.Oooo0o0) {
            return this.Oooo0OO.OooOo0O(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.Oooo0o0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.Oooo0OO.OooOo0o(keyEvent) || this.Oooo0OO.OooOoo0() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // com.ninja.engine.C2435o00Oo0Oo, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if ((oooO00o == null || !oooO00o.o000o0o()) ? false : this.OooOo0o.o00O0oo0(OooOO0O())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @InterfaceC1485da
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.Oooo0O0)) {
            return this.Oooo0O0;
        }
        if (!OooOOo()) {
            return isClickable() ? OoooOo0 : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof C3037o0oo00oo) && ((C3037o0oo00oo) parent).OooOO0o()) ? OoooOoO : OoooOo0;
    }

    @InterfaceC0711Ka
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.OooOo;
        return insetDrawable == null ? this.OooOo0o : insetDrawable;
    }

    @InterfaceC0711Ka
    public Drawable getCheckedIcon() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o0000ooO();
        }
        return null;
    }

    @InterfaceC0711Ka
    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000();
        }
        return null;
    }

    @InterfaceC0711Ka
    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O000();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return Math.max(0.0f, oooO00o.o000OoO());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.OooOo0o;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O0o();
        }
        return 0.0f;
    }

    @InterfaceC0711Ka
    public Drawable getChipIcon() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000Ooo();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O0O();
        }
        return 0.0f;
    }

    @InterfaceC0711Ka
    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000Oo0();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O00();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O00O();
        }
        return 0.0f;
    }

    @InterfaceC0711Ka
    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O0Oo();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @InterfaceC0711Ka
    public Drawable getCloseIcon() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O0O0();
        }
        return null;
    }

    @InterfaceC0711Ka
    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O0o0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O0oO();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O0oo();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000O();
        }
        return 0.0f;
    }

    @InterfaceC0711Ka
    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o0OoO0o();
        }
        return null;
    }

    @Override // android.widget.TextView
    @InterfaceC0711Ka
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000OOoO();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@InterfaceC1485da Rect rect) {
        if (this.Oooo0o0 && (this.Oooo0OO.OooOoo0() == 1 || this.Oooo0OO.OooOo() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @InterfaceC0711Ka
    public C5146s7 getHideMotionSpec() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000Oo00();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000Oo0O();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000Oo0o();
        }
        return 0.0f;
    }

    @InterfaceC0711Ka
    public ColorStateList getRippleColor() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000OoOO();
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        return this.OooOo0o.getShapeAppearanceModel();
    }

    @InterfaceC0711Ka
    public C5146s7 getShowMotionSpec() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000OoOo();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000Oooo();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            return oooO00o.o000o000();
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o(this, this.OooOo0o);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, OoooOO0);
        }
        if (OooOOo()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o000oOoO);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.Oooo0o0) {
            this.Oooo0OO.Oooo0o(z, i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(@InterfaceC1485da MotionEvent motionEvent) {
        boolean zContains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                zContains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(zContains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(OooOOo());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof C3037o0oo00oo) {
            C3037o0oo00oo c3037o0oo00oo = (C3037o0oo00oo) getParent();
            C2247o0000OOO.o000oooO(accessibilityNodeInfo).o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(c3037o0oo00oo.OooO0O0(this), 1, c3037o0oo00oo.OooO0OO() ? c3037o0oo00oo.OooO(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @InterfaceC0711Ka
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(@InterfaceC1485da MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), C5118rg.OooO0o0) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.Oooo00o != i) {
            this.Oooo00o = i;
            Oooo00O();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@InterfaceC1485da MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.OooOooO) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.OooOooO) {
                    OooOoO();
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(@InterfaceC0711Ka CharSequence charSequence) {
        this.Oooo0O0 = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.OooOoO0) {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    @Override // com.ninja.engine.C2435o00Oo0Oo, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.OooOoO0) {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // com.ninja.engine.C2435o00Oo0Oo, android.view.View
    public void setBackgroundResource(int i) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
    }

    public void setCheckable(boolean z) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o000ooO0(z);
        }
    }

    public void setCheckableResource(@InterfaceC2770o0OOooO int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o000ooO(i);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o == null) {
            this.OooOoo = z;
        } else if (oooO00o.oooo00o()) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(@InterfaceC0711Ka Drawable drawable) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o000ooOO(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@InterfaceC2770o0OOooO int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(@InterfaceC3612oOOOo00 int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o000oooO(i);
        }
    }

    public void setCheckedIconTint(@InterfaceC0711Ka ColorStateList colorStateList) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o000oooo(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@InterfaceC4555ooOOOOoo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00(i);
        }
    }

    public void setCheckedIconVisible(@InterfaceC2770o0OOooO int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0000(i);
        }
    }

    public void setChipBackgroundColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00oOoo(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@InterfaceC4555ooOOOOoo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O000(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O000o(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O00(i);
        }
    }

    public void setChipDrawable(@InterfaceC1485da com.google.android.material.chip.OooO00o oooO00o) {
        com.google.android.material.chip.OooO00o oooO00o2 = this.OooOo0o;
        if (oooO00o2 != oooO00o) {
            OooOoo(oooO00o2);
            this.OooOo0o = oooO00o;
            oooO00o.o00OO(false);
            OooOO0(this.OooOo0o);
            OooOO0o(this.Oooo0);
        }
    }

    public void setChipEndPadding(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O00O(f);
        }
    }

    public void setChipEndPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.oOO00O(i);
        }
    }

    public void setChipIcon(@InterfaceC0711Ka Drawable drawable) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O00OO(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(@InterfaceC2770o0OOooO int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(@InterfaceC3612oOOOo00 int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O00o(i);
        }
    }

    public void setChipIconSize(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O00oO(f);
        }
    }

    public void setChipIconSizeResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.oo00o(i);
        }
    }

    public void setChipIconTint(@InterfaceC0711Ka ColorStateList colorStateList) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0(colorStateList);
        }
    }

    public void setChipIconTintResource(@InterfaceC4555ooOOOOoo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0O00(i);
        }
    }

    public void setChipIconVisible(@InterfaceC2770o0OOooO int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0O0(i);
        }
    }

    public void setChipMinHeight(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0O0o(f);
        }
    }

    public void setChipMinHeightResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0OO0(i);
        }
    }

    public void setChipStartPadding(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.oo0o0O0(f);
        }
    }

    public void setChipStartPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0OO(i);
        }
    }

    public void setChipStrokeColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0OOO(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@InterfaceC4555ooOOOOoo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0OOo(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0Oo0(f);
        }
    }

    public void setChipStrokeWidthResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.oo0oOO0(i);
        }
    }

    @Deprecated
    public void setChipText(@InterfaceC0711Ka CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@InterfaceC1513dw int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(@InterfaceC0711Ka Drawable drawable) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0OoO(drawable);
        }
        OooOooO();
    }

    public void setCloseIconContentDescription(@InterfaceC0711Ka CharSequence charSequence) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0Ooo(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@InterfaceC2770o0OOooO int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0o0(f);
        }
    }

    public void setCloseIconEndPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0o0O(i);
        }
    }

    public void setCloseIconResource(@InterfaceC3612oOOOo00 int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0o0o(i);
        }
        OooOooO();
    }

    public void setCloseIconSize(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0o(f);
        }
    }

    public void setCloseIconSizeResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0oO(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0oOO(f);
        }
    }

    public void setCloseIconStartPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0oOo(i);
        }
    }

    public void setCloseIconTint(@InterfaceC0711Ka ColorStateList colorStateList) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0oo(colorStateList);
        }
    }

    public void setCloseIconTintResource(@InterfaceC4555ooOOOOoo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0ooo(i);
        }
    }

    public void setCloseIconVisible(@InterfaceC2770o0OOooO int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // com.ninja.engine.C2435o00Oo0Oo, android.widget.TextView
    public void setCompoundDrawables(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // com.ninja.engine.C2435o00Oo0Oo, android.widget.TextView
    @InterfaceC1300am(17)
    public void setCompoundDrawablesRelative(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public void setElevation(float f) {
        super.setElevation(f);
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00Ooo(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.OooOo0o == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO00o(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.Oooo00O = z;
        OooOO0o(this.Oooo0);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            return;
        }
        super.setGravity(i);
    }

    public void setHideMotionSpec(@InterfaceC0711Ka C5146s7 c5146s7) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO0(c5146s7);
        }
    }

    public void setHideMotionSpecResource(@InterfaceC2405o00OO000 int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO0O0(i);
        }
    }

    public void setIconEndPadding(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO0O(f);
        }
    }

    public void setIconEndPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO0OO(i);
        }
    }

    public void setIconStartPadding(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO0o0(f);
        }
    }

    public void setIconStartPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO0o(i);
        }
    }

    @Override // com.ninja.engine.F1
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setInternalOnCheckedChangeListener(@InterfaceC0711Ka F1.OooO00o<Chip> oooO00o) {
        this.OooOoo0 = oooO00o;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.OooOo0o == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@InterfaceC5553yi int i) {
        super.setMaxWidth(i);
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO0oO(i);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@InterfaceC0711Ka CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.OooOoOO = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.OooOoO = onClickListener;
        OooOooO();
    }

    public void setRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO0oo(colorStateList);
        }
        if (this.OooOo0o.o000o00O()) {
            return;
        }
        Oooo000();
    }

    public void setRippleColorResource(@InterfaceC4555ooOOOOoo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.oo0O(i);
            if (this.OooOo0o.o000o00O()) {
                return;
            }
            Oooo000();
        }
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        this.OooOo0o.setShapeAppearanceModel(c0668Iq);
    }

    public void setShowMotionSpec(@InterfaceC0711Ka C5146s7 c5146s7) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OOO00(c5146s7);
        }
    }

    public void setShowMotionSpecResource(@InterfaceC2405o00OO000 int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OOO0(i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(oooO00o.o00OOooo() ? null : charSequence, bufferType);
        com.google.android.material.chip.OooO00o oooO00o2 = this.OooOo0o;
        if (oooO00o2 != null) {
            oooO00o2.o00OOO0O(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OOO(i);
        }
        Oooo00o();
    }

    public void setTextAppearanceResource(@InterfaceC5439ww int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OOOOo(f);
        }
    }

    public void setTextEndPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.oOooo0o(i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OOOo(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
        }
        Oooo00o();
    }

    public void setTextStartPadding(float f) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OOOoO(f);
        }
    }

    public void setTextStartPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OOoo(i);
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o00O0);
    }

    public void setCheckedIconVisible(boolean z) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o0O0ooO(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00O0O0O(z);
        }
    }

    public void setCloseIconVisible(boolean z) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OO000(z);
        }
        OooOooO();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o00OOO(i);
        }
        Oooo00o();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i) {
        int i2 = OoooO00;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.Oooo0o = new Rect();
        this.Oooo0oO = new RectF();
        this.Oooo0oo = new OooO00o();
        Context context2 = getContext();
        Oooo0(attributeSet);
        com.google.android.material.chip.OooO00o oooO00oO0000Oo0 = com.google.android.material.chip.OooO00o.o0000Oo0(context2, attributeSet, i, i2);
        OooOOOO(context2, attributeSet, i);
        setChipDrawable(oooO00oO0000Oo0);
        oooO00oO0000Oo0.o00Ooo(C1864jG.OoooO(this));
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.o0OoOoOo, i, i2, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.o0O000o0));
        }
        boolean zHasValue = typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0OOo);
        typedArrayOooOO0O.recycle();
        this.Oooo0OO = new OooO0OO(this);
        OooOooO();
        if (!zHasValue) {
            OooOOOo();
        }
        setChecked(this.OooOoo);
        setText(oooO00oO0000Oo0.o000Ooo0());
        setEllipsize(oooO00oO0000Oo0.o000OOoO());
        Oooo00o();
        if (!this.OooOo0o.o00OOooo()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        Oooo00O();
        if (OooOoo0()) {
            setMinHeight(this.Oooo0);
        }
        this.Oooo00o = C1864jG.Ooooo0o(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ninja.engine.o0oo00oO
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.OooO00o.OooOoO0(compoundButton, z);
            }
        });
    }

    public void setTextAppearance(@InterfaceC0711Ka C4991py c4991py) {
        com.google.android.material.chip.OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.o0o0Oo(c4991py);
        }
        Oooo00o();
    }
}
