package com.ninja.engine;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class JG extends AbstractC4910oooooOo0 {
    public static final String OooO = "ViewOscillator";

    public static class OooO extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setScaleX(OooO00o(f));
        }
    }

    public static class OooO00o extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setAlpha(OooO00o(f));
        }
    }

    public static class OooO0O0 extends JG {
        public float[] OooOO0 = new float[1];
        public androidx.constraintlayout.widget.OooO0O0 OooOO0O;

        @Override // com.ninja.engine.AbstractC4910oooooOo0
        public void OooO0o0(Object obj) {
            this.OooOO0O = (androidx.constraintlayout.widget.OooO0O0) obj;
        }

        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            this.OooOO0[0] = OooO00o(f);
            C3782oOo00O0O.OooO0O0(this.OooOO0O, view, this.OooOO0);
        }
    }

    public static class OooO0OO extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setElevation(OooO00o(f));
        }
    }

    public static class OooO0o extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setRotation(OooO00o(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.JG$OooO0o0, reason: case insensitive filesystem */
    public static class C0681OooO0o0 extends JG {
        public boolean OooOO0 = false;

        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            Method method;
            if (view instanceof C2092m7) {
                ((C2092m7) view).setProgress(OooO00o(f));
                return;
            }
            if (this.OooOO0) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.OooOO0 = true;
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

    /* JADX INFO: renamed from: com.ninja.engine.JG$OooO0oO, reason: case insensitive filesystem */
    public static class C0682OooO0oO extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setRotationX(OooO00o(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.JG$OooO0oo, reason: case insensitive filesystem */
    public static class C0683OooO0oo extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setRotationY(OooO00o(f));
        }
    }

    public static class OooOO0 extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setScaleY(OooO00o(f));
        }
    }

    public static class OooOO0O extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setTranslationX(OooO00o(f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.JG$OooOO0o, reason: case insensitive filesystem */
    public static class C0684OooOO0o extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setTranslationY(OooO00o(f));
        }
    }

    public static class OooOOO0 extends JG {
        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
            view.setTranslationZ(OooO00o(f));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static JG OooOO0o(String str) {
        if (str.startsWith("CUSTOM")) {
            return new OooO0O0();
        }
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
        }
        switch (b) {
            case 0:
                return new C0682OooO0oO();
            case 1:
                return new C0683OooO0oo();
            case 2:
                return new OooOO0O();
            case 3:
                return new C0684OooOO0o();
            case 4:
                return new OooOOO0();
            case 5:
                return new C0681OooO0o0();
            case 6:
                return new OooO();
            case 7:
                return new OooOO0();
            case 8:
                return new OooO00o();
            case 9:
                return new OooO0o();
            case 10:
                return new OooO0OO();
            case 11:
                return new C0680OooO0Oo();
            case 12:
                return new OooO00o();
            case 13:
                return new OooO00o();
            default:
                return null;
        }
    }

    public abstract void OooOOO0(View view, float f);

    /* JADX INFO: renamed from: com.ninja.engine.JG$OooO0Oo, reason: case insensitive filesystem */
    public static class C0680OooO0Oo extends JG {
        public void OooOOO(View view, float f, double d, double d2) {
            view.setRotation(OooO00o(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }

        @Override // com.ninja.engine.JG
        public void OooOOO0(View view, float f) {
        }
    }
}
