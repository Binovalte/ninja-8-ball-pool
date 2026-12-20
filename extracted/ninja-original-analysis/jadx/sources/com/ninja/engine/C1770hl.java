package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1770hl {
    public String OooO00o;
    public float OooO0O0;
    public float OooO0OO;
    public float OooO0Oo;

    public C1770hl(String str) {
        this.OooO0O0 = Float.NaN;
        this.OooO0OO = Float.NaN;
        this.OooO0Oo = Float.NaN;
        this.OooO00o = str;
    }

    public static void OooO00o(String str, ArrayList<C1770hl> arrayList) {
        Object obj;
        if (str == null || str.length() == 0) {
            return;
        }
        Object[] objArr = new Object[4];
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != ' ' && cCharAt != '\'') {
                if (cCharAt == ',') {
                    if (i < 3) {
                        objArr[i] = sb.toString();
                        sb.setLength(0);
                        i++;
                    }
                    if (i2 == 1 && (obj = objArr[0]) != null) {
                        arrayList.add(new C1770hl(obj.toString()));
                        objArr[0] = null;
                        i = 0;
                    }
                } else if (cCharAt == '[') {
                    i2++;
                } else if (cCharAt != ']') {
                    sb.append(cCharAt);
                } else if (i2 > 0) {
                    i2--;
                    objArr[i] = sb.toString();
                    sb.setLength(0);
                    Object obj2 = objArr[0];
                    if (obj2 != null) {
                        arrayList.add(new C1770hl(obj2.toString(), OooO0o(objArr[1]), OooO0o(objArr[2]), OooO0o(objArr[3])));
                        Arrays.fill(objArr, (Object) null);
                        i = 0;
                    }
                }
            }
        }
    }

    public static float OooO0o(Object obj) {
        try {
            return Float.parseFloat(obj.toString());
        } catch (Exception unused) {
            return Float.NaN;
        }
    }

    public static C1770hl OooO0oO(String str) {
        String[] strArrSplit = str.replaceAll("[\\[\\]\\']", "").split(",");
        if (strArrSplit.length == 0) {
            return null;
        }
        Object[] objArr = new Object[4];
        for (int i = 0; i < strArrSplit.length && i < 4; i++) {
            objArr[i] = strArrSplit[i];
        }
        return new C1770hl(objArr[0].toString().replace("'", ""), OooO0o(objArr[1]), OooO0o(objArr[2]), OooO0o(objArr[3]));
    }

    public void OooO(float f) {
        this.OooO0Oo = f;
    }

    public String OooO0O0() {
        return this.OooO00o;
    }

    public float OooO0OO() {
        return this.OooO0Oo;
    }

    public float OooO0Oo() {
        return this.OooO0OO;
    }

    public float OooO0o0() {
        return this.OooO0O0;
    }

    public void OooO0oo(String str) {
        this.OooO00o = str;
    }

    public void OooOO0(float f) {
        this.OooO0OO = f;
    }

    public void OooOO0O(float f) {
        this.OooO0O0 = f;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    public String toString() {
        float f;
        String str = this.OooO00o;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = (Float.isNaN(this.OooO0O0) && Float.isNaN(this.OooO0OO) && Float.isNaN(this.OooO0Oo)) ? false : true;
        if (z) {
            sb.append("[");
        }
        sb.append("'");
        sb.append(this.OooO00o);
        sb.append("'");
        if (!Float.isNaN(this.OooO0Oo)) {
            sb.append(",");
            sb.append(!Float.isNaN(this.OooO0O0) ? this.OooO0O0 : 0.0f);
            sb.append(",");
            sb.append(Float.isNaN(this.OooO0OO) ? 0.0f : this.OooO0OO);
            sb.append(",");
            f = this.OooO0Oo;
        } else {
            if (Float.isNaN(this.OooO0OO)) {
                if (!Float.isNaN(this.OooO0O0)) {
                    sb.append(",");
                    f = this.OooO0O0;
                }
                if (z) {
                    sb.append("]");
                }
                sb.append(",");
                return sb.toString();
            }
            sb.append(",");
            sb.append(Float.isNaN(this.OooO0O0) ? 0.0f : this.OooO0O0);
            sb.append(",");
            f = this.OooO0OO;
        }
        sb.append(f);
        if (z) {
            sb.append("]");
        }
        sb.append(",");
        return sb.toString();
    }

    public C1770hl(String str, float f) {
        this.OooO0OO = Float.NaN;
        this.OooO0Oo = Float.NaN;
        this.OooO00o = str;
        this.OooO0O0 = f;
    }

    public C1770hl(String str, float f, float f2) {
        this.OooO0Oo = Float.NaN;
        this.OooO00o = str;
        this.OooO0O0 = f;
        this.OooO0OO = f2;
    }

    public C1770hl(String str, float f, float f2, float f3) {
        this.OooO00o = str;
        this.OooO0O0 = f;
        this.OooO0OO = f2;
        this.OooO0Oo = f3;
    }
}
