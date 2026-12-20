package com.ninja.engine;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.ooOOo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4568ooOOo00O {
    public static final C4568ooOOo00O OooO00o = new C4568ooOOo00O();

    public C4562ooOOOoo OooO00o(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        boolean z2 = str.charAt(atomicInteger.get()) != '[';
        boolean z3 = !z2 && str.length() > atomicInteger.get() + 1 && str.charAt(atomicInteger.get() + 1) == '[';
        int iIncrementAndGet = atomicInteger.get();
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        while (true) {
            if (iIncrementAndGet < str.length()) {
                char cCharAt = str.charAt(iIncrementAndGet);
                if (O00000.OooO00o(cCharAt) && (iIncrementAndGet == 0 || str.charAt(iIncrementAndGet - 1) != '\\')) {
                    z4 = !z4;
                } else if (cCharAt == '\n') {
                    atomicInteger.decrementAndGet();
                } else {
                    if (!z4) {
                        if (cCharAt == '=' && z2) {
                            break;
                        }
                        if (cCharAt != ']' || z2) {
                            if (!z5 || cCharAt != '#') {
                                if (z5 && !Character.isWhitespace(cCharAt) && !z6) {
                                    z = false;
                                    break;
                                }
                                if (!z5) {
                                }
                            } else {
                                z6 = true;
                            }
                        } else if (!z3 || (str.length() > atomicInteger.get() + 1 && str.charAt(atomicInteger.get() + 1) == ']')) {
                            sb.append(']');
                            if (z3) {
                                sb.append(']');
                            }
                            z5 = true;
                        }
                    }
                    iIncrementAndGet = atomicInteger.incrementAndGet();
                }
                sb.append(cCharAt);
                iIncrementAndGet = atomicInteger.incrementAndGet();
            }
            z = z5;
            break;
        }
        if (z) {
            return C4562ooOOOoo.OooO0O0(sb.toString(), c3278oO0O0Oo0);
        }
        C1362bn.OooO00o oooO00o = c3278oO0O0Oo0.OooO0OO;
        String string = sb.toString();
        int i = c3278oO0O0Oo0.OooO0O0.get();
        if (z2) {
            oooO00o.OooOOOO(string, i);
        } else {
            oooO00o.OooO0oO(string, i);
        }
        return C4562ooOOOoo.OooO0OO;
    }
}
