package com.ninja.engine;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class YG extends AbstractC0461Au {
    public static final String OooO0oO = "ViewSpline";

    public static class OooO extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setRotationX(OooO00o(f));
        }
    }

    public static class OooO00o extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setAlpha(OooO00o(f));
        }
    }

    public static class OooO0O0 extends YG {
        public SparseArray<androidx.constraintlayout.widget.OooO0O0> OooO;
        public String OooO0oo;
        public float[] OooOO0;

        public OooO0O0(String str, SparseArray<androidx.constraintlayout.widget.OooO0O0> sparseArray) {
            this.OooO0oo = str.split(",")[1];
            this.OooO = sparseArray;
        }

        @Override // com.ninja.engine.AbstractC0461Au
        public void OooO0oO(int i, float f) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        @Override // com.ninja.engine.AbstractC0461Au
        public void OooOO0(int i) {
            int size = this.OooO.size();
            int iOooOOOo = this.OooO.valueAt(0).OooOOOo();
            double[] dArr = new double[size];
            this.OooOO0 = new float[iOooOOOo];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iOooOOOo);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = this.OooO.keyAt(i2);
                androidx.constraintlayout.widget.OooO0O0 oooO0O0ValueAt = this.OooO.valueAt(i2);
                dArr[i2] = ((double) iKeyAt) * 0.01d;
                oooO0O0ValueAt.OooOO0o(this.OooOO0);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.OooOO0;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.OooO00o = AbstractC3387oO0o0ooo.OooO00o(i, dArr, dArr2);
        }

        public void OooOOO(int i, androidx.constraintlayout.widget.OooO0O0 oooO0O0) {
            this.OooO.append(i, oooO0O0);
        }

        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            this.OooO00o.OooO0o0(f, this.OooOO0);
            C3782oOo00O0O.OooO0O0(this.OooO.valueAt(0), view, this.OooOO0);
        }
    }

    public static class OooO0OO extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setElevation(OooO00o(f));
        }
    }

    public static class OooO0o extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setPivotY(OooO00o(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.YG$OooO0o0, reason: case insensitive filesystem */
    public static class C1189OooO0o0 extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setPivotX(OooO00o(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.YG$OooO0oO, reason: case insensitive filesystem */
    public static class C1190OooO0oO extends YG {
        public boolean OooO0oo = false;

        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            Method method;
            if (view instanceof C2092m7) {
                ((C2092m7) view).setProgress(OooO00o(f));
                return;
            }
            if (this.OooO0oo) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.OooO0oo = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(OooO00o(f)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.YG$OooO0oo, reason: case insensitive filesystem */
    public static class C1191OooO0oo extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setRotation(OooO00o(f));
        }
    }

    public static class OooOO0 extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setRotationY(OooO00o(f));
        }
    }

    public static class OooOO0O extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setScaleX(OooO00o(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.YG$OooOO0o, reason: case insensitive filesystem */
    public static class C1192OooOO0o extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setScaleY(OooO00o(f));
        }
    }

    public static class OooOOO extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setTranslationY(OooO00o(f));
        }
    }

    public static class OooOOO0 extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setTranslationX(OooO00o(f));
        }
    }

    public static class OooOOOO extends YG {
        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
            view.setTranslationZ(OooO00o(f));
        }
    }

    public static YG OooOO0O(String str, SparseArray<androidx.constraintlayout.widget.OooO0O0> sparseArray) {
        return new OooO0O0(str, sparseArray);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static YG OooOO0o(String str) {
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
            case -797520672:
                if (str.equals(AbstractC4893ooooOoo.OooOo00)) {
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
            case 156108012:
                if (str.equals("waveOffset")) {
                    b = 15;
                }
                break;
        }
        switch (b) {
            case 0:
                return new OooO();
            case 1:
                return new OooOO0();
            case 2:
                return new OooOOO0();
            case 3:
                return new OooOOO();
            case 4:
                return new OooOOOO();
            case 5:
                return new C1190OooO0oO();
            case 6:
                return new OooOO0O();
            case 7:
                return new C1192OooOO0o();
            case 8:
                return new OooO00o();
            case 9:
                return new C1189OooO0o0();
            case 10:
                return new OooO0o();
            case 11:
                return new C1191OooO0oo();
            case 12:
                return new OooO0OO();
            case 13:
                return new C1188OooO0Oo();
            case 14:
                return new OooO00o();
            case 15:
                return new OooO00o();
            default:
                return null;
        }
    }

    public abstract void OooOOO0(View view, float f);

    /* JADX INFO: renamed from: com.ninja.engine.YG$OooO0Oo, reason: case insensitive filesystem */
    public static class C1188OooO0Oo extends YG {
        public void OooOOO(View view, float f, double d, double d2) {
            view.setRotation(OooO00o(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }

        @Override // com.ninja.engine.YG
        public void OooOOO0(View view, float f) {
        }
    }
}
