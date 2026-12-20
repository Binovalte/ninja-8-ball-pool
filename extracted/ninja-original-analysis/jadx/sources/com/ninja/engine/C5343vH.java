package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.vH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5343vH {
    public static final String OooO0O0 = "ViewUtilsApi19";
    public static boolean OooO0OO = true;
    public static Method OooO0Oo = null;
    public static Field OooO0o = null;
    public static boolean OooO0o0 = false;
    public static boolean OooO0oO = false;
    public static final int OooO0oo = 12;
    public float[] OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.vH$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static float OooO00o(View view) {
            return view.getTransitionAlpha();
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(View view, float f) {
            view.setTransitionAlpha(f);
        }
    }

    public void OooO(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            OooO(view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    @SuppressLint({"PrivateApi", "SoonBlockedPrivateApi"})
    public final void OooO0O0() {
        if (OooO0o0) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            OooO0Oo = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        OooO0o0 = true;
    }

    @SuppressLint({"NewApi"})
    public float OooO0OO(@InterfaceC1485da View view) {
        if (OooO0OO) {
            try {
                return OooO00o.OooO00o(view);
            } catch (NoSuchMethodError unused) {
                OooO0OO = false;
            }
        }
        return view.getAlpha();
    }

    @SuppressLint({"BanUncheckedReflection"})
    public void OooO0o(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        OooO0O0();
        Method method = OooO0Oo;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    public void OooO0o0(@InterfaceC1485da View view, @InterfaceC0711Ka Matrix matrix) {
        if (matrix == null || matrix.isIdentity()) {
            view.setPivotX(view.getWidth() / 2);
            view.setPivotY(view.getHeight() / 2);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotation(0.0f);
            return;
        }
        float[] fArr = this.OooO00o;
        if (fArr == null) {
            fArr = new float[9];
            this.OooO00o = fArr;
        }
        matrix.getValues(fArr);
        float f = fArr[3];
        float fSqrt = ((float) Math.sqrt(1.0f - (f * f))) * (fArr[0] < 0.0f ? -1 : 1);
        float degrees = (float) Math.toDegrees(Math.atan2(f, fSqrt));
        float f2 = fArr[0] / fSqrt;
        float f3 = fArr[4] / fSqrt;
        float f4 = fArr[2];
        float f5 = fArr[5];
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setTranslationX(f4);
        view.setTranslationY(f5);
        view.setRotation(degrees);
        view.setScaleX(f2);
        view.setScaleY(f3);
    }

    @SuppressLint({"NewApi"})
    public void OooO0oO(@InterfaceC1485da View view, float f) {
        if (OooO0OO) {
            try {
                OooO00o.OooO0O0(view, f);
                return;
            } catch (NoSuchMethodError unused) {
                OooO0OO = false;
            }
        }
        view.setAlpha(f);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public void OooO0oo(@InterfaceC1485da View view, int i) {
        if (!OooO0oO) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                OooO0o = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            OooO0oO = true;
        }
        Field field = OooO0o;
        if (field != null) {
            try {
                OooO0o.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void OooOO0(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            OooOO0(view2, matrix);
            matrix.postTranslate(view2.getScrollX(), view2.getScrollY());
        }
        matrix.postTranslate(-view.getLeft(), -view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        Matrix matrix3 = new Matrix();
        if (matrix2.invert(matrix3)) {
            matrix.postConcat(matrix3);
        }
    }

    public void OooO00o(@InterfaceC1485da View view) {
    }

    public void OooO0Oo(@InterfaceC1485da View view) {
    }
}
