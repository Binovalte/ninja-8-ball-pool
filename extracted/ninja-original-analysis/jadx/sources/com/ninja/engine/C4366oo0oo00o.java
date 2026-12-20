package com.ninja.engine;

import android.graphics.Path;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4366oo0oo00o {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "g", "o", "t", "s", "e", "r", "hd");
    public static final AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("p", "k");

    public static C4363oo0oo00 OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        C2367o00O00O c2367o00O00OOooO0oo = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strOooOOoo = null;
        EnumC4369oo0oo0Oo enumC4369oo0oo0Oo = null;
        C2363o00O00 c2363o00O00OooO0oO = null;
        C2369o00O00Oo c2369o00O00OoOooO = null;
        C2369o00O00Oo c2369o00O00OoOooO2 = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO00o)) {
                case 0:
                    strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                    break;
                case 1:
                    abstractC4798oooOOoo0.OooO0OO();
                    int iOooOOO0 = -1;
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0O0);
                        if (iOooo0O0 == 0) {
                            iOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
                        } else if (iOooo0O0 != 1) {
                            abstractC4798oooOOoo0.Oooo0OO();
                            abstractC4798oooOOoo0.OoooO0O();
                        } else {
                            c2363o00O00OooO0oO = C2379o00O0OO0.OooO0oO(abstractC4798oooOOoo0, c1517e, iOooOOO0);
                        }
                    }
                    abstractC4798oooOOoo0.OooO0o0();
                    break;
                case 2:
                    c2367o00O00OOooO0oo = C2379o00O0OO0.OooO0oo(abstractC4798oooOOoo0, c1517e);
                    break;
                case 3:
                    enumC4369oo0oo0Oo = abstractC4798oooOOoo0.OooOOO0() == 1 ? EnumC4369oo0oo0Oo.LINEAR : EnumC4369oo0oo0Oo.RADIAL;
                    break;
                case 4:
                    c2369o00O00OoOooO = C2379o00O0OO0.OooO(abstractC4798oooOOoo0, c1517e);
                    break;
                case 5:
                    c2369o00O00OoOooO2 = C2379o00O0OO0.OooO(abstractC4798oooOOoo0, c1517e);
                    break;
                case 6:
                    fillType = abstractC4798oooOOoo0.OooOOO0() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
                    break;
                default:
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        return new C4363oo0oo00(strOooOOoo, enumC4369oo0oo0Oo, fillType, c2363o00O00OooO0oO, c2367o00O00OOooO0oo == null ? new C2367o00O00O(Collections.singletonList(new O0(100))) : c2367o00O00OOooO0oo, c2369o00O00OoOooO, c2369o00O00OoOooO2, null, null, zOooOO0O);
    }
}
