package com.ninja.engine;

import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class X5 {

    @InterfaceC1300am(28)
    public static class OooO00o {
        public static void OooO00o(Menu menu, boolean z) {
            menu.setGroupDividerEnabled(z);
        }
    }

    public static void OooO00o(@InterfaceC1485da Menu menu, boolean z) {
        if (menu instanceof Ow) {
            ((Ow) menu).setGroupDividerEnabled(z);
        } else if (Build.VERSION.SDK_INT >= 28) {
            OooO00o.OooO00o(menu, z);
        }
    }

    @InterfaceC0698Jl(expression = "item.setShowAsAction(actionEnum)")
    @Deprecated
    public static void OooO0O0(MenuItem menuItem, int i) {
        menuItem.setShowAsAction(i);
    }
}
