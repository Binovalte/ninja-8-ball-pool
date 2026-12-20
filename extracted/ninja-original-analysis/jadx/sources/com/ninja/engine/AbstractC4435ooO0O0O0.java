package com.ninja.engine;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooO0O0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4435ooO0O0O0 extends HG<View> {
    public int OooOo;
    public final Rect OooOo0O;
    public final Rect OooOo0o;
    public int OooOoO0;

    public AbstractC4435ooO0O0O0() {
        this.OooOo0O = new Rect();
        this.OooOo0o = new Rect();
        this.OooOo = 0;
    }

    private static int Ooooo0o(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        View viewOoooOOO;
        C2109mJ lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (viewOoooOOO = OoooOOO(coordinatorLayout.OooOo0o(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (C1864jG.OoooOOO(viewOoooOOO) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.OooOOo() + lastWindowInsets.OooOOOO();
        }
        int iOoooOoo = size + OoooOoo(viewOoooOOO);
        int measuredHeight = viewOoooOOO.getMeasuredHeight();
        if (OooooOO()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iOoooOoo -= measuredHeight;
        }
        coordinatorLayout.Oooo0oo(view, i, i2, View.MeasureSpec.makeMeasureSpec(iOoooOoo, i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    @Override // com.ninja.engine.HG
    public void OoooO0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, int i) {
        int bottom;
        View viewOoooOOO = OoooOOO(coordinatorLayout.OooOo0o(view));
        if (viewOoooOOO != null) {
            CoordinatorLayout.C0223OooO0oO c0223OooO0oO = (CoordinatorLayout.C0223OooO0oO) view.getLayoutParams();
            Rect rect = this.OooOo0O;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO).leftMargin, viewOoooOOO.getBottom() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).rightMargin, ((coordinatorLayout.getHeight() + viewOoooOOO.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).bottomMargin);
            C2109mJ lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && C1864jG.OoooOOO(coordinatorLayout) && !C1864jG.OoooOOO(view)) {
                rect.left += lastWindowInsets.OooOOOo();
                rect.right -= lastWindowInsets.OooOOo0();
            }
            Rect rect2 = this.OooOo0o;
            C4373oo0oo0oo.OooO0O0(Ooooo0o(c0223OooO0oO.OooO0OO), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int iOoooOOo = OoooOOo(viewOoooOOO);
            view.layout(rect2.left, rect2.top - iOoooOOo, rect2.right, rect2.bottom - iOoooOOo);
            bottom = rect2.top - viewOoooOOO.getBottom();
        } else {
            super.OoooO0(coordinatorLayout, view, i);
            bottom = 0;
        }
        this.OooOo = bottom;
    }

    @InterfaceC0711Ka
    public abstract View OoooOOO(List<View> list);

    public final int OoooOOo(View view) {
        if (this.OooOoO0 == 0) {
            return 0;
        }
        float fOoooOo0 = OoooOo0(view);
        int i = this.OooOoO0;
        return B5.OooO0o0((int) (fOoooOo0 * i), 0, i);
    }

    public float OoooOo0(View view) {
        return 1.0f;
    }

    public final int OoooOoO() {
        return this.OooOoO0;
    }

    public int OoooOoo(@InterfaceC1485da View view) {
        return view.getMeasuredHeight();
    }

    public final int Ooooo00() {
        return this.OooOo;
    }

    public final void OooooO0(int i) {
        this.OooOoO0 = i;
    }

    public boolean OooooOO() {
        return false;
    }

    public AbstractC4435ooO0O0O0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo0O = new Rect();
        this.OooOo0o = new Rect();
        this.OooOo = 0;
    }
}
