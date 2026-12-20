package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class OooOOO {
    public static final int OooOO0 = -1;
    public static final int OooOO0O = 1;
    public static final int OooOO0o = Integer.MIN_VALUE;
    public static final int OooOOO = 1;
    public static final int OooOOO0 = -1;
    public boolean OooO;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o0;
    public boolean OooO0oo;
    public boolean OooO00o = true;
    public int OooO0o = 0;
    public int OooO0oO = 0;

    public boolean OooO00o(RecyclerView.C0330OooOooO c0330OooOooO) {
        int i = this.OooO0OO;
        return i >= 0 && i < c0330OooOooO.OooO0Oo();
    }

    public View OooO0O0(RecyclerView.OooOo oooOo) {
        View viewOooOOOo = oooOo.OooOOOo(this.OooO0OO);
        this.OooO0OO += this.OooO0Oo;
        return viewOooOOOo;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.OooO0O0 + ", mCurrentPosition=" + this.OooO0OO + ", mItemDirection=" + this.OooO0Oo + ", mLayoutDirection=" + this.OooO0o0 + ", mStartLine=" + this.OooO0o + ", mEndLine=" + this.OooO0oO + '}';
    }
}
