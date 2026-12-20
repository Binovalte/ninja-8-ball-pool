package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2786o0Oo0O extends AbstractC1386c9 {
    public static final int OooOooO = 5;

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0O$OooO00o */
    public class OooO00o implements C5013qH.InterfaceC5014OooO0Oo {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C5013qH.InterfaceC5014OooO0Oo
        @InterfaceC1485da
        public C2109mJ OooO00o(View view, @InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da C5013qH.C5015OooO0o0 c5015OooO0o0) {
            c5015OooO0o0.OooO0Oo += c2109mJ.OooOOOO();
            boolean z = C1864jG.Ooooo0o(view) == 1;
            int iOooOOOo = c2109mJ.OooOOOo();
            int iOooOOo0 = c2109mJ.OooOOo0();
            c5015OooO0o0.OooO00o += z ? iOooOOo0 : iOooOOOo;
            int i = c5015OooO0o0.OooO0OO;
            if (!z) {
                iOooOOOo = iOooOOo0;
            }
            c5015OooO0o0.OooO0OO = i + iOooOOOo;
            c5015OooO0o0.OooO00o(view);
            return c2109mJ;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0O$OooO0O0 */
    @Deprecated
    public interface OooO0O0 extends AbstractC1386c9.OooO0OO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0O$OooO0OO */
    @Deprecated
    public interface OooO0OO extends AbstractC1386c9.InterfaceC1387OooO0Oo {
    }

    public C2786o0Oo0O(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // com.ninja.engine.AbstractC1386c9
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public AbstractC1261a9 OooO0OO(@InterfaceC1485da Context context) {
        return new C2789o0Oo0O0O(context);
    }

    public final void OooOO0(@InterfaceC1485da Context context) {
        View view = new View(context);
        view.setBackgroundColor(C3284oO0O0oO.OooO0oO(context, C1293ak.C1295OooO0o0.o000oOoO));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(C1293ak.OooO0o.o0000Oo0)));
        addView(view);
    }

    public final void OooOO0O() {
        C5013qH.OooO0oo(this, new OooO00o());
    }

    public boolean OooOO0o() {
        return ((C2789o0Oo0O0O) getMenuView()).OooOo0();
    }

    public final boolean OooOOO() {
        return false;
    }

    public final int OooOOO0(int i) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), 1073741824);
    }

    @Override // com.ninja.engine.AbstractC1386c9
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, OooOOO0(i2));
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        C2789o0Oo0O0O c2789o0Oo0O0O = (C2789o0Oo0O0O) getMenuView();
        if (c2789o0Oo0O0O.OooOo0() != z) {
            c2789o0Oo0O0O.setItemHorizontalTranslationEnabled(z);
            getPresenter().OooO0Oo(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        setOnItemReselectedListener(oooO0O0);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(@InterfaceC0711Ka OooO0OO oooO0OO) {
        setOnItemSelectedListener(oooO0OO);
    }

    public C2786o0Oo0O(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0000oOo);
    }

    public C2786o0Oo0O(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, C1293ak.OooOOO.o0ooo0o);
    }

    public C2786o0Oo0O(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Context context2 = getContext();
        Sz szOooOO0o = Ry.OooOO0o(context2, attributeSet, C1293ak.OooOOOO.o00o0ooo, i, i2, new int[0]);
        setItemHorizontalTranslationEnabled(szOooOO0o.OooO00o(C1293ak.OooOOOO.o00oO000, true));
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.o00o)) {
            setMinimumHeight(szOooOO0o.OooO0oO(C1293ak.OooOOOO.o00o, 0));
        }
        if (szOooOO0o.OooO00o(C1293ak.OooOOOO.o00oo000, true) && OooOOO()) {
            OooOO0(context2);
        }
        szOooOO0o.Oooo0();
        OooOO0O();
    }
}
