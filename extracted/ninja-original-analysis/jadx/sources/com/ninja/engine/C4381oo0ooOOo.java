package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4381oo0ooOOo {
    public static final boolean OooO00o = false;
    public static final boolean OooO0O0 = false;
    public static final boolean OooO0OO = true;

    public static DI OooO00o(C3243oO00oOO0 c3243oO00oOO0, int i, ArrayList<DI> arrayList, DI di) {
        C3801oOo00ooO c3801oOo00ooO;
        int iO000ooO0;
        int i2 = i == 0 ? c3243oO00oOO0.o0000oO : c3243oO00oOO0.o0000O0;
        if (i2 != -1 && (di == null || i2 != di.OooO0o())) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                DI di2 = arrayList.get(i3);
                if (di2.OooO0o() == i2) {
                    if (di != null) {
                        di.OooOOO0(i, di2);
                        arrayList.remove(di);
                    }
                    di = di2;
                    break;
                }
            }
        } else if (i2 != -1) {
            return di;
        }
        if (di == null) {
            if ((c3243oO00oOO0 instanceof C4447ooO0OOO0) && (iO000ooO0 = ((C4447ooO0OOO0) c3243oO00oOO0).o000ooO0(i)) != -1) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    DI di3 = arrayList.get(i4);
                    if (di3.OooO0o() == iO000ooO0) {
                        di = di3;
                        break;
                    }
                }
            }
            if (di == null) {
                di = new DI(i);
            }
            arrayList.add(di);
        }
        if (di.OooO00o(c3243oO00oOO0)) {
            if (c3243oO00oOO0 instanceof C4394oo0oooOO) {
                C4394oo0oooOO c4394oo0oooOO = (C4394oo0oooOO) c3243oO00oOO0;
                c4394oo0oooOO.o000ooO0().OooO0Oo(c4394oo0oooOO.o000ooOO() == 0 ? 1 : 0, arrayList, di);
            }
            int iOooO0o = di.OooO0o();
            if (i == 0) {
                c3243oO00oOO0.o0000oO = iOooO0o;
                c3243oO00oOO0.OoooO00.OooO0Oo(i, arrayList, di);
                c3801oOo00ooO = c3243oO00oOO0.OoooO0O;
            } else {
                c3243oO00oOO0.o0000O0 = iOooO0o;
                c3243oO00oOO0.OoooO0.OooO0Oo(i, arrayList, di);
                c3243oO00oOO0.OoooOO0.OooO0Oo(i, arrayList, di);
                c3801oOo00ooO = c3243oO00oOO0.OoooO;
            }
            c3801oOo00ooO.OooO0Oo(i, arrayList, di);
            c3243oO00oOO0.OoooOOo.OooO0Oo(i, arrayList, di);
        }
        return di;
    }

    public static DI OooO0O0(ArrayList<DI> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            DI di = arrayList.get(i2);
            if (i == di.OooO0o()) {
                return di;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0350  */
    public static boolean OooO0OO(C3242oO00oOO c3242oO00oOO, C2776o0OOoooO.OooO0O0 oooO0O0) {
        DI di;
        DI di2;
        Object obj;
        ArrayList<C3243oO00oOO0> arrayListO000ooO0 = c3242oO00oOO.o000ooO0();
        int size = arrayListO000ooO0.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C3243oO00oOO0 c3243oO00oOO0 = arrayListO000ooO0.get(i2);
            if (!OooO0Oo(c3242oO00oOO.Oooo00o(), c3242oO00oOO.Ooooooo(), c3243oO00oOO0.Oooo00o(), c3243oO00oOO0.Ooooooo()) || (c3243oO00oOO0 instanceof C4067oo000oO0)) {
                return false;
            }
        }
        C5450x6 c5450x6 = c3242oO00oOO.o000OOO;
        if (c5450x6 != null) {
            c5450x6.Oooo0o0++;
        }
        int i3 = 0;
        ArrayList arrayList = null;
        ArrayList<C4447ooO0OOO0> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<C4447ooO0OOO0> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i3 < size) {
            C3243oO00oOO0 c3243oO00oOO1 = arrayListO000ooO0.get(i3);
            if (!OooO0Oo(c3242oO00oOO.Oooo00o(), c3242oO00oOO.Ooooooo(), c3243oO00oOO1.Oooo00o(), c3243oO00oOO1.Ooooooo())) {
                C3242oO00oOO.o00O0Oo0(i, c3243oO00oOO1, oooO0O0, c3242oO00oOO.o000oOoo, C2776o0OOoooO.OooO00o.OooOO0O);
            }
            boolean z = c3243oO00oOO1 instanceof C4394oo0oooOO;
            if (z) {
                C4394oo0oooOO c4394oo0oooOO = (C4394oo0oooOO) c3243oO00oOO1;
                if (c4394oo0oooOO.o000ooOO() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(c4394oo0oooOO);
                }
                if (c4394oo0oooOO.o000ooOO() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c4394oo0oooOO);
                }
            }
            if (c3243oO00oOO1 instanceof C4447ooO0OOO0) {
                if (c3243oO00oOO1 instanceof C2673o0O0oOoo) {
                    C2673o0O0oOoo c2673o0O0oOoo = (C2673o0O0oOoo) c3243oO00oOO1;
                    if (c2673o0O0oOoo.o000oooo() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c2673o0O0oOoo);
                    }
                    int iO000oooo = c2673o0O0oOoo.o000oooo();
                    obj = c2673o0O0oOoo;
                    if (iO000oooo == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            obj = c2673o0O0oOoo;
                        }
                    }
                } else {
                    C4447ooO0OOO0 c4447ooO0OOO0 = (C4447ooO0OOO0) c3243oO00oOO1;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(c4447ooO0OOO0);
                    obj = c4447ooO0OOO0;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        obj = c4447ooO0OOO0;
                    }
                }
                arrayList4.add(obj);
            }
            if (c3243oO00oOO1.OoooO00.OooO0o == null && c3243oO00oOO1.OoooO0O.OooO0o == null && !z && !(c3243oO00oOO1 instanceof C2673o0O0oOoo)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(c3243oO00oOO1);
            }
            if (c3243oO00oOO1.OoooO0.OooO0o == null && c3243oO00oOO1.OoooO.OooO0o == null && c3243oO00oOO1.OoooOO0.OooO0o == null && !z && !(c3243oO00oOO1 instanceof C2673o0O0oOoo)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(c3243oO00oOO1);
            }
            i3++;
            i = 0;
        }
        ArrayList<DI> arrayList7 = new ArrayList<>();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                OooO00o((C4394oo0oooOO) it.next(), 0, arrayList7, null);
            }
        }
        int i4 = 0;
        DI di3 = null;
        if (arrayList2 != null) {
            for (C4447ooO0OOO0 c4447ooO0OOO1 : arrayList2) {
                DI diOooO00o = OooO00o(c4447ooO0OOO1, i4, arrayList7, di3);
                c4447ooO0OOO1.o000oo(arrayList7, i4, diOooO00o);
                diOooO00o.OooO0OO(arrayList7);
                i4 = 0;
                di3 = null;
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.LEFT);
        if (c3801oOo00ooOOooOOo.OooO0o0() != null) {
            Iterator<C3801oOo00ooO> it2 = c3801oOo00ooOOooOOo.OooO0o0().iterator();
            while (it2.hasNext()) {
                OooO00o(it2.next().OooO0Oo, 0, arrayList7, null);
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo2 = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.RIGHT);
        if (c3801oOo00ooOOooOOo2.OooO0o0() != null) {
            Iterator<C3801oOo00ooO> it3 = c3801oOo00ooOOooOOo2.OooO0o0().iterator();
            while (it3.hasNext()) {
                OooO00o(it3.next().OooO0Oo, 0, arrayList7, null);
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo3 = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.CENTER);
        if (c3801oOo00ooOOooOOo3.OooO0o0() != null) {
            Iterator<C3801oOo00ooO> it4 = c3801oOo00ooOOooOOo3.OooO0o0().iterator();
            while (it4.hasNext()) {
                OooO00o(it4.next().OooO0Oo, 0, arrayList7, null);
            }
        }
        DI di4 = null;
        if (arrayList5 != null) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                OooO00o((C3243oO00oOO0) it5.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                OooO00o((C4394oo0oooOO) it6.next(), 1, arrayList7, null);
            }
        }
        int i5 = 1;
        if (arrayList4 != null) {
            for (C4447ooO0OOO0 c4447ooO0OOO2 : arrayList4) {
                DI diOooO00o2 = OooO00o(c4447ooO0OOO2, i5, arrayList7, di4);
                c4447ooO0OOO2.o000oo(arrayList7, i5, diOooO00o2);
                diOooO00o2.OooO0OO(arrayList7);
                i5 = 1;
                di4 = null;
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo4 = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.TOP);
        if (c3801oOo00ooOOooOOo4.OooO0o0() != null) {
            Iterator<C3801oOo00ooO> it7 = c3801oOo00ooOOooOOo4.OooO0o0().iterator();
            while (it7.hasNext()) {
                OooO00o(it7.next().OooO0Oo, 1, arrayList7, null);
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo5 = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.BASELINE);
        if (c3801oOo00ooOOooOOo5.OooO0o0() != null) {
            Iterator<C3801oOo00ooO> it8 = c3801oOo00ooOOooOOo5.OooO0o0().iterator();
            while (it8.hasNext()) {
                OooO00o(it8.next().OooO0Oo, 1, arrayList7, null);
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo6 = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.BOTTOM);
        if (c3801oOo00ooOOooOOo6.OooO0o0() != null) {
            Iterator<C3801oOo00ooO> it9 = c3801oOo00ooOOooOOo6.OooO0o0().iterator();
            while (it9.hasNext()) {
                OooO00o(it9.next().OooO0Oo, 1, arrayList7, null);
            }
        }
        C3801oOo00ooO c3801oOo00ooOOooOOo7 = c3242oO00oOO.OooOOo(C3801oOo00ooO.OooO00o.CENTER);
        if (c3801oOo00ooOOooOOo7.OooO0o0() != null) {
            Iterator<C3801oOo00ooO> it10 = c3801oOo00ooOOooOOo7.OooO0o0().iterator();
            while (it10.hasNext()) {
                OooO00o(it10.next().OooO0Oo, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                OooO00o((C3243oO00oOO0) it11.next(), 1, arrayList7, null);
            }
        }
        for (int i6 = 0; i6 < size; i6++) {
            C3243oO00oOO0 c3243oO00oOO2 = arrayListO000ooO0.get(i6);
            if (c3243oO00oOO2.o0000O00()) {
                DI diOooO0O0 = OooO0O0(arrayList7, c3243oO00oOO2.o0000oO);
                DI diOooO0O1 = OooO0O0(arrayList7, c3243oO00oOO2.o0000O0);
                if (diOooO0O0 != null && diOooO0O1 != null) {
                    diOooO0O0.OooOOO0(0, diOooO0O1);
                    diOooO0O1.OooOOOO(2);
                    arrayList7.remove(diOooO0O0);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (c3242oO00oOO.Oooo00o() == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) {
            di = null;
            int i7 = 0;
            for (DI di5 : arrayList7) {
                if (di5.OooO0oO() != 1) {
                    di5.OooOOO(false);
                    int iOooOO0o = di5.OooOO0o(c3242oO00oOO.o00O0O00(), 0);
                    if (iOooOO0o > i7) {
                        di = di5;
                        i7 = iOooOO0o;
                    }
                }
            }
            if (di != null) {
                c3242oO00oOO.o000OO00(C3243oO00oOO0.OooO0O0.FIXED);
                c3242oO00oOO.o000o0o(i7);
                di.OooOOO(true);
            } else {
                di = null;
            }
        } else {
            di = null;
        }
        if (c3242oO00oOO.Ooooooo() == C3243oO00oOO0.OooO0O0.WRAP_CONTENT) {
            DI di6 = null;
            int i8 = 0;
            for (DI di7 : arrayList7) {
                if (di7.OooO0oO() != 0) {
                    di7.OooOOO(false);
                    int iOooOO0o2 = di7.OooOO0o(c3242oO00oOO.o00O0O00(), 1);
                    if (iOooOO0o2 > i8) {
                        di6 = di7;
                        i8 = iOooOO0o2;
                    }
                }
            }
            if (di6 != null) {
                c3242oO00oOO.o000o0O(C3243oO00oOO0.OooO0O0.FIXED);
                c3242oO00oOO.o000O0O0(i8);
                di6.OooOOO(true);
                di2 = di6;
            }
            return di == null || di2 != null;
        }
        di2 = null;
        if (di == null) {
        }
    }

    public static boolean OooO0Oo(C3243oO00oOO0.OooO0O0 oooO0O0, C3243oO00oOO0.OooO0O0 oooO0O1, C3243oO00oOO0.OooO0O0 oooO0O2, C3243oO00oOO0.OooO0O0 oooO0O3) {
        C3243oO00oOO0.OooO0O0 oooO0O4;
        C3243oO00oOO0.OooO0O0 oooO0O5;
        C3243oO00oOO0.OooO0O0 oooO0O6 = C3243oO00oOO0.OooO0O0.FIXED;
        return (oooO0O2 == oooO0O6 || oooO0O2 == (oooO0O5 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT) || (oooO0O2 == C3243oO00oOO0.OooO0O0.MATCH_PARENT && oooO0O0 != oooO0O5)) || (oooO0O3 == oooO0O6 || oooO0O3 == (oooO0O4 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT) || (oooO0O3 == C3243oO00oOO0.OooO0O0.MATCH_PARENT && oooO0O1 != oooO0O4));
    }
}
