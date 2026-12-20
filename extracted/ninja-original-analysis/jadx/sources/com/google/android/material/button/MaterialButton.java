package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1952k5;
import com.ninja.engine.C2431o00Oo000;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5326v1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1436cr;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3522oOO0o0oo;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4555ooOOOOoo;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.Ny;
import com.ninja.engine.Ry;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends C2431o00Oo000 implements Checkable, InterfaceC1436cr {
    public static final int Oooo = 16;
    public static final int Oooo0o = 2;
    public static final int Oooo0o0 = 1;
    public static final int Oooo0oO = 3;
    public static final int Oooo0oo = 4;
    public static final String OoooO0 = "MaterialButton";
    public static final int OoooO00 = 32;

    @InterfaceC0711Ka
    public OooO0OO OooOo;

    @InterfaceC1485da
    public final C5326v1 OooOo0O;

    @InterfaceC1485da
    public final LinkedHashSet<OooO0O0> OooOo0o;

    @InterfaceC0711Ka
    public ColorStateList OooOoO;

    @InterfaceC0711Ka
    public PorterDuff.Mode OooOoO0;

    @InterfaceC0711Ka
    public Drawable OooOoOO;

    @InterfaceC5553yi
    public int OooOoo;

    @InterfaceC0711Ka
    public String OooOoo0;

    @InterfaceC5553yi
    public int OooOooO;

    @InterfaceC5553yi
    public int OooOooo;
    public int Oooo0;

    @InterfaceC5553yi
    public int Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public static final int[] Oooo0O0 = {R.attr.state_checkable};
    public static final int[] Oooo0OO = {R.attr.state_checked};
    public static final int OoooO0O = C1293ak.OooOOO.oO0O0ooo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    public interface OooO0O0 {
        void OooO00o(MaterialButton materialButton, boolean z);
    }

    public interface OooO0OO {
        void OooO00o(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$OooO0Oo, reason: case insensitive filesystem */
    public static class C0376OooO0Oo extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<C0376OooO0Oo> CREATOR = new OooO00o();
        public boolean OooOo0;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$OooO0Oo$OooO00o */
        public class OooO00o implements Parcelable.ClassLoaderCreator<C0376OooO0Oo> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0376OooO0Oo createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new C0376OooO0Oo(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0376OooO0Oo createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                return new C0376OooO0Oo(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public C0376OooO0Oo[] newArray(int i) {
                return new C0376OooO0Oo[i];
            }
        }

        public C0376OooO0Oo(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            OooO0O0(parcel);
        }

        public final void OooO0O0(@InterfaceC1485da Parcel parcel) {
            this.OooOo0 = parcel.readInt() == 1;
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOo0 ? 1 : 0);
        }

        public C0376OooO0Oo(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public MaterialButton(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & C4373oo0oo0oo.OooO0Oo;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean OooO() {
        C5326v1 c5326v1 = this.OooOo0O;
        return (c5326v1 == null || c5326v1.OooOOOO()) ? false : true;
    }

    public void OooO00o(@InterfaceC1485da OooO0O0 oooO0O0) {
        this.OooOo0o.add(oooO0O0);
    }

    public void OooO0O0() {
        this.OooOo0o.clear();
    }

    public boolean OooO0OO() {
        C5326v1 c5326v1 = this.OooOo0O;
        return c5326v1 != null && c5326v1.OooOOOo();
    }

    public final boolean OooO0Oo() {
        int i = this.Oooo0;
        return i == 3 || i == 4;
    }

    public final boolean OooO0o() {
        int i = this.Oooo0;
        return i == 16 || i == 32;
    }

    public final boolean OooO0o0() {
        int i = this.Oooo0;
        return i == 1 || i == 2;
    }

    public final boolean OooO0oO() {
        return C1864jG.Ooooo0o(this) == 1;
    }

    public boolean OooO0oo() {
        return this.OooOo0O.OooOOo0();
    }

    public void OooOO0(@InterfaceC1485da OooO0O0 oooO0O0) {
        this.OooOo0o.remove(oooO0O0);
    }

    public final void OooOO0O() {
        if (OooO0o0()) {
            Ny.OooOo0(this, this.OooOoOO, null, null, null);
        } else if (OooO0Oo()) {
            Ny.OooOo0(this, null, null, this.OooOoOO, null);
        } else if (OooO0o()) {
            Ny.OooOo0(this, null, this.OooOoOO, null, null);
        }
    }

    public final void OooOO0o(boolean z) {
        Drawable drawable = this.OooOoOO;
        if (drawable != null) {
            Drawable drawableMutate = C3603oOOOOoO.OooOOo(drawable).mutate();
            this.OooOoOO = drawableMutate;
            C3603oOOOOoO.OooOOOO(drawableMutate, this.OooOoO);
            PorterDuff.Mode mode = this.OooOoO0;
            if (mode != null) {
                C3603oOOOOoO.OooOOOo(this.OooOoOO, mode);
            }
            int intrinsicWidth = this.OooOoo;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.OooOoOO.getIntrinsicWidth();
            }
            int intrinsicHeight = this.OooOoo;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.OooOoOO.getIntrinsicHeight();
            }
            Drawable drawable2 = this.OooOoOO;
            int i = this.OooOooO;
            int i2 = this.OooOooo;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.OooOoOO.setVisible(true, z);
        }
        if (z) {
            OooOO0O();
            return;
        }
        Drawable[] drawableArrOooO0oo = Ny.OooO0oo(this);
        Drawable drawable3 = drawableArrOooO0oo[0];
        Drawable drawable4 = drawableArrOooO0oo[1];
        Drawable drawable5 = drawableArrOooO0oo[2];
        if ((!OooO0o0() || drawable3 == this.OooOoOO) && ((!OooO0Oo() || drawable5 == this.OooOoOO) && (!OooO0o() || drawable4 == this.OooOoOO))) {
            return;
        }
        OooOO0O();
    }

    public final void OooOOO0(int i, int i2) {
        if (this.OooOoOO == null || getLayout() == null) {
            return;
        }
        if (!OooO0o0() && !OooO0Oo()) {
            if (OooO0o()) {
                this.OooOooO = 0;
                if (this.Oooo0 == 16) {
                    this.OooOooo = 0;
                    OooOO0o(false);
                    return;
                }
                int intrinsicHeight = this.OooOoo;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.OooOoOO.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.Oooo000) - getPaddingBottom()) / 2);
                if (this.OooOooo != iMax) {
                    this.OooOooo = iMax;
                    OooOO0o(false);
                }
                return;
            }
            return;
        }
        this.OooOooo = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i3 = this.Oooo0;
        if (i3 == 1 || i3 == 3 || ((i3 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i3 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.OooOooO = 0;
            OooOO0o(false);
            return;
        }
        int intrinsicWidth = this.OooOoo;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.OooOoOO.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - C1864jG.o00O0O(this)) - intrinsicWidth) - this.Oooo000) - C1864jG.o00Oo0(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (OooO0oO() != (this.Oooo0 == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.OooOooO != textLayoutWidth) {
            this.OooOooO = textLayoutWidth;
            OooOO0o(false);
        }
    }

    @InterfaceC1485da
    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.OooOoo0)) {
            return (OooO0OO() ? CompoundButton.class : Button.class).getName();
        }
        return this.OooOoo0;
    }

    @Override // android.view.View
    @InterfaceC0711Ka
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @InterfaceC0711Ka
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @InterfaceC5553yi
    public int getCornerRadius() {
        if (OooO()) {
            return this.OooOo0O.OooO0O0();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.OooOoOO;
    }

    public int getIconGravity() {
        return this.Oooo0;
    }

    @InterfaceC5553yi
    public int getIconPadding() {
        return this.Oooo000;
    }

    @InterfaceC5553yi
    public int getIconSize() {
        return this.OooOoo;
    }

    public ColorStateList getIconTint() {
        return this.OooOoO;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.OooOoO0;
    }

    @InterfaceC3525oOO0oO00
    public int getInsetBottom() {
        return this.OooOo0O.OooO0OO();
    }

    @InterfaceC3525oOO0oO00
    public int getInsetTop() {
        return this.OooOo0O.OooO0Oo();
    }

    @InterfaceC0711Ka
    public ColorStateList getRippleColor() {
        if (OooO()) {
            return this.OooOo0O.OooO0oo();
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        if (OooO()) {
            return this.OooOo0O.OooO();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (OooO()) {
            return this.OooOo0O.OooOO0();
        }
        return null;
    }

    @InterfaceC5553yi
    public int getStrokeWidth() {
        if (OooO()) {
            return this.OooOo0O.OooOO0O();
        }
        return 0;
    }

    @Override // com.ninja.engine.C2431o00Oo000, com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC0711Ka
    public ColorStateList getSupportBackgroundTintList() {
        return OooO() ? this.OooOo0O.OooOO0o() : super.getSupportBackgroundTintList();
    }

    @Override // com.ninja.engine.C2431o00Oo000, com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return OooO() ? this.OooOo0O.OooOOO0() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.Oooo00O;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (OooO()) {
            C1952k5.OooO0o(this, this.OooOo0O.OooO0o());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (OooO0OO()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Oooo0O0);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Oooo0OO);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // com.ninja.engine.C2431o00Oo000, android.view.View
    public void onInitializeAccessibilityEvent(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // com.ninja.engine.C2431o00Oo000, android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(OooO0OO());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // com.ninja.engine.C2431o00Oo000, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C5326v1 c5326v1;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT == 21 && (c5326v1 = this.OooOo0O) != null) {
            c5326v1.Oooo0O0(i4 - i2, i3 - i);
        }
        OooOOO0(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(@InterfaceC0711Ka Parcelable parcelable) {
        if (!(parcelable instanceof C0376OooO0Oo)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0376OooO0Oo c0376OooO0Oo = (C0376OooO0Oo) parcelable;
        super.onRestoreInstanceState(c0376OooO0Oo.OooO00o());
        setChecked(c0376OooO0Oo.OooOo0);
    }

    @Override // android.widget.TextView, android.view.View
    @InterfaceC1485da
    public Parcelable onSaveInstanceState() {
        C0376OooO0Oo c0376OooO0Oo = new C0376OooO0Oo(super.onSaveInstanceState());
        c0376OooO0Oo.OooOo0 = this.Oooo00O;
        return c0376OooO0Oo;
    }

    @Override // com.ninja.engine.C2431o00Oo000, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        OooOOO0(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.OooOo0O.OooOOo0()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.OooOoOO != null) {
            if (this.OooOoOO.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(@InterfaceC0711Ka String str) {
        this.OooOoo0 = str;
    }

    @Override // android.view.View
    public void setBackground(@InterfaceC1485da Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@InterfaceC3158oO0000O int i) {
        if (OooO()) {
            this.OooOo0O.OooOOoo(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // com.ninja.engine.C2431o00Oo000, android.view.View
    public void setBackgroundDrawable(@InterfaceC1485da Drawable drawable) {
        if (OooO()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            this.OooOo0O.OooOo00();
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // com.ninja.engine.C2431o00Oo000, android.view.View
    public void setBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        setBackgroundDrawable(i != 0 ? C2503o00o0o0O.OooO0O0(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (OooO()) {
            this.OooOo0O.OooOo0(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (OooO0OO() && isEnabled() && this.Oooo00O != z) {
            this.Oooo00O = z;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).OooOOOo(this, this.Oooo00O);
            }
            if (this.Oooo00o) {
                return;
            }
            this.Oooo00o = true;
            Iterator<OooO0O0> it = this.OooOo0o.iterator();
            while (it.hasNext()) {
                it.next().OooO00o(this, this.Oooo00O);
            }
            this.Oooo00o = false;
        }
    }

    public void setCornerRadius(@InterfaceC5553yi int i) {
        if (OooO()) {
            this.OooOo0O.OooOo0O(i);
        }
    }

    public void setCornerRadiusResource(@InterfaceC3522oOO0o0oo int i) {
        if (OooO()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public void setElevation(float f) {
        super.setElevation(f);
        if (OooO()) {
            this.OooOo0O.OooO0o().o00Ooo(f);
        }
    }

    public void setIcon(@InterfaceC0711Ka Drawable drawable) {
        if (this.OooOoOO != drawable) {
            this.OooOoOO = drawable;
            OooOO0o(true);
            OooOOO0(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.Oooo0 != i) {
            this.Oooo0 = i;
            OooOOO0(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@InterfaceC5553yi int i) {
        if (this.Oooo000 != i) {
            this.Oooo000 = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(@InterfaceC3612oOOOo00 int i) {
        setIcon(i != 0 ? C2503o00o0o0O.OooO0O0(getContext(), i) : null);
    }

    public void setIconSize(@InterfaceC5553yi int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.OooOoo != i) {
            this.OooOoo = i;
            OooOO0o(true);
        }
    }

    public void setIconTint(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOoO != colorStateList) {
            this.OooOoO = colorStateList;
            OooOO0o(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.OooOoO0 != mode) {
            this.OooOoO0 = mode;
            OooOO0o(false);
        }
    }

    public void setIconTintResource(@InterfaceC4555ooOOOOoo int i) {
        setIconTint(C2503o00o0o0O.OooO00o(getContext(), i));
    }

    public void setInsetBottom(@InterfaceC3525oOO0oO00 int i) {
        this.OooOo0O.OooOo0o(i);
    }

    public void setInsetTop(@InterfaceC3525oOO0oO00 int i) {
        this.OooOo0O.OooOo(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(@InterfaceC0711Ka OooO0OO oooO0OO) {
        this.OooOo = oooO0OO;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        OooO0OO oooO0OO = this.OooOo;
        if (oooO0OO != null) {
            oooO0OO.OooO00o(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (OooO()) {
            this.OooOo0O.OooOoO0(colorStateList);
        }
    }

    public void setRippleColorResource(@InterfaceC4555ooOOOOoo int i) {
        if (OooO()) {
            setRippleColor(C2503o00o0o0O.OooO00o(getContext(), i));
        }
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        if (!OooO()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.OooOo0O.OooOoO(c0668Iq);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (OooO()) {
            this.OooOo0O.OooOoOO(z);
        }
    }

    public void setStrokeColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (OooO()) {
            this.OooOo0O.OooOoo0(colorStateList);
        }
    }

    public void setStrokeColorResource(@InterfaceC4555ooOOOOoo int i) {
        if (OooO()) {
            setStrokeColor(C2503o00o0o0O.OooO00o(getContext(), i));
        }
    }

    public void setStrokeWidth(@InterfaceC5553yi int i) {
        if (OooO()) {
            this.OooOo0O.OooOoo(i);
        }
    }

    public void setStrokeWidthResource(@InterfaceC3522oOO0o0oo int i) {
        if (OooO()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // com.ninja.engine.C2431o00Oo000, com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (OooO()) {
            this.OooOo0O.OooOooO(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // com.ninja.engine.C2431o00Oo000, com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setSupportBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        if (OooO()) {
            this.OooOo0O.OooOooo(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    @InterfaceC1300am(17)
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        OooOOO0(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.OooOo0O.Oooo000(z);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.Oooo00O);
    }

    public MaterialButton(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o00oOo);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = OoooO0O;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOo0o = new LinkedHashSet<>();
        this.Oooo00O = false;
        this.Oooo00o = false;
        Context context2 = getContext();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oOO0OO0o, i, i2, new int[0]);
        this.Oooo000 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOO0OoO0, 0);
        this.OooOoO0 = C5013qH.OooOo0(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oOO0o0OO, -1), PorterDuff.Mode.SRC_IN);
        this.OooOoO = C1795i5.OooO00o(getContext(), typedArrayOooOO0O, C1293ak.OooOOOO.oOO0o0O);
        this.OooOoOO = C1795i5.OooO0o0(getContext(), typedArrayOooOO0O, C1293ak.OooOOOO.oOO0Oo0o);
        this.Oooo0 = typedArrayOooOO0O.getInteger(C1293ak.OooOOOO.oOO0Oo, 1);
        this.OooOoo = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOO0o0O0, 0);
        C5326v1 c5326v1 = new C5326v1(this, C0668Iq.OooO0o0(context2, attributeSet, i, i2).OooOOO0());
        this.OooOo0O = c5326v1;
        c5326v1.OooOOo(typedArrayOooOO0O);
        typedArrayOooOO0O.recycle();
        setCompoundDrawablePadding(this.Oooo000);
        OooOO0o(this.OooOoOO != null);
    }
}
