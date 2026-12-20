package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.ninja.engine.C2406o00OO00O;
import com.ninja.engine.C5267u7;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {
    public static final long OooOoO = 75;
    public static final long OooOoOO = 150;
    public static final long OooOoo = 150;
    public static final long OooOoo0 = 0;
    public final C5267u7 OooOo;
    public final C5267u7 OooOoO0;

    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean OooO00o;
        public final /* synthetic */ View OooO0O0;

        public OooO00o(boolean z, View view) {
            this.OooO00o = z;
            this.OooO0O0 = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.OooO00o) {
                return;
            }
            this.OooO0O0.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.OooO00o) {
                this.OooO0O0.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
        this.OooOo = new C5267u7(75L, 150L);
        this.OooOoO0 = new C5267u7(0L, 150L);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOOO0(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean Oooo0o0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da MotionEvent motionEvent) {
        return super.Oooo0o0(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @InterfaceC1485da
    public AnimatorSet OoooO(@InterfaceC1485da View view, @InterfaceC1485da View view2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        OoooOO0(view2, z, z2, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        C2406o00OO00O.OooO00o(animatorSet, arrayList);
        animatorSet.addListener(new OooO00o(z, view2));
        return animatorSet;
    }

    public final void OoooOO0(@InterfaceC1485da View view, boolean z, boolean z2, @InterfaceC1485da List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        C5267u7 c5267u7 = z ? this.OooOo : this.OooOoO0;
        if (z) {
            if (!z2) {
                view.setAlpha(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        c5267u7.OooO00o(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo = new C5267u7(75L, 150L);
        this.OooOoO0 = new C5267u7(0L, 150L);
    }
}
