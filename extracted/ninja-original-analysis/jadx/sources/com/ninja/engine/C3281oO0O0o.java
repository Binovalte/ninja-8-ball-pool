package com.ninja.engine;

import android.content.ContentProvider;
import android.content.Context;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3281oO0O0o {
    @InterfaceC1485da
    public static Context OooO00o(@InterfaceC1485da ContentProvider contentProvider) {
        Context context = contentProvider.getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Cannot find context from the provider.");
    }
}
