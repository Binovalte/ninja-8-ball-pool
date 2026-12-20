package com.ninja.engine;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o00O00OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2368o00O00OO {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("k", "x", "y");

    public static C3470oOO00O OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY) {
            abstractC4798oooOOoo0.OooO0O0();
            while (abstractC4798oooOOoo0.OooOO0()) {
                arrayList.add(C0690Jd.OooO00o(abstractC4798oooOOoo0, c1517e));
            }
            abstractC4798oooOOoo0.OooO0Oo();
            O0000.OooO0O0(arrayList);
        } else {
            arrayList.add(new O0(C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, C1862jF.OooO0o0())));
        }
        return new C3470oOO00O(arrayList);
    }

    public static InterfaceC2377o00O0O0o<PointF, PointF> OooO0O0(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        abstractC4798oooOOoo0.OooO0OO();
        C3470oOO00O c3470oOO00OOooO00o = null;
        C2366o00O000o c2366o00O000oOooO0o0 = null;
        C2366o00O000o c2366o00O000oOooO0o1 = null;
        boolean z = false;
        while (abstractC4798oooOOoo0.OooOoOO() != AbstractC4798oooOOoo0.OooO0O0.END_OBJECT) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                c3470oOO00OOooO00o = OooO00o(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 != 1) {
                if (iOooo0O0 != 2) {
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                } else if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.STRING) {
                    abstractC4798oooOOoo0.OoooO0O();
                    z = true;
                } else {
                    c2366o00O000oOooO0o1 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
                }
            } else if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.STRING) {
                abstractC4798oooOOoo0.OoooO0O();
                z = true;
            } else {
                c2366o00O000oOooO0o0 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        if (z) {
            c1517e.OooO00o("Lottie doesn't support expressions.");
        }
        return c3470oOO00OOooO00o != null ? c3470oOO00OOooO00o : new C2372o00O00oO(c2366o00O000oOooO0o0, c2366o00O000oOooO0o1);
    }
}
