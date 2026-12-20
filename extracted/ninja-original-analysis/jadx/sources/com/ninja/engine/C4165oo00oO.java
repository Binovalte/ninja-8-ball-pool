package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;

/* JADX INFO: renamed from: com.ninja.engine.oo00oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4165oo00oO extends EditText implements Tz, InterfaceC1194Yb, InterfaceC3735oOOoo0O, Wz {
    public final C3988oOooo0o OooOOoo;

    @InterfaceC0711Ka
    public OooO00o OooOo;
    public final C2512o00o0oo0 OooOo0;
    public final C2509o00o0oo OooOo00;
    public final Py OooOo0O;

    @InterfaceC1485da
    public final C2478o00o00 OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.oo00oO$OooO00o */
    @InterfaceC1300am(api = 26)
    public class OooO00o {
        public OooO00o() {
        }

        @InterfaceC0711Ka
        public TextClassifier OooO00o() {
            return C4165oo00oO.super.getTextClassifier();
        }

        public void OooO0O0(TextClassifier textClassifier) {
            C4165oo00oO.super.setTextClassifier(textClassifier);
        }
    }

    public C4165oo00oO(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @XD
    @InterfaceC1300am(26)
    @InterfaceC1485da
    private OooO00o getSuperCaller() {
        if (this.OooOo == null) {
            this.OooOo = new OooO00o();
        }
        return this.OooOo;
    }

    @Override // com.ninja.engine.InterfaceC1194Yb
    @InterfaceC0711Ka
    public C3257oO00ooo0 OooO00o(@InterfaceC1485da C3257oO00ooo0 c3257oO00ooo0) {
        return this.OooOo0O.OooO00o(this, c3257oO00ooo0);
    }

    public void OooO0Oo(C2478o00o00 c2478o00o00) {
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

    @Override // android.widget.EditText, android.widget.TextView
    @InterfaceC0711Ka
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    @InterfaceC1300am(api = 26)
    @InterfaceC1485da
    public TextClassifier getTextClassifier() {
        C2512o00o0oo0 c2512o00o0oo0;
        return (Build.VERSION.SDK_INT >= 28 || (c2512o00o0oo0 = this.OooOo0) == null) ? getSuperCaller().OooO00o() : c2512o00o0oo0.OooO00o();
    }

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public boolean isEmojiCompatEnabled() {
        return this.OooOo0o.OooO0OO();
    }

    @Override // android.widget.TextView, android.view.View
    @InterfaceC0711Ka
    public InputConnection onCreateInputConnection(@InterfaceC1485da EditorInfo editorInfo) {
        String[] strArrO0OoOo0;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.OooOo00.OooOOo(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionOooO00o = C2484o00o00Oo.OooO00o(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionOooO00o != null && Build.VERSION.SDK_INT <= 30 && (strArrO0OoOo0 = C1864jG.o0OoOo0(this)) != null) {
            C3726oOOoOoo.OooO(editorInfo, strArrO0OoOo0);
            inputConnectionOooO00o = C4636ooOoO0Oo.OooO0Oo(this, inputConnectionOooO00o, editorInfo);
        }
        return this.OooOo0o.OooO0o0(inputConnectionOooO00o, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C2502o00o0o00.OooO00o(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (C2502o00o0o00.OooO0O0(this, i)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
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

    @Override // com.ninja.engine.InterfaceC3735oOOoo0O
    public void setEmojiCompatEnabled(boolean z) {
        this.OooOo0o.OooO0o(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(@InterfaceC0711Ka KeyListener keyListener) {
        super.setKeyListener(this.OooOo0o.OooO00o(keyListener));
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

    @Override // android.widget.TextView
    @InterfaceC1300am(api = 26)
    public void setTextClassifier(@InterfaceC0711Ka TextClassifier textClassifier) {
        C2512o00o0oo0 c2512o00o0oo0;
        if (Build.VERSION.SDK_INT >= 28 || (c2512o00o0oo0 = this.OooOo0) == null) {
            getSuperCaller().OooO0O0(textClassifier);
        } else {
            c2512o00o0oo0.OooO0O0(textClassifier);
        }
    }

    public C4165oo00oO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o000Oo0);
    }

    public C4165oo00oO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(Pz.OooO0O0(context), attributeSet, i);
        Ty.OooO00o(this, getContext());
        C3988oOooo0o c3988oOooo0o = new C3988oOooo0o(this);
        this.OooOOoo = c3988oOooo0o;
        c3988oOooo0o.OooO0o0(attributeSet, i);
        C2509o00o0oo c2509o00o0oo = new C2509o00o0oo(this);
        this.OooOo00 = c2509o00o0oo;
        c2509o00o0oo.OooOOO0(attributeSet, i);
        c2509o00o0oo.OooO0O0();
        this.OooOo0 = new C2512o00o0oo0(this);
        this.OooOo0O = new Py();
        C2478o00o00 c2478o00o00 = new C2478o00o00(this);
        this.OooOo0o = c2478o00o00;
        c2478o00o00.OooO0Oo(attributeSet, i);
        OooO0Oo(c2478o00o00);
    }
}
