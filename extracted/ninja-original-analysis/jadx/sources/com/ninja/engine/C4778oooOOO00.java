package com.ninja.engine;

import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oooOOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4778oooOOO00 {
    public static /* synthetic */ void OooO(InterfaceC3333oO0OoO interfaceC3333oO0OoO, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        C4775oooOO0oo.OooO0o(interfaceC3333oO0OoO, cancellationException);
    }

    @InterfaceC1993ka
    public static final InterfaceC3195oO00OO OooO00o(@InterfaceC0687Ja InterfaceC4709oooO interfaceC4709oooO) {
        return new C4774oooOO0o0(interfaceC4709oooO);
    }

    @InterfaceC4821oooOooO0(name = "Job")
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ InterfaceC4709oooO OooO0O0(InterfaceC4709oooO interfaceC4709oooO) {
        return C4775oooOO0oo.OooO00o(interfaceC4709oooO);
    }

    public static /* synthetic */ InterfaceC3195oO00OO OooO0OO(InterfaceC4709oooO interfaceC4709oooO, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC4709oooO = null;
        }
        return C4775oooOO0oo.OooO00o(interfaceC4709oooO);
    }

    public static /* synthetic */ InterfaceC4709oooO OooO0Oo(InterfaceC4709oooO interfaceC4709oooO, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC4709oooO = null;
        }
        return OooO0O0(interfaceC4709oooO);
    }

    public static final void OooO0o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC0687Ja CancellationException cancellationException) {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO != null) {
            interfaceC4709oooO.OooO0Oo(cancellationException);
        }
    }

    public static final void OooO0oO(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, @InterfaceC1993ka String str, @InterfaceC0687Ja Throwable th) {
        interfaceC4709oooO.OooO0Oo(C3842oOoOOO0o.OooO00o(str, th));
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ boolean OooO0oo(InterfaceC3333oO0OoO interfaceC3333oO0OoO, Throwable th) throws Throwable {
        InterfaceC3333oO0OoO.OooO0O0 OooO0O0 = interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O);
        C4779oooOOO0O c4779oooOOO0O = OooO0O0 instanceof C4779oooOOO0O ? (C4779oooOOO0O) OooO0O0 : null;
        if (c4779oooOOO0O == null) {
            return false;
        }
        c4779oooOOO0O.o0ooOO0(OooOoo0(th, c4779oooOOO0O));
        return true;
    }

    public static /* synthetic */ void OooOO0(InterfaceC4709oooO interfaceC4709oooO, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        C4775oooOO0oo.OooO0oO(interfaceC4709oooO, str, th);
    }

    public static /* synthetic */ boolean OooOO0O(InterfaceC3333oO0OoO interfaceC3333oO0OoO, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        return OooO0oo(interfaceC3333oO0OoO, th);
    }

    @InterfaceC0687Ja
    public static final Object OooOO0o(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO, null, 1, null);
        Object objOooooo = interfaceC4709oooO.Oooooo(interfaceC3787oOo00OOO);
        return objOooooo == C4721oooO00O0.OooOO0o() ? objOooooo : C1736hE.OooO00o;
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void OooOOO(InterfaceC3333oO0OoO interfaceC3333oO0OoO, Throwable th) throws Throwable {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO == null) {
            return;
        }
        for (InterfaceC4709oooO interfaceC4709oooO2 : interfaceC4709oooO.OooOoOO()) {
            C4779oooOOO0O c4779oooOOO0O = interfaceC4709oooO2 instanceof C4779oooOOO0O ? (C4779oooOOO0O) interfaceC4709oooO2 : null;
            if (c4779oooOOO0O != null) {
                c4779oooOOO0O.o0ooOO0(OooOoo0(th, interfaceC4709oooO));
            }
        }
    }

    public static final void OooOOOO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC0687Ja CancellationException cancellationException) {
        InterfaceC1367bq<InterfaceC4709oooO> interfaceC1367bqOooOoOO;
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO == null || (interfaceC1367bqOooOoOO = interfaceC4709oooO.OooOoOO()) == null) {
            return;
        }
        Iterator<InterfaceC4709oooO> it = interfaceC1367bqOooOoOO.iterator();
        while (it.hasNext()) {
            it.next().OooO0Oo(cancellationException);
        }
    }

    public static final void OooOOo(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, @InterfaceC0687Ja CancellationException cancellationException) {
        Iterator<InterfaceC4709oooO> it = interfaceC4709oooO.OooOoOO().iterator();
        while (it.hasNext()) {
            it.next().OooO0Oo(cancellationException);
        }
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void OooOOo0(InterfaceC4709oooO interfaceC4709oooO, Throwable th) throws Throwable {
        for (InterfaceC4709oooO interfaceC4709oooO2 : interfaceC4709oooO.OooOoOO()) {
            C4779oooOOO0O c4779oooOOO0O = interfaceC4709oooO2 instanceof C4779oooOOO0O ? (C4779oooOOO0O) interfaceC4709oooO2 : null;
            if (c4779oooOOO0O != null) {
                c4779oooOOO0O.o0ooOO0(OooOoo0(th, interfaceC4709oooO));
            }
        }
    }

    public static /* synthetic */ void OooOOoo(InterfaceC3333oO0OoO interfaceC3333oO0OoO, Throwable th, int i, Object obj) throws Throwable {
        if ((i & 1) != 0) {
            th = null;
        }
        OooOOO(interfaceC3333oO0OoO, th);
    }

    public static final void OooOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO != null) {
            C4775oooOO0oo.OooOoOO(interfaceC4709oooO);
        }
    }

    public static /* synthetic */ void OooOo0(InterfaceC4709oooO interfaceC4709oooO, Throwable th, int i, Object obj) throws Throwable {
        if ((i & 1) != 0) {
            th = null;
        }
        OooOOo0(interfaceC4709oooO, th);
    }

    public static /* synthetic */ void OooOo00(InterfaceC3333oO0OoO interfaceC3333oO0OoO, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        C4775oooOO0oo.OooOOOO(interfaceC3333oO0OoO, cancellationException);
    }

    public static /* synthetic */ void OooOo0O(InterfaceC4709oooO interfaceC4709oooO, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        C4775oooOO0oo.OooOOo(interfaceC4709oooO, cancellationException);
    }

    @InterfaceC1993ka
    public static final oOOO0OO0 OooOo0o(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO, @InterfaceC1993ka oOOO0OO0 oooo0oo0) {
        return interfaceC4709oooO.OoooOo0(new oOOO0OOO(oooo0oo0));
    }

    @InterfaceC1993ka
    public static final InterfaceC4709oooO OooOoO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO != null) {
            return interfaceC4709oooO;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + interfaceC3333oO0OoO).toString());
    }

    public static final void OooOoO0(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
        if (!interfaceC4709oooO.OooO0o0()) {
            throw interfaceC4709oooO.OoooO0O();
        }
    }

    public static final boolean OooOoOO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O);
        return interfaceC4709oooO != null && interfaceC4709oooO.OooO0o0();
    }

    public static final Throwable OooOoo0(Throwable th, InterfaceC4709oooO interfaceC4709oooO) {
        return th == null ? new C4822oooOooOO("Job was cancelled", null, interfaceC4709oooO) : th;
    }
}
