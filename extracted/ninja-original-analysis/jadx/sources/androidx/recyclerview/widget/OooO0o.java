package androidx.recyclerview.widget;

import android.util.Pair;
import android.view.ViewGroup;
import com.ninja.engine.InterfaceC1485da;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0o extends RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> {
    public static final String OooO0o0 = "ConcatAdapter";
    public final C0285OooO0oO OooO0Oo;

    public static final class OooO00o {

        @InterfaceC1485da
        public static final OooO00o OooO0OO = new OooO00o(true, OooO0O0.NO_STABLE_IDS);
        public final boolean OooO00o;

        @InterfaceC1485da
        public final OooO0O0 OooO0O0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0o$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0029OooO00o {
            public boolean OooO00o;
            public OooO0O0 OooO0O0;

            public C0029OooO00o() {
                OooO00o oooO00o = OooO00o.OooO0OO;
                this.OooO00o = oooO00o.OooO00o;
                this.OooO0O0 = oooO00o.OooO0O0;
            }

            @InterfaceC1485da
            public OooO00o OooO00o() {
                return new OooO00o(this.OooO00o, this.OooO0O0);
            }

            @InterfaceC1485da
            public C0029OooO00o OooO0O0(boolean z) {
                this.OooO00o = z;
                return this;
            }

            @InterfaceC1485da
            public C0029OooO00o OooO0OO(@InterfaceC1485da OooO0O0 oooO0O0) {
                this.OooO0O0 = oooO0O0;
                return this;
            }
        }

        public enum OooO0O0 {
            NO_STABLE_IDS,
            ISOLATED_STABLE_IDS,
            SHARED_STABLE_IDS
        }

        public OooO00o(boolean z, @InterfaceC1485da OooO0O0 oooO0O0) {
            this.OooO00o = z;
            this.OooO0O0 = oooO0O0;
        }
    }

    public OooO0o(@InterfaceC1485da OooO00o oooO00o, @InterfaceC1485da List<? extends RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>> list) {
        this.OooO0Oo = new C0285OooO0oO(this, oooO00o);
        Iterator<? extends RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>> it = list.iterator();
        while (it.hasNext()) {
            Oooo0OO(it.next());
        }
        super.Oooo00O(this.OooO0Oo.OooOo());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO(int i) {
        return this.OooO0Oo.OooOOoo(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO0o(@InterfaceC1485da RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        return this.OooO0Oo.OooOo00(abstractC0314OooO0oo, abstractC0333Oooo00o, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO0oO() {
        return this.OooO0Oo.OooOo0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public long OooO0oo(int i) {
        return this.OooO0Oo.OooOOo(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void OooOo(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        this.OooO0Oo.OooOoo0(abstractC0333Oooo00o, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void OooOo0o(@InterfaceC1485da RecyclerView recyclerView) {
        this.OooO0Oo.OooOoOO(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC1485da
    public RecyclerView.AbstractC0333Oooo00o OooOoO(@InterfaceC1485da ViewGroup viewGroup, int i) {
        return this.OooO0Oo.OooOoo(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void OooOoOO(@InterfaceC1485da RecyclerView recyclerView) {
        this.OooO0Oo.OooOooO(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void OooOoo(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        this.OooO0Oo.Oooo000(abstractC0333Oooo00o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public boolean OooOoo0(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        return this.OooO0Oo.OooOooo(abstractC0333Oooo00o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void OooOooO(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        this.OooO0Oo.Oooo00O(abstractC0333Oooo00o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void OooOooo(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        this.OooO0Oo.Oooo00o(abstractC0333Oooo00o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void Oooo00O(boolean z) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void Oooo00o(@InterfaceC1485da RecyclerView.AbstractC0314OooO0oo.OooO00o oooO00o) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters");
    }

    public boolean Oooo0O0(int i, @InterfaceC1485da RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo) {
        return this.OooO0Oo.OooO0oo(i, abstractC0314OooO0oo);
    }

    public boolean Oooo0OO(@InterfaceC1485da RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo) {
        return this.OooO0Oo.OooO(abstractC0314OooO0oo);
    }

    @InterfaceC1485da
    public Pair<RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>, Integer> Oooo0o(int i) {
        return this.OooO0Oo.OooOo0O(i);
    }

    @InterfaceC1485da
    public List<? extends RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>> Oooo0o0() {
        return Collections.unmodifiableList(this.OooO0Oo.OooOOo0());
    }

    public void Oooo0oO(@InterfaceC1485da RecyclerView.AbstractC0314OooO0oo.OooO00o oooO00o) {
        super.Oooo00o(oooO00o);
    }

    public boolean Oooo0oo(@InterfaceC1485da RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo) {
        return this.OooO0Oo.Oooo0O0(abstractC0314OooO0oo);
    }

    @SafeVarargs
    public OooO0o(@InterfaceC1485da OooO00o oooO00o, @InterfaceC1485da RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>... abstractC0314OooO0ooArr) {
        this(oooO00o, (List<? extends RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>>) Arrays.asList(abstractC0314OooO0ooArr));
    }

    public OooO0o(@InterfaceC1485da List<? extends RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>> list) {
        this(OooO00o.OooO0OO, list);
    }

    @SafeVarargs
    public OooO0o(@InterfaceC1485da RecyclerView.AbstractC0314OooO0oo<? extends RecyclerView.AbstractC0333Oooo00o>... abstractC0314OooO0ooArr) {
        this(OooO00o.OooO0OO, abstractC0314OooO0ooArr);
    }
}
