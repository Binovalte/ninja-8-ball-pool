package com.ninja.engine;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3133o6 {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "mm", "hd");

    public static C2091m6 OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0) throws IOException {
        String strOooOOoo = null;
        C2091m6.OooO00o oooO00oOooO0OO = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 1) {
                oooO00oOooO0OO = C2091m6.OooO00o.OooO0OO(abstractC4798oooOOoo0.OooOOO0());
            } else if (iOooo0O0 != 2) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
            }
        }
        return new C2091m6(strOooOOoo, oooO00oOooO0OO, zOooOO0O);
    }
}
