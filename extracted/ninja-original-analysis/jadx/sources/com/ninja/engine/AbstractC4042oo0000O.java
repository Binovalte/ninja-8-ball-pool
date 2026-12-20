package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oo0000O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4042oo0000O implements Iterator<Float>, InterfaceC4855oooo0o0o {
    @InterfaceC1993ka
    public final Float OooO00o() {
        return Float.valueOf(OooO0O0());
    }

    public abstract float OooO0O0();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Float next() {
        return Float.valueOf(OooO0O0());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
