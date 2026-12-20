package com.ninja.engine;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class FG {

    @InterfaceC1993ka
    public final Map<String, AbstractC5596zG> OooO00o = new LinkedHashMap();

    public final void OooO00o() {
        Iterator<AbstractC5596zG> it = this.OooO00o.values().iterator();
        while (it.hasNext()) {
            it.next().OooO0O0();
        }
        this.OooO00o.clear();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC0687Ja
    public final AbstractC5596zG OooO0O0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        return this.OooO00o.get(str);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1993ka
    public final Set<String> OooO0OO() {
        return new HashSet(this.OooO00o.keySet());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public final void OooO0Oo(@InterfaceC1993ka String str, @InterfaceC1993ka AbstractC5596zG abstractC5596zG) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(abstractC5596zG, "viewModel");
        AbstractC5596zG abstractC5596zGPut = this.OooO00o.put(str, abstractC5596zG);
        if (abstractC5596zGPut != null) {
            abstractC5596zGPut.OooO0o0();
        }
    }
}
