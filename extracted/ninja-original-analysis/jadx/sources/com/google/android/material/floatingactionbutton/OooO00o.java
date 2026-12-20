package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1932jv;
import com.ninja.engine.C1952k5;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C2406o00OO00O;
import com.ninja.engine.C2784o0Oo00oO;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C4590ooOOoo0;
import com.ninja.engine.C5;
import com.ninja.engine.C5125rn;
import com.ninja.engine.C5146s7;
import com.ninja.engine.C5184sn;
import com.ninja.engine.C5333v7;
import com.ninja.engine.InterfaceC0635Hq;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1436cr;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o {
    public static final long OooOooo = 100;
    public static final float Oooo = 1.0f;
    public static final int Oooo0 = 2;
    public static final long Oooo000 = 100;
    public static final int Oooo00O = 0;
    public static final int Oooo00o = 1;
    public static final float Oooo0O0 = 1.5f;
    public static final float Oooo0OO = 0.0f;
    public static final float Oooo0o = 0.4f;
    public static final float Oooo0o0 = 0.4f;
    public static final float Oooo0oO = 1.0f;
    public static final float Oooo0oo = 1.0f;
    public static final float OoooO0 = 0.0f;
    public static final float OoooO00 = 0.0f;
    public float OooO;

    @InterfaceC0711Ka
    public C0668Iq OooO00o;

    @InterfaceC0711Ka
    public C1851j5 OooO0O0;

    @InterfaceC0711Ka
    public Drawable OooO0OO;

    @InterfaceC0711Ka
    public C2784o0Oo00oO OooO0Oo;
    public boolean OooO0o;

    @InterfaceC0711Ka
    public Drawable OooO0o0;
    public float OooO0oo;
    public float OooOO0;
    public int OooOO0O;

    @InterfaceC1485da
    public final C1932jv OooOO0o;

    @InterfaceC0711Ka
    public C5146s7 OooOOO;

    @InterfaceC0711Ka
    public Animator OooOOO0;

    @InterfaceC0711Ka
    public C5146s7 OooOOOO;
    public float OooOOOo;
    public int OooOOo;
    public final InterfaceC0635Hq OooOo;
    public ArrayList<Animator.AnimatorListener> OooOo0;
    public ArrayList<Animator.AnimatorListener> OooOo00;
    public ArrayList<OooOO0> OooOo0O;
    public final FloatingActionButton OooOo0o;

    @InterfaceC0711Ka
    public ViewTreeObserver.OnPreDrawListener OooOoo;
    public static final TimeInterpolator OooOooO = C2399o00O0oOo.OooO0OO;
    public static final int OoooO0O = C1293ak.OooO0OO.o0oOooo0;
    public static final int OoooO = C1293ak.OooO0OO.o0oo0O0O;
    public static final int OoooOO0 = C1293ak.OooO0OO.o0oOoooo;
    public static final int o000oOoO = C1293ak.OooO0OO.o0oo0;
    public static final int[] OoooOOO = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] OoooOOo = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] OoooOo0 = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] OoooOoO = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] OoooOoo = {R.attr.state_enabled};
    public static final int[] Ooooo00 = new int[0];
    public boolean OooO0oO = true;
    public float OooOOo0 = 1.0f;
    public int OooOOoo = 0;
    public final Rect OooOoO0 = new Rect();
    public final RectF OooOoO = new RectF();
    public final RectF OooOoOO = new RectF();
    public final Matrix OooOoo0 = new Matrix();

    public class OooO extends OooOOO0 {
        public OooO() {
            super(OooO00o.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO00o.OooOOO0
        public float OooO00o() {
            OooO00o oooO00o = OooO00o.this;
            return oooO00o.OooO0oo + oooO00o.OooOO0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0054OooO00o extends AnimatorListenerAdapter {
        public boolean OooO00o;
        public final /* synthetic */ boolean OooO0O0;
        public final /* synthetic */ OooOO0O OooO0OO;

        public C0054OooO00o(boolean z, OooOO0O oooOO0O) {
            this.OooO0O0 = z;
            this.OooO0OO = oooOO0O;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO00o = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO00o.this.OooOOoo = 0;
            OooO00o.this.OooOOO0 = null;
            if (this.OooO00o) {
                return;
            }
            FloatingActionButton floatingActionButton = OooO00o.this.OooOo0o;
            boolean z = this.OooO0O0;
            floatingActionButton.OooO0OO(z ? 8 : 4, z);
            OooOO0O oooOO0O = this.OooO0OO;
            if (oooOO0O != null) {
                oooOO0O.OooO0O0();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OooO00o.this.OooOo0o.OooO0OO(0, this.OooO0O0);
            OooO00o.this.OooOOoo = 1;
            OooO00o.this.OooOOO0 = animator;
            this.OooO00o = false;
        }
    }

    public class OooO0O0 extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean OooO00o;
        public final /* synthetic */ OooOO0O OooO0O0;

        public OooO0O0(boolean z, OooOO0O oooOO0O) {
            this.OooO00o = z;
            this.OooO0O0 = oooOO0O;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO00o.this.OooOOoo = 0;
            OooO00o.this.OooOOO0 = null;
            OooOO0O oooOO0O = this.OooO0O0;
            if (oooOO0O != null) {
                oooOO0O.OooO00o();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            OooO00o.this.OooOo0o.OooO0OO(0, this.OooO00o);
            OooO00o.this.OooOOoo = 2;
            OooO00o.this.OooOOO0 = animator;
        }
    }

    public class OooO0OO extends C5 {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.C5, android.animation.TypeEvaluator
        /* JADX INFO: renamed from: OooO00o */
        public Matrix evaluate(float f, @InterfaceC1485da Matrix matrix, @InterfaceC1485da Matrix matrix2) {
            OooO00o.this.OooOOo0 = f;
            return super.evaluate(f, matrix, matrix2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public class C0401OooO0Oo implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float OooO00o;
        public final /* synthetic */ float OooO0O0;
        public final /* synthetic */ float OooO0OO;
        public final /* synthetic */ float OooO0Oo;
        public final /* synthetic */ float OooO0o;
        public final /* synthetic */ float OooO0o0;
        public final /* synthetic */ float OooO0oO;
        public final /* synthetic */ Matrix OooO0oo;

        public C0401OooO0Oo(float f, float f2, float f3, float f4, float f5, float f6, float f7, Matrix matrix) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
            this.OooO0OO = f3;
            this.OooO0Oo = f4;
            this.OooO0o0 = f5;
            this.OooO0o = f6;
            this.OooO0oO = f7;
            this.OooO0oo = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            OooO00o.this.OooOo0o.setAlpha(C2399o00O0oOo.OooO0O0(this.OooO00o, this.OooO0O0, 0.0f, 0.2f, fFloatValue));
            OooO00o.this.OooOo0o.setScaleX(C2399o00O0oOo.OooO00o(this.OooO0OO, this.OooO0Oo, fFloatValue));
            OooO00o.this.OooOo0o.setScaleY(C2399o00O0oOo.OooO00o(this.OooO0o0, this.OooO0Oo, fFloatValue));
            OooO00o.this.OooOOo0 = C2399o00O0oOo.OooO00o(this.OooO0o, this.OooO0oO, fFloatValue);
            OooO00o.this.OooO0oo(C2399o00O0oOo.OooO00o(this.OooO0o, this.OooO0oO, fFloatValue), this.OooO0oo);
            OooO00o.this.OooOo0o.setImageMatrix(this.OooO0oo);
        }
    }

    public class OooO0o implements ViewTreeObserver.OnPreDrawListener {
        public OooO0o() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            OooO00o.this.Oooo0();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.OooO00o$OooO0o0, reason: case insensitive filesystem */
    public class C0402OooO0o0 implements TypeEvaluator<Float> {
        public FloatEvaluator OooO00o = new FloatEvaluator();

        public C0402OooO0o0() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f, Float f2, Float f3) {
            float fFloatValue = this.OooO00o.evaluate(f, (Number) f2, (Number) f3).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.OooO00o$OooO0oO, reason: case insensitive filesystem */
    public class C0403OooO0oO extends OooOOO0 {
        public C0403OooO0oO() {
            super(OooO00o.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO00o.OooOOO0
        public float OooO00o() {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.OooO00o$OooO0oo, reason: case insensitive filesystem */
    public class C0404OooO0oo extends OooOOO0 {
        public C0404OooO0oo() {
            super(OooO00o.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO00o.OooOOO0
        public float OooO00o() {
            OooO00o oooO00o = OooO00o.this;
            return oooO00o.OooO0oo + oooO00o.OooO;
        }
    }

    public interface OooOO0 {
        void OooO00o();

        void OooO0O0();
    }

    public interface OooOO0O {
        void OooO00o();

        void OooO0O0();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.OooO00o$OooOO0o, reason: case insensitive filesystem */
    public class C0405OooOO0o extends OooOOO0 {
        public C0405OooOO0o() {
            super(OooO00o.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO00o.OooOOO0
        public float OooO00o() {
            return OooO00o.this.OooO0oo;
        }
    }

    public abstract class OooOOO0 extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean OooO00o;
        public float OooO0O0;
        public float OooO0OO;

        public OooOOO0() {
        }

        public abstract float OooO00o();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO00o.this.o0OoOo0((int) this.OooO0OO);
            this.OooO00o = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            if (!this.OooO00o) {
                C1851j5 c1851j5 = OooO00o.this.OooO0O0;
                this.OooO0O0 = c1851j5 == null ? 0.0f : c1851j5.OooOoO0();
                this.OooO0OO = OooO00o();
                this.OooO00o = true;
            }
            OooO00o oooO00o = OooO00o.this;
            float f = this.OooO0O0;
            oooO00o.o0OoOo0((int) (f + ((this.OooO0OO - f) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ OooOOO0(OooO00o oooO00o, C0054OooO00o c0054OooO00o) {
            this();
        }
    }

    public OooO00o(FloatingActionButton floatingActionButton, InterfaceC0635Hq interfaceC0635Hq) {
        this.OooOo0o = floatingActionButton;
        this.OooOo = interfaceC0635Hq;
        C1932jv c1932jv = new C1932jv();
        this.OooOO0o = c1932jv;
        c1932jv.OooO00o(OoooOOO, OooOO0O(new OooO()));
        c1932jv.OooO00o(OoooOOo, OooOO0O(new C0404OooO0oo()));
        c1932jv.OooO00o(OoooOo0, OooOO0O(new C0404OooO0oo()));
        c1932jv.OooO00o(OoooOoO, OooOO0O(new C0404OooO0oo()));
        c1932jv.OooO00o(OoooOoo, OooOO0O(new C0405OooOO0o()));
        c1932jv.OooO00o(Ooooo00, OooOO0O(new C0403OooO0oO()));
        this.OooOOOo = floatingActionButton.getRotation();
    }

    @InterfaceC1485da
    public final AnimatorSet OooO(@InterfaceC1485da C5146s7 c5146s7, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.OooOo0o, (Property<FloatingActionButton, Float>) View.ALPHA, f);
        c5146s7.OooO0oo("opacity").OooO00o(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.OooOo0o, (Property<FloatingActionButton, Float>) View.SCALE_X, f2);
        c5146s7.OooO0oo("scale").OooO00o(objectAnimatorOfFloat2);
        ooOO(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.OooOo0o, (Property<FloatingActionButton, Float>) View.SCALE_Y, f2);
        c5146s7.OooO0oo("scale").OooO00o(objectAnimatorOfFloat3);
        ooOO(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        OooO0oo(f3, this.OooOoo0);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.OooOo0o, new C4590ooOOoo0(), new OooO0OO(), new Matrix(this.OooOoo0));
        c5146s7.OooO0oo("iconScale").OooO00o(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C2406o00OO00O.OooO00o(animatorSet, arrayList);
        return animatorSet;
    }

    public void OooO0o(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        if (this.OooOo00 == null) {
            this.OooOo00 = new ArrayList<>();
        }
        this.OooOo00.add(animatorListener);
    }

    public void OooO0o0(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        if (this.OooOo0 == null) {
            this.OooOo0 = new ArrayList<>();
        }
        this.OooOo0.add(animatorListener);
    }

    public void OooO0oO(@InterfaceC1485da OooOO0 oooOO0) {
        if (this.OooOo0O == null) {
            this.OooOo0O = new ArrayList<>();
        }
        this.OooOo0O.add(oooOO0);
    }

    public final void OooO0oo(float f, @InterfaceC1485da Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.OooOo0o.getDrawable();
        if (drawable == null || this.OooOOo == 0) {
            return;
        }
        RectF rectF = this.OooOoO;
        RectF rectF2 = this.OooOoOO;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i = this.OooOOo;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.OooOOo;
        matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
    }

    public final AnimatorSet OooOO0(float f, float f2, float f3, int i, int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C0401OooO0Oo(this.OooOo0o.getAlpha(), f, this.OooOo0o.getScaleX(), f2, this.OooOo0o.getScaleY(), this.OooOOo0, f3, new Matrix(this.OooOoo0)));
        arrayList.add(valueAnimatorOfFloat);
        C2406o00OO00O.OooO00o(animatorSet, arrayList);
        animatorSet.setDuration(C5333v7.OooO0o(this.OooOo0o.getContext(), i, this.OooOo0o.getContext().getResources().getInteger(C1293ak.OooO.Oooo0o)));
        animatorSet.setInterpolator(C5333v7.OooO0oO(this.OooOo0o.getContext(), i2, C2399o00O0oOo.OooO0O0));
        return animatorSet;
    }

    @InterfaceC1485da
    public final ValueAnimator OooOO0O(@InterfaceC1485da OooOOO0 oooOOO0) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(OooOooO);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(oooOOO0);
        valueAnimator.addUpdateListener(oooOOO0);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public C1851j5 OooOO0o() {
        return new C1851j5((C0668Iq) C1827ih.OooOO0o(this.OooO00o));
    }

    public float OooOOO() {
        return this.OooO0oo;
    }

    @InterfaceC0711Ka
    public final Drawable OooOOO0() {
        return this.OooO0o0;
    }

    public boolean OooOOOO() {
        return this.OooO0o;
    }

    @InterfaceC0711Ka
    public final C5146s7 OooOOOo() {
        return this.OooOOOO;
    }

    @InterfaceC1485da
    public final ViewTreeObserver.OnPreDrawListener OooOOo() {
        if (this.OooOoo == null) {
            this.OooOoo = new OooO0o();
        }
        return this.OooOoo;
    }

    public float OooOOo0() {
        return this.OooO;
    }

    public void OooOOoo(@InterfaceC1485da Rect rect) {
        int iOooOo0o = OooOo0o();
        float fOooOOO = this.OooO0oO ? OooOOO() + this.OooOO0 : 0.0f;
        int iMax = Math.max(iOooOo0o, (int) Math.ceil(fOooOOO));
        int iMax2 = Math.max(iOooOo0o, (int) Math.ceil(fOooOOO * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void OooOo(@InterfaceC0711Ka OooOO0O oooOO0O, boolean z) {
        if (OooOoO()) {
            return;
        }
        Animator animator = this.OooOOO0;
        if (animator != null) {
            animator.cancel();
        }
        if (!OooooOO()) {
            this.OooOo0o.OooO0OO(z ? 8 : 4, z);
            if (oooOO0O != null) {
                oooOO0O.OooO0O0();
                return;
            }
            return;
        }
        C5146s7 c5146s7 = this.OooOOOO;
        AnimatorSet animatorSetOooO = c5146s7 != null ? OooO(c5146s7, 0.0f, 0.0f, 0.0f) : OooOO0(0.0f, 0.4f, 0.4f, OoooOO0, o000oOoO);
        animatorSetOooO.addListener(new C0054OooO00o(z, oooOO0O));
        ArrayList<Animator.AnimatorListener> arrayList = this.OooOo0;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetOooO.addListener(it.next());
            }
        }
        animatorSetOooO.start();
    }

    @InterfaceC0711Ka
    public final C0668Iq OooOo0() {
        return this.OooO00o;
    }

    public float OooOo00() {
        return this.OooOO0;
    }

    @InterfaceC0711Ka
    public final C5146s7 OooOo0O() {
        return this.OooOOO;
    }

    public int OooOo0o() {
        if (this.OooO0o) {
            return Math.max((this.OooOO0O - this.OooOo0o.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    public boolean OooOoO() {
        if (this.OooOo0o.getVisibility() == 0) {
            return this.OooOOoo == 1;
        }
        return this.OooOOoo != 2;
    }

    public void OooOoO0(ColorStateList colorStateList, @InterfaceC0711Ka PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        C1851j5 c1851j5OooOO0o = OooOO0o();
        this.OooO0O0 = c1851j5OooOO0o;
        c1851j5OooOO0o.setTintList(colorStateList);
        if (mode != null) {
            this.OooO0O0.setTintMode(mode);
        }
        this.OooO0O0.o0ooOoO(-12303292);
        this.OooO0O0.OoooOoo(this.OooOo0o.getContext());
        C5125rn c5125rn = new C5125rn(this.OooO0O0.getShapeAppearanceModel());
        c5125rn.setTintList(C5184sn.OooO0o0(colorStateList2));
        this.OooO0OO = c5125rn;
        this.OooO0o0 = new LayerDrawable(new Drawable[]{(Drawable) C1827ih.OooOO0o(this.OooO0O0), c5125rn});
    }

    public boolean OooOoOO() {
        if (this.OooOo0o.getVisibility() != 0) {
            return this.OooOOoo == 2;
        }
        return this.OooOOoo != 1;
    }

    public void OooOoo() {
        C1851j5 c1851j5 = this.OooO0O0;
        if (c1851j5 != null) {
            C1952k5.OooO0o(this.OooOo0o, c1851j5);
        }
        if (Oooo0oo()) {
            this.OooOo0o.getViewTreeObserver().addOnPreDrawListener(OooOOo());
        }
    }

    public void OooOoo0() {
        this.OooOO0o.OooO0OO();
    }

    public void OooOooO() {
    }

    public void OooOooo() {
        ViewTreeObserver viewTreeObserver = this.OooOo0o.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.OooOoo;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.OooOoo = null;
        }
    }

    public void Oooo(@InterfaceC0711Ka ColorStateList colorStateList) {
        C1851j5 c1851j5 = this.OooO0O0;
        if (c1851j5 != null) {
            c1851j5.setTintList(colorStateList);
        }
        C2784o0Oo00oO c2784o0Oo00oO = this.OooO0Oo;
        if (c2784o0Oo00oO != null) {
            c2784o0Oo00oO.OooO0Oo(colorStateList);
        }
    }

    public void Oooo0() {
        float rotation = this.OooOo0o.getRotation();
        if (this.OooOOOo != rotation) {
            this.OooOOOo = rotation;
            Oooooo();
        }
    }

    public void Oooo000(int[] iArr) {
        this.OooOO0o.OooO0Oo(iArr);
    }

    public void Oooo00O(float f, float f2, float f3) {
        OooOoo0();
        Ooooooo();
        o0OoOo0(f);
    }

    public void Oooo00o(@InterfaceC1485da Rect rect) {
        InterfaceC0635Hq interfaceC0635Hq;
        Drawable insetDrawable;
        C1827ih.OooOOO0(this.OooO0o0, "Didn't initialize content background");
        if (OooooO0()) {
            insetDrawable = new InsetDrawable(this.OooO0o0, rect.left, rect.top, rect.right, rect.bottom);
            interfaceC0635Hq = this.OooOo;
        } else {
            interfaceC0635Hq = this.OooOo;
            insetDrawable = this.OooO0o0;
        }
        interfaceC0635Hq.OooO0O0(insetDrawable);
    }

    public void Oooo0O0() {
        ArrayList<OooOO0> arrayList = this.OooOo0O;
        if (arrayList != null) {
            Iterator<OooOO0> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().OooO0O0();
            }
        }
    }

    public void Oooo0OO() {
        ArrayList<OooOO0> arrayList = this.OooOo0O;
        if (arrayList != null) {
            Iterator<OooOO0> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().OooO00o();
            }
        }
    }

    public void Oooo0o(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.OooOo00;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    public void Oooo0o0(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.OooOo0;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    public void Oooo0oO(@InterfaceC1485da OooOO0 oooOO0) {
        ArrayList<OooOO0> arrayList = this.OooOo0O;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(oooOO0);
    }

    public boolean Oooo0oo() {
        return true;
    }

    public final void OoooO(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.OooOOOO = c5146s7;
    }

    public final void OoooO0(float f) {
        if (this.OooO0oo != f) {
            this.OooO0oo = f;
            Oooo00O(f, this.OooO, this.OooOO0);
        }
    }

    public void OoooO00(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C1851j5 c1851j5 = this.OooO0O0;
        if (c1851j5 != null) {
            c1851j5.setTintMode(mode);
        }
    }

    public void OoooO0O(boolean z) {
        this.OooO0o = z;
    }

    public final void OoooOO0(float f) {
        if (this.OooO != f) {
            this.OooO = f;
            Oooo00O(this.OooO0oo, f, this.OooOO0);
        }
    }

    public final void OoooOOO(int i) {
        if (this.OooOOo != i) {
            this.OooOOo = i;
            OoooooO();
        }
    }

    public void OoooOOo(int i) {
        this.OooOO0O = i;
    }

    public final void OoooOo0(float f) {
        if (this.OooOO0 != f) {
            this.OooOO0 = f;
            Oooo00O(this.OooO0oo, this.OooO, f);
        }
    }

    public void OoooOoO(@InterfaceC0711Ka ColorStateList colorStateList) {
        Drawable drawable = this.OooO0OO;
        if (drawable != null) {
            C3603oOOOOoO.OooOOOO(drawable, C5184sn.OooO0o0(colorStateList));
        }
    }

    public void OoooOoo(boolean z) {
        this.OooO0oO = z;
        Ooooooo();
    }

    public final void Ooooo00(@InterfaceC1485da C0668Iq c0668Iq) {
        this.OooO00o = c0668Iq;
        C1851j5 c1851j5 = this.OooO0O0;
        if (c1851j5 != null) {
            c1851j5.setShapeAppearanceModel(c0668Iq);
        }
        Object obj = this.OooO0OO;
        if (obj instanceof InterfaceC1436cr) {
            ((InterfaceC1436cr) obj).setShapeAppearanceModel(c0668Iq);
        }
        C2784o0Oo00oO c2784o0Oo00oO = this.OooO0Oo;
        if (c2784o0Oo00oO != null) {
            c2784o0Oo00oO.OooO0oO(c0668Iq);
        }
    }

    public final void Ooooo0o(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.OooOOO = c5146s7;
    }

    public boolean OooooO0() {
        return true;
    }

    public final boolean OooooOO() {
        return C1864jG.o0000OO(this.OooOo0o) && !this.OooOo0o.isInEditMode();
    }

    public final boolean OooooOo() {
        return !this.OooO0o || this.OooOo0o.getSizeDimension() >= this.OooOO0O;
    }

    public void Oooooo() {
        C1851j5 c1851j5 = this.OooO0O0;
        if (c1851j5 != null) {
            c1851j5.o0OOO0o((int) this.OooOOOo);
        }
    }

    public void Oooooo0(@InterfaceC0711Ka OooOO0O oooOO0O, boolean z) {
        if (OooOoOO()) {
            return;
        }
        Animator animator = this.OooOOO0;
        if (animator != null) {
            animator.cancel();
        }
        boolean z2 = this.OooOOO == null;
        if (!OooooOO()) {
            this.OooOo0o.OooO0OO(0, z);
            this.OooOo0o.setAlpha(1.0f);
            this.OooOo0o.setScaleY(1.0f);
            this.OooOo0o.setScaleX(1.0f);
            o000oOoO(1.0f);
            if (oooOO0O != null) {
                oooOO0O.OooO00o();
                return;
            }
            return;
        }
        if (this.OooOo0o.getVisibility() != 0) {
            this.OooOo0o.setAlpha(0.0f);
            this.OooOo0o.setScaleY(z2 ? 0.4f : 0.0f);
            this.OooOo0o.setScaleX(z2 ? 0.4f : 0.0f);
            o000oOoO(z2 ? 0.4f : 0.0f);
        }
        C5146s7 c5146s7 = this.OooOOO;
        AnimatorSet animatorSetOooO = c5146s7 != null ? OooO(c5146s7, 1.0f, 1.0f, 1.0f) : OooOO0(1.0f, 1.0f, 1.0f, OoooO0O, OoooO);
        animatorSetOooO.addListener(new OooO0O0(z, oooOO0O));
        ArrayList<Animator.AnimatorListener> arrayList = this.OooOo00;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetOooO.addListener(it.next());
            }
        }
        animatorSetOooO.start();
    }

    public final void OoooooO() {
        o000oOoO(this.OooOOo0);
    }

    public final void Ooooooo() {
        Rect rect = this.OooOoO0;
        OooOOoo(rect);
        Oooo00o(rect);
        this.OooOo.OooO00o(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final void o000oOoO(float f) {
        this.OooOOo0 = f;
        Matrix matrix = this.OooOoo0;
        OooO0oo(f, matrix);
        this.OooOo0o.setImageMatrix(matrix);
    }

    public void o0OoOo0(float f) {
        C1851j5 c1851j5 = this.OooO0O0;
        if (c1851j5 != null) {
            c1851j5.o00Ooo(f);
        }
    }

    public final void ooOO(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new C0402OooO0o0());
    }
}
