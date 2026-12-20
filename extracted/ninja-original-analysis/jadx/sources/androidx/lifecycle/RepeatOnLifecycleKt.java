package androidx.lifecycle;

import com.ninja.engine.C1736hE;
import com.ninja.engine.C3368oO0o0O0O;
import com.ninja.engine.C4721oooO00O0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC3366oO0o0O0;
import com.ninja.engine.InterfaceC3787oOo00OOO;
import com.ninja.engine.InterfaceC4244oo0OO0oo;
import com.ninja.engine.O0O000O;

/* JADX INFO: loaded from: classes.dex */
public final class RepeatOnLifecycleKt {
    @InterfaceC0687Ja
    public static final Object OooO00o(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (oooO0O0 == AbstractC0265OooO0oo.OooO0O0.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        }
        if (abstractC0265OooO0oo.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            return C1736hE.OooO00o;
        }
        Object objOooO0oO = C3368oO0o0O0O.OooO0oO(new RepeatOnLifecycleKt$repeatOnLifecycle$3(abstractC0265OooO0oo, oooO0O0, interfaceC4244oo0OO0oo, null), interfaceC3787oOo00OOO);
        return objOooO0oO == C4721oooO00O0.OooOO0o() ? objOooO0oO : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public static final Object OooO0O0(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooO00o = OooO00o(o0o000o.OooO00o(), oooO0O0, interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
        return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
    }
}
