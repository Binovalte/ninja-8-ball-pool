package com.ninja.engine;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.ninja.engine.rw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_StringsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,108:1\n1239#2,14:109\n1521#2,14:123\n*S KotlinDebug\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n*L\n45#1:109,14\n66#1:123,14\n*E\n"})
public class C5134rw extends C5051qw {
    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxOrNull()", imports = {}))
    public static final /* synthetic */ Character o00ooOO(CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return C5193sw.o0O0oOO0(charSequence);
    }

    @InterfaceC4629ooOoO0
    public static final char o00ooOO0(CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.charAt(i);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Character o00ooOOo(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
            AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO00O0oo0).iterator();
            while (it.hasNext()) {
                char cCharAt2 = charSequence.charAt(it.OooO0O0());
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt2));
                if (rOooOoO.compareTo(rOooOoO2) < 0) {
                    cCharAt = cCharAt2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minOrNull()", imports = {}))
    public static final /* synthetic */ Character o00ooOo(CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return C5193sw.o0O0ooo(charSequence);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.maxWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Character o00ooOo0(CharSequence charSequence, Comparator comparator) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C5193sw.o0O0oo00(charSequence, comparator);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minByOrNull(selector)", imports = {}))
    public static final /* synthetic */ <R extends Comparable<? super R>> Character o00ooOoO(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iO00O0oo0 = C5051qw.o00O0oo0(charSequence);
        if (iO00O0oo0 != 0) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt));
            AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO00O0oo0).iterator();
            while (it.hasNext()) {
                char cCharAt2 = charSequence.charAt(it.OooO0O0());
                R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cCharAt2));
                if (rOooOoO.compareTo(rOooOoO2) > 0) {
                    cCharAt = cCharAt2;
                    rOooOoO = rOooOoO2;
                }
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC0661Il(expression = "this.minWithOrNull(comparator)", imports = {}))
    public static final /* synthetic */ Character o00ooOoo(CharSequence charSequence, Comparator comparator) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C5193sw.o0O0oooo(charSequence, comparator);
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigInteger")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigInteger o00ooo0(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends BigInteger> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C4897ooooo0.OooOOOO(bigIntegerValueOf, "valueOf(...)");
        for (int i = 0; i < charSequence.length(); i++) {
            bigIntegerValueOf = bigIntegerValueOf.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))));
            C4897ooooo0.OooOOOO(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @InterfaceC4821oooOooO0(name = "sumOfBigDecimal")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final BigDecimal o00ooo00(CharSequence charSequence, InterfaceC4234oo0OO00<? super Character, ? extends BigDecimal> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        for (int i = 0; i < charSequence.length(); i++) {
            bigDecimalValueOf = bigDecimalValueOf.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))));
            C4897ooooo0.OooOOOO(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC1993ka
    public static final SortedSet<Character> o00ooo0O(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return (SortedSet) C5193sw.o0OOOOo(charSequence, new TreeSet());
    }
}
