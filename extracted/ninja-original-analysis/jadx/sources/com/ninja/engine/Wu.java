package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public class Wu extends Vu {
    @InterfaceC4629ooOoO0
    public static final <R> R OooOO0o(Object obj, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o) {
        R rOooOO0O;
        C4897ooooo0.OooOOOo(obj, "lock");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "block");
        synchronized (obj) {
            try {
                rOooOO0O = interfaceC4236oo0OO00o.OooOO0O();
                C4631ooOoO000.OooO0Oo(1);
            } finally {
                C4631ooOoO000.OooO0Oo(1);
                C4631ooOoO000.OooO0OO(1);
            }
        }
        return rOooOO0O;
    }
}
