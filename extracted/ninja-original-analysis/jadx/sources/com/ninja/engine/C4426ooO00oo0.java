package com.ninja.engine;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ninja.engine.ooO00oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4426ooO00oo0<T> extends WeakReference<T> {

    @InterfaceC4816oooOoo0
    public final int OooO00o;

    public C4426ooO00oo0(T t, @InterfaceC0687Ja ReferenceQueue<T> referenceQueue) {
        super(t, referenceQueue);
        this.OooO00o = t != null ? t.hashCode() : 0;
    }
}
