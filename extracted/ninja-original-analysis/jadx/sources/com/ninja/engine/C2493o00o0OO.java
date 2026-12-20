package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: com.ninja.engine.o00o0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2493o00o0OO extends PopupWindow {
    public static final boolean OooO0O0 = false;
    public boolean OooO00o;

    public C2493o00o0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i) {
        super(context, attributeSet, i);
        OooO00o(context, attributeSet, i, 0);
    }

    public final void OooO00o(Context context, AttributeSet attributeSet, int i, int i2) {
        Sz szOooo00O = Sz.Oooo00O(context, attributeSet, C5554yj.OooOOO0.o00o0Ooo, i, i2);
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o00o0o0o)) {
            OooO0O0(szOooo00O.OooO00o(C5554yj.OooOOO0.o00o0o0o, false));
        }
        setBackgroundDrawable(szOooo00O.OooO0oo(C5554yj.OooOOO0.o00o0o00));
        szOooo00O.Oooo0();
    }

    public final void OooO0O0(boolean z) {
        if (OooO0O0) {
            this.OooO00o = z;
        } else {
            C0518Dg.OooO0OO(this, z);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (OooO0O0 && this.OooO00o) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (OooO0O0 && this.OooO00o) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    public C2493o00o0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        super(context, attributeSet, i, i2);
        OooO00o(context, attributeSet, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (OooO0O0 && this.OooO00o) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }
}
