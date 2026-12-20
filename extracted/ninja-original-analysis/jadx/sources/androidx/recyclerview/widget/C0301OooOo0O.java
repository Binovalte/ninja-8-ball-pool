package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2262o0000o0;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0301OooOo0O extends C0918OoooOOo {
    public final RecyclerView OooO0Oo;
    public final OooO00o OooO0o0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOo0O$OooO00o */
    public static class OooO00o extends C0918OoooOOo {
        public final C0301OooOo0O OooO0Oo;
        public Map<View, C0918OoooOOo> OooO0o0 = new WeakHashMap();

        public OooO00o(@InterfaceC1485da C0301OooOo0O c0301OooOo0O) {
            this.OooO0Oo = c0301OooOo0O;
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(viewGroup);
            return c0918OoooOOo != null ? c0918OoooOOo.OooO(viewGroup, view, accessibilityEvent) : super.OooO(viewGroup, view, accessibilityEvent);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooO00o(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(view);
            return c0918OoooOOo != null ? c0918OoooOOo.OooO00o(view, accessibilityEvent) : super.OooO00o(view, accessibilityEvent);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        @InterfaceC0711Ka
        public C2262o0000o0 OooO0O0(@InterfaceC1485da View view) {
            C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(view);
            return c0918OoooOOo != null ? c0918OoooOOo.OooO0O0(view) : super.OooO0O0(view);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0o(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(view);
            if (c0918OoooOOo != null) {
                c0918OoooOOo.OooO0o(view, accessibilityEvent);
            } else {
                super.OooO0o(view, accessibilityEvent);
            }
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(@InterfaceC1485da @SuppressLint({"InvalidNullabilityOverride"}) View view, @InterfaceC1485da @SuppressLint({"InvalidNullabilityOverride"}) C2247o0000OOO c2247o0000OOO) {
            if (!this.OooO0Oo.OooOOOO() && this.OooO0Oo.OooO0Oo.getLayoutManager() != null) {
                this.OooO0Oo.OooO0Oo.getLayoutManager().o0000oOO(view, c2247o0000OOO);
                C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(view);
                if (c0918OoooOOo != null) {
                    c0918OoooOOo.OooO0oO(view, c2247o0000OOO);
                    return;
                }
            }
            super.OooO0oO(view, c2247o0000OOO);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oo(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(view);
            if (c0918OoooOOo != null) {
                c0918OoooOOo.OooO0oo(view, accessibilityEvent);
            } else {
                super.OooO0oo(view, accessibilityEvent);
            }
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooOO0(@InterfaceC1485da @SuppressLint({"InvalidNullabilityOverride"}) View view, int i, @InterfaceC0711Ka @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            if (this.OooO0Oo.OooOOOO() || this.OooO0Oo.OooO0Oo.getLayoutManager() == null) {
                return super.OooOO0(view, i, bundle);
            }
            C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(view);
            if (c0918OoooOOo != null) {
                if (c0918OoooOOo.OooOO0(view, i, bundle)) {
                    return true;
                }
            } else if (super.OooOO0(view, i, bundle)) {
                return true;
            }
            return this.OooO0Oo.OooO0Oo.getLayoutManager().o000O(view, i, bundle);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooOO0o(@InterfaceC1485da View view, int i) {
            C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(view);
            if (c0918OoooOOo != null) {
                c0918OoooOOo.OooOO0o(view, i);
            } else {
                super.OooOO0o(view, i);
            }
        }

        public C0918OoooOOo OooOOO(View view) {
            return this.OooO0o0.remove(view);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooOOO0(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            C0918OoooOOo c0918OoooOOo = this.OooO0o0.get(view);
            if (c0918OoooOOo != null) {
                c0918OoooOOo.OooOOO0(view, accessibilityEvent);
            } else {
                super.OooOOO0(view, accessibilityEvent);
            }
        }

        public void OooOOOO(View view) {
            C0918OoooOOo c0918OoooOOoOooOooo = C1864jG.OooOooo(view);
            if (c0918OoooOOoOooOooo == null || c0918OoooOOoOooOooo == this) {
                return;
            }
            this.OooO0o0.put(view, c0918OoooOOoOooOooo);
        }
    }

    public C0301OooOo0O(@InterfaceC1485da RecyclerView recyclerView) {
        this.OooO0Oo = recyclerView;
        C0918OoooOOo c0918OoooOOoOooOOO = OooOOO();
        this.OooO0o0 = (c0918OoooOOoOooOOO == null || !(c0918OoooOOoOooOOO instanceof OooO00o)) ? new OooO00o(this) : (OooO00o) c0918OoooOOoOooOOO;
    }

    @Override // com.ninja.engine.C0918OoooOOo
    public void OooO0o(@InterfaceC1485da @SuppressLint({"InvalidNullabilityOverride"}) View view, @InterfaceC1485da @SuppressLint({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.OooO0o(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || OooOOOO()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().o0000o0O(accessibilityEvent);
        }
    }

    @Override // com.ninja.engine.C0918OoooOOo
    public void OooO0oO(@InterfaceC1485da @SuppressLint({"InvalidNullabilityOverride"}) View view, @InterfaceC1485da @SuppressLint({"InvalidNullabilityOverride"}) C2247o0000OOO c2247o0000OOO) {
        super.OooO0oO(view, c2247o0000OOO);
        if (OooOOOO() || this.OooO0Oo.getLayoutManager() == null) {
            return;
        }
        this.OooO0Oo.getLayoutManager().o0000oO0(c2247o0000OOO);
    }

    @Override // com.ninja.engine.C0918OoooOOo
    public boolean OooOO0(@InterfaceC1485da @SuppressLint({"InvalidNullabilityOverride"}) View view, int i, @InterfaceC0711Ka @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.OooOO0(view, i, bundle)) {
            return true;
        }
        if (OooOOOO() || this.OooO0Oo.getLayoutManager() == null) {
            return false;
        }
        return this.OooO0Oo.getLayoutManager().o000O0oO(i, bundle);
    }

    @InterfaceC1485da
    public C0918OoooOOo OooOOO() {
        return this.OooO0o0;
    }

    public boolean OooOOOO() {
        return this.OooO0Oo.o00000OO();
    }
}
