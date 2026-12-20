package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO00OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3200oO00OOO {

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public final Object OooO00o;

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public final AbstractC2890o0o00OOO OooO0O0;

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public final InterfaceC4234oo0OO00<Throwable, C1736hE> OooO0OO;

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public final Object OooO0Oo;

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public final Throwable OooO0o0;

    /* JADX WARN: Multi-variable type inference failed */
    public C3200oO00OOO(@InterfaceC0687Ja Object obj, @InterfaceC0687Ja AbstractC2890o0o00OOO abstractC2890o0o00OOO, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, @InterfaceC0687Ja Object obj2, @InterfaceC0687Ja Throwable th) {
        this.OooO00o = obj;
        this.OooO0O0 = abstractC2890o0o00OOO;
        this.OooO0OO = interfaceC4234oo0OO00;
        this.OooO0Oo = obj2;
        this.OooO0o0 = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C3200oO00OOO OooO0oO(C3200oO00OOO c3200oO00OOO, Object obj, AbstractC2890o0o00OOO abstractC2890o0o00OOO, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = c3200oO00OOO.OooO00o;
        }
        if ((i & 2) != 0) {
            abstractC2890o0o00OOO = c3200oO00OOO.OooO0O0;
        }
        AbstractC2890o0o00OOO abstractC2890o0o00OOO2 = abstractC2890o0o00OOO;
        if ((i & 4) != 0) {
            interfaceC4234oo0OO00 = c3200oO00OOO.OooO0OO;
        }
        InterfaceC4234oo0OO00 interfaceC4234oo0OO01 = interfaceC4234oo0OO00;
        if ((i & 8) != 0) {
            obj2 = c3200oO00OOO.OooO0Oo;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = c3200oO00OOO.OooO0o0;
        }
        return c3200oO00OOO.OooO0o(obj, abstractC2890o0o00OOO2, interfaceC4234oo0OO01, obj4, th);
    }

    public final void OooO(@InterfaceC1993ka C2897o0o00o0<?> c2897o0o00o0, @InterfaceC1993ka Throwable th) {
        AbstractC2890o0o00OOO abstractC2890o0o00OOO = this.OooO0O0;
        if (abstractC2890o0o00OOO != null) {
            c2897o0o00o0.OooOO0o(abstractC2890o0o00OOO, th);
        }
        InterfaceC4234oo0OO00<Throwable, C1736hE> interfaceC4234oo0OO00 = this.OooO0OO;
        if (interfaceC4234oo0OO00 != null) {
            c2897o0o00o0.OooOOo(interfaceC4234oo0OO00, th);
        }
    }

    @InterfaceC0687Ja
    public final Object OooO00o() {
        return this.OooO00o;
    }

    @InterfaceC0687Ja
    public final AbstractC2890o0o00OOO OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC0687Ja
    public final InterfaceC4234oo0OO00<Throwable, C1736hE> OooO0OO() {
        return this.OooO0OO;
    }

    @InterfaceC0687Ja
    public final Object OooO0Oo() {
        return this.OooO0Oo;
    }

    @InterfaceC1993ka
    public final C3200oO00OOO OooO0o(@InterfaceC0687Ja Object obj, @InterfaceC0687Ja AbstractC2890o0o00OOO abstractC2890o0o00OOO, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, @InterfaceC0687Ja Object obj2, @InterfaceC0687Ja Throwable th) {
        return new C3200oO00OOO(obj, abstractC2890o0o00OOO, interfaceC4234oo0OO00, obj2, th);
    }

    @InterfaceC0687Ja
    public final Throwable OooO0o0() {
        return this.OooO0o0;
    }

    public final boolean OooO0oo() {
        return this.OooO0o0 != null;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3200oO00OOO)) {
            return false;
        }
        C3200oO00OOO c3200oO00OOO = (C3200oO00OOO) obj;
        return C4897ooooo0.OooO0oO(this.OooO00o, c3200oO00OOO.OooO00o) && C4897ooooo0.OooO0oO(this.OooO0O0, c3200oO00OOO.OooO0O0) && C4897ooooo0.OooO0oO(this.OooO0OO, c3200oO00OOO.OooO0OO) && C4897ooooo0.OooO0oO(this.OooO0Oo, c3200oO00OOO.OooO0Oo) && C4897ooooo0.OooO0oO(this.OooO0o0, c3200oO00OOO.OooO0o0);
    }

    public int hashCode() {
        Object obj = this.OooO00o;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        AbstractC2890o0o00OOO abstractC2890o0o00OOO = this.OooO0O0;
        int iHashCode2 = (iHashCode + (abstractC2890o0o00OOO == null ? 0 : abstractC2890o0o00OOO.hashCode())) * 31;
        InterfaceC4234oo0OO00<Throwable, C1736hE> interfaceC4234oo0OO00 = this.OooO0OO;
        int iHashCode3 = (iHashCode2 + (interfaceC4234oo0OO00 == null ? 0 : interfaceC4234oo0OO00.hashCode())) * 31;
        Object obj2 = this.OooO0Oo;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.OooO0o0;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    @InterfaceC1993ka
    public String toString() {
        return "CompletedContinuation(result=" + this.OooO00o + ", cancelHandler=" + this.OooO0O0 + ", onCancellation=" + this.OooO0OO + ", idempotentResume=" + this.OooO0Oo + ", cancelCause=" + this.OooO0o0 + ')';
    }

    public /* synthetic */ C3200oO00OOO(Object obj, AbstractC2890o0o00OOO abstractC2890o0o00OOO, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, Object obj2, Throwable th, int i, C3469oOO000oo c3469oOO000oo) {
        this(obj, (i & 2) != 0 ? null : abstractC2890o0o00OOO, (i & 4) != 0 ? null : interfaceC4234oo0OO00, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
