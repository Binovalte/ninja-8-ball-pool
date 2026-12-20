package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.Cn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0504Cn {
    public static final int OooO = 1;
    public static final int OooO0oo = 0;
    public static final int OooOO0 = 2;
    public static int OooOO0O;
    public EI OooO0OO;
    public EI OooO0Oo;
    public int OooO0o;
    public int OooO0oO;
    public int OooO00o = 0;
    public boolean OooO0O0 = false;
    public ArrayList<EI> OooO0o0 = new ArrayList<>();

    public C0504Cn(EI ei, int i) {
        this.OooO0OO = null;
        this.OooO0Oo = null;
        int i2 = OooOO0O;
        this.OooO0o = i2;
        OooOO0O = i2 + 1;
        this.OooO0OO = ei;
        this.OooO0Oo = ei;
        this.OooO0oO = i;
    }

    public void OooO00o(EI ei) {
        this.OooO0o0.add(ei);
        this.OooO0Oo = ei;
    }

    public long OooO0O0(C3242oO00oOO c3242oO00oOO, int i) {
        long jOooOO0;
        EI ei;
        long j;
        long jOooO0o;
        EI ei2 = this.OooO0OO;
        if (ei2 instanceof C2929o0o0OOo0) {
            if (((C2929o0o0OOo0) ei2).OooO0o != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(ei2 instanceof C4502ooOO00O0)) {
                return 0L;
            }
        } else if (!(ei2 instanceof C1268aG)) {
            return 0L;
        }
        C3496oOO0O0o0 c3496oOO0O0o0 = (i == 0 ? c3242oO00oOO.OooO0o0 : c3242oO00oOO.OooO0o).OooO0oo;
        C3496oOO0O0o0 c3496oOO0O0o1 = (i == 0 ? c3242oO00oOO.OooO0o0 : c3242oO00oOO.OooO0o).OooO;
        boolean zContains = ei2.OooO0oo.OooOO0o.contains(c3496oOO0O0o0);
        boolean zContains2 = this.OooO0OO.OooO.OooOO0o.contains(c3496oOO0O0o1);
        long jOooOO1 = this.OooO0OO.OooOO0();
        if (!zContains || !zContains2) {
            if (zContains) {
                C3496oOO0O0o0 c3496oOO0O0o2 = this.OooO0OO.OooO0oo;
                jOooO0o = OooO0o(c3496oOO0O0o2, c3496oOO0O0o2.OooO0o);
                j = ((long) this.OooO0OO.OooO0oo.OooO0o) + jOooOO1;
            } else if (zContains2) {
                C3496oOO0O0o0 c3496oOO0O0o3 = this.OooO0OO.OooO;
                long jOooO0o0 = OooO0o0(c3496oOO0O0o3, c3496oOO0O0o3.OooO0o);
                j = ((long) (-this.OooO0OO.OooO.OooO0o)) + jOooOO1;
                jOooO0o = -jOooO0o0;
            } else {
                EI ei3 = this.OooO0OO;
                jOooOO0 = ((long) ei3.OooO0oo.OooO0o) + ei3.OooOO0();
                ei = this.OooO0OO;
            }
            return Math.max(jOooO0o, j);
        }
        long jOooO0o2 = OooO0o(this.OooO0OO.OooO0oo, 0L);
        long jOooO0o1 = OooO0o0(this.OooO0OO.OooO, 0L);
        long j2 = jOooO0o2 - jOooOO1;
        EI ei4 = this.OooO0OO;
        int i2 = ei4.OooO.OooO0o;
        if (j2 >= (-i2)) {
            j2 += (long) i2;
        }
        int i3 = ei4.OooO0oo.OooO0o;
        long j3 = ((-jOooO0o1) - jOooOO1) - ((long) i3);
        if (j3 >= i3) {
            j3 -= (long) i3;
        }
        float fOooOo0 = ei4.OooO0O0.OooOo0(i);
        float f = fOooOo0 > 0.0f ? (long) ((j3 / fOooOo0) + (j2 / (1.0f - fOooOo0))) : 0L;
        long j4 = ((long) ((f * fOooOo0) + 0.5f)) + jOooOO1 + ((long) ((f * (1.0f - fOooOo0)) + 0.5f));
        ei = this.OooO0OO;
        jOooOO0 = ((long) ei.OooO0oo.OooO0o) + j4;
        return jOooOO0 - ((long) ei.OooO.OooO0o);
    }

    public final boolean OooO0OO(EI ei, int i) {
        C3496oOO0O0o0 c3496oOO0O0o0;
        EI ei2;
        C3496oOO0O0o0 c3496oOO0O0o1;
        EI ei3;
        if (!ei.OooO0O0.OooO0oO[i]) {
            return false;
        }
        for (oOO0O0OO ooo0o0oo : ei.OooO0oo.OooOO0O) {
            if ((ooo0o0oo instanceof C3496oOO0O0o0) && (ei3 = (c3496oOO0O0o1 = (C3496oOO0O0o0) ooo0o0oo).OooO0Oo) != ei && c3496oOO0O0o1 == ei3.OooO0oo) {
                if (ei instanceof C2929o0o0OOo0) {
                    Iterator<EI> it = ((C2929o0o0OOo0) ei).OooOO0O.iterator();
                    while (it.hasNext()) {
                        OooO0OO(it.next(), i);
                    }
                } else if (!(ei instanceof C4441ooO0OO)) {
                    ei.OooO0O0.OooO0oO[i] = false;
                }
                OooO0OO(c3496oOO0O0o1.OooO0Oo, i);
            }
        }
        for (oOO0O0OO ooo0o0oo2 : ei.OooO.OooOO0O) {
            if ((ooo0o0oo2 instanceof C3496oOO0O0o0) && (ei2 = (c3496oOO0O0o0 = (C3496oOO0O0o0) ooo0o0oo2).OooO0Oo) != ei && c3496oOO0O0o0 == ei2.OooO0oo) {
                if (ei instanceof C2929o0o0OOo0) {
                    Iterator<EI> it2 = ((C2929o0o0OOo0) ei).OooOO0O.iterator();
                    while (it2.hasNext()) {
                        OooO0OO(it2.next(), i);
                    }
                } else if (!(ei instanceof C4441ooO0OO)) {
                    ei.OooO0O0.OooO0oO[i] = false;
                }
                OooO0OO(c3496oOO0O0o0.OooO0Oo, i);
            }
        }
        return false;
    }

    public void OooO0Oo(boolean z, boolean z2) {
        if (z) {
            EI ei = this.OooO0OO;
            if (ei instanceof C4502ooOO00O0) {
                OooO0OO(ei, 0);
            }
        }
        if (z2) {
            EI ei2 = this.OooO0OO;
            if (ei2 instanceof C1268aG) {
                OooO0OO(ei2, 1);
            }
        }
    }

    public final long OooO0o(C3496oOO0O0o0 c3496oOO0O0o0, long j) {
        EI ei = c3496oOO0O0o0.OooO0Oo;
        if (ei instanceof C4441ooO0OO) {
            return j;
        }
        int size = c3496oOO0O0o0.OooOO0O.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            oOO0O0OO ooo0o0oo = c3496oOO0O0o0.OooOO0O.get(i);
            if (ooo0o0oo instanceof C3496oOO0O0o0) {
                C3496oOO0O0o0 c3496oOO0O0o1 = (C3496oOO0O0o0) ooo0o0oo;
                if (c3496oOO0O0o1.OooO0Oo != ei) {
                    jMax = Math.max(jMax, OooO0o(c3496oOO0O0o1, ((long) c3496oOO0O0o1.OooO0o) + j));
                }
            }
        }
        if (c3496oOO0O0o0 != ei.OooO0oo) {
            return jMax;
        }
        long jOooOO0 = j + ei.OooOO0();
        return Math.max(Math.max(jMax, OooO0o(ei.OooO, jOooOO0)), jOooOO0 - ((long) ei.OooO.OooO0o));
    }

    public final long OooO0o0(C3496oOO0O0o0 c3496oOO0O0o0, long j) {
        EI ei = c3496oOO0O0o0.OooO0Oo;
        if (ei instanceof C4441ooO0OO) {
            return j;
        }
        int size = c3496oOO0O0o0.OooOO0O.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            oOO0O0OO ooo0o0oo = c3496oOO0O0o0.OooOO0O.get(i);
            if (ooo0o0oo instanceof C3496oOO0O0o0) {
                C3496oOO0O0o0 c3496oOO0O0o1 = (C3496oOO0O0o0) ooo0o0oo;
                if (c3496oOO0O0o1.OooO0Oo != ei) {
                    jMin = Math.min(jMin, OooO0o0(c3496oOO0O0o1, ((long) c3496oOO0O0o1.OooO0o) + j));
                }
            }
        }
        if (c3496oOO0O0o0 != ei.OooO) {
            return jMin;
        }
        long jOooOO0 = j - ei.OooOO0();
        return Math.min(Math.min(jMin, OooO0o0(ei.OooO0oo, jOooOO0)), jOooOO0 - ((long) ei.OooO0oo.OooO0o));
    }
}
