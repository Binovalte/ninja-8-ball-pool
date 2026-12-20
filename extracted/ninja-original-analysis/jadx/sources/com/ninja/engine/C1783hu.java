package com.ninja.engine;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.UnderlineSpan;

/* JADX INFO: renamed from: com.ninja.engine.hu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSpannableStringBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,163:1\n74#1,4:164\n74#1,4:168\n74#1,4:172\n74#1,4:176\n74#1,4:180\n74#1,4:184\n74#1,4:188\n74#1,4:192\n74#1,4:196\n*S KotlinDebug\n*F\n+ 1 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n87#1:164,4\n96#1:168,4\n105#1:172,4\n115#1:176,4\n125#1:180,4\n134#1:184,4\n144#1:188,4\n153#1:192,4\n162#1:196,4\n*E\n"})
public final class C1783hu {
    @InterfaceC1993ka
    public static final SpannableStringBuilder OooO(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(strikethroughSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooO00o(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC3158oO0000O int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        BackgroundColorSpan backgroundColorSpan = new BackgroundColorSpan(i);
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(backgroundColorSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooO0O0(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannedString OooO0OO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        return new SpannedString(spannableStringBuilder);
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooO0Oo(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC3158oO0000O int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooO0o(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC1993ka Object[] objArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        for (Object obj : objArr) {
            spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), 17);
        }
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooO0o0(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(obj, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooO0oO(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        StyleSpan styleSpan = new StyleSpan(2);
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooO0oo(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, float f, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(f);
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(relativeSizeSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooOO0(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        SubscriptSpan subscriptSpan = new SubscriptSpan();
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(subscriptSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooOO0O(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        SuperscriptSpan superscriptSpan = new SuperscriptSpan();
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(superscriptSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    @InterfaceC1993ka
    public static final SpannableStringBuilder OooOO0o(@InterfaceC1993ka SpannableStringBuilder spannableStringBuilder, @InterfaceC1993ka InterfaceC4234oo0OO00<? super SpannableStringBuilder, C1736hE> interfaceC4234oo0OO00) {
        UnderlineSpan underlineSpan = new UnderlineSpan();
        int length = spannableStringBuilder.length();
        interfaceC4234oo0OO00.OooOoO(spannableStringBuilder);
        spannableStringBuilder.setSpan(underlineSpan, length, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }
}
