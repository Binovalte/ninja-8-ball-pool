package com.ninja.engine;

import com.google.android.material.timepicker.ChipTextInputComboView;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.ninja.engine.ooOOO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4536ooOOO0O {
    public static final String OooO00o = "UTC";
    public static final TimeZone OooO0O0 = TimeZone.getTimeZone("UTC");

    public static boolean OooO00o(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    public static String OooO0O0(Date date) {
        return OooO0Oo(date, false, OooO0O0);
    }

    public static String OooO0OO(Date date, boolean z) {
        return OooO0Oo(date, z, OooO0O0);
    }

    public static String OooO0Oo(Date date, boolean z, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(19 + (z ? 4 : 0) + (timeZone.getRawOffset() == 0 ? 1 : 6));
        OooO0o(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        OooO0o(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        OooO0o(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        OooO0o(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        OooO0o(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        OooO0o(sb, gregorianCalendar.get(13), 2);
        if (z) {
            sb.append('.');
            OooO0o(sb, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i = offset / 60000;
            int iAbs = Math.abs(i / 60);
            int iAbs2 = Math.abs(i % 60);
            sb.append(offset >= 0 ? '+' : '-');
            OooO0o(sb, iAbs, 2);
            sb.append(':');
            OooO0o(sb, iAbs2, 2);
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }

    public static void OooO0o(StringBuilder sb, int i, int i2) {
        String string = Integer.toString(i);
        for (int length = i2 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }

    public static int OooO0o0(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return i;
            }
            i++;
        }
        return str.length();
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f3  */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x01d3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x01f3, please report this as an issue */
    public static Date OooO0oO(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        String message;
        int i;
        int i2;
        int i3;
        int iOooO0oo;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i4 = index + 4;
            int iOooO0oo2 = OooO0oo(str, index, i4);
            if (OooO00o(str, i4, '-')) {
                i4 = index + 5;
            }
            int i5 = i4 + 2;
            int iOooO0oo3 = OooO0oo(str, i4, i5);
            if (OooO00o(str, i5, '-')) {
                i5 = i4 + 3;
            }
            int i6 = i5 + 2;
            int iOooO0oo4 = OooO0oo(str, i5, i6);
            boolean zOooO00o = OooO00o(str, i6, 'T');
            if (!zOooO00o && str.length() <= i6) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iOooO0oo2, iOooO0oo3 - 1, iOooO0oo4);
                parsePosition.setIndex(i6);
                return gregorianCalendar.getTime();
            }
            if (zOooO00o) {
                int i7 = i5 + 5;
                int iOooO0oo5 = OooO0oo(str, i5 + 3, i7);
                if (OooO00o(str, i7, ':')) {
                    i7 = i5 + 6;
                }
                int i8 = i7 + 2;
                int iOooO0oo6 = OooO0oo(str, i7, i8);
                if (OooO00o(str, i8, ':')) {
                    i8 = i7 + 3;
                }
                if (str.length() <= i8 || (cCharAt = str.charAt(i8)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i2 = iOooO0oo6;
                    i3 = 0;
                    iOooO0oo = 0;
                    i6 = i8;
                    i = iOooO0oo5;
                } else {
                    int i9 = i8 + 2;
                    iOooO0oo = OooO0oo(str, i8, i9);
                    if (iOooO0oo > 59 && iOooO0oo < 63) {
                        iOooO0oo = 59;
                    }
                    if (OooO00o(str, i9, '.')) {
                        int i10 = i8 + 3;
                        int iOooO0o0 = OooO0o0(str, i8 + 4);
                        int iMin = Math.min(iOooO0o0, i8 + 6);
                        int iOooO0oo7 = OooO0oo(str, i10, iMin);
                        int i11 = iMin - i10;
                        if (i11 == 1) {
                            iOooO0oo7 *= 100;
                        } else if (i11 == 2) {
                            iOooO0oo7 *= 10;
                        }
                        i = iOooO0oo5;
                        i6 = iOooO0o0;
                        i2 = iOooO0oo6;
                        i3 = iOooO0oo7;
                    } else {
                        i = iOooO0oo5;
                        i6 = i9;
                        i2 = iOooO0oo6;
                        i3 = 0;
                    }
                }
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
                iOooO0oo = 0;
            }
            if (str.length() <= i6) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 == 'Z') {
                timeZone = OooO0O0;
                length = i6 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i6);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + ChipTextInputComboView.OooO0O0.OooOo00;
                }
                length = i6 + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = OooO0O0;
                } else {
                    String str3 = "GMT" + strSubstring;
                    TimeZone timeZone2 = TimeZone.getTimeZone(str3);
                    String id = timeZone2.getID();
                    if (!id.equals(str3) && !id.replace(":", "").equals(str3)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone2.getID());
                    }
                    timeZone = timeZone2;
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, iOooO0oo2);
            gregorianCalendar2.set(2, iOooO0oo3 - 1);
            gregorianCalendar2.set(5, iOooO0oo4);
            gregorianCalendar2.set(11, i);
            gregorianCalendar2.set(12, i2);
            gregorianCalendar2.set(13, iOooO0oo);
            gregorianCalendar2.set(14, i3);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (IndexOutOfBoundsException e) {
            e = e;
            if (str == null) {
                str2 = null;
            } else {
                str2 = KC.OooO0O0 + str + "'";
            }
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = C5333v7.OooO0OO + e.getClass().getName() + C5333v7.OooO0Oo;
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (NumberFormatException e2) {
            e = e2;
            if (str == null) {
                str2 = null;
            } else {
                str2 = KC.OooO0O0 + str + "'";
            }
            message = e.getMessage();
            if (message != null) {
                message = C5333v7.OooO0OO + e.getClass().getName() + C5333v7.OooO0Oo;
            } else {
                message = C5333v7.OooO0OO + e.getClass().getName() + C5333v7.OooO0Oo;
            }
            ParseException parseException2 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (IllegalArgumentException e3) {
            e = e3;
            if (str == null) {
                str2 = null;
            } else {
                str2 = KC.OooO0O0 + str + "'";
            }
            message = e.getMessage();
            if (message != null) {
                message = C5333v7.OooO0OO + e.getClass().getName() + C5333v7.OooO0Oo;
            } else {
                message = C5333v7.OooO0OO + e.getClass().getName() + C5333v7.OooO0Oo;
            }
            ParseException parseException3 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException3.initCause(e);
            throw parseException3;
        }
    }

    public static int OooO0oo(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = -iDigit;
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int i5 = i4 + 1;
            int iDigit2 = Character.digit(str.charAt(i4), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = (i3 * 10) - iDigit2;
            i4 = i5;
        }
        return -i3;
    }
}
