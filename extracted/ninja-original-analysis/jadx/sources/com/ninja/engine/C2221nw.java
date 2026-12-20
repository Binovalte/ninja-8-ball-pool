package com.ninja.engine;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

/* JADX INFO: renamed from: com.ninja.engine.nw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nStringNumberConversionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringNumberConversionsJVM.kt\nkotlin/text/StringsKt__StringNumberConversionsJVMKt\n*L\n1#1,274:1\n265#1,7:275\n265#1,7:282\n265#1,7:289\n265#1,7:296\n*S KotlinDebug\n*F\n+ 1 StringNumberConversionsJVM.kt\nkotlin/text/StringsKt__StringNumberConversionsJVMKt\n*L\n142#1:275,7\n149#1:282,7\n229#1:289,7\n240#1:296,7\n*E\n"})
public class C2221nw extends C2152mw {
    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final short o0000(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Short.parseShort(str, C3018o0oOoo0O.OooO00o(i));
    }

    @InterfaceC4629ooOoO0
    public static final double o00000(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Double.parseDouble(str);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean o000000(String str) {
        return Boolean.parseBoolean(str);
    }

    @InterfaceC4629ooOoO0
    public static final byte o000000O(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Byte.parseByte(str);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final byte o000000o(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Byte.parseByte(str, C3018o0oOoo0O.OooO00o(i));
    }

    @InterfaceC4629ooOoO0
    public static final float o00000O(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Float.parseFloat(str);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Double o00000O0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        try {
            if (C0985Qo.OooO0O0.OooOO0O(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC0687Ja
    public static final Float o00000OO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        try {
            if (C0985Qo.OooO0O0.OooOO0O(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @InterfaceC4629ooOoO0
    public static final int o00000Oo(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Integer.parseInt(str);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final int o00000o0(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Integer.parseInt(str, C3018o0oOoo0O.OooO00o(i));
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final long o00000oO(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Long.parseLong(str, C3018o0oOoo0O.OooO00o(i));
    }

    @InterfaceC4629ooOoO0
    public static final short o00000oo(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Short.parseShort(str);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final String o0000O0(short s, int i) {
        String string = Integer.toString(s, C3018o0oOoo0O.OooO00o(i));
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final String o0000O00(byte b, int i) {
        String string = Integer.toString(b, C3018o0oOoo0O.OooO00o(i));
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC4629ooOoO0
    public static final long o0000Ooo(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return Long.parseLong(str);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final String o0000oO(long j, int i) {
        String string = Long.toString(j, C3018o0oOoo0O.OooO00o(i));
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4629ooOoO0
    public static final String o0000oo(int i, int i2) {
        String string = Integer.toString(i, C3018o0oOoo0O.OooO00o(i2));
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC0687Ja
    public static final BigInteger o000OOo(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C3018o0oOoo0O.OooO00o(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (length != 1) {
            for (int i2 = str.charAt(0) == '-' ? 1 : 0; i2 < length; i2++) {
                if (C3018o0oOoo0O.OooO0O0(str.charAt(i2), i) < 0) {
                    return null;
                }
            }
        } else if (C3018o0oOoo0O.OooO0O0(str.charAt(0), i) < 0) {
            return null;
        }
        return new BigInteger(str, C3018o0oOoo0O.OooO00o(i));
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC0687Ja
    public static final BigInteger o0O0O00(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o000OOo(str, 10);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigInteger o0OO00O(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return new BigInteger(str);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC0687Ja
    public static final BigDecimal o0OOO0o(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        try {
            if (C0985Qo.OooO0O0.OooOO0O(str)) {
                return new BigDecimal(str);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC0687Ja
    public static final BigDecimal o0Oo0oo(@InterfaceC1993ka String str, @InterfaceC1993ka MathContext mathContext) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(mathContext, "mathContext");
        try {
            if (C0985Qo.OooO0O0.OooOO0O(str)) {
                return new BigDecimal(str, mathContext);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static final <T> T o0ooOO0(String str, InterfaceC4234oo0OO00<? super String, ? extends T> interfaceC4234oo0OO00) {
        try {
            if (C0985Qo.OooO0O0.OooOO0O(str)) {
                return interfaceC4234oo0OO00.OooOoO(str);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal o0ooOOo(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return new BigDecimal(str);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal o0ooOoO(String str, MathContext mathContext) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(mathContext, "mathContext");
        return new BigDecimal(str, mathContext);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigInteger oo0o0Oo(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return new BigInteger(str, C3018o0oOoo0O.OooO00o(i));
    }
}
