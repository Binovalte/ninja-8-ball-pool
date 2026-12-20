package com.ninja.engine;

import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.pL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4956pL {
    @InterfaceC1993ka
    public static final String OooO00o(char c) {
        String strValueOf = String.valueOf(c);
        C4897ooooo0.OooOOO(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        C4897ooooo0.OooOOO(upperCase, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = upperCase.substring(1);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }
}
