package com.ninja.engine;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ninja.engine.oO0oo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3433oO0oo0Oo implements BF, DF {
    public static final C3433oO0oo0Oo OooO00o = new C3433oO0oo0Oo();
    public static final C3433oO0oo0Oo OooO0O0 = new OooO0O0();
    public static final Pattern OooO0OO = Pattern.compile("(\\d{4}-[0-1][0-9]-[0-3][0-9]T[0-2][0-9]:[0-5][0-9]:[0-5][0-9])(\\.\\d*)?(Z|(?:[+\\-]\\d{2}:\\d{2}))(.*)");

    /* JADX INFO: renamed from: com.ninja.engine.oO0oo0Oo$OooO0O0 */
    public static class OooO0O0 extends C3433oO0oo0Oo {
        public OooO0O0() {
            super();
        }

        @Override // com.ninja.engine.C3433oO0oo0Oo
        public String OooO() {
            return "yyyy-MM-dd'T'HH:mm:ssZ";
        }

        @Override // com.ninja.engine.C3433oO0oo0Oo, com.ninja.engine.DF
        public void OooO00o(Object obj, C2046lK c2046lK) {
            String strSubstring = OooO0oO(c2046lK.OooO0OO()).format(obj);
            if (!"UTC".equals(c2046lK.OooO0OO().OooO00o().getID())) {
                int length = strSubstring.length() - 2;
                c2046lK = c2046lK.OooOO0O(strSubstring.substring(0, length)).OooOO0(':');
                strSubstring = strSubstring.substring(length);
            }
            c2046lK.OooOO0O(strSubstring);
        }

        @Override // com.ninja.engine.C3433oO0oo0Oo
        public String OooO0oo() {
            return "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
        }
    }

    public C3433oO0oo0Oo() {
    }

    public String OooO() {
        return "yyyy-MM-dd'T'HH:mm:ssXXX";
    }

    @Override // com.ninja.engine.DF
    public void OooO00o(Object obj, C2046lK c2046lK) {
        c2046lK.OooOO0O(OooO0oO(c2046lK.OooO0OO()).format(obj));
    }

    @Override // com.ninja.engine.BF
    public Object OooO0O0(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        C1362bn.OooO00o oooO00o;
        StringBuilder sb = new StringBuilder();
        int iIncrementAndGet = atomicInteger.get();
        while (iIncrementAndGet < str.length()) {
            char cCharAt = str.charAt(iIncrementAndGet);
            if (!Character.isDigit(cCharAt) && cCharAt != '-' && cCharAt != '+' && cCharAt != ':' && cCharAt != '.' && cCharAt != 'T' && cCharAt != 'Z') {
                atomicInteger.decrementAndGet();
                break;
            }
            sb.append(cCharAt);
            iIncrementAndGet = atomicInteger.incrementAndGet();
        }
        String string = sb.toString();
        Matcher matcher = OooO0OO.matcher(string);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(3);
            String strGroup3 = matcher.group(2);
            String str2 = "yyyy-MM-dd'T'HH:mm:ss";
            if (strGroup3 != null && !strGroup3.isEmpty()) {
                str2 = "yyyy-MM-dd'T'HH:mm:ss.SSS";
                strGroup = strGroup + strGroup3;
            }
            String str3 = str2 + "Z";
            if ("Z".equals(strGroup2)) {
                strGroup = strGroup + "+0000";
            } else if (strGroup2.contains(":")) {
                strGroup = strGroup + strGroup2.replace(":", "");
            }
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str3);
                simpleDateFormat.setLenient(false);
                return simpleDateFormat.parse(strGroup);
            } catch (Exception unused) {
                oooO00o = new C1362bn.OooO00o();
            }
        } else {
            oooO00o = new C1362bn.OooO00o();
        }
        oooO00o.OooOO0O(c3278oO0O0Oo0.OooO00o.OooO0Oo(), string, c3278oO0O0Oo0.OooO0O0.get());
        return oooO00o;
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0OO() {
        return true;
    }

    @Override // com.ninja.engine.BF
    public boolean OooO0Oo(String str) {
        if (str.length() < 5) {
            return false;
        }
        for (int i = 0; i < 5; i++) {
            char cCharAt = str.charAt(i);
            if (i < 4) {
                if (!Character.isDigit(cCharAt)) {
                    return false;
                }
            } else if (cCharAt != '-') {
                return false;
            }
        }
        return true;
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0o0(Object obj) {
        return obj instanceof Date;
    }

    public final DateFormat OooO0oO(C3423oO0oOooO c3423oO0oOooO) {
        String strOooO0oo;
        boolean zEquals = "UTC".equals(c3423oO0oOooO.OooO00o().getID());
        if (zEquals && c3423oO0oOooO.OooO0O0()) {
            strOooO0oo = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
        } else if (zEquals) {
            strOooO0oo = "yyyy-MM-dd'T'HH:mm:ss'Z'";
        } else {
            strOooO0oo = c3423oO0oOooO.OooO0O0() ? OooO0oo() : OooO();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strOooO0oo);
        simpleDateFormat.setTimeZone(c3423oO0oOooO.OooO00o());
        return simpleDateFormat;
    }

    public String OooO0oo() {
        return "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
    }

    public String toString() {
        return "datetime";
    }
}
