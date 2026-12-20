package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.ninja.engine.pr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4984pr {
    @SuppressLint({"ApplySharedPref"})
    public static final void OooO00o(@InterfaceC1993ka SharedPreferences sharedPreferences, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SharedPreferences.Editor, C1736hE> interfaceC4234oo0OO00) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        interfaceC4234oo0OO00.OooOoO(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static /* synthetic */ void OooO0O0(SharedPreferences sharedPreferences, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        interfaceC4234oo0OO00.OooOoO(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
