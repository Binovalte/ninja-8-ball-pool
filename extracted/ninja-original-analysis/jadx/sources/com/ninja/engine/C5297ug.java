package com.ninja.engine;

import android.graphics.PointF;
import androidx.appcompat.widget.SearchView;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5297ug {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd");

    public static C5239tg OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        String strOooOOoo = null;
        C5239tg.OooO00o oooO00oOooO0OO = null;
        C2366o00O000o c2366o00O000oOooO0o = null;
        InterfaceC2377o00O0O0o<PointF, PointF> interfaceC2377o00O0O0oOooO0O0 = null;
        C2366o00O000o c2366o00O000oOooO0o2 = null;
        C2366o00O000o c2366o00O000oOooO0o0 = null;
        C2366o00O000o c2366o00O000oOooO0o1 = null;
        C2366o00O000o c2366o00O000oOooO0o3 = null;
        C2366o00O000o c2366o00O000oOooO0o4 = null;
        boolean zOooOO0O = false;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO00o)) {
                case 0:
                    strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                    break;
                case 1:
                    oooO00oOooO0OO = C5239tg.OooO00o.OooO0OO(abstractC4798oooOOoo0.OooOOO0());
                    break;
                case 2:
                    c2366o00O000oOooO0o = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
                    break;
                case 3:
                    interfaceC2377o00O0O0oOooO0O0 = C2368o00O00OO.OooO0O0(abstractC4798oooOOoo0, c1517e);
                    break;
                case 4:
                    c2366o00O000oOooO0o2 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
                    break;
                case 5:
                    c2366o00O000oOooO0o1 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
                    break;
                case 6:
                    c2366o00O000oOooO0o4 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
                    break;
                case 7:
                    c2366o00O000oOooO0o0 = C2379o00O0OO0.OooO0o0(abstractC4798oooOOoo0, c1517e);
                    break;
                case 8:
                    c2366o00O000oOooO0o3 = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
                    break;
                case 9:
                    zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
                    break;
                default:
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        return new C5239tg(strOooOOoo, oooO00oOooO0OO, c2366o00O000oOooO0o, interfaceC2377o00O0O0oOooO0O0, c2366o00O000oOooO0o2, c2366o00O000oOooO0o0, c2366o00O000oOooO0o1, c2366o00O000oOooO0o3, c2366o00O000oOooO0o4, zOooOO0O);
    }
}
