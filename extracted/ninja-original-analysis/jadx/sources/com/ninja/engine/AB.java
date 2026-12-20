package com.ninja.engine;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.transition.PathMotion;
import android.transition.PatternPathMotion;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class AB {
    public static final int OooO00o = -1;

    @InterfaceC2615o0O00Ooo
    public static final int OooO0O0 = 0;
    public static final int OooO0OO = 0;
    public static final int OooO0Oo = 1;
    public static final RectF OooO0o0 = new RectF();

    public class OooO00o implements OooO0O0 {
        public final /* synthetic */ RectF OooO00o;
        public final /* synthetic */ RectF OooO0O0;
        public final /* synthetic */ float OooO0OO;
        public final /* synthetic */ float OooO0Oo;
        public final /* synthetic */ float OooO0o0;

        public OooO00o(RectF rectF, RectF rectF2, float f, float f2, float f3) {
            this.OooO00o = rectF;
            this.OooO0O0 = rectF2;
            this.OooO0OO = f;
            this.OooO0Oo = f2;
            this.OooO0o0 = f3;
        }

        @Override // com.ninja.engine.AB.OooO0O0
        @InterfaceC1485da
        public InterfaceC3335oO0OoO00 OooO00o(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO01) {
            return new C0876OooOOoo(AB.OooOOO(interfaceC3335oO0OoO00.OooO00o(this.OooO00o), interfaceC3335oO0OoO01.OooO00o(this.OooO0O0), this.OooO0OO, this.OooO0Oo, this.OooO0o0));
        }
    }

    public interface OooO0O0 {
        @InterfaceC1485da
        InterfaceC3335oO0OoO00 OooO00o(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO01);
    }

    public static RectF OooO(View view) {
        return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    public static float OooO0O0(@InterfaceC1485da RectF rectF) {
        return rectF.width() * rectF.height();
    }

    public static C0668Iq OooO0OO(C0668Iq c0668Iq, final RectF rectF) {
        return c0668Iq.OooOoO0(new C0668Iq.OooO0OO() { // from class: com.ninja.engine.yB
            @Override // com.ninja.engine.C0668Iq.OooO0OO
            public final InterfaceC3335oO0OoO00 OooO00o(InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
                return C5490xl.OooO0O0(rectF, interfaceC3335oO0OoO00);
            }
        });
    }

    public static Shader OooO0Oo(@InterfaceC3158oO0000O int i) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, 0.0f, i, i, Shader.TileMode.CLAMP);
    }

    public static View OooO0o(View view, @InterfaceC4558ooOOOoO int i) {
        String resourceName = view.getResources().getResourceName(i);
        while (view != null) {
            if (view.getId() != i) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        throw new IllegalArgumentException(resourceName + " is not a valid ancestor");
    }

    @InterfaceC1485da
    public static <T> T OooO0o0(@InterfaceC0711Ka T t, @InterfaceC1485da T t2) {
        return t != null ? t : t2;
    }

    public static View OooO0oO(View view, @InterfaceC4558ooOOOoO int i) {
        View viewFindViewById = view.findViewById(i);
        return viewFindViewById != null ? viewFindViewById : OooO0o(view, i);
    }

    public static RectF OooO0oo(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new RectF(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    public static Rect OooOO0(View view) {
        return new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    public static boolean OooOO0O(C0668Iq c0668Iq, RectF rectF) {
        return (c0668Iq.OooOOo().OooO00o(rectF) == 0.0f && c0668Iq.OooOo00().OooO00o(rectF) == 0.0f && c0668Iq.OooOO0o().OooO00o(rectF) == 0.0f && c0668Iq.OooOO0().OooO00o(rectF) == 0.0f) ? false : true;
    }

    public static float OooOOO(float f, float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f3, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f4, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f5) {
        return OooOOOO(f, f2, f3, f4, f5, false);
    }

    public static float OooOOO0(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    public static float OooOOOO(float f, float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f3, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f4, @InterfaceC4054oo000OO(from = 0.0d) float f5, boolean z) {
        if (z && (f5 < 0.0f || f5 > 1.0f)) {
            return OooOOO0(f, f2, f5);
        }
        if (f5 < f3) {
            return f;
        }
        return f5 > f4 ? f2 : OooOOO0(f, f2, (f5 - f3) / (f4 - f3));
    }

    public static int OooOOOo(int i, int i2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f3) {
        if (f3 < f) {
            return i;
        }
        return f3 > f2 ? i2 : (int) OooOOO0(i, i2, (f3 - f) / (f2 - f));
    }

    public static void OooOOo(TransitionSet transitionSet, @InterfaceC0711Ka Transition transition) {
        if (transition != null) {
            transitionSet.addTransition(transition);
        }
    }

    public static C0668Iq OooOOo0(C0668Iq c0668Iq, C0668Iq c0668Iq2, RectF rectF, RectF rectF2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f3) {
        if (f3 < f) {
            return c0668Iq;
        }
        return f3 > f2 ? c0668Iq2 : OooOoO(c0668Iq, c0668Iq2, rectF, new OooO00o(rectF, rectF2, f, f2, f3));
    }

    public static boolean OooOOoo(Transition transition, Context context, @InterfaceC2615o0O00Ooo int i) {
        int iOooO0o;
        if (i == 0 || transition.getDuration() != -1 || (iOooO0o = C5333v7.OooO0o(context, i, -1)) == -1) {
            return false;
        }
        transition.setDuration(iOooO0o);
        return true;
    }

    public static int OooOo(Canvas canvas, Rect rect, int i) {
        RectF rectF = OooO0o0;
        rectF.set(rect);
        return canvas.saveLayerAlpha(rectF, i);
    }

    public static boolean OooOo0(Transition transition, Context context, @InterfaceC2615o0O00Ooo int i) {
        PathMotion pathMotionOooOo0o;
        if (i == 0 || (pathMotionOooOo0o = OooOo0o(context, i)) == null) {
            return false;
        }
        transition.setPathMotion(pathMotionOooOo0o);
        return true;
    }

    public static boolean OooOo00(Transition transition, Context context, @InterfaceC2615o0O00Ooo int i, TimeInterpolator timeInterpolator) {
        if (i == 0 || transition.getInterpolator() != null) {
            return false;
        }
        transition.setInterpolator(C5333v7.OooO0oO(context, i, timeInterpolator));
        return true;
    }

    public static void OooOo0O(TransitionSet transitionSet, @InterfaceC0711Ka Transition transition) {
        if (transition != null) {
            transitionSet.removeTransition(transition);
        }
    }

    @InterfaceC0711Ka
    public static PathMotion OooOo0o(Context context, @InterfaceC2615o0O00Ooo int i) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.type;
        if (i2 != 16) {
            if (i2 == 3) {
                return new PatternPathMotion(C0801Nd.OooO0o0(String.valueOf(typedValue.string)));
            }
            throw new IllegalArgumentException("Motion path theme attribute must either be an enum value or path data string");
        }
        int i3 = typedValue.data;
        if (i3 == 0) {
            return null;
        }
        if (i3 == 1) {
            return new C1948k1();
        }
        throw new IllegalArgumentException("Invalid motion path type: " + i3);
    }

    public static C0668Iq OooOoO(C0668Iq c0668Iq, C0668Iq c0668Iq2, RectF rectF, OooO0O0 oooO0O0) {
        return (OooOO0O(c0668Iq, rectF) ? c0668Iq : c0668Iq2).OooOo0O().Oooo0o0(oooO0O0.OooO00o(c0668Iq.OooOOo(), c0668Iq2.OooOOo())).OoooO00(oooO0O0.OooO00o(c0668Iq.OooOo00(), c0668Iq2.OooOo00())).OooOoO0(oooO0O0.OooO00o(c0668Iq.OooOO0(), c0668Iq2.OooOO0())).OooOooO(oooO0O0.OooO00o(c0668Iq.OooOO0o(), c0668Iq2.OooOO0o())).OooOOO0();
    }

    public static void OooOoO0(Canvas canvas, Rect rect, float f, float f2, float f3, int i, C2906o0o00ooO.OooO00o oooO00o) {
        if (i <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        if (i < 255) {
            OooOo(canvas, rect, i);
        }
        oooO00o.OooO00o(canvas);
        canvas.restoreToCount(iSave);
    }
}
