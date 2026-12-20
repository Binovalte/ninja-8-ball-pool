package com.ninja.engine;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class K7 implements BF {
    public static final K7 OooO00o = new K7();

    @Override // com.ninja.engine.BF
    public Object OooO0O0(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        int i;
        AtomicInteger atomicInteger2 = c3278oO0O0Oo0.OooO0O0;
        int i2 = atomicInteger2.get();
        int i3 = atomicInteger.get();
        int iAddAndGet = atomicInteger.addAndGet(3);
        if (str.charAt(iAddAndGet) == '\n') {
            iAddAndGet = atomicInteger.incrementAndGet();
            atomicInteger2.incrementAndGet();
        }
        int iIncrementAndGet = iAddAndGet;
        while (true) {
            if (iIncrementAndGet >= str.length()) {
                iIncrementAndGet = -1;
                break;
            }
            char cCharAt = str.charAt(iIncrementAndGet);
            if (cCharAt != '\n') {
                if (cCharAt == '\"' && str.length() > (i = iIncrementAndGet + 2) && str.charAt(iIncrementAndGet + 1) == '\"' && str.charAt(i) == '\"') {
                    atomicInteger.addAndGet(2);
                    break;
                }
            } else {
                atomicInteger2.incrementAndGet();
            }
            iIncrementAndGet = atomicInteger.incrementAndGet();
        }
        if (iIncrementAndGet == -1) {
            C1362bn.OooO00o oooO00o = new C1362bn.OooO00o();
            oooO00o.OooOOO(c3278oO0O0Oo0.OooO00o.OooO0Oo(), str.substring(i3), i2);
            return oooO00o;
        }
        String strReplaceAll = str.substring(iAddAndGet, iIncrementAndGet).replaceAll("\\\\\\s+", "");
        C1587ew c1587ew = C1587ew.OooO00o;
        return c1587ew.OooO0oO(c1587ew.OooO0oo(strReplaceAll));
    }

    @Override // com.ninja.engine.BF
    public boolean OooO0Oo(String str) {
        return str.startsWith("\"\"\"");
    }
}
