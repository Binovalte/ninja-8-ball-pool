package com.ninja.engine;

import android.graphics.PointF;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3043o0oo0O0o {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "p", "s", "hd", C1445d.Oooo0oo);

    public static C3042o0oo0O0O OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e, int i) throws IOException {
        boolean z = i == 3;
        String strOooOOoo = null;
        InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0oOooO0O0 = null;
        C2369o00O00Oo c2369o00O00OoOooO = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 1) {
                interfaceC2377o00O0O0oOooO0O0 = C2368o00O00OO.OooO0O0(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 == 2) {
                c2369o00O00OoOooO = C2379o00O0OO0.OooO(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 == 3) {
                zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
            } else if (iOooo0O0 != 4) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                z = abstractC4798oooOOoo0.OooOOO0() == 3;
            }
        }
        return new C3042o0oo0O0O(strOooOOoo, interfaceC2377o00O0O0oOooO0O0, c2369o00O00OoOooO, z, zOooOO0O);
    }
}
