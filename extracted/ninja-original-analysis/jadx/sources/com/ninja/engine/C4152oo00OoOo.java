package com.ninja.engine;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.oo00OoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4152oo00OoOo {
    public static C4154oo00Ooo0.OooO00o OooO00o(Context context, Uri uri) {
        return Build.VERSION.SDK_INT < 24 ? new C4154oo00Ooo0.OooO0O0(context, uri) : new C4154oo00Ooo0.OooO0OO(context, uri);
    }
}
