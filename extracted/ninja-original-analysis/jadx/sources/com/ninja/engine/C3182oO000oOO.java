package com.ninja.engine;

import java.lang.Comparable;

/* JADX INFO: renamed from: com.ninja.engine.oO000oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3182oO000oOO<T extends Comparable<? super T>> implements InterfaceC3096o0ooo00O<T> {

    @InterfaceC1993ka
    public final T OooOOoo;

    @InterfaceC1993ka
    public final T OooOo00;

    public C3182oO000oOO(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, "start");
        C4897ooooo0.OooOOOo(t2, "endInclusive");
        this.OooOOoo = t;
        this.OooOo00 = t2;
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean OooO00o(@InterfaceC1993ka T t) {
        return InterfaceC3096o0ooo00O.OooO00o.OooO00o(this, t);
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    public T OooO0O0() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O
    @InterfaceC1993ka
    public T OooO0oO() {
        return this.OooOo00;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C3182oO000oOO) {
            if (!isEmpty() || !((C3182oO000oOO) obj).isEmpty()) {
                C3182oO000oOO c3182oO000oOO = (C3182oO000oOO) obj;
                if (!C4897ooooo0.OooO0oO(OooO0O0(), c3182oO000oOO.OooO0O0()) || !C4897ooooo0.OooO0oO(OooO0oO(), c3182oO000oOO.OooO0oO())) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (OooO0O0().hashCode() * 31) + OooO0oO().hashCode();
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return InterfaceC3096o0ooo00O.OooO00o.OooO0O0(this);
    }

    @InterfaceC1993ka
    public String toString() {
        return OooO0O0() + ".." + OooO0oO();
    }
}
