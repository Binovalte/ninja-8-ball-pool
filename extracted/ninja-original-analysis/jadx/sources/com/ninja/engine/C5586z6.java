package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.z6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5586z6 {
    @InterfaceC0711Ka
    public static String OooO00o(@InterfaceC0711Ka String str, @InterfaceC1485da String[] strArr) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("/");
        for (String str2 : strArr) {
            if (OooO0o0(strArrSplit, str2.split("/"))) {
                return str2;
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public static String OooO0O0(@InterfaceC0711Ka String[] strArr, @InterfaceC1485da String str) {
        if (strArr == null) {
            return null;
        }
        String[] strArrSplit = str.split("/");
        for (String str2 : strArr) {
            if (OooO0o0(str2.split("/"), strArrSplit)) {
                return str2;
            }
        }
        return null;
    }

    public static boolean OooO0OO(@InterfaceC0711Ka String str, @InterfaceC1485da String str2) {
        if (str == null) {
            return false;
        }
        return OooO0o0(str.split("/"), str2.split("/"));
    }

    @InterfaceC1485da
    public static String[] OooO0Oo(@InterfaceC0711Ka String[] strArr, @InterfaceC1485da String str) {
        if (strArr == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("/");
        for (String str2 : strArr) {
            if (OooO0o0(str2.split("/"), strArrSplit)) {
                arrayList.add(str2);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean OooO0o0(@InterfaceC1485da String[] strArr, @InterfaceC1485da String[] strArr2) {
        if (strArr2.length != 2) {
            throw new IllegalArgumentException("Ill-formatted MIME type filter. Must be type/subtype.");
        }
        if (strArr2[0].isEmpty() || strArr2[1].isEmpty()) {
            throw new IllegalArgumentException("Ill-formatted MIME type filter. Type or subtype empty.");
        }
        if (strArr.length != 2) {
            return false;
        }
        if ("*".equals(strArr2[0]) || strArr2[0].equals(strArr[0])) {
            return "*".equals(strArr2[1]) || strArr2[1].equals(strArr[1]);
        }
        return false;
    }
}
