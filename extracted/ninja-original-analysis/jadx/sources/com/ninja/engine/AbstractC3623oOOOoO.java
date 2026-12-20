package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3623oOOOoO<T> extends Qx {

    @InterfaceC4816oooOoo0
    public int OooOo0;

    public AbstractC3623oOOOoO(int i) {
        this.OooOo0 = i;
    }

    @InterfaceC1993ka
    public abstract InterfaceC3787oOo00OOO<T> OooO0Oo();

    @InterfaceC0687Ja
    public Throwable OooO0o(@InterfaceC0687Ja Object obj) {
        C3790oOo00Oo0 c3790oOo00Oo0 = obj instanceof C3790oOo00Oo0 ? (C3790oOo00Oo0) obj : null;
        if (c3790oOo00Oo0 != null) {
            return c3790oOo00Oo0.OooO00o;
        }
        return null;
    }

    public final void OooO0oo(@InterfaceC0687Ja Throwable th, @InterfaceC0687Ja Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            C3844oOoOOOO0.OooO00o(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        C4897ooooo0.OooOOO0(th);
        C3361oO0o0000.OooO0O0(OooO0Oo().OooO(), new C3370oO0o0OO("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    @InterfaceC0687Ja
    public abstract Object OooOO0();

    @Override // java.lang.Runnable
    public final void run() {
        Object objOooO0O0;
        Object objOooO0O1;
        Object objOooO0O2;
        Rx rx = this.OooOo00;
        try {
            C3455oOO c3455oOO = (C3455oOO) OooO0Oo();
            InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = c3455oOO.OooOo0o;
            Object obj = c3455oOO.OooOoO0;
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO.OooO();
            Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoOOooO, obj);
            C1393cE<?> c1393cEOooO0oO = objOooO0OO != Xy.OooO00o ? C3344oO0Ooo0.OooO0oO(interfaceC3787oOo00OOO, interfaceC3333oO0OoOOooO, objOooO0OO) : null;
            try {
                InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO2 = interfaceC3787oOo00OOO.OooO();
                Object objOooOO0 = OooOO0();
                Throwable thOooO0o = OooO0o(objOooOO0);
                InterfaceC4709oooO interfaceC4709oooO = (thOooO0o == null && C3557oOOO00.OooO0OO(this.OooOo0)) ? (InterfaceC4709oooO) interfaceC3333oO0OoOOooO2.OooO0O0(InterfaceC4709oooO.OooOO0O) : null;
                if (interfaceC4709oooO != null && !interfaceC4709oooO.OooO0o0()) {
                    CancellationException cancellationExceptionOoooO0O = interfaceC4709oooO.OoooO0O();
                    OooO0O0(objOooOO0, cancellationExceptionOoooO0O);
                    C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                    objOooO0O1 = C1241Zm.OooO0O0(C1301an.OooO00o(cancellationExceptionOoooO0O));
                } else if (thOooO0o != null) {
                    C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                    objOooO0O1 = C1241Zm.OooO0O0(C1301an.OooO00o(thOooO0o));
                } else {
                    C1241Zm.OooO00o oooO00o3 = C1241Zm.OooOo00;
                    objOooO0O1 = C1241Zm.OooO0O0(OooO0oO(objOooOO0));
                }
                interfaceC3787oOo00OOO.OooOo0O(objOooO0O1);
                C1736hE c1736hE = C1736hE.OooO00o;
                if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                    Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO);
                }
                try {
                    C1241Zm.OooO00o oooO00o4 = C1241Zm.OooOo00;
                    rx.Oooo0OO();
                    objOooO0O2 = C1241Zm.OooO0O0(c1736hE);
                } catch (Throwable th) {
                    C1241Zm.OooO00o oooO00o5 = C1241Zm.OooOo00;
                    objOooO0O2 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
                }
                OooO0oo(null, C1241Zm.OooO0o0(objOooO0O2));
            } catch (Throwable th2) {
                if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                    Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                C1241Zm.OooO00o oooO00o6 = C1241Zm.OooOo00;
                rx.Oooo0OO();
                objOooO0O0 = C1241Zm.OooO0O0(C1736hE.OooO00o);
            } catch (Throwable th4) {
                C1241Zm.OooO00o oooO00o7 = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th4));
            }
            OooO0oo(th3, C1241Zm.OooO0o0(objOooO0O0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T OooO0oO(@InterfaceC0687Ja Object obj) {
        return obj;
    }

    public void OooO0O0(@InterfaceC0687Ja Object obj, @InterfaceC1993ka Throwable th) {
    }
}
