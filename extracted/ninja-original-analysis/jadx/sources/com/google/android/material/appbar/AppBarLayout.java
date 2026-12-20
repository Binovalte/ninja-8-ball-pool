package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.AbstractC4430ooO0O0;
import com.ninja.engine.AbstractC4435ooO0O0O0;
import com.ninja.engine.B5;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1952k5;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3630oOOOoOOo;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5333v7;
import com.ninja.engine.C5360vb;
import com.ninja.engine.FH;
import com.ninja.engine.H1;
import com.ninja.engine.InterfaceC0567Fb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.InterfaceC5335v9;
import com.ninja.engine.PH;
import com.ninja.engine.Ry;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.OooO0O0 {
    public static final int OoooO = 2;
    public static final int OoooO0 = 0;
    public static final int OoooO0O = 1;
    public static final int OoooOO0 = 4;
    public static final int OoooOOO = C1293ak.OooOOO.o0ooo0o0;
    public static final int OoooOOo = -1;
    public static final int o000oOoO = 8;
    public int OooOOoo;
    public int OooOo;
    public int OooOo0;
    public int OooOo00;
    public int OooOo0O;
    public boolean OooOo0o;
    public List<OooO0O0> OooOoO;

    @InterfaceC0711Ka
    public C2109mJ OooOoO0;
    public boolean OooOoOO;
    public boolean OooOoo;
    public boolean OooOoo0;
    public boolean OooOooO;

    @InterfaceC4558ooOOOoO
    public int OooOooo;
    public final float Oooo;

    @InterfaceC0711Ka
    public ValueAnimator.AnimatorUpdateListener Oooo0;

    @InterfaceC0711Ka
    public WeakReference<View> Oooo000;
    public final boolean Oooo00O;

    @InterfaceC0711Ka
    public ValueAnimator Oooo00o;
    public final List<OooO0o> Oooo0O0;
    public final long Oooo0OO;
    public int[] Oooo0o;
    public final TimeInterpolator Oooo0o0;

    @InterfaceC0711Ka
    public Drawable Oooo0oO;

    @InterfaceC0711Ka
    public Integer Oooo0oo;
    public Behavior OoooO00;

    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC4430ooO0O0<T> {
        public static final int Oooo0O0 = 600;
        public int OooOooO;
        public int OooOooo;
        public OooO0OO Oooo0;
        public ValueAnimator Oooo000;
        public C0357OooO0Oo Oooo00O;

        @InterfaceC0711Ka
        public WeakReference<View> Oooo00o;

        public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ CoordinatorLayout OooO00o;
            public final /* synthetic */ AppBarLayout OooO0O0;

            public OooO00o(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.OooO00o = coordinatorLayout;
                this.OooO0O0 = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
                BaseBehavior.this.OooooOO(this.OooO00o, this.OooO0O0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        public class OooO0O0 extends C0918OoooOOo {
            public final /* synthetic */ AppBarLayout OooO0Oo;
            public final /* synthetic */ CoordinatorLayout OooO0o0;

            public OooO0O0(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.OooO0Oo = appBarLayout;
                this.OooO0o0 = coordinatorLayout;
            }

            @Override // com.ninja.engine.C0918OoooOOo
            public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
                View viewO0ooOO0;
                super.OooO0oO(view, c2247o0000OOO);
                c2247o0000OOO.o0000oOO(ScrollView.class.getName());
                if (this.OooO0Oo.getTotalScrollRange() == 0 || (viewO0ooOO0 = BaseBehavior.this.o0ooOO0(this.OooO0o0)) == null || !BaseBehavior.this.o00ooo(this.OooO0Oo)) {
                    return;
                }
                if (BaseBehavior.this.Ooooo00() != (-this.OooO0Oo.getTotalScrollRange())) {
                    c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.OooOOo);
                    c2247o0000OOO.oooo00o(true);
                }
                if (BaseBehavior.this.Ooooo00() != 0) {
                    if (viewO0ooOO0.canScrollVertically(-1) && (-this.OooO0Oo.getDownNestedPreScrollRange()) == 0) {
                        return;
                    }
                    c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.OooOOoo);
                    c2247o0000OOO.oooo00o(true);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.ninja.engine.C0918OoooOOo
            public boolean OooOO0(View view, int i, Bundle bundle) {
                if (i == 4096) {
                    this.OooO0Oo.setExpanded(false);
                    return true;
                }
                if (i != 8192) {
                    return super.OooOO0(view, i, bundle);
                }
                if (BaseBehavior.this.Ooooo00() != 0) {
                    View viewO0ooOO0 = BaseBehavior.this.o0ooOO0(this.OooO0o0);
                    if (!viewO0ooOO0.canScrollVertically(-1)) {
                        this.OooO0Oo.setExpanded(true);
                        return true;
                    }
                    int i2 = -this.OooO0Oo.getDownNestedPreScrollRange();
                    if (i2 != 0) {
                        BaseBehavior.this.OooOoO0(this.OooO0o0, this.OooO0Oo, viewO0ooOO0, 0, i2, new int[]{0, 0}, 1);
                        return true;
                    }
                }
                return false;
            }
        }

        public static abstract class OooO0OO<T extends AppBarLayout> {
            public abstract boolean OooO00o(@InterfaceC1485da T t);
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$OooO0Oo, reason: case insensitive filesystem */
        public static class C0357OooO0Oo extends AbstractC0874OooOOo {
            public static final Parcelable.Creator<C0357OooO0Oo> CREATOR = new OooO00o();
            public float OooOo;
            public boolean OooOo0;
            public boolean OooOo0O;
            public int OooOo0o;
            public boolean OooOoO0;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$OooO0Oo$OooO00o */
            public class OooO00o implements Parcelable.ClassLoaderCreator<C0357OooO0Oo> {
                @Override // android.os.Parcelable.Creator
                @InterfaceC0711Ka
                /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
                public C0357OooO0Oo createFromParcel(@InterfaceC1485da Parcel parcel) {
                    return new C0357OooO0Oo(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                @InterfaceC1485da
                /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
                public C0357OooO0Oo createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                    return new C0357OooO0Oo(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                @InterfaceC1485da
                /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
                public C0357OooO0Oo[] newArray(int i) {
                    return new C0357OooO0Oo[i];
                }
            }

            public C0357OooO0Oo(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.OooOo0 = parcel.readByte() != 0;
                this.OooOo0O = parcel.readByte() != 0;
                this.OooOo0o = parcel.readInt();
                this.OooOo = parcel.readFloat();
                this.OooOoO0 = parcel.readByte() != 0;
            }

            @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
            public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeByte(this.OooOo0 ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.OooOo0O ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.OooOo0o);
                parcel.writeFloat(this.OooOo);
                parcel.writeByte(this.OooOoO0 ? (byte) 1 : (byte) 0);
            }

            public C0357OooO0Oo(Parcelable parcelable) {
                super(parcelable);
            }
        }

        public BaseBehavior() {
        }

        public static boolean o00o0O(int i, int i2) {
            return (i & i2) == i2;
        }

        @InterfaceC0711Ka
        public static View o00oO0o(@InterfaceC1485da AppBarLayout appBarLayout, int i) {
            int iAbs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC4430ooO0O0
        public int Ooooo00() {
            return Oooo0oo() + this.OooOooO;
        }

        public final void Ooooooo(CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t) {
            if (C1864jG.o00000OO(coordinatorLayout)) {
                return;
            }
            C1864jG.o000OOO(coordinatorLayout, new OooO0O0(t, coordinatorLayout));
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: o00000, reason: merged with bridge method [inline-methods] */
        public boolean Oooo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, @InterfaceC1485da View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.OooOOoo() || o00Ooo(coordinatorLayout, t, view));
            if (z && (valueAnimator = this.Oooo000) != null) {
                valueAnimator.cancel();
            }
            this.Oooo00o = null;
            this.OooOooo = i2;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: o000000, reason: merged with bridge method [inline-methods] */
        public void OooOoo0(CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                iArr[1] = OooooO0(coordinatorLayout, t, i4, -t.getDownNestedScrollRange(), 0);
            }
            if (i4 == 0) {
                Ooooooo(coordinatorLayout, t);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: o000000O, reason: merged with bridge method [inline-methods] */
        public void Oooo000(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, Parcelable parcelable) {
            if (parcelable instanceof C0357OooO0Oo) {
                o00000O((C0357OooO0Oo) parcelable, true);
                super.Oooo000(coordinatorLayout, t, this.Oooo00O.OooO00o());
            } else {
                super.Oooo000(coordinatorLayout, t, parcelable);
                this.Oooo00O = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: o000000o, reason: merged with bridge method [inline-methods] */
        public Parcelable Oooo00O(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t) {
            Parcelable parcelableOooo00O = super.Oooo00O(coordinatorLayout, t);
            C0357OooO0Oo c0357OooO0OoO00000OO = o00000OO(parcelableOooo00O, t);
            return c0357OooO0OoO00000OO == null ? parcelableOooo00O : c0357OooO0OoO00000OO;
        }

        public void o00000O(@InterfaceC0711Ka C0357OooO0Oo c0357OooO0Oo, boolean z) {
            if (this.Oooo00O == null || z) {
                this.Oooo00O = c0357OooO0Oo;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: o00000O0, reason: merged with bridge method [inline-methods] */
        public void Oooo0OO(CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, View view, int i) {
            if (this.OooOooo == 0 || i == 1) {
                o00000oO(coordinatorLayout, t);
                if (t.OooOOoo()) {
                    t.Oooo0(t.Oooo0o0(view));
                }
            }
            this.Oooo00o = new WeakReference<>(view);
        }

        @InterfaceC0711Ka
        public C0357OooO0Oo o00000OO(@InterfaceC0711Ka Parcelable parcelable, @InterfaceC1485da T t) {
            int iOooo0oo = Oooo0oo();
            int childCount = t.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + iOooo0oo;
                if (childAt.getTop() + iOooo0oo <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbstractC0874OooOOo.OooOo00;
                    }
                    C0357OooO0Oo c0357OooO0Oo = new C0357OooO0Oo(parcelable);
                    boolean z = iOooo0oo == 0;
                    c0357OooO0Oo.OooOo0O = z;
                    c0357OooO0Oo.OooOo0 = !z && (-iOooo0oo) >= t.getTotalScrollRange();
                    c0357OooO0Oo.OooOo0o = i;
                    c0357OooO0Oo.OooOoO0 = bottom == C1864jG.Oooooo(childAt) + t.getTopInset();
                    c0357OooO0Oo.OooOo = bottom / childAt.getHeight();
                    return c0357OooO0Oo;
                }
            }
            return null;
        }

        public void o00000Oo(@InterfaceC0711Ka OooO0OO oooO0OO) {
            this.Oooo0 = oooO0OO;
        }

        @Override // com.ninja.engine.AbstractC4430ooO0O0
        /* JADX INFO: renamed from: o00000o0, reason: merged with bridge method [inline-methods] */
        public int OooooOo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, int i, int i2, int i3) {
            int iOoooo00 = Ooooo00();
            int i4 = 0;
            if (i2 == 0 || iOoooo00 < i2 || iOoooo00 > i3) {
                this.OooOooO = 0;
            } else {
                int iOooO0o0 = B5.OooO0o0(i, i2, i3);
                if (iOoooo00 != iOooO0o0) {
                    int iO0OOO0o = t.OooOOO0() ? o0OOO0o(t, iOooO0o0) : iOooO0o0;
                    boolean zOoooOO0 = OoooOO0(iO0OOO0o);
                    int i5 = iOoooo00 - iOooO0o0;
                    this.OooOooO = iOooO0o0 - iO0OOO0o;
                    if (zOoooOO0) {
                        while (i4 < t.getChildCount()) {
                            C0359OooO0o0 c0359OooO0o0 = (C0359OooO0o0) t.getChildAt(i4).getLayoutParams();
                            OooO0OO oooO0OOOooO0O0 = c0359OooO0o0.OooO0O0();
                            if (oooO0OOOooO0O0 != null && (c0359OooO0o0.OooO0OO() & 1) != 0) {
                                oooO0OOOooO0O0.OooO00o(t, t.getChildAt(i4), Oooo0oo());
                            }
                            i4++;
                        }
                    }
                    if (!zOoooOO0 && t.OooOOO0()) {
                        coordinatorLayout.OooOO0O(t);
                    }
                    t.OooOo(Oooo0oo());
                    o00000oo(coordinatorLayout, t, iOooO0o0, iOooO0o0 < iOoooo00 ? -1 : 1, false);
                    i4 = i5;
                }
            }
            Ooooooo(coordinatorLayout, t);
            return i4;
        }

        public final void o00000oO(CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t) {
            int topInset = t.getTopInset() + t.getPaddingTop();
            int iOoooo00 = Ooooo00() - topInset;
            int iO00oO0O = o00oO0O(t, iOoooo00);
            if (iO00oO0O >= 0) {
                View childAt = t.getChildAt(iO00oO0O);
                C0359OooO0o0 c0359OooO0o0 = (C0359OooO0o0) childAt.getLayoutParams();
                int iOooO0OO = c0359OooO0o0.OooO0OO();
                if ((iOooO0OO & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iOooooo = -childAt.getBottom();
                    if (iO00oO0O == 0 && C1864jG.OoooOOO(t) && C1864jG.OoooOOO(childAt)) {
                        topInset2 -= t.getTopInset();
                    }
                    if (o00o0O(iOooO0OO, 2)) {
                        iOooooo += C1864jG.Oooooo(childAt);
                    } else if (o00o0O(iOooO0OO, 5)) {
                        int iOooooo2 = C1864jG.Oooooo(childAt) + iOooooo;
                        if (iOoooo00 < iOooooo2) {
                            topInset2 = iOooooo2;
                        } else {
                            iOooooo = iOooooo2;
                        }
                    }
                    if (o00o0O(iOooO0OO, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) c0359OooO0o0).topMargin;
                        iOooooo -= ((LinearLayout.LayoutParams) c0359OooO0o0).bottomMargin;
                    }
                    o0OoOo0(coordinatorLayout, t, B5.OooO0o0(o00O0O(iOoooo00, iOooooo, topInset2) + topInset, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        public final void o00000oo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, int i, int i2, boolean z) {
            View viewO00oO0o = o00oO0o(t, i);
            boolean zOooo0o0 = false;
            if (viewO00oO0o != null) {
                int iOooO0OO = ((C0359OooO0o0) viewO00oO0o.getLayoutParams()).OooO0OO();
                if ((iOooO0OO & 1) != 0) {
                    int iOooooo = C1864jG.Oooooo(viewO00oO0o);
                    if (i2 <= 0 || (iOooO0OO & 12) == 0 ? !((iOooO0OO & 2) == 0 || (-i) < (viewO00oO0o.getBottom() - iOooooo) - t.getTopInset()) : (-i) >= (viewO00oO0o.getBottom() - iOooooo) - t.getTopInset()) {
                        zOooo0o0 = true;
                    }
                }
            }
            if (t.OooOOoo()) {
                zOooo0o0 = t.Oooo0o0(oo000o(coordinatorLayout));
            }
            boolean zOooo0 = t.Oooo0(zOooo0o0);
            if (z || (zOooo0 && o0000Ooo(coordinatorLayout, t))) {
                if (t.getBackground() != null) {
                    t.getBackground().jumpToCurrentState();
                }
                if (Build.VERSION.SDK_INT >= 23 && t.getForeground() != null) {
                    t.getForeground().jumpToCurrentState();
                }
                if (t.getStateListAnimator() != null) {
                    t.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        public final boolean o0000Ooo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t) {
            List<View> listOooOo = coordinatorLayout.OooOo(t);
            int size = listOooOo.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.OooO0OO oooO0OOOooO0o = ((CoordinatorLayout.C0223OooO0oO) listOooOo.get(i).getLayoutParams()).OooO0o();
                if (oooO0OOOooO0o instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) oooO0OOOooO0o).OoooOoO() != 0;
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public void OooOoO0(CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, View view, int i, int i2, int[] iArr, int i3) {
            int i4;
            int downNestedPreScrollRange;
            if (i2 != 0) {
                if (i2 < 0) {
                    int i5 = -t.getTotalScrollRange();
                    i4 = i5;
                    downNestedPreScrollRange = t.getDownNestedPreScrollRange() + i5;
                } else {
                    i4 = -t.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                if (i4 != downNestedPreScrollRange) {
                    iArr[1] = OooooO0(coordinatorLayout, t, i2, i4, downNestedPreScrollRange);
                }
            }
            if (t.OooOOoo()) {
                t.Oooo0(t.Oooo0o0(view));
            }
        }

        public final int o00O0O(int i, int i2, int i3) {
            return i < (i2 + i3) / 2 ? i2 : i3;
        }

        @Override // com.ninja.engine.AbstractC4430ooO0O0
        /* JADX INFO: renamed from: o00Oo0, reason: merged with bridge method [inline-methods] */
        public boolean OoooOOO(T t) {
            OooO0OO oooO0OO = this.Oooo0;
            if (oooO0OO != null) {
                return oooO0OO.OooO00o(t);
            }
            WeakReference<View> weakReference = this.Oooo00o;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        public final boolean o00Ooo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, @InterfaceC1485da View view) {
            return t.OooOOOO() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        public final int o00oO0O(@InterfaceC1485da T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C0359OooO0o0 c0359OooO0o0 = (C0359OooO0o0) childAt.getLayoutParams();
                if (o00o0O(c0359OooO0o0.OooO0OO(), 32)) {
                    top -= ((LinearLayout.LayoutParams) c0359OooO0o0).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c0359OooO0o0).bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        public final boolean o00ooo(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (((C0359OooO0o0) appBarLayout.getChildAt(i).getLayoutParams()).OooO00o != 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: o0O0O00, reason: merged with bridge method [inline-methods] */
        public boolean OooOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, int i, int i2, int i3, int i4) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0223OooO0oO) t.getLayoutParams())).height != -2) {
                return super.OooOo0(coordinatorLayout, t, i, i2, i3, i4);
            }
            coordinatorLayout.Oooo0oo(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        @Override // com.ninja.engine.AbstractC4430ooO0O0
        /* JADX INFO: renamed from: o0OO00O, reason: merged with bridge method [inline-methods] */
        public void Ooooo0o(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t) {
            o00000oO(coordinatorLayout, t);
            if (t.OooOOoo()) {
                t.Oooo0(t.Oooo0o0(oo000o(coordinatorLayout)));
            }
        }

        public final int o0OOO0o(@InterfaceC1485da T t, int i) {
            int iAbs = Math.abs(i);
            int childCount = t.getChildCount();
            int topInset = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                C0359OooO0o0 c0359OooO0o0 = (C0359OooO0o0) childAt.getLayoutParams();
                Interpolator interpolatorOooO0Oo = c0359OooO0o0.OooO0Oo();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorOooO0Oo == null) {
                        break;
                    }
                    int iOooO0OO = c0359OooO0o0.OooO0OO();
                    if ((iOooO0OO & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) c0359OooO0o0).topMargin + ((LinearLayout.LayoutParams) c0359OooO0o0).bottomMargin;
                        if ((iOooO0OO & 2) != 0) {
                            topInset -= C1864jG.Oooooo(childAt);
                        }
                    }
                    if (C1864jG.OoooOOO(childAt)) {
                        topInset -= t.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f = topInset;
                    return Integer.signum(i) * (childAt.getTop() + Math.round(f * interpolatorOooO0Oo.getInterpolation((iAbs - childAt.getTop()) / f)));
                }
            }
            return i;
        }

        @PH
        public boolean o0Oo0oo() {
            ValueAnimator valueAnimator = this.Oooo000;
            return valueAnimator != null && valueAnimator.isRunning();
        }

        public final void o0OoOo0(CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, int i, float f) {
            int iAbs = Math.abs(Ooooo00() - i);
            float fAbs = Math.abs(f);
            ooOO(coordinatorLayout, t, i, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t.getHeight()) + 1.0f) * 150.0f));
        }

        @InterfaceC0711Ka
        public final View o0ooOO0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (((CoordinatorLayout.C0223OooO0oO) childAt.getLayoutParams()).OooO0o() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC4430ooO0O0
        /* JADX INFO: renamed from: o0ooOOo, reason: merged with bridge method [inline-methods] */
        public int OoooOoO(@InterfaceC1485da T t) {
            return (-t.getDownNestedScrollRange()) + t.getTopInset();
        }

        @Override // com.ninja.engine.AbstractC4430ooO0O0
        /* JADX INFO: renamed from: o0ooOoO, reason: merged with bridge method [inline-methods] */
        public int OoooOoo(@InterfaceC1485da T t) {
            return t.getTotalScrollRange();
        }

        @InterfaceC0711Ka
        public final View oo000o(@InterfaceC1485da CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof InterfaceC5335v9) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0022  */
        @Override // com.ninja.engine.HG, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: oo0o0Oo, reason: merged with bridge method [inline-methods] */
        public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da T t, int i) {
            int i2;
            boolean zOooOo00 = super.OooOo00(coordinatorLayout, t, i);
            int pendingAction = t.getPendingAction();
            C0357OooO0Oo c0357OooO0Oo = this.Oooo00O;
            if (c0357OooO0Oo == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        i2 = -t.getUpNestedPreScrollRange();
                        if (z) {
                            o0OoOo0(coordinatorLayout, t, i2, 0.0f);
                        } else {
                            OooooOO(coordinatorLayout, t, i2);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z) {
                            o0OoOo0(coordinatorLayout, t, 0, 0.0f);
                        } else {
                            OooooOO(coordinatorLayout, t, 0);
                        }
                    }
                }
            } else if (c0357OooO0Oo.OooOo0) {
                i2 = -t.getTotalScrollRange();
                OooooOO(coordinatorLayout, t, i2);
            } else if (c0357OooO0Oo.OooOo0O) {
                OooooOO(coordinatorLayout, t, 0);
            } else {
                View childAt = t.getChildAt(c0357OooO0Oo.OooOo0o);
                OooooOO(coordinatorLayout, t, (-childAt.getBottom()) + (this.Oooo00O.OooOoO0 ? C1864jG.Oooooo(childAt) + t.getTopInset() : Math.round(childAt.getHeight() * this.Oooo00O.OooOo)));
            }
            t.OooOoo();
            this.Oooo00O = null;
            OoooOO0(B5.OooO0o0(Oooo0oo(), -t.getTotalScrollRange(), 0));
            o00000oo(coordinatorLayout, t, Oooo0oo(), 0, true);
            t.OooOo(Oooo0oo());
            Ooooooo(coordinatorLayout, t);
            return zOooOo00;
        }

        public final void ooOO(CoordinatorLayout coordinatorLayout, T t, int i, int i2) {
            int iOoooo00 = Ooooo00();
            if (iOoooo00 == i) {
                ValueAnimator valueAnimator = this.Oooo000;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.Oooo000.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.Oooo000;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.Oooo000 = valueAnimator3;
                valueAnimator3.setInterpolator(C2399o00O0oOo.OooO0o0);
                this.Oooo000.addUpdateListener(new OooO00o(coordinatorLayout, t));
            } else {
                valueAnimator2.cancel();
            }
            this.Oooo000.setDuration(Math.min(i2, 600));
            this.Oooo000.setIntValues(iOoooo00, i);
            this.Oooo000.start();
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {

        public static abstract class OooO00o extends BaseBehavior.OooO0OO<AppBarLayout> {
        }

        public Behavior() {
        }

        @Override // com.ninja.engine.AbstractC4430ooO0O0, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public /* bridge */ /* synthetic */ boolean OooOOoo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da MotionEvent motionEvent) {
            return super.OooOOoo(coordinatorLayout, view, motionEvent);
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ boolean Oooo() {
            return super.Oooo();
        }

        @Override // com.ninja.engine.AbstractC4430ooO0O0, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public /* bridge */ /* synthetic */ boolean Oooo0o0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da MotionEvent motionEvent) {
            return super.Oooo0o0(coordinatorLayout, view, motionEvent);
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ int Oooo0oO() {
            return super.Oooo0oO();
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ int Oooo0oo() {
            return super.Oooo0oo();
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ boolean OoooO(int i) {
            return super.OoooO(i);
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ boolean OoooO00() {
            return super.OoooO00();
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ void OoooO0O(boolean z) {
            super.OoooO0O(z);
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ boolean OoooOO0(int i) {
            return super.OoooOO0(i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o00000 */
        public /* bridge */ /* synthetic */ boolean Oooo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, @InterfaceC1485da View view, View view2, int i, int i2) {
            return super.Oooo0(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o000000 */
        public /* bridge */ /* synthetic */ void OooOoo0(CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            super.OooOoo0(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o000000O */
        public /* bridge */ /* synthetic */ void Oooo000(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, Parcelable parcelable) {
            super.Oooo000(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o000000o */
        public /* bridge */ /* synthetic */ Parcelable Oooo00O(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout) {
            return super.Oooo00O(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o00000O0 */
        public /* bridge */ /* synthetic */ void Oooo0OO(CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, View view, int i) {
            super.Oooo0OO(coordinatorLayout, appBarLayout, view, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void o00000Oo(@InterfaceC0711Ka BaseBehavior.OooO0OO oooO0OO) {
            super.o00000Oo(oooO0OO);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o000OOo */
        public /* bridge */ /* synthetic */ void OooOoO0(CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.OooOoO0(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ void o000oOoO(boolean z) {
            super.o000oOoO(z);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o0O0O00 */
        public /* bridge */ /* synthetic */ boolean OooOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.OooOo0(coordinatorLayout, appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: oo0o0Oo */
        public /* bridge */ /* synthetic */ boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, int i) {
            return super.OooOo00(coordinatorLayout, appBarLayout, i);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public class OooO00o implements InterfaceC0567Fb {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
            return AppBarLayout.this.OooOoO0(c2109mJ);
        }
    }

    public interface OooO0O0<T extends AppBarLayout> {
        void OooO00o(T t, int i);
    }

    public static abstract class OooO0OO {
        public abstract void OooO00o(@InterfaceC1485da AppBarLayout appBarLayout, @InterfaceC1485da View view, float f);
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$OooO0Oo, reason: case insensitive filesystem */
    public static class C0358OooO0Oo extends OooO0OO {
        public static final float OooO0OO = 0.3f;
        public final Rect OooO00o = new Rect();
        public final Rect OooO0O0 = new Rect();

        public static void OooO0O0(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OooO0OO
        public void OooO00o(@InterfaceC1485da AppBarLayout appBarLayout, @InterfaceC1485da View view, float f) {
            OooO0O0(this.OooO00o, appBarLayout, view);
            float fAbs = this.OooO00o.top - Math.abs(f);
            if (fAbs > 0.0f) {
                C1864jG.o000o000(view, null);
                view.setTranslationY(0.0f);
                view.setVisibility(0);
                return;
            }
            float fOooO0Oo = 1.0f - B5.OooO0Oo(Math.abs(fAbs / this.OooO00o.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.OooO00o.height() * 0.3f) * (1.0f - (fOooO0Oo * fOooO0Oo)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.OooO0O0);
            this.OooO0O0.offset(0, (int) (-fHeight));
            if (fHeight >= this.OooO0O0.height()) {
                view.setVisibility(4);
            } else {
                view.setVisibility(0);
            }
            C1864jG.o000o000(view, this.OooO0O0);
        }
    }

    public interface OooO0o {
        void OooO00o(@InterfaceC3525oOO0oO00 float f, @InterfaceC3158oO0000O int i);
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$OooO0o0, reason: case insensitive filesystem */
    public static class C0359OooO0o0 extends LinearLayout.LayoutParams {
        public static final int OooO = 16;
        public static final int OooO0Oo = 0;
        public static final int OooO0o = 2;
        public static final int OooO0o0 = 1;
        public static final int OooO0oO = 4;
        public static final int OooO0oo = 8;
        public static final int OooOO0 = 32;
        public static final int OooOO0O = 5;
        public static final int OooOO0o = 17;
        public static final int OooOOO = 0;
        public static final int OooOOO0 = 10;
        public static final int OooOOOO = 1;
        public int OooO00o;
        public OooO0OO OooO0O0;
        public Interpolator OooO0OO;

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$OooO0o0$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }

        /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$OooO0o0$OooO0O0 */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO0O0 {
        }

        public C0359OooO0o0(int i, int i2) {
            super(i, i2);
            this.OooO00o = 1;
        }

        public void OooO(Interpolator interpolator) {
            this.OooO0OO = interpolator;
        }

        @InterfaceC0711Ka
        public final OooO0OO OooO00o(int i) {
            if (i != 1) {
                return null;
            }
            return new C0358OooO0Oo();
        }

        @InterfaceC0711Ka
        public OooO0OO OooO0O0() {
            return this.OooO0O0;
        }

        public int OooO0OO() {
            return this.OooO00o;
        }

        public Interpolator OooO0Oo() {
            return this.OooO0OO;
        }

        public void OooO0o(int i) {
            this.OooO0O0 = OooO00o(i);
        }

        public boolean OooO0o0() {
            int i = this.OooO00o;
            return (i & 1) == 1 && (i & 10) != 0;
        }

        public void OooO0oO(@InterfaceC0711Ka OooO0OO oooO0OO) {
            this.OooO0O0 = oooO0OO;
        }

        public void OooO0oo(int i) {
            this.OooO00o = i;
        }

        public C0359OooO0o0(int i, int i2, float f) {
            super(i, i2, f);
            this.OooO00o = 1;
        }

        public C0359OooO0o0(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO00o = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.o00000);
            this.OooO00o = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.o00000O, 0);
            OooO0o(typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.o00000O0, 0));
            if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.o00000OO)) {
                this.OooO0OO = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.o00000OO, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0359OooO0o0(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO00o = 1;
        }

        public C0359OooO0o0(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.OooO00o = 1;
        }

        @InterfaceC1300am(19)
        public C0359OooO0o0(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO00o = 1;
        }

        @InterfaceC1300am(19)
        public C0359OooO0o0(@InterfaceC1485da C0359OooO0o0 c0359OooO0o0) {
            super((LinearLayout.LayoutParams) c0359OooO0o0);
            this.OooO00o = 1;
            this.OooO00o = c0359OooO0o0.OooO00o;
            this.OooO0O0 = c0359OooO0o0.OooO0O0;
            this.OooO0OO = c0359OooO0o0.OooO0OO;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$OooO0oO, reason: case insensitive filesystem */
    public interface InterfaceC0360OooO0oO extends OooO0O0<AppBarLayout> {
        @Override // com.google.android.material.appbar.AppBarLayout.OooO0O0
        void OooO00o(AppBarLayout appBarLayout, int i);
    }

    public static class ScrollingViewBehavior extends AbstractC4435ooO0O0O0 {
        public ScrollingViewBehavior() {
        }

        public static int Oooooo0(@InterfaceC1485da AppBarLayout appBarLayout) {
            CoordinatorLayout.OooO0OO oooO0OOOooO0o = ((CoordinatorLayout.C0223OooO0oO) appBarLayout.getLayoutParams()).OooO0o();
            if (oooO0OOOooO0o instanceof BaseBehavior) {
                return ((BaseBehavior) oooO0OOOooO0o).Ooooo00();
            }
            return 0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public boolean OooOOO0(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public boolean OooOOOo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da View view2) {
            Oooooo(view, view2);
            OoooooO(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public void OooOOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da View view2) {
            if (view2 instanceof AppBarLayout) {
                C1864jG.o000OOO(coordinatorLayout, null);
            }
        }

        @Override // com.ninja.engine.AbstractC4435ooO0O0O0, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public /* bridge */ /* synthetic */ boolean OooOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, int i, int i2, int i3, int i4) {
            return super.OooOo0(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // com.ninja.engine.HG, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public /* bridge */ /* synthetic */ boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, int i) {
            return super.OooOo00(coordinatorLayout, view, i);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public boolean OooOooo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da Rect rect, boolean z) {
            AppBarLayout appBarLayoutOoooOOO = OoooOOO(coordinatorLayout.OooOo0o(view));
            if (appBarLayoutOoooOOO != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.OooOo0O;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutOoooOOO.OooOooO(false, !z);
                    return true;
                }
            }
            return false;
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ boolean Oooo() {
            return super.Oooo();
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ int Oooo0oO() {
            return super.Oooo0oO();
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ int Oooo0oo() {
            return super.Oooo0oo();
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ boolean OoooO(int i) {
            return super.OoooO(i);
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ boolean OoooO00() {
            return super.OoooO00();
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ void OoooO0O(boolean z) {
            super.OoooO0O(z);
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ boolean OoooOO0(int i) {
            return super.OoooOO0(i);
        }

        @Override // com.ninja.engine.AbstractC4435ooO0O0O0
        public float OoooOo0(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iOooooo0 = Oooooo0(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iOooooo0 > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iOooooo0 / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.ninja.engine.AbstractC4435ooO0O0O0
        public int OoooOoo(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.OoooOoo(view);
        }

        @Override // com.ninja.engine.AbstractC4435ooO0O0O0
        @InterfaceC0711Ka
        /* JADX INFO: renamed from: OooooOo, reason: merged with bridge method [inline-methods] */
        public AppBarLayout OoooOOO(@InterfaceC1485da List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        public final void Oooooo(@InterfaceC1485da View view, @InterfaceC1485da View view2) {
            CoordinatorLayout.OooO0OO oooO0OOOooO0o = ((CoordinatorLayout.C0223OooO0oO) view2.getLayoutParams()).OooO0o();
            if (oooO0OOOooO0o instanceof BaseBehavior) {
                C1864jG.o0000oOO(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) oooO0OOOooO0o).OooOooO) + Ooooo00()) - OoooOOo(view2));
            }
        }

        public final void OoooooO(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.OooOOoo()) {
                    appBarLayout.Oooo0(appBarLayout.Oooo0o0(view));
                }
            }
        }

        @Override // com.ninja.engine.HG
        public /* bridge */ /* synthetic */ void o000oOoO(boolean z) {
            super.o000oOoO(z);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oOoOoO0o);
            OooooO0(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOoOoO, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC0711Ka
    public final View OooO(@InterfaceC0711Ka View view) {
        int i;
        if (this.Oooo000 == null && (i = this.OooOooo) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.OooOooo);
            }
            if (viewFindViewById != null) {
                this.Oooo000 = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.Oooo000;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void OooO0OO(@InterfaceC1485da OooO0o oooO0o) {
        this.Oooo0O0.add(oooO0o);
    }

    public void OooO0Oo(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        if (this.OooOoO == null) {
            this.OooOoO = new ArrayList();
        }
        if (oooO0O0 == null || this.OooOoO.contains(oooO0O0)) {
            return;
        }
        this.OooOoO.add(oooO0O0);
    }

    public void OooO0o() {
        this.Oooo0O0.clear();
    }

    public void OooO0o0(InterfaceC0360OooO0oO interfaceC0360OooO0oO) {
        OooO0Oo(interfaceC0360OooO0oO);
    }

    public final void OooO0oO() {
        WeakReference<View> weakReference = this.Oooo000;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.Oooo000 = null;
    }

    @InterfaceC0711Ka
    public final Integer OooO0oo() {
        int defaultColor;
        Drawable drawable = this.Oooo0oO;
        if (drawable instanceof C1851j5) {
            defaultColor = ((C1851j5) drawable).OooOooo();
        } else {
            ColorStateList colorStateListOooO0oO = C3630oOOOoOOo.OooO0oO(drawable);
            if (colorStateListOooO0oO == null) {
                return null;
            }
            defaultColor = colorStateListOooO0oO.getDefaultColor();
        }
        return Integer.valueOf(defaultColor);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
    public C0359OooO0o0 generateDefaultLayoutParams() {
        return new C0359OooO0o0(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public C0359OooO0o0 generateLayoutParams(AttributeSet attributeSet) {
        return new C0359OooO0o0(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: OooOO0o, reason: merged with bridge method [inline-methods] */
    public C0359OooO0o0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new C0359OooO0o0((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0359OooO0o0((ViewGroup.MarginLayoutParams) layoutParams) : new C0359OooO0o0(layoutParams);
    }

    public final boolean OooOOO() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0359OooO0o0) getChildAt(i).getLayoutParams()).OooO0o0()) {
                return true;
            }
        }
        return false;
    }

    public boolean OooOOO0() {
        return this.OooOo0o;
    }

    public boolean OooOOOO() {
        return getTotalScrollRange() != 0;
    }

    public final void OooOOOo(final C1851j5 c1851j5, @InterfaceC1485da final ColorStateList colorStateList, @InterfaceC1485da final ColorStateList colorStateList2) {
        final Integer numOooO0o = H1.OooO0o(getContext(), C1293ak.OooO0OO.o00OoOO);
        this.Oooo0 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.o00OO0oo
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.OooOo0O(colorStateList, colorStateList2, c1851j5, numOooO0o, valueAnimator);
            }
        };
        C1864jG.o000OoOo(this, c1851j5);
    }

    public final void OooOOo() {
        Behavior behavior = this.OoooO00;
        BaseBehavior.C0357OooO0Oo c0357OooO0OoO00000OO = (behavior == null || this.OooOo00 == -1 || this.OooOo != 0) ? null : behavior.o00000OO(AbstractC0874OooOOo.OooOo00, this);
        this.OooOo00 = -1;
        this.OooOo0 = -1;
        this.OooOo0O = -1;
        if (c0357OooO0OoO00000OO != null) {
            this.OoooO00.o00000O(c0357OooO0OoO00000OO, false);
        }
    }

    public final void OooOOo0(Context context, final C1851j5 c1851j5) {
        c1851j5.OoooOoo(context);
        this.Oooo0 = new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.oo0O
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.OooOo0o(c1851j5, valueAnimator);
            }
        };
        C1864jG.o000OoOo(this, c1851j5);
    }

    public boolean OooOOoo() {
        return this.OooOooO;
    }

    public void OooOo(int i) {
        this.OooOOoo = i;
        if (!willNotDraw()) {
            C1864jG.o000Oo0(this);
        }
        List<OooO0O0> list = this.OooOoO;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OooO0O0 oooO0O0 = this.OooOoO.get(i2);
                if (oooO0O0 != null) {
                    oooO0O0.OooO00o(this, i);
                }
            }
        }
    }

    public boolean OooOo0() {
        return this.OooOoo;
    }

    public final boolean OooOo00() {
        return getBackground() instanceof C1851j5;
    }

    public final /* synthetic */ void OooOo0O(ColorStateList colorStateList, ColorStateList colorStateList2, C1851j5 c1851j5, Integer num, ValueAnimator valueAnimator) {
        Integer num2;
        int iOooOo00 = H1.OooOo00(colorStateList.getDefaultColor(), colorStateList2.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        c1851j5.o00o0O(ColorStateList.valueOf(iOooOo00));
        if (this.Oooo0oO != null && (num2 = this.Oooo0oo) != null && num2.equals(num)) {
            C3603oOOOOoO.OooOOO(this.Oooo0oO, iOooOo00);
        }
        if (this.Oooo0O0.isEmpty()) {
            return;
        }
        for (OooO0o oooO0o : this.Oooo0O0) {
            if (c1851j5.OooOoO() != null) {
                oooO0o.OooO00o(0.0f, iOooOo00);
            }
        }
    }

    public final /* synthetic */ void OooOo0o(C1851j5 c1851j5, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c1851j5.o00Ooo(fFloatValue);
        Drawable drawable = this.Oooo0oO;
        if (drawable instanceof C1851j5) {
            ((C1851j5) drawable).o00Ooo(fFloatValue);
        }
        Iterator<OooO0o> it = this.Oooo0O0.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(fFloatValue, c1851j5.OooOooo());
        }
    }

    public boolean OooOoO(@InterfaceC1485da OooO0o oooO0o) {
        return this.Oooo0O0.remove(oooO0o);
    }

    public C2109mJ OooOoO0(C2109mJ c2109mJ) {
        C2109mJ c2109mJ2 = C1864jG.OoooOOO(this) ? c2109mJ : null;
        if (!C5360vb.OooO00o(this.OooOoO0, c2109mJ2)) {
            this.OooOoO0 = c2109mJ2;
            Oooo0oo();
            requestLayout();
        }
        return c2109mJ;
    }

    public void OooOoOO(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        List<OooO0O0> list = this.OooOoO;
        if (list == null || oooO0O0 == null) {
            return;
        }
        list.remove(oooO0O0);
    }

    public void OooOoo() {
        this.OooOo = 0;
    }

    public void OooOoo0(InterfaceC0360OooO0oO interfaceC0360OooO0oO) {
        OooOoOO(interfaceC0360OooO0oO);
    }

    public void OooOooO(boolean z, boolean z2) {
        OooOooo(z, z2, true);
    }

    public final void OooOooo(boolean z, boolean z2, boolean z3) {
        this.OooOo = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    public boolean Oooo0(boolean z) {
        return Oooo0O0(z, !this.OooOoOO);
    }

    public boolean Oooo000(boolean z) {
        this.OooOoOO = true;
        return Oooo00O(z);
    }

    public final boolean Oooo00O(boolean z) {
        if (this.OooOoo0 == z) {
            return false;
        }
        this.OooOoo0 = z;
        refreshDrawableState();
        return true;
    }

    public boolean Oooo00o(boolean z) {
        return Oooo0O0(z, true);
    }

    public boolean Oooo0O0(boolean z, boolean z2) {
        if (!z2 || this.OooOoo == z) {
            return false;
        }
        this.OooOoo = z;
        refreshDrawableState();
        if (!OooOo00()) {
            return true;
        }
        if (this.Oooo00O) {
            Oooo0oO(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
            return true;
        }
        if (!this.OooOooO) {
            return true;
        }
        Oooo0oO(z ? 0.0f : this.Oooo, z ? this.Oooo : 0.0f);
        return true;
    }

    public final boolean Oooo0OO() {
        return this.Oooo0oO != null && getTopInset() > 0;
    }

    public final boolean Oooo0o() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return (childAt.getVisibility() == 8 || C1864jG.OoooOOO(childAt)) ? false : true;
    }

    public boolean Oooo0o0(@InterfaceC0711Ka View view) {
        View viewOooO = OooO(view);
        if (viewOooO != null) {
            view = viewOooO;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    public final void Oooo0oO(float f, float f2) {
        ValueAnimator valueAnimator = this.Oooo00o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.Oooo00o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.Oooo0OO);
        this.Oooo00o.setInterpolator(this.Oooo0o0);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.Oooo0;
        if (animatorUpdateListener != null) {
            this.Oooo00o.addUpdateListener(animatorUpdateListener);
        }
        this.Oooo00o.start();
    }

    public final void Oooo0oo() {
        setWillNotDraw(!Oooo0OO());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0359OooO0o0;
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        super.draw(canvas);
        if (Oooo0OO()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.OooOOoo);
            this.Oooo0oO.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.Oooo0oO;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0O0
    @InterfaceC1485da
    public CoordinatorLayout.OooO0OO<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.OoooO00 = behavior;
        return behavior;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int iOooooo;
        int i = this.OooOo0;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                C0359OooO0o0 c0359OooO0o0 = (C0359OooO0o0) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = c0359OooO0o0.OooO00o;
                if ((i3 & 5) != 5) {
                    if (i2 > 0) {
                        break;
                    }
                } else {
                    int i4 = ((LinearLayout.LayoutParams) c0359OooO0o0).topMargin + ((LinearLayout.LayoutParams) c0359OooO0o0).bottomMargin;
                    if ((i3 & 8) != 0) {
                        iOooooo = C1864jG.Oooooo(childAt);
                    } else {
                        if ((i3 & 2) != 0) {
                            iOooooo = measuredHeight - C1864jG.Oooooo(childAt);
                        } else {
                            iMin = i4 + measuredHeight;
                        }
                        if (childCount == 0 && C1864jG.OoooOOO(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i2 += iMin;
                    }
                    iMin = i4 + iOooooo;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i2 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i2);
        this.OooOo0 = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i = this.OooOo0O;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int iOooooo = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                C0359OooO0o0 c0359OooO0o0 = (C0359OooO0o0) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) c0359OooO0o0).topMargin + ((LinearLayout.LayoutParams) c0359OooO0o0).bottomMargin;
                int i3 = c0359OooO0o0.OooO00o;
                if ((i3 & 1) == 0) {
                    break;
                }
                iOooooo += measuredHeight;
                if ((i3 & 2) != 0) {
                    iOooooo -= C1864jG.Oooooo(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iOooooo);
        this.OooOo0O = iMax;
        return iMax;
    }

    @InterfaceC4558ooOOOoO
    public int getLiftOnScrollTargetViewId() {
        return this.OooOooo;
    }

    @InterfaceC0711Ka
    public C1851j5 getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof C1851j5) {
            return (C1851j5) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iOooooo = C1864jG.Oooooo(this);
        if (iOooooo == 0) {
            int childCount = getChildCount();
            iOooooo = childCount >= 1 ? C1864jG.Oooooo(getChildAt(childCount - 1)) : 0;
            if (iOooooo == 0) {
                return getHeight() / 3;
            }
        }
        return (iOooooo * 2) + topInset;
    }

    public int getPendingAction() {
        return this.OooOo;
    }

    @InterfaceC0711Ka
    public Drawable getStatusBarForeground() {
        return this.Oooo0oO;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    @PH
    public final int getTopInset() {
        C2109mJ c2109mJ = this.OooOoO0;
        if (c2109mJ != null) {
            return c2109mJ.OooOOo();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.OooOo00;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int iOooooo = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                C0359OooO0o0 c0359OooO0o0 = (C0359OooO0o0) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = c0359OooO0o0.OooO00o;
                if ((i3 & 1) == 0) {
                    break;
                }
                iOooooo += measuredHeight + ((LinearLayout.LayoutParams) c0359OooO0o0).topMargin + ((LinearLayout.LayoutParams) c0359OooO0o0).bottomMargin;
                if (i2 == 0 && C1864jG.OoooOOO(childAt)) {
                    iOooooo -= getTopInset();
                }
                if ((i3 & 2) != 0) {
                    iOooooo -= C1864jG.Oooooo(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iOooooo);
        this.OooOo00 = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.Oooo0o == null) {
            this.Oooo0o = new int[4];
        }
        int[] iArr = this.Oooo0o;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.OooOoo0;
        int i2 = C1293ak.OooO0OO.oO0OOOOo;
        if (!z) {
            i2 = -i2;
        }
        iArr[0] = i2;
        iArr[1] = (z && this.OooOoo) ? C1293ak.OooO0OO.oO00o0OO : -C1293ak.OooO0OO.oO00o0OO;
        int i3 = C1293ak.OooO0OO.oO00o0;
        if (!z) {
            i3 = -i3;
        }
        iArr[2] = i3;
        iArr[3] = (z && this.OooOoo) ? C1293ak.OooO0OO.ooOOo0 : -C1293ak.OooO0OO.ooOOo0;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OooO0oO();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (C1864jG.OoooOOO(this) && Oooo0o()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C1864jG.o0000oOO(getChildAt(childCount), topInset);
            }
        }
        OooOOo();
        this.OooOo0o = false;
        int childCount2 = getChildCount();
        for (int i5 = 0; i5 < childCount2; i5++) {
            if (((C0359OooO0o0) getChildAt(i5).getLayoutParams()).OooO0Oo() != null) {
                this.OooOo0o = true;
                break;
            }
        }
        Drawable drawable = this.Oooo0oO;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.OooOoOO) {
            return;
        }
        if (!this.OooOooO && !OooOOO()) {
            z2 = false;
        }
        Oooo00O(z2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && C1864jG.OoooOOO(this) && Oooo0o()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = B5.OooO0o0(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i2));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        OooOOo();
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public void setElevation(float f) {
        super.setElevation(f);
        C1952k5.OooO0Oo(this, f);
    }

    public void setExpanded(boolean z) {
        OooOooO(z, C1864jG.o0000OO(this));
    }

    public void setLiftOnScroll(boolean z) {
        this.OooOooO = z;
    }

    public void setLiftOnScrollTargetView(@InterfaceC0711Ka View view) {
        this.OooOooo = -1;
        if (view == null) {
            OooO0oO();
        } else {
            this.Oooo000 = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(@InterfaceC4558ooOOOoO int i) {
        this.OooOooo = i;
        OooO0oO();
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.OooOoOO = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public void setStatusBarForeground(@InterfaceC0711Ka Drawable drawable) {
        Drawable drawable2 = this.Oooo0oO;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.Oooo0oO = drawable != null ? drawable.mutate() : null;
            this.Oooo0oo = OooO0oo();
            Drawable drawable3 = this.Oooo0oO;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.Oooo0oO.setState(getDrawableState());
                }
                C3603oOOOOoO.OooOOO0(this.Oooo0oO, C1864jG.Ooooo0o(this));
                this.Oooo0oO.setVisible(getVisibility() == 0, false);
                this.Oooo0oO.setCallback(this);
            }
            Oooo0oo();
            C1864jG.o000Oo0(this);
        }
    }

    public void setStatusBarForegroundColor(@InterfaceC3158oO0000O int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(@InterfaceC3612oOOOo00 int i) {
        setStatusBarForeground(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        FH.OooO0O0(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.Oooo0oO;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(@InterfaceC1485da Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.Oooo0oO;
    }

    public AppBarLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.OoooOo0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = OoooOOO;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOo00 = -1;
        this.OooOo0 = -1;
        this.OooOo0O = -1;
        this.OooOo = 0;
        this.Oooo0O0 = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        int i3 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            FH.OooO00o(this);
        }
        FH.OooO0OO(this, attributeSet, i, i2);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oo000o, i, i2, new int[0]);
        C1864jG.o000OoOo(this, typedArrayOooOO0O.getDrawable(C1293ak.OooOOOO.o00oO0o));
        ColorStateList colorStateListOooO00o = C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.o0Oo0oo);
        this.Oooo00O = colorStateListOooO00o != null;
        ColorStateList colorStateListOooO0oO = C3630oOOOoOOo.OooO0oO(getBackground());
        if (colorStateListOooO0oO != null) {
            C1851j5 c1851j5 = new C1851j5();
            c1851j5.o00o0O(colorStateListOooO0oO);
            if (colorStateListOooO00o != null) {
                OooOOOo(c1851j5, colorStateListOooO0oO, colorStateListOooO00o);
            } else {
                OooOOo0(context2, c1851j5);
            }
        }
        this.Oooo0OO = C5333v7.OooO0o(context2, C1293ak.OooO0OO.o0oo0000, getResources().getInteger(C1293ak.OooO.OooO0OO));
        this.Oooo0o0 = C5333v7.OooO0oO(context2, C1293ak.OooO0OO.o0oo0OOO, C2399o00O0oOo.OooO00o);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0ooOoO)) {
            OooOooo(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0ooOoO, false), false, false);
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0ooOOo)) {
            FH.OooO0O0(this, typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o0ooOOo, 0));
        }
        if (i3 >= 26) {
            if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0ooOO0)) {
                setKeyboardNavigationCluster(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0ooOO0, false));
            }
            if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o00oO0O)) {
                setTouchscreenBlocksFocus(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o00oO0O, false));
            }
        }
        this.Oooo = getResources().getDimension(C1293ak.OooO0o.o0000O00);
        this.OooOooO = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0OOO0o, false);
        this.OooOooo = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.o0OO00O, -1);
        setStatusBarForeground(typedArrayOooOO0O.getDrawable(C1293ak.OooOOOO.oo0o0Oo));
        typedArrayOooOO0O.recycle();
        C1864jG.o000oo0o(this, new OooO00o());
    }
}
