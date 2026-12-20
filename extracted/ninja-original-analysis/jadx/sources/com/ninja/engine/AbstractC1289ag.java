package com.ninja.engine;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.ninja.engine.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1289ag<S> extends Fragment {
    public final LinkedHashSet<AbstractC1225Zb<S>> o000000 = new LinkedHashSet<>();

    public void o00O00OO() {
        this.o000000.clear();
    }

    public abstract InterfaceC3426oO0oo0<S> o00O00Oo();

    public boolean o00O00o0(AbstractC1225Zb<S> abstractC1225Zb) {
        return this.o000000.remove(abstractC1225Zb);
    }

    public boolean oOO00O(AbstractC1225Zb<S> abstractC1225Zb) {
        return this.o000000.add(abstractC1225Zb);
    }
}
