package com.ninja.engine;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1661g7 extends AbstractC1599f7 {
    public static final String Oooo = "KeyAttribute";
    public static final boolean OoooO0 = false;
    public static final String OoooO00 = "KeyAttributes";
    public static final int OoooO0O = 1;
    public String OooOoO0;
    public int OooOoO = -1;
    public int OooOoOO = 0;
    public float OooOoo0 = Float.NaN;
    public float OooOoo = Float.NaN;
    public float OooOooO = Float.NaN;
    public float OooOooo = Float.NaN;
    public float Oooo000 = Float.NaN;
    public float Oooo00O = Float.NaN;
    public float Oooo00o = Float.NaN;
    public float Oooo0 = Float.NaN;
    public float Oooo0O0 = Float.NaN;
    public float Oooo0OO = Float.NaN;
    public float Oooo0o0 = Float.NaN;
    public float Oooo0o = Float.NaN;
    public float Oooo0oO = Float.NaN;
    public float Oooo0oo = Float.NaN;

    public C1661g7() {
        this.OooOO0O = 1;
        this.OooOO0o = new HashMap<>();
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO(HashSet<String> hashSet) {
        if (!Float.isNaN(this.OooOoo0)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.OooOoo)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.OooOooO)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.OooOooo)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.Oooo000)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.Oooo00O)) {
            hashSet.add("pivotX");
        }
        if (!Float.isNaN(this.Oooo00o)) {
            hashSet.add("pivotY");
        }
        if (!Float.isNaN(this.Oooo0o0)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.Oooo0o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.Oooo0oO)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.Oooo0)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.Oooo0O0)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.Oooo0OO)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.Oooo0oo)) {
            hashSet.add("progress");
        }
        if (this.OooOO0o.size() > 0) {
            Iterator<String> it = this.OooOO0o.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO00o(int i, int i2) {
        if (i == 100) {
            this.OooO0oo = i2;
            return true;
        }
        if (i == 301) {
            this.OooOoO = i2;
            return true;
        }
        if (i == 302) {
            this.OooOoOO = i2;
            return true;
        }
        if (OooO00o(i, i2)) {
            return true;
        }
        return super.OooO00o(i, i2);
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0O0(int i, float f) {
        if (i != 100) {
            switch (i) {
                case 303:
                    this.OooOoo0 = f;
                    return true;
                case 304:
                    this.Oooo0o0 = f;
                    return true;
                case 305:
                    this.Oooo0o = f;
                    return true;
                case 306:
                    this.Oooo0oO = f;
                    return true;
                case 307:
                    this.OooOoo = f;
                    return true;
                case 308:
                    this.OooOooo = f;
                    return true;
                case 309:
                    this.Oooo000 = f;
                    return true;
                case 310:
                    this.OooOooO = f;
                    return true;
                case 311:
                    this.Oooo0O0 = f;
                    return true;
                case 312:
                    this.Oooo0OO = f;
                    return true;
                case 313:
                    this.Oooo00O = f;
                    return true;
                case 314:
                    this.Oooo00o = f;
                    return true;
                case 315:
                    this.Oooo0oo = f;
                    return true;
                case InterfaceC1967kC.OooO00o.OooOOo0 /* 316 */:
                    break;
                default:
                    return super.OooO0O0(i, f);
            }
        }
        this.Oooo0 = f;
        return true;
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0OO(int i, String str) {
        if (i == 101) {
            this.OooOO0 = str;
            return true;
        }
        if (i != 317) {
            return super.OooO0OO(i, str);
        }
        this.OooOoO0 = str;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO0o(HashMap<String, AbstractC0461Au> map) {
        int i;
        float f;
        for (String str : map.keySet()) {
            AbstractC0461Au abstractC0461Au = map.get(str);
            if (abstractC0461Au != null) {
                byte b = 7;
                if (str.startsWith("CUSTOM")) {
                    C3392oO0oO00o c3392oO0oO00o = this.OooOO0o.get(str.substring(7));
                    if (c3392oO0oO00o != null) {
                        ((AbstractC0461Au.OooO0OO) abstractC0461Au).OooOO0O(this.OooO0oo, c3392oO0oO00o);
                    }
                } else {
                    switch (str.hashCode()) {
                        case -1249320806:
                            if (str.equals("rotationX")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1249320805:
                            if (str.equals("rotationY")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1249320804:
                            if (str.equals("rotationZ")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1225497657:
                            if (str.equals("translationX")) {
                                b = 3;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1225497656:
                            if (str.equals("translationY")) {
                                b = 4;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1225497655:
                            if (str.equals("translationZ")) {
                                b = 5;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1001078227:
                            if (str.equals("progress")) {
                                b = 6;
                            } else {
                                b = -1;
                            }
                            break;
                        case -987906986:
                            if (!str.equals("pivotX")) {
                                b = -1;
                            }
                            break;
                        case -987906985:
                            if (str.equals("pivotY")) {
                                b = 8;
                            } else {
                                b = -1;
                            }
                            break;
                        case -908189618:
                            if (str.equals("scaleX")) {
                                b = 9;
                            } else {
                                b = -1;
                            }
                            break;
                        case -908189617:
                            if (str.equals("scaleY")) {
                                b = 10;
                            } else {
                                b = -1;
                            }
                            break;
                        case -4379043:
                            if (str.equals("elevation")) {
                                b = 11;
                            } else {
                                b = -1;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                b = 12;
                            } else {
                                b = -1;
                            }
                            break;
                        case 803192288:
                            if (str.equals("pathRotate")) {
                                b = Xv.OooOo;
                            } else {
                                b = -1;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        case 0:
                            if (!Float.isNaN(this.OooOooo)) {
                                i = this.OooO0oo;
                                f = this.OooOooo;
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.Oooo000)) {
                                i = this.OooO0oo;
                                f = this.Oooo000;
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.OooOooO)) {
                                i = this.OooO0oo;
                                f = this.OooOooO;
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.Oooo0o0)) {
                                i = this.OooO0oo;
                                f = this.Oooo0o0;
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.Oooo0o)) {
                                i = this.OooO0oo;
                                f = this.Oooo0o;
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.Oooo0oO)) {
                                i = this.OooO0oo;
                                f = this.Oooo0oO;
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.Oooo0oo)) {
                                i = this.OooO0oo;
                                f = this.Oooo0oo;
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.OooOooo)) {
                                i = this.OooO0oo;
                                f = this.Oooo00O;
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.Oooo000)) {
                                i = this.OooO0oo;
                                f = this.Oooo00o;
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.Oooo0O0)) {
                                i = this.OooO0oo;
                                f = this.Oooo0O0;
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.Oooo0OO)) {
                                i = this.OooO0oo;
                                f = this.Oooo0OO;
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.OooOoo)) {
                                i = this.OooO0oo;
                                f = this.OooOoo;
                            }
                            break;
                        case 12:
                            if (!Float.isNaN(this.OooOoo0)) {
                                i = this.OooO0oo;
                                f = this.OooOoo0;
                            }
                            break;
                        case 13:
                            if (!Float.isNaN(this.Oooo0)) {
                                i = this.OooO0oo;
                                f = this.Oooo0;
                            }
                            break;
                        default:
                            System.err.println("not supported by KeyAttributes " + str);
                            continue;
                    }
                    abstractC0461Au.OooO0oO(i, f);
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public int OooO0o0(String str) {
        return C1859jC.OooO00o(str);
    }

    @Override // com.ninja.engine.AbstractC1599f7
    /* JADX INFO: renamed from: OooO0oO */
    public AbstractC1599f7 clone() {
        return null;
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooOOo0(HashMap<String, Integer> map) {
        if (!Float.isNaN(this.OooOoo0)) {
            map.put("alpha", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.OooOoo)) {
            map.put("elevation", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.OooOooO)) {
            map.put("rotationZ", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.OooOooo)) {
            map.put("rotationX", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo000)) {
            map.put("rotationY", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo00O)) {
            map.put("pivotX", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo00o)) {
            map.put("pivotY", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo0o0)) {
            map.put("translationX", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo0o)) {
            map.put("translationY", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo0oO)) {
            map.put("translationZ", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo0)) {
            map.put("pathRotate", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo0O0)) {
            map.put("scaleX", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo0OO)) {
            map.put("scaleY", Integer.valueOf(this.OooOoO));
        }
        if (!Float.isNaN(this.Oooo0oo)) {
            map.put("progress", Integer.valueOf(this.OooOoO));
        }
        if (this.OooOO0o.size() > 0) {
            Iterator<String> it = this.OooOO0o.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.OooOoO));
            }
        }
    }

    public void OooOo() {
        HashSet<String> hashSet = new HashSet<>();
        OooO(hashSet);
        System.out.println(" ------------- " + this.OooO0oo + " -------------");
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i = 0; i < strArr.length; i++) {
            int iOooO00o = C1859jC.OooO00o(strArr[i]);
            System.out.println(strArr[i] + ":" + OooOo0o(iOooO00o));
        }
    }

    public int OooOo0O() {
        return this.OooOoO;
    }

    public final float OooOo0o(int i) {
        if (i == 100) {
            return this.OooO0oo;
        }
        switch (i) {
            case 303:
                return this.OooOoo0;
            case 304:
                return this.Oooo0o0;
            case 305:
                return this.Oooo0o;
            case 306:
                return this.Oooo0oO;
            case 307:
                return this.OooOoo;
            case 308:
                return this.OooOooo;
            case 309:
                return this.Oooo000;
            case 310:
                return this.OooOooO;
            case 311:
                return this.Oooo0O0;
            case 312:
                return this.Oooo0OO;
            case 313:
                return this.Oooo00O;
            case 314:
                return this.Oooo00o;
            case 315:
                return this.Oooo0oo;
            case InterfaceC1967kC.OooO00o.OooOOo0 /* 316 */:
                return this.Oooo0;
            default:
                return Float.NaN;
        }
    }
}
