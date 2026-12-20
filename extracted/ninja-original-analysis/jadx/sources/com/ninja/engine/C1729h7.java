package com.ninja.engine;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.h7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1729h7 extends AbstractC1599f7 {
    public static final String OoooO = "wavePeriod";
    public static final String OoooO0 = "KeyCycle";
    public static final String OoooO0O = "KeyCycle";
    public static final String OoooOO0 = "waveOffset";
    public static final String OoooOOO = "waveShape";
    public static final int OoooOOo = 0;
    public static final int OoooOo0 = 1;
    public static final int OoooOoO = 2;
    public static final int OoooOoo = 3;
    public static final int Ooooo00 = 4;
    public static final int Ooooo0o = 5;
    public static final int OooooO0 = 6;
    public static final int OooooOO = 4;
    public static final String o000oOoO = "wavePhase";
    public String OooOoO0 = null;
    public int OooOoO = 0;
    public int OooOoOO = -1;
    public String OooOoo0 = null;
    public float OooOoo = Float.NaN;
    public float OooOooO = 0.0f;
    public float OooOooo = 0.0f;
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
    public float Oooo = Float.NaN;
    public float OoooO00 = Float.NaN;

    public C1729h7() {
        this.OooOO0O = 4;
        this.OooOO0o = new HashMap<>();
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO(HashSet<String> hashSet) {
        if (!Float.isNaN(this.Oooo00O)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.Oooo00o)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.Oooo0)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.Oooo0OO)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.Oooo0o0)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.Oooo0o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.Oooo0oO)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.Oooo0O0)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.Oooo0oo)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.Oooo)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.OoooO00)) {
            hashSet.add("translationZ");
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
        if (i == 401) {
            this.OooOoO = i2;
            return true;
        }
        if (i == 421) {
            this.OooOoOO = i2;
            return true;
        }
        if (OooO0O0(i, i2)) {
            return true;
        }
        return super.OooO00o(i, i2);
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0O0(int i, float f) {
        if (i == 315) {
            this.Oooo000 = f;
            return true;
        }
        if (i == 403) {
            this.Oooo00O = f;
            return true;
        }
        if (i == 416) {
            this.Oooo0O0 = f;
            return true;
        }
        switch (i) {
            case 304:
                this.Oooo0oo = f;
                return true;
            case 305:
                this.Oooo = f;
                return true;
            case 306:
                this.OoooO00 = f;
                return true;
            case 307:
                this.Oooo00o = f;
                return true;
            case 308:
                this.Oooo0OO = f;
                return true;
            case 309:
                this.Oooo0o0 = f;
                return true;
            case 310:
                this.Oooo0 = f;
                return true;
            case 311:
                this.Oooo0o = f;
                return true;
            case 312:
                this.Oooo0oO = f;
                return true;
            default:
                switch (i) {
                    case InterfaceC1967kC.OooO0OO.OooOo0 /* 423 */:
                        this.OooOoo = f;
                        return true;
                    case InterfaceC1967kC.OooO0OO.OooOo0O /* 424 */:
                        this.OooOooO = f;
                        return true;
                    case InterfaceC1967kC.OooO0OO.OooOo0o /* 425 */:
                        this.OooOooo = f;
                        return true;
                    default:
                        return super.OooO0O0(i, f);
                }
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0OO(int i, String str) {
        if (i == 420) {
            this.OooOoO0 = str;
            return true;
        }
        if (i != 422) {
            return super.OooO0OO(i, str);
        }
        this.OooOoo0 = str;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ninja.engine.InterfaceC1967kC
    public int OooO0o0(String str) {
        byte b;
        str.hashCode();
        switch (str.hashCode()) {
            case -1581616630:
                if (!str.equals(InterfaceC1967kC.OooO0OO.Oooo)) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -1310311125:
                if (!str.equals("easing")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -1249320806:
                if (!str.equals("rotationX")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -1249320805:
                if (!str.equals("rotationY")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case -1249320804:
                if (!str.equals("rotationZ")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case -1225497657:
                if (!str.equals("translationX")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case -1225497656:
                if (!str.equals("translationY")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -1225497655:
                if (!str.equals("translationZ")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -1019779949:
                if (!str.equals(InterfaceC1967kC.OooO0OO.OoooO0)) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case -1001078227:
                if (!str.equals("progress")) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -991726143:
                if (!str.equals(InterfaceC1967kC.OooO0OO.OoooO00)) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -987906986:
                if (!str.equals("pivotX")) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case -987906985:
                if (!str.equals("pivotY")) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case -908189618:
                if (!str.equals("scaleX")) {
                    b = -1;
                } else {
                    b = Xv.OooOo;
                }
                break;
            case -908189617:
                if (!str.equals("scaleY")) {
                    b = -1;
                } else {
                    b = 14;
                }
                break;
            case 92909918:
                if (!str.equals("alpha")) {
                    b = -1;
                } else {
                    b = 15;
                }
                break;
            case 106629499:
                if (!str.equals(InterfaceC1967kC.OooO0OO.OoooO0O)) {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case 579057826:
                if (!str.equals("curveFit")) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 803192288:
                if (!str.equals("pathRotate")) {
                    b = -1;
                } else {
                    b = 18;
                }
                break;
            case 1532805160:
                if (!str.equals("waveShape")) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case 1941332754:
                if (!str.equals("visibility")) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return InterfaceC1967kC.OooO0OO.OooOo00;
            case 1:
                return InterfaceC1967kC.OooO0OO.OooOOo;
            case 2:
                return 308;
            case 3:
                return 309;
            case 4:
                return 310;
            case 5:
                return 304;
            case 6:
                return 305;
            case 7:
                return 306;
            case 8:
                return InterfaceC1967kC.OooO0OO.OooOo0O;
            case 9:
                return 315;
            case 10:
                return InterfaceC1967kC.OooO0OO.OooOo0;
            case 11:
                return 313;
            case 12:
                return 314;
            case 13:
                return 311;
            case 14:
                return 312;
            case 15:
                return InterfaceC1967kC.OooO0OO.OooO0Oo;
            case 16:
                return InterfaceC1967kC.OooO0OO.OooOo0o;
            case 17:
                return InterfaceC1967kC.OooO0OO.OooO0O0;
            case 18:
                return 416;
            case 19:
                return InterfaceC1967kC.OooO0OO.OooOOoo;
            case 20:
                return InterfaceC1967kC.OooO0OO.OooO0OO;
            default:
                return -1;
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7
    /* JADX INFO: renamed from: OooO0oO */
    public AbstractC1599f7 clone() {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public float OooOo(String str) {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    b = 0;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b = 1;
                }
                break;
            case -1249320804:
                if (str.equals("rotationZ")) {
                    b = 2;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b = 3;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b = 4;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b = 5;
                }
                break;
            case -1019779949:
                if (str.equals(InterfaceC1967kC.OooO0OO.OoooO0)) {
                    b = 6;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    b = 7;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 8;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b = 10;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b = 11;
                }
                break;
            case 106629499:
                if (str.equals(InterfaceC1967kC.OooO0OO.OoooO0O)) {
                    b = 12;
                }
                break;
            case 803192288:
                if (str.equals("pathRotate")) {
                    b = Xv.OooOo;
                }
                break;
        }
        switch (b) {
            case 0:
                return this.Oooo0OO;
            case 1:
                return this.Oooo0o0;
            case 2:
                return this.Oooo0;
            case 3:
                return this.Oooo0oo;
            case 4:
                return this.Oooo;
            case 5:
                return this.OoooO00;
            case 6:
                return this.OooOooO;
            case 7:
                return this.Oooo000;
            case 8:
                return this.Oooo0o;
            case 9:
                return this.Oooo0oO;
            case 10:
                return this.Oooo00o;
            case 11:
                return this.Oooo00O;
            case 12:
                return this.OooOooo;
            case 13:
                return this.Oooo0O0;
            default:
                return Float.NaN;
        }
    }

    public void OooOo0O(HashMap<String, AbstractC4910oooooOo0> map) {
        AbstractC4910oooooOo0 abstractC4910oooooOo0;
        AbstractC4910oooooOo0 abstractC4910oooooOo1;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                C3392oO0oO00o c3392oO0oO00o = this.OooOO0o.get(str.substring(7));
                if (c3392oO0oO00o != null && c3392oO0oO00o.OooOOO0() == 901 && (abstractC4910oooooOo0 = map.get(str)) != null) {
                    abstractC4910oooooOo0.OooO0oO(this.OooO0oo, this.OooOoOO, this.OooOoo0, -1, this.OooOoo, this.OooOooO, this.OooOooo / 360.0f, c3392oO0oO00o.OooOOO(), c3392oO0oO00o);
                }
            } else {
                float fOooOo = OooOo(str);
                if (!Float.isNaN(fOooOo) && (abstractC4910oooooOo1 = map.get(str)) != null) {
                    abstractC4910oooooOo1.OooO0o(this.OooO0oo, this.OooOoOO, this.OooOoo0, -1, this.OooOoo, this.OooOooO, this.OooOooo / 360.0f, fOooOo);
                }
            }
        }
    }

    public void OooOo0o() {
        System.out.println("MotionKeyCycle{mWaveShape=" + this.OooOoOO + ", mWavePeriod=" + this.OooOoo + ", mWaveOffset=" + this.OooOooO + ", mWavePhase=" + this.OooOooo + ", mRotation=" + this.Oooo0 + '}');
    }

    public void OooOoO0() {
        HashSet<String> hashSet = new HashSet<>();
        OooO(hashSet);
        C1805iF.OooO0OO(" ------------- " + this.OooO0oo + " -------------");
        C1805iF.OooO0OO("MotionKeyCycle{Shape=" + this.OooOoOO + ", Period=" + this.OooOoo + ", Offset=" + this.OooOooO + ", Phase=" + this.OooOooo + '}');
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i = 0; i < strArr.length; i++) {
            C1805iF.OooO0OO(strArr[i] + ":" + OooOo(strArr[i]));
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO0o(HashMap<String, AbstractC0461Au> map) {
    }
}
