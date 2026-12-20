package com.ninja.engine;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Ti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C1071Ti {
    public static Map<Integer, Integer> OooO00o(int[] iArr, int i) {
        Set<Integer> setKeySet = new C1170Xi().OooO00o(iArr, i).OooO00o.keySet();
        int[] iArr2 = new int[setKeySet.size()];
        Iterator<Integer> it = setKeySet.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr2[i2] = it.next().intValue();
            i2++;
        }
        return C1150Wi.OooO00o(iArr, iArr2, i);
    }
}
