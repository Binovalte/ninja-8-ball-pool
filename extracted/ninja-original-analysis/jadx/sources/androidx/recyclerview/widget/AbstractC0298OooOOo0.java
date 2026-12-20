package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView.AbstractC0333Oooo00o;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0298OooOOo0<T, VH extends RecyclerView.AbstractC0333Oooo00o> extends RecyclerView.AbstractC0314OooO0oo<VH> {
    public final C0283OooO0Oo<T> OooO0Oo;
    public final C0283OooO0Oo.OooO0O0<T> OooO0o0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOo0$OooO00o */
    public class OooO00o implements C0283OooO0Oo.OooO0O0<T> {
        public OooO00o() {
        }

        @Override // androidx.recyclerview.widget.C0283OooO0Oo.OooO0O0
        public void OooO00o(@InterfaceC1485da List<T> list, @InterfaceC1485da List<T> list2) {
            AbstractC0298OooOOo0.this.Oooo0o0(list, list2);
        }
    }

    public AbstractC0298OooOOo0(@InterfaceC1485da OooO0OO<T> oooO0OO) {
        OooO00o oooO00o = new OooO00o();
        this.OooO0o0 = oooO00o;
        C0283OooO0Oo<T> c0283OooO0Oo = new C0283OooO0Oo<>(new OooO0O0(this), oooO0OO);
        this.OooO0Oo = c0283OooO0Oo;
        c0283OooO0Oo.OooO00o(oooO00o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO0oO() {
        return this.OooO0Oo.OooO0O0().size();
    }

    @InterfaceC1485da
    public List<T> Oooo0O0() {
        return this.OooO0Oo.OooO0O0();
    }

    public T Oooo0OO(int i) {
        return this.OooO0Oo.OooO0O0().get(i);
    }

    public void Oooo0o(@InterfaceC0711Ka List<T> list) {
        this.OooO0Oo.OooO0o(list);
    }

    public void Oooo0o0(@InterfaceC1485da List<T> list, @InterfaceC1485da List<T> list2) {
    }

    public void Oooo0oO(@InterfaceC0711Ka List<T> list, @InterfaceC0711Ka Runnable runnable) {
        this.OooO0Oo.OooO0oO(list, runnable);
    }

    public AbstractC0298OooOOo0(@InterfaceC1485da OooO.OooO0o<T> oooO0o) {
        OooO00o oooO00o = new OooO00o();
        this.OooO0o0 = oooO00o;
        C0283OooO0Oo<T> c0283OooO0Oo = new C0283OooO0Oo<>(new OooO0O0(this), new OooO0OO.OooO00o(oooO0o).OooO00o());
        this.OooO0Oo = c0283OooO0Oo;
        c0283OooO0Oo.OooO00o(oooO00o);
    }
}
