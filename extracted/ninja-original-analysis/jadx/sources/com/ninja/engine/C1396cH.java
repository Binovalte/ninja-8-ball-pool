package com.ninja.engine;

import android.os.Build;
import android.view.ViewStructure;

/* JADX INFO: renamed from: com.ninja.engine.cH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1396cH {
    public final Object OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.cH$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        public static void OooO00o(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        public static void OooO0O0(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        public static void OooO0OO(ViewStructure viewStructure, int i, int i2, int i3, int i4, int i5, int i6) {
            viewStructure.setDimens(i, i2, i3, i4, i5, i6);
        }

        public static void OooO0Oo(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }
    }

    public C1396cH(@InterfaceC1485da ViewStructure viewStructure) {
        this.OooO00o = viewStructure;
    }

    @InterfaceC1300am(23)
    @InterfaceC1485da
    public static C1396cH OooO0o(@InterfaceC1485da ViewStructure viewStructure) {
        return new C1396cH(viewStructure);
    }

    public void OooO00o(@InterfaceC1485da String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO00o.OooO00o(C1332bH.OooO00o(this.OooO00o), str);
        }
    }

    public void OooO0O0(@InterfaceC1485da CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO00o.OooO0O0(C1332bH.OooO00o(this.OooO00o), charSequence);
        }
    }

    public void OooO0OO(int i, int i2, int i3, int i4, int i5, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO00o.OooO0OO(C1332bH.OooO00o(this.OooO00o), i, i2, i3, i4, i5, i6);
        }
    }

    public void OooO0Oo(@InterfaceC1485da CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO00o.OooO0Oo(C1332bH.OooO00o(this.OooO00o), charSequence);
        }
    }

    @InterfaceC1300am(23)
    @InterfaceC1485da
    public ViewStructure OooO0o0() {
        return C1332bH.OooO00o(this.OooO00o);
    }
}
