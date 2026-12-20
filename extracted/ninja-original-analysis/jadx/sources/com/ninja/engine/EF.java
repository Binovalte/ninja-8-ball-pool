package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class EF {
    public static final EF OooO00o = new EF();
    public static final DF[] OooO0O0 = {C1587ew.OooO00o, C0740La.OooO00o, C2774o0OOooo.OooO00o, OooO0O0(), G0.OooO00o, C5486xh.OooO00o, Jx.OooO00o};

    public static C3433oO0oo0Oo OooO0O0() {
        String specificationVersion = Runtime.class.getPackage().getSpecificationVersion();
        return (specificationVersion == null || !specificationVersion.startsWith("1.6")) ? C3433oO0oo0Oo.OooO00o : C3433oO0oo0Oo.OooO0O0;
    }

    public DF OooO00o(Object obj) {
        for (DF df : OooO0O0) {
            if (df.OooO0o0(obj)) {
                return df;
            }
        }
        return C5292ub.OooO00o;
    }
}
