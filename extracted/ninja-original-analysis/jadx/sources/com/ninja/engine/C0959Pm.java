package com.ninja.engine;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Pm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(api = 30)
public class C0959Pm implements InterfaceC3170oO000Ooo {

    /* JADX INFO: renamed from: com.ninja.engine.Pm$OooO0O0 */
    public static class OooO0O0 {
        public static final C0959Pm OooO00o = new C0959Pm();
    }

    public C0959Pm() {
    }

    public static InterfaceC3170oO000Ooo OooO0OO() {
        return OooO0O0.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC3170oO000Ooo
    @InterfaceC1485da
    public Context OooO00o(Context context, Map<Integer, Integer> map) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, C1293ak.OooOOO.o0Oo0OOo);
        contextThemeWrapper.applyOverrideConfiguration(new Configuration());
        return C1009Rm.OooO00o(contextThemeWrapper, map) ? contextThemeWrapper : context;
    }

    @Override // com.ninja.engine.InterfaceC3170oO000Ooo
    public boolean OooO0O0(Context context, Map<Integer, Integer> map) {
        if (!C1009Rm.OooO00o(context, map)) {
            return false;
        }
        Sy.OooO00o(context, C1293ak.OooOOO.o0Oo0OOo);
        return true;
    }
}
