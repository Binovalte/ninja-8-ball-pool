package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.ninja.engine.AbstractC2687o0OO0;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2407o00OO00o;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5146s7;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2405o00OO000;
import com.ninja.engine.PH;
import com.ninja.engine.Ry;
import com.ninja.engine.oOO0OO0O;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.OooO0O0 {
    public static final int o00O0O = 1;
    public static final int o00Oo0 = 2;
    public static final int o00Ooo = 0;
    public static final int o00o0O = 1;
    public static final int o00oO0O = 1;
    public static final int o00oO0o = 0;
    public static final int o00ooo = 2;
    public static final int o0ooOO0 = 2;
    public static final int oo000o = 3;
    public static final int ooOO = 0;
    public int OoooO;
    public final C2407o00OO00o OoooOO0;

    @InterfaceC1485da
    public final com.google.android.material.floatingactionbutton.OooO0O0 OoooOOO;
    public final com.google.android.material.floatingactionbutton.OooO0O0 OoooOOo;
    public final com.google.android.material.floatingactionbutton.OooO0O0 OoooOo0;
    public final int OoooOoO;
    public int OoooOoo;
    public int Ooooo00;

    @InterfaceC1485da
    public final CoordinatorLayout.OooO0OO<ExtendedFloatingActionButton> Ooooo0o;
    public boolean OooooO0;
    public boolean OooooOO;
    public boolean OooooOo;
    public int Oooooo;

    @InterfaceC1485da
    public ColorStateList Oooooo0;
    public int OoooooO;
    public final int Ooooooo;

    @InterfaceC1485da
    public final com.google.android.material.floatingactionbutton.OooO0O0 o000oOoO;
    public static final int o0OoOo0 = C1293ak.OooOOO.oO0o0000;
    public static final Property<View, Float> o0ooOOo = new OooO0o(Float.class, "width");
    public static final Property<View, Float> o0ooOoO = new C0396OooO0oO(Float.class, "height");
    public static final Property<View, Float> o0OOO0o = new C0397OooO0oo(Float.class, "paddingStart");
    public static final Property<View, Float> o0Oo0oo = new OooO(Float.class, "paddingEnd");

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.OooO0OO<T> {
        public static final boolean OooOo = false;
        public static final boolean OooOoO0 = true;
        public Rect OooOOoo;

        @InterfaceC0711Ka
        public AbstractC0398OooOO0o OooOo0;

        @InterfaceC0711Ka
        public AbstractC0398OooOO0o OooOo00;
        public boolean OooOo0O;
        public boolean OooOo0o;

        public ExtendedFloatingActionButtonBehavior() {
            this.OooOo0O = false;
            this.OooOo0o = true;
        }

        public static boolean OoooO0(@InterfaceC1485da View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0223OooO0oO) {
                return ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0o() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public void OooOOOO(@InterfaceC1485da CoordinatorLayout.C0223OooO0oO c0223OooO0oO) {
            if (c0223OooO0oO.OooO0oo == 0) {
                c0223OooO0oO.OooO0oo = 80;
            }
        }

        public boolean Oooo() {
            return this.OooOo0O;
        }

        public void Oooo0oO(@InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.OooOo0o;
            extendedFloatingActionButton.Oooo0o(z ? 3 : 0, z ? this.OooOo0 : this.OooOo00);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public boolean OooO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton, @InterfaceC1485da Rect rect) {
            return super.OooO(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: OoooO, reason: merged with bridge method [inline-methods] */
        public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton, int i) {
            List<View> listOooOo0o = coordinatorLayout.OooOo0o(extendedFloatingActionButton);
            int size = listOooOo0o.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = listOooOo0o.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (OoooO0(view) && Ooooo00(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (OoooOoo(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.Oooo0oO(extendedFloatingActionButton, i);
            return true;
        }

        public boolean OoooO00() {
            return this.OooOo0o;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: OoooO0O, reason: merged with bridge method [inline-methods] */
        public boolean OooOOOo(CoordinatorLayout coordinatorLayout, @InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                OoooOoo(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!OoooO0(view)) {
                return false;
            }
            Ooooo00(view, extendedFloatingActionButton);
            return false;
        }

        public void OoooOO0(boolean z) {
            this.OooOo0O = z;
        }

        @PH
        public void OoooOOO(@InterfaceC0711Ka AbstractC0398OooOO0o abstractC0398OooOO0o) {
            this.OooOo00 = abstractC0398OooOO0o;
        }

        @PH
        public void OoooOOo(@InterfaceC0711Ka AbstractC0398OooOO0o abstractC0398OooOO0o) {
            this.OooOo0 = abstractC0398OooOO0o;
        }

        public final boolean OoooOo0(@InterfaceC1485da View view, @InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.OooOo0O || this.OooOo0o) && ((CoordinatorLayout.C0223OooO0oO) extendedFloatingActionButton.getLayoutParams()).OooO0o0() == view.getId();
        }

        public void OoooOoO(@InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.OooOo0o;
            extendedFloatingActionButton.Oooo0o(z ? 2 : 1, z ? this.OooOo0 : this.OooOo00);
        }

        public final boolean OoooOoo(CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, @InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!OoooOo0(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.OooOOoo == null) {
                this.OooOOoo = new Rect();
            }
            Rect rect = this.OooOOoo;
            oOO0OO0O.OooO00o(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                OoooOoO(extendedFloatingActionButton);
                return true;
            }
            Oooo0oO(extendedFloatingActionButton);
            return true;
        }

        public final boolean Ooooo00(@InterfaceC1485da View view, @InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!OoooOo0(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0223OooO0oO) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                OoooOoO(extendedFloatingActionButton);
                return true;
            }
            Oooo0oO(extendedFloatingActionButton);
            return true;
        }

        public void o000oOoO(boolean z) {
            this.OooOo0o = z;
        }

        public ExtendedFloatingActionButtonBehavior(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oO00O0o0);
            this.OooOo0O = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oO00O0o, false);
            this.OooOo0o = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oOo00OO0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class OooO extends Property<View, Float> {
        public OooO(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(@InterfaceC1485da View view) {
            return Float.valueOf(C1864jG.o00O0O(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(@InterfaceC1485da View view, @InterfaceC1485da Float f) {
            C1864jG.o000ooO(view, C1864jG.o00Oo0(view), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
        }
    }

    public class OooO00o implements OooOOO {
        public OooO00o() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO00o() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0O0() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0OO() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public ViewGroup.LayoutParams OooO0Oo() {
            return new ViewGroup.LayoutParams(OooO0O0(), OooO00o());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0o0() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }
    }

    public class OooO0O0 implements OooOOO {
        public OooO0O0() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO00o() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0O0() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.OoooOoo + ExtendedFloatingActionButton.this.Ooooo00;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0OO() {
            return ExtendedFloatingActionButton.this.Ooooo00;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public ViewGroup.LayoutParams OooO0Oo() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0o0() {
            return ExtendedFloatingActionButton.this.OoooOoo;
        }
    }

    public class OooO0OO implements OooOOO {
        public final /* synthetic */ OooOOO OooO00o;

        public OooO0OO(OooOOO oooOOO) {
            this.OooO00o = oooOOO;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO00o() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (ExtendedFloatingActionButton.this.OoooooO != -1) {
                return (ExtendedFloatingActionButton.this.OoooooO == 0 || ExtendedFloatingActionButton.this.OoooooO == -2) ? this.OooO00o.OooO00o() : ExtendedFloatingActionButton.this.OoooooO;
            }
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.OooO00o.OooO00o();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.height != -2) {
                return (view.getHeight() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingTop() + view.getPaddingBottom());
            }
            return this.OooO00o.OooO00o();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0O0() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.OooO00o.OooO0O0();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.width != -2) {
                return (view.getWidth() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingLeft() + view.getPaddingRight());
            }
            return this.OooO00o.OooO0O0();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0OO() {
            return ExtendedFloatingActionButton.this.Ooooo00;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public ViewGroup.LayoutParams OooO0Oo() {
            return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.OoooooO == 0 ? -2 : ExtendedFloatingActionButton.this.OoooooO);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0o0() {
            return ExtendedFloatingActionButton.this.OoooOoo;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OooO0Oo, reason: case insensitive filesystem */
    public class C0394OooO0Oo implements OooOOO {
        public final /* synthetic */ OooOOO OooO00o;
        public final /* synthetic */ OooOOO OooO0O0;

        public C0394OooO0Oo(OooOOO oooOOO, OooOOO oooOOO2) {
            this.OooO00o = oooOOO;
            this.OooO0O0 = oooOOO2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO00o() {
            if (ExtendedFloatingActionButton.this.OoooooO == -1) {
                return this.OooO00o.OooO00o();
            }
            return (ExtendedFloatingActionButton.this.OoooooO == 0 || ExtendedFloatingActionButton.this.OoooooO == -2) ? this.OooO0O0.OooO00o() : ExtendedFloatingActionButton.this.OoooooO;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0O0() {
            if (ExtendedFloatingActionButton.this.Oooooo == -1) {
                return this.OooO00o.OooO0O0();
            }
            return (ExtendedFloatingActionButton.this.Oooooo == 0 || ExtendedFloatingActionButton.this.Oooooo == -2) ? this.OooO0O0.OooO0O0() : ExtendedFloatingActionButton.this.Oooooo;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0OO() {
            return ExtendedFloatingActionButton.this.Ooooo00;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public ViewGroup.LayoutParams OooO0Oo() {
            return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.Oooooo == 0 ? -2 : ExtendedFloatingActionButton.this.Oooooo, ExtendedFloatingActionButton.this.OoooooO != 0 ? ExtendedFloatingActionButton.this.OoooooO : -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.OooOOO
        public int OooO0o0() {
            return ExtendedFloatingActionButton.this.OoooOoo;
        }
    }

    public class OooO0o extends Property<View, Float> {
        public OooO0o(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(@InterfaceC1485da View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(@InterfaceC1485da View view, @InterfaceC1485da Float f) {
            view.getLayoutParams().width = f.intValue();
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OooO0o0, reason: case insensitive filesystem */
    public class C0395OooO0o0 extends AnimatorListenerAdapter {
        public boolean OooO00o;
        public final /* synthetic */ com.google.android.material.floatingactionbutton.OooO0O0 OooO0O0;
        public final /* synthetic */ AbstractC0398OooOO0o OooO0OO;

        public C0395OooO0o0(com.google.android.material.floatingactionbutton.OooO0O0 oooO0O0, AbstractC0398OooOO0o abstractC0398OooOO0o) {
            this.OooO0O0 = oooO0O0;
            this.OooO0OO = abstractC0398OooOO0o;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO00o = true;
            this.OooO0O0.OooO0O0();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO0O0.OooO00o();
            if (this.OooO00o) {
                return;
            }
            this.OooO0O0.OooOOO0(this.OooO0OO);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO0O0.onAnimationStart(animator);
            this.OooO00o = false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OooO0oO, reason: case insensitive filesystem */
    public class C0396OooO0oO extends Property<View, Float> {
        public C0396OooO0oO(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(@InterfaceC1485da View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(@InterfaceC1485da View view, @InterfaceC1485da Float f) {
            view.getLayoutParams().height = f.intValue();
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OooO0oo, reason: case insensitive filesystem */
    public class C0397OooO0oo extends Property<View, Float> {
        public C0397OooO0oo(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(@InterfaceC1485da View view) {
            return Float.valueOf(C1864jG.o00Oo0(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(@InterfaceC1485da View view, @InterfaceC1485da Float f) {
            C1864jG.o000ooO(view, f.intValue(), view.getPaddingTop(), C1864jG.o00O0O(view), view.getPaddingBottom());
        }
    }

    public class OooOO0 extends AbstractC2687o0OO0 {
        public final OooOOO OooO0oO;
        public final boolean OooO0oo;

        public OooOO0(C2407o00OO00o c2407o00OO00o, OooOOO oooOOO, boolean z) {
            super(ExtendedFloatingActionButton.this, c2407o00OO00o);
            this.OooO0oO = oooOOO;
            this.OooO0oo = z;
        }

        @Override // com.ninja.engine.AbstractC2687o0OO0, com.google.android.material.floatingactionbutton.OooO0O0
        public void OooO00o() {
            super.OooO00o();
            ExtendedFloatingActionButton.this.OooooOO = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.OooO0oO.OooO0Oo().width;
            layoutParams.height = this.OooO0oO.OooO0Oo().height;
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public int OooO0Oo() {
            return this.OooO0oo ? C1293ak.OooO0O0.OooOoOO : C1293ak.OooO0O0.OooOoO;
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public void OooO0o0() {
            ExtendedFloatingActionButton.this.OooooO0 = this.OooO0oo;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!this.OooO0oo) {
                ExtendedFloatingActionButton.this.Oooooo = layoutParams.width;
                ExtendedFloatingActionButton.this.OoooooO = layoutParams.height;
            }
            layoutParams.width = this.OooO0oO.OooO0Oo().width;
            layoutParams.height = this.OooO0oO.OooO0Oo().height;
            C1864jG.o000ooO(ExtendedFloatingActionButton.this, this.OooO0oO.OooO0o0(), ExtendedFloatingActionButton.this.getPaddingTop(), this.OooO0oO.OooO0OO(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public boolean OooO0oO() {
            return this.OooO0oo == ExtendedFloatingActionButton.this.OooooO0 || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.ninja.engine.AbstractC2687o0OO0, com.google.android.material.floatingactionbutton.OooO0O0
        @InterfaceC1485da
        public AnimatorSet OooOO0O() {
            C5146s7 c5146s7OooO0OO = OooO0OO();
            if (c5146s7OooO0OO.OooOO0("width")) {
                PropertyValuesHolder[] propertyValuesHolderArrOooO0oO = c5146s7OooO0OO.OooO0oO("width");
                propertyValuesHolderArrOooO0oO[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.OooO0oO.OooO0O0());
                c5146s7OooO0OO.OooOO0o("width", propertyValuesHolderArrOooO0oO);
            }
            if (c5146s7OooO0OO.OooOO0("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrOooO0oO2 = c5146s7OooO0OO.OooO0oO("height");
                propertyValuesHolderArrOooO0oO2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.OooO0oO.OooO00o());
                c5146s7OooO0OO.OooOO0o("height", propertyValuesHolderArrOooO0oO2);
            }
            if (c5146s7OooO0OO.OooOO0("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrOooO0oO3 = c5146s7OooO0OO.OooO0oO("paddingStart");
                propertyValuesHolderArrOooO0oO3[0].setFloatValues(C1864jG.o00Oo0(ExtendedFloatingActionButton.this), this.OooO0oO.OooO0o0());
                c5146s7OooO0OO.OooOO0o("paddingStart", propertyValuesHolderArrOooO0oO3);
            }
            if (c5146s7OooO0OO.OooOO0("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrOooO0oO4 = c5146s7OooO0OO.OooO0oO("paddingEnd");
                propertyValuesHolderArrOooO0oO4[0].setFloatValues(C1864jG.o00O0O(ExtendedFloatingActionButton.this), this.OooO0oO.OooO0OO());
                c5146s7OooO0OO.OooOO0o("paddingEnd", propertyValuesHolderArrOooO0oO4);
            }
            if (c5146s7OooO0OO.OooOO0("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrOooO0oO5 = c5146s7OooO0OO.OooO0oO("labelOpacity");
                boolean z = this.OooO0oo;
                propertyValuesHolderArrOooO0oO5[0].setFloatValues(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
                c5146s7OooO0OO.OooOO0o("labelOpacity", propertyValuesHolderArrOooO0oO5);
            }
            return super.OooOOOO(c5146s7OooO0OO);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public void OooOOO0(@InterfaceC0711Ka AbstractC0398OooOO0o abstractC0398OooOO0o) {
            if (abstractC0398OooOO0o == null) {
                return;
            }
            if (this.OooO0oo) {
                abstractC0398OooOO0o.OooO00o(ExtendedFloatingActionButton.this);
            } else {
                abstractC0398OooOO0o.OooO0Oo(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.ninja.engine.AbstractC2687o0OO0, com.google.android.material.floatingactionbutton.OooO0O0
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.OooooO0 = this.OooO0oo;
            ExtendedFloatingActionButton.this.OooooOO = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }
    }

    public class OooOO0O extends AbstractC2687o0OO0 {
        public boolean OooO0oO;

        public OooOO0O(C2407o00OO00o c2407o00OO00o) {
            super(ExtendedFloatingActionButton.this, c2407o00OO00o);
        }

        @Override // com.ninja.engine.AbstractC2687o0OO0, com.google.android.material.floatingactionbutton.OooO0O0
        public void OooO00o() {
            super.OooO00o();
            ExtendedFloatingActionButton.this.OoooO = 0;
            if (this.OooO0oO) {
                return;
            }
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.ninja.engine.AbstractC2687o0OO0, com.google.android.material.floatingactionbutton.OooO0O0
        public void OooO0O0() {
            super.OooO0O0();
            this.OooO0oO = true;
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public int OooO0Oo() {
            return C1293ak.OooO0O0.OooOoo0;
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public void OooO0o0() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public boolean OooO0oO() {
            return ExtendedFloatingActionButton.this.Oooo0OO();
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public void OooOOO0(@InterfaceC0711Ka AbstractC0398OooOO0o abstractC0398OooOO0o) {
            if (abstractC0398OooOO0o != null) {
                abstractC0398OooOO0o.OooO0O0(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.ninja.engine.AbstractC2687o0OO0, com.google.android.material.floatingactionbutton.OooO0O0
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.OooO0oO = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.OoooO = 1;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OooOO0o, reason: case insensitive filesystem */
    public static abstract class AbstractC0398OooOO0o {
        public void OooO00o(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void OooO0O0(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void OooO0OO(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void OooO0Oo(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }
    }

    public interface OooOOO {
        int OooO00o();

        int OooO0O0();

        int OooO0OO();

        ViewGroup.LayoutParams OooO0Oo();

        int OooO0o0();
    }

    public class OooOOO0 extends AbstractC2687o0OO0 {
        public OooOOO0(C2407o00OO00o c2407o00OO00o) {
            super(ExtendedFloatingActionButton.this, c2407o00OO00o);
        }

        @Override // com.ninja.engine.AbstractC2687o0OO0, com.google.android.material.floatingactionbutton.OooO0O0
        public void OooO00o() {
            super.OooO00o();
            ExtendedFloatingActionButton.this.OoooO = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public int OooO0Oo() {
            return C1293ak.OooO0O0.OooOoo;
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public void OooO0o0() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public boolean OooO0oO() {
            return ExtendedFloatingActionButton.this.Oooo0o0();
        }

        @Override // com.google.android.material.floatingactionbutton.OooO0O0
        public void OooOOO0(@InterfaceC0711Ka AbstractC0398OooOO0o abstractC0398OooOO0o) {
            if (abstractC0398OooOO0o != null) {
                abstractC0398OooOO0o.OooO0OO(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.ninja.engine.AbstractC2687o0OO0, com.google.android.material.floatingactionbutton.OooO0O0
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.OoooO = 2;
        }
    }

    public ExtendedFloatingActionButton(@InterfaceC1485da Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Oooo0OO() {
        if (getVisibility() == 0) {
            return this.OoooO == 1;
        }
        return this.OoooO != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Oooo0o0() {
        if (getVisibility() != 0) {
            return this.OoooO == 2;
        }
        return this.OoooO != 1;
    }

    public void OooOoOO(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.OoooOOO.OooO(animatorListener);
    }

    public void OooOoo(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.OoooOOo.OooO(animatorListener);
    }

    public void OooOoo0(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.OoooOo0.OooO(animatorListener);
    }

    public void OooOooO(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.o000oOoO.OooO(animatorListener);
    }

    public void OooOooo() {
        Oooo0o(3, null);
    }

    public void Oooo(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.OoooOOo.OooO0oo(animatorListener);
    }

    public void Oooo0(@InterfaceC1485da AbstractC0398OooOO0o abstractC0398OooOO0o) {
        Oooo0o(1, abstractC0398OooOO0o);
    }

    public void Oooo000(@InterfaceC1485da AbstractC0398OooOO0o abstractC0398OooOO0o) {
        Oooo0o(3, abstractC0398OooOO0o);
    }

    public final OooOOO Oooo00O(int i) {
        OooO0O0 oooO0O0 = new OooO0O0();
        OooO0OO oooO0OO = new OooO0OO(oooO0O0);
        C0394OooO0Oo c0394OooO0Oo = new C0394OooO0Oo(oooO0OO, oooO0O0);
        if (i != 1) {
            return i != 2 ? c0394OooO0Oo : oooO0OO;
        }
        return oooO0O0;
    }

    public void Oooo00o() {
        Oooo0o(1, null);
    }

    public final boolean Oooo0O0() {
        return this.OooooO0;
    }

    public final void Oooo0o(int i, @InterfaceC0711Ka AbstractC0398OooOO0o abstractC0398OooOO0o) {
        com.google.android.material.floatingactionbutton.OooO0O0 oooO0O0;
        int height;
        if (i == 0) {
            oooO0O0 = this.OoooOOo;
        } else if (i == 1) {
            oooO0O0 = this.OoooOo0;
        } else if (i == 2) {
            oooO0O0 = this.o000oOoO;
        } else {
            if (i != 3) {
                throw new IllegalStateException("Unknown strategy type: " + i);
            }
            oooO0O0 = this.OoooOOO;
        }
        if (oooO0O0.OooO0oO()) {
            return;
        }
        if (!OoooO0O()) {
            oooO0O0.OooO0o0();
            oooO0O0.OooOOO0(abstractC0398OooOO0o);
            return;
        }
        if (i == 2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                this.Oooooo = layoutParams.width;
                height = layoutParams.height;
            } else {
                this.Oooooo = getWidth();
                height = getHeight();
            }
            this.OoooooO = height;
        }
        measure(0, 0);
        AnimatorSet animatorSetOooOO0O = oooO0O0.OooOO0O();
        animatorSetOooOO0O.addListener(new C0395OooO0o0(oooO0O0, abstractC0398OooOO0o));
        Iterator<Animator.AnimatorListener> it = oooO0O0.OooOO0o().iterator();
        while (it.hasNext()) {
            animatorSetOooOO0O.addListener(it.next());
        }
        animatorSetOooOO0O.start();
    }

    public void Oooo0oO(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.OoooOOO.OooO0oo(animatorListener);
    }

    public void Oooo0oo(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.OoooOo0.OooO0oo(animatorListener);
    }

    public void OoooO() {
        Oooo0o(0, null);
    }

    public final void OoooO0() {
        this.Oooooo0 = getTextColors();
    }

    public void OoooO00(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.o000oOoO.OooO0oo(animatorListener);
    }

    public final boolean OoooO0O() {
        return (C1864jG.o0000OO(this) || (!Oooo0o0() && this.OooooOo)) && !isInEditMode();
    }

    public void OoooOO0(@InterfaceC1485da AbstractC0398OooOO0o abstractC0398OooOO0o) {
        Oooo0o(0, abstractC0398OooOO0o);
    }

    public void OoooOOO(@InterfaceC1485da AbstractC0398OooOO0o abstractC0398OooOO0o) {
        Oooo0o(2, abstractC0398OooOO0o);
    }

    public void OoooOOo(@InterfaceC1485da ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0O0
    @InterfaceC1485da
    public CoordinatorLayout.OooO0OO<ExtendedFloatingActionButton> getBehavior() {
        return this.Ooooo0o;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    @PH
    public int getCollapsedSize() {
        int i = this.OoooOoO;
        return i < 0 ? (Math.min(C1864jG.o00Oo0(this), C1864jG.o00O0O(this)) * 2) + getIconSize() : i;
    }

    @InterfaceC0711Ka
    public C5146s7 getExtendMotionSpec() {
        return this.OoooOOO.OooO0o();
    }

    @InterfaceC0711Ka
    public C5146s7 getHideMotionSpec() {
        return this.OoooOo0.OooO0o();
    }

    @InterfaceC0711Ka
    public C5146s7 getShowMotionSpec() {
        return this.OoooOOo.OooO0o();
    }

    @InterfaceC0711Ka
    public C5146s7 getShrinkMotionSpec() {
        return this.o000oOoO.OooO0o();
    }

    public void o000oOoO() {
        Oooo0o(2, null);
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.OooooO0 && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.OooooO0 = false;
            this.o000oOoO.OooO0o0();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.OooooOo = z;
    }

    public void setExtendMotionSpec(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.OoooOOO.OooOO0(c5146s7);
    }

    public void setExtendMotionSpecResource(@InterfaceC2405o00OO000 int i) {
        setExtendMotionSpec(C5146s7.OooO0Oo(getContext(), i));
    }

    public void setExtended(boolean z) {
        if (this.OooooO0 == z) {
            return;
        }
        com.google.android.material.floatingactionbutton.OooO0O0 oooO0O0 = z ? this.OoooOOO : this.o000oOoO;
        if (oooO0O0.OooO0oO()) {
            return;
        }
        oooO0O0.OooO0o0();
    }

    public void setHideMotionSpec(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.OoooOo0.OooOO0(c5146s7);
    }

    public void setHideMotionSpecResource(@InterfaceC2405o00OO000 int i) {
        setHideMotionSpec(C5146s7.OooO0Oo(getContext(), i));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (!this.OooooO0 || this.OooooOO) {
            return;
        }
        this.OoooOoo = C1864jG.o00Oo0(this);
        this.Ooooo00 = C1864jG.o00O0O(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        if (!this.OooooO0 || this.OooooOO) {
            return;
        }
        this.OoooOoo = i;
        this.Ooooo00 = i3;
    }

    public void setShowMotionSpec(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.OoooOOo.OooOO0(c5146s7);
    }

    public void setShowMotionSpecResource(@InterfaceC2405o00OO000 int i) {
        setShowMotionSpec(C5146s7.OooO0Oo(getContext(), i));
    }

    public void setShrinkMotionSpec(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.o000oOoO.OooOO0(c5146s7);
    }

    public void setShrinkMotionSpecResource(@InterfaceC2405o00OO000 int i) {
        setShrinkMotionSpec(C5146s7.OooO0Oo(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        OoooO0();
    }

    public ExtendedFloatingActionButton(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0O0Oo);
    }

    @Override // android.widget.TextView
    public void setTextColor(@InterfaceC1485da ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        OoooO0();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = o0OoOo0;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OoooO = 0;
        C2407o00OO00o c2407o00OO00o = new C2407o00OO00o();
        this.OoooOO0 = c2407o00OO00o;
        OooOOO0 oooOOO0 = new OooOOO0(c2407o00OO00o);
        this.OoooOOo = oooOOO0;
        OooOO0O oooOO0O = new OooOO0O(c2407o00OO00o);
        this.OoooOo0 = oooOO0O;
        this.OooooO0 = true;
        this.OooooOO = false;
        this.OooooOo = false;
        Context context2 = getContext();
        this.Ooooo0o = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oO000oOO, i, i2, new int[0]);
        C5146s7 c5146s7OooO0OO = C5146s7.OooO0OO(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oO0O0OoO);
        C5146s7 c5146s7OooO0OO2 = C5146s7.OooO0OO(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oO0Oo0Oo);
        C5146s7 c5146s7OooO0OO3 = C5146s7.OooO0OO(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oO000oo0);
        C5146s7 c5146s7OooO0OO4 = C5146s7.OooO0OO(context2, typedArrayOooOO0O, C1293ak.OooOOOO.ooOOooOo);
        this.OoooOoO = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oO0Ooo0o, -1);
        int i3 = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oO000oo, 1);
        this.Ooooooo = i3;
        this.OoooOoo = C1864jG.o00Oo0(this);
        this.Ooooo00 = C1864jG.o00O0O(this);
        C2407o00OO00o c2407o00OO00o2 = new C2407o00OO00o();
        OooOO0 oooOO0 = new OooOO0(c2407o00OO00o2, Oooo00O(i3), true);
        this.OoooOOO = oooOO0;
        OooOO0 oooOO1 = new OooOO0(c2407o00OO00o2, new OooO00o(), false);
        this.o000oOoO = oooOO1;
        oooOOO0.OooOO0(c5146s7OooO0OO);
        oooOO0O.OooOO0(c5146s7OooO0OO2);
        oooOO0.OooOO0(c5146s7OooO0OO3);
        oooOO1.OooOO0(c5146s7OooO0OO4);
        typedArrayOooOO0O.recycle();
        setShapeAppearanceModel(C0668Iq.OooO0oO(context2, attributeSet, i, i2, C0668Iq.OooOOO0).OooOOO0());
        OoooO0();
    }
}
