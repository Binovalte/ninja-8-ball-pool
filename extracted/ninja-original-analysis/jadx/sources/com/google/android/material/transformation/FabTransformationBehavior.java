package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.ninja.engine.A5;
import com.ninja.engine.C0572Fg;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C2406o00OO00O;
import com.ninja.engine.C2517o00oO00O;
import com.ninja.engine.C2550o00oo0o;
import com.ninja.engine.C3035o0oo00o0;
import com.ninja.engine.C3051o0oo0Ooo;
import com.ninja.engine.C3056o0oo0o0o;
import com.ninja.engine.C3600oOOOOo;
import com.ninja.engine.C3862oOoOOoo;
import com.ninja.engine.C5146s7;
import com.ninja.engine.C5267u7;
import com.ninja.engine.GA;
import com.ninja.engine.HA;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC3059o0oo0oOo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect OooOo;
    public final RectF OooOoO;
    public final RectF OooOoO0;
    public final int[] OooOoOO;
    public float OooOoo;
    public float OooOoo0;

    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean OooO00o;
        public final /* synthetic */ View OooO0O0;
        public final /* synthetic */ View OooO0OO;

        public OooO00o(boolean z, View view, View view2) {
            this.OooO00o = z;
            this.OooO0O0 = view;
            this.OooO0OO = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.OooO00o) {
                return;
            }
            this.OooO0O0.setVisibility(4);
            this.OooO0OO.setAlpha(1.0f);
            this.OooO0OO.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.OooO00o) {
                this.OooO0O0.setVisibility(0);
                this.OooO0OO.setAlpha(0.0f);
                this.OooO0OO.setVisibility(4);
            }
        }
    }

    public class OooO0O0 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ View OooO00o;

        public OooO0O0(View view) {
            this.OooO00o = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.OooO00o.invalidate();
        }
    }

    public class OooO0OO extends AnimatorListenerAdapter {
        public final /* synthetic */ InterfaceC3059o0oo0oOo OooO00o;
        public final /* synthetic */ Drawable OooO0O0;

        public OooO0OO(InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo, Drawable drawable) {
            this.OooO00o = interfaceC3059o0oo0oOo;
            this.OooO0O0 = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO00o.setCircularRevealOverlayDrawable(this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$OooO0Oo, reason: case insensitive filesystem */
    public class C0437OooO0Oo extends AnimatorListenerAdapter {
        public final /* synthetic */ InterfaceC3059o0oo0oOo OooO00o;

        public C0437OooO0Oo(InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo) {
            this.OooO00o = interfaceC3059o0oo0oOo;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC3059o0oo0oOo.C3061OooO0o0 revealInfo = this.OooO00o.getRevealInfo();
            revealInfo.OooO0OO = Float.MAX_VALUE;
            this.OooO00o.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$OooO0o0, reason: case insensitive filesystem */
    public static class C0438OooO0o0 {

        @InterfaceC0711Ka
        public C5146s7 OooO00o;
        public C0572Fg OooO0O0;
    }

    public FabTransformationBehavior() {
        this.OooOo = new Rect();
        this.OooOoO0 = new RectF();
        this.OooOoO = new RectF();
        this.OooOoOO = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    @InterfaceC2877o0o000O0
    public boolean OooOOO0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    @InterfaceC2877o0o000O0
    public void OooOOOO(@InterfaceC1485da CoordinatorLayout.C0223OooO0oO c0223OooO0oO) {
        if (c0223OooO0oO.OooO0oo == 0) {
            c0223OooO0oO.OooO0oo = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @InterfaceC1485da
    public AnimatorSet OoooO(@InterfaceC1485da View view, @InterfaceC1485da View view2, boolean z, boolean z2) {
        C0438OooO0o0 c0438OooO0o0O00Ooo = o00Ooo(view2.getContext(), z);
        if (z) {
            this.OooOoo0 = view.getTranslationX();
            this.OooOoo = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Oooooo(view, view2, z, z2, c0438OooO0o0O00Ooo, arrayList, arrayList2);
        RectF rectF = this.OooOoO0;
        o00O0O(view, view2, z, z2, c0438OooO0o0O00Ooo, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        Oooooo0(view, view2, z, c0438OooO0o0O00Ooo, arrayList);
        Ooooooo(view, view2, z, z2, c0438OooO0o0O00Ooo, arrayList, arrayList2);
        OoooooO(view, view2, z, z2, c0438OooO0o0O00Ooo, fWidth, fHeight, arrayList, arrayList2);
        OooooOo(view, view2, z, z2, c0438OooO0o0O00Ooo, arrayList, arrayList2);
        OooooOO(view, view2, z, z2, c0438OooO0o0O00Ooo, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C2406o00OO00O.OooO00o(animatorSet, arrayList);
        animatorSet.addListener(new OooO00o(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener(arrayList2.get(i));
        }
        return animatorSet;
    }

    @InterfaceC0711Ka
    public final ViewGroup OoooOO0(@InterfaceC1485da View view) {
        View viewFindViewById = view.findViewById(C1293ak.C1297OooO0oo.o00OO0OO);
        if (viewFindViewById != null) {
            return o00o0O(viewFindViewById);
        }
        return ((view instanceof HA) || (view instanceof GA)) ? o00o0O(((ViewGroup) view).getChildAt(0)) : o00o0O(view);
    }

    public final void OoooOOO(@InterfaceC1485da View view, @InterfaceC1485da RectF rectF) {
        OooooO0(view, rectF);
        rectF.offset(this.OooOoo0, this.OooOoo);
    }

    @InterfaceC1485da
    public final Pair<C5267u7, C5267u7> OoooOOo(float f, float f2, boolean z, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0) {
        C5267u7 c5267u7OooO0oo;
        C5146s7 c5146s7;
        String str;
        if (f == 0.0f || f2 == 0.0f) {
            c5267u7OooO0oo = c0438OooO0o0.OooO00o.OooO0oo("translationXLinear");
            c5146s7 = c0438OooO0o0.OooO00o;
            str = "translationYLinear";
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            c5267u7OooO0oo = c0438OooO0o0.OooO00o.OooO0oo("translationXCurveDownwards");
            c5146s7 = c0438OooO0o0.OooO00o;
            str = "translationYCurveDownwards";
        } else {
            c5267u7OooO0oo = c0438OooO0o0.OooO00o.OooO0oo("translationXCurveUpwards");
            c5146s7 = c0438OooO0o0.OooO00o;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(c5267u7OooO0oo, c5146s7.OooO0oo(str));
    }

    public final float OoooOo0(@InterfaceC1485da View view, @InterfaceC1485da View view2, @InterfaceC1485da C0572Fg c0572Fg) {
        RectF rectF = this.OooOoO0;
        RectF rectF2 = this.OooOoO;
        OoooOOO(view, rectF);
        OooooO0(view2, rectF2);
        rectF2.offset(-OoooOoo(view, view2, c0572Fg), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    public final float OoooOoO(@InterfaceC1485da View view, @InterfaceC1485da View view2, @InterfaceC1485da C0572Fg c0572Fg) {
        RectF rectF = this.OooOoO0;
        RectF rectF2 = this.OooOoO;
        OoooOOO(view, rectF);
        OooooO0(view2, rectF2);
        rectF2.offset(0.0f, -Ooooo00(view, view2, c0572Fg));
        return rectF.centerY() - rectF2.top;
    }

    public final float OoooOoo(@InterfaceC1485da View view, @InterfaceC1485da View view2, @InterfaceC1485da C0572Fg c0572Fg) {
        float fCenterX;
        float fCenterX2;
        float f;
        RectF rectF = this.OooOoO0;
        RectF rectF2 = this.OooOoO;
        OoooOOO(view, rectF);
        OooooO0(view2, rectF2);
        int i = c0572Fg.OooO00o & 7;
        if (i == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i != 3) {
                if (i != 5) {
                    f = 0.0f;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f + c0572Fg.OooO0O0;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f = fCenterX - fCenterX2;
        return f + c0572Fg.OooO0O0;
    }

    public final float Ooooo00(@InterfaceC1485da View view, @InterfaceC1485da View view2, @InterfaceC1485da C0572Fg c0572Fg) {
        float fCenterY;
        float fCenterY2;
        float f;
        RectF rectF = this.OooOoO0;
        RectF rectF2 = this.OooOoO;
        OoooOOO(view, rectF);
        OooooO0(view2, rectF2);
        int i = c0572Fg.OooO00o & C2517o00oO00O.OooOOOO;
        if (i == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i != 48) {
                if (i != 80) {
                    f = 0.0f;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f + c0572Fg.OooO0OO;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f = fCenterY - fCenterY2;
        return f + c0572Fg.OooO0OO;
    }

    public final float Ooooo0o(@InterfaceC1485da C0438OooO0o0 c0438OooO0o0, @InterfaceC1485da C5267u7 c5267u7, float f, float f2) {
        long jOooO0OO = c5267u7.OooO0OO();
        long jOooO0Oo = c5267u7.OooO0Oo();
        C5267u7 c5267u7OooO0oo = c0438OooO0o0.OooO00o.OooO0oo(C3862oOoOOoo.OooOoo0);
        return C2399o00O0oOo.OooO00o(f, f2, c5267u7.OooO0o0().getInterpolation((((c5267u7OooO0oo.OooO0OO() + c5267u7OooO0oo.OooO0Oo()) + 17) - jOooO0OO) / jOooO0Oo));
    }

    public final void OooooO0(@InterfaceC1485da View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.OooOoOO;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public final void OooooOO(View view, View view2, boolean z, boolean z2, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0, @InterfaceC1485da List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupOoooOO0;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof InterfaceC3059o0oo0oOo) && C3056o0oo0o0o.OooOOOO == 0) || (viewGroupOoooOO0 = OoooOO0(view2)) == null) {
                return;
            }
            if (z) {
                if (!z2) {
                    C3035o0oo00o0.OooO00o.set(viewGroupOoooOO0, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupOoooOO0, C3035o0oo00o0.OooO00o, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupOoooOO0, C3035o0oo00o0.OooO00o, 0.0f);
            }
            c0438OooO0o0.OooO00o.OooO0oo("contentFade").OooO00o(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OooooOo(@InterfaceC1485da View view, View view2, boolean z, boolean z2, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0, @InterfaceC1485da List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof InterfaceC3059o0oo0oOo) {
            InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo = (InterfaceC3059o0oo0oOo) view2;
            int iO00Oo0 = o00Oo0(view);
            int i = 16777215 & iO00Oo0;
            if (z) {
                if (!z2) {
                    interfaceC3059o0oo0oOo.setCircularRevealScrimColor(iO00Oo0);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC3059o0oo0oOo, InterfaceC3059o0oo0oOo.C3060OooO0Oo.OooO00o, i);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC3059o0oo0oOo, InterfaceC3059o0oo0oOo.C3060OooO0Oo.OooO00o, iO00Oo0);
            }
            objectAnimatorOfInt.setEvaluator(C2550o00oo0o.OooO0O0());
            c0438OooO0o0.OooO00o.OooO0oo("color").OooO00o(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    @TargetApi(21)
    public final void Oooooo(View view, @InterfaceC1485da View view2, boolean z, boolean z2, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0, @InterfaceC1485da List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fOoooO = C1864jG.OoooO(view2) - C1864jG.OoooO(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-fOoooO);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fOoooO);
        }
        c0438OooO0o0.OooO00o.OooO0oo("elevation").OooO00o(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    public final void Oooooo0(@InterfaceC1485da View view, @InterfaceC1485da View view2, boolean z, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0, @InterfaceC1485da List<Animator> list) {
        float fOoooOoo = OoooOoo(view, view2, c0438OooO0o0.OooO0O0);
        float fOoooo00 = Ooooo00(view, view2, c0438OooO0o0.OooO0O0);
        Pair<C5267u7, C5267u7> pairOoooOOo = OoooOOo(fOoooOoo, fOoooo00, z, c0438OooO0o0);
        C5267u7 c5267u7 = (C5267u7) pairOoooOOo.first;
        C5267u7 c5267u8 = (C5267u7) pairOoooOOo.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            fOoooOoo = this.OooOoo0;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fOoooOoo);
        Property property2 = View.TRANSLATION_Y;
        if (!z) {
            fOoooo00 = this.OooOoo;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fOoooo00);
        c5267u7.OooO00o(objectAnimatorOfFloat);
        c5267u8.OooO00o(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OoooooO(@InterfaceC1485da View view, View view2, boolean z, boolean z2, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0, float f, float f2, @InterfaceC1485da List<Animator> list, @InterfaceC1485da List<Animator.AnimatorListener> list2) {
        Animator animatorOooO00o;
        if (view2 instanceof InterfaceC3059o0oo0oOo) {
            InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo = (InterfaceC3059o0oo0oOo) view2;
            float fOoooOo0 = OoooOo0(view, view2, c0438OooO0o0.OooO0O0);
            float fOoooOoO = OoooOoO(view, view2, c0438OooO0o0.OooO0O0);
            ((FloatingActionButton) view).OooOO0O(this.OooOo);
            float fWidth = this.OooOo.width() / 2.0f;
            C5267u7 c5267u7OooO0oo = c0438OooO0o0.OooO00o.OooO0oo(C3862oOoOOoo.OooOoo0);
            if (z) {
                if (!z2) {
                    interfaceC3059o0oo0oOo.setRevealInfo(new InterfaceC3059o0oo0oOo.C3061OooO0o0(fOoooOo0, fOoooOoO, fWidth));
                }
                if (z2) {
                    fWidth = interfaceC3059o0oo0oOo.getRevealInfo().OooO0OO;
                }
                animatorOooO00o = C3051o0oo0Ooo.OooO00o(interfaceC3059o0oo0oOo, fOoooOo0, fOoooOoO, A5.OooO0O0(fOoooOo0, fOoooOoO, 0.0f, 0.0f, f, f2));
                animatorOooO00o.addListener(new C0437OooO0Oo(interfaceC3059o0oo0oOo));
                ooOO(view2, c5267u7OooO0oo.OooO0OO(), (int) fOoooOo0, (int) fOoooOoO, fWidth, list);
            } else {
                float f3 = interfaceC3059o0oo0oOo.getRevealInfo().OooO0OO;
                Animator animatorOooO00o2 = C3051o0oo0Ooo.OooO00o(interfaceC3059o0oo0oOo, fOoooOo0, fOoooOoO, fWidth);
                int i = (int) fOoooOo0;
                int i2 = (int) fOoooOoO;
                ooOO(view2, c5267u7OooO0oo.OooO0OO(), i, i2, f3, list);
                o0OoOo0(view2, c5267u7OooO0oo.OooO0OO(), c5267u7OooO0oo.OooO0Oo(), c0438OooO0o0.OooO00o.OooO(), i, i2, fWidth, list);
                animatorOooO00o = animatorOooO00o2;
            }
            c5267u7OooO0oo.OooO00o(animatorOooO00o);
            list.add(animatorOooO00o);
            list2.add(C3051o0oo0Ooo.OooO0OO(interfaceC3059o0oo0oOo));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ooooooo(View view, View view2, boolean z, boolean z2, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0, @InterfaceC1485da List<Animator> list, @InterfaceC1485da List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof InterfaceC3059o0oo0oOo) && (view instanceof ImageView)) {
            InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo = (InterfaceC3059o0oo0oOo) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z) {
                if (!z2) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C3600oOOOOo.OooO0O0, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C3600oOOOOo.OooO0O0, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new OooO0O0(view2));
            c0438OooO0o0.OooO00o.OooO0oo("iconFade").OooO00o(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new OooO0OO(interfaceC3059o0oo0oOo, drawable));
        }
    }

    public final void o000oOoO(@InterfaceC1485da View view, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0, @InterfaceC1485da C5267u7 c5267u7, @InterfaceC1485da C5267u7 c5267u8, float f, float f2, float f3, float f4, @InterfaceC1485da RectF rectF) {
        float fOoooo0o = Ooooo0o(c0438OooO0o0, c5267u7, f, f3);
        float fOoooo0o2 = Ooooo0o(c0438OooO0o0, c5267u8, f2, f4);
        Rect rect = this.OooOo;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.OooOoO0;
        rectF2.set(rect);
        RectF rectF3 = this.OooOoO;
        OooooO0(view, rectF3);
        rectF3.offset(fOoooo0o, fOoooo0o2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    public final void o00O0O(@InterfaceC1485da View view, @InterfaceC1485da View view2, boolean z, boolean z2, @InterfaceC1485da C0438OooO0o0 c0438OooO0o0, @InterfaceC1485da List<Animator> list, List<Animator.AnimatorListener> list2, @InterfaceC1485da RectF rectF) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fOoooOoo = OoooOoo(view, view2, c0438OooO0o0.OooO0O0);
        float fOoooo00 = Ooooo00(view, view2, c0438OooO0o0.OooO0O0);
        Pair<C5267u7, C5267u7> pairOoooOOo = OoooOOo(fOoooOoo, fOoooo00, z, c0438OooO0o0);
        C5267u7 c5267u7 = (C5267u7) pairOoooOOo.first;
        C5267u7 c5267u8 = (C5267u7) pairOoooOOo.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-fOoooOoo);
                view2.setTranslationY(-fOoooo00);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            o000oOoO(view2, c0438OooO0o0, c5267u7, c5267u8, -fOoooOoo, -fOoooo00, 0.0f, 0.0f, rectF);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fOoooOoo);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fOoooo00);
        }
        c5267u7.OooO00o(objectAnimatorOfFloat);
        c5267u8.OooO00o(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    public final int o00Oo0(@InterfaceC1485da View view) {
        ColorStateList colorStateListOooo0oo = C1864jG.Oooo0oo(view);
        if (colorStateListOooo0oo != null) {
            return colorStateListOooo0oo.getColorForState(view.getDrawableState(), colorStateListOooo0oo.getDefaultColor());
        }
        return 0;
    }

    public abstract C0438OooO0o0 o00Ooo(Context context, boolean z);

    @InterfaceC0711Ka
    public final ViewGroup o00o0O(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    public final void o0OoOo0(View view, long j, long j2, long j3, int i, int i2, float f, @InterfaceC1485da List<Animator> list) {
        long j4 = j + j2;
        if (j4 < j3) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            animatorCreateCircularReveal.setStartDelay(j4);
            animatorCreateCircularReveal.setDuration(j3 - j4);
            list.add(animatorCreateCircularReveal);
        }
    }

    public final void ooOO(View view, long j, int i, int i2, float f, @InterfaceC1485da List<Animator> list) {
        if (j > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j);
            list.add(animatorCreateCircularReveal);
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo = new Rect();
        this.OooOoO0 = new RectF();
        this.OooOoO = new RectF();
        this.OooOoOO = new int[2];
    }
}
