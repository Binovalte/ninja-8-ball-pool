package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oooooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4901oooooO0 extends AbstractC4893ooooOoo {
    public static final String OoooOOo = "KeyCycle";
    public static final String OoooOo0 = "KeyCycle";
    public static final String OoooOoO = "wavePeriod";
    public static final String OoooOoo = "waveOffset";
    public static final String Ooooo00 = "wavePhase";
    public static final String Ooooo0o = "waveShape";
    public static final int OooooO0 = 0;
    public static final int OooooOO = 1;
    public static final int OooooOo = 2;
    public static final int Oooooo = 4;
    public static final int Oooooo0 = 3;
    public static final int OoooooO = 5;
    public static final int Ooooooo = 6;
    public static final int o0OoOo0 = 4;
    public String OooOooO = null;
    public int OooOooo = 0;
    public int Oooo000 = -1;
    public String Oooo00O = null;
    public float Oooo00o = Float.NaN;
    public float Oooo0 = 0.0f;
    public float Oooo0O0 = 0.0f;
    public float Oooo0OO = Float.NaN;
    public int Oooo0o0 = -1;
    public float Oooo0o = Float.NaN;
    public float Oooo0oO = Float.NaN;
    public float Oooo0oo = Float.NaN;
    public float Oooo = Float.NaN;
    public float OoooO00 = Float.NaN;
    public float OoooO0 = Float.NaN;
    public float OoooO0O = Float.NaN;
    public float OoooO = Float.NaN;
    public float OoooOO0 = Float.NaN;
    public float o000oOoO = Float.NaN;
    public float OoooOOO = Float.NaN;

    /* JADX INFO: renamed from: com.ninja.engine.oooooO0$OooO00o */
    public static class OooO00o {
        public static final int OooO = 9;
        public static final int OooO00o = 1;
        public static final int OooO0O0 = 2;
        public static final int OooO0OO = 3;
        public static final int OooO0Oo = 4;
        public static final int OooO0o = 6;
        public static final int OooO0o0 = 5;
        public static final int OooO0oO = 7;
        public static final int OooO0oo = 8;
        public static final int OooOO0 = 10;
        public static final int OooOO0O = 11;
        public static final int OooOO0o = 12;
        public static final int OooOOO = 14;
        public static final int OooOOO0 = 13;
        public static final int OooOOOO = 15;
        public static final int OooOOOo = 16;
        public static final int OooOOo = 18;
        public static final int OooOOo0 = 17;
        public static final int OooOOoo = 19;
        public static final int OooOo0 = 21;
        public static final int OooOo00 = 20;
        public static SparseIntArray OooOo0O;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            OooOo0O = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo00o0, 1);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOooo0, 2);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo00o, 3);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOooOo, 4);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0O00, 5);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0, 6);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo00oo, 7);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0O0, 8);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoOO, 9);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOooOO, 10);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoo0O, 11);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoo0o, 12);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoo, 13);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo00oO, 14);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoOo, 15);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoo0, 16);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoOOO, 17);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoOo0, 18);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOooO, 19);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOooo, 20);
            OooOo0O.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooO0O0, 21);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0163  */
        public static void OooO0O0(C4901oooooO0 c4901oooooO0, TypedArray typedArray) {
            int i;
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                switch (OooOo0O.get(index)) {
                    case 1:
                        if (C2092m7.o000Oo00) {
                            int resourceId = typedArray.getResourceId(index, c4901oooooO0.OooO0O0);
                            c4901oooooO0.OooO0O0 = resourceId;
                            if (resourceId == -1) {
                                c4901oooooO0.OooO0OO = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c4901oooooO0.OooO0OO = typedArray.getString(index);
                        } else {
                            c4901oooooO0.OooO0O0 = typedArray.getResourceId(index, c4901oooooO0.OooO0O0);
                        }
                        break;
                    case 2:
                        c4901oooooO0.OooO00o = typedArray.getInt(index, c4901oooooO0.OooO00o);
                        break;
                    case 3:
                        c4901oooooO0.OooOooO = typedArray.getString(index);
                        break;
                    case 4:
                        c4901oooooO0.OooOooo = typedArray.getInteger(index, c4901oooooO0.OooOooo);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            c4901oooooO0.Oooo00O = typedArray.getString(index);
                            i = 7;
                        } else {
                            i = typedArray.getInt(index, c4901oooooO0.Oooo000);
                        }
                        c4901oooooO0.Oooo000 = i;
                        break;
                    case 6:
                        c4901oooooO0.Oooo00o = typedArray.getFloat(index, c4901oooooO0.Oooo00o);
                        break;
                    case 7:
                        c4901oooooO0.Oooo0 = typedArray.peekValue(index).type == 5 ? typedArray.getDimension(index, c4901oooooO0.Oooo0) : typedArray.getFloat(index, c4901oooooO0.Oooo0);
                        break;
                    case 8:
                        c4901oooooO0.Oooo0o0 = typedArray.getInt(index, c4901oooooO0.Oooo0o0);
                        break;
                    case 9:
                        c4901oooooO0.Oooo0o = typedArray.getFloat(index, c4901oooooO0.Oooo0o);
                        break;
                    case 10:
                        c4901oooooO0.Oooo0oO = typedArray.getDimension(index, c4901oooooO0.Oooo0oO);
                        break;
                    case 11:
                        c4901oooooO0.Oooo0oo = typedArray.getFloat(index, c4901oooooO0.Oooo0oo);
                        break;
                    case 12:
                        c4901oooooO0.OoooO00 = typedArray.getFloat(index, c4901oooooO0.OoooO00);
                        break;
                    case 13:
                        c4901oooooO0.OoooO0 = typedArray.getFloat(index, c4901oooooO0.OoooO0);
                        break;
                    case 14:
                        c4901oooooO0.Oooo = typedArray.getFloat(index, c4901oooooO0.Oooo);
                        break;
                    case 15:
                        c4901oooooO0.OoooO0O = typedArray.getFloat(index, c4901oooooO0.OoooO0O);
                        break;
                    case 16:
                        c4901oooooO0.OoooO = typedArray.getFloat(index, c4901oooooO0.OoooO);
                        break;
                    case 17:
                        c4901oooooO0.OoooOO0 = typedArray.getDimension(index, c4901oooooO0.OoooOO0);
                        break;
                    case 18:
                        c4901oooooO0.o000oOoO = typedArray.getDimension(index, c4901oooooO0.o000oOoO);
                        break;
                    case 19:
                        c4901oooooO0.OoooOOO = typedArray.getDimension(index, c4901oooooO0.OoooOOO);
                        break;
                    case 20:
                        c4901oooooO0.Oooo0OO = typedArray.getFloat(index, c4901oooooO0.Oooo0OO);
                        break;
                    case 21:
                        c4901oooooO0.Oooo0O0 = typedArray.getFloat(index, c4901oooooO0.Oooo0O0) / 360.0f;
                        break;
                    default:
                        StringBuilder sb = new StringBuilder();
                        sb.append("unused attribute 0x");
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(OooOo0O.get(index));
                        break;
                }
            }
        }
    }

    public C4901oooooO0() {
        this.OooO0Oo = 4;
        this.OooO0o0 = new HashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO00o(HashMap<String, YG> map) {
        int i;
        float f;
        C3441oO0ooO0o.OooOOO("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            YG yg = map.get(str);
            if (yg != null) {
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
                    case -1225497657:
                        if (str.equals("translationX")) {
                            b = 2;
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            b = 3;
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            b = 4;
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            b = 5;
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            b = 6;
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            b = 7;
                        }
                        break;
                    case -40300674:
                        if (str.equals(AbstractC4893ooooOoo.OooO)) {
                            b = 8;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b = 9;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b = 10;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b = 11;
                        }
                        break;
                    case 156108012:
                        if (str.equals("waveOffset")) {
                            b = 12;
                        }
                        break;
                    case 1530034690:
                        if (str.equals("wavePhase")) {
                            b = Xv.OooOo;
                        }
                        break;
                }
                switch (b) {
                    case 0:
                        i = this.OooO00o;
                        f = this.OoooO00;
                        break;
                    case 1:
                        i = this.OooO00o;
                        f = this.OoooO0;
                        break;
                    case 2:
                        i = this.OooO00o;
                        f = this.OoooOO0;
                        break;
                    case 3:
                        i = this.OooO00o;
                        f = this.o000oOoO;
                        break;
                    case 4:
                        i = this.OooO00o;
                        f = this.OoooOOO;
                        break;
                    case 5:
                        i = this.OooO00o;
                        f = this.Oooo0OO;
                        break;
                    case 6:
                        i = this.OooO00o;
                        f = this.OoooO0O;
                        break;
                    case 7:
                        i = this.OooO00o;
                        f = this.OoooO;
                        break;
                    case 8:
                        i = this.OooO00o;
                        f = this.Oooo0oo;
                        break;
                    case 9:
                        i = this.OooO00o;
                        f = this.Oooo0oO;
                        break;
                    case 10:
                        i = this.OooO00o;
                        f = this.Oooo;
                        break;
                    case 11:
                        i = this.OooO00o;
                        f = this.Oooo0o;
                        break;
                    case 12:
                        i = this.OooO00o;
                        f = this.Oooo0;
                        break;
                    case 13:
                        i = this.OooO00o;
                        f = this.Oooo0O0;
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            continue;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append("  UNKNOWN  ");
                            sb.append(str);
                        }
                        break;
                }
                yg.OooO0oO(i, f);
            }
        }
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    /* JADX INFO: renamed from: OooO0O0 */
    public AbstractC4893ooooOoo clone() {
        return new C4901oooooO0().OooO0OO(this);
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public AbstractC4893ooooOoo OooO0OO(AbstractC4893ooooOoo abstractC4893ooooOoo) {
        super.OooO0OO(abstractC4893ooooOoo);
        C4901oooooO0 c4901oooooO0 = (C4901oooooO0) abstractC4893ooooOoo;
        this.OooOooO = c4901oooooO0.OooOooO;
        this.OooOooo = c4901oooooO0.OooOooo;
        this.Oooo000 = c4901oooooO0.Oooo000;
        this.Oooo00O = c4901oooooO0.Oooo00O;
        this.Oooo00o = c4901oooooO0.Oooo00o;
        this.Oooo0 = c4901oooooO0.Oooo0;
        this.Oooo0O0 = c4901oooooO0.Oooo0O0;
        this.Oooo0OO = c4901oooooO0.Oooo0OO;
        this.Oooo0o0 = c4901oooooO0.Oooo0o0;
        this.Oooo0o = c4901oooooO0.Oooo0o;
        this.Oooo0oO = c4901oooooO0.Oooo0oO;
        this.Oooo0oo = c4901oooooO0.Oooo0oo;
        this.Oooo = c4901oooooO0.Oooo;
        this.OoooO00 = c4901oooooO0.OoooO00;
        this.OoooO0 = c4901oooooO0.OoooO0;
        this.OoooO0O = c4901oooooO0.OoooO0O;
        this.OoooO = c4901oooooO0.OoooO;
        this.OoooOO0 = c4901oooooO0.OoooOO0;
        this.o000oOoO = c4901oooooO0.o000oOoO;
        this.OoooOOO = c4901oooooO0.OoooOOO;
        return this;
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO0Oo(HashSet<String> hashSet) {
        if (!Float.isNaN(this.Oooo0o)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.Oooo0oO)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.Oooo0oo)) {
            hashSet.add(AbstractC4893ooooOoo.OooO);
        }
        if (!Float.isNaN(this.OoooO00)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.OoooO0)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.OoooO0O)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.OoooO)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.Oooo)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.OoooOO0)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.o000oOoO)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.OoooOOO)) {
            hashSet.add("translationZ");
        }
        if (this.OooO0o0.size() > 0) {
            Iterator<String> it = this.OooO0o0.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO0o(Context context, AttributeSet attributeSet) {
        OooO00o.OooO0O0(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoO));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooOO0(String str, Object obj) {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals(AbstractC4893ooooOoo.OooOoOO)) {
                    b = 0;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    b = 1;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    b = 2;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b = 3;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b = 4;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b = 5;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b = 6;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 7;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 8;
                }
                break;
            case -40300674:
                if (str.equals(AbstractC4893ooooOoo.OooO)) {
                    b = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b = 10;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b = 11;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b = 12;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b = Xv.OooOo;
                }
                break;
            case 184161818:
                if (str.equals("wavePeriod")) {
                    b = 14;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    b = 15;
                }
                break;
            case 1530034690:
                if (str.equals("wavePhase")) {
                    b = 16;
                }
                break;
            case 1532805160:
                if (str.equals("waveShape")) {
                    b = 17;
                }
                break;
        }
        switch (b) {
            case 0:
                this.Oooo0OO = OooOOO0(obj);
                break;
            case 1:
                this.OooOooO = obj.toString();
                break;
            case 2:
                this.OoooO00 = OooOOO0(obj);
                break;
            case 3:
                this.OoooO0 = OooOOO0(obj);
                break;
            case 4:
                this.OoooOO0 = OooOOO0(obj);
                break;
            case 5:
                this.o000oOoO = OooOOO0(obj);
                break;
            case 6:
                this.OoooOOO = OooOOO0(obj);
                break;
            case 7:
                this.OoooO0O = OooOOO0(obj);
                break;
            case 8:
                this.OoooO = OooOOO0(obj);
                break;
            case 9:
                this.Oooo0oo = OooOOO0(obj);
                break;
            case 10:
                this.Oooo0oO = OooOOO0(obj);
                break;
            case 11:
                this.Oooo = OooOOO0(obj);
                break;
            case 12:
                this.Oooo0o = OooOOO0(obj);
                break;
            case 13:
                this.Oooo0 = OooOOO0(obj);
                break;
            case 14:
                this.Oooo00o = OooOOO0(obj);
                break;
            case 15:
                this.OooOooo = OooOOO(obj);
                break;
            case 16:
                this.Oooo0O0 = OooOOO0(obj);
                break;
            case 17:
                if (!(obj instanceof Integer)) {
                    this.Oooo000 = 7;
                    this.Oooo00O = obj.toString();
                } else {
                    this.Oooo000 = OooOOO(obj);
                }
                break;
        }
    }

    public void OoooOoo(HashMap<String, JG> map) {
        JG jg;
        JG jg2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.OooO0o0.get(str.substring(7));
                if (oooO0O0 != null && oooO0O0.OooOO0() == androidx.constraintlayout.widget.OooO0O0.OooO00o.FLOAT_TYPE && (jg = map.get(str)) != null) {
                    jg.OooO0oO(this.OooO00o, this.Oooo000, this.Oooo00O, this.Oooo0o0, this.Oooo00o, this.Oooo0, this.Oooo0O0, oooO0O0.OooOO0O(), oooO0O0);
                }
            } else {
                float fOoooo00 = Ooooo00(str);
                if (!Float.isNaN(fOoooo00) && (jg2 = map.get(str)) != null) {
                    jg2.OooO0o(this.OooO00o, this.Oooo000, this.Oooo00O, this.Oooo0o0, this.Oooo00o, this.Oooo0, this.Oooo0O0, fOoooo00);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public float Ooooo00(String str) {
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
            case -1225497657:
                if (str.equals("translationX")) {
                    b = 2;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b = 3;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b = 4;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    b = 5;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 6;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 7;
                }
                break;
            case -40300674:
                if (str.equals(AbstractC4893ooooOoo.OooO)) {
                    b = 8;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b = 9;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b = 10;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b = 11;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b = 12;
                }
                break;
            case 1530034690:
                if (str.equals("wavePhase")) {
                    b = Xv.OooOo;
                }
                break;
        }
        switch (b) {
            case 0:
                return this.OoooO00;
            case 1:
                return this.OoooO0;
            case 2:
                return this.OoooOO0;
            case 3:
                return this.o000oOoO;
            case 4:
                return this.OoooOOO;
            case 5:
                return this.Oooo0OO;
            case 6:
                return this.OoooO0O;
            case 7:
                return this.OoooO;
            case 8:
                return this.Oooo0oo;
            case 9:
                return this.Oooo0oO;
            case 10:
                return this.Oooo;
            case 11:
                return this.Oooo0o;
            case 12:
                return this.Oooo0;
            case 13:
                return this.Oooo0O0;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("  UNKNOWN  ");
                sb.append(str);
                return Float.NaN;
        }
    }
}
