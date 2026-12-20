package com.ninja.engine;

import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.pA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4945pA {

    /* JADX INFO: renamed from: com.ninja.engine.pA$OooO00o */
    @InterfaceC1300am(26)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    public static void OooO00o(@InterfaceC1485da View view, @InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO00o.OooO00o(view, charSequence);
        } else {
            ViewOnLongClickListenerC5149sA.OooO0oo(view, charSequence);
        }
    }
}
