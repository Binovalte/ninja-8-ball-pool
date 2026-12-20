package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;

/* JADX INFO: renamed from: com.ninja.engine.o00Oo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2435o00Oo0Oo extends CheckBox implements Vz, Tz, InterfaceC3735oOOoo0O, Wz {
    public final C2428o00Oo OooOOoo;
    public final C2509o00o0oo OooOo0;
    public final C3988oOooo0o OooOo00;
    public C2483o00o00O0 OooOo0O;

    public C2435o00Oo0Oo(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC1485da
    private C2483o00o00O0 getEmojiTextViewHelper() {
        if (this.OooOo0O == null) {
            this.OooOo0O = new C2483o00o00O0(this);
        }
        return this.OooOo0O;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3988oOooo0o c3988oOooo0o = this.OooOo00;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0O0();
        }
        C2509o00o0oo c2509o00o0oo = this.OooOo0;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooO0O0();
        }
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportBackgroundTintList() {
        C3988oOooo0o c3988oOooo0o = this.OooOo00;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0OO();
        }
        return null;
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3988oOooo0o c3988oOooo0o = this.OooOo00;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0Oo();
        }
        return null;
    }

    @Override // com.ninja.engine.Vz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportButtonTintList() {
        C2428o00Oo c2428o00Oo = this.OooOOoo;
        if (c2428o00Oo != null) {
            return c2428o00Oo.OooO0O0();
        }
        return null;
    }

    @Override // com.ninja.engine.Vz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportButtonTintMode() {
        C2428o00Oo c2428o00Oo = this.OooOOoo;
        if (c2428o00Oo != null) {
            return c2428o00Oo.OooO0OO();
        }
        return null;
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.OooOo0.OooOO0();
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.OooOo0.OooOO0O();
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().OooO0O0();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().OooO0Oo(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@InterfaceC0711Ka Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3988oOooo0o c3988oOooo0o = this.OooOo00;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0o(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        super.setBackgroundResource(i);
        C3988oOooo0o c3988oOooo0o = this.OooOo00;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0oO(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(@InterfaceC3612oOOOo00 int i) {
        setButtonDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C2509o00o0oo c2509o00o0oo = this.OooOo0;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C2509o00o0oo c2509o00o0oo = this.OooOo0;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().OooO0o0(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@InterfaceC1485da InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().OooO00o(inputFilterArr));
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C3988oOooo0o c3988oOooo0o = this.OooOo00;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO(colorStateList);
        }
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C3988oOooo0o c3988oOooo0o = this.OooOo00;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooOO0(mode);
        }
    }

    @Override // com.ninja.engine.Vz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportButtonTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C2428o00Oo c2428o00Oo = this.OooOOoo;
        if (c2428o00Oo != null) {
            c2428o00Oo.OooO0o(colorStateList);
        }
    }

    @Override // com.ninja.engine.Vz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportButtonTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C2428o00Oo c2428o00Oo = this.OooOOoo;
        if (c2428o00Oo != null) {
            c2428o00Oo.OooO0oO(mode);
        }
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo0.OooOo0o(colorStateList);
        this.OooOo0.OooO0O0();
    }

    @Override // com.ninja.engine.Wz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOo0.OooOo(mode);
        this.OooOo0.OooO0O0();
    }

    public C2435o00Oo0Oo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o0ooOOo);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C2428o00Oo c2428o00Oo = this.OooOOoo;
        if (c2428o00Oo != null) {
            c2428o00Oo.OooO0o0();
        }
    }

    public C2435o00Oo0Oo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(Pz.OooO0O0(context), attributeSet, i);
        Ty.OooO00o(this, getContext());
        C2428o00Oo c2428o00Oo = new C2428o00Oo(this);
        this.OooOOoo = c2428o00Oo;
        c2428o00Oo.OooO0Oo(attributeSet, i);
        C3988oOooo0o c3988oOooo0o = new C3988oOooo0o(this);
        this.OooOo00 = c3988oOooo0o;
        c3988oOooo0o.OooO0o0(attributeSet, i);
        C2509o00o0oo c2509o00o0oo = new C2509o00o0oo(this);
        this.OooOo0 = c2509o00o0oo;
        c2509o00o0oo.OooOOO0(attributeSet, i);
        getEmojiTextViewHelper().OooO0OO(attributeSet, i);
    }
}
