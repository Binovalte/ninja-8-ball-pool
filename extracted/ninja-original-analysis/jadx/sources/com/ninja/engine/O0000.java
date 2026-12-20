package com.ninja.engine;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class O0000 {
    public static AbstractC4798oooOOoo0.OooO00o OooO00o = AbstractC4798oooOOoo0.OooO00o.OooO00o("k");

    public static <T> List<O0<T>> OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e, float f, AF<T> af, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.STRING) {
            c1517e.OooO00o("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC4798oooOOoo0.OooO0OO();
        while (abstractC4798oooOOoo0.OooOO0()) {
            if (abstractC4798oooOOoo0.Oooo0O0(OooO00o) != 0) {
                abstractC4798oooOOoo0.OoooO0O();
            } else if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY) {
                abstractC4798oooOOoo0.OooO0O0();
                if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.NUMBER) {
                    arrayList.add(O000.OooO0OO(abstractC4798oooOOoo0, c1517e, f, af, false, z));
                } else {
                    while (abstractC4798oooOOoo0.OooOO0()) {
                        arrayList.add(O000.OooO0OO(abstractC4798oooOOoo0, c1517e, f, af, true, z));
                    }
                }
                abstractC4798oooOOoo0.OooO0Oo();
            } else {
                arrayList.add(O000.OooO0OO(abstractC4798oooOOoo0, c1517e, f, af, false, z));
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        OooO0O0(arrayList);
        return arrayList;
    }

    public static <T> void OooO0O0(List<? extends O0<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            O0<T> o0 = list.get(i2);
            i2++;
            O0<T> o1 = list.get(i2);
            o0.OooO0oo = Float.valueOf(o1.OooO0oO);
            if (o0.OooO0OO == null && (t = o1.OooO0O0) != null) {
                o0.OooO0OO = t;
                if (o0 instanceof C0619Hd) {
                    ((C0619Hd) o0).OooO();
                }
            }
        }
        O0<T> o2 = list.get(i);
        if ((o2.OooO0O0 == null || o2.OooO0OO == null) && list.size() > 1) {
            list.remove(o2);
        }
    }
}
