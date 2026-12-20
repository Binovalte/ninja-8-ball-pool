package com.bumptech.glide.manager;

import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.OooOOO;
import com.ninja.engine.C1465dF;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2873o0o00000;
import com.ninja.engine.InterfaceC2874o0o0000O;
import com.ninja.engine.O00ooooO;
import com.ninja.engine.O0O000O;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class LifecycleLifecycle implements O00ooooO, InterfaceC2874o0o0000O {

    @InterfaceC1485da
    public final Set<InterfaceC2873o0o00000> OooOOoo = new HashSet();

    @InterfaceC1485da
    public final AbstractC0265OooO0oo OooOo00;

    public LifecycleLifecycle(AbstractC0265OooO0oo abstractC0265OooO0oo) {
        this.OooOo00 = abstractC0265OooO0oo;
        abstractC0265OooO0oo.OooO00o(this);
    }

    @Override // com.ninja.engine.O00ooooO
    public void OooO0o(@InterfaceC1485da InterfaceC2873o0o00000 interfaceC2873o0o00000) {
        this.OooOOoo.remove(interfaceC2873o0o00000);
    }

    @Override // com.ninja.engine.O00ooooO
    public void OooO0o0(@InterfaceC1485da InterfaceC2873o0o00000 interfaceC2873o0o00000) {
        this.OooOOoo.add(interfaceC2873o0o00000);
        if (this.OooOo00.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            interfaceC2873o0o00000.OooOO0();
        } else if (this.OooOo00.OooO0O0().OooO0Oo(AbstractC0265OooO0oo.OooO0O0.STARTED)) {
            interfaceC2873o0o00000.OooO0O0();
        } else {
            interfaceC2873o0o00000.OooOOO0();
        }
    }

    @OooOOO(AbstractC0265OooO0oo.OooO00o.ON_DESTROY)
    public void onDestroy(@InterfaceC1485da O0O000O o0o000o) {
        Iterator it = C1465dF.OooOO0o(this.OooOOoo).iterator();
        while (it.hasNext()) {
            ((InterfaceC2873o0o00000) it.next()).OooOO0();
        }
        o0o000o.OooO00o().OooO0Oo(this);
    }

    @OooOOO(AbstractC0265OooO0oo.OooO00o.ON_START)
    public void onStart(@InterfaceC1485da O0O000O o0o000o) {
        Iterator it = C1465dF.OooOO0o(this.OooOOoo).iterator();
        while (it.hasNext()) {
            ((InterfaceC2873o0o00000) it.next()).OooO0O0();
        }
    }

    @OooOOO(AbstractC0265OooO0oo.OooO00o.ON_STOP)
    public void onStop(@InterfaceC1485da O0O000O o0o000o) {
        Iterator it = C1465dF.OooOO0o(this.OooOOoo).iterator();
        while (it.hasNext()) {
            ((InterfaceC2873o0o00000) it.next()).OooOOO0();
        }
    }
}
