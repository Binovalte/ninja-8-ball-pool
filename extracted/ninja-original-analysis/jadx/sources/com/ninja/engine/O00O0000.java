package com.ninja.engine;

import android.graphics.Color;
import android.graphics.Rect;
import androidx.appcompat.widget.SearchView;
import com.app.framework.utils.ShellUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class O00O0000 {
    public static final AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0, "ind", "refId", "ty", androidx.constraintlayout.widget.OooO0o.o000o00o, "sw", ShellUtils.COMMAND_SH, "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");
    public static final AbstractC4798oooOOoo0.OooO00o OooO0O0 = AbstractC4798oooOOoo0.OooO00o.OooO00o(C1445d.Oooo0oo, C5236td.OooO00o);
    public static final AbstractC4798oooOOoo0.OooO00o OooO0OO = AbstractC4798oooOOoo0.OooO00o.OooO00o(SearchView.o0000O0);

    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[O00O00.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[O00O00.OooO0O0.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[O00O00.OooO0O0.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static O00O00 OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e) throws IOException {
        ArrayList arrayList;
        StringBuilder sb;
        String str;
        O00O00.OooO0O0 oooO0O0 = O00O00.OooO0O0.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        abstractC4798oooOOoo0.OooO0OO();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        O00O00.OooO0O0 oooO0O1 = oooO0O0;
        String strOooOOoo = "UNSET";
        String strOooOOoo2 = null;
        C2374o00O0O0 c2374o00O0O0OooO0oO = null;
        C4158oo00o c4158oo00oOooO0Oo = null;
        C2362o00O0 c2362o00O0OooO00o = null;
        C2366o00O000o c2366o00O000oOooO0o = null;
        long jOooOOO0 = 0;
        long jOooOOO1 = -1;
        float fOooOO0o = 0.0f;
        float fOooOO0o2 = 0.0f;
        int iOooOOO0 = 0;
        int iOooOOO1 = 0;
        int color = 0;
        float fOooOO0o3 = 1.0f;
        float fOooOO0o4 = 0.0f;
        int iOooOOO2 = 0;
        int iOooOOO3 = 0;
        boolean zOooOO0O = false;
        String strOooOOoo3 = null;
        O00O00.OooO00o oooO00o = null;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO00o)) {
                case 0:
                    strOooOOoo = abstractC4798oooOOoo0.OooOOoo();
                    break;
                case 1:
                    jOooOOO0 = abstractC4798oooOOoo0.OooOOO0();
                    break;
                case 2:
                    strOooOOoo2 = abstractC4798oooOOoo0.OooOOoo();
                    break;
                case 3:
                    int iOooOOO4 = abstractC4798oooOOoo0.OooOOO0();
                    oooO00o = O00O00.OooO00o.UNKNOWN;
                    if (iOooOOO4 < oooO00o.ordinal()) {
                        oooO00o = O00O00.OooO00o.values()[iOooOOO4];
                    }
                    break;
                case 4:
                    jOooOOO1 = abstractC4798oooOOoo0.OooOOO0();
                    break;
                case 5:
                    iOooOOO0 = (int) (abstractC4798oooOOoo0.OooOOO0() * C1862jF.OooO0o0());
                    break;
                case 6:
                    iOooOOO1 = (int) (abstractC4798oooOOoo0.OooOOO0() * C1862jF.OooO0o0());
                    break;
                case 7:
                    color = Color.parseColor(abstractC4798oooOOoo0.OooOOoo());
                    break;
                case 8:
                    c2374o00O0O0OooO0oO = C2376o00O0O0O.OooO0oO(abstractC4798oooOOoo0, c1517e);
                    break;
                case 9:
                    int iOooOOO5 = abstractC4798oooOOoo0.OooOOO0();
                    if (iOooOOO5 < O00O00.OooO0O0.values().length) {
                        oooO0O1 = O00O00.OooO0O0.values()[iOooOOO5];
                        int i = OooO00o.OooO00o[oooO0O1.ordinal()];
                        if (i != 1) {
                            str = i == 2 ? "Unsupported matte type: Luma Inverted" : "Unsupported matte type: Luma";
                            c1517e.OooOo00(1);
                            break;
                        }
                        c1517e.OooO00o(str);
                        c1517e.OooOo00(1);
                    } else {
                        sb = new StringBuilder();
                        sb.append("Unsupported matte type: ");
                        sb.append(iOooOOO5);
                        c1517e.OooO00o(sb.toString());
                    }
                    break;
                case 10:
                    abstractC4798oooOOoo0.OooO0O0();
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        arrayList2.add(Z0.OooO00o(abstractC4798oooOOoo0, c1517e));
                    }
                    c1517e.OooOo00(arrayList2.size());
                    abstractC4798oooOOoo0.OooO0Oo();
                    break;
                case 11:
                    abstractC4798oooOOoo0.OooO0O0();
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        InterfaceC4563ooOOOoo0 interfaceC4563ooOOOoo0OooO00o = oO0O0O0o.OooO00o(abstractC4798oooOOoo0, c1517e);
                        if (interfaceC4563ooOOOoo0OooO00o != null) {
                            arrayList3.add(interfaceC4563ooOOOoo0OooO00o);
                        }
                    }
                    abstractC4798oooOOoo0.OooO0Oo();
                    break;
                case 12:
                    abstractC4798oooOOoo0.OooO0OO();
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0O0);
                        if (iOooo0O0 == 0) {
                            c4158oo00oOooO0Oo = C2379o00O0OO0.OooO0Oo(abstractC4798oooOOoo0, c1517e);
                        } else if (iOooo0O0 != 1) {
                            abstractC4798oooOOoo0.Oooo0OO();
                            abstractC4798oooOOoo0.OoooO0O();
                        } else {
                            abstractC4798oooOOoo0.OooO0O0();
                            if (abstractC4798oooOOoo0.OooOO0()) {
                                c2362o00O0OooO00o = C2375o00O0O00.OooO00o(abstractC4798oooOOoo0, c1517e);
                            }
                            while (abstractC4798oooOOoo0.OooOO0()) {
                                abstractC4798oooOOoo0.OoooO0O();
                            }
                            abstractC4798oooOOoo0.OooO0Oo();
                        }
                    }
                    abstractC4798oooOOoo0.OooO0o0();
                    break;
                case 13:
                    abstractC4798oooOOoo0.OooO0O0();
                    ArrayList arrayList4 = new ArrayList();
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        abstractC4798oooOOoo0.OooO0OO();
                        while (abstractC4798oooOOoo0.OooOO0()) {
                            if (abstractC4798oooOOoo0.Oooo0O0(OooO0OO) != 0) {
                                abstractC4798oooOOoo0.Oooo0OO();
                                abstractC4798oooOOoo0.OoooO0O();
                            } else {
                                arrayList4.add(abstractC4798oooOOoo0.OooOOoo());
                            }
                        }
                        abstractC4798oooOOoo0.OooO0o0();
                    }
                    abstractC4798oooOOoo0.OooO0Oo();
                    sb = new StringBuilder();
                    sb.append("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ");
                    sb.append(arrayList4);
                    c1517e.OooO00o(sb.toString());
                    break;
                case 14:
                    fOooOO0o3 = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 15:
                    fOooOO0o4 = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 16:
                    iOooOOO2 = (int) (abstractC4798oooOOoo0.OooOOO0() * C1862jF.OooO0o0());
                    break;
                case 17:
                    iOooOOO3 = (int) (abstractC4798oooOOoo0.OooOOO0() * C1862jF.OooO0o0());
                    break;
                case 18:
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 19:
                    fOooOO0o2 = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 20:
                    c2366o00O000oOooO0o = C2379o00O0OO0.OooO0o(abstractC4798oooOOoo0, c1517e, false);
                    break;
                case 21:
                    strOooOOoo3 = abstractC4798oooOOoo0.OooOOoo();
                    break;
                case 22:
                    zOooOO0O = abstractC4798oooOOoo0.OooOO0O();
                    break;
                default:
                    abstractC4798oooOOoo0.Oooo0OO();
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        float f = fOooOO0o / fOooOO0o3;
        float fOooO0o = fOooOO0o2 / fOooOO0o3;
        ArrayList arrayList5 = new ArrayList();
        if (f > 0.0f) {
            arrayList = arrayList5;
            arrayList.add(new O0(c1517e, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(f)));
        } else {
            arrayList = arrayList5;
        }
        if (fOooO0o <= 0.0f) {
            fOooO0o = c1517e.OooO0o();
        }
        arrayList.add(new O0(c1517e, fValueOf, fValueOf, null, f, Float.valueOf(fOooO0o)));
        arrayList.add(new O0(c1517e, fValueOf2, fValueOf2, null, fOooO0o, Float.valueOf(Float.MAX_VALUE)));
        if (strOooOOoo.endsWith(".ai") || "ai".equals(strOooOOoo3)) {
            c1517e.OooO00o("Convert your Illustrator layers to shape layers.");
        }
        return new O00O00(arrayList3, c1517e, strOooOOoo, jOooOOO0, oooO00o, jOooOOO1, strOooOOoo2, arrayList2, c2374o00O0O0OooO0oO, iOooOOO0, iOooOOO1, color, fOooOO0o3, fOooOO0o4, iOooOOO2, iOooOOO3, c4158oo00oOooO0Oo, c2362o00O0OooO00o, arrayList, oooO0O1, c2366o00O000oOooO0o, zOooOO0O);
    }

    public static O00O00 OooO0O0(C1517e c1517e) {
        Rect rectOooO0O0 = c1517e.OooO0O0();
        return new O00O00(Collections.emptyList(), c1517e, "__container", -1L, O00O00.OooO00o.PRE_COMP, -1L, null, Collections.emptyList(), new C2374o00O0O0(), 0, 0, 0, 0.0f, 0.0f, rectOooO0O0.width(), rectOooO0O0.height(), null, null, Collections.emptyList(), O00O00.OooO0O0.NONE, null, false);
    }
}
