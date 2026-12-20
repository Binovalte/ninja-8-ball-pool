package com.ninja.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.w6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C5392w6 {

    @InterfaceC1993ka
    public final Map<String, Integer> OooO00o = new HashMap();

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooO00o(@InterfaceC1993ka String str, int i) {
        C4897ooooo0.OooOOOo(str, "name");
        Integer num = this.OooO00o.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        boolean z = (iIntValue & i) != 0;
        this.OooO00o.put(str, Integer.valueOf(i | iIntValue));
        return !z;
    }
}
