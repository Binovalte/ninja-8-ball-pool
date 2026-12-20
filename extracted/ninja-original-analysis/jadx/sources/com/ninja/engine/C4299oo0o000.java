package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ninja.engine.oo0o000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class C4299oo0o000 extends ViewGroup implements InterfaceC4293oo0Oooo {
    public ViewGroup OooOOoo;
    public final ViewTreeObserver.OnPreDrawListener OooOo;
    public final View OooOo0;
    public View OooOo00;
    public int OooOo0O;

    @InterfaceC0711Ka
    public Matrix OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.oo0o000$OooO00o */
    public class OooO00o implements ViewTreeObserver.OnPreDrawListener {
        public OooO00o() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            C4299oo0o000.this.postInvalidateOnAnimation();
            C4299oo0o000 c4299oo0o000 = C4299oo0o000.this;
            ViewGroup viewGroup = c4299oo0o000.OooOOoo;
            if (viewGroup == null || (view = c4299oo0o000.OooOo00) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            C4299oo0o000.this.OooOOoo.postInvalidateOnAnimation();
            C4299oo0o000 c4299oo0o001 = C4299oo0o000.this;
            c4299oo0o001.OooOOoo = null;
            c4299oo0o001.OooOo00 = null;
            return true;
        }
    }

    public C4299oo0o000(View view) {
        super(view.getContext());
        this.OooOo = new OooO00o();
        this.OooOo0 = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    public static C4299oo0o000 OooO0O0(View view, ViewGroup viewGroup, Matrix matrix) {
        int i;
        C4295oo0OoooO c4295oo0OoooO;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        C4295oo0OoooO c4295oo0OoooOOooO0O0 = C4295oo0OoooO.OooO0O0(viewGroup);
        C4299oo0o000 c4299oo0o000OooO0o0 = OooO0o0(view);
        if (c4299oo0o000OooO0o0 == null || (c4295oo0OoooO = (C4295oo0OoooO) c4299oo0o000OooO0o0.getParent()) == c4295oo0OoooOOooO0O0) {
            i = 0;
        } else {
            i = c4299oo0o000OooO0o0.OooOo0O;
            c4295oo0OoooO.removeView(c4299oo0o000OooO0o0);
            c4299oo0o000OooO0o0 = null;
        }
        if (c4299oo0o000OooO0o0 == null) {
            if (matrix == null) {
                matrix = new Matrix();
                OooO0OO(view, viewGroup, matrix);
            }
            c4299oo0o000OooO0o0 = new C4299oo0o000(view);
            c4299oo0o000OooO0o0.OooO0oo(matrix);
            if (c4295oo0OoooOOooO0O0 == null) {
                c4295oo0OoooOOooO0O0 = new C4295oo0OoooO(viewGroup);
            } else {
                c4295oo0OoooOOooO0O0.OooO0oO();
            }
            OooO0Oo(viewGroup, c4295oo0OoooOOooO0O0);
            OooO0Oo(viewGroup, c4299oo0o000OooO0o0);
            c4295oo0OoooOOooO0O0.OooO00o(c4299oo0o000OooO0o0);
            c4299oo0o000OooO0o0.OooOo0O = i;
        } else if (matrix != null) {
            c4299oo0o000OooO0o0.OooO0oo(matrix);
        }
        c4299oo0o000OooO0o0.OooOo0O++;
        return c4299oo0o000OooO0o0;
    }

    public static void OooO0OO(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        C5157sH.OooO0oo(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        C5157sH.OooO(viewGroup, matrix);
    }

    public static void OooO0Oo(View view, View view2) {
        C5157sH.OooO0o0(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    public static void OooO0o(View view) {
        C4299oo0o000 c4299oo0o000OooO0o0 = OooO0o0(view);
        if (c4299oo0o000OooO0o0 != null) {
            int i = c4299oo0o000OooO0o0.OooOo0O - 1;
            c4299oo0o000OooO0o0.OooOo0O = i;
            if (i <= 0) {
                ((C4295oo0OoooO) c4299oo0o000OooO0o0.getParent()).removeView(c4299oo0o000OooO0o0);
            }
        }
    }

    public static C4299oo0o000 OooO0o0(View view) {
        return (C4299oo0o000) view.getTag(C0749Lj.OooO00o.OooO00o);
    }

    public static void OooO0oO(@InterfaceC1485da View view, @InterfaceC0711Ka C4299oo0o000 c4299oo0o000) {
        view.setTag(C0749Lj.OooO00o.OooO00o, c4299oo0o000);
    }

    @Override // com.ninja.engine.InterfaceC4293oo0Oooo
    public void OooO00o(ViewGroup viewGroup, View view) {
        this.OooOOoo = viewGroup;
        this.OooOo00 = view;
    }

    public void OooO0oo(@InterfaceC1485da Matrix matrix) {
        this.OooOo0o = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OooO0oO(this.OooOo0, this);
        this.OooOo0.getViewTreeObserver().addOnPreDrawListener(this.OooOo);
        C5157sH.OooO0oO(this.OooOo0, 4);
        if (this.OooOo0.getParent() != null) {
            ((View) this.OooOo0.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.OooOo0.getViewTreeObserver().removeOnPreDrawListener(this.OooOo);
        C5157sH.OooO0oO(this.OooOo0, 0);
        OooO0oO(this.OooOo0, null);
        if (this.OooOo0.getParent() != null) {
            ((View) this.OooOo0.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        C2911o0o0O000.OooO00o(canvas, true);
        canvas.setMatrix(this.OooOo0o);
        C5157sH.OooO0oO(this.OooOo0, 0);
        this.OooOo0.invalidate();
        C5157sH.OooO0oO(this.OooOo0, 4);
        drawChild(canvas, this.OooOo0, getDrawingTime());
        C2911o0o0O000.OooO00o(canvas, false);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC4293oo0Oooo
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (OooO0o0(this.OooOo0) == this) {
            C5157sH.OooO0oO(this.OooOo0, i == 0 ? 4 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
