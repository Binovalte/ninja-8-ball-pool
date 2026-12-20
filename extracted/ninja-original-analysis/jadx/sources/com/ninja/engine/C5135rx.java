package com.ninja.engine;

import android.content.Context;

/* JADX INFO: renamed from: com.ninja.engine.rx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5135rx {
    public static int OooO00o(Context context) {
        try {
            return context.getResources().getDisplayMetrics().heightPixels;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static int OooO0O0(Context context) {
        try {
            return context.getResources().getDisplayMetrics().widthPixels;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static int OooO0OO(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", C0524Dm.OooO0OO);
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
