package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0300OooOo0 extends AbstractC0304OooOoO0 {
    public static final int OooO0oO = 100;

    @InterfaceC0711Ka
    public OooOo00 OooO0o;

    @InterfaceC0711Ka
    public OooOo00 OooO0o0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOo0$OooO00o */
    public class OooO00o extends OooOOOO {
        public OooO00o(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.OooOOOO, androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo
        public void OooOOOo(@InterfaceC1485da View view, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO, @InterfaceC1485da RecyclerView.AbstractC0328OooOoo.OooO00o oooO00o) {
            C0300OooOo0 c0300OooOo0 = C0300OooOo0.this;
            int[] iArrOooO0OO = c0300OooOo0.OooO0OO(c0300OooOo0.OooO00o.getLayoutManager(), view);
            int i = iArrOooO0OO[0];
            int i2 = iArrOooO0OO[1];
            int iOooOo = OooOo(Math.max(Math.abs(i), Math.abs(i2)));
            if (iOooOo > 0) {
                oooO00o.OooOO0o(i, i2, iOooOo, this.OooOO0);
            }
        }

        @Override // androidx.recyclerview.widget.OooOOOO
        public float OooOo0o(@InterfaceC1485da DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.OooOOOO
        public int OooOoO0(int i) {
            return Math.min(100, super.OooOoO0(i));
        }
    }

    @InterfaceC0711Ka
    private View OooOOO(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, OooOo00 oooOo00) {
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

    private int OooOOO0(@InterfaceC1485da View view, OooOo00 oooOo00) {
        return (oooOo00.OooO0oO(view) + (oooOo00.OooO0o0(view) / 2)) - (oooOo00.OooOOO() + (oooOo00.OooOOOO() / 2));
    }

    @InterfaceC1485da
    private OooOo00 OooOOOO(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        OooOo00 oooOo00 = this.OooO0o;
        if (oooOo00 == null || oooOo00.OooO00o != abstractC0317OooOOOo) {
            this.OooO0o = OooOo00.OooO00o(abstractC0317OooOOOo);
        }
        return this.OooO0o;
    }

    @InterfaceC1485da
    private OooOo00 OooOOo0(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        OooOo00 oooOo00 = this.OooO0o0;
        if (oooOo00 == null || oooOo00.OooO00o != abstractC0317OooOOOo) {
            this.OooO0o0 = OooOo00.OooO0OO(abstractC0317OooOOOo);
        }
        return this.OooO0o0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    @SuppressLint({"UnknownNullness"})
    public int OooO(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, int i, int i2) {
        OooOo00 oooOo00OooOOOo;
        int iOooO0o = abstractC0317OooOOOo.OooO0o();
        if (iOooO0o == 0 || (oooOo00OooOOOo = OooOOOo(abstractC0317OooOOOo)) == null) {
            return -1;
        }
        int iO000oOoO = abstractC0317OooOOOo.o000oOoO();
        View view = null;
        View view2 = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < iO000oOoO; i5++) {
            View viewOoooOO0 = abstractC0317OooOOOo.OoooOO0(i5);
            if (viewOoooOO0 != null) {
                int iOooOOO0 = OooOOO0(viewOoooOO0, oooOo00OooOOOo);
                if (iOooOOO0 <= 0 && iOooOOO0 > i3) {
                    view2 = viewOoooOO0;
                    i3 = iOooOOO0;
                }
                if (iOooOOO0 >= 0 && iOooOOO0 < i4) {
                    view = viewOoooOO0;
                    i4 = iOooOOO0;
                }
            }
        }
        boolean zOooOOo = OooOOo(abstractC0317OooOOOo, i, i2);
        if (zOooOOo && view != null) {
            return abstractC0317OooOOOo.o0ooOoO(view);
        }
        if (!zOooOOo && view2 != null) {
            return abstractC0317OooOOOo.o0ooOoO(view2);
        }
        if (zOooOOo) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iO0ooOoO = abstractC0317OooOOOo.o0ooOoO(view) + (OooOOoo(abstractC0317OooOOOo) == zOooOOo ? -1 : 1);
        if (iO0ooOoO < 0 || iO0ooOoO >= iOooO0o) {
            return -1;
        }
        return iO0ooOoO;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    @InterfaceC0711Ka
    public int[] OooO0OO(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, @InterfaceC1485da View view) {
        int[] iArr = new int[2];
        if (abstractC0317OooOOOo.OooOOoo()) {
            iArr[0] = OooOOO0(view, OooOOOO(abstractC0317OooOOOo));
        } else {
            iArr[0] = 0;
        }
        if (abstractC0317OooOOOo.OooOo00()) {
            iArr[1] = OooOOO0(view, OooOOo0(abstractC0317OooOOOo));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    @InterfaceC0711Ka
    public RecyclerView.AbstractC0328OooOoo OooO0o0(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        if (abstractC0317OooOOOo instanceof RecyclerView.AbstractC0328OooOoo.OooO0O0) {
            return new OooO00o(this.OooO00o.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    @InterfaceC0711Ka
    @SuppressLint({"UnknownNullness"})
    public View OooO0oo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        OooOo00 oooOo00OooOOOO;
        if (abstractC0317OooOOOo.OooOo00()) {
            oooOo00OooOOOO = OooOOo0(abstractC0317OooOOOo);
        } else {
            if (!abstractC0317OooOOOo.OooOOoo()) {
                return null;
            }
            oooOo00OooOOOO = OooOOOO(abstractC0317OooOOOo);
        }
        return OooOOO(abstractC0317OooOOOo, oooOo00OooOOOO);
    }

    @InterfaceC0711Ka
    public final OooOo00 OooOOOo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        if (abstractC0317OooOOOo.OooOo00()) {
            return OooOOo0(abstractC0317OooOOOo);
        }
        if (abstractC0317OooOOOo.OooOOoo()) {
            return OooOOOO(abstractC0317OooOOOo);
        }
        return null;
    }

    public final boolean OooOOo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, int i, int i2) {
        if (abstractC0317OooOOOo.OooOOoo()) {
            return i > 0;
        }
        return i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean OooOOoo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        PointF pointFOooO0OO;
        int iOooO0o = abstractC0317OooOOOo.OooO0o();
        if (!(abstractC0317OooOOOo instanceof RecyclerView.AbstractC0328OooOoo.OooO0O0) || (pointFOooO0OO = ((RecyclerView.AbstractC0328OooOoo.OooO0O0) abstractC0317OooOOOo).OooO0OO(iOooO0o - 1)) == null) {
            return false;
        }
        return pointFOooO0OO.x < 0.0f || pointFOooO0OO.y < 0.0f;
    }
}
