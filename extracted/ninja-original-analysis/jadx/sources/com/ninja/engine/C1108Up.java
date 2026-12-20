package com.ninja.engine;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.ninja.engine.Up, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1108Up extends AbstractC0506Cp<C1108Up> {

    @InterfaceC1993ka
    public /* synthetic */ AtomicReferenceArray OooO0o0;

    public C1108Up(long j, @InterfaceC0687Ja C1108Up c1108Up, int i) {
        super(j, c1108Up, i);
        this.OooO0o0 = new AtomicReferenceArray(C1083Tp.OooO0o);
    }

    @Override // com.ninja.engine.AbstractC0506Cp
    public int OooOOOo() {
        return C1083Tp.OooO0o;
    }

    public final void OooOOoo(int i) {
        this.OooO0o0.set(i, C1083Tp.OooO0o0);
        OooOOo0();
    }

    @InterfaceC0687Ja
    public final Object OooOo0(int i) {
        return this.OooO0o0.get(i);
    }

    public final boolean OooOo00(int i, @InterfaceC0687Ja Object obj, @InterfaceC0687Ja Object obj2) {
        return C3226oO00o0O0.OooO00o(this.OooO0o0, i, obj, obj2);
    }

    @InterfaceC0687Ja
    public final Object OooOo0O(int i, @InterfaceC0687Ja Object obj) {
        return this.OooO0o0.getAndSet(i, obj);
    }

    public final void OooOo0o(int i, @InterfaceC0687Ja Object obj) {
        this.OooO0o0.set(i, obj);
    }

    @InterfaceC1993ka
    public String toString() {
        return "SemaphoreSegment[id=" + OooOOOO() + ", hashCode=" + hashCode() + ']';
    }
}
