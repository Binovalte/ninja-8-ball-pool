package com.ninja.engine;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oooOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4776oooOOO {
    public final Map<InterfaceC4889ooooOoO, C3808oOo0o00<?>> OooO00o = new HashMap();
    public final Map<InterfaceC4889ooooOoO, C3808oOo0o00<?>> OooO0O0 = new HashMap();

    public C3808oOo0o00<?> OooO00o(InterfaceC4889ooooOoO interfaceC4889ooooOoO, boolean z) {
        return OooO0OO(z).get(interfaceC4889ooooOoO);
    }

    @PH
    public Map<InterfaceC4889ooooOoO, C3808oOo0o00<?>> OooO0O0() {
        return Collections.unmodifiableMap(this.OooO00o);
    }

    public final Map<InterfaceC4889ooooOoO, C3808oOo0o00<?>> OooO0OO(boolean z) {
        return z ? this.OooO0O0 : this.OooO00o;
    }

    public void OooO0Oo(InterfaceC4889ooooOoO interfaceC4889ooooOoO, C3808oOo0o00<?> c3808oOo0o00) {
        OooO0OO(c3808oOo0o00.OooOOo0()).put(interfaceC4889ooooOoO, c3808oOo0o00);
    }

    public void OooO0o0(InterfaceC4889ooooOoO interfaceC4889ooooOoO, C3808oOo0o00<?> c3808oOo0o00) {
        Map<InterfaceC4889ooooOoO, C3808oOo0o00<?>> mapOooO0OO = OooO0OO(c3808oOo0o00.OooOOo0());
        if (c3808oOo0o00.equals(mapOooO0OO.get(interfaceC4889ooooOoO))) {
            mapOooO0OO.remove(interfaceC4889ooooOoO);
        }
    }
}
