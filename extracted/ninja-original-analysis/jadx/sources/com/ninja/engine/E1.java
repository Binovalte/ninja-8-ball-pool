package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public class E1 extends C2435o00Oo0Oo {
    public static final int OoooO = 2;
    public static final int OoooO0 = 0;
    public static final int OoooO0O = 1;
    public static final int[][] OoooOOO;

    @SuppressLint({"DiscouragedApi"})
    public static final int OoooOOo;
    public static final int[] o000oOoO;

    @InterfaceC1485da
    public final LinkedHashSet<OooO0OO> OooOo;

    @InterfaceC1485da
    public final LinkedHashSet<InterfaceC0533OooO0Oo> OooOo0o;
    public boolean OooOoO;

    @InterfaceC0711Ka
    public ColorStateList OooOoO0;
    public boolean OooOoOO;

    @InterfaceC0711Ka
    public CharSequence OooOoo;
    public boolean OooOoo0;

    @InterfaceC0711Ka
    public Drawable OooOooO;

    @InterfaceC0711Ka
    public Drawable OooOooo;
    public final InterfaceC2679o0O0ooO.OooO00o Oooo;

    @InterfaceC1485da
    public PorterDuff.Mode Oooo0;
    public boolean Oooo000;

    @InterfaceC0711Ka
    public ColorStateList Oooo00O;

    @InterfaceC0711Ka
    public ColorStateList Oooo00o;
    public int Oooo0O0;
    public int[] Oooo0OO;

    @InterfaceC0711Ka
    public CharSequence Oooo0o;
    public boolean Oooo0o0;

    @InterfaceC0711Ka
    public CompoundButton.OnCheckedChangeListener Oooo0oO;

    @InterfaceC0711Ka
    public final C2393o00O0o0o Oooo0oo;
    public static final int OoooO00 = C1293ak.OooOOO.oO0Ooo0;
    public static final int[] OoooOO0 = {C1293ak.OooO0OO.oO00o0O};

    public class OooO00o extends InterfaceC2679o0O0ooO.OooO00o {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC2679o0O0ooO.OooO00o
        public void OooO0O0(Drawable drawable) {
            super.OooO0O0(drawable);
            ColorStateList colorStateList = E1.this.Oooo00O;
            if (colorStateList != null) {
                C3603oOOOOoO.OooOOOO(drawable, colorStateList);
            }
        }

        @Override // com.ninja.engine.InterfaceC2679o0O0ooO.OooO00o
        public void OooO0OO(Drawable drawable) {
            super.OooO0OO(drawable);
            E1 e1 = E1.this;
            ColorStateList colorStateList = e1.Oooo00O;
            if (colorStateList != null) {
                C3603oOOOOoO.OooOOO(drawable, colorStateList.getColorForState(e1.Oooo0OO, E1.this.Oooo00O.getDefaultColor()));
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    public interface OooO0OO {
        void OooO00o(@InterfaceC1485da E1 e1, int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.E1$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0533OooO0Oo {
        void OooO00o(@InterfaceC1485da E1 e1, boolean z);
    }

    /* JADX INFO: renamed from: com.ninja.engine.E1$OooO0o0, reason: case insensitive filesystem */
    public static class C0534OooO0o0 extends View.BaseSavedState {

        @InterfaceC1485da
        public static final Parcelable.Creator<C0534OooO0o0> CREATOR = new OooO00o();
        public int OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.E1$OooO0o0$OooO00o */
        public class OooO00o implements Parcelable.Creator<C0534OooO0o0> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0534OooO0o0 createFromParcel(Parcel parcel) {
                return new C0534OooO0o0(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0534OooO0o0[] newArray(int i) {
                return new C0534OooO0o0[i];
            }
        }

        public C0534OooO0o0(Parcel parcel) {
            super(parcel);
            this.OooOOoo = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }

        @InterfaceC1485da
        public final String OooO00o() {
            int i = this.OooOOoo;
            if (i != 1) {
                return i != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        @InterfaceC1485da
        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + OooO00o() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.OooOOoo));
        }

        public /* synthetic */ C0534OooO0o0(Parcel parcel, OooO00o oooO00o) {
            this(parcel);
        }

        public C0534OooO0o0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    static {
        int i = C1293ak.OooO0OO.oO00o0O0;
        o000oOoO = new int[]{i};
        OoooOOO = new int[][]{new int[]{android.R.attr.state_enabled, i}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
        OoooOOo = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", C0524Dm.OooO0OO);
    }

    public E1(Context context) {
        this(context, null);
    }

    @InterfaceC1485da
    private String getButtonStateDescription() {
        Resources resources;
        int i;
        int i2 = this.Oooo0O0;
        if (i2 == 1) {
            resources = getResources();
            i = C1293ak.OooOOO0.o0000O;
        } else if (i2 == 0) {
            resources = getResources();
            i = C1293ak.OooOOO0.o0000OO;
        } else {
            resources = getResources();
            i = C1293ak.OooOOO0.o0000OO0;
        }
        return resources.getString(i);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.OooOoO0 == null) {
            int[][] iArr = OoooOOO;
            int[] iArr2 = new int[iArr.length];
            int iOooO0Oo = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OO0O);
            int iOooO0Oo2 = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OO0o);
            int iOooO0Oo3 = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OoOO);
            int iOooO0Oo4 = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OOOoO);
            iArr2[0] = H1.OooOo00(iOooO0Oo3, iOooO0Oo2, 1.0f);
            iArr2[1] = H1.OooOo00(iOooO0Oo3, iOooO0Oo, 1.0f);
            iArr2[2] = H1.OooOo00(iOooO0Oo3, iOooO0Oo4, 0.54f);
            iArr2[3] = H1.OooOo00(iOooO0Oo3, iOooO0Oo4, 0.38f);
            iArr2[4] = H1.OooOo00(iOooO0Oo3, iOooO0Oo4, 0.38f);
            this.OooOoO0 = new ColorStateList(iArr, iArr2);
        }
        return this.OooOoO0;
    }

    @InterfaceC0711Ka
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.Oooo00O;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public boolean OooO() {
        return this.OooOoOO;
    }

    public void OooO0Oo(@InterfaceC1485da OooO0OO oooO0OO) {
        this.OooOo.add(oooO0OO);
    }

    public void OooO0o() {
        this.OooOo.clear();
    }

    public void OooO0o0(@InterfaceC1485da InterfaceC0533OooO0Oo interfaceC0533OooO0Oo) {
        this.OooOo0o.add(interfaceC0533OooO0Oo);
    }

    public void OooO0oO() {
        this.OooOo0o.clear();
    }

    public final boolean OooO0oo(Sz sz) {
        return sz.OooOo0(C1293ak.OooOOOO.oOOO0OoO, 0) == OoooOOo && sz.OooOo0(C1293ak.OooOOOO.oOOO0Ooo, 0) == 0;
    }

    public boolean OooOO0() {
        return this.OooOoo0;
    }

    public boolean OooOO0O() {
        return this.OooOoO;
    }

    public final /* synthetic */ void OooOO0o() {
        this.OooOooo.jumpToCurrentState();
    }

    public void OooOOO(@InterfaceC1485da OooO0OO oooO0OO) {
        this.OooOo.remove(oooO0OO);
    }

    public final void OooOOO0() {
        this.OooOooO = C3630oOOOoOOo.OooO0Oo(this.OooOooO, this.Oooo00O, C3220oO00o000.OooO0OO(this));
        this.OooOooo = C3630oOOOoOOo.OooO0Oo(this.OooOooo, this.Oooo00o, this.Oooo0);
        OooOOo0();
        OooOOo();
        super.setButtonDrawable(C3630oOOOoOOo.OooO00o(this.OooOooO, this.OooOooo));
        refreshDrawableState();
    }

    public void OooOOOO(@InterfaceC1485da InterfaceC0533OooO0Oo interfaceC0533OooO0Oo) {
        this.OooOo0o.remove(interfaceC0533OooO0Oo);
    }

    public final void OooOOOo() {
        if (Build.VERSION.SDK_INT < 30 || this.Oooo0o != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    public final void OooOOo() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.OooOooO;
        if (drawable != null && (colorStateList2 = this.Oooo00O) != null) {
            C3603oOOOOoO.OooOOOO(drawable, colorStateList2);
        }
        Drawable drawable2 = this.OooOooo;
        if (drawable2 == null || (colorStateList = this.Oooo00o) == null) {
            return;
        }
        C3603oOOOOoO.OooOOOO(drawable2, colorStateList);
    }

    public final void OooOOo0() {
        C2393o00O0o0o c2393o00O0o0o;
        if (this.Oooo000) {
            C2393o00O0o0o c2393o00O0o0o2 = this.Oooo0oo;
            if (c2393o00O0o0o2 != null) {
                c2393o00O0o0o2.OooO0O0(this.Oooo);
                this.Oooo0oo.OooO0Oo(this.Oooo);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.OooOooO;
                if (!(drawable instanceof AnimatedStateListDrawable) || (c2393o00O0o0o = this.Oooo0oo) == null) {
                    return;
                }
                ((AnimatedStateListDrawable) drawable).addTransition(C1293ak.C1297OooO0oo.o00000, C1293ak.C1297OooO0oo.o0O000o0, c2393o00O0o0o, false);
                ((AnimatedStateListDrawable) this.OooOooO).addTransition(C1293ak.C1297OooO0oo.o000o0oo, C1293ak.C1297OooO0oo.o0O000o0, this.Oooo0oo, false);
            }
        }
    }

    @Override // android.widget.CompoundButton
    @InterfaceC0711Ka
    public Drawable getButtonDrawable() {
        return this.OooOooO;
    }

    @InterfaceC0711Ka
    public Drawable getButtonIconDrawable() {
        return this.OooOooo;
    }

    @InterfaceC0711Ka
    public ColorStateList getButtonIconTintList() {
        return this.Oooo00o;
    }

    @InterfaceC1485da
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.Oooo0;
    }

    @Override // android.widget.CompoundButton
    @InterfaceC0711Ka
    public ColorStateList getButtonTintList() {
        return this.Oooo00O;
    }

    public int getCheckedState() {
        return this.Oooo0O0;
    }

    @InterfaceC0711Ka
    public CharSequence getErrorAccessibilityLabel() {
        return this.OooOoo;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.Oooo0O0 == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.OooOoO && this.Oooo00O == null && this.Oooo00o == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, OoooOO0);
        }
        if (OooOO0()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o000oOoO);
        }
        this.Oooo0OO = C3630oOOOoOOo.OooO0o(iArrOnCreateDrawableState);
        OooOOoo();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawableOooO00o;
        if (!this.OooOoOO || !TextUtils.isEmpty(getText()) || (drawableOooO00o = C3220oO00o000.OooO00o(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableOooO00o.getIntrinsicWidth()) / 2) * (C5013qH.OooOOoo(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableOooO00o.getBounds();
            C3603oOOOOoO.OooOO0o(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC0711Ka AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && OooOO0()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.OooOoo));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(@InterfaceC0711Ka Parcelable parcelable) {
        if (!(parcelable instanceof C0534OooO0o0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0534OooO0o0 c0534OooO0o0 = (C0534OooO0o0) parcelable;
        super.onRestoreInstanceState(c0534OooO0o0.getSuperState());
        setCheckedState(c0534OooO0o0.OooOOoo);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    @InterfaceC0711Ka
    public Parcelable onSaveInstanceState() {
        C0534OooO0o0 c0534OooO0o0 = new C0534OooO0o0(super.onSaveInstanceState());
        c0534OooO0o0.OooOOoo = getCheckedState();
        return c0534OooO0o0;
    }

    @Override // com.ninja.engine.C2435o00Oo0Oo, android.widget.CompoundButton
    public void setButtonDrawable(@InterfaceC3612oOOOo00 int i) {
        setButtonDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setButtonIconDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.OooOooo = drawable;
        OooOOO0();
    }

    public void setButtonIconDrawableResource(@InterfaceC3612oOOOo00 int i) {
        setButtonIconDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setButtonIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.Oooo00o == colorStateList) {
            return;
        }
        this.Oooo00o = colorStateList;
        OooOOO0();
    }

    public void setButtonIconTintMode(@InterfaceC1485da PorterDuff.Mode mode) {
        if (this.Oooo0 == mode) {
            return;
        }
        this.Oooo0 = mode;
        OooOOO0();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.Oooo00O == colorStateList) {
            return;
        }
        this.Oooo00O = colorStateList;
        OooOOO0();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        OooOOO0();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.OooOoOO = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        AutofillManager autofillManagerOooO00o;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.Oooo0O0 != i) {
            this.Oooo0O0 = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            OooOOOo();
            if (this.Oooo0o0) {
                return;
            }
            this.Oooo0o0 = true;
            LinkedHashSet<OooO0OO> linkedHashSet = this.OooOo;
            if (linkedHashSet != null) {
                Iterator<OooO0OO> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().OooO00o(this, this.Oooo0O0);
                }
            }
            if (this.Oooo0O0 != 2 && (onCheckedChangeListener = this.Oooo0oO) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerOooO00o = B1.OooO00o(getContext().getSystemService(A1.OooO00o()))) != null) {
                autofillManagerOooO00o.notifyValueChanged(this);
            }
            this.Oooo0o0 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        OooOOoo();
    }

    public void setErrorAccessibilityLabel(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOoo = charSequence;
    }

    public void setErrorAccessibilityLabelResource(@InterfaceC1513dw int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.OooOoo0 == z) {
            return;
        }
        this.OooOoo0 = z;
        refreshDrawableState();
        Iterator<InterfaceC0533OooO0Oo> it = this.OooOo0o.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(this, this.OooOoo0);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@InterfaceC0711Ka CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.Oooo0oO = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    @InterfaceC1300am(30)
    public void setStateDescription(@InterfaceC0711Ka CharSequence charSequence) {
        this.Oooo0o = charSequence;
        if (charSequence == null) {
            OooOOOo();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.OooOoO = z;
        C3220oO00o000.OooO0Oo(this, z ? getMaterialThemeColorsTintList() : null);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    public E1(Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o000o0oO);
    }

    @Override // com.ninja.engine.C2435o00Oo0Oo, android.widget.CompoundButton
    public void setButtonDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.OooOooO = drawable;
        this.Oooo000 = false;
        OooOOO0();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public E1(Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = OoooO00;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOo0o = new LinkedHashSet<>();
        this.OooOo = new LinkedHashSet<>();
        this.Oooo0oo = C2393o00O0o0o.OooO0o0(getContext(), C1293ak.C1296OooO0oO.o000OO0o);
        this.Oooo = new OooO00o();
        Context context2 = getContext();
        this.OooOooO = C3220oO00o000.OooO00o(this);
        this.Oooo00O = getSuperButtonTintList();
        setSupportButtonTintList(null);
        Sz szOooOO0o = Ry.OooOO0o(context2, attributeSet, C1293ak.OooOOOO.oOOO0Oo, i, i2, new int[0]);
        this.OooOooo = szOooOO0o.OooO0oo(C1293ak.OooOOOO.oOOO0o0);
        if (this.OooOooO != null && Ry.OooO0oo(context2) && OooO0oo(szOooOO0o)) {
            super.setButtonDrawable((Drawable) null);
            this.OooOooO = C2503o00o0o0O.OooO0O0(context2, C1293ak.C1296OooO0oO.o0OoO0o);
            this.Oooo000 = true;
            if (this.OooOooo == null) {
                this.OooOooo = C2503o00o0o0O.OooO0O0(context2, C1293ak.C1296OooO0oO.o000OOO);
            }
        }
        this.Oooo00o = C1795i5.OooO0O0(context2, szOooOO0o, C1293ak.OooOOOO.oOOO0o0O);
        this.Oooo0 = C5013qH.OooOo0(szOooOO0o.OooOOOO(C1293ak.OooOOOO.oOOO0o0o, -1), PorterDuff.Mode.SRC_IN);
        this.OooOoO = szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOO0ooO, false);
        this.OooOoOO = szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOO0o, true);
        this.OooOoo0 = szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOO0ooo, false);
        this.OooOoo = szOooOO0o.OooOo(C1293ak.OooOOOO.oOOO0oO);
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOO0oO0)) {
            setCheckedState(szOooOO0o.OooOOOO(C1293ak.OooOOOO.oOOO0oO0, 0));
        }
        szOooOO0o.Oooo0();
        OooOOO0();
    }

    public final void OooOOoo() {
    }
}
