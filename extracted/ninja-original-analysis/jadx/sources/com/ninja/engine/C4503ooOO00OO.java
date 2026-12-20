package com.ninja.engine;

import android.text.Html;
import android.text.Spanned;

/* JADX INFO: renamed from: com.ninja.engine.ooOO00OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4503ooOO00OO {
    @InterfaceC1993ka
    public static final Spanned OooO00o(@InterfaceC1993ka String str, int i, @InterfaceC0687Ja Html.ImageGetter imageGetter, @InterfaceC0687Ja Html.TagHandler tagHandler) {
        return C4501ooOO00O.OooO0O0(str, i, imageGetter, tagHandler);
    }

    public static /* synthetic */ Spanned OooO0O0(String str, int i, Html.ImageGetter imageGetter, Html.TagHandler tagHandler, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            imageGetter = null;
        }
        if ((i2 & 4) != 0) {
            tagHandler = null;
        }
        return C4501ooOO00O.OooO0O0(str, i, imageGetter, tagHandler);
    }

    @InterfaceC1993ka
    public static final String OooO0OO(@InterfaceC1993ka Spanned spanned, int i) {
        return C4501ooOO00O.OooO0OO(spanned, i);
    }

    public static /* synthetic */ String OooO0Oo(Spanned spanned, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return C4501ooOO00O.OooO0OO(spanned, i);
    }
}
