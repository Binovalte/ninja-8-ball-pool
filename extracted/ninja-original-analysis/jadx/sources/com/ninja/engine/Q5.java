package com.ninja.engine;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class Q5 {
    public static final int OooO00o = 512;
    public static final int OooO0O0 = 384;

    public static boolean OooO00o(Uri uri) {
        return OooO0OO(uri) && uri.getPathSegments().contains("picker");
    }

    public static boolean OooO0O0(Uri uri) {
        return OooO0OO(uri) && !OooO0o(uri);
    }

    public static boolean OooO0OO(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean OooO0Oo(Uri uri) {
        return OooO0OO(uri) && OooO0o(uri);
    }

    public static boolean OooO0o(Uri uri) {
        return uri.getPathSegments().contains("video");
    }

    public static boolean OooO0o0(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }
}
