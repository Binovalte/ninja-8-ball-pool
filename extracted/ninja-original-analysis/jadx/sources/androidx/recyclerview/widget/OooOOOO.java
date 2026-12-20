package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class OooOOOO extends RecyclerView.AbstractC0328OooOoo {
    public static final float OooOOo = 25.0f;
    public static final boolean OooOOo0 = false;
    public static final int OooOOoo = 10000;
    public static final int OooOo0 = 1;
    public static final int OooOo00 = -1;
    public static final int OooOo0O = 0;
    public static final float OooOo0o = 1.2f;

    @SuppressLint({"UnknownNullness"})
    public PointF OooOO0O;
    public final DisplayMetrics OooOO0o;
    public float OooOOO;
    public final LinearInterpolator OooO = new LinearInterpolator();
    public final DecelerateInterpolator OooOO0 = new DecelerateInterpolator();
    public boolean OooOOO0 = false;
    public int OooOOOO = 0;
    public int OooOOOo = 0;

    @SuppressLint({"UnknownNullness"})
    public OooOOOO(Context context) {
        this.OooOO0o = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo
    public void OooOOO() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo
    @SuppressLint({"UnknownNullness"})
    public void OooOOO0(int i, int i2, RecyclerView.C0330OooOooO c0330OooOooO, RecyclerView.AbstractC0328OooOoo.OooO00o oooO00o) {
        if (OooO0OO() == 0) {
            OooOOoo();
            return;
        }
        this.OooOOOO = OooOoO(this.OooOOOO, i);
        int iOooOoO = OooOoO(this.OooOOOo, i2);
        this.OooOOOo = iOooOoO;
        if (this.OooOOOO == 0 && iOooOoO == 0) {
            OooOooO(oooO00o);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo
    public void OooOOOO() {
        this.OooOOOo = 0;
        this.OooOOOO = 0;
        this.OooOO0O = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo
    @SuppressLint({"UnknownNullness"})
    public void OooOOOo(View view, RecyclerView.C0330OooOooO c0330OooOooO, RecyclerView.AbstractC0328OooOoo.OooO00o oooO00o) {
        int iOooOo0 = OooOo0(view, OooOoOO());
        int iOooOo0O = OooOo0O(view, OooOoo());
        int iOooOo = OooOo((int) Math.sqrt((iOooOo0 * iOooOo0) + (iOooOo0O * iOooOo0O)));
        if (iOooOo > 0) {
            oooO00o.OooOO0o(-iOooOo0, -iOooOo0O, iOooOo, this.OooOO0);
        }
    }

    public int OooOo(int i) {
        return (int) Math.ceil(((double) OooOoO0(i)) / 0.3356d);
    }

    @SuppressLint({"UnknownNullness"})
    public int OooOo0(View view, int i) {
        RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOoOooO0o0 = OooO0o0();
        if (abstractC0317OooOOOoOooO0o0 == null || !abstractC0317OooOOOoOooO0o0.OooOOoo()) {
            return 0;
        }
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
        return OooOo00(abstractC0317OooOOOoOooO0o0.OooooO0(view) - ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin, abstractC0317OooOOOoOooO0o0.Oooooo0(view) + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin, abstractC0317OooOOOoOooO0o0.o00oO0o(), abstractC0317OooOOOoOooO0o0.o000000() - abstractC0317OooOOOoOooO0o0.o00oO0O(), i);
    }

    public int OooOo00(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    @SuppressLint({"UnknownNullness"})
    public int OooOo0O(View view, int i) {
        RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOoOooO0o0 = OooO0o0();
        if (abstractC0317OooOOOoOooO0o0 == null || !abstractC0317OooOOOoOooO0o0.OooOo00()) {
            return 0;
        }
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
        return OooOo00(abstractC0317OooOOOoOooO0o0.Oooooo(view) - ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin, abstractC0317OooOOOoOooO0o0.Ooooo00(view) + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin, abstractC0317OooOOOoOooO0o0.o0ooOOo(), abstractC0317OooOOOoOooO0o0.Ooooooo() - abstractC0317OooOOOoOooO0o0.o00ooo(), i);
    }

    @SuppressLint({"UnknownNullness"})
    public float OooOo0o(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public final int OooOoO(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    public int OooOoO0(int i) {
        return (int) Math.ceil(Math.abs(i) * OooOoo0());
    }

    public int OooOoOO() {
        PointF pointF = this.OooOO0O;
        if (pointF != null) {
            float f = pointF.x;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    public int OooOoo() {
        PointF pointF = this.OooOO0O;
        if (pointF != null) {
            float f = pointF.y;
            if (f != 0.0f) {
                return f > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    public final float OooOoo0() {
        if (!this.OooOOO0) {
            this.OooOOO = OooOo0o(this.OooOO0o);
            this.OooOOO0 = true;
        }
        return this.OooOOO;
    }

    @SuppressLint({"UnknownNullness"})
    public void OooOooO(RecyclerView.AbstractC0328OooOoo.OooO00o oooO00o) {
        PointF pointFOooO00o = OooO00o(OooO0o());
        if (pointFOooO00o == null || (pointFOooO00o.x == 0.0f && pointFOooO00o.y == 0.0f)) {
            oooO00o.OooO0o(OooO0o());
            OooOOoo();
            return;
        }
        OooOO0(pointFOooO00o);
        this.OooOO0O = pointFOooO00o;
        this.OooOOOO = (int) (pointFOooO00o.x * 10000.0f);
        this.OooOOOo = (int) (pointFOooO00o.y * 10000.0f);
        oooO00o.OooOO0o((int) (this.OooOOOO * 1.2f), (int) (this.OooOOOo * 1.2f), (int) (OooOoO0(10000) * 1.2f), this.OooO);
    }
}
