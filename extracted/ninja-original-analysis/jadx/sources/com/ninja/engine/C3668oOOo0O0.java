package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1495:1\n1447#1,6:1497\n1450#1,3:1503\n1447#1,6:1506\n1447#1,6:1512\n1450#1,3:1521\n1#2:1496\n1726#3,3:1518\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n*L\n1371#1:1497,6\n1405#1:1503,3\n1408#1:1506,6\n1411#1:1512,6\n1447#1:1521,3\n1436#1:1518,3\n*E\n"})
public final class C3668oOOo0O0 {
    public static final int OooO00o = 1000000;
    public static final long OooO0O0 = 4611686018426999999L;
    public static final long OooO0OO = 4611686018427387903L;
    public static final long OooO0Oo = 4611686018426L;

    public static final long OooO(long j, int i) {
        return C3664oOOo00o0.OooOOO0((j << 1) + ((long) i));
    }

    public static final long OooOO0(long j) {
        return C3664oOOo00o0.OooOOO0((j << 1) + 1);
    }

    public static final long OooOO0O(long j) {
        return new OOOOO0O(-4611686018426L, OooO0Oo).OooOOO0(j) ? OooOO0o(OooooO0(j)) : OooOO0(C0555Ek.Oooo0OO(j, -4611686018427387903L, 4611686018427387903L));
    }

    public static final long OooOO0o(long j) {
        return C3664oOOo00o0.OooOOO0(j << 1);
    }

    public static final long OooOOO0(long j) {
        return new OOOOO0O(-4611686018426999999L, OooO0O0).OooOOO0(j) ? OooOO0o(j) : OooOO0(OooooOO(j));
    }

    public static final long OooooO0(long j) {
        return j * ((long) 1000000);
    }

    public static final long OooooOO(long j) {
        return j / ((long) 1000000);
    }

    public static final long OooooOo(String str, boolean z) {
        String str2 = str;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        C3664oOOo00o0.OooO00o oooO00o = C3664oOOo00o0.OooOo00;
        long jOoooOOO = oooO00o.OoooOOO();
        char cCharAt = str2.charAt(0);
        int length2 = (cCharAt == '+' || cCharAt == '-') ? 1 : 0;
        boolean z2 = length2 > 0;
        boolean z3 = z2 && C5051qw.o00o0oo0(str2, '-', false, 2, null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c = '9';
        char c2 = '0';
        if (str2.charAt(length2) == 'P') {
            int i = length2 + 1;
            if (i == length) {
                throw new IllegalArgumentException();
            }
            EnumC3670oOOo0O0O enumC3670oOOo0O0O = null;
            boolean z4 = false;
            while (i < length) {
                if (str2.charAt(i) != 'T') {
                    int i2 = i;
                    while (i2 < str.length()) {
                        char cCharAt2 = str2.charAt(i2);
                        if (!new C3010o0oOoOOo(c2, c).OooOOO0(cCharAt2) && !C5051qw.o00O0Oo0("+-.", cCharAt2, false, 2, null)) {
                            break;
                        }
                        i2++;
                        c = '9';
                        c2 = '0';
                    }
                    C4897ooooo0.OooOOO(str2, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str2.substring(i, i2);
                    C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i + strSubstring.length();
                    if (length3 < 0 || length3 > C5051qw.o00O0oo0(str)) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt3 = str2.charAt(length3);
                    i = length3 + 1;
                    EnumC3670oOOo0O0O enumC3670oOOo0O0OOooO0o = C3671oOOo0OO.OooO0o(cCharAt3, z4);
                    if (enumC3670oOOo0O0O != null && enumC3670oOOo0O0O.compareTo(enumC3670oOOo0O0OOooO0o) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iO00OO0O0 = C5051qw.o00OO0O0(strSubstring, '.', 0, false, 6, null);
                    if (enumC3670oOOo0O0OOooO0o != EnumC3670oOOo0O0O.SECONDS || iO00OO0O0 <= 0) {
                        jOoooOOO = C3664oOOo00o0.Oooooo(jOoooOOO, o00Oo0(Oooooo0(strSubstring), enumC3670oOOo0O0OOooO0o));
                    } else {
                        C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iO00OO0O0);
                        C4897ooooo0.OooOOOO(strSubstring2, "substring(...)");
                        long jOooooo = C3664oOOo00o0.Oooooo(jOoooOOO, o00Oo0(Oooooo0(strSubstring2), enumC3670oOOo0O0OOooO0o));
                        C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iO00OO0O0);
                        C4897ooooo0.OooOOOO(strSubstring3, "substring(...)");
                        jOoooOOO = C3664oOOo00o0.Oooooo(jOooooo, ooOO(Double.parseDouble(strSubstring3), enumC3670oOOo0O0OOooO0o));
                    }
                    enumC3670oOOo0O0O = enumC3670oOOo0O0OOooO0o;
                    c = '9';
                    c2 = '0';
                    str2 = str;
                } else {
                    if (z4 || (i = i + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z4 = true;
                }
            }
        } else {
            if (z) {
                throw new IllegalArgumentException();
            }
            String str3 = "Unexpected order of duration components";
            long jOooooo2 = jOoooOOO;
            if (C4989pw.o000o0Oo(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jOoooOOO = oooO00o.OooOOo0();
            } else {
                boolean z5 = !z2;
                if (z2 && str.charAt(length2) == '(' && C5193sw.o0O0Ooo0(str) == ')') {
                    length2++;
                    length--;
                    if (length2 == length) {
                        throw new IllegalArgumentException("No components");
                    }
                    z5 = true;
                }
                boolean z6 = false;
                EnumC3670oOOo0O0O enumC3670oOOo0O0O2 = null;
                while (length2 < length) {
                    if (z6 && z5) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i3 = length2;
                    while (i3 < str.length()) {
                        char cCharAt4 = str.charAt(i3);
                        if (!new C3010o0oOoOOo('0', '9').OooOOO0(cCharAt4) && cCharAt4 != '.') {
                            break;
                        }
                        i3++;
                    }
                    C4897ooooo0.OooOOO(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring4 = str.substring(length2, i3);
                    C4897ooooo0.OooOOOO(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i4 = length4;
                    while (i4 < str.length()) {
                        if (!new C3010o0oOoOOo('a', 'z').OooOOO0(str.charAt(i4))) {
                            break;
                        }
                        i4++;
                    }
                    C4897ooooo0.OooOOO(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring5 = str.substring(length4, i4);
                    C4897ooooo0.OooOOOO(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    EnumC3670oOOo0O0O enumC3670oOOo0O0OOooO0oO = C3671oOOo0OO.OooO0oO(strSubstring5);
                    if (enumC3670oOOo0O0O2 != null && enumC3670oOOo0O0O2.compareTo(enumC3670oOOo0O0OOooO0oO) <= 0) {
                        throw new IllegalArgumentException(str3);
                    }
                    String str4 = str3;
                    int iO00OO0O1 = C5051qw.o00OO0O0(strSubstring4, '.', 0, false, 6, null);
                    if (iO00OO0O1 > 0) {
                        C4897ooooo0.OooOOO(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring6 = strSubstring4.substring(0, iO00OO0O1);
                        C4897ooooo0.OooOOOO(strSubstring6, "substring(...)");
                        long jOooooo3 = C3664oOOo00o0.Oooooo(jOooooo2, o00Oo0(Long.parseLong(strSubstring6), enumC3670oOOo0O0OOooO0oO));
                        C4897ooooo0.OooOOO(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring7 = strSubstring4.substring(iO00OO0O1);
                        C4897ooooo0.OooOOOO(strSubstring7, "substring(...)");
                        jOooooo2 = C3664oOOo00o0.Oooooo(jOooooo3, ooOO(Double.parseDouble(strSubstring7), enumC3670oOOo0O0OOooO0oO));
                        if (length2 < length) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                    } else {
                        jOooooo2 = C3664oOOo00o0.Oooooo(jOooooo2, o00Oo0(Long.parseLong(strSubstring4), enumC3670oOOo0O0OOooO0oO));
                    }
                    enumC3670oOOo0O0O2 = enumC3670oOOo0O0OOooO0oO;
                    str3 = str4;
                    z6 = true;
                }
                jOoooOOO = jOooooo2;
            }
        }
        return z3 ? C3664oOOo00o0.o0Oo0oo(jOoooOOO) : jOoooOOO;
    }

    public static final int Oooooo(String str, int i, InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        while (i < str.length() && interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(i))).booleanValue()) {
            i++;
        }
        return i;
    }

    public static final long Oooooo0(String str) {
        int length = str.length();
        int i = (length <= 0 || !C5051qw.o00O0Oo0("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i > 16) {
            Iterable c4661ooOoOoo = new C4661ooOoOoo(i, C5051qw.o00O0oo0(str));
            if (!(c4661ooOoOoo instanceof Collection) || !((Collection) c4661ooOoOoo).isEmpty()) {
                Iterator it = c4661ooOoOoo.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!new C3010o0oOoOOo('0', '9').OooOOO0(str.charAt(((AbstractC4652ooOoOOoO) it).OooO0O0()))) {
                        }
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (C4989pw.o000oooo(str, C2676o0O0oo00.Oooo0o, false, 2, null)) {
            str = C5193sw.o0O000oo(str, 1);
        }
        return Long.parseLong(str);
    }

    public static final String OoooooO(String str, int i, InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        int i2 = i;
        while (i2 < str.length() && interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(i2))).booleanValue()) {
            i2++;
        }
        C4897ooooo0.OooOOO(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, i2);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    @InterfaceC4629ooOoO0
    public static final long Ooooooo(double d, long j) {
        return C3664oOOo00o0.OoooooO(j, d);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    public static final long o00O0O(int i, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        return enumC3670oOOo0O0O.compareTo(EnumC3670oOOo0O0O.SECONDS) <= 0 ? OooOO0o(C3672oOOo0OO0.OooO0OO(i, enumC3670oOOo0O0O, EnumC3670oOOo0O0O.NANOSECONDS)) : o00Oo0(i, enumC3670oOOo0O0O);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    public static final long o00Oo0(long j, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        EnumC3670oOOo0O0O enumC3670oOOo0O0O2 = EnumC3670oOOo0O0O.NANOSECONDS;
        long jOooO0OO = C3672oOOo0OO0.OooO0OO(OooO0O0, enumC3670oOOo0O0O2, enumC3670oOOo0O0O);
        return new OOOOO0O(-jOooO0OO, jOooO0OO).OooOOO0(j) ? OooOO0o(C3672oOOo0OO0.OooO0OO(j, enumC3670oOOo0O0O, enumC3670oOOo0O0O2)) : OooOO0(C0555Ek.Oooo0OO(C3672oOOo0OO0.OooO0O0(j, enumC3670oOOo0O0O, EnumC3670oOOo0O0O.MILLISECONDS), -4611686018427387903L, 4611686018427387903L));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    @InterfaceC4629ooOoO0
    public static final long o0OoOo0(int i, long j) {
        return C3664oOOo00o0.Ooooooo(j, i);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
    public static final long ooOO(double d, @InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        double dOooO00o = C3672oOOo0OO0.OooO00o(d, enumC3670oOOo0O0O, EnumC3670oOOo0O0O.NANOSECONDS);
        if (!(!Double.isNaN(dOooO00o))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        long jO0000Ooo = C5515y5.o0000Ooo(dOooO00o);
        return new OOOOO0O(-4611686018426999999L, OooO0O0).OooOOO0(jO0000Ooo) ? OooOO0o(jO0000Ooo) : OooOO0O(C5515y5.o0000Ooo(C3672oOOo0OO0.OooO00o(d, enumC3670oOOo0O0O, EnumC3670oOOo0O0O.MILLISECONDS)));
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOOo(int i) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOOo0(double d) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOOoo(long j) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOo(int i) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOo0o(double d) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOoO0(long j) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOoo(double d) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOooO(int i) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OooOooo(long j) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Oooo(int i) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Oooo0(double d) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Oooo0O0(int i) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Oooo0OO(long j) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Oooo0oo(double d) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OoooO00(long j) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OoooOO0(double d) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OoooOOO(long j) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void OoooOoo(double d) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Ooooo00(int i) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void Ooooo0o(long j) {
    }

    @InterfaceC3495oOO0O0o(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @InterfaceC0661Il(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    @InterfaceC3880oOoOoO0
    public static /* synthetic */ void o000oOoO(int i) {
    }
}
