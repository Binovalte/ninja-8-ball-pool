package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.It, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C0671It implements LH {
    public static final int OooO0OO = -1;
    public int OooO00o;

    @InterfaceC5553yi
    public int OooO0O0 = -1;

    /* JADX INFO: renamed from: com.ninja.engine.It$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ float OooO0O0;

        public OooO00o(View view, float f) {
            this.OooO00o = view;
            this.OooO0O0 = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.setTranslationX(this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.It$OooO0O0 */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ float OooO0O0;

        public OooO0O0(View view, float f) {
            this.OooO00o = view;
            this.OooO0O0 = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.setTranslationY(this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.It$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    public C0671It(int i) {
        this.OooO00o = i;
    }

    public static Animator OooO0OO(View view, View view2, int i, @InterfaceC5553yi int i2) {
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i == 3) {
            return OooO0o0(view2, i2 + translationX, translationX, translationX);
        }
        if (i == 5) {
            return OooO0o0(view2, translationX - i2, translationX, translationX);
        }
        if (i == 48) {
            return OooO0o(view2, translationY - i2, translationY, translationY);
        }
        if (i == 80) {
            return OooO0o(view2, i2 + translationY, translationY, translationY);
        }
        if (i == 8388611) {
            return OooO0o0(view2, OooOO0(view) ? i2 + translationX : translationX - i2, translationX, translationX);
        }
        if (i == 8388613) {
            return OooO0o0(view2, OooOO0(view) ? translationX - i2 : i2 + translationX, translationX, translationX);
        }
        throw new IllegalArgumentException("Invalid slide direction: " + i);
    }

    public static Animator OooO0Oo(View view, View view2, int i, @InterfaceC5553yi int i2) {
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i == 3) {
            return OooO0o0(view2, translationX, translationX - i2, translationX);
        }
        if (i == 5) {
            return OooO0o0(view2, translationX, i2 + translationX, translationX);
        }
        if (i == 48) {
            return OooO0o(view2, translationY, i2 + translationY, translationY);
        }
        if (i == 80) {
            return OooO0o(view2, translationY, translationY - i2, translationY);
        }
        if (i == 8388611) {
            return OooO0o0(view2, translationX, OooOO0(view) ? translationX - i2 : i2 + translationX, translationX);
        }
        if (i == 8388613) {
            return OooO0o0(view2, translationX, OooOO0(view) ? i2 + translationX : translationX - i2, translationX);
        }
        throw new IllegalArgumentException("Invalid slide direction: " + i);
    }

    public static Animator OooO0o(View view, float f, float f2, float f3) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f, f2));
        objectAnimatorOfPropertyValuesHolder.addListener(new OooO0O0(view, f3));
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static Animator OooO0o0(View view, float f, float f2, float f3) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f2));
        objectAnimatorOfPropertyValuesHolder.addListener(new OooO00o(view, f3));
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static boolean OooOO0(View view) {
        return C1864jG.Ooooo0o(view) == 1;
    }

    public int OooO() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.LH
    @InterfaceC0711Ka
    public Animator OooO00o(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view) {
        return OooO0OO(viewGroup, view, this.OooO00o, OooO0oo(view.getContext()));
    }

    @Override // com.ninja.engine.LH
    @InterfaceC0711Ka
    public Animator OooO0O0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view) {
        return OooO0Oo(viewGroup, view, this.OooO00o, OooO0oo(view.getContext()));
    }

    @InterfaceC5553yi
    public int OooO0oO() {
        return this.OooO0O0;
    }

    public final int OooO0oo(Context context) {
        int i = this.OooO0O0;
        return i != -1 ? i : context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oo0OO0);
    }

    public void OooOO0O(@InterfaceC5553yi int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead.");
        }
        this.OooO0O0 = i;
    }

    public void OooOO0o(int i) {
        this.OooO00o = i;
    }
}
