package androidx.recyclerview.widget;

import android.util.Pair;
import android.view.ViewGroup;
import com.ninja.engine.C1827ih;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0285OooO0oO implements C0297OooOOo.OooO0O0 {
    public final OooO0o OooO00o;
    public final InterfaceC0310OooOooo OooO0O0;

    @InterfaceC1485da
    public final OooO0o.OooO00o.OooO0O0 OooO0oO;
    public final InterfaceC0307OooOoo0 OooO0oo;
    public List<WeakReference<RecyclerView>> OooO0OO = new ArrayList();
    public final IdentityHashMap<RecyclerView.AbstractC0333Oooo00o, C0297OooOOo> OooO0Oo = new IdentityHashMap<>();
    public List<C0297OooOOo> OooO0o0 = new ArrayList();
    public OooO00o OooO0o = new OooO00o();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oO$OooO00o */
    public static class OooO00o {
        public C0297OooOOo OooO00o;
        public int OooO0O0;
        public boolean OooO0OO;
    }

    public C0285OooO0oO(OooO0o oooO0o, OooO0o.OooO00o oooO00o) {
        InterfaceC0307OooOoo0 oooO0OO;
        this.OooO00o = oooO0o;
        this.OooO0O0 = oooO00o.OooO00o ? new InterfaceC0310OooOooo.OooO00o() : new InterfaceC0310OooOooo.OooO0O0();
        OooO0o.OooO00o.OooO0O0 oooO0O0 = oooO00o.OooO0O0;
        this.OooO0oO = oooO0O0;
        if (oooO0O0 == OooO0o.OooO00o.OooO0O0.NO_STABLE_IDS) {
            oooO0OO = new InterfaceC0307OooOoo0.OooO0O0();
        } else if (oooO0O0 == OooO0o.OooO00o.OooO0O0.ISOLATED_STABLE_IDS) {
            oooO0OO = new InterfaceC0307OooOoo0.OooO00o();
        } else {
            if (oooO0O0 != OooO0o.OooO00o.OooO0O0.SHARED_STABLE_IDS) {
                throw new IllegalArgumentException("unknown stable id mode");
            }
            oooO0OO = new InterfaceC0307OooOoo0.OooO0OO();
        }
        this.OooO0oo = oooO0OO;
    }

    public boolean OooO(RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo) {
        return OooO0oo(this.OooO0o0.size(), abstractC0314OooO0oo);
    }

    @Override // androidx.recyclerview.widget.C0297OooOOo.OooO0O0
    public void OooO00o(C0297OooOOo c0297OooOOo) {
        OooOO0();
    }

    @Override // androidx.recyclerview.widget.C0297OooOOo.OooO0O0
    public void OooO0O0(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2, @InterfaceC0711Ka Object obj) {
        this.OooO00o.OooOOoo(i + OooOOO0(c0297OooOOo), i2, obj);
    }

    @Override // androidx.recyclerview.widget.C0297OooOOo.OooO0O0
    public void OooO0OO(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2) {
        this.OooO00o.OooOOo(i + OooOOO0(c0297OooOOo), i2);
    }

    @Override // androidx.recyclerview.widget.C0297OooOOo.OooO0O0
    public void OooO0Oo(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2) {
        this.OooO00o.OooOo00(i + OooOOO0(c0297OooOOo), i2);
    }

    @Override // androidx.recyclerview.widget.C0297OooOOo.OooO0O0
    public void OooO0o(@InterfaceC1485da C0297OooOOo c0297OooOOo) {
        this.OooO00o.OooOOO0();
        OooOO0();
    }

    @Override // androidx.recyclerview.widget.C0297OooOOo.OooO0O0
    public void OooO0o0(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2) {
        int iOooOOO0 = OooOOO0(c0297OooOOo);
        this.OooO00o.OooOOo0(i + iOooOOO0, i2 + iOooOOO0);
    }

    @Override // androidx.recyclerview.widget.C0297OooOOo.OooO0O0
    public void OooO0oO(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2) {
        this.OooO00o.OooOo0(i + OooOOO0(c0297OooOOo), i2);
    }

    public boolean OooO0oo(int i, RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo) {
        if (i < 0 || i > this.OooO0o0.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.OooO0o0.size() + ". Given:" + i);
        }
        if (OooOo()) {
            C1827ih.OooO0O0(abstractC0314OooO0oo.OooOO0o(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else {
            abstractC0314OooO0oo.OooOO0o();
        }
        if (OooOOOO(abstractC0314OooO0oo) != null) {
            return false;
        }
        C0297OooOOo c0297OooOOo = new C0297OooOOo(abstractC0314OooO0oo, this, this.OooO0O0, this.OooO0oo.OooO00o());
        this.OooO0o0.add(i, c0297OooOOo);
        Iterator<WeakReference<RecyclerView>> it = this.OooO0OO.iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = it.next().get();
            if (recyclerView != null) {
                abstractC0314OooO0oo.OooOo0o(recyclerView);
            }
        }
        if (c0297OooOOo.OooO0O0() > 0) {
            this.OooO00o.OooOo00(OooOOO0(c0297OooOOo), c0297OooOOo.OooO0O0());
        }
        OooOO0();
        return true;
    }

    public final void OooOO0() {
        RecyclerView.AbstractC0314OooO0oo.OooO00o oooO00oOooOO0o = OooOO0o();
        if (oooO00oOooOO0o != this.OooO00o.OooOO0()) {
            this.OooO00o.Oooo0oO(oooO00oOooOO0o);
        }
    }

    public boolean OooOO0O() {
        Iterator<C0297OooOOo> it = this.OooO0o0.iterator();
        while (it.hasNext()) {
            if (!it.next().OooO0OO.OooO0Oo()) {
                return false;
            }
        }
        return true;
    }

    public final RecyclerView.AbstractC0314OooO0oo.OooO00o OooOO0o() {
        for (C0297OooOOo c0297OooOOo : this.OooO0o0) {
            RecyclerView.AbstractC0314OooO0oo.OooO00o oooO00oOooOO0 = c0297OooOOo.OooO0OO.OooOO0();
            RecyclerView.AbstractC0314OooO0oo.OooO00o oooO00o = RecyclerView.AbstractC0314OooO0oo.OooO00o.PREVENT;
            if (oooO00oOooOO0 == oooO00o) {
                return oooO00o;
            }
            if (oooO00oOooOO0 == RecyclerView.AbstractC0314OooO0oo.OooO00o.PREVENT_WHEN_EMPTY && c0297OooOOo.OooO0O0() == 0) {
                return oooO00o;
            }
        }
        return RecyclerView.AbstractC0314OooO0oo.OooO00o.ALLOW;
    }

    @InterfaceC1485da
    public final OooO00o OooOOO(int i) {
        OooO00o oooO00o = this.OooO0o;
        if (oooO00o.OooO0OO) {
            oooO00o = new OooO00o();
        } else {
            oooO00o.OooO0OO = true;
        }
        int iOooO0O0 = i;
        for (C0297OooOOo c0297OooOOo : this.OooO0o0) {
            if (c0297OooOOo.OooO0O0() > iOooO0O0) {
                oooO00o.OooO00o = c0297OooOOo;
                oooO00o.OooO0O0 = iOooO0O0;
                break;
            }
            iOooO0O0 -= c0297OooOOo.OooO0O0();
        }
        if (oooO00o.OooO00o != null) {
            return oooO00o;
        }
        throw new IllegalArgumentException("Cannot find wrapper for " + i);
    }

    public final int OooOOO0(C0297OooOOo c0297OooOOo) {
        C0297OooOOo next;
        Iterator<C0297OooOOo> it = this.OooO0o0.iterator();
        int iOooO0O0 = 0;
        while (it.hasNext() && (next = it.next()) != c0297OooOOo) {
            iOooO0O0 += next.OooO0O0();
        }
        return iOooO0O0;
    }

    @InterfaceC0711Ka
    public final C0297OooOOo OooOOOO(RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo) {
        int iOooOoO0 = OooOoO0(abstractC0314OooO0oo);
        if (iOooOoO0 == -1) {
            return null;
        }
        return this.OooO0o0.get(iOooOoO0);
    }

    @InterfaceC0711Ka
    public RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o> OooOOOo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        C0297OooOOo c0297OooOOo = this.OooO0Oo.get(abstractC0333Oooo00o);
        if (c0297OooOOo == null) {
            return null;
        }
        return c0297OooOOo.OooO0OO;
    }

    public long OooOOo(int i) {
        OooO00o oooO00oOooOOO = OooOOO(i);
        long jOooO0OO = oooO00oOooOOO.OooO00o.OooO0OO(oooO00oOooOOO.OooO0O0);
        Oooo0(oooO00oOooOOO);
        return jOooO0OO;
    }

    public List<RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>> OooOOo0() {
        if (this.OooO0o0.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.OooO0o0.size());
        Iterator<C0297OooOOo> it = this.OooO0o0.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().OooO0OO);
        }
        return arrayList;
    }

    public int OooOOoo(int i) {
        OooO00o oooO00oOooOOO = OooOOO(i);
        int iOooO0Oo = oooO00oOooOOO.OooO00o.OooO0Oo(oooO00oOooOOO.OooO0O0);
        Oooo0(oooO00oOooOOO);
        return iOooO0Oo;
    }

    public boolean OooOo() {
        return this.OooO0oO != OooO0o.OooO00o.OooO0O0.NO_STABLE_IDS;
    }

    public int OooOo0() {
        Iterator<C0297OooOOo> it = this.OooO0o0.iterator();
        int iOooO0O0 = 0;
        while (it.hasNext()) {
            iOooO0O0 += it.next().OooO0O0();
        }
        return iOooO0O0;
    }

    public int OooOo00(RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        C0297OooOOo c0297OooOOo = this.OooO0Oo.get(abstractC0333Oooo00o);
        if (c0297OooOOo == null) {
            return -1;
        }
        int iOooOOO0 = i - OooOOO0(c0297OooOOo);
        int iOooO0oO = c0297OooOOo.OooO0OO.OooO0oO();
        if (iOooOOO0 >= 0 && iOooOOO0 < iOooO0oO) {
            return c0297OooOOo.OooO0OO.OooO0o(abstractC0314OooO0oo, abstractC0333Oooo00o, iOooOOO0);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + iOooOOO0 + " which is out of bounds for the adapter with size " + iOooO0oO + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + abstractC0333Oooo00o + "adapter:" + abstractC0314OooO0oo);
    }

    public Pair<RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>, Integer> OooOo0O(int i) {
        OooO00o oooO00oOooOOO = OooOOO(i);
        Pair<RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>, Integer> pair = new Pair<>(oooO00oOooOOO.OooO00o.OooO0OO, Integer.valueOf(oooO00oOooOOO.OooO0O0));
        Oooo0(oooO00oOooOOO);
        return pair;
    }

    @InterfaceC1485da
    public final C0297OooOOo OooOo0o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        C0297OooOOo c0297OooOOo = this.OooO0Oo.get(abstractC0333Oooo00o);
        if (c0297OooOOo != null) {
            return c0297OooOOo;
        }
        throw new IllegalStateException("Cannot find wrapper for " + abstractC0333Oooo00o + ", seems like it is not bound by this adapter: " + this);
    }

    public final boolean OooOoO(RecyclerView recyclerView) {
        Iterator<WeakReference<RecyclerView>> it = this.OooO0OO.iterator();
        while (it.hasNext()) {
            if (it.next().get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    public final int OooOoO0(RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo) {
        int size = this.OooO0o0.size();
        for (int i = 0; i < size; i++) {
            if (this.OooO0o0.get(i).OooO0OO == abstractC0314OooO0oo) {
                return i;
            }
        }
        return -1;
    }

    public void OooOoOO(RecyclerView recyclerView) {
        if (OooOoO(recyclerView)) {
            return;
        }
        this.OooO0OO.add(new WeakReference<>(recyclerView));
        Iterator<C0297OooOOo> it = this.OooO0o0.iterator();
        while (it.hasNext()) {
            it.next().OooO0OO.OooOo0o(recyclerView);
        }
    }

    public RecyclerView.AbstractC0333Oooo00o OooOoo(ViewGroup viewGroup, int i) {
        return this.OooO0O0.OooO00o(i).OooO0o(viewGroup, i);
    }

    public void OooOoo0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        OooO00o oooO00oOooOOO = OooOOO(i);
        this.OooO0Oo.put(abstractC0333Oooo00o, oooO00oOooOOO.OooO00o);
        oooO00oOooOOO.OooO00o.OooO0o0(abstractC0333Oooo00o, oooO00oOooOOO.OooO0O0);
        Oooo0(oooO00oOooOOO);
    }

    public void OooOooO(RecyclerView recyclerView) {
        for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
            WeakReference<RecyclerView> weakReference = this.OooO0OO.get(size);
            if (weakReference.get() != null) {
                if (weakReference.get() == recyclerView) {
                    this.OooO0OO.remove(size);
                    break;
                }
            } else {
                this.OooO0OO.remove(size);
            }
        }
        Iterator<C0297OooOOo> it = this.OooO0o0.iterator();
        while (it.hasNext()) {
            it.next().OooO0OO.OooOoOO(recyclerView);
        }
    }

    public boolean OooOooo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        C0297OooOOo c0297OooOOo = this.OooO0Oo.get(abstractC0333Oooo00o);
        if (c0297OooOOo != null) {
            boolean zOooOoo0 = c0297OooOOo.OooO0OO.OooOoo0(abstractC0333Oooo00o);
            this.OooO0Oo.remove(abstractC0333Oooo00o);
            return zOooOoo0;
        }
        throw new IllegalStateException("Cannot find wrapper for " + abstractC0333Oooo00o + ", seems like it is not bound by this adapter: " + this);
    }

    public final void Oooo0(OooO00o oooO00o) {
        oooO00o.OooO0OO = false;
        oooO00o.OooO00o = null;
        oooO00o.OooO0O0 = -1;
        this.OooO0o = oooO00o;
    }

    public void Oooo000(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OooOo0o(abstractC0333Oooo00o).OooO0OO.OooOoo(abstractC0333Oooo00o);
    }

    public void Oooo00O(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OooOo0o(abstractC0333Oooo00o).OooO0OO.OooOooO(abstractC0333Oooo00o);
    }

    public void Oooo00o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        C0297OooOOo c0297OooOOo = this.OooO0Oo.get(abstractC0333Oooo00o);
        if (c0297OooOOo != null) {
            c0297OooOOo.OooO0OO.OooOooo(abstractC0333Oooo00o);
            this.OooO0Oo.remove(abstractC0333Oooo00o);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + abstractC0333Oooo00o + ", seems like it is not bound by this adapter: " + this);
    }

    public boolean Oooo0O0(RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo) {
        int iOooOoO0 = OooOoO0(abstractC0314OooO0oo);
        if (iOooOoO0 == -1) {
            return false;
        }
        C0297OooOOo c0297OooOOo = this.OooO0o0.get(iOooOoO0);
        int iOooOOO0 = OooOOO0(c0297OooOOo);
        this.OooO0o0.remove(iOooOoO0);
        this.OooO00o.OooOo0(iOooOOO0, c0297OooOOo.OooO0O0());
        Iterator<WeakReference<RecyclerView>> it = this.OooO0OO.iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = it.next().get();
            if (recyclerView != null) {
                abstractC0314OooO0oo.OooOoOO(recyclerView);
            }
        }
        c0297OooOOo.OooO00o();
        OooOO0();
        return true;
    }
}
