package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2216nr extends AbstractC0913OoooO0<C2075lr<?>> {

    @InterfaceC4816oooOoo0
    public long OooO00o = -1;

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public InterfaceC3787oOo00OOO<? super C1736hE> OooO0O0;

    @Override // com.ninja.engine.AbstractC0913OoooO0
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1993ka C2075lr<?> c2075lr) {
        if (this.OooO00o >= 0) {
            return false;
        }
        this.OooO00o = c2075lr.OooooOo();
        return true;
    }

    @Override // com.ninja.engine.AbstractC0913OoooO0
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public InterfaceC3787oOo00OOO<C1736hE>[] OooO0O0(@InterfaceC1993ka C2075lr<?> c2075lr) {
        long j = this.OooO00o;
        this.OooO00o = -1L;
        this.OooO0O0 = null;
        return c2075lr.OooooOO(j);
    }
}
