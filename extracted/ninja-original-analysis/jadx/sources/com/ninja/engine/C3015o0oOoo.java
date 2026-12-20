package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nChar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Char.kt\nkotlin/text/CharsKt__CharKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n1#2:345\n*E\n"})
public class C3015o0oOoo extends C3018o0oOoo0O {
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final char OooOooO(int i) {
        if (new C4661ooOoOoo(0, 9).OooOOO0(i)) {
            return (char) (i + 48);
        }
        throw new IllegalArgumentException("Int " + i + " is not a decimal digit");
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final char OooOooo(int i, int i2) {
        if (!new C4661ooOoOoo(2, 36).OooOOO0(i2)) {
            throw new IllegalArgumentException("Invalid radix: " + i2 + ". Valid radix values are in range 2..36");
        }
        if (i >= 0 && i < i2) {
            return (char) (i < 10 ? i + 48 : ((char) (i + 65)) - '\n');
        }
        throw new IllegalArgumentException("Digit " + i + " does not represent a valid digit in radix " + i2);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Integer Oooo0(char c, int i) {
        C3018o0oOoo0O.OooO00o(i);
        Integer numValueOf = Integer.valueOf(C3018o0oOoo0O.OooO0O0(c, i));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final int Oooo000(char c) {
        int iOooO0O0 = C3018o0oOoo0O.OooO0O0(c, 10);
        if (iOooO0O0 >= 0) {
            return iOooO0O0;
        }
        throw new IllegalArgumentException("Char " + c + " is not a decimal digit");
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final int Oooo00O(char c, int i) {
        Integer numOooo0 = Oooo0(c, i);
        if (numOooo0 != null) {
            return numOooo0.intValue();
        }
        throw new IllegalArgumentException("Char " + c + " is not a digit in the given radix=" + i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Integer Oooo00o(char c) {
        Integer numValueOf = Integer.valueOf(C3018o0oOoo0O.OooO0O0(c, 10));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    public static final boolean Oooo0O0(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static /* synthetic */ boolean Oooo0OO(char c, char c2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return Oooo0O0(c, c2, z);
    }

    @InterfaceC4629ooOoO0
    public static final String Oooo0o(char c, String str) {
        C4897ooooo0.OooOOOo(str, "other");
        return c + str;
    }

    public static final boolean Oooo0o0(char c) {
        return new C3010o0oOoOOo((char) 55296, (char) 57343).OooOOO0(c);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    public static final String Oooo0oO(char c) {
        return C4956pL.OooO00o(c);
    }
}
