package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C0961Po {
    public static final double OooO00o = 48.0d;
    public static final double OooO0O0 = 0.7d;
    public static final double OooO0OO = 0.3d;
    public static final double OooO0Oo = 0.1d;
    public static final double OooO0o = 0.01d;
    public static final double OooO0o0 = 5.0d;
    public static final int OooO0oO = -12417548;
    public static final int OooO0oo = 4;

    /* JADX INFO: renamed from: com.ninja.engine.Po$OooO00o */
    public static class OooO00o implements Comparator<OooO0O0> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(OooO0O0 oooO0O0, OooO0O0 oooO0O1) {
            return Double.compare(oooO0O1.OooO0O0, oooO0O0.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Po$OooO0O0 */
    public static class OooO0O0 {
        public final C4432ooO0O000 OooO00o;
        public final double OooO0O0;

        public OooO0O0(C4432ooO0O000 c4432ooO0O000, double d) {
            this.OooO00o = c4432ooO0O000;
            this.OooO0O0 = d;
        }
    }

    public static List<Integer> OooO00o(Map<Integer, Integer> map) {
        return OooO0Oo(map, 4, OooO0oO, true);
    }

    public static List<Integer> OooO0O0(Map<Integer, Integer> map, int i) {
        return OooO0Oo(map, i, OooO0oO, true);
    }

    public static List<Integer> OooO0OO(Map<Integer, Integer> map, int i, int i2) {
        return OooO0Oo(map, i, i2, true);
    }

    public static List<Integer> OooO0Oo(Map<Integer, Integer> map, int i, int i2, boolean z) {
        ArrayList<C4432ooO0O000> arrayList = new ArrayList();
        int[] iArr = new int[360];
        double d = 0.0d;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            C4432ooO0O000 c4432ooO0O000OooO0O0 = C4432ooO0O000.OooO0O0(entry.getKey().intValue());
            arrayList.add(c4432ooO0O000OooO0O0);
            int iFloor = (int) Math.floor(c4432ooO0O000OooO0O0.OooO0Oo());
            int iIntValue = entry.getValue().intValue();
            iArr[iFloor] = iArr[iFloor] + iIntValue;
            d += (double) iIntValue;
        }
        double[] dArr = new double[360];
        for (int i3 = 0; i3 < 360; i3++) {
            double d2 = ((double) iArr[i3]) / d;
            for (int i4 = i3 - 14; i4 < i3 + 16; i4++) {
                int iOooO0oo = C5585z5.OooO0oo(i4);
                dArr[iOooO0oo] = dArr[iOooO0oo] + d2;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (C4432ooO0O000 c4432ooO0O000 : arrayList) {
            double d3 = dArr[C5585z5.OooO0oo((int) Math.round(c4432ooO0O000.OooO0Oo()))];
            if (!z || (c4432ooO0O000.OooO0OO() >= 5.0d && d3 > 0.01d)) {
                arrayList2.add(new OooO0O0(c4432ooO0O000, (d3 * 100.0d * 0.7d) + ((c4432ooO0O000.OooO0OO() - 48.0d) * (c4432ooO0O000.OooO0OO() < 48.0d ? 0.1d : 0.3d))));
            }
        }
        Collections.sort(arrayList2, new OooO00o());
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 90; i5 >= 15; i5--) {
            arrayList3.clear();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C4432ooO0O000 c4432ooO0O001 = ((OooO0O0) it.next()).OooO00o;
                Iterator it2 = arrayList3.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList3.add(c4432ooO0O001);
                        break;
                    }
                } while (C5585z5.OooO0OO(c4432ooO0O001.OooO0Oo(), ((C4432ooO0O000) it2.next()).OooO0Oo()) >= i5);
                if (arrayList3.size() >= i) {
                    break;
                }
            }
            if (arrayList3.size() >= i) {
                break;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (arrayList3.isEmpty()) {
            arrayList4.add(Integer.valueOf(i2));
            return arrayList4;
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(Integer.valueOf(((C4432ooO0O000) it3.next()).OooOO0O()));
        }
        return arrayList4;
    }
}
