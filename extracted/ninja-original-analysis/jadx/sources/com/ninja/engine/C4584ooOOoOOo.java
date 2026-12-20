package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4584ooOOoOOo {

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public final Object OooO00o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC4234oo0OO00<Throwable, C1736hE> OooO0O0;

    /* JADX WARN: Multi-variable type inference failed */
    public C4584ooOOoOOo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        this.OooO00o = obj;
        this.OooO0O0 = interfaceC4234oo0OO00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C4584ooOOoOOo OooO0Oo(C4584ooOOoOOo c4584ooOOoOOo, Object obj, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = c4584ooOOoOOo.OooO00o;
        }
        if ((i & 2) != 0) {
            interfaceC4234oo0OO00 = c4584ooOOoOOo.OooO0O0;
        }
        return c4584ooOOoOOo.OooO0OO(obj, interfaceC4234oo0OO00);
    }

    @InterfaceC0687Ja
    public final Object OooO00o() {
        return this.OooO00o;
    }

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<Throwable, C1736hE> OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC1993ka
    public final C4584ooOOoOOo OooO0OO(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        return new C4584ooOOoOOo(obj, interfaceC4234oo0OO00);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4584ooOOoOOo)) {
            return false;
        }
        C4584ooOOoOOo c4584ooOOoOOo = (C4584ooOOoOOo) obj;
        return C4897ooooo0.OooO0oO(this.OooO00o, c4584ooOOoOOo.OooO00o) && C4897ooooo0.OooO0oO(this.OooO0O0, c4584ooOOoOOo.OooO0O0);
    }

    public int hashCode() {
        Object obj = this.OooO00o;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.OooO0O0.hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return "CompletedWithCancellation(result=" + this.OooO00o + ", onCancellation=" + this.OooO0O0 + ')';
    }
}
