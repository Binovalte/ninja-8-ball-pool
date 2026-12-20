package com.ninja.engine;

import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3018o0oOoo0O {
    @InterfaceC4629ooOoO0
    public static final boolean OooO(char c) {
        return Character.isIdentifierIgnorable(c);
    }

    @InterfaceC5299ui
    public static int OooO00o(int i) {
        if (new C4661ooOoOoo(2, 36).OooOOO0(i)) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new C4661ooOoOoo(2, 36));
    }

    public static final int OooO0O0(char c, int i) {
        return Character.digit((int) c, i);
    }

    @InterfaceC1993ka
    public static final EnumC2968o0oOo OooO0OO(char c) {
        return EnumC2968o0oOo.OooOo0.OooO00o(Character.getType(c));
    }

    @InterfaceC1993ka
    public static final EnumC3004o0oOoO OooO0Oo(char c) {
        return EnumC3004o0oOoO.OooOo00.OooO0O0(Character.getDirectionality(c));
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooO0o(char c) {
        return Character.isDigit(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooO0o0(char c) {
        return Character.isDefined(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooO0oO(char c) {
        return Character.isHighSurrogate(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooO0oo(char c) {
        return Character.isISOControl(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooOO0(char c) {
        return Character.isJavaIdentifierPart(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooOO0O(char c) {
        return Character.isJavaIdentifierStart(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooOO0o(char c) {
        return Character.isLetter(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooOOO(char c) {
        return Character.isLowSurrogate(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooOOO0(char c) {
        return Character.isLetterOrDigit(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooOOOO(char c) {
        return Character.isLowerCase(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooOOOo(char c) {
        return Character.isTitleCase(c);
    }

    public static final boolean OooOOo(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    @InterfaceC4629ooOoO0
    public static final boolean OooOOo0(char c) {
        return Character.isUpperCase(c);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final String OooOOoo(char c) {
        String strValueOf = String.valueOf(c);
        C4897ooooo0.OooOOO(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use lowercaseChar() instead.", replaceWith = @InterfaceC0661Il(expression = "lowercaseChar()", imports = {}))
    @InterfaceC4629ooOoO0
    public static final char OooOo(char c) {
        return Character.toLowerCase(c);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final char OooOo0(char c) {
        return Character.toLowerCase(c);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String OooOo00(char c, @InterfaceC1993ka Locale locale) {
        C4897ooooo0.OooOOOo(locale, "locale");
        String strValueOf = String.valueOf(c);
        C4897ooooo0.OooOOO(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(locale);
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String OooOo0O(char c, @InterfaceC1993ka Locale locale) {
        C4897ooooo0.OooOOOo(locale, "locale");
        String strOooOoo0 = OooOoo0(c, locale);
        if (strOooOoo0.length() <= 1) {
            String strValueOf = String.valueOf(c);
            C4897ooooo0.OooOOO(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
            return !C4897ooooo0.OooO0oO(strOooOoo0, upperCase) ? strOooOoo0 : String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return strOooOoo0;
        }
        char cCharAt = strOooOoo0.charAt(0);
        C4897ooooo0.OooOOO(strOooOoo0, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = strOooOoo0.substring(1);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final char OooOo0o(char c) {
        return Character.toTitleCase(c);
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use uppercaseChar() instead.", replaceWith = @InterfaceC0661Il(expression = "uppercaseChar()", imports = {}))
    @InterfaceC4629ooOoO0
    public static final char OooOoO(char c) {
        return Character.toUpperCase(c);
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use titlecaseChar() instead.", replaceWith = @InterfaceC0661Il(expression = "titlecaseChar()", imports = {}))
    @InterfaceC4629ooOoO0
    public static final char OooOoO0(char c) {
        return Character.toTitleCase(c);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final String OooOoOO(char c) {
        String strValueOf = String.valueOf(c);
        C4897ooooo0.OooOOO(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final char OooOoo(char c) {
        return Character.toUpperCase(c);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String OooOoo0(char c, @InterfaceC1993ka Locale locale) {
        C4897ooooo0.OooOOOo(locale, "locale");
        String strValueOf = String.valueOf(c);
        C4897ooooo0.OooOOO(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
        return upperCase;
    }
}
