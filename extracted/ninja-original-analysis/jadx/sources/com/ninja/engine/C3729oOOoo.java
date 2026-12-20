package com.ninja.engine;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ninja.engine.oOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(19)
public final class C3729oOOoo extends InputConnectionWrapper {
    public final TextView OooO00o;
    public final OooO00o OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOOoo$OooO00o */
    public static class OooO00o {
        public boolean OooO00o(@InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da Editable editable, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, boolean z) {
            return androidx.emoji2.text.OooO0OO.OooOO0(inputConnection, editable, i, i2, z);
        }

        public void OooO0O0(@InterfaceC1485da EditorInfo editorInfo) {
            if (androidx.emoji2.text.OooO0OO.OooOOo0()) {
                androidx.emoji2.text.OooO0OO.OooO0OO().Oooo00O(editorInfo);
            }
        }
    }

    public C3729oOOoo(@InterfaceC1485da TextView textView, @InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new OooO00o());
    }

    public final Editable OooO00o() {
        return this.OooO00o.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i, int i2) {
        return this.OooO0O0.OooO00o(this, OooO00o(), i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        return this.OooO0O0.OooO00o(this, OooO00o(), i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }

    public C3729oOOoo(@InterfaceC1485da TextView textView, @InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo, @InterfaceC1485da OooO00o oooO00o) {
        super(inputConnection, false);
        this.OooO00o = textView;
        this.OooO0O0 = oooO00o;
        oooO00o.OooO0O0(editorInfo);
    }
}
