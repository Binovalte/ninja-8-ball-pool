package com.ninja.engine;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.C0274OooOo0O;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oo0O00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4204oo0O00oo extends AbstractC5596zG {
    public static final String OooOO0O = "FragmentManager";
    public static final C0274OooOo0O.OooO0O0 OooOO0o = new OooO00o();
    public final boolean OooO0oO;
    public final HashMap<String, Fragment> OooO0Oo = new HashMap<>();
    public final HashMap<String, C4204oo0O00oo> OooO0o0 = new HashMap<>();
    public final HashMap<String, FG> OooO0o = new HashMap<>();
    public boolean OooO0oo = false;
    public boolean OooO = false;
    public boolean OooOO0 = false;

    /* JADX INFO: renamed from: com.ninja.engine.oo0O00oo$OooO00o */
    public class OooO00o implements C0274OooOo0O.OooO0O0 {
        @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
        @InterfaceC1485da
        public <T extends AbstractC5596zG> T OooO00o(@InterfaceC1485da Class<T> cls) {
            return new C4204oo0O00oo(true);
        }

        @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
        public /* synthetic */ AbstractC5596zG OooO0O0(Class cls, AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
            return DG.OooO0O0(this, cls, abstractC3378oO0o0o0);
        }
    }

    public C4204oo0O00oo(boolean z) {
        this.OooO0oO = z;
    }

    @InterfaceC1485da
    public static C4204oo0O00oo OooOOO0(FG fg) {
        return (C4204oo0O00oo) new C0274OooOo0O(fg, OooOO0o).OooO00o(C4204oo0O00oo.class);
    }

    public void OooO(@InterfaceC1485da String str) {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Clearing non-config state for saved state of Fragment ");
            sb.append(str);
        }
        OooOO0(str);
    }

    @Override // com.ninja.engine.AbstractC5596zG
    public void OooO0o0() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("onCleared called for ");
            sb.append(this);
        }
        this.OooO0oo = true;
    }

    public void OooO0oO(@InterfaceC1485da Fragment fragment) {
        if (this.OooOO0) {
            FragmentManager.o0000O(2);
            return;
        }
        if (this.OooO0Oo.containsKey(fragment.OooOo)) {
            return;
        }
        this.OooO0Oo.put(fragment.OooOo, fragment);
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Updating retained Fragments: Added ");
            sb.append(fragment);
        }
    }

    public void OooO0oo(@InterfaceC1485da Fragment fragment) {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Clearing non-config state for ");
            sb.append(fragment);
        }
        OooOO0(fragment.OooOo);
    }

    public final void OooOO0(@InterfaceC1485da String str) {
        C4204oo0O00oo c4204oo0O00oo = this.OooO0o0.get(str);
        if (c4204oo0O00oo != null) {
            c4204oo0O00oo.OooO0o0();
            this.OooO0o0.remove(str);
        }
        FG fg = this.OooO0o.get(str);
        if (fg != null) {
            fg.OooO00o();
            this.OooO0o.remove(str);
        }
    }

    @InterfaceC0711Ka
    public Fragment OooOO0O(String str) {
        return this.OooO0Oo.get(str);
    }

    @InterfaceC1485da
    public C4204oo0O00oo OooOO0o(@InterfaceC1485da Fragment fragment) {
        C4204oo0O00oo c4204oo0O00oo = this.OooO0o0.get(fragment.OooOo);
        if (c4204oo0O00oo != null) {
            return c4204oo0O00oo;
        }
        C4204oo0O00oo c4204oo0O00oo2 = new C4204oo0O00oo(this.OooO0oO);
        this.OooO0o0.put(fragment.OooOo, c4204oo0O00oo2);
        return c4204oo0O00oo2;
    }

    @InterfaceC1485da
    public Collection<Fragment> OooOOO() {
        return new ArrayList(this.OooO0Oo.values());
    }

    @InterfaceC0711Ka
    @Deprecated
    public C4203oo0O00oO OooOOOO() {
        if (this.OooO0Oo.isEmpty() && this.OooO0o0.isEmpty() && this.OooO0o.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, C4204oo0O00oo> entry : this.OooO0o0.entrySet()) {
            C4203oo0O00oO c4203oo0O00oOOooOOOO = entry.getValue().OooOOOO();
            if (c4203oo0O00oOOooOOOO != null) {
                map.put(entry.getKey(), c4203oo0O00oOOooOOOO);
            }
        }
        this.OooO = true;
        if (this.OooO0Oo.isEmpty() && map.isEmpty() && this.OooO0o.isEmpty()) {
            return null;
        }
        return new C4203oo0O00oO(new ArrayList(this.OooO0Oo.values()), map, new HashMap(this.OooO0o));
    }

    @InterfaceC1485da
    public FG OooOOOo(@InterfaceC1485da Fragment fragment) {
        FG fg = this.OooO0o.get(fragment.OooOo);
        if (fg != null) {
            return fg;
        }
        FG fg2 = new FG();
        this.OooO0o.put(fragment.OooOo, fg2);
        return fg2;
    }

    public void OooOOo(@InterfaceC1485da Fragment fragment) {
        if (this.OooOO0) {
            FragmentManager.o0000O(2);
        } else {
            if (this.OooO0Oo.remove(fragment.OooOo) == null || !FragmentManager.o0000O(2)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Updating retained Fragments: Removed ");
            sb.append(fragment);
        }
    }

    public boolean OooOOo0() {
        return this.OooO0oo;
    }

    @Deprecated
    public void OooOOoo(@InterfaceC0711Ka C4203oo0O00oO c4203oo0O00oO) {
        this.OooO0Oo.clear();
        this.OooO0o0.clear();
        this.OooO0o.clear();
        if (c4203oo0O00oO != null) {
            Collection<Fragment> collectionOooO0O0 = c4203oo0O00oO.OooO0O0();
            if (collectionOooO0O0 != null) {
                for (Fragment fragment : collectionOooO0O0) {
                    if (fragment != null) {
                        this.OooO0Oo.put(fragment.OooOo, fragment);
                    }
                }
            }
            Map<String, C4203oo0O00oO> mapOooO00o = c4203oo0O00oO.OooO00o();
            if (mapOooO00o != null) {
                for (Map.Entry<String, C4203oo0O00oO> entry : mapOooO00o.entrySet()) {
                    C4204oo0O00oo c4204oo0O00oo = new C4204oo0O00oo(this.OooO0oO);
                    c4204oo0O00oo.OooOOoo(entry.getValue());
                    this.OooO0o0.put(entry.getKey(), c4204oo0O00oo);
                }
            }
            Map<String, FG> mapOooO0OO = c4203oo0O00oO.OooO0OO();
            if (mapOooO0OO != null) {
                this.OooO0o.putAll(mapOooO0OO);
            }
        }
        this.OooO = false;
    }

    public boolean OooOo0(@InterfaceC1485da Fragment fragment) {
        if (this.OooO0Oo.containsKey(fragment.OooOo)) {
            return this.OooO0oO ? this.OooO0oo : !this.OooO;
        }
        return true;
    }

    public void OooOo00(boolean z) {
        this.OooOO0 = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4204oo0O00oo.class != obj.getClass()) {
            return false;
        }
        C4204oo0O00oo c4204oo0O00oo = (C4204oo0O00oo) obj;
        return this.OooO0Oo.equals(c4204oo0O00oo.OooO0Oo) && this.OooO0o0.equals(c4204oo0O00oo.OooO0o0) && this.OooO0o.equals(c4204oo0O00oo.OooO0o);
    }

    public int hashCode() {
        return (((this.OooO0Oo.hashCode() * 31) + this.OooO0o0.hashCode()) * 31) + this.OooO0o.hashCode();
    }

    @InterfaceC1485da
    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.OooO0Oo.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.OooO0o0.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.OooO0o.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
