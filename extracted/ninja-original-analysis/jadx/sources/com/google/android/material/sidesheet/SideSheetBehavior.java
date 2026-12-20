package com.google.android.material.sidesheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.AbstractC1307at;
import com.ninja.engine.AbstractC5434wr;
import com.ninja.engine.B5;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2162n5;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C2667o0O0oOO0;
import com.ninja.engine.C3145oG;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C4979pn;
import com.ninja.engine.C5629zr;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2257o0000o;
import com.ninja.engine.InterfaceC4361oo0oo;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.InterfaceC5310ur;
import com.ninja.engine.O00ooo0O;
import com.ninja.engine.PH;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.OooO0OO<V> implements InterfaceC5310ur<AbstractC1307at> {
    public static final float OoooO = 0.5f;
    public static final int OoooO0O = 500;
    public static final float OoooOO0 = 0.1f;
    public static final int o000oOoO = -1;
    public AbstractC5434wr OooOOoo;
    public final SideSheetBehavior<V>.C0413OooO0Oo OooOo;

    @InterfaceC0711Ka
    public C1851j5 OooOo0;
    public float OooOo00;

    @InterfaceC0711Ka
    public ColorStateList OooOo0O;
    public C0668Iq OooOo0o;
    public boolean OooOoO;
    public float OooOoO0;
    public int OooOoOO;

    @InterfaceC0711Ka
    public C3145oG OooOoo;
    public int OooOoo0;
    public boolean OooOooO;
    public float OooOooo;

    @InterfaceC1485da
    public final Set<AbstractC1307at> Oooo;
    public int Oooo0;
    public int Oooo000;
    public int Oooo00O;
    public int Oooo00o;

    @InterfaceC0711Ka
    public WeakReference<V> Oooo0O0;

    @InterfaceC0711Ka
    public WeakReference<View> Oooo0OO;

    @InterfaceC0711Ka
    public VelocityTracker Oooo0o;

    @InterfaceC4558ooOOOoO
    public int Oooo0o0;

    @InterfaceC0711Ka
    public C2162n5 Oooo0oO;
    public int Oooo0oo;
    public final C3145oG.OooO0OO OoooO00;
    public static final int OoooO0 = C1293ak.OooOOO0.o000oOoo;
    public static final int OoooOOO = C1293ak.OooOOO.oO00oOo;

    public class OooO00o extends C3145oG.OooO0OO {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO00o(@InterfaceC1485da View view, int i, int i2) {
            return B5.OooO0o0(i, SideSheetBehavior.this.OooOOoo.OooO0oO(), SideSheetBehavior.this.OooOOoo.OooO0o());
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO0O0(@InterfaceC1485da View view, int i, int i2) {
            return view.getTop();
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO0Oo(@InterfaceC1485da View view) {
            return SideSheetBehavior.this.Oooo000 + SideSheetBehavior.this.o00oO0O();
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0(int i) {
            if (i == 1 && SideSheetBehavior.this.OooOoO) {
                SideSheetBehavior.this.o0000OO(1);
            }
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0O(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewO00Ooo = SideSheetBehavior.this.o00Ooo();
            if (viewO00Ooo != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewO00Ooo.getLayoutParams()) != null) {
                SideSheetBehavior.this.OooOOoo.OooOOOo(marginLayoutParams, view.getLeft(), view.getRight());
                viewO00Ooo.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.Oooooo0(view, i);
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0o(@InterfaceC1485da View view, float f, float f2) {
            int iOoooo0o = SideSheetBehavior.this.Ooooo0o(view, f, f2);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.o0000OoO(view, iOoooo0o, sideSheetBehavior.o0000Oo());
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public boolean OooOOO0(@InterfaceC1485da View view, int i) {
            return (SideSheetBehavior.this.OooOoOO == 1 || SideSheetBehavior.this.Oooo0O0 == null || SideSheetBehavior.this.Oooo0O0.get() != view) ? false : true;
        }
    }

    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.o0000OO(5);
            if (SideSheetBehavior.this.Oooo0O0 == null || SideSheetBehavior.this.Oooo0O0.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.Oooo0O0.get()).requestLayout();
        }
    }

    public static class OooO0OO extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooO0OO> CREATOR = new OooO00o();
        public final int OooOo0;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooO0OO> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC0711Ka
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO0OO createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new OooO0OO(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO0OO createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                return new OooO0OO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooO0OO[] newArray(int i) {
                return new OooO0OO[i];
            }
        }

        public OooO0OO(@InterfaceC1485da Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOo0);
        }

        public OooO0OO(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = parcel.readInt();
        }

        public OooO0OO(Parcelable parcelable, @InterfaceC1485da SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.OooOo0 = sideSheetBehavior.OooOoOO;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$OooO0Oo, reason: case insensitive filesystem */
    public class C0413OooO0Oo {
        public int OooO00o;
        public boolean OooO0O0;
        public final Runnable OooO0OO = new Runnable() { // from class: com.ninja.engine.Zs
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooO0OO();
            }
        };

        public C0413OooO0Oo() {
        }

        public void OooO0O0(int i) {
            if (SideSheetBehavior.this.Oooo0O0 == null || SideSheetBehavior.this.Oooo0O0.get() == null) {
                return;
            }
            this.OooO00o = i;
            if (this.OooO0O0) {
                return;
            }
            C1864jG.o000O00O((View) SideSheetBehavior.this.Oooo0O0.get(), this.OooO0OO);
            this.OooO0O0 = true;
        }

        public final /* synthetic */ void OooO0OO() {
            this.OooO0O0 = false;
            if (SideSheetBehavior.this.OooOoo != null && SideSheetBehavior.this.OooOoo.OooOOOO(true)) {
                OooO0O0(this.OooO00o);
            } else if (SideSheetBehavior.this.OooOoOO == 2) {
                SideSheetBehavior.this.o0000OO(this.OooO00o);
            }
        }
    }

    public SideSheetBehavior() {
        this.OooOo = new C0413OooO0Oo();
        this.OooOoO = true;
        this.OooOoOO = 5;
        this.OooOoo0 = 5;
        this.OooOooo = 0.1f;
        this.Oooo0o0 = -1;
        this.Oooo = new LinkedHashSet();
        this.OoooO00 = new OooO00o();
    }

    private InterfaceC2257o0000o OooooOO(final int i) {
        return new InterfaceC2257o0000o() { // from class: com.ninja.engine.Xs
            @Override // com.ninja.engine.InterfaceC2257o0000o
            public final boolean OooO00o(View view, InterfaceC2257o0000o.OooO00o oooO00o) {
                return this.OooO00o.o00000Oo(i, view, oooO00o);
            }
        };
    }

    private void OooooOo(@InterfaceC1485da Context context) {
        if (this.OooOo0o == null) {
            return;
        }
        C1851j5 c1851j5 = new C1851j5(this.OooOo0o);
        this.OooOo0 = c1851j5;
        c1851j5.OoooOoo(context);
        ColorStateList colorStateList = this.OooOo0O;
        if (colorStateList != null) {
            this.OooOo0.o00o0O(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.OooOo0.setTint(typedValue.data);
    }

    @InterfaceC1485da
    public static <V extends View> SideSheetBehavior<V> Ooooooo(@InterfaceC1485da V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.C0223OooO0oO)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.OooO0OO oooO0OOOooO0o = ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0o();
        if (oooO0OOOooO0o instanceof SideSheetBehavior) {
            return (SideSheetBehavior) oooO0OOOooO0o;
        }
        throw new IllegalArgumentException("The view is not associated with SideSheetBehavior");
    }

    private void o0000(V v, C2247o0000OOO.OooO00o oooO00o, int i) {
        C1864jG.o000O0o0(v, oooO00o, null, OooooOO(i));
    }

    private void o0000O(int i) {
        AbstractC5434wr abstractC5434wr = this.OooOOoo;
        if (abstractC5434wr == null || abstractC5434wr.OooOO0() != i) {
            if (i == 0) {
                this.OooOOoo = new C4979pn(this);
                if (this.OooOo0o == null || o000000()) {
                    return;
                }
                C0668Iq.OooO0O0 oooO0O0OooOo0O = this.OooOo0o.OooOo0O();
                oooO0O0OooOo0O.Oooo(0.0f).OooOoo(0.0f);
                o0000o0o(oooO0O0OooOo0O.OooOOO0());
                return;
            }
            if (i == 1) {
                this.OooOOoo = new O00ooo0O(this);
                if (this.OooOo0o == null || o000OOo()) {
                    return;
                }
                C0668Iq.OooO0O0 oooO0O0OooOo0O2 = this.OooOo0o.OooOo0O();
                oooO0O0OooOo0O2.Oooo0OO(0.0f).OooOo(0.0f);
                o0000o0o(oooO0O0OooOo0O2.OooOOO0());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i + ". Must be 0 or 1.");
        }
    }

    private boolean o0000OOO() {
        return this.OooOoo != null && (this.OooOoO || this.OooOoOO == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0000OoO(View view, int i, boolean z) {
        if (!o00000OO(view, i, z)) {
            o0000OO(i);
        } else {
            o0000OO(2);
            this.OooOo.OooO0O0(i);
        }
    }

    private void o0000o0() {
        V v;
        WeakReference<V> weakReference = this.Oooo0O0;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        C1864jG.o000O0Oo(v, 262144);
        C1864jG.o000O0Oo(v, 1048576);
        if (this.OooOoOO != 5) {
            o0000(v, C2247o0000OOO.OooO00o.OooOoO, 5);
        }
        if (this.OooOoOO != 3) {
            o0000(v, C2247o0000OOO.OooO00o.OooOo, 3);
        }
    }

    private void o0000oo(@InterfaceC1485da V v, Runnable runnable) {
        if (o00000O(v)) {
            v.post(runnable);
        } else {
            runnable.run();
        }
    }

    private int ooOO(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    @Override // com.ninja.engine.InterfaceC5310ur
    public void OooO00o(final int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference<V> weakReference = this.Oooo0O0;
        if (weakReference == null || weakReference.get() == null) {
            o0000OO(i);
        } else {
            o0000oo(this.Oooo0O0.get(), new Runnable() { // from class: com.ninja.engine.Ws
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.o0000Ooo(i);
                }
            });
        }
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0OO() {
        C2162n5 c2162n5 = this.Oooo0oO;
        if (c2162n5 == null) {
            return;
        }
        C2667o0O0oOO0 c2667o0O0oOO0OooO0OO = c2162n5.OooO0OO();
        if (c2667o0O0oOO0OooO0OO == null || Build.VERSION.SDK_INT < 34) {
            OooO00o(5);
        } else {
            this.Oooo0oO.OooO0oo(c2667o0O0oOO0OooO0OO, o00ooo(), new OooO0O0(), o00Oo0());
        }
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0o() {
        C2162n5 c2162n5 = this.Oooo0oO;
        if (c2162n5 == null) {
            return;
        }
        c2162n5.OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0o0(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        C2162n5 c2162n5 = this.Oooo0oO;
        if (c2162n5 == null) {
            return;
        }
        c2162n5.OooOO0o(c2667o0O0oOO0, o00ooo());
        o0000o0O();
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0oO(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        C2162n5 c2162n5 = this.Oooo0oO;
        if (c2162n5 == null) {
            return;
        }
        c2162n5.OooOO0(c2667o0O0oOO0);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOOOO(@InterfaceC1485da CoordinatorLayout.C0223OooO0oO c0223OooO0oO) {
        super.OooOOOO(c0223OooO0oO);
        this.Oooo0O0 = null;
        this.OooOoo = null;
        this.Oooo0oO = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOOo() {
        super.OooOOo();
        this.Oooo0O0 = null;
        this.OooOoo = null;
        this.Oooo0oO = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOOoo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
        C3145oG c3145oG;
        if (!o0000Oo0(v)) {
            this.OooOooO = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            o0000O00();
        }
        if (this.Oooo0o == null) {
            this.Oooo0o = VelocityTracker.obtain();
        }
        this.Oooo0o.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.Oooo0oo = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.OooOooO) {
            this.OooOooO = false;
            return false;
        }
        return (this.OooOooO || (c3145oG = this.OooOoo) == null || !c3145oG.OoooOOO(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        v.measure(ooOO(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, -1, marginLayoutParams.width), ooOO(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, -1, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i) {
        if (C1864jG.OoooOOO(coordinatorLayout) && !C1864jG.OoooOOO(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.Oooo0O0 == null) {
            this.Oooo0O0 = new WeakReference<>(v);
            this.Oooo0oO = new C2162n5(v);
            C1851j5 c1851j5 = this.OooOo0;
            if (c1851j5 != null) {
                C1864jG.o000OoOo(v, c1851j5);
                C1851j5 c1851j6 = this.OooOo0;
                float fOoooO = this.OooOoO0;
                if (fOoooO == -1.0f) {
                    fOoooO = C1864jG.OoooO(v);
                }
                c1851j6.o00Ooo(fOoooO);
            } else {
                ColorStateList colorStateList = this.OooOo0O;
                if (colorStateList != null) {
                    C1864jG.o000Ooo0(v, colorStateList);
                }
            }
            o0000o(v);
            o0000o0();
            if (C1864jG.OoooOOo(v) == 0) {
                C1864jG.o000o0O(v, 1);
            }
            Oooooo(v);
        }
        o0000OO0(v, i);
        if (this.OooOoo == null) {
            this.OooOoo = C3145oG.OooOOo0(coordinatorLayout, this.OoooO00);
        }
        int iOooO0oo = this.OooOOoo.OooO0oo(v);
        coordinatorLayout.Oooo0oO(v, i);
        this.Oooo00O = coordinatorLayout.getWidth();
        this.Oooo00o = this.OooOOoo.OooO(coordinatorLayout);
        this.Oooo000 = v.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        this.Oooo0 = marginLayoutParams != null ? this.OooOOoo.OooO00o(marginLayoutParams) : 0;
        C1864jG.o0000oO0(v, OoooOoo(iOooO0oo, v));
        o00000oO(coordinatorLayout);
        for (AbstractC1307at abstractC1307at : this.Oooo) {
            if (abstractC1307at instanceof AbstractC1307at) {
                abstractC1307at.OooO0OO(v);
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void Oooo000(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da Parcelable parcelable) {
        OooO0OO oooO0OO = (OooO0OO) parcelable;
        if (oooO0OO.OooO00o() != null) {
            super.Oooo000(coordinatorLayout, v, oooO0OO.OooO00o());
        }
        int i = oooO0OO.OooOo0;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.OooOoOO = i;
        this.OooOoo0 = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    @InterfaceC1485da
    public Parcelable Oooo00O(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v) {
        return new OooO0OO(super.Oooo00O(coordinatorLayout, v), (SideSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean Oooo0o0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.OooOoOO == 1 && actionMasked == 0) {
            return true;
        }
        if (o0000OOO()) {
            this.OooOoo.Oooo0o(motionEvent);
        }
        if (actionMasked == 0) {
            o0000O00();
        }
        if (this.Oooo0o == null) {
            this.Oooo0o = VelocityTracker.obtain();
        }
        this.Oooo0o.addMovement(motionEvent);
        if (o0000OOO() && actionMasked == 2 && !this.OooOooO && o00000(motionEvent)) {
            this.OooOoo.OooO0Oo(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.OooOooO;
    }

    @Override // com.ninja.engine.InterfaceC5310ur
    /* JADX INFO: renamed from: OoooOoO, reason: merged with bridge method [inline-methods] */
    public void OooO0O0(@InterfaceC1485da AbstractC1307at abstractC1307at) {
        this.Oooo.add(abstractC1307at);
    }

    public final int OoooOoo(int i, V v) {
        int i2 = this.OooOoOO;
        if (i2 == 1 || i2 == 2) {
            return i - this.OooOOoo.OooO0oo(v);
        }
        if (i2 == 3) {
            return 0;
        }
        if (i2 == 5) {
            return this.OooOOoo.OooO0o0();
        }
        throw new IllegalStateException("Unexpected value: " + this.OooOoOO);
    }

    public final float Ooooo00(float f, float f2) {
        return Math.abs(f - f2);
    }

    public final int Ooooo0o(@InterfaceC1485da View view, float f, float f2) {
        if (o00000O0(f)) {
            return 3;
        }
        if (o0000OOo(view, f)) {
            if (!this.OooOOoo.OooOOO0(f, f2) && !this.OooOOoo.OooOO0o(view)) {
                return 3;
            }
        } else if (f == 0.0f || !C5629zr.OooO00o(f, f2)) {
            int left = view.getLeft();
            if (Math.abs(left - o00o0O()) < Math.abs(left - this.OooOOoo.OooO0o0())) {
                return 3;
            }
        }
        return 5;
    }

    public final void OooooO0() {
        WeakReference<View> weakReference = this.Oooo0OO;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.Oooo0OO = null;
    }

    public final void Oooooo(View view) {
        if (C1864jG.Oooo0O0(view) == null) {
            C1864jG.o000Oo00(view, view.getResources().getString(OoooO0));
        }
    }

    public final void Oooooo0(@InterfaceC1485da View view, int i) {
        if (this.Oooo.isEmpty()) {
            return;
        }
        float fOooO0O0 = this.OooOOoo.OooO0O0(i);
        Iterator<AbstractC1307at> it = this.Oooo.iterator();
        while (it.hasNext()) {
            it.next().OooO0O0(view, fOooO0O0);
        }
    }

    public void OoooooO() {
        OooO00o(3);
    }

    @Override // com.ninja.engine.InterfaceC5310ur
    public int getState() {
        return this.OooOoOO;
    }

    public final boolean o00000(@InterfaceC1485da MotionEvent motionEvent) {
        return o0000OOO() && Ooooo00((float) this.Oooo0oo, motionEvent.getX()) > ((float) this.OooOoo.OooOooo());
    }

    public final boolean o000000() {
        CoordinatorLayout.C0223OooO0oO c0223OooO0oOOo0o0Oo = oo0o0Oo();
        return c0223OooO0oOOo0o0Oo != null && ((ViewGroup.MarginLayoutParams) c0223OooO0oOOo0o0Oo).rightMargin > 0;
    }

    public void o000000O() {
        OooO00o(5);
    }

    public boolean o000000o() {
        return this.OooOoO;
    }

    public final boolean o00000O(@InterfaceC1485da V v) {
        ViewParent parent = v.getParent();
        return parent != null && parent.isLayoutRequested() && C1864jG.o0000oo(v);
    }

    public final boolean o00000O0(float f) {
        return this.OooOOoo.OooOO0O(f);
    }

    public final boolean o00000OO(View view, int i, boolean z) {
        int iO0ooOOo = o0ooOOo(i);
        C3145oG c3145oGO0OO00O = o0OO00O();
        return c3145oGO0OO00O != null && (!z ? !c3145oGO0OO00O.OoooOOo(view, iO0ooOOo, view.getTop()) : !c3145oGO0OO00O.o000oOoO(iO0ooOOo, view.getTop()));
    }

    public final /* synthetic */ boolean o00000Oo(int i, View view, InterfaceC2257o0000o.OooO00o oooO00o) {
        OooO00o(i);
        return true;
    }

    public final /* synthetic */ void o00000o0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, View view, ValueAnimator valueAnimator) {
        this.OooOOoo.OooOOOO(marginLayoutParams, C2399o00O0oOo.OooO0OO(i, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    public final void o00000oO(@InterfaceC1485da CoordinatorLayout coordinatorLayout) {
        int i;
        View viewFindViewById;
        if (this.Oooo0OO != null || (i = this.Oooo0o0) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i)) == null) {
            return;
        }
        this.Oooo0OO = new WeakReference<>(viewFindViewById);
    }

    @Override // com.ninja.engine.InterfaceC5310ur
    /* JADX INFO: renamed from: o00000oo, reason: merged with bridge method [inline-methods] */
    public void OooO0Oo(@InterfaceC1485da AbstractC1307at abstractC1307at) {
        this.Oooo.remove(abstractC1307at);
    }

    public void o0000O0(@InterfaceC4558ooOOOoO int i) {
        this.Oooo0o0 = i;
        OooooO0();
        WeakReference<V> weakReference = this.Oooo0O0;
        if (weakReference != null) {
            V v = weakReference.get();
            if (i == -1 || !C1864jG.o0000OO(v)) {
                return;
            }
            v.requestLayout();
        }
    }

    public final void o0000O00() {
        VelocityTracker velocityTracker = this.Oooo0o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.Oooo0o = null;
        }
    }

    public void o0000O0O(boolean z) {
        this.OooOoO = z;
    }

    public void o0000OO(int i) {
        V v;
        if (this.OooOoOO == i) {
            return;
        }
        this.OooOoOO = i;
        if (i == 3 || i == 5) {
            this.OooOoo0 = i;
        }
        WeakReference<V> weakReference = this.Oooo0O0;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        o0000o(v);
        Iterator<AbstractC1307at> it = this.Oooo.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(v, i);
        }
        o0000o0();
    }

    public final void o0000OO0(@InterfaceC1485da V v, int i) {
        o0000O(C4373oo0oo0oo.OooO0Oo(((CoordinatorLayout.C0223OooO0oO) v.getLayoutParams()).OooO0OO, i) == 3 ? 1 : 0);
    }

    public boolean o0000OOo(@InterfaceC1485da View view, float f) {
        return this.OooOOoo.OooOOO(view, f);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean o0000Oo() {
        return true;
    }

    public final boolean o0000Oo0(@InterfaceC1485da V v) {
        return (v.isShown() || C1864jG.Oooo0O0(v) != null) && this.OooOoO;
    }

    public final /* synthetic */ void o0000Ooo(int i) {
        V v = this.Oooo0O0.get();
        if (v != null) {
            o0000OoO(v, i, false);
        }
    }

    public final void o0000o(@InterfaceC1485da View view) {
        int i = this.OooOoOO == 5 ? 4 : 0;
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public final void o0000o0O() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference<V> weakReference = this.Oooo0O0;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v = this.Oooo0O0.get();
        View viewO00Ooo = o00Ooo();
        if (viewO00Ooo == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewO00Ooo.getLayoutParams()) == null) {
            return;
        }
        this.OooOOoo.OooOOOO(marginLayoutParams, (int) ((this.Oooo000 * v.getScaleX()) + this.Oooo0));
        viewO00Ooo.requestLayout();
    }

    public final void o0000o0o(@InterfaceC1485da C0668Iq c0668Iq) {
        C1851j5 c1851j5 = this.OooOo0;
        if (c1851j5 != null) {
            c1851j5.setShapeAppearanceModel(c0668Iq);
        }
    }

    public void o0000oO(@InterfaceC0711Ka View view) {
        this.Oooo0o0 = -1;
        if (view == null) {
            OooooO0();
            return;
        }
        this.Oooo0OO = new WeakReference<>(view);
        WeakReference<V> weakReference = this.Oooo0O0;
        if (weakReference != null) {
            V v = weakReference.get();
            if (C1864jG.o0000OO(v)) {
                v.requestLayout();
            }
        }
    }

    public void o000OO(float f) {
        this.OooOooo = f;
    }

    public final boolean o000OOo() {
        CoordinatorLayout.C0223OooO0oO c0223OooO0oOOo0o0Oo = oo0o0Oo();
        return c0223OooO0oOOo0o0Oo != null && ((ViewGroup.MarginLayoutParams) c0223OooO0oOOo0o0Oo).leftMargin > 0;
    }

    public int o00O0O() {
        return this.Oooo000;
    }

    @InterfaceC0711Ka
    public final ValueAnimator.AnimatorUpdateListener o00Oo0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewO00Ooo = o00Ooo();
        if (viewO00Ooo == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewO00Ooo.getLayoutParams()) == null) {
            return null;
        }
        final int iOooO0OO = this.OooOOoo.OooO0OO(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.Ys
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.o00000o0(marginLayoutParams, iOooO0OO, viewO00Ooo, valueAnimator);
            }
        };
    }

    @InterfaceC0711Ka
    public View o00Ooo() {
        WeakReference<View> weakReference = this.Oooo0OO;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int o00o0O() {
        return this.OooOOoo.OooO0Oo();
    }

    public int o00oO0O() {
        return this.Oooo0;
    }

    public float o00oO0o() {
        return 0.5f;
    }

    @InterfaceC4361oo0oo
    public final int o00ooo() {
        AbstractC5434wr abstractC5434wr = this.OooOOoo;
        return (abstractC5434wr == null || abstractC5434wr.OooOO0() == 0) ? 5 : 3;
    }

    public float o0O0O00() {
        VelocityTracker velocityTracker = this.Oooo0o;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.OooOo00);
        return this.Oooo0o.getXVelocity();
    }

    @InterfaceC0711Ka
    public C3145oG o0OO00O() {
        return this.OooOoo;
    }

    public int o0OOO0o() {
        return this.Oooo00O;
    }

    public int o0Oo0oo() {
        return 500;
    }

    @PH
    @InterfaceC0711Ka
    public C2162n5 o0OoOo0() {
        return this.Oooo0oO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int o0ooOO0() {
        return this.OooOoo0;
    }

    public int o0ooOOo(int i) {
        if (i == 3) {
            return o00o0O();
        }
        if (i == 5) {
            return this.OooOOoo.OooO0o0();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i);
    }

    public int o0ooOoO() {
        return this.Oooo00o;
    }

    public float oo000o() {
        return this.OooOooo;
    }

    @InterfaceC0711Ka
    public final CoordinatorLayout.C0223OooO0oO oo0o0Oo() {
        V v;
        WeakReference<V> weakReference = this.Oooo0O0;
        if (weakReference == null || (v = weakReference.get()) == null || !(v.getLayoutParams() instanceof CoordinatorLayout.C0223OooO0oO)) {
            return null;
        }
        return (CoordinatorLayout.C0223OooO0oO) v.getLayoutParams();
    }

    public SideSheetBehavior(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo = new C0413OooO0Oo();
        this.OooOoO = true;
        this.OooOoOO = 5;
        this.OooOoo0 = 5;
        this.OooOooo = 0.1f;
        this.Oooo0o0 = -1;
        this.Oooo = new LinkedHashSet();
        this.OoooO00 = new OooO00o();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oOooOO00);
        if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.oOooOO)) {
            this.OooOo0O = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOooOO);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.oOooOOOo)) {
            this.OooOo0o = C0668Iq.OooO0o0(context, attributeSet, 0, OoooOOO).OooOOO0();
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.oOooOOO)) {
            o0000O0(typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOooOOO, -1));
        }
        OooooOo(context);
        this.OooOoO0 = typedArrayObtainStyledAttributes.getDimension(C1293ak.OooOOOO.oOooOO0o, -1.0f);
        o0000O0O(typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oOooOOO0, true));
        typedArrayObtainStyledAttributes.recycle();
        this.OooOo00 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
