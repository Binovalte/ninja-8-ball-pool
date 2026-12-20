package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1215Ym
@InterfaceC5048qt(version = "1.3")
public abstract class AbstractC1505dq<T> {
    @InterfaceC0687Ja
    public abstract Object OooO00o(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);

    @InterfaceC0687Ja
    public final Object OooO0O0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO0oo = OooO0oo(interfaceC1367bq.iterator(), interfaceC3787oOo00OOO);
        return objOooO0oo == C4721oooO00O0.OooOO0o() ? objOooO0oo : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public final Object OooO0oO(@InterfaceC1993ka Iterable<? extends T> iterable, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return C1736hE.OooO00o;
        }
        Object objOooO0oo = OooO0oo(iterable.iterator(), interfaceC3787oOo00OOO);
        return objOooO0oo == C4721oooO00O0.OooOO0o() ? objOooO0oo : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public abstract Object OooO0oo(@InterfaceC1993ka Iterator<? extends T> it, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO);
}
