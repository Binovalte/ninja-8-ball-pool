package com.ninja.engine;

import android.text.Spanned;
import android.text.SpannedString;

/* JADX INFO: renamed from: com.ninja.engine.ju, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1931ju {
    public static final /* synthetic */ <T> T[] OooO00o(Spanned spanned, int i, int i2) {
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0ooo);
        return (T[]) spanned.getSpans(i, i2, Object.class);
    }

    public static /* synthetic */ Object[] OooO0O0(Spanned spanned, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = spanned.length();
        }
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0ooo);
        return spanned.getSpans(i, i2, Object.class);
    }

    @InterfaceC1993ka
    public static final Spanned OooO0OO(@InterfaceC1993ka CharSequence charSequence) {
        return SpannedString.valueOf(charSequence);
    }
}
