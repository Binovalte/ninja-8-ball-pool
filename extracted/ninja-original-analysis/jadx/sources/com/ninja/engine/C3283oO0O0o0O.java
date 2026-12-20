package com.ninja.engine;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3283oO0O0o0O {

    @InterfaceC1993ka
    public final Set<InterfaceC0799Nb> OooO00o = new CopyOnWriteArraySet();

    @InterfaceC0687Ja
    public volatile Context OooO0O0;

    public final void OooO00o(@InterfaceC1993ka InterfaceC0799Nb interfaceC0799Nb) {
        C4897ooooo0.OooOOOo(interfaceC0799Nb, "listener");
        Context context = this.OooO0O0;
        if (context != null) {
            interfaceC0799Nb.OooO00o(context);
        }
        this.OooO00o.add(interfaceC0799Nb);
    }

    public final void OooO0O0() {
        this.OooO0O0 = null;
    }

    public final void OooO0OO(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        this.OooO0O0 = context;
        Iterator<InterfaceC0799Nb> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(context);
        }
    }

    @InterfaceC0687Ja
    public final Context OooO0Oo() {
        return this.OooO0O0;
    }

    public final void OooO0o0(@InterfaceC1993ka InterfaceC0799Nb interfaceC0799Nb) {
        C4897ooooo0.OooOOOo(interfaceC0799Nb, "listener");
        this.OooO00o.remove(interfaceC0799Nb);
    }
}
