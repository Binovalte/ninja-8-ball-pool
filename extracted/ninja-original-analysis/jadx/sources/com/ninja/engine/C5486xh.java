package com.ninja.engine;

import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5486xh extends AbstractC2583o0O000O {
    public static final DF OooO00o = new C5486xh();

    @Override // com.ninja.engine.DF
    public void OooO00o(Object obj, C2046lK c2046lK) {
        Collection<?> collectionOooO0o = OooO0o(obj);
        c2046lK.OooOO0('[');
        c2046lK.OooOOO0();
        boolean z = true;
        DF dfOooO00o = null;
        for (Object obj2 : collectionOooO0o) {
            if (z) {
                dfOooO00o = EF.OooO00o.OooO00o(obj2);
                z = false;
            } else {
                DF dfOooO00o2 = EF.OooO00o.OooO00o(obj2);
                if (dfOooO00o2 != dfOooO00o) {
                    throw new IllegalStateException(c2046lK.OooO0O0() + ": cannot write a heterogeneous array; first element was of type " + dfOooO00o + " but found " + dfOooO00o2);
                }
                c2046lK.OooOO0O(", ");
            }
            EF.OooO00o.OooO00o(obj2).OooO00o(obj2, c2046lK);
        }
        c2046lK.OooOOO0();
        c2046lK.OooOO0(']');
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0o0(Object obj) {
        return AbstractC2583o0O000O.OooO0Oo(obj) && AbstractC2583o0O000O.OooO0O0(obj);
    }

    public String toString() {
        return "primitive-array";
    }
}
