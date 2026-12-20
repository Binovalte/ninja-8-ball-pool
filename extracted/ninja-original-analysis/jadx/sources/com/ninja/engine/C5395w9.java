package com.ninja.engine;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.ninja.engine.w9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5395w9 {
    public ViewParent OooO00o;
    public ViewParent OooO0O0;
    public final View OooO0OO;
    public boolean OooO0Oo;
    public int[] OooO0o0;

    public C5395w9(@InterfaceC1485da View view) {
        this.OooO0OO = view;
    }

    public final ViewParent OooO(int i) {
        if (i == 0) {
            return this.OooO00o;
        }
        if (i != 1) {
            return null;
        }
        return this.OooO0O0;
    }

    public boolean OooO00o(float f, float f2, boolean z) {
        ViewParent viewParentOooO;
        if (!OooOOO0() || (viewParentOooO = OooO(0)) == null) {
            return false;
        }
        return OG.OooO0OO(viewParentOooO, this.OooO0OO, f, f2, z);
    }

    public boolean OooO0O0(float f, float f2) {
        ViewParent viewParentOooO;
        if (!OooOOO0() || (viewParentOooO = OooO(0)) == null) {
            return false;
        }
        return OG.OooO0Oo(viewParentOooO, this.OooO0OO, f, f2);
    }

    public boolean OooO0OO(int i, int i2, @InterfaceC0711Ka int[] iArr, @InterfaceC0711Ka int[] iArr2) {
        return OooO0Oo(i, i2, iArr, iArr2, 0);
    }

    public boolean OooO0Oo(int i, int i2, @InterfaceC0711Ka int[] iArr, @InterfaceC0711Ka int[] iArr2, int i3) {
        ViewParent viewParentOooO;
        int i4;
        int i5;
        if (!OooOOO0() || (viewParentOooO = OooO(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.OooO0OO.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = OooOO0();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        OG.OooO0o(viewParentOooO, this.OooO0OO, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.OooO0OO.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public boolean OooO0o(int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr) {
        return OooO0oo(i, i2, i3, i4, iArr, 0, null);
    }

    public void OooO0o0(int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr, int i5, @InterfaceC0711Ka int[] iArr2) {
        OooO0oo(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public boolean OooO0oO(int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr, int i5) {
        return OooO0oo(i, i2, i3, i4, iArr, i5, null);
    }

    public final boolean OooO0oo(int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr, int i5, @InterfaceC0711Ka int[] iArr2) {
        ViewParent viewParentOooO;
        int i6;
        int i7;
        int[] iArr3;
        if (!OooOOO0() || (viewParentOooO = OooO(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.OooO0OO.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] iArrOooOO0 = OooOO0();
            iArrOooOO0[0] = 0;
            iArrOooOO0[1] = 0;
            iArr3 = iArrOooOO0;
        } else {
            iArr3 = iArr2;
        }
        OG.OooO(viewParentOooO, this.OooO0OO, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.OooO0OO.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public final int[] OooOO0() {
        if (this.OooO0o0 == null) {
            this.OooO0o0 = new int[2];
        }
        return this.OooO0o0;
    }

    public boolean OooOO0O() {
        return OooOO0o(0);
    }

    public boolean OooOO0o(int i) {
        return OooO(i) != null;
    }

    public void OooOOO() {
        C1864jG.o00O0OO(this.OooO0OO);
    }

    public boolean OooOOO0() {
        return this.OooO0Oo;
    }

    public void OooOOOO(@InterfaceC1485da View view) {
        C1864jG.o00O0OO(this.OooO0OO);
    }

    public void OooOOOo(boolean z) {
        if (this.OooO0Oo) {
            C1864jG.o00O0OO(this.OooO0OO);
        }
        this.OooO0Oo = z;
    }

    public boolean OooOOo(int i) {
        return OooOOoo(i, 0);
    }

    public final void OooOOo0(int i, ViewParent viewParent) {
        if (i == 0) {
            this.OooO00o = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.OooO0O0 = viewParent;
        }
    }

    public boolean OooOOoo(int i, int i2) {
        if (OooOO0o(i2)) {
            return true;
        }
        if (!OooOOO0()) {
            return false;
        }
        View view = this.OooO0OO;
        for (ViewParent parent = this.OooO0OO.getParent(); parent != null; parent = parent.getParent()) {
            if (OG.OooOOO0(parent, view, this.OooO0OO, i, i2)) {
                OooOOo0(i2, parent);
                OG.OooOO0O(parent, view, this.OooO0OO, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void OooOo0(int i) {
        ViewParent viewParentOooO = OooO(i);
        if (viewParentOooO != null) {
            OG.OooOOOO(viewParentOooO, this.OooO0OO, i);
            OooOOo0(i, null);
        }
    }

    public void OooOo00() {
        OooOo0(0);
    }
}
