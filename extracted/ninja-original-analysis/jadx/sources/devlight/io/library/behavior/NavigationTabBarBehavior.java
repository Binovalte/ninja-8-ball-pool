package devlight.io.library.behavior;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1956k9;
import com.ninja.engine.C2631o0O0OO0o;
import com.ninja.engine.SG;
import com.ninja.engine.WG;
import com.ninja.engine.ZF;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationTabBarBehavior extends ZF<C1956k9> {
    public static final int Oooo0 = 300;
    public static final Interpolator Oooo00o = new C2631o0O0OO0o();
    public ObjectAnimator OooOo;
    public SG OooOo0o;
    public FloatingActionButton OooOoO;
    public Snackbar.SnackbarLayout OooOoO0;
    public boolean OooOooo;
    public boolean Oooo000;
    public boolean Oooo00O;
    public int OooOoOO = -1;
    public float OooOoo0 = 0.0f;
    public float OooOoo = 0.0f;
    public float OooOooO = 0.0f;

    public class OooO00o implements WG {
        public final /* synthetic */ C1956k9 OooO00o;

        public OooO00o(C1956k9 c1956k9) {
            this.OooO00o = c1956k9;
        }

        @Override // com.ninja.engine.WG
        public void OooO00o(View view) {
            if (NavigationTabBarBehavior.this.OooOoO0 != null && (NavigationTabBarBehavior.this.OooOoO0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                NavigationTabBarBehavior.this.OooOoo0 = this.OooO00o.getBarHeight() - view.getTranslationY();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) NavigationTabBarBehavior.this.OooOoO0.getLayoutParams();
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, (int) NavigationTabBarBehavior.this.OooOoo0);
                NavigationTabBarBehavior.this.OooOoO0.requestLayout();
            }
            if (NavigationTabBarBehavior.this.OooOoO == null || !(NavigationTabBarBehavior.this.OooOoO.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) NavigationTabBarBehavior.this.OooOoO.getLayoutParams();
            NavigationTabBarBehavior navigationTabBarBehavior = NavigationTabBarBehavior.this;
            navigationTabBarBehavior.OooOoo = navigationTabBarBehavior.OooOooO - view.getTranslationY();
            marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, (int) NavigationTabBarBehavior.this.OooOoo);
            NavigationTabBarBehavior.this.OooOoO.requestLayout();
        }
    }

    public class OooO0O0 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ C1956k9 OooO00o;

        public OooO0O0(C1956k9 c1956k9) {
            this.OooO00o = c1956k9;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (NavigationTabBarBehavior.this.OooOoO0 != null && (NavigationTabBarBehavior.this.OooOoO0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                NavigationTabBarBehavior.this.OooOoo0 = this.OooO00o.getBarHeight() - this.OooO00o.getTranslationY();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) NavigationTabBarBehavior.this.OooOoO0.getLayoutParams();
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, (int) NavigationTabBarBehavior.this.OooOoo0);
                NavigationTabBarBehavior.this.OooOoO0.requestLayout();
            }
            if (NavigationTabBarBehavior.this.OooOoO == null || !(NavigationTabBarBehavior.this.OooOoO.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            NavigationTabBarBehavior navigationTabBarBehavior = NavigationTabBarBehavior.this;
            navigationTabBarBehavior.OooOoo = navigationTabBarBehavior.OooOooO - this.OooO00o.getTranslationY();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) NavigationTabBarBehavior.this.OooOoO.getLayoutParams();
            marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, (int) NavigationTabBarBehavior.this.OooOoo);
            NavigationTabBarBehavior.this.OooOoO.requestLayout();
        }
    }

    public class OooO0OO implements View.OnLayoutChangeListener {
        public final /* synthetic */ C1956k9 OooO00o;

        public OooO0OO(C1956k9 c1956k9) {
            this.OooO00o = c1956k9;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (NavigationTabBarBehavior.this.OooOoO == null || !(NavigationTabBarBehavior.this.OooOoO.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            NavigationTabBarBehavior navigationTabBarBehavior = NavigationTabBarBehavior.this;
            navigationTabBarBehavior.OooOoo = navigationTabBarBehavior.OooOooO - this.OooO00o.getTranslationY();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) NavigationTabBarBehavior.this.OooOoO.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, (int) NavigationTabBarBehavior.this.OooOoo);
            NavigationTabBarBehavior.this.OooOoO.requestLayout();
        }
    }

    public NavigationTabBarBehavior(boolean z) {
        this.Oooo00O = z;
    }

    public static NavigationTabBarBehavior Ooooo0o(C1956k9 c1956k9) {
        ViewGroup.LayoutParams layoutParams = c1956k9.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.C0223OooO0oO)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.OooO0OO oooO0OOOooO0o = ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0o();
        if (oooO0OOOooO0o instanceof NavigationTabBarBehavior) {
            return (NavigationTabBarBehavior) oooO0OOOooO0o;
        }
        throw new IllegalArgumentException("The view is not associated with NavigationTabBarBehavior");
    }

    public static ObjectAnimator Oooooo0(View view, int i) {
        return ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, i);
    }

    @Override // com.ninja.engine.ZF
    public void Oooo() {
    }

    @Override // com.ninja.engine.ZF
    public /* bridge */ /* synthetic */ int Oooo0oO() {
        return super.Oooo0oO();
    }

    @Override // com.ninja.engine.ZF
    public /* bridge */ /* synthetic */ int Oooo0oo() {
        return super.Oooo0oo();
    }

    @Override // com.ninja.engine.ZF
    public void OoooO0() {
    }

    @Override // com.ninja.engine.ZF
    public boolean OoooO00() {
        return false;
    }

    public final void OoooOoO(C1956k9 c1956k9, int i, boolean z, boolean z2) {
        if (this.Oooo00O || z) {
            OoooOoo(c1956k9, z2);
            this.OooOo0o.OooOoo0(i).OooOoO0();
        }
    }

    public final void OoooOoo(C1956k9 c1956k9, boolean z) {
        SG sg = this.OooOo0o;
        if (sg != null) {
            sg.OooOOoo(z ? 300L : 0L);
            this.OooOo0o.OooO0Oo();
            return;
        }
        SG sgOooO0oO = C1864jG.OooO0oO(c1956k9);
        this.OooOo0o = sgOooO0oO;
        sgOooO0oO.OooOOoo(z ? 300L : 0L);
        this.OooOo0o.OooOo(new OooO00o(c1956k9));
        this.OooOo0o.OooOo00(Oooo00o);
    }

    public final void Ooooo00(C1956k9 c1956k9, int i, boolean z) {
        ObjectAnimator objectAnimator = this.OooOo;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOooooo0 = Oooooo0(c1956k9, i);
        this.OooOo = objectAnimatorOooooo0;
        objectAnimatorOooooo0.setDuration(z ? 300L : 0L);
        this.OooOo.setInterpolator(Oooo00o);
        this.OooOo.addUpdateListener(new OooO0O0(c1956k9));
    }

    public final void OooooO0(C1956k9 c1956k9, int i) {
        if (this.Oooo00O) {
            if (i == -1 && this.OooOooo) {
                this.OooOooo = false;
                OoooOoO(c1956k9, 0, false, true);
            } else {
                if (i != 1 || this.OooOooo) {
                    return;
                }
                this.OooOooo = true;
                OoooOoO(c1956k9, c1956k9.getHeight(), false, true);
            }
        }
    }

    public void OooooOO(C1956k9 c1956k9, int i, boolean z) {
        if (this.OooOooo) {
            return;
        }
        this.OooOooo = true;
        OoooOoO(c1956k9, i, true, z);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    /* JADX INFO: renamed from: OooooOo, reason: merged with bridge method [inline-methods] */
    public boolean OooOOO0(CoordinatorLayout coordinatorLayout, C1956k9 c1956k9, View view) {
        o00o0O(c1956k9, view);
        o00Ooo(view);
        return super.OooOOO0(coordinatorLayout, c1956k9, view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    /* JADX INFO: renamed from: Oooooo, reason: merged with bridge method [inline-methods] */
    public boolean OooOOOo(CoordinatorLayout coordinatorLayout, C1956k9 c1956k9, View view) {
        return super.OooOOOo(coordinatorLayout, c1956k9, view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    /* JADX INFO: renamed from: OoooooO, reason: merged with bridge method [inline-methods] */
    public void OooOOo0(CoordinatorLayout coordinatorLayout, C1956k9 c1956k9, View view) {
        super.OooOOo0(coordinatorLayout, c1956k9, view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    /* JADX INFO: renamed from: Ooooooo, reason: merged with bridge method [inline-methods] */
    public boolean OooOo00(CoordinatorLayout coordinatorLayout, C1956k9 c1956k9, int i) {
        return super.OooOo00(coordinatorLayout, c1956k9, i);
    }

    public void o00O0O(C1956k9 c1956k9, boolean z) {
        if (this.OooOooo) {
            this.OooOooo = false;
            OoooOoO(c1956k9, 0, true, z);
        }
    }

    public void o00Oo0(boolean z) {
        this.Oooo00O = z;
    }

    public final void o00Ooo(View view) {
        if (view == null || !(view instanceof FloatingActionButton)) {
            return;
        }
        this.OooOoO = (FloatingActionButton) view;
        if (this.Oooo000 || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.Oooo000 = true;
        this.OooOooO = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
    }

    public final void o00o0O(C1956k9 c1956k9, View view) {
        if (view == null || !(view instanceof Snackbar.SnackbarLayout)) {
            return;
        }
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) view;
        this.OooOoO0 = snackbarLayout;
        snackbarLayout.addOnLayoutChangeListener(new OooO0OO(c1956k9));
        if (this.OooOoOO == -1) {
            this.OooOoOO = view.getHeight();
        }
        int barHeight = (int) (c1956k9.getBarHeight() - c1956k9.getTranslationY());
        c1956k9.bringToFront();
        view.setStateListAnimator(null);
        view.setElevation(0.0f);
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, barHeight);
            view.requestLayout();
        }
    }

    @Override // com.ninja.engine.ZF, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    /* JADX INFO: renamed from: o0OoOo0, reason: merged with bridge method [inline-methods] */
    public void OooOoO(CoordinatorLayout coordinatorLayout, C1956k9 c1956k9, View view, int i, int i2, int i3, int i4) {
        int i5;
        super.OooOoO(coordinatorLayout, c1956k9, view, i, i2, i3, i4);
        if (i2 < 0) {
            i5 = -1;
        } else if (i2 <= 0) {
            return;
        } else {
            i5 = 1;
        }
        OooooO0(c1956k9, i5);
    }

    @Override // com.ninja.engine.ZF, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    /* JADX INFO: renamed from: ooOO, reason: merged with bridge method [inline-methods] */
    public boolean Oooo00o(CoordinatorLayout coordinatorLayout, C1956k9 c1956k9, View view, View view2, int i) {
        return i == 2 || super.Oooo00o(coordinatorLayout, c1956k9, view, view2, i);
    }
}
