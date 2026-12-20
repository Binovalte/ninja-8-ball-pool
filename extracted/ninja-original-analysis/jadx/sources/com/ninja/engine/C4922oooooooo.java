package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oooooooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4922oooooooo extends AbstractC4893ooooOoo {
    public static final String OoooOOO = "waveOffset";
    public static final String OoooOOo = "waveShape";
    public static final int OoooOo0 = 0;
    public static final int OoooOoO = 1;
    public static final int OoooOoo = 2;
    public static final int Ooooo00 = 3;
    public static final int Ooooo0o = 4;
    public static final int OooooO0 = 5;
    public static final int OooooOO = 6;
    public static final int OooooOo = 3;
    public static final String Oooooo = "KeyTimeCycle";
    public static final String Oooooo0 = "KeyTimeCycle";
    public static final String o000oOoO = "wavePeriod";
    public String OooOooO;
    public int OooOooo = -1;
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
    public int OoooO0 = 0;
    public String OoooO0O = null;
    public float OoooO = Float.NaN;
    public float OoooOO0 = 0.0f;

    /* JADX INFO: renamed from: com.ninja.engine.oooooooo$OooO00o */
    public static class OooO00o {
        public static final int OooO = 10;
        public static final int OooO00o = 1;
        public static final int OooO0O0 = 2;
        public static final int OooO0OO = 4;
        public static final int OooO0Oo = 5;
        public static final int OooO0o = 8;
        public static final int OooO0o0 = 6;
        public static final int OooO0oO = 7;
        public static final int OooO0oo = 9;
        public static final int OooOO0 = 12;
        public static final int OooOO0O = 13;
        public static final int OooOO0o = 14;
        public static final int OooOOO = 16;
        public static final int OooOOO0 = 15;
        public static final int OooOOOO = 17;
        public static final int OooOOOo = 18;
        public static final int OooOOo = 20;
        public static final int OooOOo0 = 19;
        public static final int OooOOoo = 21;
        public static SparseIntArray OooOo00;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            OooOo00 = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0o0O, 1);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoO000, 2);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0ooO, 4);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0ooo, 5);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo, 6);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0oO, 7);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoO0o0, 8);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoO0Oo, 9);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooOOO0, 10);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oO0O00, 12);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoO0, 13);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0oo0, 14);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0o0o, 15);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0oO0, 16);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OooOoo, 17);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoO0OO, 18);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoO, 20);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoO0oo, 21);
            OooOo00.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOO0o, 19);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00e7  */
        public static void OooO00o(C4922oooooooo c4922oooooooo, TypedArray typedArray) {
            int i;
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                switch (OooOo00.get(index)) {
                    case 1:
                        c4922oooooooo.Oooo000 = typedArray.getFloat(index, c4922oooooooo.Oooo000);
                        break;
                    case 2:
                        c4922oooooooo.Oooo00O = typedArray.getDimension(index, c4922oooooooo.Oooo00O);
                        break;
                    case 3:
                    case 11:
                    default:
                        StringBuilder sb = new StringBuilder();
                        sb.append("unused attribute 0x");
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(OooOo00.get(index));
                        break;
                    case 4:
                        c4922oooooooo.Oooo00o = typedArray.getFloat(index, c4922oooooooo.Oooo00o);
                        break;
                    case 5:
                        c4922oooooooo.Oooo0 = typedArray.getFloat(index, c4922oooooooo.Oooo0);
                        break;
                    case 6:
                        c4922oooooooo.Oooo0O0 = typedArray.getFloat(index, c4922oooooooo.Oooo0O0);
                        break;
                    case 7:
                        c4922oooooooo.Oooo0o0 = typedArray.getFloat(index, c4922oooooooo.Oooo0o0);
                        break;
                    case 8:
                        c4922oooooooo.Oooo0OO = typedArray.getFloat(index, c4922oooooooo.Oooo0OO);
                        break;
                    case 9:
                        c4922oooooooo.OooOooO = typedArray.getString(index);
                        break;
                    case 10:
                        if (C2092m7.o000Oo00) {
                            int resourceId = typedArray.getResourceId(index, c4922oooooooo.OooO0O0);
                            c4922oooooooo.OooO0O0 = resourceId;
                            if (resourceId == -1) {
                                c4922oooooooo.OooO0OO = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c4922oooooooo.OooO0OO = typedArray.getString(index);
                        } else {
                            c4922oooooooo.OooO0O0 = typedArray.getResourceId(index, c4922oooooooo.OooO0O0);
                        }
                        break;
                    case 12:
                        c4922oooooooo.OooO00o = typedArray.getInt(index, c4922oooooooo.OooO00o);
                        break;
                    case 13:
                        c4922oooooooo.OooOooo = typedArray.getInteger(index, c4922oooooooo.OooOooo);
                        break;
                    case 14:
                        c4922oooooooo.Oooo0o = typedArray.getFloat(index, c4922oooooooo.Oooo0o);
                        break;
                    case 15:
                        c4922oooooooo.Oooo0oO = typedArray.getDimension(index, c4922oooooooo.Oooo0oO);
                        break;
                    case 16:
                        c4922oooooooo.Oooo0oo = typedArray.getDimension(index, c4922oooooooo.Oooo0oo);
                        break;
                    case 17:
                        c4922oooooooo.Oooo = typedArray.getDimension(index, c4922oooooooo.Oooo);
                        break;
                    case 18:
                        c4922oooooooo.OoooO00 = typedArray.getFloat(index, c4922oooooooo.OoooO00);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            c4922oooooooo.OoooO0O = typedArray.getString(index);
                            i = 7;
                        } else {
                            i = typedArray.getInt(index, c4922oooooooo.OoooO0);
                        }
                        c4922oooooooo.OoooO0 = i;
                        break;
                    case 20:
                        c4922oooooooo.OoooO = typedArray.getFloat(index, c4922oooooooo.OoooO);
                        break;
                    case 21:
                        c4922oooooooo.OoooOO0 = typedArray.peekValue(index).type == 5 ? typedArray.getDimension(index, c4922oooooooo.OoooOO0) : typedArray.getFloat(index, c4922oooooooo.OoooOO0);
                        break;
                }
            }
        }
    }

    public C4922oooooooo() {
        this.OooO0Oo = 3;
        this.OooO0o0 = new HashMap<>();
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO(HashMap<String, Integer> map) {
        if (this.OooOooo == -1) {
            return;
        }
        if (!Float.isNaN(this.Oooo000)) {
            map.put("alpha", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo00O)) {
            map.put("elevation", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo00o)) {
            map.put(AbstractC4893ooooOoo.OooO, Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0)) {
            map.put("rotationX", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0O0)) {
            map.put("rotationY", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0oO)) {
            map.put("translationX", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0oo)) {
            map.put("translationY", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo)) {
            map.put("translationZ", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0OO)) {
            map.put("transitionPathRotate", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0o0)) {
            map.put("scaleX", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0o0)) {
            map.put("scaleY", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.OoooO00)) {
            map.put("progress", Integer.valueOf(this.OooOooo));
        }
        if (this.OooO0o0.size() > 0) {
            Iterator<String> it = this.OooO0o0.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.OooOooo));
            }
        }
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO00o(HashMap<String, YG> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    /* JADX INFO: renamed from: OooO0O0 */
    public AbstractC4893ooooOoo clone() {
        return new C4922oooooooo().OooO0OO(this);
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public AbstractC4893ooooOoo OooO0OO(AbstractC4893ooooOoo abstractC4893ooooOoo) {
        super.OooO0OO(abstractC4893ooooOoo);
        C4922oooooooo c4922oooooooo = (C4922oooooooo) abstractC4893ooooOoo;
        this.OooOooO = c4922oooooooo.OooOooO;
        this.OooOooo = c4922oooooooo.OooOooo;
        this.OoooO0 = c4922oooooooo.OoooO0;
        this.OoooO = c4922oooooooo.OoooO;
        this.OoooOO0 = c4922oooooooo.OoooOO0;
        this.OoooO00 = c4922oooooooo.OoooO00;
        this.Oooo000 = c4922oooooooo.Oooo000;
        this.Oooo00O = c4922oooooooo.Oooo00O;
        this.Oooo00o = c4922oooooooo.Oooo00o;
        this.Oooo0OO = c4922oooooooo.Oooo0OO;
        this.Oooo0 = c4922oooooooo.Oooo0;
        this.Oooo0O0 = c4922oooooooo.Oooo0O0;
        this.Oooo0o0 = c4922oooooooo.Oooo0o0;
        this.Oooo0o = c4922oooooooo.Oooo0o;
        this.Oooo0oO = c4922oooooooo.Oooo0oO;
        this.Oooo0oo = c4922oooooooo.Oooo0oo;
        this.Oooo = c4922oooooooo.Oooo;
        this.OoooO0O = c4922oooooooo.OoooO0O;
        return this;
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO0Oo(HashSet<String> hashSet) {
        if (!Float.isNaN(this.Oooo000)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.Oooo00O)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.Oooo00o)) {
            hashSet.add(AbstractC4893ooooOoo.OooO);
        }
        if (!Float.isNaN(this.Oooo0)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.Oooo0O0)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.Oooo0oO)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.Oooo0oo)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.Oooo)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.Oooo0OO)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.Oooo0o0)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.Oooo0o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.OoooO00)) {
            hashSet.add("progress");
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
        OooO00o.OooO00o(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0o00));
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
            case 1532805160:
                if (str.equals("waveShape")) {
                    b = 16;
                }
                break;
        }
        switch (b) {
            case 0:
                this.OoooO00 = OooOOO0(obj);
                break;
            case 1:
                this.OooOooO = obj.toString();
                break;
            case 2:
                this.Oooo0 = OooOOO0(obj);
                break;
            case 3:
                this.Oooo0O0 = OooOOO0(obj);
                break;
            case 4:
                this.Oooo0oO = OooOOO0(obj);
                break;
            case 5:
                this.Oooo0oo = OooOOO0(obj);
                break;
            case 6:
                this.Oooo = OooOOO0(obj);
                break;
            case 7:
                this.Oooo0o0 = OooOOO0(obj);
                break;
            case 8:
                this.Oooo0o = OooOOO0(obj);
                break;
            case 9:
                this.Oooo00o = OooOOO0(obj);
                break;
            case 10:
                this.Oooo00O = OooOOO0(obj);
                break;
            case 11:
                this.Oooo0OO = OooOOO0(obj);
                break;
            case 12:
                this.Oooo000 = OooOOO0(obj);
                break;
            case 13:
                this.OoooOO0 = OooOOO0(obj);
                break;
            case 14:
                this.OoooO = OooOOO0(obj);
                break;
            case 15:
                this.OooOooo = OooOOO(obj);
                break;
            case 16:
                if (!(obj instanceof Integer)) {
                    this.OoooO0 = 7;
                    this.OoooO0O = obj.toString();
                } else {
                    this.OoooO0 = OooOOO(obj);
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    public void OoooOOO(HashMap<String, AbstractC1541eH> map) {
        int i;
        float f;
        for (String str : map.keySet()) {
            AbstractC1541eH abstractC1541eH = map.get(str);
            if (abstractC1541eH != null) {
                if (str.startsWith("CUSTOM")) {
                    androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.OooO0o0.get(str.substring(7));
                    if (oooO0O0 != null) {
                        ((AbstractC1541eH.OooO0O0) abstractC1541eH).OooOO0O(this.OooO00o, oooO0O0, this.OoooO, this.OoooO0, this.OoooOO0);
                    }
                } else {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.Oooo0)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo0;
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.Oooo0O0)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo0O0;
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.Oooo0oO)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo0oO;
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.Oooo0oo)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo0oo;
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.Oooo)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo;
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.OoooO00)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.OoooO00;
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.Oooo0o0)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo0o0;
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.Oooo0o)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo0o;
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.Oooo00o)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo00o;
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.Oooo00O)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo00O;
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.Oooo0OO)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo0OO;
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.Oooo000)) {
                                break;
                            } else {
                                i = this.OooO00o;
                                f = this.Oooo000;
                                break;
                            }
                            break;
                        default:
                            StringBuilder sb = new StringBuilder();
                            sb.append("UNKNOWN addValues \"");
                            sb.append(str);
                            sb.append("\"");
                            continue;
                            break;
                    }
                    abstractC1541eH.OooO0OO(i, f, this.OoooO, this.OoooO0, this.OoooOO0);
                }
            }
        }
    }
}
