package com.ninja.engine;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class Jx extends AbstractC2583o0O000O {
    public static final DF OooO00o = new Jx();

    @Override // com.ninja.engine.DF
    public void OooO00o(Object obj, C2046lK c2046lK) {
        Collection<?> collectionOooO0o = OooO0o(obj);
        C2046lK c2046lKOooO0oO = c2046lK.OooO0oO();
        for (Object obj2 : collectionOooO0o) {
            EF.OooO00o.OooO00o(obj2).OooO00o(obj2, c2046lKOooO0oO);
        }
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0o0(Object obj) {
        return AbstractC2583o0O000O.OooO0Oo(obj) && !AbstractC2583o0O000O.OooO0O0(obj);
    }

    public String toString() {
        return "table-array";
    }
}
