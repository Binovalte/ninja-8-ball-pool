package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4562ooOOOoo {
    public static final C4562ooOOOoo OooO0OO = new C4562ooOOOoo("", null);
    public static final String OooO0Oo = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890_-";
    public final String OooO00o;
    public final OooO00o OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOOoo$OooO00o */
    public enum OooO00o {
        KEY,
        TABLE,
        TABLE_ARRAY
    }

    public C4562ooOOOoo(String str, OooO00o oooO00o) {
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    public static boolean OooO(String str, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        boolean zEndsWith = str.endsWith("]");
        String strTrim = str.substring(1, str.length() - 1).trim();
        if (strTrim.isEmpty() || strTrim.charAt(0) == '.' || strTrim.endsWith(".")) {
            zEndsWith = false;
        }
        if (!zEndsWith) {
            c3278oO0O0Oo0.OooO0OO.OooO0oo(str, c3278oO0O0Oo0.OooO0O0.get());
            return false;
        }
        boolean z = false;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = true;
        for (int i = 0; i < strTrim.length(); i++) {
            char cCharAt = strTrim.charAt(i);
            if (!zEndsWith) {
                break;
            }
            if (O00000.OooO00o(cCharAt)) {
                if (!z2) {
                    zEndsWith = false;
                } else if (z && strTrim.charAt(i - 1) != '\\') {
                    z2 = false;
                    z3 = true;
                    z4 = false;
                } else if (!z) {
                    z = true;
                    z2 = true;
                }
            } else if (z) {
                continue;
            } else {
                if (cCharAt == '.') {
                    if (!z3) {
                        c3278oO0O0Oo0.OooO0OO.OooO0Oo(str, c3278oO0O0Oo0.OooO0O0.get());
                        return false;
                    }
                    z2 = true;
                    z3 = false;
                } else if (Character.isWhitespace(cCharAt)) {
                    char cCharAt2 = strTrim.charAt(i - 1);
                    if (!Character.isWhitespace(cCharAt2) && cCharAt2 != '.') {
                        z2 = true;
                        z3 = true;
                        z4 = false;
                    }
                } else if (!z4 || OooO0Oo.indexOf(cCharAt) <= -1) {
                    zEndsWith = false;
                } else {
                    z2 = false;
                    z3 = true;
                }
                z4 = true;
            }
        }
        if (zEndsWith) {
            return true;
        }
        c3278oO0O0Oo0.OooO0OO.OooO0oo(str, c3278oO0O0Oo0.OooO0O0.get());
        return false;
    }

    public static String OooO00o(String str) {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"' && (i == 0 || str.charAt(i - 1) != '\\')) {
                z = !z;
                sb.append(KC.OooO0O0);
            } else if (z || !Character.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return C1587ew.OooO00o.OooO0oo(sb.toString());
    }

    public static C4562ooOOOoo OooO0O0(String str, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        OooO00o oooO00o;
        boolean zOooO0oo;
        String strTrim = str.trim();
        if (strTrim.startsWith("[[")) {
            oooO00o = OooO00o.TABLE_ARRAY;
            zOooO0oo = OooOO0(strTrim, c3278oO0O0Oo0);
        } else if (strTrim.startsWith("[")) {
            oooO00o = OooO00o.TABLE;
            zOooO0oo = OooO(strTrim, c3278oO0O0Oo0);
        } else {
            oooO00o = OooO00o.KEY;
            zOooO0oo = OooO0oo(strTrim, c3278oO0O0Oo0);
        }
        return !zOooO0oo ? OooO0OO : new C4562ooOOOoo(OooO00o(strTrim), oooO00o);
    }

    public static boolean OooO0oo(String str, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        if (!str.trim().isEmpty()) {
            boolean z = false;
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\"' || (i != 0 && str.charAt(i - 1) == '\\')) {
                    if (z || OooO0Oo.indexOf(cCharAt) != -1) {
                    }
                } else if (z || i <= 0 || str.charAt(i - 1) == '.') {
                    z = !z;
                }
            }
            return true;
        }
        c3278oO0O0Oo0.OooO0OO.OooO0oO(str, c3278oO0O0Oo0.OooO0O0.get());
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    public static boolean OooOO0(String str, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        boolean zEndsWith = str.endsWith("]]");
        String strTrim = str.substring(2, str.length() - 2).trim();
        if (strTrim.isEmpty() || strTrim.charAt(0) == '.' || strTrim.endsWith(".")) {
            zEndsWith = false;
        }
        if (!zEndsWith) {
            c3278oO0O0Oo0.OooO0OO.OooO(str, c3278oO0O0Oo0.OooO0O0.get());
            return false;
        }
        boolean z = false;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = true;
        for (int i = 0; i < strTrim.length(); i++) {
            char cCharAt = strTrim.charAt(i);
            if (!zEndsWith) {
                break;
            }
            if (cCharAt == '\"') {
                if (!z2) {
                    zEndsWith = false;
                } else if (z && strTrim.charAt(i - 1) != '\\') {
                    z2 = false;
                    z3 = true;
                    z4 = false;
                } else if (!z) {
                    z = true;
                    z2 = true;
                }
            } else if (z) {
                continue;
            } else {
                if (cCharAt == '.') {
                    if (!z3) {
                        c3278oO0O0Oo0.OooO0OO.OooO0Oo(str, c3278oO0O0Oo0.OooO0O0.get());
                        return false;
                    }
                    z2 = true;
                    z3 = false;
                } else if (Character.isWhitespace(cCharAt)) {
                    char cCharAt2 = strTrim.charAt(i - 1);
                    if (!Character.isWhitespace(cCharAt2) && cCharAt2 != '.' && cCharAt2 != '\"') {
                        z2 = true;
                        z3 = true;
                        z4 = false;
                    }
                } else if (!z4 || OooO0Oo.indexOf(cCharAt) <= -1) {
                    zEndsWith = false;
                } else {
                    z2 = false;
                    z3 = true;
                }
                z4 = true;
            }
        }
        if (zEndsWith) {
            return true;
        }
        c3278oO0O0Oo0.OooO0OO.OooO(str, c3278oO0O0Oo0.OooO0O0.get());
        return false;
    }

    public String OooO0OO() {
        String str;
        int length;
        int i;
        if (OooO0o0()) {
            return this.OooO00o;
        }
        if (OooO0o()) {
            str = this.OooO00o;
            length = str.length();
            i = 1;
        } else {
            str = this.OooO00o;
            length = str.length();
            i = 2;
        }
        return str.substring(i, length - i);
    }

    public String OooO0Oo() {
        return this.OooO00o;
    }

    public boolean OooO0o() {
        return this.OooO0O0 == OooO00o.TABLE;
    }

    public boolean OooO0o0() {
        return this.OooO0O0 == OooO00o.KEY;
    }

    public boolean OooO0oO() {
        return this.OooO0O0 == OooO00o.TABLE_ARRAY;
    }
}
