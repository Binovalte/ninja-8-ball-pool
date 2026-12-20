package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.oo0o0000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C4300oo0o0000 implements InterfaceC4293oo0Oooo {
    public static boolean OooOo = false;
    public static Class<?> OooOo0 = null;
    public static final String OooOo00 = "GhostViewApi21";
    public static boolean OooOo0O;
    public static Method OooOo0o;
    public static boolean OooOoO;
    public static Method OooOoO0;
    public final View OooOOoo;

    public C4300oo0o0000(@InterfaceC1485da View view) {
        this.OooOOoo = view;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static InterfaceC4293oo0Oooo OooO0O0(View view, ViewGroup viewGroup, Matrix matrix) {
        OooO0OO();
        Method method = OooOo0o;
        if (method != null) {
            try {
                return new C4300oo0o0000((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return null;
    }

    public static void OooO0OO() {
        if (OooOo) {
            return;
        }
        try {
            OooO0Oo();
            Method declaredMethod = OooOo0.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            OooOo0o = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        OooOo = true;
    }

    public static void OooO0Oo() {
        if (OooOo0O) {
            return;
        }
        try {
            OooOo0 = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException unused) {
        }
        OooOo0O = true;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static void OooO0o(View view) {
        OooO0o0();
        Method method = OooOoO0;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    public static void OooO0o0() {
        if (OooOoO) {
            return;
        }
        try {
            OooO0Oo();
            Method declaredMethod = OooOo0.getDeclaredMethod("removeGhost", View.class);
            OooOoO0 = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        OooOoO = true;
    }

    @Override // com.ninja.engine.InterfaceC4293oo0Oooo
    public void setVisibility(int i) {
        this.OooOOoo.setVisibility(i);
    }

    @Override // com.ninja.engine.InterfaceC4293oo0Oooo
    public void OooO00o(ViewGroup viewGroup, View view) {
    }
}
