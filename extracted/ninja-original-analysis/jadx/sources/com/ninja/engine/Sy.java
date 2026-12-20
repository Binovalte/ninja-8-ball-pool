package com.ninja.engine;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class Sy {
    public static void OooO00o(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
        Resources.Theme themeOooO0O0;
        context.getTheme().applyStyle(i, true);
        if (!(context instanceof Activity) || (themeOooO0O0 = OooO0O0((Activity) context)) == null) {
            return;
        }
        themeOooO0O0.applyStyle(i, true);
    }

    @InterfaceC0711Ka
    public static Resources.Theme OooO0O0(@InterfaceC1485da Activity activity) {
        View viewPeekDecorView;
        Context context;
        Window window = activity.getWindow();
        if (window == null || (viewPeekDecorView = window.peekDecorView()) == null || (context = viewPeekDecorView.getContext()) == null) {
            return null;
        }
        return context.getTheme();
    }
}
