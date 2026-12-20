package com.ninja.engine;

import android.app.Dialog;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOO0o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3513oOO0o0O {

    /* JADX INFO: renamed from: com.ninja.engine.oOO0o0O$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        public static <T> T OooO00o(Dialog dialog, int i) {
            return (T) dialog.requireViewById(i);
        }
    }

    @InterfaceC1485da
    public static View OooO00o(@InterfaceC1485da Dialog dialog, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) OooO00o.OooO00o(dialog, i);
        }
        View viewFindViewById = dialog.findViewById(i);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Dialog");
    }
}
