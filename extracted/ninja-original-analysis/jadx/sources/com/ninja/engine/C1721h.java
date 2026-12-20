package com.ninja.engine;

import android.graphics.Rect;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1721h {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("id", "layers", "w", "h", "p", "u");
    public static final AbstractC4798oooOOoo0.OooO00o OooO0OO = AbstractC4798oooOOoo0.OooO00o.OooO00o("list");
    public static final AbstractC4798oooOOoo0.OooO00o OooO0Oo = AbstractC4798oooOOoo0.OooO00o.OooO00o("cm", "tm", "dr");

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
                    continue;
                case 1:
                    iOooOOO1 = abstractC4798oooOOoo0.OooOOO0();
                    continue;
                case 2:
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                    continue;
                case 3:
                    fOooOO0o2 = ((float) abstractC4798oooOOoo0.OooOO0o()) - 0.01f;
                    break;
                case 4:
                    fOooOO0o3 = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 5:
                    String[] strArrSplit = abstractC4798oooOOoo0.OooOOoo().split("\\.");
                    if (!C1862jF.OooOO0(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c1517e.OooO00o("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    break;
                case 6:
                    OooO0o0(abstractC4798oooOOoo0, c1517e, arrayList, c4579ooOOoO00);
                    continue;
                case 7:
                    OooO0O0(abstractC4798oooOOoo0, c1517e, map, map2);
                    continue;
                case 8:
                    OooO0Oo(abstractC4798oooOOoo0, map3);
                    continue;
                case 9:
                    OooO0OO(abstractC4798oooOOoo0, c1517e, c2015ku);
                    continue;
                case 10:
                    OooO0o(abstractC4798oooOOoo0, c1517e, arrayList2);
                    continue;
                default:
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                    continue;
            }
            map3 = map3;
            arrayList2 = arrayList2;
        }
        c1517e.OooOo0(new Rect(0, 0, (int) (iOooOOO0 * fOooO0o0), (int) (iOooOOO1 * fOooO0o0)), fOooOO0o, fOooOO0o2, fOooOO0o3, arrayList, c4579ooOOoO00, map, map2, c2015ku, map3, arrayList2);
        return c1517e;
    }

    public static void OooO0O0(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e, Map<String, List<O00O00>> map, Map<String, C2156n> map2) throws IOException {
        abstractC4798oooOOoo0.OooO0O0();
        while (abstractC4798oooOOoo0.OooOO0()) {
            ArrayList arrayList = new ArrayList();
            C4579ooOOoO00 c4579ooOOoO00 = new C4579ooOOoO00();
            abstractC4798oooOOoo0.OooO0OO();
            String strOooOOoo = null;
            String strOooOOoo2 = null;
            String strOooOOoo3 = null;
            int iOooOOO0 = 0;
            int iOooOOO1 = 0;
            while (abstractC4798oooOOoo0.OooOO0()) {
                int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0O0);
                if (iOooo0O0 == 0) {
                    strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                } else if (iOooo0O0 == 1) {
                    abstractC4798oooOOoo0.OooO0O0();
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        O00O00 o00o00OooO00o = O00O0000.OooO00o(abstractC4798oooOOoo0, c1517e);
                        c4579ooOOoO00.OooOo00(o00o00OooO00o.OooO0O0(), o00o00OooO00o);
                        arrayList.add(o00o00OooO00o);
                    }
                    abstractC4798oooOOoo0.OooO0Oo();
                } else if (iOooo0O0 == 2) {
                    iOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
                } else if (iOooo0O0 == 3) {
                    iOooOOO1 = abstractC4798oooOOoo0.OooOOO0();
                } else if (iOooo0O0 == 4) {
                    strOooOOoo2 = abstractC4798oooOOoo0.OooOOoo();
                } else if (iOooo0O0 != 5) {
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                } else {
                    strOooOOoo3 = abstractC4798oooOOoo0.OooOOoo();
                }
            }
            abstractC4798oooOOoo0.OooO0o0();
            if (strOooOOoo2 != null) {
                C2156n c2156n = new C2156n(iOooOOO0, iOooOOO1, strOooOOoo, strOooOOoo2, strOooOOoo3);
                map2.put(c2156n.OooO0o0(), c2156n);
            } else {
                map.put(strOooOOoo, arrayList);
            }
        }
        abstractC4798oooOOoo0.OooO0Oo();
    }

    public static void OooO0OO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e, C2015ku<C4149oo00Oo0o> c2015ku) throws IOException {
        abstractC4798oooOOoo0.OooO0O0();
        while (abstractC4798oooOOoo0.OooOO0()) {
            C4149oo00Oo0o c4149oo00Oo0oOooO00o = C4144oo00Oo.OooO00o(abstractC4798oooOOoo0, c1517e);
            c2015ku.OooOo0(c4149oo00Oo0oOooO00o.hashCode(), c4149oo00Oo0oOooO00o);
        }
        abstractC4798oooOOoo0.OooO0Oo();
    }

    public static void OooO0Oo(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, Map<String, C4143oo00OOoo> map) throws IOException {
        abstractC4798oooOOoo0.OooO0OO();
        while (abstractC4798oooOOoo0.OooOO0()) {
            if (abstractC4798oooOOoo0.Oooo0O0(OooO0OO) != 0) {
                abstractC4798oooOOoo0.Oooo0OO();
                abstractC4798oooOOoo0.OoooO0O();
            } else {
                abstractC4798oooOOoo0.OooO0O0();
                while (abstractC4798oooOOoo0.OooOO0()) {
                    C4143oo00OOoo c4143oo00OOooOooO00o = C4151oo00OoO0.OooO00o(abstractC4798oooOOoo0);
                    map.put(c4143oo00OOooOooO00o.OooO0OO(), c4143oo00OOooOooO00o);
                }
                abstractC4798oooOOoo0.OooO0Oo();
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
    }

    public static void OooO0o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e, List<T0> list) throws IOException {
        abstractC4798oooOOoo0.OooO0O0();
        while (abstractC4798oooOOoo0.OooOO0()) {
            abstractC4798oooOOoo0.OooO0OO();
            float fOooOO0o = 0.0f;
            String strOooOOoo = null;
            float fOooOO0o2 = 0.0f;
            while (abstractC4798oooOOoo0.OooOO0()) {
                int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0Oo);
                if (iOooo0O0 == 0) {
                    strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                } else if (iOooo0O0 == 1) {
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                } else if (iOooo0O0 != 2) {
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                } else {
                    fOooOO0o2 = (float) abstractC4798oooOOoo0.OooOO0o();
                }
            }
            abstractC4798oooOOoo0.OooO0o0();
            list.add(new T0(strOooOOoo, fOooOO0o, fOooOO0o2));
        }
        abstractC4798oooOOoo0.OooO0Oo();
    }

    public static void OooO0o0(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e, List<O00O00> list, C4579ooOOoO00<O00O00> c4579ooOOoO00) throws IOException {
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
