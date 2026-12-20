package com.ninja.engine;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.AbstractC0265OooO0oo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.ninja.engine.b6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1321b6 {
    public final Runnable OooO00o;
    public final CopyOnWriteArrayList<InterfaceC1853j6> OooO0O0 = new CopyOnWriteArrayList<>();
    public final Map<InterfaceC1853j6, OooO00o> OooO0OO = new HashMap();

    /* JADX INFO: renamed from: com.ninja.engine.b6$OooO00o */
    public static class OooO00o {
        public final AbstractC0265OooO0oo OooO00o;
        public androidx.lifecycle.OooOO0O OooO0O0;

        public OooO00o(@InterfaceC1485da AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1485da androidx.lifecycle.OooOO0O oooOO0O) {
            this.OooO00o = abstractC0265OooO0oo;
            this.OooO0O0 = oooOO0O;
            abstractC0265OooO0oo.OooO00o(oooOO0O);
        }

        public void OooO00o() {
            this.OooO00o.OooO0Oo(this.OooO0O0);
            this.OooO0O0 = null;
        }
    }

    public C1321b6(@InterfaceC1485da Runnable runnable) {
        this.OooO00o = runnable;
    }

    public void OooO(@InterfaceC1485da Menu menu) {
        Iterator<InterfaceC1853j6> it = this.OooO0O0.iterator();
        while (it.hasNext()) {
            it.next().OooO0O0(menu);
        }
    }

    public void OooO0OO(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6) {
        this.OooO0O0.add(interfaceC1853j6);
        this.OooO00o.run();
    }

    public void OooO0Oo(@InterfaceC1485da final InterfaceC1853j6 interfaceC1853j6, @InterfaceC1485da O0O000O o0o000o) {
        OooO0OO(interfaceC1853j6);
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        OooO00o oooO00oRemove = this.OooO0OO.remove(interfaceC1853j6);
        if (oooO00oRemove != null) {
            oooO00oRemove.OooO00o();
        }
        this.OooO0OO.put(interfaceC1853j6, new OooO00o(abstractC0265OooO0ooOooO00o, new androidx.lifecycle.OooOO0O() { // from class: com.ninja.engine.a6
            @Override // androidx.lifecycle.OooOO0O
            public final void OooO0Oo(O0O000O o0o000o2, AbstractC0265OooO0oo.OooO00o oooO00o) {
                this.OooOOoo.OooO0o(interfaceC1853j6, o0o000o2, oooO00o);
            }
        }));
    }

    public final /* synthetic */ void OooO0o(InterfaceC1853j6 interfaceC1853j6, O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o) {
        if (oooO00o == AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
            OooOO0o(interfaceC1853j6);
        }
    }

    @SuppressLint({"LambdaLast"})
    public void OooO0o0(@InterfaceC1485da final InterfaceC1853j6 interfaceC1853j6, @InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da final AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        OooO00o oooO00oRemove = this.OooO0OO.remove(interfaceC1853j6);
        if (oooO00oRemove != null) {
            oooO00oRemove.OooO00o();
        }
        this.OooO0OO.put(interfaceC1853j6, new OooO00o(abstractC0265OooO0ooOooO00o, new androidx.lifecycle.OooOO0O() { // from class: com.ninja.engine.Z5
            @Override // androidx.lifecycle.OooOO0O
            public final void OooO0Oo(O0O000O o0o000o2, AbstractC0265OooO0oo.OooO00o oooO00o) {
                this.OooOOoo.OooO0oO(oooO0O0, interfaceC1853j6, o0o000o2, oooO00o);
            }
        }));
    }

    public final /* synthetic */ void OooO0oO(AbstractC0265OooO0oo.OooO0O0 oooO0O0, InterfaceC1853j6 interfaceC1853j6, O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o) {
        if (oooO00o == AbstractC0265OooO0oo.OooO00o.OooOO0(oooO0O0)) {
            OooO0OO(interfaceC1853j6);
            return;
        }
        if (oooO00o == AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
            OooOO0o(interfaceC1853j6);
        } else if (oooO00o == AbstractC0265OooO0oo.OooO00o.OooO0Oo(oooO0O0)) {
            this.OooO0O0.remove(interfaceC1853j6);
            this.OooO00o.run();
        }
    }

    public void OooO0oo(@InterfaceC1485da Menu menu, @InterfaceC1485da MenuInflater menuInflater) {
        Iterator<InterfaceC1853j6> it = this.OooO0O0.iterator();
        while (it.hasNext()) {
            it.next().OooO0OO(menu, menuInflater);
        }
    }

    public boolean OooOO0(@InterfaceC1485da MenuItem menuItem) {
        Iterator<InterfaceC1853j6> it = this.OooO0O0.iterator();
        while (it.hasNext()) {
            if (it.next().OooO00o(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void OooOO0O(@InterfaceC1485da Menu menu) {
        Iterator<InterfaceC1853j6> it = this.OooO0O0.iterator();
        while (it.hasNext()) {
            it.next().OooO0Oo(menu);
        }
    }

    public void OooOO0o(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6) {
        this.OooO0O0.remove(interfaceC1853j6);
        OooO00o oooO00oRemove = this.OooO0OO.remove(interfaceC1853j6);
        if (oooO00oRemove != null) {
            oooO00oRemove.OooO00o();
        }
        this.OooO00o.run();
    }
}
