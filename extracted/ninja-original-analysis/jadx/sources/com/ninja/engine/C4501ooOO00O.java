package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;

/* JADX INFO: renamed from: com.ninja.engine.ooOO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class C4501ooOO00O {
    public static final int OooO = 256;
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 2;
    public static final int OooO0o = 8;
    public static final int OooO0o0 = 4;
    public static final int OooO0oO = 16;
    public static final int OooO0oo = 32;
    public static final int OooOO0 = 0;
    public static final int OooOO0O = 63;

    /* JADX INFO: renamed from: com.ninja.engine.ooOO00O$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        public static Spanned OooO00o(String str, int i) {
            return Html.fromHtml(str, i);
        }

        public static Spanned OooO0O0(String str, int i, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i, imageGetter, tagHandler);
        }

        public static String OooO0OO(Spanned spanned, int i) {
            return Html.toHtml(spanned, i);
        }
    }

    @InterfaceC1485da
    public static Spanned OooO00o(@InterfaceC1485da String str, int i) {
        return Build.VERSION.SDK_INT >= 24 ? OooO00o.OooO00o(str, i) : Html.fromHtml(str);
    }

    @InterfaceC1485da
    public static Spanned OooO0O0(@InterfaceC1485da String str, int i, @InterfaceC0711Ka Html.ImageGetter imageGetter, @InterfaceC0711Ka Html.TagHandler tagHandler) {
        return Build.VERSION.SDK_INT >= 24 ? OooO00o.OooO0O0(str, i, imageGetter, tagHandler) : Html.fromHtml(str, imageGetter, tagHandler);
    }

    @InterfaceC1485da
    public static String OooO0OO(@InterfaceC1485da Spanned spanned, int i) {
        return Build.VERSION.SDK_INT >= 24 ? OooO00o.OooO0OO(spanned, i) : Html.toHtml(spanned);
    }
}
