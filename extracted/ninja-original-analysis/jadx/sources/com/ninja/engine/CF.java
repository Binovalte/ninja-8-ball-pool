package com.ninja.engine;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class CF {
    public static final CF OooO00o = new CF();
    public static final BF[] OooO0O0 = {K7.OooO00o, J7.OooO00o, C2814o0OoO00o.OooO00o, C1587ew.OooO00o, C3433oO0oo0Oo.OooO00o, C0740La.OooO00o, C2774o0OOooo.OooO00o, C2581o0O000.OooO00o, C4634ooOoO0O0.OooO00o};

    public Object OooO00o(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        String strSubstring = str.substring(atomicInteger.get());
        for (BF bf : OooO0O0) {
            if (bf.OooO0Oo(strSubstring)) {
                return bf.OooO0O0(str, atomicInteger, c3278oO0O0Oo0);
            }
        }
        C1362bn.OooO00o oooO00o = new C1362bn.OooO00o();
        oooO00o.OooOO0O(c3278oO0O0Oo0.OooO00o.OooO0Oo(), strSubstring, c3278oO0O0Oo0.OooO0O0.get());
        return oooO00o;
    }
}
