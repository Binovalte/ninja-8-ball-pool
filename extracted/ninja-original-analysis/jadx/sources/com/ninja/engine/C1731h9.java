package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.ninja.engine.h9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1731h9 extends AbstractC1386c9 {
    public static final int Oooo0 = 49;
    public static final int Oooo0O0 = 7;
    public static final int Oooo0OO = 49;
    public static final int Oooo0o0 = -1;
    public final int OooOooO;

    @InterfaceC0711Ka
    public View OooOooo;

    @InterfaceC0711Ka
    public Boolean Oooo000;

    @InterfaceC0711Ka
    public Boolean Oooo00O;

    @InterfaceC0711Ka
    public Boolean Oooo00o;

    /* JADX INFO: renamed from: com.ninja.engine.h9$OooO00o */
    public class OooO00o implements C5013qH.InterfaceC5014OooO0Oo {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C5013qH.InterfaceC5014OooO0Oo
        @InterfaceC1485da
        public C2109mJ OooO00o(View view, @InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da C5013qH.C5015OooO0o0 c5015OooO0o0) {
            C4659ooOoOoOO c4659ooOoOoOOOooO0o = c2109mJ.OooO0o(C2109mJ.OooOOO0.OooO());
            C1731h9 c1731h9 = C1731h9.this;
            if (c1731h9.OooOo0(c1731h9.Oooo000)) {
                c5015OooO0o0.OooO0O0 += c4659ooOoOoOOOooO0o.OooO0O0;
            }
            C1731h9 c1731h10 = C1731h9.this;
            if (c1731h10.OooOo0(c1731h10.Oooo00O)) {
                c5015OooO0o0.OooO0Oo += c4659ooOoOoOOOooO0o.OooO0Oo;
            }
            C1731h9 c1731h11 = C1731h9.this;
            if (c1731h11.OooOo0(c1731h11.Oooo00o)) {
                c5015OooO0o0.OooO00o += C5013qH.OooOOoo(view) ? c4659ooOoOoOOOooO0o.OooO0OO : c4659ooOoOoOOOooO0o.OooO00o;
            }
            c5015OooO0o0.OooO00o(view);
            return c2109mJ;
        }
    }

    public C1731h9(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private void OooOOOo() {
        C5013qH.OooO0oo(this, new OooO00o());
    }

    private C1663g9 getNavigationRailMenuView() {
        return (C1663g9) getMenuView();
    }

    public void OooOOO(@O00O00OO int i) {
        OooOOOO(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, false));
    }

    public void OooOOOO(@InterfaceC1485da View view) {
        OooOo00();
        this.OooOooo = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.OooOooO;
        addView(view, 0, layoutParams);
    }

    public final boolean OooOOo() {
        View view = this.OooOooo;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    @Override // com.ninja.engine.AbstractC1386c9
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooOOo0, reason: merged with bridge method [inline-methods] */
    public C1663g9 OooO0OO(@InterfaceC1485da Context context) {
        return new C1663g9(context);
    }

    public final int OooOOoo(int i) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    public final boolean OooOo0(Boolean bool) {
        return bool != null ? bool.booleanValue() : C1864jG.OoooOOO(this);
    }

    public void OooOo00() {
        View view = this.OooOooo;
        if (view != null) {
            removeView(view);
            this.OooOooo = null;
        }
    }

    @InterfaceC0711Ka
    public View getHeaderView() {
        return this.OooOooo;
    }

    public int getItemMinimumHeight() {
        return ((C1663g9) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.ninja.engine.AbstractC1386c9
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C1663g9 navigationRailMenuView = getNavigationRailMenuView();
        int i5 = 0;
        if (OooOOo()) {
            int bottom = this.OooOooo.getBottom() + this.OooOooO;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i5 = bottom - top;
            }
        } else if (navigationRailMenuView.OooOo0()) {
            i5 = this.OooOooO;
        }
        if (i5 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i5, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iOooOOoo = OooOOoo(i);
        super.onMeasure(iOooOOoo, i2);
        if (OooOOo()) {
            measureChild(getNavigationRailMenuView(), iOooOOoo, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.OooOooo.getMeasuredHeight()) - this.OooOooO, Integer.MIN_VALUE));
        }
    }

    public void setItemMinimumHeight(@InterfaceC5553yi int i) {
        ((C1663g9) getMenuView()).setItemMinimumHeight(i);
    }

    public void setMenuGravity(int i) {
        getNavigationRailMenuView().setMenuGravity(i);
    }

    public C1731h9(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0oo0ooo);
    }

    public C1731h9(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, C1293ak.OooOOO.oOo00O0O);
    }

    public C1731h9(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Oooo000 = null;
        this.Oooo00O = null;
        this.Oooo00o = null;
        this.OooOooO = getResources().getDimensionPixelSize(C1293ak.OooO0o.o0o0OOoo);
        Context context2 = getContext();
        Sz szOooOO0o = Ry.OooOO0o(context2, attributeSet, C1293ak.OooOOOO.oOOooO0, i, i2, new int[0]);
        int iOooOo0 = szOooOO0o.OooOo0(C1293ak.OooOOOO.oOOooO0O, 0);
        if (iOooOo0 != 0) {
            OooOOO(iOooOo0);
        }
        setMenuGravity(szOooOO0o.OooOOOO(C1293ak.OooOOOO.oOOooO, 49));
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOooO0o)) {
            setItemMinimumHeight(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOooO0o, -1));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOooOOo)) {
            this.Oooo000 = Boolean.valueOf(szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOooOOo, false));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOooOO)) {
            this.Oooo00O = Boolean.valueOf(szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOooOO, false));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOooOOO)) {
            this.Oooo00o = Boolean.valueOf(szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOooOOO, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(C1293ak.OooO0o.o0O0ooOO);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(C1293ak.OooO0o.o0O0oo);
        float fOooO0O0 = C2399o00O0oOo.OooO0O0(0.0f, 1.0f, 0.3f, 1.0f, C1795i5.OooO0o(context2) - 1.0f);
        float fOooO0OO = C2399o00O0oOo.OooO0OO(getItemPaddingTop(), dimensionPixelOffset, fOooO0O0);
        float fOooO0OO2 = C2399o00O0oOo.OooO0OO(getItemPaddingBottom(), dimensionPixelOffset2, fOooO0O0);
        setItemPaddingTop(Math.round(fOooO0OO));
        setItemPaddingBottom(Math.round(fOooO0OO2));
        szOooOO0o.Oooo0();
        OooOOOo();
    }
}
