package com.ninja.engine;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.o0OoO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2814o0OoO00o implements BF {
    public static final C2814o0OoO00o OooO00o = new C2814o0OoO00o();

    @Override // com.ninja.engine.BF
    public Object OooO0O0(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        int i = c3278oO0O0Oo0.OooO0O0.get();
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        int iIncrementAndGet2 = atomicInteger.get();
        while (iIncrementAndGet2 < str.length()) {
            if (str.charAt(iIncrementAndGet2) == '\'') {
                return str.substring(iIncrementAndGet, atomicInteger.get());
            }
            iIncrementAndGet2 = atomicInteger.incrementAndGet();
        }
        C1362bn.OooO00o oooO00o = new C1362bn.OooO00o();
        oooO00o.OooOOO(c3278oO0O0Oo0.OooO00o.OooO0Oo(), str.substring(iIncrementAndGet), i);
        return oooO00o;
    }

    @Override // com.ninja.engine.BF
    public boolean OooO0Oo(String str) {
        return str.startsWith("'");
    }
}
