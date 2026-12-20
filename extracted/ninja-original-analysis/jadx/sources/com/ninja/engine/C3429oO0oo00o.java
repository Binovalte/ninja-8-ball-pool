package com.ninja.engine;

import android.view.View;
import android.widget.EditText;

/* JADX INFO: renamed from: com.ninja.engine.oO0oo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3429oO0oo00o {
    public static /* synthetic */ void OooO00o(EditText[] editTextArr, View view, boolean z) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        C5013qH.OooOOo(view, false);
    }

    public static void OooO0OO(@InterfaceC1485da final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.ninja.engine.oO0oo000
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                C3429oO0oo00o.OooO00o(editTextArr, view, z);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        final EditText editText2 = editTextArr[0];
        editText2.postDelayed(new Runnable() { // from class: com.ninja.engine.oO0oo00O
            @Override // java.lang.Runnable
            public final void run() {
                C5013qH.OooOoO(editText2, false);
            }
        }, 100L);
    }
}
