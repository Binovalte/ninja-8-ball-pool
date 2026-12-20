package com.ninja.engine;

import androidx.fragment.app.Fragment;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oo0O00oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C4203oo0O00oO {

    @InterfaceC0711Ka
    public final Collection<Fragment> OooO00o;

    @InterfaceC0711Ka
    public final Map<String, C4203oo0O00oO> OooO0O0;

    @InterfaceC0711Ka
    public final Map<String, FG> OooO0OO;

    public C4203oo0O00oO(@InterfaceC0711Ka Collection<Fragment> collection, @InterfaceC0711Ka Map<String, C4203oo0O00oO> map, @InterfaceC0711Ka Map<String, FG> map2) {
        this.OooO00o = collection;
        this.OooO0O0 = map;
        this.OooO0OO = map2;
    }

    @InterfaceC0711Ka
    public Map<String, C4203oo0O00oO> OooO00o() {
        return this.OooO0O0;
    }

    @InterfaceC0711Ka
    public Collection<Fragment> OooO0O0() {
        return this.OooO00o;
    }

    @InterfaceC0711Ka
    public Map<String, FG> OooO0OO() {
        return this.OooO0OO;
    }

    public boolean OooO0Oo(Fragment fragment) {
        Collection<Fragment> collection = this.OooO00o;
        if (collection == null) {
            return false;
        }
        return collection.contains(fragment);
    }
}
