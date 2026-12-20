package com.ninja.engine;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: renamed from: com.ninja.engine.o00o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2478o00o00 {

    @InterfaceC1485da
    public final EditText OooO00o;

    @InterfaceC1485da
    public final C3739oOOoo0o OooO0O0;

    public C2478o00o00(@InterfaceC1485da EditText editText) {
        this.OooO00o = editText;
        this.OooO0O0 = new C3739oOOoo0o(editText, false);
    }

    @InterfaceC0711Ka
    public KeyListener OooO00o(@InterfaceC0711Ka KeyListener keyListener) {
        return OooO0O0(keyListener) ? this.OooO0O0.OooO0O0(keyListener) : keyListener;
    }

    public boolean OooO0O0(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    public boolean OooO0OO() {
        return this.OooO0O0.OooO0Oo();
    }

    public void OooO0Oo(@InterfaceC0711Ka AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.OooO00o.getContext().obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o0ooOOo, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o00000Oo) ? typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00000Oo, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            OooO0o(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void OooO0o(boolean z) {
        this.OooO0O0.OooO0oO(z);
    }

    @InterfaceC0711Ka
    public InputConnection OooO0o0(@InterfaceC0711Ka InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo) {
        return this.OooO0O0.OooO0o0(inputConnection, editorInfo);
    }
}
