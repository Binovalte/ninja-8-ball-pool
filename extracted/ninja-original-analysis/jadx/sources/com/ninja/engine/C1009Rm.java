package com.ninja.engine;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Rm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(api = 30)
public final class C1009Rm {
    public static boolean OooO00o(Context context, Map<Integer, Integer> map) {
        ResourcesLoader resourcesLoaderOooO00o = C3169oO000OoO.OooO00o(context, map);
        if (resourcesLoaderOooO00o == null) {
            return false;
        }
        context.getResources().addLoaders(resourcesLoaderOooO00o);
        return true;
    }

    public static boolean OooO0O0(int i) {
        return 28 <= i && i <= 31;
    }
}
