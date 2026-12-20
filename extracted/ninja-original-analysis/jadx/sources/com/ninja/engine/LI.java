package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class LI {
    public static final boolean OooO0O0 = false;
    public static final String OooO0OO = "WindowInsetsAnimCompat";
    public C0739OooO0o0 OooO00o;

    public static final class OooO00o {
        public final C4659ooOoOoOO OooO00o;
        public final C4659ooOoOoOO OooO0O0;

        @InterfaceC1300am(30)
        public OooO00o(@InterfaceC1485da WindowInsetsAnimation.Bounds bounds) {
            this.OooO00o = C0738OooO0Oo.OooOO0O(bounds);
            this.OooO0O0 = C0738OooO0Oo.OooOO0(bounds);
        }

        @InterfaceC1300am(30)
        @InterfaceC1485da
        public static OooO00o OooO0o0(@InterfaceC1485da WindowInsetsAnimation.Bounds bounds) {
            return new OooO00o(bounds);
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooO00o() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooO0O0() {
            return this.OooO0O0;
        }

        @InterfaceC1485da
        public OooO00o OooO0OO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            return new OooO00o(C2109mJ.OooOoO(this.OooO00o, c4659ooOoOoOO.OooO00o, c4659ooOoOoOO.OooO0O0, c4659ooOoOoOO.OooO0OO, c4659ooOoOoOO.OooO0Oo), C2109mJ.OooOoO(this.OooO0O0, c4659ooOoOoOO.OooO00o, c4659ooOoOoOO.OooO0O0, c4659ooOoOoOO.OooO0OO, c4659ooOoOoOO.OooO0Oo));
        }

        @InterfaceC1300am(30)
        @InterfaceC1485da
        public WindowInsetsAnimation.Bounds OooO0Oo() {
            return C0738OooO0Oo.OooO(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.OooO00o + " upper=" + this.OooO0O0 + "}";
        }

        public OooO00o(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO2) {
            this.OooO00o = c4659ooOoOoOO;
            this.OooO0O0 = c4659ooOoOoOO2;
        }
    }

    @InterfaceC1300am(21)
    public static class OooO0OO extends C0739OooO0o0 {
        public static final Interpolator OooO0o = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        public static final Interpolator OooO0oO = new C3923oOoo0Oo();
        public static final Interpolator OooO0oo = new DecelerateInterpolator();

        @InterfaceC1300am(21)
        public static class OooO00o implements View.OnApplyWindowInsetsListener {
            public static final int OooO0OO = 160;
            public final OooO0O0 OooO00o;
            public C2109mJ OooO0O0;

            /* JADX INFO: renamed from: com.ninja.engine.LI$OooO0OO$OooO00o$OooO00o, reason: collision with other inner class name */
            public class C0070OooO00o implements ValueAnimator.AnimatorUpdateListener {
                public final /* synthetic */ LI OooO00o;
                public final /* synthetic */ C2109mJ OooO0O0;
                public final /* synthetic */ C2109mJ OooO0OO;
                public final /* synthetic */ int OooO0Oo;
                public final /* synthetic */ View OooO0o0;

                public C0070OooO00o(LI li, C2109mJ c2109mJ, C2109mJ c2109mJ2, int i, View view) {
                    this.OooO00o = li;
                    this.OooO0O0 = c2109mJ;
                    this.OooO0OO = c2109mJ2;
                    this.OooO0Oo = i;
                    this.OooO0o0 = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.OooO00o.OooO(valueAnimator.getAnimatedFraction());
                    OooO0OO.OooOOOO(this.OooO0o0, OooO0OO.OooOOoo(this.OooO0O0, this.OooO0OO, this.OooO00o.OooO0Oo(), this.OooO0Oo), Collections.singletonList(this.OooO00o));
                }
            }

            public class OooO0O0 extends AnimatorListenerAdapter {
                public final /* synthetic */ LI OooO00o;
                public final /* synthetic */ View OooO0O0;

                public OooO0O0(LI li, View view) {
                    this.OooO00o = li;
                    this.OooO0O0 = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.OooO00o.OooO(1.0f);
                    OooO0OO.OooOOO0(this.OooO0O0, this.OooO00o);
                }
            }

            /* JADX INFO: renamed from: com.ninja.engine.LI$OooO0OO$OooO00o$OooO0OO, reason: collision with other inner class name */
            public class RunnableC0071OooO0OO implements Runnable {
                public final /* synthetic */ View OooOOoo;
                public final /* synthetic */ OooO00o OooOo0;
                public final /* synthetic */ LI OooOo00;
                public final /* synthetic */ ValueAnimator OooOo0O;

                public RunnableC0071OooO0OO(View view, LI li, OooO00o oooO00o, ValueAnimator valueAnimator) {
                    this.OooOOoo = view;
                    this.OooOo00 = li;
                    this.OooOo0 = oooO00o;
                    this.OooOo0O = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    OooO0OO.OooOOOo(this.OooOOoo, this.OooOo00, this.OooOo0);
                    this.OooOo0O.start();
                }
            }

            public OooO00o(@InterfaceC1485da View view, @InterfaceC1485da OooO0O0 oooO0O0) {
                this.OooO00o = oooO0O0;
                C2109mJ c2109mJOo000o = C1864jG.oo000o(view);
                this.OooO0O0 = c2109mJOo000o != null ? new C2109mJ.OooO0O0(c2109mJOo000o).OooO00o() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (view.isLaidOut()) {
                    C2109mJ c2109mJOooo0o0 = C2109mJ.Oooo0o0(windowInsets, view);
                    if (this.OooO0O0 == null) {
                        this.OooO0O0 = C1864jG.oo000o(view);
                    }
                    if (this.OooO0O0 != null) {
                        OooO0O0 oooO0O0OooOOo = OooO0OO.OooOOo(view);
                        if (oooO0O0OooOOo != null && Objects.equals(oooO0O0OooOOo.OooO00o, windowInsets)) {
                            return OooO0OO.OooOOo0(view, windowInsets);
                        }
                        int iOooO = OooO0OO.OooO(c2109mJOooo0o0, this.OooO0O0);
                        if (iOooO == 0) {
                            return OooO0OO.OooOOo0(view, windowInsets);
                        }
                        C2109mJ c2109mJ = this.OooO0O0;
                        LI li = new LI(iOooO, OooO0OO.OooOO0O(iOooO, c2109mJOooo0o0, c2109mJ), 160L);
                        li.OooO(0.0f);
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(li.OooO0O0());
                        OooO00o oooO00oOooOO0 = OooO0OO.OooOO0(c2109mJOooo0o0, c2109mJ, iOooO);
                        OooO0OO.OooOOO(view, li, windowInsets, false);
                        duration.addUpdateListener(new C0070OooO00o(li, c2109mJOooo0o0, c2109mJ, iOooO, view));
                        duration.addListener(new OooO0O0(li, view));
                        ViewTreeObserverOnPreDrawListenerC1687gc.OooO00o(view, new RunnableC0071OooO0OO(view, li, oooO00oOooOO0, duration));
                    }
                    this.OooO0O0 = c2109mJOooo0o0;
                } else {
                    this.OooO0O0 = C2109mJ.Oooo0o0(windowInsets, view);
                }
                return OooO0OO.OooOOo0(view, windowInsets);
            }
        }

        public OooO0OO(int i, @InterfaceC0711Ka Interpolator interpolator, long j) {
            super(i, interpolator, j);
        }

        @SuppressLint({"WrongConstant"})
        public static int OooO(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da C2109mJ c2109mJ2) {
            int i = 0;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if (!c2109mJ.OooO0o(i2).equals(c2109mJ2.OooO0o(i2))) {
                    i |= i2;
                }
            }
            return i;
        }

        @InterfaceC1485da
        public static OooO00o OooOO0(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da C2109mJ c2109mJ2, int i) {
            C4659ooOoOoOO c4659ooOoOoOOOooO0o = c2109mJ.OooO0o(i);
            C4659ooOoOoOO c4659ooOoOoOOOooO0o2 = c2109mJ2.OooO0o(i);
            return new OooO00o(C4659ooOoOoOO.OooO0Oo(Math.min(c4659ooOoOoOOOooO0o.OooO00o, c4659ooOoOoOOOooO0o2.OooO00o), Math.min(c4659ooOoOoOOOooO0o.OooO0O0, c4659ooOoOoOOOooO0o2.OooO0O0), Math.min(c4659ooOoOoOOOooO0o.OooO0OO, c4659ooOoOoOOOooO0o2.OooO0OO), Math.min(c4659ooOoOoOOOooO0o.OooO0Oo, c4659ooOoOoOOOooO0o2.OooO0Oo)), C4659ooOoOoOO.OooO0Oo(Math.max(c4659ooOoOoOOOooO0o.OooO00o, c4659ooOoOoOOOooO0o2.OooO00o), Math.max(c4659ooOoOoOOOooO0o.OooO0O0, c4659ooOoOoOOOooO0o2.OooO0O0), Math.max(c4659ooOoOoOOOooO0o.OooO0OO, c4659ooOoOoOOOooO0o2.OooO0OO), Math.max(c4659ooOoOoOOOooO0o.OooO0Oo, c4659ooOoOoOOOooO0o2.OooO0Oo)));
        }

        public static Interpolator OooOO0O(int i, C2109mJ c2109mJ, C2109mJ c2109mJ2) {
            if ((i & 8) != 0) {
                return c2109mJ.OooO0o(C2109mJ.OooOOO0.OooO0Oo()).OooO0Oo > c2109mJ2.OooO0o(C2109mJ.OooOOO0.OooO0Oo()).OooO0Oo ? OooO0o : OooO0oO;
            }
            return OooO0oo;
        }

        @InterfaceC1485da
        public static View.OnApplyWindowInsetsListener OooOO0o(@InterfaceC1485da View view, @InterfaceC1485da OooO0O0 oooO0O0) {
            return new OooO00o(view, oooO0O0);
        }

        public static void OooOOO(View view, LI li, WindowInsets windowInsets, boolean z) {
            OooO0O0 oooO0O0OooOOo = OooOOo(view);
            if (oooO0O0OooOOo != null) {
                oooO0O0OooOOo.OooO00o = windowInsets;
                if (!z) {
                    oooO0O0OooOOo.OooO0OO(li);
                    z = oooO0O0OooOOo.OooO00o() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    OooOOO(viewGroup.getChildAt(i), li, windowInsets, z);
                }
            }
        }

        public static void OooOOO0(@InterfaceC1485da View view, @InterfaceC1485da LI li) {
            OooO0O0 oooO0O0OooOOo = OooOOo(view);
            if (oooO0O0OooOOo != null) {
                oooO0O0OooOOo.OooO0O0(li);
                if (oooO0O0OooOOo.OooO00o() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    OooOOO0(viewGroup.getChildAt(i), li);
                }
            }
        }

        public static void OooOOOO(@InterfaceC1485da View view, @InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da List<LI> list) {
            OooO0O0 oooO0O0OooOOo = OooOOo(view);
            if (oooO0O0OooOOo != null) {
                c2109mJ = oooO0O0OooOOo.OooO0Oo(c2109mJ, list);
                if (oooO0O0OooOOo.OooO00o() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    OooOOOO(viewGroup.getChildAt(i), c2109mJ, list);
                }
            }
        }

        public static void OooOOOo(View view, LI li, OooO00o oooO00o) {
            OooO0O0 oooO0O0OooOOo = OooOOo(view);
            if (oooO0O0OooOOo != null) {
                oooO0O0OooOOo.OooO0o0(li, oooO00o);
                if (oooO0O0OooOOo.OooO00o() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    OooOOOo(viewGroup.getChildAt(i), li, oooO00o);
                }
            }
        }

        @InterfaceC0711Ka
        public static OooO0O0 OooOOo(View view) {
            Object tag = view.getTag(C4024ok.C4026OooO0o0.oo000o);
            if (tag instanceof OooO00o) {
                return ((OooO00o) tag).OooO00o;
            }
            return null;
        }

        @InterfaceC1485da
        public static WindowInsets OooOOo0(@InterfaceC1485da View view, @InterfaceC1485da WindowInsets windowInsets) {
            return view.getTag(C4024ok.C4026OooO0o0.Ooooooo) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        @SuppressLint({"WrongConstant"})
        public static C2109mJ OooOOoo(C2109mJ c2109mJ, C2109mJ c2109mJ2, float f, int i) {
            C4659ooOoOoOO c4659ooOoOoOOOooOoO;
            C2109mJ.OooO0O0 oooO0O0 = new C2109mJ.OooO0O0(c2109mJ);
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) == 0) {
                    c4659ooOoOoOOOooOoO = c2109mJ.OooO0o(i2);
                } else {
                    C4659ooOoOoOO c4659ooOoOoOOOooO0o = c2109mJ.OooO0o(i2);
                    C4659ooOoOoOO c4659ooOoOoOOOooO0o2 = c2109mJ2.OooO0o(i2);
                    float f2 = 1.0f - f;
                    c4659ooOoOoOOOooOoO = C2109mJ.OooOoO(c4659ooOoOoOOOooO0o, (int) (((double) ((c4659ooOoOoOOOooO0o.OooO00o - c4659ooOoOoOOOooO0o2.OooO00o) * f2)) + 0.5d), (int) (((double) ((c4659ooOoOoOOOooO0o.OooO0O0 - c4659ooOoOoOOOooO0o2.OooO0O0) * f2)) + 0.5d), (int) (((double) ((c4659ooOoOoOOOooO0o.OooO0OO - c4659ooOoOoOOOooO0o2.OooO0OO) * f2)) + 0.5d), (int) (((double) ((c4659ooOoOoOOOooO0o.OooO0Oo - c4659ooOoOoOOOooO0o2.OooO0Oo) * f2)) + 0.5d));
                }
                oooO0O0.OooO0OO(i2, c4659ooOoOoOOOooOoO);
            }
            return oooO0O0.OooO00o();
        }

        public static void OooOo00(@InterfaceC1485da View view, @InterfaceC0711Ka OooO0O0 oooO0O0) {
            Object tag = view.getTag(C4024ok.C4026OooO0o0.Ooooooo);
            if (oooO0O0 == null) {
                view.setTag(C4024ok.C4026OooO0o0.oo000o, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerOooOO0o = OooOO0o(view, oooO0O0);
            view.setTag(C4024ok.C4026OooO0o0.oo000o, onApplyWindowInsetsListenerOooOO0o);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerOooOO0o);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.LI$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(30)
    public static class C0738OooO0Oo extends C0739OooO0o0 {

        @InterfaceC1485da
        public final WindowInsetsAnimation OooO0o;

        /* JADX INFO: renamed from: com.ninja.engine.LI$OooO0Oo$OooO00o */
        @InterfaceC1300am(30)
        public static class OooO00o extends WindowInsetsAnimation.Callback {
            public final OooO0O0 OooO00o;
            public List<LI> OooO0O0;
            public ArrayList<LI> OooO0OO;
            public final HashMap<WindowInsetsAnimation, LI> OooO0Oo;

            public OooO00o(@InterfaceC1485da OooO0O0 oooO0O0) {
                super(oooO0O0.OooO00o());
                this.OooO0Oo = new HashMap<>();
                this.OooO00o = oooO0O0;
            }

            @InterfaceC1485da
            public final LI OooO00o(@InterfaceC1485da WindowInsetsAnimation windowInsetsAnimation) {
                LI li = this.OooO0Oo.get(windowInsetsAnimation);
                if (li != null) {
                    return li;
                }
                LI liOooOO0 = LI.OooOO0(windowInsetsAnimation);
                this.OooO0Oo.put(windowInsetsAnimation, liOooOO0);
                return liOooOO0;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onEnd(@InterfaceC1485da WindowInsetsAnimation windowInsetsAnimation) {
                this.OooO00o.OooO0O0(OooO00o(windowInsetsAnimation));
                this.OooO0Oo.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onPrepare(@InterfaceC1485da WindowInsetsAnimation windowInsetsAnimation) {
                this.OooO00o.OooO0OO(OooO00o(windowInsetsAnimation));
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            @InterfaceC1485da
            public WindowInsets onProgress(@InterfaceC1485da WindowInsets windowInsets, @InterfaceC1485da List<WindowInsetsAnimation> list) {
                ArrayList<LI> arrayList = this.OooO0OO;
                if (arrayList == null) {
                    ArrayList<LI> arrayList2 = new ArrayList<>(list.size());
                    this.OooO0OO = arrayList2;
                    this.OooO0O0 = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationOooO00o = YI.OooO00o(list.get(size));
                    LI liOooO00o = OooO00o(windowInsetsAnimationOooO00o);
                    liOooO00o.OooO(windowInsetsAnimationOooO00o.getFraction());
                    this.OooO0OO.add(liOooO00o);
                }
                return this.OooO00o.OooO0Oo(C2109mJ.Oooo0OO(windowInsets), this.OooO0O0).Oooo0O0();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            @InterfaceC1485da
            public WindowInsetsAnimation.Bounds onStart(@InterfaceC1485da WindowInsetsAnimation windowInsetsAnimation, @InterfaceC1485da WindowInsetsAnimation.Bounds bounds) {
                return this.OooO00o.OooO0o0(OooO00o(windowInsetsAnimation), OooO00o.OooO0o0(bounds)).OooO0Oo();
            }
        }

        public C0738OooO0Oo(int i, Interpolator interpolator, long j) {
            this(XI.OooO00o(i, interpolator, j));
        }

        @InterfaceC1485da
        public static WindowInsetsAnimation.Bounds OooO(@InterfaceC1485da OooO00o oooO00o) {
            OI.OooO00o();
            return NI.OooO00o(oooO00o.OooO00o().OooO0oo(), oooO00o.OooO0O0().OooO0oo());
        }

        @InterfaceC1485da
        public static C4659ooOoOoOO OooOO0(@InterfaceC1485da WindowInsetsAnimation.Bounds bounds) {
            return C4659ooOoOoOO.OooO0oO(bounds.getUpperBound());
        }

        @InterfaceC1485da
        public static C4659ooOoOoOO OooOO0O(@InterfaceC1485da WindowInsetsAnimation.Bounds bounds) {
            return C4659ooOoOoOO.OooO0oO(bounds.getLowerBound());
        }

        public static void OooOO0o(@InterfaceC1485da View view, @InterfaceC0711Ka OooO0O0 oooO0O0) {
            view.setWindowInsetsAnimationCallback(oooO0O0 != null ? new OooO00o(oooO0O0) : null);
        }

        @Override // com.ninja.engine.LI.C0739OooO0o0
        public long OooO0O0() {
            return this.OooO0o.getDurationMillis();
        }

        @Override // com.ninja.engine.LI.C0739OooO0o0
        public float OooO0OO() {
            return this.OooO0o.getFraction();
        }

        @Override // com.ninja.engine.LI.C0739OooO0o0
        public float OooO0Oo() {
            return this.OooO0o.getInterpolatedFraction();
        }

        @Override // com.ninja.engine.LI.C0739OooO0o0
        public int OooO0o() {
            return this.OooO0o.getTypeMask();
        }

        @Override // com.ninja.engine.LI.C0739OooO0o0
        @InterfaceC0711Ka
        public Interpolator OooO0o0() {
            return this.OooO0o.getInterpolator();
        }

        @Override // com.ninja.engine.LI.C0739OooO0o0
        public void OooO0oo(float f) {
            this.OooO0o.setFraction(f);
        }

        public C0738OooO0Oo(@InterfaceC1485da WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.OooO0o = windowInsetsAnimation;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.LI$OooO0o0, reason: case insensitive filesystem */
    public static class C0739OooO0o0 {
        public final int OooO00o;
        public float OooO0O0;

        @InterfaceC0711Ka
        public final Interpolator OooO0OO;
        public final long OooO0Oo;
        public float OooO0o0;

        public C0739OooO0o0(int i, @InterfaceC0711Ka Interpolator interpolator, long j) {
            this.OooO00o = i;
            this.OooO0OO = interpolator;
            this.OooO0Oo = j;
        }

        public float OooO00o() {
            return this.OooO0o0;
        }

        public long OooO0O0() {
            return this.OooO0Oo;
        }

        public float OooO0OO() {
            return this.OooO0O0;
        }

        public float OooO0Oo() {
            Interpolator interpolator = this.OooO0OO;
            return interpolator != null ? interpolator.getInterpolation(this.OooO0O0) : this.OooO0O0;
        }

        public int OooO0o() {
            return this.OooO00o;
        }

        @InterfaceC0711Ka
        public Interpolator OooO0o0() {
            return this.OooO0OO;
        }

        public void OooO0oO(float f) {
            this.OooO0o0 = f;
        }

        public void OooO0oo(float f) {
            this.OooO0O0 = f;
        }
    }

    public LI(int i, @InterfaceC0711Ka Interpolator interpolator, long j) {
        this.OooO00o = Build.VERSION.SDK_INT >= 30 ? new C0738OooO0Oo(i, interpolator, j) : new OooO0OO(i, interpolator, j);
    }

    public static void OooO0oo(@InterfaceC1485da View view, @InterfaceC0711Ka OooO0O0 oooO0O0) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0738OooO0Oo.OooOO0o(view, oooO0O0);
        } else {
            OooO0OO.OooOo00(view, oooO0O0);
        }
    }

    @InterfaceC1300am(30)
    public static LI OooOO0(WindowInsetsAnimation windowInsetsAnimation) {
        return new LI(windowInsetsAnimation);
    }

    public void OooO(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooO00o.OooO0oo(f);
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooO00o() {
        return this.OooO00o.OooO00o();
    }

    public long OooO0O0() {
        return this.OooO00o.OooO0O0();
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooO0OO() {
        return this.OooO00o.OooO0OO();
    }

    public float OooO0Oo() {
        return this.OooO00o.OooO0Oo();
    }

    public int OooO0o() {
        return this.OooO00o.OooO0o();
    }

    @InterfaceC0711Ka
    public Interpolator OooO0o0() {
        return this.OooO00o.OooO0o0();
    }

    public void OooO0oO(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooO00o.OooO0oO(f);
    }

    @InterfaceC1300am(30)
    public LI(@InterfaceC1485da WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.OooO00o = new C0738OooO0Oo(windowInsetsAnimation);
        }
    }

    public static abstract class OooO0O0 {
        public static final int OooO0OO = 0;
        public static final int OooO0Oo = 1;
        public WindowInsets OooO00o;
        public final int OooO0O0;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }

        public OooO0O0(int i) {
            this.OooO0O0 = i;
        }

        public final int OooO00o() {
            return this.OooO0O0;
        }

        @InterfaceC1485da
        public abstract C2109mJ OooO0Oo(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da List<LI> list);

        public void OooO0O0(@InterfaceC1485da LI li) {
        }

        public void OooO0OO(@InterfaceC1485da LI li) {
        }

        @InterfaceC1485da
        public OooO00o OooO0o0(@InterfaceC1485da LI li, @InterfaceC1485da OooO00o oooO00o) {
            return oooO00o;
        }
    }
}
