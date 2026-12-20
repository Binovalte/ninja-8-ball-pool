package com.ninja.engine;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: renamed from: com.ninja.engine.o00o00Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2484o00o00Oo {
    public static InputConnection OooO00o(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof InterfaceC1399cK) {
                    editorInfo.hintText = ((InterfaceC1399cK) parent).OooO00o();
                    break;
                }
            }
        }
        return inputConnection;
    }
}
