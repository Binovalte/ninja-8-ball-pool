package com.ninja.engine;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Ui, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C1101Ui implements InterfaceC1051Si {
    public Map<Integer, Integer> OooO00o;

    @Override // com.ninja.engine.InterfaceC1051Si
    public C1125Vi OooO00o(int[] iArr, int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i2 : iArr) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i2));
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            linkedHashMap.put(Integer.valueOf(i2), Integer.valueOf(iIntValue));
        }
        this.OooO00o = linkedHashMap;
        return new C1125Vi(linkedHashMap);
    }

    public Map<Integer, Integer> OooO0O0() {
        return this.OooO00o;
    }
}
