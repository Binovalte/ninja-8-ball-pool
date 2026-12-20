package com.ninja.engine;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0304OooOoO0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: com.ninja.engine.o0o0O0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2920o0o0O0oo extends AbstractC0304OooOoO0 {
    public static final float OooO0oO = 100.0f;
    public static final float OooO0oo = 50.0f;
    public RecyclerView OooO0o;
    public final boolean OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.o0o0O0oo$OooO00o */
    public class OooO00o extends androidx.recyclerview.widget.OooOOOO {
        public final /* synthetic */ RecyclerView.AbstractC0317OooOOOo OooOo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Context context, RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
            super(context);
            this.OooOo = abstractC0317OooOOOo;
        }

        @Override // androidx.recyclerview.widget.OooOOOO, androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo
        public void OooOOOo(View view, RecyclerView.C0330OooOooO c0330OooOooO, RecyclerView.AbstractC0328OooOoo.OooO00o oooO00o) {
            if (C2920o0o0O0oo.this.OooO0o != null) {
                C2920o0o0O0oo c2920o0o0O0oo = C2920o0o0O0oo.this;
                int[] iArrOooOOOO = c2920o0o0O0oo.OooOOOO(c2920o0o0O0oo.OooO0o.getLayoutManager(), view, true);
                int i = iArrOooOOOO[0];
                int i2 = iArrOooOOOO[1];
                int iOooOo = OooOo(Math.max(Math.abs(i), Math.abs(i2)));
                if (iOooOo > 0) {
                    oooO00o.OooOO0o(i, i2, iOooOo, this.OooOO0);
                }
            }
        }

        @Override // androidx.recyclerview.widget.OooOOOO
        public float OooOo0o(DisplayMetrics displayMetrics) {
            return (this.OooOo.OooOo00() ? 50.0f : 100.0f) / displayMetrics.densityDpi;
        }
    }

    public C2920o0o0O0oo() {
        this(true);
    }

    private boolean OooOOo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, int i, int i2) {
        if (abstractC0317OooOOOo.OooOOoo()) {
            return i > 0;
        }
        return i2 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean OooOOoo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        PointF pointFOooO0OO;
        int iOooO0o = abstractC0317OooOOOo.OooO0o();
        if (!(abstractC0317OooOOOo instanceof RecyclerView.AbstractC0328OooOoo.OooO0O0) || (pointFOooO0OO = ((RecyclerView.AbstractC0328OooOoo.OooO0O0) abstractC0317OooOOOo).OooO0OO(iOooO0o - 1)) == null) {
            return false;
        }
        return pointFOooO0OO.x < 0.0f || pointFOooO0OO.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    public int OooO(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, int i, int i2) {
        int iOooO0o;
        if (!this.OooO0o0 || (iOooO0o = abstractC0317OooOOOo.OooO0o()) == 0) {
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
                int iOooOOOo = OooOOOo(viewOoooOO0, (CarouselLayoutManager) abstractC0317OooOOOo, false);
                if (iOooOOOo <= 0 && iOooOOOo > i3) {
                    view2 = viewOoooOO0;
                    i3 = iOooOOOo;
                }
                if (iOooOOOo >= 0 && iOooOOOo < i4) {
                    view = viewOoooOO0;
                    i4 = iOooOOOo;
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
    public void OooO0O0(@InterfaceC0711Ka RecyclerView recyclerView) {
        super.OooO0O0(recyclerView);
        this.OooO0o = recyclerView;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    @InterfaceC0711Ka
    public int[] OooO0OO(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, @InterfaceC1485da View view) {
        return OooOOOO(abstractC0317OooOOOo, view, false);
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    @InterfaceC0711Ka
    public RecyclerView.AbstractC0328OooOoo OooO0o0(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        if (abstractC0317OooOOOo instanceof RecyclerView.AbstractC0328OooOoo.OooO0O0) {
            return new OooO00o(this.OooO0o.getContext(), abstractC0317OooOOOo);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0304OooOoO0
    @InterfaceC0711Ka
    public View OooO0oo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        return OooOOo0(abstractC0317OooOOOo);
    }

    public final int[] OooOOOO(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, @InterfaceC1485da View view, boolean z) {
        if (!(abstractC0317OooOOOo instanceof CarouselLayoutManager)) {
            return new int[]{0, 0};
        }
        int iOooOOOo = OooOOOo(view, (CarouselLayoutManager) abstractC0317OooOOOo, z);
        if (abstractC0317OooOOOo.OooOOoo()) {
            return new int[]{iOooOOOo, 0};
        }
        return abstractC0317OooOOOo.OooOo00() ? new int[]{0, iOooOOOo} : new int[]{0, 0};
    }

    public final int OooOOOo(@InterfaceC1485da View view, CarouselLayoutManager carouselLayoutManager, boolean z) {
        return carouselLayoutManager.o00O0Oo0(carouselLayoutManager.o0ooOoO(view), z);
    }

    @InterfaceC0711Ka
    public final View OooOOo0(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        int iO000oOoO = abstractC0317OooOOOo.o000oOoO();
        View view = null;
        if (iO000oOoO != 0 && (abstractC0317OooOOOo instanceof CarouselLayoutManager)) {
            CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) abstractC0317OooOOOo;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < iO000oOoO; i2++) {
                View viewOoooOO0 = abstractC0317OooOOOo.OoooOO0(i2);
                int iAbs = Math.abs(carouselLayoutManager.o00O0Oo0(abstractC0317OooOOOo.o0ooOoO(viewOoooOO0), false));
                if (iAbs < i) {
                    view = viewOoooOO0;
                    i = iAbs;
                }
            }
        }
        return view;
    }

    public C2920o0o0O0oo(boolean z) {
        this.OooO0o0 = z;
    }
}
