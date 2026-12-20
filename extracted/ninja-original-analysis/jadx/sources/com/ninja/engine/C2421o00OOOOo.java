package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: renamed from: com.ninja.engine.o00OOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2421o00OOOOo extends AutoCompleteTextView implements Tz, InterfaceC3735oOOoo0O, Wz {
    public static final int[] OooOo0O = {android.R.attr.popupBackground};
    public final C3988oOooo0o OooOOoo;

    @InterfaceC1485da
    public final C2478o00o00 OooOo0;
    public final C2509o00o0oo OooOo00;

    public C2421o00OOOOo(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public void OooO00o(C2478o00o00 c2478o00o00) {
        KeyListener keyListener = getKeyListener();
        if (c2478o00o00.OooO0O0(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerOooO00o = c2478o00o00.OooO00o(keyListener);
            if (keyListenerOooO00o == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerOooO00o);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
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

    @Override // android.widget.TextView
    @InterfaceC0711Ka
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return Ny.Oooo000(super.getCustomSelectionActionModeCallback());
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportBackgroundTintList() {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0OO();
        }
        return null;
    }

    @Override // com.ninja.engine.Tz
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
        return this.OooOo0.OooO0OO();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.OooOo0.OooO0o0(C2484o00o00Oo.OooO00o(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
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
    public void setCompoundDrawables(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C2509o00o0oo c2509o00o0oo = this.OooOo00;
        if (c2509o00o0oo != null) {
            c2509o00o0oo.OooOOOo();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@InterfaceC0711Ka ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(Ny.Oooo00O(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        setDropDownBackgroundDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public void setEmojiCompatEnabled(boolean z) {
        this.OooOo0.OooO0o(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(@InterfaceC0711Ka KeyListener keyListener) {
        super.setKeyListener(this.OooOo0.OooO00o(keyListener));
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO(colorStateList);
        }
    }

    @Override // com.ninja.engine.Tz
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

    public C2421o00OOOOo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.OoooO0O);
    }

    public C2421o00OOOOo(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(Pz.OooO0O0(context), attributeSet, i);
        Ty.OooO00o(this, getContext());
        Sz szOooo00O = Sz.Oooo00O(getContext(), attributeSet, OooOo0O, i, 0);
        if (szOooo00O.OooOoo(0)) {
            setDropDownBackgroundDrawable(szOooo00O.OooO0oo(0));
        }
        szOooo00O.Oooo0();
        C3988oOooo0o c3988oOooo0o = new C3988oOooo0o(this);
        this.OooOOoo = c3988oOooo0o;
        c3988oOooo0o.OooO0o0(attributeSet, i);
        C2509o00o0oo c2509o00o0oo = new C2509o00o0oo(this);
        this.OooOo00 = c2509o00o0oo;
        c2509o00o0oo.OooOOO0(attributeSet, i);
        c2509o00o0oo.OooO0O0();
        C2478o00o00 c2478o00o00 = new C2478o00o00(this);
        this.OooOo0 = c2478o00o00;
        c2478o00o00.OooO0Oo(attributeSet, i);
        OooO00o(c2478o00o00);
    }
}
