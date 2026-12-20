package com.ninja.engine;

import android.graphics.Path;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: renamed from: com.ninja.engine.Oq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0935Oq {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "c", "o", "fillEnabled", "r", "hd");

    public static C0818Nq OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        C2367o00O00O c2367o00O00O = null;
        String strOooOOoo = null;
        C2364o00O000 c2364o00O000OooO0OO = null;
        int iOooOOO0 = 1;
        boolean zOooOO0O = false;
        boolean zOooOO0O2 = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 1) {
                c2364o00O000OooO0OO = C2379o00O0OO0.OooO0OO(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 == 2) {
                c2367o00O00O = C2379o00O0OO0.OooO0oo(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 == 3) {
                zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
            } else if (iOooo0O0 == 4) {
                iOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
            } else if (iOooo0O0 != 5) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                zOooOO0O2 = abstractC4798oooOOoo0.OooOO0O();
            }
        }
        if (c2367o00O00O == null) {
            c2367o00O00O = new C2367o00O00O(Collections.singletonList(new O0(100)));
        }
        return new C0818Nq(strOooOOoo, zOooOO0O, iOooOOO0 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c2364o00O000OooO0OO, c2367o00O00O, zOooOO0O2);
    }
}
