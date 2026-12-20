package com.ninja.engine;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.Wq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1158Wq {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "ind", "ks", "hd");

    public static C1109Uq OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        String strOooOOoo = null;
        C2370o00O00o c2370o00O00oOooOO0O = null;
        int iOooOOO0 = 0;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 1) {
                iOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
            } else if (iOooo0O0 == 2) {
                c2370o00O00oOooOO0O = C2379o00O0OO0.OooOO0O(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 != 3) {
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
            }
        }
        return new C1109Uq(strOooOOoo, iOooOOO0, c2370o00O00oOooOO0O, zOooOO0O);
    }
}
