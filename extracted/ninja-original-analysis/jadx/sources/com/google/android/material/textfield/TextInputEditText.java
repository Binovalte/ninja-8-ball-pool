package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C4165oo00oO;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5510y0;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.Ry;

/* JADX INFO: loaded from: classes.dex */
public class TextInputEditText extends C4165oo00oO {
    public boolean OooOoO;
    public final Rect OooOoO0;

    public TextInputEditText(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC0711Ka
    private CharSequence getHintFromLayout() {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null) {
            return textInputLayout.getHint();
        }
        return null;
    }

    @InterfaceC0711Ka
    private TextInputLayout getTextInputLayout() {
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public boolean OooO0o() {
        return this.OooOoO;
    }

    @InterfaceC1485da
    public final String OooO0o0(@InterfaceC1485da TextInputLayout textInputLayout) {
        Editable text = getText();
        CharSequence hint = textInputLayout.getHint();
        boolean z = !TextUtils.isEmpty(text);
        String str = "";
        String string = TextUtils.isEmpty(hint) ^ true ? hint.toString() : "";
        if (!z) {
            return !TextUtils.isEmpty(string) ? string : "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) text);
        if (!TextUtils.isEmpty(string)) {
            str = ", " + string;
        }
        sb.append(str);
        return sb.toString();
    }

    public final boolean OooO0oO(@InterfaceC0711Ka TextInputLayout textInputLayout) {
        return textInputLayout != null && this.OooOoO;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@InterfaceC0711Ka Rect rect) {
        super.getFocusedRect(rect);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!OooO0oO(textInputLayout) || rect == null) {
            return;
        }
        textInputLayout.getFocusedRect(this.OooOoO0);
        rect.bottom = this.OooOoO0.bottom;
    }

    @Override // android.view.View
    public boolean getGlobalVisibleRect(@InterfaceC0711Ka Rect rect, @InterfaceC0711Ka Point point) {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!OooO0oO(textInputLayout)) {
            return super.getGlobalVisibleRect(rect, point);
        }
        boolean globalVisibleRect = textInputLayout.getGlobalVisibleRect(rect, point);
        if (globalVisibleRect && point != null) {
            point.offset(-getScrollX(), -getScrollY());
        }
        return globalVisibleRect;
    }

    @Override // android.widget.TextView
    @InterfaceC0711Ka
    public CharSequence getHint() {
        TextInputLayout textInputLayout = getTextInputLayout();
        return (textInputLayout == null || !textInputLayout.Ooooo0o()) ? super.getHint() : textInputLayout.getHint();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null && textInputLayout.Ooooo0o() && super.getHint() == null && C5510y0.OooO0Oo()) {
            setHint("");
        }
    }

    @Override // com.ninja.engine.C4165oo00oO, android.widget.TextView, android.view.View
    @InterfaceC0711Ka
    public InputConnection onCreateInputConnection(@InterfaceC1485da EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            editorInfo.hintText = getHintFromLayout();
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (Build.VERSION.SDK_INT >= 23 || textInputLayout == null) {
            return;
        }
        accessibilityNodeInfo.setText(OooO0o0(textInputLayout));
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(@InterfaceC0711Ka Rect rect) {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!OooO0oO(textInputLayout) || rect == null) {
            return super.requestRectangleOnScreen(rect);
        }
        this.OooOoO0.set(rect.left, rect.top, rect.right, rect.bottom + (textInputLayout.getHeight() - getHeight()));
        return super.requestRectangleOnScreen(this.OooOoO0);
    }

    public void setTextInputLayoutFocusedRectEnabled(boolean z) {
        this.OooOoO = z;
    }

    public TextInputEditText(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0OoOoOO);
    }

    public TextInputEditText(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(C5144s5.OooO0OO(context, attributeSet, i, 0), attributeSet, i);
        this.OooOoO0 = new Rect();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.oo0O00o0, i, C1293ak.OooOOO.o0oooOO, new int[0]);
        setTextInputLayoutFocusedRectEnabled(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oo0O00o, false));
        typedArrayOooOO0O.recycle();
    }
}
