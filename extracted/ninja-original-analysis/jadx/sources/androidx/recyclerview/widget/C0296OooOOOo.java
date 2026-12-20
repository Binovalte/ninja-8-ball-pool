package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0296OooOOOo extends AbstractC0304OooOoO0 {
    public static final float OooO0oO = 1.0f;

    @InterfaceC0711Ka
    public OooOo00 OooO0o;

    @InterfaceC0711Ka
    public OooOo00 OooO0o0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    public int OooO(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, int i, int i2) {
        int iOooO0o;
        View viewOooO0oo;
        int iO0ooOoO;
        int i3;
        PointF pointFOooO0OO;
        int iOooOOOO;
        int iOooOOOO2;
        if (!(abstractC0317OooOOOo instanceof RecyclerView.AbstractC0328OooOoo.OooO0O0) || (iOooO0o = abstractC0317OooOOOo.OooO0o()) == 0 || (viewOooO0oo = OooO0oo(abstractC0317OooOOOo)) == null || (iO0ooOoO = abstractC0317OooOOOo.o0ooOoO(viewOooO0oo)) == -1 || (pointFOooO0OO = ((RecyclerView.AbstractC0328OooOoo.OooO0O0) abstractC0317OooOOOo).OooO0OO((i3 = iOooO0o - 1))) == null) {
            return -1;
        }
        if (abstractC0317OooOOOo.OooOOoo()) {
            iOooOOOO = OooOOOO(abstractC0317OooOOOo, OooOOo0(abstractC0317OooOOOo), i, 0);
            if (pointFOooO0OO.x < 0.0f) {
                iOooOOOO = -iOooOOOO;
            }
        } else {
            iOooOOOO = 0;
        }
        if (abstractC0317OooOOOo.OooOo00()) {
            iOooOOOO2 = OooOOOO(abstractC0317OooOOOo, OooOOo(abstractC0317OooOOOo), 0, i2);
            if (pointFOooO0OO.y < 0.0f) {
                iOooOOOO2 = -iOooOOOO2;
            }
        } else {
            iOooOOOO2 = 0;
        }
        if (abstractC0317OooOOOo.OooOo00()) {
            iOooOOOO = iOooOOOO2;
        }
        if (iOooOOOO == 0) {
            return -1;
        }
        int i4 = iO0ooOoO + iOooOOOO;
        int i5 = i4 >= 0 ? i4 : 0;
        return i5 >= iOooO0o ? i3 : i5;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    public int[] OooO0OO(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, @InterfaceC1485da View view) {
        int[] iArr = new int[2];
        if (abstractC0317OooOOOo.OooOOoo()) {
            iArr[0] = OooOOO(view, OooOOo0(abstractC0317OooOOOo));
        } else {
            iArr[0] = 0;
        }
        if (abstractC0317OooOOOo.OooOo00()) {
            iArr[1] = OooOOO(view, OooOOo(abstractC0317OooOOOo));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    public View OooO0oo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        OooOo00 oooOo00OooOOo0;
        if (abstractC0317OooOOOo.OooOo00()) {
            oooOo00OooOOo0 = OooOOo(abstractC0317OooOOOo);
        } else {
            if (!abstractC0317OooOOOo.OooOOoo()) {
                return null;
            }
            oooOo00OooOOo0 = OooOOo0(abstractC0317OooOOOo);
        }
        return OooOOOo(abstractC0317OooOOOo, oooOo00OooOOo0);
    }

    public final int OooOOO(@InterfaceC1485da View view, OooOo00 oooOo00) {
        return (oooOo00.OooO0oO(view) + (oooOo00.OooO0o0(view) / 2)) - (oooOo00.OooOOO() + (oooOo00.OooOOOO() / 2));
    }

    public final float OooOOO0(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, OooOo00 oooOo00) {
        int iO000oOoO = abstractC0317OooOOOo.o000oOoO();
        if (iO000oOoO == 0) {
            return 1.0f;
        }
        View view = null;
        View view2 = null;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iO000oOoO; i3++) {
            View viewOoooOO0 = abstractC0317OooOOOo.OoooOO0(i3);
            int iO0ooOoO = abstractC0317OooOOOo.o0ooOoO(viewOoooOO0);
            if (iO0ooOoO != -1) {
                if (iO0ooOoO < i) {
                    view = viewOoooOO0;
                    i = iO0ooOoO;
                }
                if (iO0ooOoO > i2) {
                    view2 = viewOoooOO0;
                    i2 = iO0ooOoO;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int iMax = Math.max(oooOo00.OooO0Oo(view), oooOo00.OooO0Oo(view2)) - Math.min(oooOo00.OooO0oO(view), oooOo00.OooO0oO(view2));
        if (iMax == 0) {
            return 1.0f;
        }
        return (iMax * 1.0f) / ((i2 - i) + 1);
    }

    public final int OooOOOO(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, OooOo00 oooOo00, int i, int i2) {
        int[] iArrOooO0Oo = OooO0Oo(i, i2);
        float fOooOOO0 = OooOOO0(abstractC0317OooOOOo, oooOo00);
        if (fOooOOO0 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrOooO0Oo[0]) > Math.abs(iArrOooO0Oo[1]) ? iArrOooO0Oo[0] : iArrOooO0Oo[1]) / fOooOOO0);
    }

    @InterfaceC0711Ka
    public final View OooOOOo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, OooOo00 oooOo00) {
        int iO000oOoO = abstractC0317OooOOOo.o000oOoO();
        View view = null;
        if (iO000oOoO == 0) {
            return null;
        }
        int iOooOOO = oooOo00.OooOOO() + (oooOo00.OooOOOO() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iO000oOoO; i2++) {
            View viewOoooOO0 = abstractC0317OooOOOo.OoooOO0(i2);
            int iAbs = Math.abs((oooOo00.OooO0oO(viewOoooOO0) + (oooOo00.OooO0o0(viewOoooOO0) / 2)) - iOooOOO);
            if (iAbs < i) {
                view = viewOoooOO0;
                i = iAbs;
            }
        }
        return view;
    }

    @InterfaceC1485da
    public final OooOo00 OooOOo(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        OooOo00 oooOo00 = this.OooO0o0;
        if (oooOo00 == null || oooOo00.OooO00o != abstractC0317OooOOOo) {
            this.OooO0o0 = OooOo00.OooO0OO(abstractC0317OooOOOo);
        }
        return this.OooO0o0;
    }

    @InterfaceC1485da
    public final OooOo00 OooOOo0(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        OooOo00 oooOo00 = this.OooO0o;
        if (oooOo00 == null || oooOo00.OooO00o != abstractC0317OooOOOo) {
            this.OooO0o = OooOo00.OooO00o(abstractC0317OooOOOo);
        }
        return this.OooO0o;
    }
}
