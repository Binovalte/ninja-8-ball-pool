package com.ninja.engine;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class Hx {

    @InterfaceC0711Ka
    public Gx.OooO0o OooO;

    @InterfaceC1485da
    public final Gx OooO00o;

    @InterfaceC1485da
    public final ViewPager2 OooO0O0;
    public final boolean OooO0OO;
    public final boolean OooO0Oo;

    @InterfaceC0711Ka
    public RecyclerView.AbstractC0314OooO0oo<?> OooO0o;
    public final OooO0O0 OooO0o0;
    public boolean OooO0oO;

    @InterfaceC0711Ka
    public OooO0OO OooO0oo;

    @InterfaceC0711Ka
    public RecyclerView.OooOO0 OooOO0;

    public class OooO00o extends RecyclerView.OooOO0 {
        public OooO00o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO00o() {
            Hx.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0O0(int i, int i2) {
            Hx.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0OO(int i, int i2, @InterfaceC0711Ka Object obj) {
            Hx.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0Oo(int i, int i2) {
            Hx.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0o(int i, int i2) {
            Hx.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0o0(int i, int i2, int i3) {
            Hx.this.OooO0Oo();
        }
    }

    public interface OooO0O0 {
        void OooO00o(@InterfaceC1485da Gx.OooO oooO, int i);
    }

    public static class OooO0OO extends ViewPager2.OooOO0 {

        @InterfaceC1485da
        public final WeakReference<Gx> OooO00o;
        public int OooO0O0;
        public int OooO0OO;

        public OooO0OO(Gx gx) {
            this.OooO00o = new WeakReference<>(gx);
            OooO0Oo();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
        public void OooO00o(int i) {
            this.OooO0O0 = this.OooO0OO;
            this.OooO0OO = i;
            Gx gx = this.OooO00o.get();
            if (gx != null) {
                gx.OooooO0(this.OooO0OO);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
        public void OooO0O0(int i, float f, int i2) {
            Gx gx = this.OooO00o.get();
            if (gx != null) {
                int i3 = this.OooO0OO;
                gx.OoooOOO(i, f, i3 != 2 || this.OooO0O0 == 1, (i3 == 2 && this.OooO0O0 == 0) ? false : true, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
        public void OooO0OO(int i) {
            Gx gx = this.OooO00o.get();
            if (gx == null || gx.getSelectedTabPosition() == i || i >= gx.getTabCount()) {
                return;
            }
            int i2 = this.OooO0OO;
            gx.OoooO0O(gx.OooOooO(i), i2 == 0 || (i2 == 2 && this.OooO0O0 == 0));
        }

        public void OooO0Oo() {
            this.OooO0OO = 0;
            this.OooO0O0 = 0;
        }
    }

    public Hx(@InterfaceC1485da Gx gx, @InterfaceC1485da ViewPager2 viewPager2, @InterfaceC1485da OooO0O0 oooO0O0) {
        this(gx, viewPager2, true, oooO0O0);
    }

    public void OooO00o() {
        if (this.OooO0oO) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.AbstractC0314OooO0oo<?> adapter = this.OooO0O0.getAdapter();
        this.OooO0o = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.OooO0oO = true;
        OooO0OO oooO0OO = new OooO0OO(this.OooO00o);
        this.OooO0oo = oooO0OO;
        this.OooO0O0.OooOOO(oooO0OO);
        C0644OooO0Oo c0644OooO0Oo = new C0644OooO0Oo(this.OooO0O0, this.OooO0Oo);
        this.OooO = c0644OooO0Oo;
        this.OooO00o.OooO0oo(c0644OooO0Oo);
        if (this.OooO0OO) {
            OooO00o oooO00o = new OooO00o();
            this.OooOO0 = oooO00o;
            this.OooO0o.Oooo000(oooO00o);
        }
        OooO0Oo();
        this.OooO00o.OoooOO0(this.OooO0O0.getCurrentItem(), 0.0f, true);
    }

    public void OooO0O0() {
        RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo;
        if (this.OooO0OO && (abstractC0314OooO0oo = this.OooO0o) != null) {
            abstractC0314OooO0oo.Oooo0(this.OooOO0);
            this.OooOO0 = null;
        }
        this.OooO00o.Oooo0oO(this.OooO);
        this.OooO0O0.OooOo(this.OooO0oo);
        this.OooO = null;
        this.OooO0oo = null;
        this.OooO0o = null;
        this.OooO0oO = false;
    }

    public boolean OooO0OO() {
        return this.OooO0oO;
    }

    public void OooO0Oo() {
        this.OooO00o.Oooo0o0();
        RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo = this.OooO0o;
        if (abstractC0314OooO0oo != null) {
            int iOooO0oO = abstractC0314OooO0oo.OooO0oO();
            for (int i = 0; i < iOooO0oO; i++) {
                Gx.OooO oooOOooo0 = this.OooO00o.Oooo0();
                this.OooO0o0.OooO00o(oooOOooo0, i);
                this.OooO00o.OooOO0o(oooOOooo0, false);
            }
            if (iOooO0oO > 0) {
                int iMin = Math.min(this.OooO0O0.getCurrentItem(), this.OooO00o.getTabCount() - 1);
                if (iMin != this.OooO00o.getSelectedTabPosition()) {
                    Gx gx = this.OooO00o;
                    gx.OoooO0(gx.OooOooO(iMin));
                }
            }
        }
    }

    public Hx(@InterfaceC1485da Gx gx, @InterfaceC1485da ViewPager2 viewPager2, boolean z, @InterfaceC1485da OooO0O0 oooO0O0) {
        this(gx, viewPager2, z, true, oooO0O0);
    }

    public Hx(@InterfaceC1485da Gx gx, @InterfaceC1485da ViewPager2 viewPager2, boolean z, boolean z2, @InterfaceC1485da OooO0O0 oooO0O0) {
        this.OooO00o = gx;
        this.OooO0O0 = viewPager2;
        this.OooO0OO = z;
        this.OooO0Oo = z2;
        this.OooO0o0 = oooO0O0;
    }

    /* JADX INFO: renamed from: com.ninja.engine.Hx$OooO0Oo, reason: case insensitive filesystem */
    public static class C0644OooO0Oo implements Gx.OooO0o {
        public final ViewPager2 OooO00o;
        public final boolean OooO0O0;

        public C0644OooO0Oo(ViewPager2 viewPager2, boolean z) {
            this.OooO00o = viewPager2;
            this.OooO0O0 = z;
        }

        @Override // com.ninja.engine.Gx.OooO0OO
        public void OooO0O0(@InterfaceC1485da Gx.OooO oooO) {
            this.OooO00o.OooOOoo(oooO.OooOO0O(), this.OooO0O0);
        }

        @Override // com.ninja.engine.Gx.OooO0OO
        public void OooO00o(Gx.OooO oooO) {
        }

        @Override // com.ninja.engine.Gx.OooO0OO
        public void OooO0OO(Gx.OooO oooO) {
        }
    }
}
