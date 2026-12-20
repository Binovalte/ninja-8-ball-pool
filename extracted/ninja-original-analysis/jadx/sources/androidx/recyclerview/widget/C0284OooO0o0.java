package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0284OooO0o0 {
    public static final boolean OooO0Oo = false;
    public static final String OooO0o0 = "ChildrenHelper";
    public final OooO0O0 OooO00o;
    public final OooO00o OooO0O0 = new OooO00o();
    public final List<View> OooO0OO = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0o0$OooO00o */
    public static class OooO00o {
        public static final int OooO0OO = 64;
        public static final long OooO0Oo = Long.MIN_VALUE;
        public long OooO00o = 0;
        public OooO00o OooO0O0;

        public void OooO00o(int i) {
            if (i < 64) {
                this.OooO00o &= ~(1 << i);
                return;
            }
            OooO00o oooO00o = this.OooO0O0;
            if (oooO00o != null) {
                oooO00o.OooO00o(i - 64);
            }
        }

        public int OooO0O0(int i) {
            OooO00o oooO00o = this.OooO0O0;
            if (oooO00o == null) {
                return i >= 64 ? Long.bitCount(this.OooO00o) : Long.bitCount(this.OooO00o & ((1 << i) - 1));
            }
            return i < 64 ? Long.bitCount(this.OooO00o & ((1 << i) - 1)) : oooO00o.OooO0O0(i - 64) + Long.bitCount(this.OooO00o);
        }

        public final void OooO0OO() {
            if (this.OooO0O0 == null) {
                this.OooO0O0 = new OooO00o();
            }
        }

        public boolean OooO0Oo(int i) {
            if (i < 64) {
                return (this.OooO00o & (1 << i)) != 0;
            }
            OooO0OO();
            return this.OooO0O0.OooO0Oo(i - 64);
        }

        public boolean OooO0o(int i) {
            if (i >= 64) {
                OooO0OO();
                return this.OooO0O0.OooO0o(i - 64);
            }
            long j = 1 << i;
            long j2 = this.OooO00o;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.OooO00o = j3;
            long j4 = j - 1;
            this.OooO00o = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            OooO00o oooO00o = this.OooO0O0;
            if (oooO00o != null) {
                if (oooO00o.OooO0Oo(0)) {
                    OooO0oo(63);
                }
                this.OooO0O0.OooO0o(0);
            }
            return z;
        }

        public void OooO0o0(int i, boolean z) {
            if (i >= 64) {
                OooO0OO();
                this.OooO0O0.OooO0o0(i - 64, z);
                return;
            }
            long j = this.OooO00o;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.OooO00o = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                OooO0oo(i);
            } else {
                OooO00o(i);
            }
            if (z2 || this.OooO0O0 != null) {
                OooO0OO();
                this.OooO0O0.OooO0o0(0, z2);
            }
        }

        public void OooO0oO() {
            this.OooO00o = 0L;
            OooO00o oooO00o = this.OooO0O0;
            if (oooO00o != null) {
                oooO00o.OooO0oO();
            }
        }

        public void OooO0oo(int i) {
            if (i < 64) {
                this.OooO00o |= 1 << i;
            } else {
                OooO0OO();
                this.OooO0O0.OooO0oo(i - 64);
            }
        }

        public String toString() {
            if (this.OooO0O0 == null) {
                return Long.toBinaryString(this.OooO00o);
            }
            return this.OooO0O0.toString() + "xx" + Long.toBinaryString(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0o0$OooO0O0 */
    public interface OooO0O0 {
        void OooO(View view, int i);

        View OooO00o(int i);

        void OooO0O0(View view);

        int OooO0OO();

        void OooO0Oo();

        RecyclerView.AbstractC0333Oooo00o OooO0o(View view);

        int OooO0o0(View view);

        void OooO0oO(int i);

        void OooO0oo(View view);

        void OooOO0(int i);

        void OooOO0O(View view, int i, ViewGroup.LayoutParams layoutParams);
    }

    public C0284OooO0o0(OooO0O0 oooO0O0) {
        this.OooO00o = oooO0O0;
    }

    public View OooO(int i) {
        return this.OooO00o.OooO00o(i);
    }

    public void OooO00o(View view, int i, boolean z) {
        int iOooO0OO = i < 0 ? this.OooO00o.OooO0OO() : OooO0oo(i);
        this.OooO0O0.OooO0o0(iOooO0OO, z);
        if (z) {
            OooOO0o(view);
        }
        this.OooO00o.OooO(view, iOooO0OO);
    }

    public void OooO0O0(View view, boolean z) {
        OooO00o(view, -1, z);
    }

    public void OooO0OO(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iOooO0OO = i < 0 ? this.OooO00o.OooO0OO() : OooO0oo(i);
        this.OooO0O0.OooO0o0(iOooO0OO, z);
        if (z) {
            OooOO0o(view);
        }
        this.OooO00o.OooOO0O(view, iOooO0OO, layoutParams);
    }

    public void OooO0Oo(int i) {
        int iOooO0oo = OooO0oo(i);
        this.OooO0O0.OooO0o(iOooO0oo);
        this.OooO00o.OooO0oO(iOooO0oo);
    }

    public View OooO0o(int i) {
        return this.OooO00o.OooO00o(OooO0oo(i));
    }

    public View OooO0o0(int i) {
        int size = this.OooO0OO.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.OooO0OO.get(i2);
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oOooO0o = this.OooO00o.OooO0o(view);
            if (abstractC0333Oooo00oOooO0o.OooOOOo() == i && !abstractC0333Oooo00oOooO0o.OooOo() && !abstractC0333Oooo00oOooO0o.OooOoO()) {
                return view;
            }
        }
        return null;
    }

    public int OooO0oO() {
        return this.OooO00o.OooO0OO() - this.OooO0OO.size();
    }

    public final int OooO0oo(int i) {
        if (i < 0) {
            return -1;
        }
        int iOooO0OO = this.OooO00o.OooO0OO();
        int i2 = i;
        while (i2 < iOooO0OO) {
            int iOooO0O0 = i - (i2 - this.OooO0O0.OooO0O0(i2));
            if (iOooO0O0 == 0) {
                while (this.OooO0O0.OooO0Oo(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iOooO0O0;
        }
        return -1;
    }

    public int OooOO0() {
        return this.OooO00o.OooO0OO();
    }

    public void OooOO0O(View view) {
        int iOooO0o0 = this.OooO00o.OooO0o0(view);
        if (iOooO0o0 >= 0) {
            this.OooO0O0.OooO0oo(iOooO0o0);
            OooOO0o(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void OooOO0o(View view) {
        this.OooO0OO.add(view);
        this.OooO00o.OooO0O0(view);
    }

    public boolean OooOOO(View view) {
        return this.OooO0OO.contains(view);
    }

    public int OooOOO0(View view) {
        int iOooO0o0 = this.OooO00o.OooO0o0(view);
        if (iOooO0o0 == -1 || this.OooO0O0.OooO0Oo(iOooO0o0)) {
            return -1;
        }
        return iOooO0o0 - this.OooO0O0.OooO0O0(iOooO0o0);
    }

    public void OooOOOO() {
        this.OooO0O0.OooO0oO();
        for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
            this.OooO00o.OooO0oo(this.OooO0OO.get(size));
            this.OooO0OO.remove(size);
        }
        this.OooO00o.OooO0Oo();
    }

    public void OooOOOo(View view) {
        int iOooO0o0 = this.OooO00o.OooO0o0(view);
        if (iOooO0o0 < 0) {
            return;
        }
        if (this.OooO0O0.OooO0o(iOooO0o0)) {
            OooOo00(view);
        }
        this.OooO00o.OooOO0(iOooO0o0);
    }

    public boolean OooOOo(View view) {
        int iOooO0o0 = this.OooO00o.OooO0o0(view);
        if (iOooO0o0 == -1) {
            OooOo00(view);
            return true;
        }
        if (!this.OooO0O0.OooO0Oo(iOooO0o0)) {
            return false;
        }
        this.OooO0O0.OooO0o(iOooO0o0);
        OooOo00(view);
        this.OooO00o.OooOO0(iOooO0o0);
        return true;
    }

    public void OooOOo0(int i) {
        int iOooO0oo = OooO0oo(i);
        View viewOooO00o = this.OooO00o.OooO00o(iOooO0oo);
        if (viewOooO00o == null) {
            return;
        }
        if (this.OooO0O0.OooO0o(iOooO0oo)) {
            OooOo00(viewOooO00o);
        }
        this.OooO00o.OooOO0(iOooO0oo);
    }

    public void OooOOoo(View view) {
        int iOooO0o0 = this.OooO00o.OooO0o0(view);
        if (iOooO0o0 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.OooO0O0.OooO0Oo(iOooO0o0)) {
            this.OooO0O0.OooO00o(iOooO0o0);
            OooOo00(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public final boolean OooOo00(View view) {
        if (!this.OooO0OO.remove(view)) {
            return false;
        }
        this.OooO00o.OooO0oo(view);
        return true;
    }

    public String toString() {
        return this.OooO0O0.toString() + ", hidden list:" + this.OooO0OO.size();
    }
}
