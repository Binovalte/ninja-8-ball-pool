package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0304OooOoO0 extends RecyclerView.AbstractC0321OooOOoo {
    public static final float OooO0Oo = 100.0f;
    public RecyclerView OooO00o;
    public Scroller OooO0O0;
    public final RecyclerView.AbstractC0322OooOo0 OooO0OO = new OooO00o();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoO0$OooO00o */
    public class OooO00o extends RecyclerView.AbstractC0322OooOo0 {
        public boolean OooO00o = false;

        public OooO00o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0322OooOo0
        public void OooO00o(RecyclerView recyclerView, int i) {
            super.OooO00o(recyclerView, i);
            if (i == 0 && this.OooO00o) {
                this.OooO00o = false;
                AbstractC0304OooOoO0.this.OooOO0o();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0322OooOo0
        public void OooO0O0(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.OooO00o = true;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoO0$OooO0O0 */
    public class OooO0O0 extends OooOOOO {
        public OooO0O0(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.OooOOOO, androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo
        public void OooOOOo(View view, RecyclerView.C0330OooOooO c0330OooOooO, RecyclerView.AbstractC0328OooOoo.OooO00o oooO00o) {
            AbstractC0304OooOoO0 abstractC0304OooOoO0 = AbstractC0304OooOoO0.this;
            RecyclerView recyclerView = abstractC0304OooOoO0.OooO00o;
            if (recyclerView == null) {
                return;
            }
            int[] iArrOooO0OO = abstractC0304OooOoO0.OooO0OO(recyclerView.getLayoutManager(), view);
            int i = iArrOooO0OO[0];
            int i2 = iArrOooO0OO[1];
            int iOooOo = OooOo(Math.max(Math.abs(i), Math.abs(i2)));
            if (iOooOo > 0) {
                oooO00o.OooOO0o(i, i2, iOooOo, this.OooOO0);
            }
        }

        @Override // androidx.recyclerview.widget.OooOOOO
        public float OooOo0o(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    @SuppressLint({"UnknownNullness"})
    public abstract int OooO(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, int i, int i2);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0321OooOOoo
    public boolean OooO00o(int i, int i2) {
        RecyclerView.AbstractC0317OooOOOo layoutManager = this.OooO00o.getLayoutManager();
        if (layoutManager == null || this.OooO00o.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.OooO00o.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && OooOO0O(layoutManager, i, i2);
    }

    public void OooO0O0(@InterfaceC0711Ka RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.OooO00o;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            OooO0oO();
        }
        this.OooO00o = recyclerView;
        if (recyclerView != null) {
            OooOO0();
            this.OooO0O0 = new Scroller(this.OooO00o.getContext(), new DecelerateInterpolator());
            OooOO0o();
        }
    }

    @InterfaceC0711Ka
    public abstract int[] OooO0OO(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, @InterfaceC1485da View view);

    @SuppressLint({"UnknownNullness"})
    public int[] OooO0Oo(int i, int i2) {
        this.OooO0O0.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.OooO0O0.getFinalX(), this.OooO0O0.getFinalY()};
    }

    @InterfaceC0711Ka
    @Deprecated
    public OooOOOO OooO0o(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        if (abstractC0317OooOOOo instanceof RecyclerView.AbstractC0328OooOoo.OooO0O0) {
            return new OooO0O0(this.OooO00o.getContext());
        }
        return null;
    }

    @InterfaceC0711Ka
    public RecyclerView.AbstractC0328OooOoo OooO0o0(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        return OooO0o(abstractC0317OooOOOo);
    }

    public final void OooO0oO() {
        this.OooO00o.o000OO00(this.OooO0OO);
        this.OooO00o.setOnFlingListener(null);
    }

    @InterfaceC0711Ka
    @SuppressLint({"UnknownNullness"})
    public abstract View OooO0oo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo);

    public final void OooOO0() throws IllegalStateException {
        if (this.OooO00o.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.OooO00o.OooOo00(this.OooO0OO);
        this.OooO00o.setOnFlingListener(this);
    }

    public final boolean OooOO0O(@InterfaceC1485da RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, int i, int i2) {
        RecyclerView.AbstractC0328OooOoo abstractC0328OooOooOooO0o0;
        int iOooO;
        if (!(abstractC0317OooOOOo instanceof RecyclerView.AbstractC0328OooOoo.OooO0O0) || (abstractC0328OooOooOooO0o0 = OooO0o0(abstractC0317OooOOOo)) == null || (iOooO = OooO(abstractC0317OooOOOo, i, i2)) == -1) {
            return false;
        }
        abstractC0328OooOooOooO0o0.OooOOo0(iOooO);
        abstractC0317OooOOOo.o000oo0o(abstractC0328OooOooOooO0o0);
        return true;
    }

    public void OooOO0o() {
        RecyclerView.AbstractC0317OooOOOo layoutManager;
        View viewOooO0oo;
        RecyclerView recyclerView = this.OooO00o;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewOooO0oo = OooO0oo(layoutManager)) == null) {
            return;
        }
        int[] iArrOooO0OO = OooO0OO(layoutManager, viewOooO0oo);
        int i = iArrOooO0OO[0];
        if (i == 0 && iArrOooO0OO[1] == 0) {
            return;
        }
        this.OooO00o.o000o000(i, iArrOooO0OO[1]);
    }
}
