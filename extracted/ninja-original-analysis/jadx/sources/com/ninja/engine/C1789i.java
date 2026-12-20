package com.ninja.engine;

import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1789i {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    public static C1517e OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0) throws IOException {
        float fOooO0o0 = C1862jF.OooO0o0();
        C4579ooOOoO00<O00O00> c4579ooOOoO00 = new C4579ooOOoO00<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C2015ku<C4149oo00Oo0o> c2015ku = new C2015ku<>();
        C1517e c1517e = new C1517e();
        abstractC4798oooOOoo0.OooO0OO();
        int iOooOOO0 = 0;
        float fOooOO0o = 0.0f;
        float fOooOO0o2 = 0.0f;
        float fOooOO0o3 = 0.0f;
        int iOooOOO1 = 0;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO00o)) {
                case 0:
                    iOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
                    break;
                case 1:
                    iOooOOO1 = abstractC4798oooOOoo0.OooOOO0();
                    break;
                case 2:
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 3:
                    fOooOO0o2 = ((float) abstractC4798oooOOoo0.OooOO0o()) - 0.01f;
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 4:
                    fOooOO0o3 = (float) abstractC4798oooOOoo0.OooOO0o();
                    map3 = map3;
                    arrayList2 = arrayList2;
                    break;
                case 5:
                    String[] strArrSplit = abstractC4798oooOOoo0.OooOOoo().split("\\.");
                    if (!C1862jF.OooOO0(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c1517e.OooO00o("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 6:
                    OooO0O0(abstractC4798oooOOoo0, c1517e, arrayList, c4579ooOOoO00);
                default:
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        c1517e.OooOo0(new Rect(0, 0, (int) (iOooOOO0 * fOooO0o0), (int) (iOooOOO1 * fOooO0o0)), fOooOO0o, fOooOO0o2, fOooOO0o3, arrayList, c4579ooOOoO00, map, map2, c2015ku, map3, arrayList2);
        return c1517e;
    }

    public static void OooO0O0(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e, List<O00O00> list, C4579ooOOoO00<O00O00> c4579ooOOoO00) throws IOException {
        abstractC4798oooOOoo0.OooO0O0();
        int i = 0;
        while (abstractC4798oooOOoo0.OooOO0()) {
            O00O00 o00o00OooO00o = O00O0000.OooO00o(abstractC4798oooOOoo0, c1517e);
            if (o00o00OooO00o.OooO0Oo() == O00O00.OooO00o.IMAGE) {
                i++;
            }
            list.add(o00o00OooO00o);
            c4579ooOOoO00.OooOo00(o00o00OooO00o.OooO0O0(), o00o00OooO00o);
            if (i > 4) {
                C3487oOO00oo0.OooO0o0("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        abstractC4798oooOOoo0.OooO0Oo();
    }
}
