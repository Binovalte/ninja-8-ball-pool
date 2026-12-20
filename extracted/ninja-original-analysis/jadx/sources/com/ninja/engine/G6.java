package com.ninja.engine;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface G6<Model, Data> {

    public static class OooO00o<Data> {
        public final InterfaceC4889ooooOoO OooO00o;
        public final List<InterfaceC4889ooooOoO> OooO0O0;
        public final InterfaceC3414oO0oOo0<Data> OooO0OO;

        public OooO00o(@InterfaceC1485da InterfaceC4889ooooOoO interfaceC4889ooooOoO, @InterfaceC1485da InterfaceC3414oO0oOo0<Data> interfaceC3414oO0oOo0) {
            this(interfaceC4889ooooOoO, Collections.emptyList(), interfaceC3414oO0oOo0);
        }

        public OooO00o(@InterfaceC1485da InterfaceC4889ooooOoO interfaceC4889ooooOoO, @InterfaceC1485da List<InterfaceC4889ooooOoO> list, @InterfaceC1485da InterfaceC3414oO0oOo0<Data> interfaceC3414oO0oOo0) {
            this.OooO00o = (InterfaceC4889ooooOoO) C1760hh.OooO0o0(interfaceC4889ooooOoO);
            this.OooO0O0 = (List) C1760hh.OooO0o0(list);
            this.OooO0OO = (InterfaceC3414oO0oOo0) C1760hh.OooO0o0(interfaceC3414oO0oOo0);
        }
    }

    boolean OooO00o(@InterfaceC1485da Model model);

    @InterfaceC0711Ka
    OooO00o<Data> OooO0O0(@InterfaceC1485da Model model, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc);
}
