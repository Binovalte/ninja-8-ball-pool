package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.C1465dF;
import com.ninja.engine.ComponentCallbacks2C1054Sl;
import com.ninja.engine.InterfaceC1104Ul;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2873o0o00000;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class OooO00o {
    public final Map<AbstractC0265OooO0oo, ComponentCallbacks2C1054Sl> OooO00o = new HashMap();

    @InterfaceC1485da
    public final com.bumptech.glide.manager.OooO0O0.InterfaceC0045OooO0O0 OooO0O0;

    /* JADX INFO: renamed from: com.bumptech.glide.manager.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0044OooO00o implements InterfaceC2873o0o00000 {
        public final /* synthetic */ AbstractC0265OooO0oo OooOOoo;

        public C0044OooO00o(AbstractC0265OooO0oo abstractC0265OooO0oo) {
            this.OooOOoo = abstractC0265OooO0oo;
        }

        @Override // com.ninja.engine.InterfaceC2873o0o00000
        public void OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC2873o0o00000
        public void OooOO0() {
            OooO00o.this.OooO00o.remove(this.OooOOoo);
        }

        @Override // com.ninja.engine.InterfaceC2873o0o00000
        public void OooOOO0() {
        }
    }

    public final class OooO0O0 implements InterfaceC1104Ul {
        public final FragmentManager OooO00o;

        public OooO0O0(FragmentManager fragmentManager) {
            this.OooO00o = fragmentManager;
        }

        @Override // com.ninja.engine.InterfaceC1104Ul
        @InterfaceC1485da
        public Set<ComponentCallbacks2C1054Sl> OooO00o() {
            HashSet hashSet = new HashSet();
            OooO0O0(this.OooO00o, hashSet);
            return hashSet;
        }

        public final void OooO0O0(FragmentManager fragmentManager, Set<ComponentCallbacks2C1054Sl> set) {
            List<Fragment> listO00000O = fragmentManager.o00000O();
            int size = listO00000O.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = listO00000O.get(i);
                OooO0O0(fragment.OooOOo(), set);
                ComponentCallbacks2C1054Sl componentCallbacks2C1054SlOooO00o = OooO00o.this.OooO00o(fragment.OooO00o());
                if (componentCallbacks2C1054SlOooO00o != null) {
                    set.add(componentCallbacks2C1054SlOooO00o);
                }
            }
        }
    }

    public OooO00o(@InterfaceC1485da com.bumptech.glide.manager.OooO0O0.InterfaceC0045OooO0O0 interfaceC0045OooO0O0) {
        this.OooO0O0 = interfaceC0045OooO0O0;
    }

    public ComponentCallbacks2C1054Sl OooO00o(AbstractC0265OooO0oo abstractC0265OooO0oo) {
        C1465dF.OooO0O0();
        return this.OooO00o.get(abstractC0265OooO0oo);
    }

    public ComponentCallbacks2C1054Sl OooO0O0(Context context, com.bumptech.glide.OooO00o oooO00o, AbstractC0265OooO0oo abstractC0265OooO0oo, FragmentManager fragmentManager, boolean z) {
        C1465dF.OooO0O0();
        ComponentCallbacks2C1054Sl componentCallbacks2C1054SlOooO00o = OooO00o(abstractC0265OooO0oo);
        if (componentCallbacks2C1054SlOooO00o != null) {
            return componentCallbacks2C1054SlOooO00o;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(abstractC0265OooO0oo);
        ComponentCallbacks2C1054Sl componentCallbacks2C1054SlOooO00o2 = this.OooO0O0.OooO00o(oooO00o, lifecycleLifecycle, new OooO0O0(fragmentManager), context);
        this.OooO00o.put(abstractC0265OooO0oo, componentCallbacks2C1054SlOooO00o2);
        lifecycleLifecycle.OooO0o0(new C0044OooO00o(abstractC0265OooO0oo));
        if (z) {
            componentCallbacks2C1054SlOooO00o2.OooO0O0();
        }
        return componentCallbacks2C1054SlOooO00o2;
    }
}
