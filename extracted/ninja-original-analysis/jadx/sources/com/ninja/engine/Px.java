package com.ninja.engine;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Px implements InterfaceC2873o0o00000 {
    public final Set<Nx<?>> OooOOoo = Collections.newSetFromMap(new WeakHashMap());

    public void OooO00o() {
        this.OooOOoo.clear();
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooO0O0() {
        Iterator it = C1465dF.OooOO0o(this.OooOOoo).iterator();
        while (it.hasNext()) {
            ((Nx) it.next()).OooO0O0();
        }
    }

    @InterfaceC1485da
    public List<Nx<?>> OooO0OO() {
        return C1465dF.OooOO0o(this.OooOOoo);
    }

    public void OooO0Oo(@InterfaceC1485da Nx<?> nx) {
        this.OooOOoo.add(nx);
    }

    public void OooO0o0(@InterfaceC1485da Nx<?> nx) {
        this.OooOOoo.remove(nx);
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooOO0() {
        Iterator it = C1465dF.OooOO0o(this.OooOOoo).iterator();
        while (it.hasNext()) {
            ((Nx) it.next()).OooOO0();
        }
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooOOO0() {
        Iterator it = C1465dF.OooOO0o(this.OooOOoo).iterator();
        while (it.hasNext()) {
            ((Nx) it.next()).OooOOO0();
        }
    }
}
