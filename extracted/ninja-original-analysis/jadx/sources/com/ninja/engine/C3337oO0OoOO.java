package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0OoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3337oO0OoOO {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4564ooOOOooo
    public static final <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0O0, "<this>");
        C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
        if (!(oooO0OO instanceof AbstractC0886OooOoO0)) {
            if (oooO0O0.getKey() == oooO0OO) {
                return oooO0O0;
            }
            return null;
        }
        AbstractC0886OooOoO0 abstractC0886OooOoO0 = (AbstractC0886OooOoO0) oooO0OO;
        if (!abstractC0886OooOoO0.OooO00o(oooO0O0.getKey())) {
            return null;
        }
        E e = (E) abstractC0886OooOoO0.OooO0O0(oooO0O0);
        if (e instanceof InterfaceC3333oO0OoO.OooO0O0) {
            return e;
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4564ooOOOooo
    public static final InterfaceC3333oO0OoO OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0O0, "<this>");
        C4897ooooo0.OooOOOo(oooO0OO, C1167Xf.OooOO0);
        if (!(oooO0OO instanceof AbstractC0886OooOoO0)) {
            return oooO0O0.getKey() == oooO0OO ? C3750oOOooOo.OooOOoo : oooO0O0;
        }
        AbstractC0886OooOoO0 abstractC0886OooOoO0 = (AbstractC0886OooOoO0) oooO0OO;
        return (!abstractC0886OooOoO0.OooO00o(oooO0O0.getKey()) || abstractC0886OooOoO0.OooO0O0(oooO0O0) == null) ? oooO0O0 : C3750oOOooOo.OooOOoo;
    }
}
