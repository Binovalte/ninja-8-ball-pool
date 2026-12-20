package com.ninja.engine;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: com.ninja.engine.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2226o0 {
    public static <T> T[] OooO00o(T[] tArr, int i) {
        if (tArr.length < i) {
            return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
        }
        if (tArr.length > i) {
            tArr[i] = null;
        }
        return tArr;
    }
}
