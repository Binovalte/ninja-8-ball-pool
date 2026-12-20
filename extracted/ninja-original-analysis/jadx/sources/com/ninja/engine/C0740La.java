package com.ninja.engine;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.La, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0740La implements BF, DF {
    public static final C0740La OooO00o = new C0740La();

    @Override // com.ninja.engine.DF
    public void OooO00o(Object obj, C2046lK c2046lK) {
        c2046lK.OooOO0O(obj.toString());
    }

    @Override // com.ninja.engine.BF
    public Object OooO0O0(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        String str2;
        StringBuilder sb = new StringBuilder();
        int iIncrementAndGet = atomicInteger.get();
        String str3 = "";
        String str4 = "";
        boolean z = true;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (iIncrementAndGet < str.length()) {
            char cCharAt = str.charAt(iIncrementAndGet);
            int i = iIncrementAndGet + 1;
            boolean z6 = str.length() > i;
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
                if (str4.isEmpty()) {
                    str4 = InterfaceC1967kC.OooO0O0.OooO0O0;
                    z2 = true;
                }
                z3 = !str4.equals("exponent");
                z4 = z6;
                str2 = str3;
                z = false;
                z5 = true;
            } else {
                str2 = str3;
                String str5 = str4;
                if ((cCharAt == '+' || cCharAt == '-') && z && z6) {
                    if (cCharAt == '-') {
                        sb.append('-');
                    }
                    str4 = str5;
                    z = false;
                } else {
                    if (cCharAt == '.' && z2 && z6) {
                        sb.append('.');
                        str4 = InterfaceC1967kC.OooO0O0.OooO0OO;
                    } else if ((cCharAt == 'E' || cCharAt == 'e') && z3 && z6) {
                        sb.append('E');
                        str4 = "exponent";
                        z = true;
                    } else {
                        if (cCharAt != '_' || !z4 || !z6 || !Character.isDigit(str.charAt(i))) {
                            String str6 = !z5 ? str2 : str5;
                            atomicInteger.decrementAndGet();
                            str4 = str6;
                            break;
                        }
                        str4 = str5;
                        z4 = false;
                    }
                    z2 = false;
                    z3 = false;
                    z4 = false;
                }
                z5 = false;
            }
            iIncrementAndGet = atomicInteger.incrementAndGet();
            str3 = str2;
        }
        if (str4.equals(InterfaceC1967kC.OooO0O0.OooO0O0)) {
            return Long.valueOf(sb.toString());
        }
        if (str4.equals(InterfaceC1967kC.OooO0O0.OooO0OO)) {
            return Double.valueOf(sb.toString());
        }
        if (str4.equals("exponent")) {
            String[] strArrSplit = sb.toString().split(C3854oOoOOo0o.o00o0Ooo);
            return Double.valueOf(Double.parseDouble(strArrSplit[0]) * Math.pow(10.0d, Double.parseDouble(strArrSplit[1])));
        }
        C1362bn.OooO00o oooO00o = new C1362bn.OooO00o();
        oooO00o.OooOO0O(c3278oO0O0Oo0.OooO00o.OooO0Oo(), sb.toString(), c3278oO0O0Oo0.OooO0O0.get());
        return oooO00o;
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0OO() {
        return true;
    }

    @Override // com.ninja.engine.BF
    public boolean OooO0Oo(String str) {
        char cCharAt = str.charAt(0);
        return cCharAt == '+' || cCharAt == '-' || Character.isDigit(cCharAt);
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0o0(Object obj) {
        return Number.class.isInstance(obj);
    }

    public String toString() {
        return "number";
    }
}
