package com.ninja.engine;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.Hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0627Hl {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "c", "o", "tr", "hd");

    public static C0577Fl OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        String strOooOOoo = null;
        C2366o00O000o c2366o00O000oOooO0o = null;
        C2366o00O000o c2366o00O000oOooO0o2 = null;
        C2374o00O0O0 c2374o00O0O0OooO0oO = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 1) {
                c2366o00O000oOooO0o = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
            } else if (iOooo0O0 == 2) {
                c2366o00O000oOooO0o2 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
            } else if (iOooo0O0 == 3) {
                c2374o00O0O0OooO0oO = C2376o00O0O0O.OooO0oO(abstractC4798oooOOoo0, c1517e);
            } else if (iOooo0O0 != 4) {
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
            }
        }
        return new C0577Fl(strOooOOoo, c2366o00O000oOooO0o, c2366o00O000oOooO0o2, c2374o00O0O0OooO0oO, zOooOO0O);
    }
}
