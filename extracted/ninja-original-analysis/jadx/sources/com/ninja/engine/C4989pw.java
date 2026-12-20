package com.ninja.engine;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ninja.engine.pw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nStringsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,829:1\n1174#2,2:830\n1#3:832\n1726#4,3:833\n*S KotlinDebug\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n*L\n73#1:830,2\n624#1:833,3\n*E\n"})
public class C4989pw extends C4930ow {
    @InterfaceC4629ooOoO0
    public static final String o00(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        String strSubstring = str.substring(i);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "Use replaceFirstChar instead.", replaceWith = @InterfaceC0661Il(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }", imports = {}))
    @G
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String o000(@InterfaceC1993ka String str, @InterfaceC1993ka Locale locale) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(locale, "locale");
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb.append(titleCase);
        } else {
            String strSubstring = str.substring(0, 1);
            C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
            C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strSubstring.toUpperCase(locale);
            C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
            sb.append(upperCase);
        }
        String strSubstring2 = str.substring(1);
        C4897ooooo0.OooOOOO(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC4629ooOoO0
    public static final String o0000OoO(StringBuffer stringBuffer) {
        C4897ooooo0.OooOOOo(stringBuffer, "stringBuffer");
        return new String(stringBuffer);
    }

    @InterfaceC4629ooOoO0
    public static final String o0000o(byte[] bArr, int i, int i2, Charset charset) {
        C4897ooooo0.OooOOOo(bArr, "bytes");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new String(bArr, i, i2, charset);
    }

    @InterfaceC4629ooOoO0
    public static final String o0000o0(StringBuilder sb) {
        C4897ooooo0.OooOOOo(sb, "stringBuilder");
        return new String(sb);
    }

    @InterfaceC4629ooOoO0
    public static final String o0000o0O(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "bytes");
        return new String(bArr, C3019o0oOooO.OooO0O0);
    }

    @InterfaceC4629ooOoO0
    public static final String o0000o0o(byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "bytes");
        return new String(bArr, i, i2, C3019o0oOooO.OooO0O0);
    }

    @InterfaceC4629ooOoO0
    public static final String o0000oO0(byte[] bArr, Charset charset) {
        C4897ooooo0.OooOOOo(bArr, "bytes");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new String(bArr, charset);
    }

    @InterfaceC4629ooOoO0
    public static final String o0000oOO(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "chars");
        return new String(cArr);
    }

    @InterfaceC4629ooOoO0
    public static final String o0000oOo(char[] cArr, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "chars");
        return new String(cArr, i, i2);
    }

    @InterfaceC4629ooOoO0
    public static final String o0000oo0(int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "codePoints");
        return new String(iArr, i, i2);
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "Use replaceFirstChar instead.", replaceWith = @InterfaceC0661Il(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }", imports = {"java.util.Locale"}))
    public static final String o0000ooO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        Locale locale = Locale.getDefault();
        C4897ooooo0.OooOOOO(locale, "getDefault(...)");
        return o000(str, locale);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String o000O(@InterfaceC1993ka byte[] bArr, int i, int i2, boolean z) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO00o(i, i2, bArr.length);
        if (!z) {
            return new String(bArr, i, i2 - i, C3019o0oOooO.OooO0O0);
        }
        CharsetDecoder charsetDecoderNewDecoder = C3019o0oOooO.OooO0O0.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i, i2 - i)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.5")
    public static final boolean o000O0(@InterfaceC0687Ja CharSequence charSequence, @InterfaceC0687Ja CharSequence charSequence2) {
        return (!(charSequence instanceof String) || charSequence2 == null) ? C5051qw.o00O0OoO(charSequence, charSequence2) : ((String) charSequence).contentEquals(charSequence2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String o000O00(@InterfaceC1993ka char[] cArr, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO00o(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    @InterfaceC4629ooOoO0
    public static final int o000O000(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return str.codePointAt(i);
    }

    public static /* synthetic */ String o000O00O(char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = cArr.length;
        }
        return o000O00(cArr, i, i2);
    }

    public static /* synthetic */ int o000O0O(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o000Ooo(str, str2, z);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o000O0O0(String str, StringBuffer stringBuffer) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(stringBuffer, "stringBuilder");
        return str.contentEquals(stringBuffer);
    }

    @InterfaceC5048qt(version = "1.5")
    public static final boolean o000O0Oo(@InterfaceC0687Ja CharSequence charSequence, @InterfaceC0687Ja CharSequence charSequence2, boolean z) {
        return z ? C5051qw.o00O0Oo(charSequence, charSequence2) : o000O0(charSequence, charSequence2);
    }

    @InterfaceC4629ooOoO0
    public static final int o000O0o(String str, int i, int i2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return str.codePointCount(i, i2);
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "Use replaceFirstChar instead.", replaceWith = @InterfaceC0661Il(expression = "replaceFirstChar { it.lowercase(Locale.getDefault()) }", imports = {"java.util.Locale"}))
    public static final String o000O0o0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        if (str.length() <= 0 || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase();
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        String strSubstring2 = str.substring(1);
        C4897ooooo0.OooOOOO(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        return sb.toString();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "Use replaceFirstChar instead.", replaceWith = @InterfaceC0661Il(expression = "replaceFirstChar { it.lowercase(locale) }", imports = {}))
    @G
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String o000O0oO(@InterfaceC1993ka String str, @InterfaceC1993ka Locale locale) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(locale, "locale");
        if (str.length() <= 0 || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        String strSubstring2 = str.substring(1);
        C4897ooooo0.OooOOOO(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        return sb.toString();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String o000O0oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return new String(bArr, C3019o0oOooO.OooO0O0);
    }

    public static /* synthetic */ String o000OO00(byte[] bArr, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o000O(bArr, i, i2, z);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o000OO0O(String str, CharSequence charSequence) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "charSequence");
        return str.contentEquals(charSequence);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final byte[] o000OO0o(@InterfaceC1993ka String str, int i, int i2, boolean z) throws CharacterCodingException {
        C4897ooooo0.OooOOOo(str, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO00o(i, i2, str.length());
        if (!z) {
            String strSubstring = str.substring(i, i2);
            C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
            Charset charset = C3019o0oOooO.OooO0O0;
            C4897ooooo0.OooOOO(strSubstring, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = strSubstring.getBytes(charset);
            C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
            return bytes;
        }
        CharsetEncoder charsetEncoderNewEncoder = C3019o0oOooO.OooO0O0.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, i, i2));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            C4897ooooo0.OooOOO0(bArrArray);
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                C4897ooooo0.OooOOO0(bArrArray2);
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public static /* synthetic */ byte[] o000OOO(String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return o000OO0o(str, i, i2, z);
    }

    public static final boolean o000OOo0(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, boolean z) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "suffix");
        return !z ? str.endsWith(str2) : o000o0Oo(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean o000OOoO(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o000OOo0(str, str2, z);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o000Oo(Zv zv, Locale locale, String str, Object... objArr) {
        C4897ooooo0.OooOOOo(zv, "<this>");
        C4897ooooo0.OooOOOo(str, "format");
        C4897ooooo0.OooOOOo(objArr, "args");
        String str2 = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        C4897ooooo0.OooOOOO(str2, "format(...)");
        return str2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final String o000Oo0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return new String(cArr);
    }

    public static final boolean o000Oo00(@InterfaceC0687Ja String str, @InterfaceC0687Ja String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean o000Oo0O(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o000Oo00(str, str2, z);
    }

    @InterfaceC4629ooOoO0
    public static final String o000Oo0o(Zv zv, String str, Object... objArr) {
        C4897ooooo0.OooOOOo(zv, "<this>");
        C4897ooooo0.OooOOOo(str, "format");
        C4897ooooo0.OooOOOo(objArr, "args");
        String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
        C4897ooooo0.OooOOOO(str2, "format(...)");
        return str2;
    }

    @InterfaceC4629ooOoO0
    public static final int o000OoO(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return str.codePointBefore(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final String o000OoOO(String str, Locale locale, Object... objArr) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(objArr, "args");
        String str2 = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        C4897ooooo0.OooOOOO(str2, "format(...)");
        return str2;
    }

    @InterfaceC4629ooOoO0
    public static final String o000OoOo(String str, Object... objArr) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(objArr, "args");
        String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
        C4897ooooo0.OooOOOO(str2, "format(...)");
        return str2;
    }

    public static final int o000Ooo(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, boolean z) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "other");
        return z ? str.compareToIgnoreCase(str2) : str.compareTo(str2);
    }

    @InterfaceC1993ka
    public static final Comparator<String> o000Ooo0(@InterfaceC1993ka Zv zv) {
        C4897ooooo0.OooOOOo(zv, "<this>");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        C4897ooooo0.OooOOOO(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    @InterfaceC4629ooOoO0
    public static final String o000OooO(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        String strIntern = str.intern();
        C4897ooooo0.OooOOOO(strIntern, "intern(...)");
        return strIntern;
    }

    public static boolean o000Oooo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable iterableO00O0oOo = C5051qw.o00O0oOo(charSequence);
            if (!(iterableO00O0oOo instanceof Collection) || !((Collection) iterableO00O0oOo).isEmpty()) {
                Iterator it = iterableO00O0oOo.iterator();
                while (it.hasNext()) {
                    if (!C3018o0oOoo0O.OooOOo(charSequence.charAt(((AbstractC4652ooOoOOoO) it).OooO0O0()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final String o000o00(String str, Locale locale) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(locale, "locale");
        String lowerCase = str.toLowerCase(locale);
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final String o000o000(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC4629ooOoO0
    public static final int o000o00O(String str, char c, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return str.indexOf(c, i);
    }

    @InterfaceC4629ooOoO0
    public static final int o000o00o(String str, String str2, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "str");
        return str.indexOf(str2, i);
    }

    @InterfaceC4629ooOoO0
    public static final int o000o0O(String str, int i, int i2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return str.offsetByCodePoints(i, i2);
    }

    @InterfaceC4629ooOoO0
    public static final int o000o0O0(String str, String str2, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "str");
        return str.lastIndexOf(str2, i);
    }

    public static final boolean o000o0OO(@InterfaceC1993ka CharSequence charSequence, int i, @InterfaceC1993ka CharSequence charSequence2, int i2, int i3, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "other");
        return ((charSequence instanceof String) && (charSequence2 instanceof String)) ? o000o0Oo((String) charSequence, i, (String) charSequence2, i2, i3, z) : C5051qw.o00Oo(charSequence, i, charSequence2, i2, i3, z);
    }

    public static boolean o000o0Oo(@InterfaceC1993ka String str, int i, @InterfaceC1993ka String str2, int i2, int i3, boolean z) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    @InterfaceC1993ka
    public static String o000o0oO(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i];
            for (int i2 = 0; i2 < i; i2++) {
                cArr[i2] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, i).iterator();
        while (it.hasNext()) {
            it.OooO0O0();
            sb.append(charSequence);
        }
        String string = sb.toString();
        C4897ooooo0.OooOOO0(string);
        return string;
    }

    @InterfaceC1993ka
    public static final String o000o0oo(@InterfaceC1993ka String str, char c, char c2, boolean z) {
        String string;
        String str2;
        C4897ooooo0.OooOOOo(str, "<this>");
        if (z) {
            StringBuilder sb = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (C3015o0oOoo.Oooo0O0(cCharAt, c, z)) {
                    cCharAt = c2;
                }
                sb.append(cCharAt);
            }
            string = sb.toString();
            str2 = "toString(...)";
        } else {
            string = str.replace(c, c2);
            str2 = "replace(...)";
        }
        C4897ooooo0.OooOOOO(string, str2);
        return string;
    }

    @InterfaceC1993ka
    public static final String o000oOoo(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3, boolean z) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "oldValue");
        C4897ooooo0.OooOOOo(str3, "newValue");
        int i = 0;
        int iO00OO00O = C5051qw.o00OO00O(str, str2, 0, z);
        if (iO00OO00O < 0) {
            return str;
        }
        int length = str2.length();
        int iOooOo0 = C0555Ek.OooOo0(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iO00OO00O);
            sb.append(str3);
            i = iO00OO00O + length;
            if (iO00OO00O >= str.length()) {
                break;
            }
            iO00OO00O = C5051qw.o00OO00O(str, str2, iO00OO00O + iOooOo0, z);
        } while (iO00OO00O > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String o000oo(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return o000oo0O(str, c, c2, z);
    }

    public static /* synthetic */ String o000oo0(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return o000oOoo(str, str2, str3, z);
    }

    public static /* synthetic */ String o000oo00(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return o000o0oo(str, c, c2, z);
    }

    @InterfaceC1993ka
    public static final String o000oo0O(@InterfaceC1993ka String str, char c, char c2, boolean z) {
        C4897ooooo0.OooOOOo(str, "<this>");
        int iO00OO0O0 = C5051qw.o00OO0O0(str, c, 0, z, 2, null);
        return iO00OO0O0 < 0 ? str : C5051qw.o00o00oo(str, iO00OO0O0, iO00OO0O0 + 1, String.valueOf(c2)).toString();
    }

    @InterfaceC1993ka
    public static final String o000oo0o(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3, boolean z) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "oldValue");
        C4897ooooo0.OooOOOo(str3, "newValue");
        int iO00OO0O = C5051qw.o00OO0O(str, str2, 0, z, 2, null);
        return iO00OO0O < 0 ? str : C5051qw.o00o00oo(str, iO00OO0O, str2.length() + iO00OO0O, str3).toString();
    }

    @InterfaceC1993ka
    public static final List<String> o000ooO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Pattern pattern, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(pattern, "regex");
        C5051qw.o00o0O0O(i);
        if (i == 0) {
            i = -1;
        }
        String[] strArrSplit = pattern.split(charSequence, i);
        C4897ooooo0.OooOOOO(strArrSplit, "split(...)");
        return C2602o0O000o0.OooOo00(strArrSplit);
    }

    public static /* synthetic */ String o000ooO0(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return o000oo0o(str, str2, str3, z);
    }

    public static /* synthetic */ List o000ooOO(CharSequence charSequence, Pattern pattern, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return o000ooO(charSequence, pattern, i);
    }

    public static final boolean o000ooo(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, boolean z) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "prefix");
        return !z ? str.startsWith(str2) : o000o0Oo(str, 0, str2, 0, str2.length(), z);
    }

    public static final boolean o000ooo0(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, int i, boolean z) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "prefix");
        return !z ? str.startsWith(str2, i) : o000o0Oo(str, i, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean o000oooO(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o000ooo0(str, str2, i, z);
    }

    public static /* synthetic */ boolean o000oooo(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o000ooo(str, str2, z);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final String o00O0(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        String upperCase = str.toUpperCase(Locale.ROOT);
        C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @InterfaceC4629ooOoO0
    public static final char[] o00O00(String str, char[] cArr, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(cArr, "destination");
        str.getChars(i2, i3, cArr, i);
        return cArr;
    }

    @InterfaceC4629ooOoO0
    public static final char[] o00O000(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        char[] charArray = str.toCharArray();
        C4897ooooo0.OooOOOO(charArray, "toCharArray(...)");
        return charArray;
    }

    @InterfaceC4629ooOoO0
    public static final String o00O0000(String str, int i, int i2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        String strSubstring = str.substring(i, i2);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final char[] o00O000o(@InterfaceC1993ka String str, int i, int i2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO00o(i, i2, str.length());
        char[] cArr = new char[i2 - i];
        str.getChars(i, i2, cArr, 0);
        return cArr;
    }

    public static /* synthetic */ char[] o00O00O(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return o00O000o(str, i, i2);
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use lowercase() instead.", replaceWith = @InterfaceC0661Il(expression = "lowercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @InterfaceC4629ooOoO0
    public static final String o00O00OO(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        String lowerCase = str.toLowerCase();
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use lowercase() instead.", replaceWith = @InterfaceC0661Il(expression = "lowercase(locale)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final String o00O00Oo(String str, Locale locale) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(locale, "locale");
        String lowerCase = str.toLowerCase(locale);
        C4897ooooo0.OooOOOO(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static /* synthetic */ Pattern o00O00o(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        C4897ooooo0.OooOOOo(str, "<this>");
        Pattern patternCompile = Pattern.compile(str, i);
        C4897ooooo0.OooOOOO(patternCompile, "compile(...)");
        return patternCompile;
    }

    @InterfaceC4629ooOoO0
    public static final Pattern o00O00o0(String str, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        Pattern patternCompile = Pattern.compile(str, i);
        C4897ooooo0.OooOOOO(patternCompile, "compile(...)");
        return patternCompile;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use uppercase() instead.", replaceWith = @InterfaceC0661Il(expression = "uppercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @InterfaceC4629ooOoO0
    public static final String o00O00oO(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        String upperCase = str.toUpperCase();
        C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final String o00O0O00(String str, Locale locale) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(locale, "locale");
        String upperCase = str.toUpperCase(locale);
        C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static /* synthetic */ byte[] o00oOoo(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
        return bytes;
    }

    @InterfaceC4629ooOoO0
    public static final byte[] o0O0ooO(String str, Charset charset) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
        return bytes;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final byte[] o0OoO0o(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        byte[] bytes = str.getBytes(C3019o0oOooO.OooO0O0);
        C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
        return bytes;
    }

    public static /* synthetic */ char[] oOO00O(String str, char[] cArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = str.length();
        }
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(cArr, "destination");
        str.getChars(i2, i3, cArr, i);
        return cArr;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use uppercase() instead.", replaceWith = @InterfaceC0661Il(expression = "uppercase(locale)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final String oo00o(String str, Locale locale) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(locale, "locale");
        String upperCase = str.toUpperCase(locale);
        C4897ooooo0.OooOOOO(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @InterfaceC4629ooOoO0
    public static final int oooo00o(String str, char c, int i) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return str.lastIndexOf(c, i);
    }
}
