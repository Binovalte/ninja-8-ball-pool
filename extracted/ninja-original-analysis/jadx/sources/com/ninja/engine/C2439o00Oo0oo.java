package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* JADX INFO: renamed from: com.ninja.engine.o00Oo0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2439o00Oo0oo extends CheckedTextView implements Uz, Tz, InterfaceC3735oOOoo0O, Wz {
    public final C2957o0oOO OooOOoo;
    public final C2509o00o0oo OooOo0;
    public final C3988oOooo0o OooOo00;

    @InterfaceC1485da
    public C2483o00o00O0 OooOo0O;

    public C2439o00Oo0oo(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC1485da
    private C2483o00o00O0 getEmojiTextViewHelper() {
        if (this.OooOo0O == null) {
            this.OooOo0O = new C2483o00o00O0(this);
        }
        return this.OooOo0O;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C2509o00o0oo c2509o00o0oo = this.OooOo0;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooO0O0();
        }
        C3988oOooo0o c3988oOooo0o = this.OooOo00;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0O0();
        }
        C2957o0oOO c2957o0oOO = this.OooOOoo;
        if (c2957o0oOO != null) {
            c2957o0oOO.OooO00o();
        }
    }

    @Override // android.widget.TextView
    @InterfaceC0711Ka
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return Ny.Oooo000(super.getCustomSelectionActionModeCallback());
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

    @Override // com.ninja.engine.Uz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportCheckMarkTintList() {
        C2957o0oOO c2957o0oOO = this.OooOOoo;
        if (c2957o0oOO != null) {
            return c2957o0oOO.OooO0O0();
        }
        return null;
    }

    @Override // com.ninja.engine.Uz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C2957o0oOO c2957o0oOO = this.OooOOoo;
        if (c2957o0oOO != null) {
            return c2957o0oOO.OooO0OO();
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

    @Override // android.widget.TextView, android.view.View
    @InterfaceC0711Ka
    public InputConnection onCreateInputConnection(@InterfaceC1485da EditorInfo editorInfo) {
        return C2484o00o00Oo.OooO00o(super.onCreateInputConnection(editorInfo), editorInfo, this);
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@InterfaceC3612oOOOo00 int i) {
        setCheckMarkDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@InterfaceC0711Ka ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(Ny.Oooo00O(this, callback));
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().OooO0o0(z);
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

    @Override // com.ninja.engine.Uz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportCheckMarkTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C2957o0oOO c2957o0oOO = this.OooOOoo;
        if (c2957o0oOO != null) {
            c2957o0oOO.OooO0o(colorStateList);
        }
    }

    @Override // com.ninja.engine.Uz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportCheckMarkTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C2957o0oOO c2957o0oOO = this.OooOOoo;
        if (c2957o0oOO != null) {
            c2957o0oOO.OooO0oO(mode);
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

    @Override // android.widget.TextView
    public void setTextAppearance(@InterfaceC1485da Context context, int i) {
        super.setTextAppearance(context, i);
        C2509o00o0oo c2509o00o0oo = this.OooOo0;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOo0(context, i);
        }
    }

    public C2439o00Oo0oo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o0ooOoO);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@InterfaceC0711Ka Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C2957o0oOO c2957o0oOO = this.OooOOoo;
        if (c2957o0oOO != null) {
            c2957o0oOO.OooO0o0();
        }
    }

    public C2439o00Oo0oo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(Pz.OooO0O0(context), attributeSet, i);
        Ty.OooO00o(this, getContext());
        C2509o00o0oo c2509o00o0oo = new C2509o00o0oo(this);
        this.OooOo0 = c2509o00o0oo;
        c2509o00o0oo.OooOOO0(attributeSet, i);
        c2509o00o0oo.OooO0O0();
        C3988oOooo0o c3988oOooo0o = new C3988oOooo0o(this);
        this.OooOo00 = c3988oOooo0o;
        c3988oOooo0o.OooO0o0(attributeSet, i);
        C2957o0oOO c2957o0oOO = new C2957o0oOO(this);
        this.OooOOoo = c2957o0oOO;
        c2957o0oOO.OooO0Oo(attributeSet, i);
        getEmojiTextViewHelper().OooO0OO(attributeSet, i);
    }
}
