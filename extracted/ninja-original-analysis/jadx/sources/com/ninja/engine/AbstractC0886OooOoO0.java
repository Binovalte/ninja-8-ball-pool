package com.ninja.engine;

import com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0;

/* JADX INFO: renamed from: com.ninja.engine.OooOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
@InterfaceC4564ooOOOooo
public abstract class AbstractC0886OooOoO0<B extends InterfaceC3333oO0OoO.OooO0O0, E extends B> implements InterfaceC3333oO0OoO.OooO0OO<E> {

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<InterfaceC3333oO0OoO.OooO0O0, E> OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO.OooO0OO<?> OooOo00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.ninja.engine.oO0OoO$OooO0OO<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.ninja.engine.oo0OO00<? super com.ninja.engine.oO0OoO$OooO0O0, ? extends E extends B>, com.ninja.engine.oo0OO00<com.ninja.engine.oO0OoO$OooO0O0, E extends B>, java.lang.Object] */
    public AbstractC0886OooOoO0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<B> oooO0OO, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3333oO0OoO.OooO0O0, ? extends E> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(oooO0OO, "baseKey");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "safeCast");
        this.OooOOoo = interfaceC4234oo0OO00;
        this.OooOo00 = oooO0OO instanceof AbstractC0886OooOoO0 ? (InterfaceC3333oO0OoO.OooO0OO<B>) ((AbstractC0886OooOoO0) oooO0OO).OooOo00 : oooO0OO;
    }

    public final boolean OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
        return oooO0OO == this || this.OooOo00 == oooO0OO;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lcom/ninja/engine/oO0OoO$OooO0O0;)TE; */
    @InterfaceC0687Ja
    public final InterfaceC3333oO0OoO.OooO0O0 OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
        C4897ooooo0.OooOOOo(oooO0O0, "element");
        return (InterfaceC3333oO0OoO.OooO0O0) this.OooOOoo.OooOoO(oooO0O0);
    }
}
