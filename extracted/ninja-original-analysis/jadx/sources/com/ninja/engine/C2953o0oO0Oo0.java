package com.ninja.engine;

import android.view.View;
import android.widget.ListPopupWindow;

/* JADX INFO: renamed from: com.ninja.engine.o0oO0Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2953o0oO0Oo0 {
    @InterfaceC0698Jl(expression = "listPopupWindow.createDragToOpenListener(src)")
    @InterfaceC0711Ka
    @Deprecated
    public static View.OnTouchListener OooO00o(@InterfaceC1485da ListPopupWindow listPopupWindow, @InterfaceC1485da View view) {
        return listPopupWindow.createDragToOpenListener(view);
    }

    @Deprecated
    public static View.OnTouchListener OooO0O0(Object obj, View view) {
        return OooO00o((ListPopupWindow) obj, view);
    }
}
