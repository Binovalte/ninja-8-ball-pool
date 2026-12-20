package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.ooooooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4919ooooooOO extends AbstractC4920ooooooOo {
    public static final int OoooO = 3;
    public static final String OoooO0 = "KeyPosition";
    public static final String OoooO0O = "KeyPosition";
    public static final int OoooOO0 = 2;
    public static final int OoooOOO = 0;
    public static final String OoooOOo = "transitionEasing";
    public static final String OoooOo0 = "drawPath";
    public static final String OoooOoO = "percentWidth";
    public static final String OoooOoo = "percentHeight";
    public static final String Ooooo00 = "sizePercent";
    public static final String Ooooo0o = "percentX";
    public static final String OooooO0 = "percentY";
    public static final int OooooOO = 2;
    public static final int o000oOoO = 1;
    public String Oooo000 = null;
    public int Oooo00O = AbstractC4893ooooOoo.OooO0o;
    public int Oooo00o = 0;
    public float Oooo0 = Float.NaN;
    public float Oooo0O0 = Float.NaN;
    public float Oooo0OO = Float.NaN;
    public float Oooo0o0 = Float.NaN;
    public float Oooo0o = Float.NaN;
    public float Oooo0oO = Float.NaN;
    public int Oooo0oo = 0;
    public float Oooo = Float.NaN;
    public float OoooO00 = Float.NaN;

    /* JADX INFO: renamed from: com.ninja.engine.ooooooOO$OooO00o */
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
        public static SparseIntArray OooOOO0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            OooOOO0 = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo0o0, 1);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo000, 2);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0Ooo, 3);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOooO0, 4);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooOOOO, 5);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0Oo, 6);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0OoO, 7);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0OOO, 9);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0oOo, 8);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0Oo0, 11);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0OOo, 12);
            OooOOO0.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoo00, 10);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00bc  */
        public static void OooO0O0(C4919ooooooOO c4919ooooooOO, TypedArray typedArray) {
            float f;
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (OooOOO0.get(index)) {
                    case 1:
                        if (C2092m7.o000Oo00) {
                            int resourceId = typedArray.getResourceId(index, c4919ooooooOO.OooO0O0);
                            c4919ooooooOO.OooO0O0 = resourceId;
                            if (resourceId == -1) {
                                c4919ooooooOO.OooO0OO = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c4919ooooooOO.OooO0OO = typedArray.getString(index);
                        } else {
                            c4919ooooooOO.OooO0O0 = typedArray.getResourceId(index, c4919ooooooOO.OooO0O0);
                            continue;
                        }
                        break;
                    case 2:
                        c4919ooooooOO.OooO00o = typedArray.getInt(index, c4919ooooooOO.OooO00o);
                        continue;
                        break;
                    case 3:
                        c4919ooooooOO.Oooo000 = typedArray.peekValue(index).type == 3 ? typedArray.getString(index) : C3699oOOoO.OooOOOO[typedArray.getInteger(index, 0)];
                        continue;
                        break;
                    case 4:
                        c4919ooooooOO.OooOooO = typedArray.getInteger(index, c4919ooooooOO.OooOooO);
                        continue;
                        break;
                    case 5:
                        c4919ooooooOO.Oooo00o = typedArray.getInt(index, c4919ooooooOO.Oooo00o);
                        continue;
                        break;
                    case 6:
                        c4919ooooooOO.Oooo0OO = typedArray.getFloat(index, c4919ooooooOO.Oooo0OO);
                        continue;
                        break;
                    case 7:
                        c4919ooooooOO.Oooo0o0 = typedArray.getFloat(index, c4919ooooooOO.Oooo0o0);
                        continue;
                        break;
                    case 8:
                        f = typedArray.getFloat(index, c4919ooooooOO.Oooo0O0);
                        c4919ooooooOO.Oooo0 = f;
                        break;
                    case 9:
                        c4919ooooooOO.Oooo0oo = typedArray.getInt(index, c4919ooooooOO.Oooo0oo);
                        continue;
                        break;
                    case 10:
                        c4919ooooooOO.Oooo00O = typedArray.getInt(index, c4919ooooooOO.Oooo00O);
                        continue;
                        break;
                    case 11:
                        c4919ooooooOO.Oooo0 = typedArray.getFloat(index, c4919ooooooOO.Oooo0);
                        continue;
                        break;
                    case 12:
                        f = typedArray.getFloat(index, c4919ooooooOO.Oooo0O0);
                        break;
                    default:
                        StringBuilder sb = new StringBuilder();
                        sb.append("unused attribute 0x");
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(OooOOO0.get(index));
                        continue;
                        break;
                }
                c4919ooooooOO.Oooo0O0 = f;
            }
            int i2 = c4919ooooooOO.OooO00o;
        }
    }

    public C4919ooooooOO() {
        this.OooO0Oo = 2;
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    /* JADX INFO: renamed from: OooO0O0 */
    public AbstractC4893ooooOoo clone() {
        return new C4919ooooooOO().OooO0OO(this);
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public AbstractC4893ooooOoo OooO0OO(AbstractC4893ooooOoo abstractC4893ooooOoo) {
        super.OooO0OO(abstractC4893ooooOoo);
        C4919ooooooOO c4919ooooooOO = (C4919ooooooOO) abstractC4893ooooOoo;
        this.Oooo000 = c4919ooooooOO.Oooo000;
        this.Oooo00O = c4919ooooooOO.Oooo00O;
        this.Oooo00o = c4919ooooooOO.Oooo00o;
        this.Oooo0 = c4919ooooooOO.Oooo0;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0OO = c4919ooooooOO.Oooo0OO;
        this.Oooo0o0 = c4919ooooooOO.Oooo0o0;
        this.Oooo0o = c4919ooooooOO.Oooo0o;
        this.Oooo0oO = c4919ooooooOO.Oooo0oO;
        this.Oooo = c4919ooooooOO.Oooo;
        this.OoooO00 = c4919ooooooOO.OoooO00;
        return this;
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO0o(Context context, AttributeSet attributeSet) {
        OooO00o.OooO0O0(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0Oo0OO));
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooOO0(String str, Object obj) {
        float fOooOOO0;
        str.hashCode();
        switch (str) {
            case "transitionEasing":
                this.Oooo000 = obj.toString();
                return;
            case "percentWidth":
                this.Oooo0 = OooOOO0(obj);
                return;
            case "percentHeight":
                fOooOOO0 = OooOOO0(obj);
                break;
            case "drawPath":
                this.Oooo00o = OooOOO(obj);
                return;
            case "sizePercent":
                fOooOOO0 = OooOOO0(obj);
                this.Oooo0 = fOooOOO0;
                break;
            case "percentX":
                this.Oooo0OO = OooOOO0(obj);
                return;
            case "percentY":
                this.Oooo0o0 = OooOOO0(obj);
                return;
            default:
                return;
        }
        this.Oooo0O0 = fOooOOO0;
    }

    @Override // com.ninja.engine.AbstractC4920ooooooOo
    public void OooOOOO(int i, int i2, float f, float f2, float f3, float f4) {
        int i3 = this.Oooo0oo;
        if (i3 == 1) {
            OooOo0(f, f2, f3, f4);
        } else if (i3 != 2) {
            OooOo00(f, f2, f3, f4);
        } else {
            OooOo0O(i, i2);
        }
    }

    @Override // com.ninja.engine.AbstractC4920ooooooOo
    public float OooOOOo() {
        return this.Oooo;
    }

    @Override // com.ninja.engine.AbstractC4920ooooooOo
    public boolean OooOOo(int i, int i2, RectF rectF, RectF rectF2, float f, float f2) {
        OooOOOO(i, i2, rectF.centerX(), rectF.centerY(), rectF2.centerX(), rectF2.centerY());
        return Math.abs(f - this.Oooo) < 20.0f && Math.abs(f2 - this.OoooO00) < 20.0f;
    }

    @Override // com.ninja.engine.AbstractC4920ooooooOo
    public float OooOOo0() {
        return this.OoooO00;
    }

    @Override // com.ninja.engine.AbstractC4920ooooooOo
    public void OooOOoo(View view, RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        int i = this.Oooo0oo;
        if (i == 1) {
            OooOoO0(rectF, rectF2, f, f2, strArr, fArr);
            return;
        }
        if (i == 2) {
            OooOoO(view, rectF, rectF2, f, f2, strArr, fArr);
        } else if (i != 3) {
            OooOo(rectF, rectF2, f, f2, strArr, fArr);
        } else {
            OooOo0o(rectF, rectF2, f, f2, strArr, fArr);
        }
    }

    public void OooOo(RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fCenterX2 = rectF2.centerX() - fCenterX;
        float fCenterY2 = rectF2.centerY() - fCenterY;
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = (f - fCenterX) / fCenterX2;
            strArr[1] = "percentY";
            fArr[1] = (f2 - fCenterY) / fCenterY2;
            return;
        }
        float f3 = (f - fCenterX) / fCenterX2;
        if ("percentX".equals(str)) {
            fArr[0] = f3;
            fArr[1] = (f2 - fCenterY) / fCenterY2;
        } else {
            fArr[1] = f3;
            fArr[0] = (f2 - fCenterY) / fCenterY2;
        }
    }

    public final void OooOo0(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = this.Oooo0OO;
        float f8 = this.Oooo0o0;
        this.Oooo = f + (f5 * f7) + ((-f6) * f8);
        this.OoooO00 = f2 + (f6 * f7) + (f5 * f8);
    }

    public final void OooOo00(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = Float.isNaN(this.Oooo0OO) ? 0.0f : this.Oooo0OO;
        float f8 = Float.isNaN(this.Oooo0oO) ? 0.0f : this.Oooo0oO;
        float f9 = Float.isNaN(this.Oooo0o0) ? 0.0f : this.Oooo0o0;
        this.Oooo = (int) (f + (f7 * f5) + ((Float.isNaN(this.Oooo0o) ? 0.0f : this.Oooo0o) * f6));
        this.OoooO00 = (int) (f2 + (f5 * f8) + (f6 * f9));
    }

    public final void OooOo0O(int i, int i2) {
        float f = this.Oooo0OO;
        float f2 = 0;
        this.Oooo = (i * f) + f2;
        this.OoooO00 = (i2 * f) + f2;
    }

    public void OooOo0o(RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fCenterX2 = rectF2.centerX();
        float fCenterY2 = rectF2.centerY();
        if (fCenterX > fCenterX2) {
            fCenterX2 = fCenterX;
            fCenterX = fCenterX2;
        }
        if (fCenterY <= fCenterY2) {
            fCenterY2 = fCenterY;
            fCenterY = fCenterY2;
        }
        float f3 = fCenterX2 - fCenterX;
        float f4 = fCenterY - fCenterY2;
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = (f - fCenterX) / f3;
            strArr[1] = "percentY";
            fArr[1] = (f2 - fCenterY2) / f4;
            return;
        }
        float f5 = (f - fCenterX) / f3;
        if ("percentX".equals(str)) {
            fArr[0] = f5;
            fArr[1] = (f2 - fCenterY2) / f4;
        } else {
            fArr[1] = f5;
            fArr[0] = (f2 - fCenterY2) / f4;
        }
    }

    public void OooOoO(View view, RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        rectF.centerX();
        rectF.centerY();
        rectF2.centerX();
        rectF2.centerY();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = f / width;
            strArr[1] = "percentY";
            fArr[1] = f2 / height;
            return;
        }
        float f3 = f / width;
        if ("percentX".equals(str)) {
            fArr[0] = f3;
            fArr[1] = f2 / height;
        } else {
            fArr[1] = f3;
            fArr[0] = f2 / height;
        }
    }

    public void OooOoO0(RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr) {
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float fCenterX2 = rectF2.centerX() - fCenterX;
        float fCenterY2 = rectF2.centerY() - fCenterY;
        float fHypot = (float) Math.hypot(fCenterX2, fCenterY2);
        if (fHypot < 1.0E-4d) {
            System.out.println("distance ~ 0");
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        float f3 = fCenterX2 / fHypot;
        float f4 = fCenterY2 / fHypot;
        float f5 = f2 - fCenterY;
        float f6 = f - fCenterX;
        float f7 = ((f3 * f5) - (f6 * f4)) / fHypot;
        float f8 = ((f3 * f6) + (f4 * f5)) / fHypot;
        String str = strArr[0];
        if (str != null) {
            if ("percentX".equals(str)) {
                fArr[0] = f8;
                fArr[1] = f7;
                return;
            }
            return;
        }
        strArr[0] = "percentX";
        strArr[1] = "percentY";
        fArr[0] = f8;
        fArr[1] = f7;
    }

    public void OooOoOO(int i) {
        this.Oooo0oo = i;
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO00o(HashMap<String, YG> map) {
    }
}
