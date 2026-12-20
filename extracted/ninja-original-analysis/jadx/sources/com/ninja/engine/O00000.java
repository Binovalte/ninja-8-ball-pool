package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class O00000 {

    public static class OooO00o {
        public final String OooO00o;
        public final int OooO0O0;
        public final String OooO0OO;

        public OooO00o(String str, int i, OooO00o oooO00o) {
            this.OooO00o = str;
            this.OooO0O0 = i;
            if (oooO00o != null) {
                str = str + "." + oooO00o.OooO0OO;
            }
            this.OooO0OO = str;
        }
    }

    public static boolean OooO00o(char c) {
        return c == '\"' || c == '\'';
    }

    public static OooO00o[] OooO0O0(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length() - 1;
        int i = -1;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (length <= -1) {
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt == ']' && z) {
                z2 = true;
            } else if (cCharAt == '[' && z2) {
                i = Integer.parseInt(sb.toString());
                sb = new StringBuilder();
                z = false;
                z2 = false;
            } else {
                if (OooO00o(cCharAt) && (length == 0 || str.charAt(length - 1) != '\\')) {
                    z3 = !z3;
                }
                if (cCharAt != '.' || z3) {
                    sb.insert(0, cCharAt);
                    z = false;
                } else {
                    arrayList.add(0, new OooO00o(sb.toString(), i, arrayList.isEmpty() ? null : (OooO00o) arrayList.get(0)));
                    sb = new StringBuilder();
                    i = -1;
                    z = true;
                }
            }
            length--;
        }
        arrayList.add(0, new OooO00o(sb.toString(), i, arrayList.isEmpty() ? null : (OooO00o) arrayList.get(0)));
        return (OooO00o[]) arrayList.toArray(new OooO00o[0]);
    }
}
