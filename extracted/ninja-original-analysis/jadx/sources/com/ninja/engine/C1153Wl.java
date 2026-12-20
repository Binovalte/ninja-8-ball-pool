package com.ninja.engine;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ninja.engine.Wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1153Wl {
    public static final String OooO0Oo = "RequestTracker";
    public final Set<InterfaceC0751Ll> OooO00o = Collections.newSetFromMap(new WeakHashMap());
    public final Set<InterfaceC0751Ll> OooO0O0 = new HashSet();
    public boolean OooO0OO;

    public void OooO(@InterfaceC1485da InterfaceC0751Ll interfaceC0751Ll) {
        this.OooO00o.add(interfaceC0751Ll);
        if (!this.OooO0OO) {
            interfaceC0751Ll.OooOO0O();
            return;
        }
        interfaceC0751Ll.clear();
        Log.isLoggable(OooO0Oo, 2);
        this.OooO0O0.add(interfaceC0751Ll);
    }

    @PH
    public void OooO00o(InterfaceC0751Ll interfaceC0751Ll) {
        this.OooO00o.add(interfaceC0751Ll);
    }

    public boolean OooO0O0(@InterfaceC0711Ka InterfaceC0751Ll interfaceC0751Ll) {
        boolean z = true;
        if (interfaceC0751Ll == null) {
            return true;
        }
        boolean zRemove = this.OooO00o.remove(interfaceC0751Ll);
        if (!this.OooO0O0.remove(interfaceC0751Ll) && !zRemove) {
            z = false;
        }
        if (z) {
            interfaceC0751Ll.clear();
        }
        return z;
    }

    public void OooO0OO() {
        Iterator it = C1465dF.OooOO0o(this.OooO00o).iterator();
        while (it.hasNext()) {
            OooO0O0((InterfaceC0751Ll) it.next());
        }
        this.OooO0O0.clear();
    }

    public boolean OooO0Oo() {
        return this.OooO0OO;
    }

    public void OooO0o() {
        this.OooO0OO = true;
        for (InterfaceC0751Ll interfaceC0751Ll : C1465dF.OooOO0o(this.OooO00o)) {
            if (interfaceC0751Ll.isRunning()) {
                interfaceC0751Ll.OooO0o();
                this.OooO0O0.add(interfaceC0751Ll);
            }
        }
    }

    public void OooO0o0() {
        this.OooO0OO = true;
        for (InterfaceC0751Ll interfaceC0751Ll : C1465dF.OooOO0o(this.OooO00o)) {
            if (interfaceC0751Ll.isRunning() || interfaceC0751Ll.OooOO0o()) {
                interfaceC0751Ll.clear();
                this.OooO0O0.add(interfaceC0751Ll);
            }
        }
    }

    public void OooO0oO() {
        for (InterfaceC0751Ll interfaceC0751Ll : C1465dF.OooOO0o(this.OooO00o)) {
            if (!interfaceC0751Ll.OooOO0o() && !interfaceC0751Ll.OooOO0()) {
                interfaceC0751Ll.clear();
                if (this.OooO0OO) {
                    this.OooO0O0.add(interfaceC0751Ll);
                } else {
                    interfaceC0751Ll.OooOO0O();
                }
            }
        }
    }

    public void OooO0oo() {
        this.OooO0OO = false;
        for (InterfaceC0751Ll interfaceC0751Ll : C1465dF.OooOO0o(this.OooO00o)) {
            if (!interfaceC0751Ll.OooOO0o() && !interfaceC0751Ll.isRunning()) {
                interfaceC0751Ll.OooOO0O();
            }
        }
        this.OooO0O0.clear();
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.OooO00o.size() + ", isPaused=" + this.OooO0OO + "}";
    }
}
