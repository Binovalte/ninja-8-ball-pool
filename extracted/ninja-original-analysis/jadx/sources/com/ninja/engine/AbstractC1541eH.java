package com.ninja.engine;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.eH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1541eH extends AbstractC5442wz {
    public static final String OooOOOo = "ViewTimeCycle";

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO */
    public static class OooO extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setScaleX(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO00o */
    public static class OooO00o extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setAlpha(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO0O0 */
    public static class OooO0O0 extends AbstractC1541eH {
        public SparseArray<androidx.constraintlayout.widget.OooO0O0> OooOOo;
        public String OooOOo0;
        public SparseArray<float[]> OooOOoo = new SparseArray<>();
        public float[] OooOo00;

        public OooO0O0(String str, SparseArray<androidx.constraintlayout.widget.OooO0O0> sparseArray) {
            this.OooOOo0 = str.split(",")[1];
            this.OooOOo = sparseArray;
        }

        @Override // com.ninja.engine.AbstractC5442wz
        public void OooO0OO(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("Wrong call for custom attribute");
        }

        @Override // com.ninja.engine.AbstractC5442wz
        public void OooO0o(int i) {
            int size = this.OooOOo.size();
            int iOooOOOo = this.OooOOo.valueAt(0).OooOOOo();
            double[] dArr = new double[size];
            int i2 = iOooOOOo + 2;
            this.OooOo00 = new float[i2];
            this.OooO0oO = new float[iOooOOOo];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int iKeyAt = this.OooOOo.keyAt(i3);
                androidx.constraintlayout.widget.OooO0O0 oooO0O0ValueAt = this.OooOOo.valueAt(i3);
                float[] fArrValueAt = this.OooOOoo.valueAt(i3);
                dArr[i3] = ((double) iKeyAt) * 0.01d;
                oooO0O0ValueAt.OooOO0o(this.OooOo00);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.OooOo00;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                double[] dArr3 = dArr2[i3];
                dArr3[iOooOOOo] = fArrValueAt[0];
                dArr3[iOooOOOo + 1] = fArrValueAt[1];
            }
            this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(i, dArr, dArr2);
        }

        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            this.OooO00o.OooO0o0(f, this.OooOo00);
            float[] fArr = this.OooOo00;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.OooO;
            if (Float.isNaN(this.OooOO0)) {
                float fOooO00o = c4898ooooo00.OooO00o(view, this.OooOOo0, 0);
                this.OooOO0 = fOooO00o;
                if (Float.isNaN(fOooO00o)) {
                    this.OooOO0 = 0.0f;
                }
            }
            float f4 = (float) ((((double) this.OooOO0) + ((j2 * 1.0E-9d) * ((double) f2))) % 1.0d);
            this.OooOO0 = f4;
            this.OooO = j;
            float fOooO00o2 = OooO00o(f4);
            this.OooO0oo = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.OooO0oO;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.OooO0oo;
                float f5 = this.OooOo00[i];
                this.OooO0oo = z | (((double) f5) != 0.0d);
                fArr2[i] = (f5 * fOooO00o2) + f3;
                i++;
            }
            C3782oOo00O0O.OooO0O0(this.OooOOo.valueAt(0), view, this.OooO0oO);
            if (f2 != 0.0f) {
                this.OooO0oo = true;
            }
            return this.OooO0oo;
        }

        public void OooOO0O(int i, androidx.constraintlayout.widget.OooO0O0 oooO0O0, float f, int i2, float f2) {
            this.OooOOo.append(i, oooO0O0);
            this.OooOOoo.append(i, new float[]{f, f2});
            this.OooO0O0 = Math.max(this.OooO0O0, i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO0OO */
    public static class OooO0OO extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setElevation(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO0Oo, reason: case insensitive filesystem */
    public static class C1542OooO0Oo extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            return this.OooO0oo;
        }

        public boolean OooOO0O(View view, C4898ooooo00 c4898ooooo00, float f, long j, double d, double d2) {
            view.setRotation(OooO0oO(f, j, view, c4898ooooo00) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO0o */
    public static class OooO0o extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setRotation(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO0o0, reason: case insensitive filesystem */
    public static class C1543OooO0o0 extends AbstractC1541eH {
        public boolean OooOOo0 = false;

        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            Method method;
            if (view instanceof C2092m7) {
                ((C2092m7) view).setProgress(OooO0oO(f, j, view, c4898ooooo00));
            } else {
                if (this.OooOOo0) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.OooOOo0 = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(OooO0oO(f, j, view, c4898ooooo00)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO0oO, reason: case insensitive filesystem */
    public static class C1544OooO0oO extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setRotationX(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooO0oo, reason: case insensitive filesystem */
    public static class C1545OooO0oo extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setRotationY(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooOO0 */
    public static class OooOO0 extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setScaleY(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooOO0O */
    public static class OooOO0O extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setTranslationX(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooOO0o, reason: case insensitive filesystem */
    public static class C1546OooOO0o extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setTranslationY(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.eH$OooOOO0 */
    public static class OooOOO0 extends AbstractC1541eH {
        @Override // com.ninja.engine.AbstractC1541eH
        public boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00) {
            view.setTranslationZ(OooO0oO(f, j, view, c4898ooooo00));
            return this.OooO0oo;
        }
    }

    public static AbstractC1541eH OooO(String str, long j) {
        AbstractC1541eH c1544OooO0oO;
        str.hashCode();
        switch (str) {
            case "rotationX":
                c1544OooO0oO = new C1544OooO0oO();
                break;
            case "rotationY":
                c1544OooO0oO = new C1545OooO0oo();
                break;
            case "translationX":
                c1544OooO0oO = new OooOO0O();
                break;
            case "translationY":
                c1544OooO0oO = new C1546OooOO0o();
                break;
            case "translationZ":
                c1544OooO0oO = new OooOOO0();
                break;
            case "progress":
                c1544OooO0oO = new C1543OooO0o0();
                break;
            case "scaleX":
                c1544OooO0oO = new OooO();
                break;
            case "scaleY":
                c1544OooO0oO = new OooOO0();
                break;
            case "rotation":
                c1544OooO0oO = new OooO0o();
                break;
            case "elevation":
                c1544OooO0oO = new OooO0OO();
                break;
            case "transitionPathRotate":
                c1544OooO0oO = new C1542OooO0Oo();
                break;
            case "alpha":
                c1544OooO0oO = new OooO00o();
                break;
            default:
                return null;
        }
        c1544OooO0oO.OooO0Oo(j);
        return c1544OooO0oO;
    }

    public static AbstractC1541eH OooO0oo(String str, SparseArray<androidx.constraintlayout.widget.OooO0O0> sparseArray) {
        return new OooO0O0(str, sparseArray);
    }

    public float OooO0oO(float f, long j, View view, C4898ooooo00 c4898ooooo00) {
        this.OooO00o.OooO0o0(f, this.OooO0oO);
        float[] fArr = this.OooO0oO;
        float f2 = fArr[1];
        if (f2 == 0.0f) {
            this.OooO0oo = false;
            return fArr[2];
        }
        if (Float.isNaN(this.OooOO0)) {
            float fOooO00o = c4898ooooo00.OooO00o(view, this.OooO0o, 0);
            this.OooOO0 = fOooO00o;
            if (Float.isNaN(fOooO00o)) {
                this.OooOO0 = 0.0f;
            }
        }
        float f3 = (float) ((((double) this.OooOO0) + (((j - this.OooO) * 1.0E-9d) * ((double) f2))) % 1.0d);
        this.OooOO0 = f3;
        c4898ooooo00.OooO0O0(view, this.OooO0o, 0, f3);
        this.OooO = j;
        float f4 = this.OooO0oO[0];
        float fOooO00o2 = (OooO00o(this.OooOO0) * f4) + this.OooO0oO[2];
        this.OooO0oo = (f4 == 0.0f && f2 == 0.0f) ? false : true;
        return fOooO00o2;
    }

    public abstract boolean OooOO0(View view, float f, long j, C4898ooooo00 c4898ooooo00);
}
