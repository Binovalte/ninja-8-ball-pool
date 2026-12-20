package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1549eK;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5333v7;
import com.ninja.engine.H1;
import com.ninja.engine.InterfaceC0567Fb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.InterfaceC4561ooOOOoOo;
import com.ninja.engine.InterfaceC4663ooOoOooO;
import com.ninja.engine.O00O00OO;
import com.ninja.engine.Ry;
import com.ninja.engine.ZJ;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
    public static final int OooOoOO = 0;
    public static final int OooOoo = -2;
    public static final int OooOoo0 = 1;
    public static final int OooOooO = -1;
    public static final int OooOooo = 0;
    public static final int Oooo = 1;
    public static final int Oooo0 = 150;
    public static final int Oooo000 = 250;
    public static final int Oooo00O = 180;
    public static final int Oooo0O0 = 75;
    public static final float Oooo0o = 0.8f;
    public static final int Oooo0oo = 0;

    @InterfaceC1485da
    public final C0425OooOo0o OooO;
    public final int OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;
    public final TimeInterpolator OooO0Oo;
    public final TimeInterpolator OooO0o;
    public final TimeInterpolator OooO0o0;

    @InterfaceC1485da
    public final ViewGroup OooO0oO;
    public final Context OooO0oo;

    @InterfaceC1485da
    public final InterfaceC4561ooOOOoOo OooOO0;
    public int OooOO0O;
    public boolean OooOO0o;
    public boolean OooOOO;

    @InterfaceC0711Ka
    public ViewOnAttachStateChangeListenerC0421OooOOo0 OooOOO0;

    @InterfaceC1300am(29)
    public final Runnable OooOOOO;
    public int OooOOOo;
    public int OooOOo;
    public int OooOOo0;
    public int OooOOoo;
    public Behavior OooOo;
    public int OooOo0;
    public int OooOo00;
    public boolean OooOo0O;
    public List<AbstractC0422OooOOoo<B>> OooOo0o;

    @InterfaceC1485da
    public com.google.android.material.snackbar.OooO00o.OooO0O0 OooOoO;

    @InterfaceC0711Ka
    public final AccessibilityManager OooOoO0;
    public static final TimeInterpolator Oooo00o = C2399o00O0oOo.OooO0O0;
    public static final TimeInterpolator Oooo0OO = C2399o00O0oOo.OooO00o;
    public static final TimeInterpolator Oooo0o0 = C2399o00O0oOo.OooO0Oo;
    public static final boolean OoooO00 = false;
    public static final int[] OoooO0 = {C1293ak.OooO0OO.oO00OoO0};
    public static final String OoooO0O = BaseTransientBottomBar.class.getSimpleName();

    @InterfaceC1485da
    public static final Handler Oooo0oO = new Handler(Looper.getMainLooper(), new C0417OooO0oo());

    public static class Behavior extends SwipeDismissBehavior<View> {

        @InterfaceC1485da
        public final OooOo00 Oooo0o = new OooOo00(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public boolean OooOOoo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da MotionEvent motionEvent) {
            this.Oooo0o.OooO0O0(coordinatorLayout, view, motionEvent);
            return super.OooOOoo(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean Oooo0oo(View view) {
            return this.Oooo0o.OooO00o(view);
        }

        public final void OooooO0(@InterfaceC1485da BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.Oooo0o.OooO0OO(baseTransientBottomBar);
        }
    }

    public class OooO implements Runnable {
        public OooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.OooO == null || baseTransientBottomBar.OooO0oo == null) {
                return;
            }
            int iHeight = (ZJ.OooO0O0(BaseTransientBottomBar.this.OooO0oo).height() - BaseTransientBottomBar.this.Oooo0oO()) + ((int) BaseTransientBottomBar.this.OooO.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.OooOo00) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.OooOo0 = baseTransientBottomBar2.OooOo00;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.OooO.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                String unused = BaseTransientBottomBar.OoooO0O;
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.OooOo0 = baseTransientBottomBar3.OooOo00;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.OooOo00 - iHeight;
            BaseTransientBottomBar.this.OooO.requestLayout();
        }
    }

    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ int OooO00o;

        public OooO00o(int i) {
            this.OooO00o = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.OoooOo0(this.OooO00o);
        }
    }

    public class OooO0O0 implements ValueAnimator.AnimatorUpdateListener {
        public OooO0O0() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.OooO.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class OooO0OO implements ValueAnimator.AnimatorUpdateListener {
        public OooO0OO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.OooO.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.OooO.setScaleY(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooO0Oo, reason: case insensitive filesystem */
    public class C0414OooO0Oo extends AnimatorListenerAdapter {
        public C0414OooO0Oo() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.OoooOoO();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.OooOO0.OooO00o(BaseTransientBottomBar.this.OooO0OO - BaseTransientBottomBar.this.OooO00o, BaseTransientBottomBar.this.OooO00o);
        }
    }

    public class OooO0o extends AnimatorListenerAdapter {
        public final /* synthetic */ int OooO00o;

        public OooO0o(int i) {
            this.OooO00o = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.OoooOo0(this.OooO00o);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.OooOO0.OooO0O0(0, BaseTransientBottomBar.this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooO0o0, reason: case insensitive filesystem */
    public class C0415OooO0o0 implements ValueAnimator.AnimatorUpdateListener {
        public int OooO00o;
        public final /* synthetic */ int OooO0O0;

        public C0415OooO0o0(int i) {
            this.OooO0O0 = i;
            this.OooO00o = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.OoooO00) {
                C1864jG.o0000oOO(BaseTransientBottomBar.this.OooO, iIntValue - this.OooO00o);
            } else {
                BaseTransientBottomBar.this.OooO.setTranslationY(iIntValue);
            }
            this.OooO00o = iIntValue;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooO0oO, reason: case insensitive filesystem */
    public class C0416OooO0oO implements ValueAnimator.AnimatorUpdateListener {
        public int OooO00o = 0;

        public C0416OooO0oO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.OoooO00) {
                C1864jG.o0000oOO(BaseTransientBottomBar.this.OooO, iIntValue - this.OooO00o);
            } else {
                BaseTransientBottomBar.this.OooO.setTranslationY(iIntValue);
            }
            this.OooO00o = iIntValue;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooO0oo, reason: case insensitive filesystem */
    public class C0417OooO0oo implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(@InterfaceC1485da Message message) {
            int i = message.what;
            if (i == 0) {
                ((BaseTransientBottomBar) message.obj).o00Oo0();
                return true;
            }
            if (i != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).Oooo(message.arg1);
            return true;
        }
    }

    public class OooOO0 implements InterfaceC0567Fb {
        public OooOO0() {
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        @InterfaceC1485da
        public C2109mJ OooO00o(View view, @InterfaceC1485da C2109mJ c2109mJ) {
            BaseTransientBottomBar.this.OooOOOo = c2109mJ.OooOOOO();
            BaseTransientBottomBar.this.OooOOo0 = c2109mJ.OooOOOo();
            BaseTransientBottomBar.this.OooOOo = c2109mJ.OooOOo0();
            BaseTransientBottomBar.this.o00oO0O();
            return c2109mJ;
        }
    }

    public class OooOO0O extends C0918OoooOOo {
        public OooOO0O() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.OooO00o(1048576);
            c2247o0000OOO.o000Ooo(true);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooOO0(View view, int i, Bundle bundle) {
            if (i != 1048576) {
                return super.OooOO0(view, i, bundle);
            }
            BaseTransientBottomBar.this.OooOoOO();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOO0o, reason: case insensitive filesystem */
    public class C0418OooOO0o implements com.google.android.material.snackbar.OooO00o.OooO0O0 {
        public C0418OooOO0o() {
        }

        @Override // com.google.android.material.snackbar.OooO00o.OooO0O0
        public void OooO00o() {
            Handler handler = BaseTransientBottomBar.Oooo0oO;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.OooO00o.OooO0O0
        public void OooO0O0(int i) {
            Handler handler = BaseTransientBottomBar.Oooo0oO;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }
    }

    public class OooOOO implements SwipeDismissBehavior.OooO0OO {
        public OooOOO() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.OooO0OO
        public void OooO00o(@InterfaceC1485da View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.OooOoo0(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.OooO0OO
        public void OooO0O0(int i) {
            if (i == 0) {
                com.google.android.material.snackbar.OooO00o.OooO0OO().OooOO0o(BaseTransientBottomBar.this.OooOoO);
            } else if (i == 1 || i == 2) {
                com.google.android.material.snackbar.OooO00o.OooO0OO().OooOO0O(BaseTransientBottomBar.this.OooOoO);
            }
        }
    }

    public class OooOOO0 implements Runnable {
        public OooOOO0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.OoooOo0(3);
        }
    }

    public class OooOOOO implements Runnable {
        public OooOOOO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0425OooOo0o c0425OooOo0o = BaseTransientBottomBar.this.OooO;
            if (c0425OooOo0o == null) {
                return;
            }
            if (c0425OooOo0o.getParent() != null) {
                BaseTransientBottomBar.this.OooO.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.OooO.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.o00o0O();
            } else {
                BaseTransientBottomBar.this.oo000o();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOOOo, reason: case insensitive filesystem */
    public class C0419OooOOOo extends AnimatorListenerAdapter {
        public C0419OooOOOo() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.OoooOoO();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOOo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0420OooOOo {
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOOo0, reason: case insensitive filesystem */
    public static class ViewOnAttachStateChangeListenerC0421OooOOo0 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        @InterfaceC1485da
        public final WeakReference<BaseTransientBottomBar> OooOOoo;

        @InterfaceC1485da
        public final WeakReference<View> OooOo00;

        public ViewOnAttachStateChangeListenerC0421OooOOo0(@InterfaceC1485da BaseTransientBottomBar baseTransientBottomBar, @InterfaceC1485da View view) {
            this.OooOOoo = new WeakReference<>(baseTransientBottomBar);
            this.OooOo00 = new WeakReference<>(view);
        }

        public static ViewOnAttachStateChangeListenerC0421OooOOo0 OooO00o(@InterfaceC1485da BaseTransientBottomBar baseTransientBottomBar, @InterfaceC1485da View view) {
            ViewOnAttachStateChangeListenerC0421OooOOo0 viewOnAttachStateChangeListenerC0421OooOOo0 = new ViewOnAttachStateChangeListenerC0421OooOOo0(baseTransientBottomBar, view);
            if (C1864jG.o0000oo(view)) {
                C5013qH.OooO0O0(view, viewOnAttachStateChangeListenerC0421OooOOo0);
            }
            view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0421OooOOo0);
            return viewOnAttachStateChangeListenerC0421OooOOo0;
        }

        @InterfaceC0711Ka
        public View OooO0O0() {
            return this.OooOo00.get();
        }

        public void OooO0OO() {
            if (this.OooOo00.get() != null) {
                this.OooOo00.get().removeOnAttachStateChangeListener(this);
                C5013qH.OooOo0O(this.OooOo00.get(), this);
            }
            this.OooOo00.clear();
            this.OooOOoo.clear();
        }

        public final boolean OooO0Oo() {
            if (this.OooOOoo.get() != null) {
                return false;
            }
            OooO0OO();
            return true;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (OooO0Oo() || !this.OooOOoo.get().OooOOO) {
                return;
            }
            this.OooOOoo.get().OoooOoo();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (OooO0Oo()) {
                return;
            }
            C5013qH.OooO0O0(view, this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (OooO0Oo()) {
                return;
            }
            C5013qH.OooOo0O(view, this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOOoo, reason: case insensitive filesystem */
    public static abstract class AbstractC0422OooOOoo<B> {
        public static final int OooO00o = 0;
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 3;
        public static final int OooO0o0 = 4;

        /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOOoo$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }

        public void OooO00o(B b, int i) {
        }

        public void OooO0O0(B b) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOo0, reason: case insensitive filesystem */
    @Deprecated
    public interface InterfaceC0423OooOo0 extends InterfaceC4561ooOOOoOo {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static class OooOo00 {
        public com.google.android.material.snackbar.OooO00o.OooO0O0 OooO00o;

        public OooOo00(@InterfaceC1485da SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.OoooOoO(0.1f);
            swipeDismissBehavior.OoooOOO(0.6f);
            swipeDismissBehavior.OoooOoo(0);
        }

        public boolean OooO00o(View view) {
            return view instanceof C0425OooOo0o;
        }

        public void OooO0O0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.Oooo00O(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.OooO00o.OooO0OO().OooOO0O(this.OooO00o);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.OooO00o.OooO0OO().OooOO0o(this.OooO00o);
            }
        }

        public void OooO0OO(@InterfaceC1485da BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.OooO00o = baseTransientBottomBar.OooOoO;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOo0O, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC4663ooOoOooO(from = C1549eK.OooO0o0)
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0424OooOo0O {
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOo0o, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static class C0425OooOo0o extends FrameLayout {
        public static final View.OnTouchListener OooOooO = new OooO00o();

        @InterfaceC0711Ka
        public BaseTransientBottomBar<?> OooOOoo;
        public final int OooOo;
        public int OooOo0;

        @InterfaceC0711Ka
        public C0668Iq OooOo00;
        public final float OooOo0O;
        public final float OooOo0o;
        public ColorStateList OooOoO;
        public final int OooOoO0;
        public PorterDuff.Mode OooOoOO;
        public boolean OooOoo;

        @InterfaceC0711Ka
        public Rect OooOoo0;

        /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$OooOo0o$OooO00o */
        public class OooO00o implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public C0425OooOo0o(@InterfaceC1485da Context context) {
            this(context, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.OooOOoo = baseTransientBottomBar;
        }

        public void OooO0OO(ViewGroup viewGroup) {
            this.OooOoo = true;
            viewGroup.addView(this);
            this.OooOoo = false;
        }

        @InterfaceC1485da
        public final Drawable OooO0Oo() {
            int iOooOo0O = H1.OooOo0O(this, C1293ak.OooO0OO.o00OoOO, C1293ak.OooO0OO.o00OOOoO, getBackgroundOverlayColorAlpha());
            C0668Iq c0668Iq = this.OooOo00;
            Drawable drawableOooOoO = c0668Iq != null ? BaseTransientBottomBar.OooOoO(iOooOo0O, c0668Iq) : BaseTransientBottomBar.OooOoO0(iOooOo0O, getResources());
            ColorStateList colorStateList = this.OooOoO;
            Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(drawableOooOoO);
            if (colorStateList != null) {
                C3603oOOOOoO.OooOOOO(drawableOooOOo, this.OooOoO);
            }
            return drawableOooOOo;
        }

        public final void OooO0o0(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.OooOoo0 = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        public float getActionTextColorAlpha() {
            return this.OooOo0o;
        }

        public int getAnimationMode() {
            return this.OooOo0;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.OooOo0O;
        }

        public int getMaxInlineActionWidth() {
            return this.OooOoO0;
        }

        public int getMaxWidth() {
            return this.OooOo;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.OooOOoo;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.o000oOoO();
            }
            C1864jG.o000O0oO(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.OooOOoo;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.OoooOOO();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.OooOOoo;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.OoooOOo();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (this.OooOo > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = this.OooOo;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        public void setAnimationMode(int i) {
            this.OooOo0 = i;
        }

        @Override // android.view.View
        public void setBackground(@InterfaceC0711Ka Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@InterfaceC0711Ka Drawable drawable) {
            if (drawable != null && this.OooOoO != null) {
                drawable = C3603oOOOOoO.OooOOo(drawable.mutate());
                C3603oOOOOoO.OooOOOO(drawable, this.OooOoO);
                C3603oOOOOoO.OooOOOo(drawable, this.OooOoOO);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
            this.OooOoO = colorStateList;
            if (getBackground() != null) {
                Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(getBackground().mutate());
                C3603oOOOOoO.OooOOOO(drawableOooOOo, colorStateList);
                C3603oOOOOoO.OooOOOo(drawableOooOOo, this.OooOoOO);
                if (drawableOooOOo != getBackground()) {
                    super.setBackgroundDrawable(drawableOooOOo);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
            this.OooOoOO = mode;
            if (getBackground() != null) {
                Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(getBackground().mutate());
                C3603oOOOOoO.OooOOOo(drawableOooOOo, mode);
                if (drawableOooOOo != getBackground()) {
                    super.setBackgroundDrawable(drawableOooOOo);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.OooOoo || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            OooO0o0((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.OooOOoo;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.o00oO0O();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(@InterfaceC0711Ka View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : OooOooO);
            super.setOnClickListener(onClickListener);
        }

        public C0425OooOo0o(@InterfaceC1485da Context context, AttributeSet attributeSet) {
            super(C5144s5.OooO0OO(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oo0000oO);
            if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.oo000OO0)) {
                C1864jG.o000o00O(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oo000OO0, 0));
            }
            this.OooOo0 = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oo000O0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.oo000OO) || typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.oo000OOO)) {
                this.OooOo00 = C0668Iq.OooO0o0(context2, attributeSet, 0, 0).OooOOO0();
            }
            this.OooOo0O = typedArrayObtainStyledAttributes.getFloat(C1293ak.OooOOOO.oo000O0O, 1.0f);
            setBackgroundTintList(C1795i5.OooO00o(context2, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oo000O0o));
            setBackgroundTintMode(C5013qH.OooOo0(typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oo000O, -1), PorterDuff.Mode.SRC_IN));
            this.OooOo0o = typedArrayObtainStyledAttributes.getFloat(C1293ak.OooOOOO.oo000, 1.0f);
            this.OooOo = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oo0000oo, -1);
            this.OooOoO0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oo0OOOO, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(OooOooO);
            setFocusable(true);
            if (getBackground() == null) {
                C1864jG.o000OoOo(this, OooO0Oo());
            }
        }
    }

    public BaseTransientBottomBar(@InterfaceC1485da Context context, @InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC1485da InterfaceC4561ooOOOoOo interfaceC4561ooOOOoOo) {
        this.OooOOO = false;
        this.OooOOOO = new OooO();
        this.OooOoO = new C0418OooOO0o();
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (interfaceC4561ooOOOoOo == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.OooO0oO = viewGroup;
        this.OooOO0 = interfaceC4561ooOOOoOo;
        this.OooO0oo = context;
        Ry.OooO00o(context);
        C0425OooOo0o c0425OooOo0o = (C0425OooOo0o) LayoutInflater.from(context).inflate(Oooo0OO(), viewGroup, false);
        this.OooO = c0425OooOo0o;
        c0425OooOo0o.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.OooO0OO(c0425OooOo0o.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(c0425OooOo0o.getMaxInlineActionWidth());
        }
        c0425OooOo0o.addView(view);
        C1864jG.o000OOoO(c0425OooOo0o, 1);
        C1864jG.o000o0O(c0425OooOo0o, 1);
        C1864jG.o000o00o(c0425OooOo0o, true);
        C1864jG.o000oo0o(c0425OooOo0o, new OooOO0());
        C1864jG.o000OOO(c0425OooOo0o, new OooOO0O());
        this.OooOoO0 = (AccessibilityManager) context.getSystemService("accessibility");
        this.OooO0OO = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oOooo0, 250);
        this.OooO00o = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oOooo0, 150);
        this.OooO0O0 = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oOoooo, 75);
        this.OooO0Oo = C5333v7.OooO0oO(context, C1293ak.OooO0OO.o0oo0O0O, Oooo0OO);
        this.OooO0o = C5333v7.OooO0oO(context, C1293ak.OooO0OO.o0oo0O0O, Oooo0o0);
        this.OooO0o0 = C5333v7.OooO0oO(context, C1293ak.OooO0OO.o0oo0O0O, Oooo00o);
    }

    @InterfaceC1485da
    public static C1851j5 OooOoO(@InterfaceC3158oO0000O int i, @InterfaceC1485da C0668Iq c0668Iq) {
        C1851j5 c1851j5 = new C1851j5(c0668Iq);
        c1851j5.o00o0O(ColorStateList.valueOf(i));
        return c1851j5;
    }

    @InterfaceC1485da
    public static GradientDrawable OooOoO0(@InterfaceC3158oO0000O int i, @InterfaceC1485da Resources resources) {
        float dimension = resources.getDimension(C1293ak.OooO0o.o0oOoOoO);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public final int OooOo() {
        if (OooOooO() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        OooOooO().getLocationOnScreen(iArr);
        int i = iArr[1];
        int[] iArr2 = new int[2];
        this.OooO0oO.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.OooO0oO.getHeight()) - i;
    }

    @InterfaceC1485da
    public B OooOo0(@InterfaceC0711Ka AbstractC0422OooOOoo<B> abstractC0422OooOOoo) {
        if (abstractC0422OooOOoo == null) {
            return this;
        }
        if (this.OooOo0o == null) {
            this.OooOo0o = new ArrayList();
        }
        this.OooOo0o.add(abstractC0422OooOOoo);
        return this;
    }

    public void OooOo0O() {
        this.OooO.post(new OooOOOO());
    }

    public final void OooOo0o(int i) {
        if (this.OooO.getAnimationMode() == 1) {
            o00ooo(i);
        } else {
            o00oO0o(i);
        }
    }

    public void OooOoOO() {
        OooOoo0(3);
    }

    public final ValueAnimator OooOoo(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.OooO0Oo);
        valueAnimatorOfFloat.addUpdateListener(new OooO0O0());
        return valueAnimatorOfFloat;
    }

    public void OooOoo0(int i) {
        com.google.android.material.snackbar.OooO00o.OooO0OO().OooO0O0(this.OooOoO, i);
    }

    @InterfaceC0711Ka
    public View OooOooO() {
        ViewOnAttachStateChangeListenerC0421OooOOo0 viewOnAttachStateChangeListenerC0421OooOOo0 = this.OooOOO0;
        if (viewOnAttachStateChangeListenerC0421OooOOo0 == null) {
            return null;
        }
        return viewOnAttachStateChangeListenerC0421OooOOo0.OooO0O0();
    }

    public int OooOooo() {
        return this.OooO.getAnimationMode();
    }

    public final void Oooo(int i) {
        if (o0OoOo0() && this.OooO.getVisibility() == 0) {
            OooOo0o(i);
        } else {
            OoooOo0(i);
        }
    }

    @InterfaceC1485da
    public SwipeDismissBehavior<? extends View> Oooo0() {
        return new Behavior();
    }

    public Behavior Oooo000() {
        return this.OooOo;
    }

    @InterfaceC1485da
    public Context Oooo00O() {
        return this.OooO0oo;
    }

    public int Oooo00o() {
        return this.OooOO0O;
    }

    public final ValueAnimator Oooo0O0(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.OooO0o);
        valueAnimatorOfFloat.addUpdateListener(new OooO0OO());
        return valueAnimatorOfFloat;
    }

    @O00O00OO
    public int Oooo0OO() {
        return Oooo0oo() ? C1293ak.OooOO0O.o000000O : C1293ak.OooOO0O.Oooo000;
    }

    @InterfaceC1485da
    public View Oooo0o() {
        return this.OooO;
    }

    public final int Oooo0o0() {
        int height = this.OooO.getHeight();
        ViewGroup.LayoutParams layoutParams = this.OooO.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    public final int Oooo0oO() {
        int[] iArr = new int[2];
        this.OooO.getLocationInWindow(iArr);
        return iArr[1] + this.OooO.getHeight();
    }

    public boolean Oooo0oo() {
        TypedArray typedArrayObtainStyledAttributes = this.OooO0oo.obtainStyledAttributes(OoooO0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    public boolean OoooO() {
        return com.google.android.material.snackbar.OooO00o.OooO0OO().OooO0o(this.OooOoO);
    }

    public boolean OoooO0() {
        return this.OooOO0o;
    }

    public boolean OoooO00() {
        return this.OooOOO;
    }

    public boolean OoooO0O() {
        return com.google.android.material.snackbar.OooO00o.OooO0OO().OooO0o0(this.OooOoO);
    }

    public final boolean OoooOO0() {
        ViewGroup.LayoutParams layoutParams = this.OooO.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C0223OooO0oO) && (((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0o() instanceof SwipeDismissBehavior);
    }

    public void OoooOOO() {
        if (OoooO()) {
            Oooo0oO.post(new OooOOO0());
        }
    }

    public void OoooOOo() {
        if (this.OooOo0O) {
            o00Ooo();
            this.OooOo0O = false;
        }
    }

    public void OoooOo0(int i) {
        com.google.android.material.snackbar.OooO00o.OooO0OO().OooO(this.OooOoO);
        List<AbstractC0422OooOOoo<B>> list = this.OooOo0o;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.OooOo0o.get(size).OooO00o(this, i);
            }
        }
        ViewParent parent = this.OooO.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.OooO);
        }
    }

    public void OoooOoO() {
        com.google.android.material.snackbar.OooO00o.OooO0OO().OooOO0(this.OooOoO);
        List<AbstractC0422OooOOoo<B>> list = this.OooOo0o;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.OooOo0o.get(size).OooO0O0(this);
            }
        }
    }

    public final void OoooOoo() {
        this.OooOOoo = OooOo();
        o00oO0O();
    }

    @InterfaceC1485da
    public B Ooooo00(@InterfaceC0711Ka AbstractC0422OooOOoo<B> abstractC0422OooOOoo) {
        List<AbstractC0422OooOOoo<B>> list;
        if (abstractC0422OooOOoo == null || (list = this.OooOo0o) == null) {
            return this;
        }
        list.remove(abstractC0422OooOOoo);
        return this;
    }

    @InterfaceC1485da
    public B Ooooo0o(@InterfaceC4558ooOOOoO int i) {
        View viewFindViewById = this.OooO0oO.findViewById(i);
        if (viewFindViewById != null) {
            return (B) OooooO0(viewFindViewById);
        }
        throw new IllegalArgumentException("Unable to find anchor view with id: " + i);
    }

    @InterfaceC1485da
    public B OooooO0(@InterfaceC0711Ka View view) {
        ViewOnAttachStateChangeListenerC0421OooOOo0 viewOnAttachStateChangeListenerC0421OooOOo0 = this.OooOOO0;
        if (viewOnAttachStateChangeListenerC0421OooOOo0 != null) {
            viewOnAttachStateChangeListenerC0421OooOOo0.OooO0OO();
        }
        this.OooOOO0 = view == null ? null : ViewOnAttachStateChangeListenerC0421OooOOo0.OooO00o(this, view);
        return this;
    }

    public void OooooOO(boolean z) {
        this.OooOOO = z;
    }

    @InterfaceC1485da
    public B OooooOo(int i) {
        this.OooO.setAnimationMode(i);
        return this;
    }

    @InterfaceC1485da
    public B Oooooo(int i) {
        this.OooOO0O = i;
        return this;
    }

    @InterfaceC1485da
    public B Oooooo0(Behavior behavior) {
        this.OooOo = behavior;
        return this;
    }

    @InterfaceC1485da
    public B OoooooO(boolean z) {
        this.OooOO0o = z;
        return this;
    }

    public final void Ooooooo(CoordinatorLayout.C0223OooO0oO c0223OooO0oO) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorOooo0 = this.OooOo;
        if (swipeDismissBehaviorOooo0 == null) {
            swipeDismissBehaviorOooo0 = Oooo0();
        }
        if (swipeDismissBehaviorOooo0 instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorOooo0).OooooO0(this);
        }
        swipeDismissBehaviorOooo0.OoooOOo(new OooOOO());
        c0223OooO0oO.OooOOo0(swipeDismissBehaviorOooo0);
        if (OooOooO() == null) {
            c0223OooO0oO.OooO0oO = 80;
        }
    }

    public void o000oOoO() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.OooO.getRootWindowInsets()) == null) {
            return;
        }
        this.OooOo00 = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        o00oO0O();
    }

    public void o00O0O() {
        com.google.android.material.snackbar.OooO00o.OooO0OO().OooOOO(Oooo00o(), this.OooOoO);
    }

    public final void o00Oo0() {
        if (this.OooO.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.OooO.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0223OooO0oO) {
                Ooooooo((CoordinatorLayout.C0223OooO0oO) layoutParams);
            }
            this.OooO.OooO0OO(this.OooO0oO);
            OoooOoo();
            this.OooO.setVisibility(4);
        }
        if (C1864jG.o0000OO(this.OooO)) {
            o00Ooo();
        } else {
            this.OooOo0O = true;
        }
    }

    public final void o00Ooo() {
        if (o0OoOo0()) {
            OooOo0O();
            return;
        }
        if (this.OooO.getParent() != null) {
            this.OooO.setVisibility(0);
        }
        OoooOoO();
    }

    public final void o00o0O() {
        ValueAnimator valueAnimatorOooOoo = OooOoo(0.0f, 1.0f);
        ValueAnimator valueAnimatorOooo0O0 = Oooo0O0(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOooOoo, valueAnimatorOooo0O0);
        animatorSet.setDuration(this.OooO00o);
        animatorSet.addListener(new C0419OooOOOo());
        animatorSet.start();
    }

    public final void o00oO0O() {
        ViewGroup.LayoutParams layoutParams = this.OooO.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || this.OooO.OooOoo0 == null || this.OooO.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = this.OooO.OooOoo0.bottom + (OooOooO() != null ? this.OooOOoo : this.OooOOOo);
        int i2 = this.OooO.OooOoo0.left + this.OooOOo0;
        int i3 = this.OooO.OooOoo0.right + this.OooOOo;
        int i4 = this.OooO.OooOoo0.top;
        boolean z = (marginLayoutParams.bottomMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.topMargin == i4) ? false : true;
        if (z) {
            marginLayoutParams.bottomMargin = i;
            marginLayoutParams.leftMargin = i2;
            marginLayoutParams.rightMargin = i3;
            marginLayoutParams.topMargin = i4;
            this.OooO.requestLayout();
        }
        if ((z || this.OooOo0 != this.OooOo00) && Build.VERSION.SDK_INT >= 29 && ooOO()) {
            this.OooO.removeCallbacks(this.OooOOOO);
            this.OooO.post(this.OooOOOO);
        }
    }

    public final void o00oO0o(int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, Oooo0o0());
        valueAnimator.setInterpolator(this.OooO0o0);
        valueAnimator.setDuration(this.OooO0OO);
        valueAnimator.addListener(new OooO0o(i));
        valueAnimator.addUpdateListener(new C0416OooO0oO());
        valueAnimator.start();
    }

    public final void o00ooo(int i) {
        ValueAnimator valueAnimatorOooOoo = OooOoo(1.0f, 0.0f);
        valueAnimatorOooOoo.setDuration(this.OooO0O0);
        valueAnimatorOooOoo.addListener(new OooO00o(i));
        valueAnimatorOooOoo.start();
    }

    public boolean o0OoOo0() {
        AccessibilityManager accessibilityManager = this.OooOoO0;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public final void oo000o() {
        int iOooo0o0 = Oooo0o0();
        if (OoooO00) {
            C1864jG.o0000oOO(this.OooO, iOooo0o0);
        } else {
            this.OooO.setTranslationY(iOooo0o0);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iOooo0o0, 0);
        valueAnimator.setInterpolator(this.OooO0o0);
        valueAnimator.setDuration(this.OooO0OO);
        valueAnimator.addListener(new C0414OooO0Oo());
        valueAnimator.addUpdateListener(new C0415OooO0o0(iOooo0o0));
        valueAnimator.start();
    }

    public final boolean ooOO() {
        return this.OooOo00 > 0 && !this.OooOO0o && OoooOO0();
    }

    public BaseTransientBottomBar(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC1485da InterfaceC4561ooOOOoOo interfaceC4561ooOOOoOo) {
        this(viewGroup.getContext(), viewGroup, view, interfaceC4561ooOOOoOo);
    }
}
