package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: renamed from: com.ninja.engine.o00Oo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2431o00Oo000 extends Button implements Tz, InterfaceC2621o0O00oO0, Wz, InterfaceC3735oOOoo0O {
    public final C3988oOooo0o OooOOoo;

    @InterfaceC1485da
    public C2483o00o00O0 OooOo0;
    public final C2509o00o0oo OooOo00;

    public C2431o00Oo000(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC1485da
    private C2483o00o00O0 getEmojiTextViewHelper() {
        if (this.OooOo0 == null) {
            this.OooOo0 = new C2483o00o00O0(this);
        }
        return this.OooOo0;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0O0();
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooO0O0();
        }
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMaxTextSize() {
        if (C5076rH.OooO0Oo) {
            return super.getAutoSizeMaxTextSize();
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            return c2509o00o0oo.OooO0o0();
        }
        return -1;
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMinTextSize() {
        if (C5076rH.OooO0Oo) {
            return super.getAutoSizeMinTextSize();
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            return c2509o00o0oo.OooO0o();
        }
        return -1;
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeStepGranularity() {
        if (C5076rH.OooO0Oo) {
            return super.getAutoSizeStepGranularity();
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            return c2509o00o0oo.OooO0oO();
        }
        return -1;
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int[] getAutoSizeTextAvailableSizes() {
        if (C5076rH.OooO0Oo) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        return c2509o00o0oo != null ? c2509o00o0oo.OooO0oo() : new int[0];
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C5076rH.OooO0Oo) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            return c2509o00o0oo.OooO();
        }
        return 0;
    }

    @Override // android.widget.TextView
    @InterfaceC0711Ka
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return Ny.Oooo000(super.getCustomSelectionActionModeCallback());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportBackgroundTintList() {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0OO();
        }
        return null;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0Oo();
        }
        return null;
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.OooOo00.OooOO0();
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.OooOo00.OooOO0O();
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().OooO0O0();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOO(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo == null || C5076rH.OooO0Oo || !c2509o00o0oo.OooOO0o()) {
            return;
        }
        this.OooOo00.OooO0OO();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().OooO0Oo(z);
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (C5076rH.OooO0Oo) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOo00(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithPresetSizes(@InterfaceC1485da int[] iArr, int i) throws IllegalArgumentException {
        if (C5076rH.OooO0Oo) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOo0(iArr, i);
        }
    }

    @Override // android.widget.TextView, com.ninja.engine.InterfaceC2621o0O00oO0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (C5076rH.OooO0Oo) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOo0O(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@InterfaceC0711Ka Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0o(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        super.setBackgroundResource(i);
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0oO(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@InterfaceC0711Ka ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(Ny.Oooo00O(this, callback));
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().OooO0o0(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@InterfaceC1485da InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().OooO00o(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOoo(z);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO(colorStateList);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooOO0(mode);
        }
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo00.OooOo0o(colorStateList);
        this.OooOo00.OooO0O0();
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOo00.OooOo(mode);
        this.OooOo00.OooO0O0();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOo0(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (C5076rH.OooO0Oo) {
            super.setTextSize(i, f);
            return;
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOoOO(i, f);
        }
    }

    public C2431o00Oo000(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o00Ooo);
    }

    public C2431o00Oo000(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(Pz.OooO0O0(context), attributeSet, i);
        Ty.OooO00o(this, getContext());
        C3988oOooo0o c3988oOooo0o = new C3988oOooo0o(this);
        this.OooOOoo = c3988oOooo0o;
        c3988oOooo0o.OooO0o0(attributeSet, i);
        C2509o00o0oo c2509o00o0oo = new C2509o00o0oo(this);
        this.OooOo00 = c2509o00o0oo;
        c2509o00o0oo.OooOOO0(attributeSet, i);
        c2509o00o0oo.OooO0O0();
        getEmojiTextViewHelper().OooO0OO(attributeSet, i);
    }
}
