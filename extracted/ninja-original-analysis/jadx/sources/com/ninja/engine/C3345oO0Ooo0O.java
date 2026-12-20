package com.ninja.engine;

import java.lang.Comparable;

/* JADX INFO: renamed from: com.ninja.engine.oO0Ooo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3345oO0Ooo0O<T extends Comparable<? super T>> implements InterfaceC2197nc<T> {

    @InterfaceC1993ka
    public final T OooOOoo;

    @InterfaceC1993ka
    public final T OooOo00;

    public C3345oO0Ooo0O(@InterfaceC1993ka T t, @InterfaceC1993ka T t2) {
        C4897ooooo0.OooOOOo(t, "start");
        C4897ooooo0.OooOOOo(t2, "endExclusive");
        this.OooOOoo = t;
        this.OooOo00 = t2;
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    public boolean OooO00o(@InterfaceC1993ka T t) {
        return InterfaceC2197nc.OooO00o.OooO00o(this, t);
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    public T OooO0O0() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    public T OooO0o0() {
        return this.OooOo00;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C3345oO0Ooo0O) {
            if (!isEmpty() || !((C3345oO0Ooo0O) obj).isEmpty()) {
                C3345oO0Ooo0O c3345oO0Ooo0O = (C3345oO0Ooo0O) obj;
                if (!C4897ooooo0.OooO0oO(OooO0O0(), c3345oO0Ooo0O.OooO0O0()) || !C4897ooooo0.OooO0oO(OooO0o0(), c3345oO0Ooo0O.OooO0o0())) {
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
        return (OooO0O0().hashCode() * 31) + OooO0o0().hashCode();
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return InterfaceC2197nc.OooO00o.OooO0O0(this);
    }

    @InterfaceC1993ka
    public String toString() {
        return OooO0O0() + "..<" + OooO0o0();
    }
}
