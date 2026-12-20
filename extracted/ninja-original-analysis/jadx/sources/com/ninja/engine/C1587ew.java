package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.net.URI;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ninja.engine.ew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1587ew implements BF, DF {
    public static final C1587ew OooO00o = new C1587ew();
    public static final Pattern OooO0O0 = Pattern.compile("\\\\[uU](.{4})");
    public static final String[] OooO0OO;

    static {
        String[] strArr = new String[93];
        OooO0OO = strArr;
        strArr[8] = "\\b";
        strArr[9] = "\\t";
        strArr[10] = "\\n";
        strArr[12] = "\\f";
        strArr[13] = "\\r";
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
    }

    @Override // com.ninja.engine.DF
    public void OooO00o(Object obj, C2046lK c2046lK) {
        c2046lK.OooOO0(KC.OooO0O0);
        OooO0o(obj.toString(), c2046lK);
        c2046lK.OooOO0(KC.OooO0O0);
    }

    @Override // com.ninja.engine.BF
    public Object OooO0O0(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        int iIncrementAndGet2 = atomicInteger.get();
        while (true) {
            if (iIncrementAndGet2 >= str.length()) {
                iIncrementAndGet2 = -1;
                break;
            }
            if (str.charAt(iIncrementAndGet2) == '\"' && str.charAt(iIncrementAndGet2 - 1) != '\\') {
                break;
            }
            iIncrementAndGet2 = atomicInteger.incrementAndGet();
        }
        if (iIncrementAndGet2 == -1) {
            C1362bn.OooO00o oooO00o = new C1362bn.OooO00o();
            oooO00o.OooOOO(c3278oO0O0Oo0.OooO00o.OooO0Oo(), str.substring(iIncrementAndGet - 1), c3278oO0O0Oo0.OooO0O0.get());
            return oooO00o;
        }
        String strSubstring = str.substring(iIncrementAndGet, iIncrementAndGet2);
        String strOooO0oO = OooO0oO(OooO0oo(strSubstring));
        if (strOooO0oO != null) {
            return strOooO0oO;
        }
        C1362bn.OooO00o oooO00o2 = new C1362bn.OooO00o();
        oooO00o2.OooOO0O(c3278oO0O0Oo0.OooO00o.OooO0Oo(), strSubstring, c3278oO0O0Oo0.OooO0O0.get());
        return oooO00o2;
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0OO() {
        return true;
    }

    @Override // com.ninja.engine.BF
    public boolean OooO0Oo(String str) {
        return str.startsWith("\"");
    }

    public final void OooO0o(String str, C2046lK c2046lK) {
        String str2;
        for (int i = 0; i < str.length(); i++) {
            int iCodePointAt = str.codePointAt(i);
            String[] strArr = OooO0OO;
            if (iCodePointAt >= strArr.length || (str2 = strArr[iCodePointAt]) == null) {
                c2046lK.OooOO0(str.charAt(i));
            } else {
                c2046lK.OooOO0O(str2);
            }
        }
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0o0(Object obj) {
        return (obj instanceof String) || (obj instanceof Character) || (obj instanceof URL) || (obj instanceof URI) || (obj instanceof Enum);
    }

    public String OooO0oO(String str) {
        int i = 0;
        while (i < str.length() - 1) {
            char cCharAt = str.charAt(i);
            int i2 = i + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt == '\\' && cCharAt2 == '\\') {
                i = i2;
            } else if (cCharAt == '\\' && cCharAt2 != 'b' && cCharAt2 != 'f' && cCharAt2 != 'n' && cCharAt2 != 't' && cCharAt2 != 'r' && cCharAt2 != '\"' && cCharAt2 != '\\') {
                return null;
            }
            i++;
        }
        return str.replace("\\n", ShellUtils.COMMAND_LINE_END).replace("\\\"", "\"").replace("\\t", "\t").replace("\\r", "\r").replace("\\\\", "\\").replace("\\/", "/").replace("\\b", "\b").replace("\\f", "\f");
    }

    public String OooO0oo(String str) {
        Matcher matcher = OooO0O0.matcher(str);
        while (matcher.find()) {
            str = str.replace(matcher.group(), new String(Character.toChars(Integer.parseInt(matcher.group(1), 16))));
        }
        return str;
    }

    public String toString() {
        return InterfaceC1967kC.OooO0O0.OooO0o0;
    }
}
