package com.ninja.engine;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: renamed from: com.ninja.engine.oOOoo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3739oOOoo0o {
    public final OooO0O0 OooO00o;
    public int OooO0O0;
    public int OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.oOOoo0o$OooO00o */
    @InterfaceC1300am(19)
    public static class OooO00o extends OooO0O0 {
        public final EditText OooO00o;
        public final C3742oOOooO OooO0O0;

        public OooO00o(@InterfaceC1485da EditText editText, boolean z) {
            this.OooO00o = editText;
            C3742oOOooO c3742oOOooO = new C3742oOOooO(editText, z);
            this.OooO0O0 = c3742oOOooO;
            editText.addTextChangedListener(c3742oOOooO);
            editText.setEditableFactory(C3740oOOoo0oO.getInstance());
        }

        @Override // com.ninja.engine.C3739oOOoo0o.OooO0O0
        public KeyListener OooO00o(@InterfaceC0711Ka KeyListener keyListener) {
            if (keyListener instanceof C3743oOOooO0) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C3743oOOooO0(keyListener);
        }

        @Override // com.ninja.engine.C3739oOOoo0o.OooO0O0
        public boolean OooO0O0() {
            return this.OooO0O0.OooO0Oo();
        }

        @Override // com.ninja.engine.C3739oOOoo0o.OooO0O0
        public InputConnection OooO0OO(@InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo) {
            return inputConnection instanceof C3729oOOoo ? inputConnection : new C3729oOOoo(this.OooO00o, inputConnection, editorInfo);
        }

        @Override // com.ninja.engine.C3739oOOoo0o.OooO0O0
        public void OooO0Oo(int i) {
            this.OooO0O0.OooO0o(i);
        }

        @Override // com.ninja.engine.C3739oOOoo0o.OooO0O0
        public void OooO0o(int i) {
            this.OooO0O0.OooO0oo(i);
        }

        @Override // com.ninja.engine.C3739oOOoo0o.OooO0O0
        public void OooO0o0(boolean z) {
            this.OooO0O0.OooO0oO(z);
        }
    }

    public C3739oOOoo0o(@InterfaceC1485da EditText editText) {
        this(editText, true);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int OooO00o() {
        return this.OooO0OO;
    }

    @InterfaceC0711Ka
    public KeyListener OooO0O0(@InterfaceC0711Ka KeyListener keyListener) {
        return this.OooO00o.OooO00o(keyListener);
    }

    public int OooO0OO() {
        return this.OooO0O0;
    }

    public boolean OooO0Oo() {
        return this.OooO00o.OooO0O0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooO0o(int i) {
        this.OooO0OO = i;
        this.OooO00o.OooO0Oo(i);
    }

    @InterfaceC0711Ka
    public InputConnection OooO0o0(@InterfaceC0711Ka InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.OooO00o.OooO0OO(inputConnection, editorInfo);
    }

    public void OooO0oO(boolean z) {
        this.OooO00o.OooO0o0(z);
    }

    public void OooO0oo(@InterfaceC4663ooOoOooO(from = 0) int i) {
        C1827ih.OooOO0(i, "maxEmojiCount should be greater than 0");
        this.OooO0O0 = i;
        this.OooO00o.OooO0o(i);
    }

    public C3739oOOoo0o(@InterfaceC1485da EditText editText, boolean z) {
        this.OooO0O0 = Integer.MAX_VALUE;
        this.OooO0OO = 0;
        C1827ih.OooOOO0(editText, "editText cannot be null");
        this.OooO00o = new OooO00o(editText, z);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOoo0o$OooO0O0 */
    public static class OooO0O0 {
        public boolean OooO0O0() {
            return false;
        }

        @InterfaceC0711Ka
        public KeyListener OooO00o(@InterfaceC0711Ka KeyListener keyListener) {
            return keyListener;
        }

        public void OooO0Oo(int i) {
        }

        public void OooO0o(int i) {
        }

        public void OooO0o0(boolean z) {
        }

        public InputConnection OooO0OO(@InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo) {
            return inputConnection;
        }
    }
}
