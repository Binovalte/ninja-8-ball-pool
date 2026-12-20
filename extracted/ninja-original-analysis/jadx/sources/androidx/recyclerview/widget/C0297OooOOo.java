package androidx.recyclerview.widget;

import android.view.ViewGroup;
import com.ninja.engine.C1827ih;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0297OooOOo {

    @InterfaceC1485da
    public final InterfaceC0310OooOooo.OooO0OO OooO00o;

    @InterfaceC1485da
    public final InterfaceC0307OooOoo0.InterfaceC0308OooO0Oo OooO0O0;
    public final RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> OooO0OO;
    public final OooO0O0 OooO0Oo;
    public RecyclerView.OooOO0 OooO0o = new OooO00o();
    public int OooO0o0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOo$OooO00o */
    public class OooO00o extends RecyclerView.OooOO0 {
        public OooO00o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO00o() {
            C0297OooOOo c0297OooOOo = C0297OooOOo.this;
            c0297OooOOo.OooO0o0 = c0297OooOOo.OooO0OO.OooO0oO();
            C0297OooOOo c0297OooOOo2 = C0297OooOOo.this;
            c0297OooOOo2.OooO0Oo.OooO0o(c0297OooOOo2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0O0(int i, int i2) {
            C0297OooOOo c0297OooOOo = C0297OooOOo.this;
            c0297OooOOo.OooO0Oo.OooO0O0(c0297OooOOo, i, i2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0OO(int i, int i2, @InterfaceC0711Ka Object obj) {
            C0297OooOOo c0297OooOOo = C0297OooOOo.this;
            c0297OooOOo.OooO0Oo.OooO0O0(c0297OooOOo, i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0Oo(int i, int i2) {
            C0297OooOOo c0297OooOOo = C0297OooOOo.this;
            c0297OooOOo.OooO0o0 += i2;
            c0297OooOOo.OooO0Oo.OooO0Oo(c0297OooOOo, i, i2);
            C0297OooOOo c0297OooOOo2 = C0297OooOOo.this;
            if (c0297OooOOo2.OooO0o0 <= 0 || c0297OooOOo2.OooO0OO.OooOO0() != RecyclerView.AbstractC0314OooO0oo.OooO00o.PREVENT_WHEN_EMPTY) {
                return;
            }
            C0297OooOOo c0297OooOOo3 = C0297OooOOo.this;
            c0297OooOOo3.OooO0Oo.OooO00o(c0297OooOOo3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0o(int i, int i2) {
            C0297OooOOo c0297OooOOo = C0297OooOOo.this;
            c0297OooOOo.OooO0o0 -= i2;
            c0297OooOOo.OooO0Oo.OooO0oO(c0297OooOOo, i, i2);
            C0297OooOOo c0297OooOOo2 = C0297OooOOo.this;
            if (c0297OooOOo2.OooO0o0 >= 1 || c0297OooOOo2.OooO0OO.OooOO0() != RecyclerView.AbstractC0314OooO0oo.OooO00o.PREVENT_WHEN_EMPTY) {
                return;
            }
            C0297OooOOo c0297OooOOo3 = C0297OooOOo.this;
            c0297OooOOo3.OooO0Oo.OooO00o(c0297OooOOo3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0o0(int i, int i2, int i3) {
            C1827ih.OooO0O0(i3 == 1, "moving more than 1 item is not supported in RecyclerView");
            C0297OooOOo c0297OooOOo = C0297OooOOo.this;
            c0297OooOOo.OooO0Oo.OooO0o0(c0297OooOOo, i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0oO() {
            C0297OooOOo c0297OooOOo = C0297OooOOo.this;
            c0297OooOOo.OooO0Oo.OooO00o(c0297OooOOo);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOo$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o(C0297OooOOo c0297OooOOo);

        void OooO0O0(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2, @InterfaceC0711Ka Object obj);

        void OooO0OO(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2);

        void OooO0Oo(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2);

        void OooO0o(@InterfaceC1485da C0297OooOOo c0297OooOOo);

        void OooO0o0(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2);

        void OooO0oO(@InterfaceC1485da C0297OooOOo c0297OooOOo, int i, int i2);
    }

    public C0297OooOOo(RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> abstractC0314OooO0oo, OooO0O0 oooO0O0, InterfaceC0310OooOooo interfaceC0310OooOooo, InterfaceC0307OooOoo0.InterfaceC0308OooO0Oo interfaceC0308OooO0Oo) {
        this.OooO0OO = abstractC0314OooO0oo;
        this.OooO0Oo = oooO0O0;
        this.OooO00o = interfaceC0310OooOooo.OooO0O0(this);
        this.OooO0O0 = interfaceC0308OooO0Oo;
        this.OooO0o0 = abstractC0314OooO0oo.OooO0oO();
        abstractC0314OooO0oo.Oooo000(this.OooO0o);
    }

    public void OooO00o() {
        this.OooO0OO.Oooo0(this.OooO0o);
        this.OooO00o.OooO0Oo();
    }

    public int OooO0O0() {
        return this.OooO0o0;
    }

    public long OooO0OO(int i) {
        return this.OooO0O0.OooO00o(this.OooO0OO.OooO0oo(i));
    }

    public int OooO0Oo(int i) {
        return this.OooO00o.OooO0o(this.OooO0OO.OooO(i));
    }

    public RecyclerView.AbstractC0333Oooo00o OooO0o(ViewGroup viewGroup, int i) {
        return this.OooO0OO.OooOoO(viewGroup, this.OooO00o.OooO0o0(i));
    }

    public void OooO0o0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        this.OooO0OO.OooO0OO(abstractC0333Oooo00o, i);
    }
}
