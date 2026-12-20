package com.ninja.engine;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.ninja.engine.oO0oOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C3424oO0oOooo {
    @Deprecated
    public static String[] OooO00o(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    @Deprecated
    public static String OooO0O0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return C5333v7.OooO0OO + str + ") AND (" + str2 + C5333v7.OooO0Oo;
    }
}
