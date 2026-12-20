package com.ninja.engine;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.cA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1389cA {
    public static C1362bn OooO00o(String str) {
        C1362bn c1362bn = new C1362bn();
        if (str.isEmpty()) {
            return c1362bn;
        }
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger(1);
        C4562ooOOOoo c4562ooOOOoo = null;
        Object objOooO00o = null;
        boolean z = false;
        for (int iIncrementAndGet = atomicInteger.get(); iIncrementAndGet < str.length(); iIncrementAndGet = atomicInteger.incrementAndGet()) {
            char cCharAt = str.charAt(iIncrementAndGet);
            if (c1362bn.OooO00o.OooO0o0()) {
                break;
            }
            if (cCharAt == '#' && !z) {
                z = true;
            } else if (!Character.isWhitespace(cCharAt) && !z && c4562ooOOOoo == null) {
                C4562ooOOOoo c4562ooOOOooOooO00o = C4568ooOOo00O.OooO00o.OooO00o(str, atomicInteger, new C3278oO0O0Oo0(null, atomicInteger2, c1362bn.OooO00o));
                if (c4562ooOOOooOooO00o != C4562ooOOOoo.OooO0OO) {
                    if (c4562ooOOOooOooO00o.OooO0o0()) {
                        c4562ooOOOoo = c4562ooOOOooOooO00o;
                    } else if (c4562ooOOOooOooO00o.OooO0o()) {
                        c1362bn.OooO0oO(c4562ooOOOooOooO00o, atomicInteger2);
                    } else if (c4562ooOOOooOooO00o.OooO0oO()) {
                        c1362bn.OooO0o(c4562ooOOOooOooO00o, atomicInteger2);
                    }
                }
            } else if (cCharAt == '\n') {
                atomicInteger2.incrementAndGet();
                c4562ooOOOoo = null;
                objOooO00o = null;
                z = false;
            } else if (!z && c4562ooOOOoo != null && c4562ooOOOoo.OooO0o0() && objOooO00o == null && !Character.isWhitespace(cCharAt)) {
                objOooO00o = CF.OooO00o.OooO00o(str, atomicInteger, new C3278oO0O0Oo0(c4562ooOOOoo, atomicInteger2, c1362bn.OooO00o));
                if (objOooO00o instanceof C1362bn.OooO00o) {
                    c1362bn.OooO00o.OooO00o((C1362bn.OooO00o) objOooO00o);
                } else {
                    c1362bn.OooO00o(c4562ooOOOoo.OooO0Oo(), objOooO00o, atomicInteger2);
                }
            } else if (objOooO00o != null && !z && !Character.isWhitespace(cCharAt)) {
                c1362bn.OooO00o.OooOO0(c4562ooOOOoo, cCharAt, atomicInteger2.get());
            }
        }
        return c1362bn;
    }
}
