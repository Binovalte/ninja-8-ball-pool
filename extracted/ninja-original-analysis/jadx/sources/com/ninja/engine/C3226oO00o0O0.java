package com.ninja.engine;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.ninja.engine.oO00o0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3226oO00o0O0 {
    public static /* synthetic */ boolean OooO00o(AtomicReferenceArray atomicReferenceArray, int i, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i, obj, obj2)) {
            if (atomicReferenceArray.get(i) != obj) {
                return false;
            }
        }
        return true;
    }
}
