package com.ninja.engine;

import android.text.Spannable;
import android.text.SpannableString;

/* JADX INFO: renamed from: com.ninja.engine.iu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSpannableString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpannableString.kt\nandroidx/core/text/SpannableStringKt\n+ 2 SpannedString.kt\nandroidx/core/text/SpannedStringKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,66:1\n31#2,4:67\n13579#3,2:71\n*S KotlinDebug\n*F\n+ 1 SpannableString.kt\nandroidx/core/text/SpannableStringKt\n*L\n32#1:67,4\n32#1:71,2\n*E\n"})
public final class C1839iu {
    public static final void OooO00o(@InterfaceC1993ka Spannable spannable) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            spannable.removeSpan(obj);
        }
    }

    public static final void OooO0O0(@InterfaceC1993ka Spannable spannable, int i, int i2, @InterfaceC1993ka Object obj) {
        spannable.setSpan(obj, i, i2, 17);
    }

    public static final void OooO0OO(@InterfaceC1993ka Spannable spannable, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo, @InterfaceC1993ka Object obj) {
        spannable.setSpan(obj, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue(), 17);
    }

    @InterfaceC1993ka
    public static final Spannable OooO0Oo(@InterfaceC1993ka CharSequence charSequence) {
        return SpannableString.valueOf(charSequence);
    }
}
