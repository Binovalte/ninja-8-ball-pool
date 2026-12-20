package com.ninja.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oOo00Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3790oOo00Oo0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0O0 = AtomicIntegerFieldUpdater.newUpdater(C3790oOo00Oo0.class, "_handled");

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final Throwable OooO00o;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _handled;

    public C3790oOo00Oo0(@InterfaceC1993ka Throwable th, boolean z) {
        this.OooO00o = th;
        this._handled = z ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean OooO00o() {
        return this._handled;
    }

    public final boolean OooO0O0() {
        return OooO0O0.compareAndSet(this, 0, 1);
    }

    @InterfaceC1993ka
    public String toString() {
        return C3453oO0oooo0.OooO00o(this) + '[' + this.OooO00o + ']';
    }

    public /* synthetic */ C3790oOo00Oo0(Throwable th, boolean z, int i, C3469oOO000oo c3469oOO000oo) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
