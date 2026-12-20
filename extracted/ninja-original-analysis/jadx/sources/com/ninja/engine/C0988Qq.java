package com.ninja.engine;

import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.Qq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0988Qq {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "hd", "it");

    public static C0963Pq OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strOooOOoo = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO00o);
            if (iOooo0O0 == 0) {
                strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
            } else if (iOooo0O0 == 1) {
                zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
            } else if (iOooo0O0 != 2) {
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                abstractC4798oooOOoo0.OooO0O0();
                while (abstractC4798oooOOoo0.OooOO0()) {
                    InterfaceC4563ooOOOoo0 interfaceC4563ooOOOoo0OooO00o = oO0O0O0o.OooO00o(abstractC4798oooOOoo0, c1517e);
                    if (interfaceC4563ooOOOoo0OooO00o != null) {
                        arrayList.add(interfaceC4563ooOOOoo0OooO00o);
                    }
                }
                abstractC4798oooOOoo0.OooO0Oo();
            }
        }
        return new C0963Pq(strOooOOoo, arrayList, zOooOO0O);
    }
}
