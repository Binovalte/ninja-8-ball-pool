package com.ninja.engine;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;

/* JADX INFO: renamed from: com.ninja.engine.Eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0550Eg {
    @InterfaceC1993ka
    public static final PorterDuffColorFilter OooO00o(@InterfaceC1993ka PorterDuff.Mode mode, int i) {
        return new PorterDuffColorFilter(i, mode);
    }

    @InterfaceC1993ka
    public static final PorterDuffXfermode OooO0O0(@InterfaceC1993ka PorterDuff.Mode mode) {
        return new PorterDuffXfermode(mode);
    }
}
