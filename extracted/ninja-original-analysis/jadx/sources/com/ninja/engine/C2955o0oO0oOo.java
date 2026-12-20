package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import java.util.List;
import java.util.Queue;

/* JADX INFO: renamed from: com.ninja.engine.o0oO0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2955o0oO0oOo<T> implements AbsListView.OnScrollListener {
    public int OooO;
    public final int OooO00o;
    public final C2956OooO0Oo OooO0O0;
    public final ComponentCallbacks2C1054Sl OooO0OO;
    public final OooO00o<T> OooO0Oo;
    public int OooO0o;
    public final OooO0O0<T> OooO0o0;
    public int OooO0oO;
    public int OooO0oo = -1;
    public boolean OooOO0 = true;

    /* JADX INFO: renamed from: com.ninja.engine.o0oO0oOo$OooO00o */
    public interface OooO00o<U> {
        @InterfaceC1485da
        List<U> OooO00o(int i);

        @InterfaceC0711Ka
        C0783Ml<?> OooO0O0(@InterfaceC1485da U u);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oO0oOo$OooO0O0 */
    public interface OooO0O0<T> {
        @InterfaceC0711Ka
        int[] OooO00o(@InterfaceC1485da T t, int i, int i2);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oO0oOo$OooO0Oo, reason: case insensitive filesystem */
    public static final class C2956OooO0Oo {
        public final Queue<OooO0OO> OooO00o;

        public C2956OooO0Oo(int i) {
            this.OooO00o = C1465dF.OooO0oO(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.OooO00o.offer(new OooO0OO());
            }
        }

        public OooO0OO OooO00o(int i, int i2) {
            OooO0OO oooO0OOPoll = this.OooO00o.poll();
            this.OooO00o.offer(oooO0OOPoll);
            oooO0OOPoll.OooOo00 = i;
            oooO0OOPoll.OooOOoo = i2;
            return oooO0OOPoll;
        }
    }

    public C2955o0oO0oOo(@InterfaceC1485da ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl, @InterfaceC1485da OooO00o<T> oooO00o, @InterfaceC1485da OooO0O0<T> oooO0O0, int i) {
        this.OooO0OO = componentCallbacks2C1054Sl;
        this.OooO0Oo = oooO00o;
        this.OooO0o0 = oooO0O0;
        this.OooO00o = i;
        this.OooO0O0 = new C2956OooO0Oo(i + 1);
    }

    public final void OooO00o() {
        for (int i = 0; i < this.OooO0O0.OooO00o.size(); i++) {
            this.OooO0OO.OooOoo(this.OooO0O0.OooO00o(0, 0));
        }
    }

    public final void OooO0O0(int i, int i2) {
        int iMin;
        int iMax;
        if (i < i2) {
            iMax = Math.max(this.OooO0o, i);
            iMin = i2;
        } else {
            iMin = Math.min(this.OooO0oO, i);
            iMax = i2;
        }
        int iMin2 = Math.min(this.OooO, iMin);
        int iMin3 = Math.min(this.OooO, Math.max(0, iMax));
        if (i < i2) {
            for (int i3 = iMin3; i3 < iMin2; i3++) {
                OooO0Oo(this.OooO0Oo.OooO00o(i3), i3, true);
            }
        } else {
            for (int i4 = iMin2 - 1; i4 >= iMin3; i4--) {
                OooO0Oo(this.OooO0Oo.OooO00o(i4), i4, false);
            }
        }
        this.OooO0oO = iMin3;
        this.OooO0o = iMin2;
    }

    public final void OooO0OO(int i, boolean z) {
        if (this.OooOO0 != z) {
            this.OooOO0 = z;
            OooO00o();
        }
        OooO0O0(i, (z ? this.OooO00o : -this.OooO00o) + i);
    }

    public final void OooO0Oo(List<T> list, int i, boolean z) {
        int size = list.size();
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                OooO0o0(list.get(i2), i, i2);
            }
            return;
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            OooO0o0(list.get(i3), i, i3);
        }
    }

    public final void OooO0o0(@InterfaceC0711Ka T t, int i, int i2) {
        int[] iArrOooO00o;
        C0783Ml<?> c0783MlOooO0O0;
        if (t == null || (iArrOooO00o = this.OooO0o0.OooO00o(t, i, i2)) == null || (c0783MlOooO0O0 = this.OooO0Oo.OooO0O0(t)) == null) {
            return;
        }
        c0783MlOooO0O0.o000O00(this.OooO0O0.OooO00o(iArrOooO00o[0], iArrOooO00o[1]));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        if (this.OooO == 0 && i3 == 0) {
            return;
        }
        this.OooO = i3;
        int i4 = this.OooO0oo;
        if (i > i4) {
            OooO0OO(i2 + i, true);
        } else if (i < i4) {
            OooO0OO(i, false);
        }
        this.OooO0oo = i;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oO0oOo$OooO0OO */
    public static final class OooO0OO implements Nx<Object> {
        public int OooOOoo;

        @InterfaceC0711Ka
        public InterfaceC0751Ll OooOo0;
        public int OooOo00;

        @Override // com.ninja.engine.Nx
        public void OooOOOO(@InterfaceC0711Ka InterfaceC0751Ll interfaceC0751Ll) {
            this.OooOo0 = interfaceC0751Ll;
        }

        @Override // com.ninja.engine.Nx
        public void OooOOo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
            interfaceC0531Dt.OooO0o0(this.OooOo00, this.OooOOoo);
        }

        @Override // com.ninja.engine.Nx
        @InterfaceC0711Ka
        public InterfaceC0751Ll OooOOoo() {
            return this.OooOo0;
        }

        @Override // com.ninja.engine.InterfaceC2873o0o00000
        public void OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC2873o0o00000
        public void OooOO0() {
        }

        @Override // com.ninja.engine.InterfaceC2873o0o00000
        public void OooOOO0() {
        }

        @Override // com.ninja.engine.Nx
        public void OooO0oo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
        }

        @Override // com.ninja.engine.Nx
        public void OooOO0o(@InterfaceC0711Ka Drawable drawable) {
        }

        @Override // com.ninja.engine.Nx
        public void OooOOo0(@InterfaceC0711Ka Drawable drawable) {
        }

        @Override // com.ninja.engine.Nx
        public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
        }

        @Override // com.ninja.engine.Nx
        public void OooOO0O(@InterfaceC1485da Object obj, @InterfaceC0711Ka InterfaceC1733hB<? super Object> interfaceC1733hB) {
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }
}
