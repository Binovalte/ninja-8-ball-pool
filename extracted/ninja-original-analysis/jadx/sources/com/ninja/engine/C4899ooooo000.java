package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooooo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4899ooooo000 extends AbstractC4893ooooOoo {
    public static final String OoooOO0 = "KeyAttribute";
    public static final boolean OoooOOO = false;
    public static final int OoooOOo = 1;
    public static final String o000oOoO = "KeyAttributes";
    public String OooOooO;
    public int OooOooo = -1;
    public boolean Oooo000 = false;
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
    public float OoooO0 = Float.NaN;
    public float OoooO0O = Float.NaN;
    public float OoooO = Float.NaN;

    /* JADX INFO: renamed from: com.ninja.engine.ooooo000$OooO00o */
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
        public static SparseIntArray OooOOoo;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            OooOOoo = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOooO, 1);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo0o0, 2);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OooOo, 4);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo0O, 5);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo0OO, 6);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOooo, 19);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo000, 20);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo00o, 7);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoO0o, 8);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoO0O, 9);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOoO00, 10);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo0oO, 12);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo0o, 13);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo0O0, 14);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo00, 15);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo00O, 16);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo0Oo, 17);
            OooOOoo.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOo0oo, 18);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x00b6  */
        public static void OooO00o(C4899ooooo000 c4899ooooo000, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (OooOOoo.get(index)) {
                    case 1:
                        c4899ooooo000.Oooo00O = typedArray.getFloat(index, c4899ooooo000.Oooo00O);
                        break;
                    case 2:
                        c4899ooooo000.Oooo00o = typedArray.getDimension(index, c4899ooooo000.Oooo00o);
                        break;
                    case 3:
                    case 11:
                    default:
                        StringBuilder sb = new StringBuilder();
                        sb.append("unused attribute 0x");
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(OooOOoo.get(index));
                        break;
                    case 4:
                        c4899ooooo000.Oooo0 = typedArray.getFloat(index, c4899ooooo000.Oooo0);
                        break;
                    case 5:
                        c4899ooooo000.Oooo0O0 = typedArray.getFloat(index, c4899ooooo000.Oooo0O0);
                        break;
                    case 6:
                        c4899ooooo000.Oooo0OO = typedArray.getFloat(index, c4899ooooo000.Oooo0OO);
                        break;
                    case 7:
                        c4899ooooo000.Oooo0oo = typedArray.getFloat(index, c4899ooooo000.Oooo0oo);
                        break;
                    case 8:
                        c4899ooooo000.Oooo0oO = typedArray.getFloat(index, c4899ooooo000.Oooo0oO);
                        break;
                    case 9:
                        c4899ooooo000.OooOooO = typedArray.getString(index);
                        break;
                    case 10:
                        if (C2092m7.o000Oo00) {
                            int resourceId = typedArray.getResourceId(index, c4899ooooo000.OooO0O0);
                            c4899ooooo000.OooO0O0 = resourceId;
                            if (resourceId == -1) {
                                c4899ooooo000.OooO0OO = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c4899ooooo000.OooO0OO = typedArray.getString(index);
                        } else {
                            c4899ooooo000.OooO0O0 = typedArray.getResourceId(index, c4899ooooo000.OooO0O0);
                        }
                        break;
                    case 12:
                        c4899ooooo000.OooO00o = typedArray.getInt(index, c4899ooooo000.OooO00o);
                        break;
                    case 13:
                        c4899ooooo000.OooOooo = typedArray.getInteger(index, c4899ooooo000.OooOooo);
                        break;
                    case 14:
                        c4899ooooo000.Oooo = typedArray.getFloat(index, c4899ooooo000.Oooo);
                        break;
                    case 15:
                        c4899ooooo000.OoooO00 = typedArray.getDimension(index, c4899ooooo000.OoooO00);
                        break;
                    case 16:
                        c4899ooooo000.OoooO0 = typedArray.getDimension(index, c4899ooooo000.OoooO0);
                        break;
                    case 17:
                        c4899ooooo000.OoooO0O = typedArray.getDimension(index, c4899ooooo000.OoooO0O);
                        break;
                    case 18:
                        c4899ooooo000.OoooO = typedArray.getFloat(index, c4899ooooo000.OoooO);
                        break;
                    case 19:
                        c4899ooooo000.Oooo0o0 = typedArray.getDimension(index, c4899ooooo000.Oooo0o0);
                        break;
                    case 20:
                        c4899ooooo000.Oooo0o = typedArray.getDimension(index, c4899ooooo000.Oooo0o);
                        break;
                }
            }
        }
    }

    public C4899ooooo000() {
        this.OooO0Oo = 1;
        this.OooO0o0 = new HashMap<>();
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO(HashMap<String, Integer> map) {
        if (this.OooOooo == -1) {
            return;
        }
        if (!Float.isNaN(this.Oooo00O)) {
            map.put("alpha", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo00o)) {
            map.put("elevation", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0)) {
            map.put(AbstractC4893ooooOoo.OooO, Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0O0)) {
            map.put("rotationX", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0OO)) {
            map.put("rotationY", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0o0)) {
            map.put(AbstractC4893ooooOoo.OooOO0o, Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0o)) {
            map.put(AbstractC4893ooooOoo.OooOOO0, Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.OoooO00)) {
            map.put("translationX", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.OoooO0)) {
            map.put("translationY", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.OoooO0O)) {
            map.put("translationZ", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0oO)) {
            map.put("transitionPathRotate", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo0oo)) {
            map.put("scaleX", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.Oooo)) {
            map.put("scaleY", Integer.valueOf(this.OooOooo));
        }
        if (!Float.isNaN(this.OoooO)) {
            map.put("progress", Integer.valueOf(this.OooOooo));
        }
        if (this.OooO0o0.size() > 0) {
            Iterator<String> it = this.OooO0o0.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.OooOooo));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO00o(HashMap<String, YG> map) {
        int i;
        float f;
        for (String str : map.keySet()) {
            YG yg = map.get(str);
            if (yg != null) {
                byte b = 7;
                if (str.startsWith("CUSTOM")) {
                    androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.OooO0o0.get(str.substring(7));
                    if (oooO0O0 != null) {
                        ((YG.OooO0O0) yg).OooOOO(this.OooO00o, oooO0O0);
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
                        case -1225497657:
                            if (str.equals("translationX")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1225497656:
                            if (str.equals("translationY")) {
                                b = 3;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1225497655:
                            if (str.equals("translationZ")) {
                                b = 4;
                            } else {
                                b = -1;
                            }
                            break;
                        case -1001078227:
                            if (str.equals("progress")) {
                                b = 5;
                            } else {
                                b = -1;
                            }
                            break;
                        case -908189618:
                            if (str.equals("scaleX")) {
                                b = 6;
                            } else {
                                b = -1;
                            }
                            break;
                        case -908189617:
                            if (!str.equals("scaleY")) {
                                b = -1;
                            }
                            break;
                        case -760884510:
                            if (str.equals(AbstractC4893ooooOoo.OooOO0o)) {
                                b = 8;
                            } else {
                                b = -1;
                            }
                            break;
                        case -760884509:
                            if (str.equals(AbstractC4893ooooOoo.OooOOO0)) {
                                b = 9;
                            } else {
                                b = -1;
                            }
                            break;
                        case -40300674:
                            if (str.equals(AbstractC4893ooooOoo.OooO)) {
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
                        case 37232917:
                            if (str.equals("transitionPathRotate")) {
                                b = 12;
                            } else {
                                b = -1;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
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
                            if (!Float.isNaN(this.Oooo0O0)) {
                                i = this.OooO00o;
                                f = this.Oooo0O0;
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.Oooo0OO)) {
                                i = this.OooO00o;
                                f = this.Oooo0OO;
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.OoooO00)) {
                                i = this.OooO00o;
                                f = this.OoooO00;
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.OoooO0)) {
                                i = this.OooO00o;
                                f = this.OoooO0;
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.OoooO0O)) {
                                i = this.OooO00o;
                                f = this.OoooO0O;
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.OoooO)) {
                                i = this.OooO00o;
                                f = this.OoooO;
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.Oooo0oo)) {
                                i = this.OooO00o;
                                f = this.Oooo0oo;
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.Oooo)) {
                                i = this.OooO00o;
                                f = this.Oooo;
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.Oooo0O0)) {
                                i = this.OooO00o;
                                f = this.Oooo0o0;
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.Oooo0OO)) {
                                i = this.OooO00o;
                                f = this.Oooo0o;
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.Oooo0)) {
                                i = this.OooO00o;
                                f = this.Oooo0;
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.Oooo00o)) {
                                i = this.OooO00o;
                                f = this.Oooo00o;
                            }
                            break;
                        case 12:
                            if (!Float.isNaN(this.Oooo0oO)) {
                                i = this.OooO00o;
                                f = this.Oooo0oO;
                            }
                            break;
                        case 13:
                            if (!Float.isNaN(this.Oooo00O)) {
                                i = this.OooO00o;
                                f = this.Oooo00O;
                            }
                            break;
                        default:
                            continue;
                    }
                    yg.OooO0oO(i, f);
                }
            }
        }
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    /* JADX INFO: renamed from: OooO0O0 */
    public AbstractC4893ooooOoo clone() {
        return new C4899ooooo000().OooO0OO(this);
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public AbstractC4893ooooOoo OooO0OO(AbstractC4893ooooOoo abstractC4893ooooOoo) {
        super.OooO0OO(abstractC4893ooooOoo);
        C4899ooooo000 c4899ooooo000 = (C4899ooooo000) abstractC4893ooooOoo;
        this.OooOooo = c4899ooooo000.OooOooo;
        this.Oooo000 = c4899ooooo000.Oooo000;
        this.Oooo00O = c4899ooooo000.Oooo00O;
        this.Oooo00o = c4899ooooo000.Oooo00o;
        this.Oooo0 = c4899ooooo000.Oooo0;
        this.Oooo0O0 = c4899ooooo000.Oooo0O0;
        this.Oooo0OO = c4899ooooo000.Oooo0OO;
        this.Oooo0o0 = c4899ooooo000.Oooo0o0;
        this.Oooo0o = c4899ooooo000.Oooo0o;
        this.Oooo0oO = c4899ooooo000.Oooo0oO;
        this.Oooo0oo = c4899ooooo000.Oooo0oo;
        this.Oooo = c4899ooooo000.Oooo;
        this.OoooO00 = c4899ooooo000.OoooO00;
        this.OoooO0 = c4899ooooo000.OoooO0;
        this.OoooO0O = c4899ooooo000.OoooO0O;
        this.OoooO = c4899ooooo000.OoooO;
        this.OooOooO = c4899ooooo000.OooOooO;
        return this;
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO0Oo(HashSet<String> hashSet) {
        if (!Float.isNaN(this.Oooo00O)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.Oooo00o)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.Oooo0)) {
            hashSet.add(AbstractC4893ooooOoo.OooO);
        }
        if (!Float.isNaN(this.Oooo0O0)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.Oooo0OO)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.Oooo0o0)) {
            hashSet.add(AbstractC4893ooooOoo.OooOO0o);
        }
        if (!Float.isNaN(this.Oooo0o)) {
            hashSet.add(AbstractC4893ooooOoo.OooOOO0);
        }
        if (!Float.isNaN(this.OoooO00)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.OoooO0)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.OoooO0O)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.Oooo0oO)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.Oooo0oo)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.Oooo)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.OoooO)) {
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
        OooO00o.OooO00o(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OOOoo));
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
            case -760884510:
                if (str.equals(AbstractC4893ooooOoo.OooOO0o)) {
                    b = 9;
                }
                break;
            case -760884509:
                if (str.equals(AbstractC4893ooooOoo.OooOOO0)) {
                    b = 10;
                }
                break;
            case -40300674:
                if (str.equals(AbstractC4893ooooOoo.OooO)) {
                    b = 11;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b = 12;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b = Xv.OooOo;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b = 14;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    b = 15;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b = 16;
                }
                break;
        }
        switch (b) {
            case 0:
                this.OoooO = OooOOO0(obj);
                break;
            case 1:
                this.OooOooO = obj.toString();
                break;
            case 2:
                this.Oooo0O0 = OooOOO0(obj);
                break;
            case 3:
                this.Oooo0OO = OooOOO0(obj);
                break;
            case 4:
                this.OoooO00 = OooOOO0(obj);
                break;
            case 5:
                this.OoooO0 = OooOOO0(obj);
                break;
            case 6:
                this.OoooO0O = OooOOO0(obj);
                break;
            case 7:
                this.Oooo0oo = OooOOO0(obj);
                break;
            case 8:
                this.Oooo = OooOOO0(obj);
                break;
            case 9:
                this.Oooo0o0 = OooOOO0(obj);
                break;
            case 10:
                this.Oooo0o = OooOOO0(obj);
                break;
            case 11:
                this.Oooo0 = OooOOO0(obj);
                break;
            case 12:
                this.Oooo00o = OooOOO0(obj);
                break;
            case 13:
                this.Oooo0oO = OooOOO0(obj);
                break;
            case 14:
                this.Oooo00O = OooOOO0(obj);
                break;
            case 15:
                this.OooOooo = OooOOO(obj);
                break;
            case 16:
                this.Oooo000 = OooOO0o(obj);
                break;
        }
    }

    public int OoooO() {
        return this.OooOooo;
    }
}
