package com.ninja.engine;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.ooOoO0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4634ooOoO0O0 implements BF {
    public static final C4634ooOoO0O0 OooO00o = new C4634ooOoO0O0();

    @Override // com.ninja.engine.BF
    public Object OooO0O0(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        int i = c3278oO0O0Oo0.OooO0O0.get();
        int i2 = atomicInteger.get();
        StringBuilder sb = new StringBuilder();
        HashMap map = new HashMap();
        C1362bn.OooO00o oooO00o = new C1362bn.OooO00o();
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        boolean z = false;
        boolean z2 = true;
        while (true) {
            if (atomicInteger.get() >= str.length()) {
                oooO00o.OooOOO(c3278oO0O0Oo0.OooO00o.OooO0Oo(), str.substring(i2), i);
                break;
            }
            char cCharAt = str.charAt(iIncrementAndGet);
            if (z && !Character.isWhitespace(cCharAt)) {
                Object objOooO00o = CF.OooO00o.OooO00o(str, atomicInteger, c3278oO0O0Oo0.OooO00o(C4562ooOOOoo.OooO0O0(sb.toString(), c3278oO0O0Oo0)));
                if (objOooO00o instanceof C1362bn.OooO00o) {
                    oooO00o.OooO00o((C1362bn.OooO00o) objOooO00o);
                    return oooO00o;
                }
                String strTrim = sb.toString().trim();
                if (map.put(strTrim, objOooO00o) != null) {
                    oooO00o.OooO0O0(strTrim, c3278oO0O0Oo0.OooO0O0.get());
                    return oooO00o;
                }
                sb = new StringBuilder();
                z = false;
            } else if (cCharAt == ',') {
                sb = new StringBuilder();
                z = false;
                z2 = true;
            } else if (cCharAt == '=') {
                z = true;
                z2 = false;
            } else {
                if (cCharAt == '}') {
                    break;
                }
                if (z2) {
                    sb.append(cCharAt);
                }
            }
            iIncrementAndGet = atomicInteger.incrementAndGet();
        }
        return oooO00o.OooO0o0() ? oooO00o : map;
    }

    @Override // com.ninja.engine.BF
    public boolean OooO0Oo(String str) {
        return str.startsWith("{");
    }
}
