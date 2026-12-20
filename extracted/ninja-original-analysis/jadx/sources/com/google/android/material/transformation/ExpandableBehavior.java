package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.C1864jG;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC3866oOoOOooo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.OooO0OO<View> {
    public static final int OooOo0 = 1;
    public static final int OooOo00 = 0;
    public static final int OooOo0O = 2;
    public int OooOOoo;

    public class OooO00o implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ View OooOOoo;
        public final /* synthetic */ InterfaceC3866oOoOOooo OooOo0;
        public final /* synthetic */ int OooOo00;

        public OooO00o(View view, int i, InterfaceC3866oOoOOooo interfaceC3866oOoOOooo) {
            this.OooOOoo = view;
            this.OooOo00 = i;
            this.OooOo0 = interfaceC3866oOoOOooo;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.OooOOoo.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.OooOOoo == this.OooOo00) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                InterfaceC3866oOoOOooo interfaceC3866oOoOOooo = this.OooOo0;
                expandableBehavior.OoooO0((View) interfaceC3866oOoOOooo, this.OooOOoo, interfaceC3866oOoOOooo.OooO0O0(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.OooOOoo = 0;
    }

    @InterfaceC0711Ka
    public static <T extends ExpandableBehavior> T OoooO00(@InterfaceC1485da View view, @InterfaceC1485da Class<T> cls) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.C0223OooO0oO)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.OooO0OO oooO0OOOooO0o = ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0o();
        if (oooO0OOOooO0o instanceof ExpandableBehavior) {
            return cls.cast(oooO0OOOooO0o);
        }
        throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public abstract boolean OooOOO0(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    @InterfaceC2877o0o000O0
    public boolean OooOOOo(CoordinatorLayout coordinatorLayout, View view, View view2) {
        InterfaceC3866oOoOOooo interfaceC3866oOoOOooo = (InterfaceC3866oOoOOooo) view2;
        if (!Oooo0oo(interfaceC3866oOoOOooo.OooO0O0())) {
            return false;
        }
        this.OooOOoo = interfaceC3866oOoOOooo.OooO0O0() ? 1 : 2;
        return OoooO0((View) interfaceC3866oOoOOooo, view, interfaceC3866oOoOOooo.OooO0O0(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    @InterfaceC2877o0o000O0
    public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, int i) {
        InterfaceC3866oOoOOooo interfaceC3866oOoOOoooOooo;
        if (C1864jG.o0000OO(view) || (interfaceC3866oOoOOoooOooo = Oooo(coordinatorLayout, view)) == null || !Oooo0oo(interfaceC3866oOoOOoooOooo.OooO0O0())) {
            return false;
        }
        int i2 = interfaceC3866oOoOOoooOooo.OooO0O0() ? 1 : 2;
        this.OooOOoo = i2;
        view.getViewTreeObserver().addOnPreDrawListener(new OooO00o(view, i2, interfaceC3866oOoOOoooOooo));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0711Ka
    public InterfaceC3866oOoOOooo Oooo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view) {
        List<View> listOooOo0o = coordinatorLayout.OooOo0o(view);
        int size = listOooOo0o.size();
        for (int i = 0; i < size; i++) {
            View view2 = listOooOo0o.get(i);
            if (OooOOO0(coordinatorLayout, view, view2)) {
                return (InterfaceC3866oOoOOooo) view2;
            }
        }
        return null;
    }

    public final boolean Oooo0oo(boolean z) {
        if (!z) {
            return this.OooOOoo == 1;
        }
        int i = this.OooOOoo;
        return i == 0 || i == 2;
    }

    public abstract boolean OoooO0(View view, View view2, boolean z, boolean z2);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = 0;
    }
}
