package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0O00OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2611o0O00OO {
    public AbstractC2614o0O00OoO<?> OooO00o;

    public abstract void OooO00o(@InterfaceC1993ka AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO, @InterfaceC0687Ja Object obj);

    @InterfaceC1993ka
    public final AbstractC2614o0O00OoO<?> OooO0O0() {
        AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO = this.OooO00o;
        if (abstractC2614o0O00OoO != null) {
            return abstractC2614o0O00OoO;
        }
        C4897ooooo0.OoooO0O("atomicOp");
        return null;
    }

    @InterfaceC0687Ja
    public abstract Object OooO0OO(@InterfaceC1993ka AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO);

    public final void OooO0Oo(@InterfaceC1993ka AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO) {
        this.OooO00o = abstractC2614o0O00OoO;
    }
}
