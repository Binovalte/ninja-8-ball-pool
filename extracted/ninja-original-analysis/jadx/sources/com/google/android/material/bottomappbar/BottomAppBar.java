package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1952k5;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C2788o0Oo0O00;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5333v7;
import com.ninja.engine.FA;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1953k6;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.Ry;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.OooO0O0 {
    public static final int o00000oo = 300;
    public static final int o0000O = 0;
    public static final int o0000O0 = 1;
    public static final int o0000O0O = 0;
    public static final int o0000OO = 0;
    public static final int o0000OO0 = 1;
    public static final int o0000OOO = 1;
    public static final int o0000OOo = -1;
    public static final int o0000Oo0 = 0;
    public static final int o0000oO = 0;
    public static final float o0000oo = 0.2f;
    public static final int o000OO = 1;
    public boolean o00000;
    public ArrayList<OooOO0> o000000;

    @InterfaceC1953k6
    public int o000000O;
    public boolean o000000o;
    public int o00000O;
    public Behavior o00000O0;
    public int o00000OO;
    public int o00000Oo;

    @InterfaceC1485da
    public AnimatorListenerAdapter o00000o0;

    @InterfaceC1485da
    public FA<FloatingActionButton> o0000Ooo;
    public int o000OOo;

    @InterfaceC0711Ka
    public Integer o00Oo0;
    public final C1851j5 o00Ooo;

    @InterfaceC0711Ka
    public Animator o00o0O;
    public int o00oO0O;
    public int o00oO0o;

    @InterfaceC0711Ka
    public Animator o00ooo;
    public final boolean o0O0O00;
    public final boolean o0OO00O;
    public final boolean o0OOO0o;
    public boolean o0Oo0oo;
    public final int o0ooOO0;

    @InterfaceC5553yi
    public int o0ooOOo;
    public int o0ooOoO;
    public int oo000o;
    public final boolean oo0o0Oo;
    public static final int o00000oO = C1293ak.OooOOO.ooOOO0Oo;
    public static final int o0000 = C1293ak.OooO0OO.o0oOooo0;
    public static final int o0000O00 = C1293ak.OooO0OO.o0oo0O0O;

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        @InterfaceC1485da
        public final Rect Oooo0;
        public WeakReference<BottomAppBar> Oooo0O0;
        public int Oooo0OO;
        public final View.OnLayoutChangeListener Oooo0o0;

        public class OooO00o implements View.OnLayoutChangeListener {
            public OooO00o() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.Oooo0O0.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.OooOO0o(Behavior.this.Oooo0);
                    int iHeight = Behavior.this.Oooo0.height();
                    bottomAppBar.o000O0o(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().OooOOo().OooO00o(new RectF(Behavior.this.Oooo0)));
                    height = iHeight;
                }
                CoordinatorLayout.C0223OooO0oO c0223OooO0oO = (CoordinatorLayout.C0223OooO0oO) view.getLayoutParams();
                if (Behavior.this.Oooo0OO == 0) {
                    if (bottomAppBar.o00oO0O == 1) {
                        ((ViewGroup.MarginLayoutParams) c0223OooO0oO).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C1293ak.OooO0o.o0Oo0oo0) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) c0223OooO0oO).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c0223OooO0oO).rightMargin = bottomAppBar.getRightInset();
                    if (C5013qH.OooOOoo(view)) {
                        ((ViewGroup.MarginLayoutParams) c0223OooO0oO).leftMargin += bottomAppBar.o0ooOO0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0223OooO0oO).rightMargin += bottomAppBar.o0ooOO0;
                    }
                }
                bottomAppBar.o000O000();
            }
        }

        public Behavior() {
            this.Oooo0o0 = new OooO00o();
            this.Oooo0 = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: OooooO0, reason: merged with bridge method [inline-methods] */
        public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da BottomAppBar bottomAppBar, int i) {
            this.Oooo0O0 = new WeakReference<>(bottomAppBar);
            View viewO0000O = bottomAppBar.o0000O();
            if (viewO0000O != null && !C1864jG.o0000OO(viewO0000O)) {
                BottomAppBar.o000Oo0(bottomAppBar, viewO0000O);
                this.Oooo0OO = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0223OooO0oO) viewO0000O.getLayoutParams())).bottomMargin;
                if (viewO0000O instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewO0000O;
                    if (bottomAppBar.o00oO0O == 0 && bottomAppBar.o0OOO0o) {
                        C1864jG.o000o00O(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(C1293ak.OooO0O0.Oooo000);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(C1293ak.OooO0O0.OooOooo);
                    }
                    bottomAppBar.o0000Ooo(floatingActionButton);
                }
                viewO0000O.addOnLayoutChangeListener(this.Oooo0o0);
                bottomAppBar.o000O000();
            }
            coordinatorLayout.Oooo0oO(bottomAppBar, i);
            return super.OooOo00(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: OooooOO, reason: merged with bridge method [inline-methods] */
        public boolean Oooo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da BottomAppBar bottomAppBar, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.Oooo0(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.Oooo0o0 = new OooO00o();
            this.Oooo0 = new Rect();
        }
    }

    public class OooO extends AnimatorListenerAdapter {
        public OooO() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.o00000o0.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonO000OO = BottomAppBar.this.o000OO();
            if (floatingActionButtonO000OO != null) {
                floatingActionButtonO000OO.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.o000000o) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.o0000OoO(bottomAppBar.oo000o, BottomAppBar.this.o00000);
        }
    }

    public class OooO0O0 implements FA<FloatingActionButton> {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.FA
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public void OooO00o(@InterfaceC1485da FloatingActionButton floatingActionButton) {
            BottomAppBar.this.o00Ooo.o00ooo((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.o00oO0O == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // com.ninja.engine.FA
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(@InterfaceC1485da FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.o00oO0O != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().OooOOOO() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().OooOo0O(translationX);
                BottomAppBar.this.o00Ooo.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().OooO0o() != fMax) {
                BottomAppBar.this.getTopEdgeTreatment().OooOOOo(fMax);
                BottomAppBar.this.o00Ooo.invalidateSelf();
            }
            BottomAppBar.this.o00Ooo.o00ooo(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    public class OooO0OO implements C5013qH.InterfaceC5014OooO0Oo {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.C5013qH.InterfaceC5014OooO0Oo
        @InterfaceC1485da
        public C2109mJ OooO00o(View view, @InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da C5013qH.C5015OooO0o0 c5015OooO0o0) {
            boolean z;
            if (BottomAppBar.this.o0OO00O) {
                BottomAppBar.this.o00000O = c2109mJ.OooOOOO();
            }
            boolean z2 = false;
            if (BottomAppBar.this.oo0o0Oo) {
                z = BottomAppBar.this.o00000Oo != c2109mJ.OooOOOo();
                BottomAppBar.this.o00000Oo = c2109mJ.OooOOOo();
            } else {
                z = false;
            }
            if (BottomAppBar.this.o0O0O00) {
                boolean z3 = BottomAppBar.this.o00000OO != c2109mJ.OooOOo0();
                BottomAppBar.this.o00000OO = c2109mJ.OooOOo0();
                z2 = z3;
            }
            if (z || z2) {
                BottomAppBar.this.o00000oo();
                BottomAppBar.this.o000O000();
                BottomAppBar.this.o000();
            }
            return c2109mJ;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$OooO0Oo, reason: case insensitive filesystem */
    public class C0364OooO0Oo extends AnimatorListenerAdapter {
        public C0364OooO0Oo() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.o0000O0();
            BottomAppBar.this.o00o0O = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.o0000O0O();
        }
    }

    public class OooO0o extends AnimatorListenerAdapter {
        public OooO0o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.o0000O0();
            BottomAppBar.this.o000000o = false;
            BottomAppBar.this.o00ooo = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.o0000O0O();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$OooO0o0, reason: case insensitive filesystem */
    public class C0365OooO0o0 extends FloatingActionButton.OooO0O0 {
        public final /* synthetic */ int OooO00o;

        /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$OooO0o0$OooO00o */
        public class OooO00o extends FloatingActionButton.OooO0O0 {
            public OooO00o() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.OooO0O0
            public void OooO0O0(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.o0000O0();
            }
        }

        public C0365OooO0o0(int i) {
            this.OooO00o = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.OooO0O0
        public void OooO00o(@InterfaceC1485da FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.o0000OO(this.OooO00o));
            floatingActionButton.OooOoOO(new OooO00o());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$OooO0oO, reason: case insensitive filesystem */
    public class C0366OooO0oO extends AnimatorListenerAdapter {
        public boolean OooO00o;
        public final /* synthetic */ ActionMenuView OooO0O0;
        public final /* synthetic */ int OooO0OO;
        public final /* synthetic */ boolean OooO0Oo;

        public C0366OooO0oO(ActionMenuView actionMenuView, int i, boolean z) {
            this.OooO0O0 = actionMenuView;
            this.OooO0OO = i;
            this.OooO0Oo = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO00o = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.OooO00o) {
                return;
            }
            boolean z = BottomAppBar.this.o000000O != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.o0000ooO(bottomAppBar.o000000O);
            BottomAppBar.this.o000O0O(this.OooO0O0, this.OooO0OO, this.OooO0Oo, z);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$OooO0oo, reason: case insensitive filesystem */
    public class RunnableC0367OooO0oo implements Runnable {
        public final /* synthetic */ ActionMenuView OooOOoo;
        public final /* synthetic */ boolean OooOo0;
        public final /* synthetic */ int OooOo00;

        public RunnableC0367OooO0oo(ActionMenuView actionMenuView, int i, boolean z) {
            this.OooOOoo = actionMenuView;
            this.OooOo00 = i;
            this.OooOo0 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.OooOOoo;
            actionMenuView.setTranslationX(BottomAppBar.this.o0000OO0(actionMenuView, this.OooOo00, this.OooOo0));
        }
    }

    public interface OooOO0 {
        void OooO00o(BottomAppBar bottomAppBar);

        void OooO0O0(BottomAppBar bottomAppBar);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0O {
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0368OooOO0o {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOOO {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOOO0 {
    }

    public static class OooOOOO extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooOOOO> CREATOR = new OooO00o();
        public int OooOo0;
        public boolean OooOo0O;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooOOOO> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC0711Ka
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooOOOO createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new OooOOOO(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooOOOO createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                return new OooOOOO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooOOOO[] newArray(int i) {
                return new OooOOOO[i];
            }
        }

        public OooOOOO(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = parcel.readInt();
            this.OooOo0O = parcel.readInt() != 0;
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOo0);
            parcel.writeInt(this.OooOo0O ? 1 : 0);
        }

        public OooOOOO(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public BottomAppBar(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC0711Ka
    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.o00000O;
    }

    private int getFabAlignmentAnimationDuration() {
        return C5333v7.OooO0o(getContext(), o0000, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return o0000OO(this.oo000o);
    }

    private float getFabTranslationY() {
        if (this.o00oO0O == 1) {
            return -getTopEdgeTreatment().OooO0o();
        }
        View viewO0000O = o0000O();
        return viewO0000O != null ? (-((getMeasuredHeight() + getBottomInset()) - viewO0000O.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.o00000Oo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.o00000OO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC1485da
    public C2788o0Oo0O00 getTopEdgeTreatment() {
        return (C2788o0Oo0O00) this.o00Ooo.getShapeAppearanceModel().OooOOOo();
    }

    public static void o000Oo0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.C0223OooO0oO c0223OooO0oO = (CoordinatorLayout.C0223OooO0oO) view.getLayoutParams();
        c0223OooO0oO.OooO0Oo = 17;
        int i = bottomAppBar.o00oO0O;
        if (i == 1) {
            c0223OooO0oO.OooO0Oo = 17 | 48;
        }
        if (i == 0) {
            c0223OooO0oO.OooO0Oo |= 80;
        }
    }

    @InterfaceC0711Ka
    public ColorStateList getBackgroundTint() {
        return this.o00Ooo.OoooO0O();
    }

    @InterfaceC3525oOO0oO00
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().OooO0o();
    }

    public int getFabAlignmentMode() {
        return this.oo000o;
    }

    @InterfaceC5553yi
    public int getFabAlignmentModeEndMargin() {
        return this.o0ooOOo;
    }

    public int getFabAnchorMode() {
        return this.o00oO0O;
    }

    public int getFabAnimationMode() {
        return this.o00oO0o;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().OooO();
    }

    @InterfaceC3525oOO0oO00
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().OooOO0();
    }

    public boolean getHideOnScroll() {
        return this.o0Oo0oo;
    }

    public int getMenuAlignmentMode() {
        return this.o0ooOoO;
    }

    public final void o000() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.o00ooo != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (o0000OOO()) {
            o000Ooo(actionMenuView, this.oo000o, this.o00000);
        } else {
            o000Ooo(actionMenuView, 0, false);
        }
    }

    public void o0000() {
        getBehavior().OoooO00();
    }

    public void o00000o0(@InterfaceC1485da OooOO0 oooOO0) {
        if (this.o000000 == null) {
            this.o000000 = new ArrayList<>();
        }
        this.o000000.add(oooOO0);
    }

    public void o00000oO(@InterfaceC1485da HideBottomViewOnScrollBehavior.OooO0O0 oooO0O0) {
        getBehavior().Oooo0oo(oooO0O0);
    }

    public final void o00000oo() {
        Animator animator = this.o00ooo;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.o00o0O;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    @InterfaceC0711Ka
    public final View o0000O() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).OooOo(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final void o0000O0() {
        ArrayList<OooOO0> arrayList;
        int i = this.o000OOo - 1;
        this.o000OOo = i;
        if (i != 0 || (arrayList = this.o000000) == null) {
            return;
        }
        Iterator<OooOO0> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().OooO0O0(this);
        }
    }

    public void o0000O00(int i, List<Animator> list) {
        FloatingActionButton floatingActionButtonO000OO = o000OO();
        if (floatingActionButtonO000OO == null || floatingActionButtonO000OO.OooOOo()) {
            return;
        }
        o0000O0O();
        floatingActionButtonO000OO.OooOOOo(new C0365OooO0o0(i));
    }

    public final void o0000O0O() {
        ArrayList<OooOO0> arrayList;
        int i = this.o000OOo;
        this.o000OOo = i + 1;
        if (i != 0 || (arrayList = this.o000000) == null) {
            return;
        }
        Iterator<OooOO0> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(this);
        }
    }

    public final float o0000OO(int i) {
        boolean zOooOOoo = C5013qH.OooOOoo(this);
        if (i != 1) {
            return 0.0f;
        }
        View viewO0000O = o0000O();
        return ((getMeasuredWidth() / 2) - ((zOooOOoo ? this.o00000Oo : this.o00000OO) + ((this.o0ooOOo == -1 || viewO0000O == null) ? this.o0ooOO0 : (viewO0000O.getMeasuredWidth() / 2) + this.o0ooOOo))) * (zOooOOoo ? -1 : 1);
    }

    public int o0000OO0(@InterfaceC1485da ActionMenuView actionMenuView, int i, boolean z) {
        int dimensionPixelOffset = 0;
        if (this.o0ooOoO != 1 && (i != 1 || !z)) {
            return 0;
        }
        boolean zOooOOoo = C5013qH.OooOOoo(this);
        int measuredWidth = zOooOOoo ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0210OooO0oO) && (((Toolbar.C0210OooO0oO) childAt.getLayoutParams()).OooO00o & C4373oo0oo0oo.OooO0Oo) == 8388611) {
                measuredWidth = zOooOOoo ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zOooOOoo ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i3 = zOooOOoo ? this.o00000OO : -this.o00000Oo;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(C1293ak.OooO0o.o00O0Oo);
            if (!zOooOOoo) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i3) + dimensionPixelOffset);
    }

    public final boolean o0000OOO() {
        FloatingActionButton floatingActionButtonO000OO = o000OO();
        return floatingActionButtonO000OO != null && floatingActionButtonO000OO.OooOOoo();
    }

    public boolean o0000OOo() {
        return getBehavior().OoooO0();
    }

    public boolean o0000Oo0() {
        return getBehavior().OoooO0O();
    }

    public final void o0000OoO(int i, boolean z) {
        if (!C1864jG.o0000OO(this)) {
            this.o000000o = false;
            o0000ooO(this.o000000O);
            return;
        }
        Animator animator = this.o00ooo;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!o0000OOO()) {
            i = 0;
            z = false;
        }
        o0000oO(i, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.o00ooo = animatorSet;
        animatorSet.addListener(new OooO0o());
        this.o00ooo.start();
    }

    public final void o0000Ooo(@InterfaceC1485da FloatingActionButton floatingActionButton) {
        floatingActionButton.OooO0o(this.o00000o0);
        floatingActionButton.OooO0oO(new OooO());
        floatingActionButton.OooO0oo(this.o0000Ooo);
    }

    public void o0000o(boolean z) {
        getBehavior().OoooOOO(this, z);
    }

    public final void o0000o0(int i) {
        if (this.oo000o == i || !C1864jG.o0000OO(this)) {
            return;
        }
        Animator animator = this.o00o0O;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.o00oO0o == 1) {
            o0000oo(i, arrayList);
        } else {
            o0000O00(i, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(C5333v7.OooO0oO(getContext(), o0000O00, C2399o00O0oOo.OooO00o));
        this.o00o0O = animatorSet;
        animatorSet.addListener(new C0364OooO0Oo());
        this.o00o0O.start();
    }

    @InterfaceC0711Ka
    public final Drawable o0000o0O(@InterfaceC0711Ka Drawable drawable) {
        if (drawable == null || this.o00Oo0 == null) {
            return drawable;
        }
        Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(drawable.mutate());
        C3603oOOOOoO.OooOOO(drawableOooOOo, this.o00Oo0.intValue());
        return drawableOooOOo;
    }

    public void o0000o0o() {
        o0000o(true);
    }

    public final void o0000oO(int i, boolean z, @InterfaceC1485da List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - o0000OO0(actionMenuView, i, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new C0366OooO0oO(actionMenuView, i, z));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    public void o0000oO0() {
        o0000oOO(true);
    }

    public void o0000oOO(boolean z) {
        getBehavior().OoooOo0(this, z);
    }

    public void o0000oOo(@InterfaceC1485da OooOO0 oooOO0) {
        ArrayList<OooOO0> arrayList = this.o000000;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(oooOO0);
    }

    public final void o0000oo(int i, @InterfaceC1485da List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(o000OO(), "translationX", o0000OO(i));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    public void o0000oo0(@InterfaceC1485da HideBottomViewOnScrollBehavior.OooO0O0 oooO0O0) {
        getBehavior().OoooO(oooO0O0);
    }

    public void o0000ooO(@InterfaceC1953k6 int i) {
        if (i != 0) {
            this.o000000O = 0;
            getMenu().clear();
            OooOoO(i);
        }
    }

    public final void o000O000() {
        getTopEdgeTreatment().OooOo0O(getFabTranslationX());
        this.o00Ooo.o00ooo((this.o00000 && o0000OOO() && this.o00oO0O == 1) ? 1.0f : 0.0f);
        View viewO0000O = o0000O();
        if (viewO0000O != null) {
            viewO0000O.setTranslationY(getFabTranslationY());
            viewO0000O.setTranslationX(getFabTranslationX());
        }
    }

    public final void o000O0O(@InterfaceC1485da ActionMenuView actionMenuView, int i, boolean z, boolean z2) {
        RunnableC0367OooO0oo runnableC0367OooO0oo = new RunnableC0367OooO0oo(actionMenuView, i, z);
        if (z2) {
            actionMenuView.post(runnableC0367OooO0oo);
        } else {
            runnableC0367OooO0oo.run();
        }
    }

    public boolean o000O0o(@InterfaceC5553yi int i) {
        float f = i;
        if (f == getTopEdgeTreatment().OooOOO()) {
            return false;
        }
        getTopEdgeTreatment().OooOo0(f);
        this.o00Ooo.invalidateSelf();
        return true;
    }

    @InterfaceC0711Ka
    public final FloatingActionButton o000OO() {
        View viewO0000O = o0000O();
        if (viewO0000O instanceof FloatingActionButton) {
            return (FloatingActionButton) viewO0000O;
        }
        return null;
    }

    public void o000OoO(int i, @InterfaceC1953k6 int i2) {
        this.o000000O = i2;
        this.o000000o = true;
        o0000OoO(i, this.o00000);
        o0000o0(i);
        this.oo000o = i;
    }

    public final void o000Ooo(@InterfaceC1485da ActionMenuView actionMenuView, int i, boolean z) {
        o000O0O(actionMenuView, i, z, false);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o(this, this.o00Ooo);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            o00000oo();
            o000O000();
            final View viewO0000O = o0000O();
            if (viewO0000O != null && C1864jG.o0000OO(viewO0000O)) {
                viewO0000O.post(new Runnable() { // from class: com.ninja.engine.o0ooO0O0
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewO0000O.requestLayout();
                    }
                });
            }
        }
        o000();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof OooOOOO)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooOOOO oooOOOO = (OooOOOO) parcelable;
        super.onRestoreInstanceState(oooOOOO.OooO00o());
        this.oo000o = oooOOOO.OooOo0;
        this.o00000 = oooOOOO.OooOo0O;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @InterfaceC1485da
    public Parcelable onSaveInstanceState() {
        OooOOOO oooOOOO = new OooOOOO(super.onSaveInstanceState());
        oooOOOO.OooOo0 = this.oo000o;
        oooOOOO.OooOo0O = this.o00000;
        return oooOOOO;
    }

    public void setBackgroundTint(@InterfaceC0711Ka ColorStateList colorStateList) {
        C3603oOOOOoO.OooOOOO(this.o00Ooo, colorStateList);
    }

    public void setCradleVerticalOffset(@InterfaceC3525oOO0oO00 float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().OooOOOo(f);
            this.o00Ooo.invalidateSelf();
            o000O000();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        this.o00Ooo.o00Ooo(f);
        getBehavior().OoooOO0(this, this.o00Ooo.Oooo0o0() - this.o00Ooo.Oooo0OO());
    }

    public void setFabAlignmentMode(int i) {
        o000OoO(i, 0);
    }

    public void setFabAlignmentModeEndMargin(@InterfaceC5553yi int i) {
        if (this.o0ooOOo != i) {
            this.o0ooOOo = i;
            o000O000();
        }
    }

    public void setFabAnchorMode(int i) {
        this.o00oO0O = i;
        o000O000();
        View viewO0000O = o0000O();
        if (viewO0000O != null) {
            o000Oo0(this, viewO0000O);
            viewO0000O.requestLayout();
            this.o00Ooo.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i) {
        this.o00oO0o = i;
    }

    public void setFabCornerSize(@InterfaceC3525oOO0oO00 float f) {
        if (f != getTopEdgeTreatment().OooO0oO()) {
            getTopEdgeTreatment().OooOOo0(f);
            this.o00Ooo.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@InterfaceC3525oOO0oO00 float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().OooOOoo(f);
            this.o00Ooo.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@InterfaceC3525oOO0oO00 float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().OooOo00(f);
            this.o00Ooo.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.o0Oo0oo = z;
    }

    public void setMenuAlignmentMode(int i) {
        if (this.o0ooOoO != i) {
            this.o0ooOoO = i;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                o000Ooo(actionMenuView, this.oo000o, o0000OOO());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@InterfaceC0711Ka Drawable drawable) {
        super.setNavigationIcon(o0000o0O(drawable));
    }

    public void setNavigationIconTint(@InterfaceC3158oO0000O int i) {
        this.o00Oo0 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0000oO0);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0O0
    @InterfaceC1485da
    public Behavior getBehavior() {
        if (this.o00000O0 == null) {
            this.o00000O0 = new Behavior();
        }
        return this.o00000O0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = o00000oO;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        C1851j5 c1851j5 = new C1851j5();
        this.o00Ooo = c1851j5;
        this.o000OOo = 0;
        this.o000000O = 0;
        this.o000000o = false;
        this.o00000 = true;
        this.o00000o0 = new OooO00o();
        this.o0000Ooo = new OooO0O0();
        Context context2 = getContext();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.o00o0OO0, i, i2, new int[0]);
        ColorStateList colorStateListOooO00o = C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.o00o0OOO);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o00o0oO)) {
            setNavigationIconTint(typedArrayOooOO0O.getColor(C1293ak.OooOOOO.o00o0oO, -1));
        }
        int dimensionPixelSize = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o00o0OOo, 0);
        float dimensionPixelOffset = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.o00o0o00, 0);
        float dimensionPixelOffset2 = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.o00o0o0O, 0);
        float dimensionPixelOffset3 = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.o00o0o0o, 0);
        this.oo000o = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o00o0Oo0, 0);
        this.o00oO0o = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o00o0Ooo, 0);
        this.o00oO0O = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o00o0OoO, 1);
        this.o0OOO0o = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o00o0oo, true);
        this.o0ooOoO = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o00o0oO0, 0);
        this.o0Oo0oo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o00o0o, false);
        this.o0OO00O = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o00o0oOO, false);
        this.oo0o0Oo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o00o0oOo, false);
        this.o0O0O00 = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o00o0oo0, false);
        this.o0ooOOo = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.o00o0Oo, -1);
        boolean z = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o00o0OO, true);
        typedArrayOooOO0O.recycle();
        this.o0ooOO0 = getResources().getDimensionPixelOffset(C1293ak.OooO0o.o0Oo0oO);
        c1851j5.setShapeAppearanceModel(C0668Iq.OooO00o().Oooo00O(new C2788o0Oo0O00(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3)).OooOOO0());
        if (z) {
            c1851j5.o0Oo0oo(2);
        } else {
            c1851j5.o0Oo0oo(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        c1851j5.o00oO0o(Paint.Style.FILL);
        c1851j5.OoooOoo(context2);
        setElevation(dimensionPixelSize);
        C3603oOOOOoO.OooOOOO(c1851j5, colorStateListOooO00o);
        C1864jG.o000OoOo(this, c1851j5);
        C5013qH.OooO0oO(this, attributeSet, i, i2, new OooO0OO());
    }
}
