package com.app.framework.core.env;

import android.content.pm.ApplicationInfo;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC2716o0OO0ooO;
import com.ninja.engine.InterfaceC5286uQ;

/* JADX INFO: loaded from: classes.dex */
public class VirtualRuntime {
    private static String sInitialPackageName;
    private static String sProcessName;

    public static String getInitialPackageName() {
        return sInitialPackageName;
    }

    public static String getProcessName() {
        return sProcessName;
    }

    public static void setupRuntime(String str, ApplicationInfo applicationInfo) {
        if (sProcessName != null) {
            return;
        }
        sInitialPackageName = applicationInfo.packageName;
        sProcessName = str;
        ((InterfaceC2716o0OO0ooO) C2762o0OOoOO.create(InterfaceC2716o0OO0ooO.class, null, false)).setArgV0(str);
        ((InterfaceC5286uQ) C2762o0OOoOO.create(InterfaceC5286uQ.class, null, false)).setAppName(str, 0);
    }
}
