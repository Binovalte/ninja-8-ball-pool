package com.ninja.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.o0O000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2581o0O000 implements BF {
    public static final C2581o0O000 OooO00o = new C2581o0O000();

    public final boolean OooO00o(Object obj, List<?> list) {
        return list.isEmpty() || list.get(0).getClass().isAssignableFrom(obj.getClass()) || obj.getClass().isAssignableFrom(list.get(0).getClass());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004e A[PHI: r5
      0x004e: PHI (r5v8 java.lang.Object) = (r5v4 java.lang.Object), (r5v10 java.lang.Object) binds: [B:31:0x0079, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068 A[PHI: r5
      0x0068: PHI (r5v5 java.lang.Object) = (r5v4 java.lang.Object), (r5v10 java.lang.Object) binds: [B:34:0x0080, B:24:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ninja.engine.BF
    public Object OooO0O0(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        Object objOooO00o;
        AtomicInteger atomicInteger2 = c3278oO0O0Oo0.OooO0O0;
        int i = atomicInteger2.get();
        int i2 = atomicInteger.get();
        ArrayList arrayList = new ArrayList();
        C1362bn.OooO00o oooO00o = new C1362bn.OooO00o();
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        boolean z = false;
        while (true) {
            if (iIncrementAndGet >= str.length()) {
                oooO00o.OooOOO(c3278oO0O0Oo0.OooO00o.OooO0Oo(), str.substring(i2, str.length()), i);
                break;
            }
            char cCharAt = str.charAt(iIncrementAndGet);
            if (cCharAt == '#' && !z) {
                z = true;
            } else if (cCharAt == '\n') {
                atomicInteger2.incrementAndGet();
                z = false;
            } else if (!z && !Character.isWhitespace(cCharAt) && cCharAt != ',') {
                if (cCharAt == '[') {
                    objOooO00o = OooO0O0(str, atomicInteger, c3278oO0O0Oo0);
                    if (objOooO00o instanceof C1362bn.OooO00o) {
                        oooO00o.OooO00o((C1362bn.OooO00o) objOooO00o);
                    } else if (OooO00o(objOooO00o, arrayList)) {
                        arrayList.add(objOooO00o);
                    } else {
                        oooO00o.OooO0o(c3278oO0O0Oo0.OooO00o.OooO0Oo(), atomicInteger2.get());
                    }
                } else {
                    if (cCharAt == ']') {
                        break;
                    }
                    objOooO00o = CF.OooO00o.OooO00o(str, atomicInteger, c3278oO0O0Oo0);
                    if (objOooO00o instanceof C1362bn.OooO00o) {
                        oooO00o.OooO00o((C1362bn.OooO00o) objOooO00o);
                    } else if (OooO00o(objOooO00o, arrayList)) {
                        arrayList.add(objOooO00o);
                    } else {
                        oooO00o.OooO0o(c3278oO0O0Oo0.OooO00o.OooO0Oo(), atomicInteger2.get());
                    }
                }
            }
            iIncrementAndGet = atomicInteger.incrementAndGet();
        }
        return oooO00o.OooO0o0() ? oooO00o : arrayList;
    }

    @Override // com.ninja.engine.BF
    public boolean OooO0Oo(String str) {
        return str.startsWith("[");
    }
}
