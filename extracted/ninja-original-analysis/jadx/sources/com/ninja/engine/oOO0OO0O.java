package com.ninja.engine;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class oOO0OO0O {
    public static final ThreadLocal<Matrix> OooO00o = new ThreadLocal<>();
    public static final ThreadLocal<RectF> OooO0O0 = new ThreadLocal<>();

    public static void OooO00o(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC1485da Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        OooO0OO(viewGroup, view, rect);
    }

    public static void OooO0O0(ViewParent viewParent, @InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        Object parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            View view2 = (View) parent;
            OooO0O0(viewParent, view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (view.getMatrix().isIdentity()) {
            return;
        }
        matrix.preConcat(view.getMatrix());
    }

    public static void OooO0OO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC1485da Rect rect) {
        ThreadLocal<Matrix> threadLocal = OooO00o;
        Matrix matrix = threadLocal.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal.set(matrix);
        } else {
            matrix.reset();
        }
        OooO0O0(viewGroup, view, matrix);
        ThreadLocal<RectF> threadLocal2 = OooO0O0;
        RectF rectF = threadLocal2.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal2.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }
}
