package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.ninja.engine.ly, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C2082ly {
    public final C4432ooO0O000 OooO00o;
    public C4432ooO0O000 OooO0O0;
    public List<C4432ooO0O000> OooO0OO;
    public List<C4432ooO0O000> OooO0Oo;
    public Map<C4432ooO0O000, Double> OooO0o0;

    public C2082ly() {
        throw new UnsupportedOperationException();
    }

    public static boolean OooOO0O(double d, double d2, double d3) {
        if (d2 < d3) {
            return d2 <= d && d <= d3;
        }
        return d2 <= d || d <= d3;
    }

    public static double OooOOO0(C4432ooO0O000 c4432ooO0O000) {
        double[] dArrOooOO0o = C3171oO000o.OooOO0o(c4432ooO0O000.OooOO0O());
        return ((Math.pow(Math.hypot(dArrOooOO0o[1], dArrOooOO0o[2]), 1.07d) * 0.02d) * Math.cos(Math.toRadians(C5585z5.OooO0oO(C5585z5.OooO0oO(Math.toDegrees(Math.atan2(dArrOooOO0o[2], dArrOooOO0o[1]))) - 50.0d)))) - 0.5d;
    }

    public final Map<C4432ooO0O000, Double> OooO() {
        Map<C4432ooO0O000, Double> map = this.OooO0o0;
        if (map != null) {
            return map;
        }
        ArrayList<C4432ooO0O000> arrayList = new ArrayList(OooO0o());
        arrayList.add(this.OooO00o);
        HashMap map2 = new HashMap();
        for (C4432ooO0O000 c4432ooO0O000 : arrayList) {
            map2.put(c4432ooO0O000, Double.valueOf(OooOOO0(c4432ooO0O000)));
        }
        this.OooO0o0 = map2;
        return map2;
    }

    public List<C4432ooO0O000> OooO0O0() {
        return OooO0OO(5, 12);
    }

    public List<C4432ooO0O000> OooO0OO(int i, int i2) {
        int size;
        int size2;
        int iRound = (int) Math.round(this.OooO00o.OooO0Oo());
        C4432ooO0O000 c4432ooO0O000 = OooO0o().get(iRound);
        double dOooO0oo = OooO0oo(c4432ooO0O000);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c4432ooO0O000);
        double dAbs = 0.0d;
        double dAbs2 = 0.0d;
        int i3 = 0;
        while (i3 < 360) {
            double dOooO0oo2 = OooO0oo(OooO0o().get(C5585z5.OooO0oo(iRound + i3)));
            dAbs2 += Math.abs(dOooO0oo2 - dOooO0oo);
            i3++;
            dOooO0oo = dOooO0oo2;
        }
        double d = dAbs2 / ((double) i2);
        double dOooO0oo3 = OooO0oo(c4432ooO0O000);
        int i4 = 1;
        while (arrayList.size() < i2) {
            C4432ooO0O000 c4432ooO0O001 = OooO0o().get(C5585z5.OooO0oo(iRound + i4));
            double dOooO0oo4 = OooO0oo(c4432ooO0O001);
            dAbs += Math.abs(dOooO0oo4 - dOooO0oo3);
            boolean z = dAbs >= ((double) arrayList.size()) * d;
            int i5 = 1;
            while (z && arrayList.size() < i2) {
                arrayList.add(c4432ooO0O001);
                z = dAbs >= ((double) (arrayList.size() + i5)) * d;
                i5++;
            }
            i4++;
            if (i4 > 360) {
                while (arrayList.size() < i2) {
                    arrayList.add(c4432ooO0O001);
                }
                break;
            }
            dOooO0oo3 = dOooO0oo4;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.OooO00o);
        int iFloor = (int) Math.floor((((double) i) - 1.0d) / 2.0d);
        for (int i6 = 1; i6 < iFloor + 1; i6++) {
            int size3 = 0 - i6;
            while (true) {
                size2 = arrayList.size();
                if (size3 >= 0) {
                    break;
                }
                size3 += size2;
            }
            if (size3 >= size2) {
                size3 %= arrayList.size();
            }
            arrayList2.add(0, (C4432ooO0O000) arrayList.get(size3));
        }
        int i7 = i - iFloor;
        for (int i8 = 1; i8 < i7; i8++) {
            int size4 = i8;
            while (true) {
                size = arrayList.size();
                if (size4 >= 0) {
                    break;
                }
                size4 += size;
            }
            if (size4 >= size) {
                size4 %= arrayList.size();
            }
            arrayList2.add((C4432ooO0O000) arrayList.get(size4));
        }
        return arrayList2;
    }

    public final C4432ooO0O000 OooO0Oo() {
        return OooO0oO().get(0);
    }

    public final List<C4432ooO0O000> OooO0o() {
        List<C4432ooO0O000> list = this.OooO0Oo;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            arrayList.add(C4432ooO0O000.OooO00o(d, this.OooO00o.OooO0OO(), this.OooO00o.OooO0o0()));
        }
        List<C4432ooO0O000> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.OooO0Oo = listUnmodifiableList;
        return listUnmodifiableList;
    }

    public C4432ooO0O000 OooO0o0() {
        C4432ooO0O000 c4432ooO0O000 = this.OooO0O0;
        if (c4432ooO0O000 != null) {
            return c4432ooO0O000;
        }
        double dOooO0Oo = OooO0Oo().OooO0Oo();
        double dDoubleValue = OooO().get(OooO0Oo()).doubleValue();
        double dOooO0Oo2 = OooOO0().OooO0Oo();
        double dDoubleValue2 = OooO().get(OooOO0()).doubleValue() - dDoubleValue;
        boolean zOooOO0O = OooOO0O(this.OooO00o.OooO0Oo(), dOooO0Oo, dOooO0Oo2);
        double d = zOooOO0O ? dOooO0Oo2 : dOooO0Oo;
        if (!zOooOO0O) {
            dOooO0Oo = dOooO0Oo2;
        }
        C4432ooO0O000 c4432ooO0O001 = OooO0o().get((int) Math.round(this.OooO00o.OooO0Oo()));
        double dOooO0oo = 1.0d - OooO0oo(this.OooO00o);
        double d2 = 1000.0d;
        for (double d3 = 0.0d; d3 <= 360.0d; d3 += 1.0d) {
            double dOooO0oO = C5585z5.OooO0oO(d + (1.0d * d3));
            if (OooOO0O(dOooO0oO, d, dOooO0Oo)) {
                C4432ooO0O000 c4432ooO0O002 = OooO0o().get((int) Math.round(dOooO0oO));
                double dAbs = Math.abs(dOooO0oo - ((OooO().get(c4432ooO0O002).doubleValue() - dDoubleValue) / dDoubleValue2));
                if (dAbs < d2) {
                    c4432ooO0O001 = c4432ooO0O002;
                    d2 = dAbs;
                }
            }
        }
        this.OooO0O0 = c4432ooO0O001;
        return c4432ooO0O001;
    }

    public final List<C4432ooO0O000> OooO0oO() {
        List<C4432ooO0O000> list = this.OooO0OO;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(OooO0o());
        arrayList.add(this.OooO00o);
        Collections.sort(arrayList, Comparator.comparing(new Function() { // from class: com.ninja.engine.jy
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.OooO00o.OooOO0o((C4432ooO0O000) obj);
            }
        }, new Comparator() { // from class: com.ninja.engine.ky
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Double) obj).compareTo((Double) obj2);
            }
        }));
        this.OooO0OO = arrayList;
        return arrayList;
    }

    public double OooO0oo(C4432ooO0O000 c4432ooO0O000) {
        double dDoubleValue = OooO().get(OooOO0()).doubleValue() - OooO().get(OooO0Oo()).doubleValue();
        double dDoubleValue2 = OooO().get(c4432ooO0O000).doubleValue() - OooO().get(OooO0Oo()).doubleValue();
        if (dDoubleValue == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }

    public final C4432ooO0O000 OooOO0() {
        return OooO0oO().get(OooO0oO().size() - 1);
    }

    public final /* synthetic */ Double OooOO0o(C4432ooO0O000 c4432ooO0O000) {
        return OooO().get(c4432ooO0O000);
    }

    public C2082ly(C4432ooO0O000 c4432ooO0O000) {
        this.OooO00o = c4432ooO0O000;
    }
}
