package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class o0OO000O<E> extends AbstractC0878OooOo00<E> {
    public o0OO000O(@InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        super(interfaceC4234oo0OO00);
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    public final boolean OooOooo() {
        return false;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    public final boolean Oooo000() {
        return false;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public Object Oooo0O0(E e) {
        InterfaceC1152Wk<?> interfaceC1152WkOoooO0O;
        do {
            Object objOooo0O0 = super.Oooo0O0(e);
            C1514dx c1514dx = C0877OooOo0.OooO0Oo;
            if (objOooo0O0 == c1514dx) {
                return c1514dx;
            }
            if (objOooo0O0 != C0877OooOo0.OooO0o0) {
                if (objOooo0O0 instanceof C3082o0ooOO0O) {
                    return objOooo0O0;
                }
                throw new IllegalStateException(("Invalid offerInternal result " + objOooo0O0).toString());
            }
            interfaceC1152WkOoooO0O = OoooO0O(e);
            if (interfaceC1152WkOoooO0O == null) {
                return c1514dx;
            }
        } while (!(interfaceC1152WkOoooO0O instanceof C3082o0ooOO0O));
        return interfaceC1152WkOoooO0O;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC1993ka
    public Object Oooo0OO(E e, @InterfaceC1993ka InterfaceC0787Mp<?> interfaceC0787Mp) {
        Object objOooOO0o;
        while (true) {
            if (Oooooo0()) {
                objOooOO0o = super.Oooo0OO(e, interfaceC0787Mp);
            } else {
                objOooOO0o = interfaceC0787Mp.OooOO0o(OooOO0O(e));
                if (objOooOO0o == null) {
                    objOooOO0o = C0877OooOo0.OooO0Oo;
                }
            }
            if (objOooOO0o == C0934Op.OooO0Oo()) {
                return C0934Op.OooO0Oo();
            }
            C1514dx c1514dx = C0877OooOo0.OooO0Oo;
            if (objOooOO0o == c1514dx) {
                return c1514dx;
            }
            if (objOooOO0o != C0877OooOo0.OooO0o0 && objOooOO0o != C2954o0oO0Ooo.OooO0O0) {
                if (objOooOO0o instanceof C3082o0ooOO0O) {
                    return objOooOO0o;
                }
                throw new IllegalStateException(("Invalid result " + objOooOO0o).toString());
            }
        }
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public final boolean Oooooo() {
        return true;
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public final boolean OoooooO() {
        return true;
    }

    @Override // com.ninja.engine.AbstractC0878OooOo00
    public void ooOO(@InterfaceC1993ka Object obj, @InterfaceC1993ka C3082o0ooOO0O<?> c3082o0ooOO0O) {
        C1266aE c1266aEOooO0OO = null;
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                C1266aE c1266aEOooO0OO2 = null;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    AbstractC1137Vp abstractC1137Vp = (AbstractC1137Vp) arrayList.get(size);
                    if (abstractC1137Vp instanceof AbstractC0908Oooo0oO.OooO00o) {
                        InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooOOoo;
                        c1266aEOooO0OO2 = interfaceC4234oo0OO00 != null ? C1562ec.OooO0OO(interfaceC4234oo0OO00, ((AbstractC0908Oooo0oO.OooO00o) abstractC1137Vp).OooOo0O, c1266aEOooO0OO2) : null;
                    } else {
                        abstractC1137Vp.o0000OO(c3082o0ooOO0O);
                    }
                }
                c1266aEOooO0OO = c1266aEOooO0OO2;
            } else {
                AbstractC1137Vp abstractC1137Vp2 = (AbstractC1137Vp) obj;
                if (abstractC1137Vp2 instanceof AbstractC0908Oooo0oO.OooO00o) {
                    InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO01 = this.OooOOoo;
                    if (interfaceC4234oo0OO01 != null) {
                        c1266aEOooO0OO = C1562ec.OooO0OO(interfaceC4234oo0OO01, ((AbstractC0908Oooo0oO.OooO00o) abstractC1137Vp2).OooOo0O, null);
                    }
                } else {
                    abstractC1137Vp2.o0000OO(c3082o0ooOO0O);
                }
            }
        }
        if (c1266aEOooO0OO != null) {
            throw c1266aEOooO0OO;
        }
    }
}
