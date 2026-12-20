package com.ninja.engine;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.ninja.engine.o00oOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2541o00oOooo {
    public static final String OooO00o = "AppVersionSignature";
    public static final ConcurrentMap<String, InterfaceC4889ooooOoO> OooO0O0 = new ConcurrentHashMap();

    @InterfaceC0711Ka
    public static PackageInfo OooO00o(@InterfaceC1485da Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot resolve info for");
            sb.append(context.getPackageName());
            return null;
        }
    }

    @InterfaceC1485da
    public static String OooO0O0(@InterfaceC0711Ka PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @InterfaceC1485da
    public static InterfaceC4889ooooOoO OooO0OO(@InterfaceC1485da Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, InterfaceC4889ooooOoO> concurrentMap = OooO0O0;
        InterfaceC4889ooooOoO interfaceC4889ooooOoO = concurrentMap.get(packageName);
        if (interfaceC4889ooooOoO != null) {
            return interfaceC4889ooooOoO;
        }
        InterfaceC4889ooooOoO interfaceC4889ooooOoOOooO0Oo = OooO0Oo(context);
        InterfaceC4889ooooOoO interfaceC4889ooooOoOPutIfAbsent = concurrentMap.putIfAbsent(packageName, interfaceC4889ooooOoOOooO0Oo);
        return interfaceC4889ooooOoOPutIfAbsent == null ? interfaceC4889ooooOoOOooO0Oo : interfaceC4889ooooOoOPutIfAbsent;
    }

    @InterfaceC1485da
    public static InterfaceC4889ooooOoO OooO0Oo(@InterfaceC1485da Context context) {
        return new C4015ob(OooO0O0(OooO00o(context)));
    }

    @PH
    public static void OooO0o0() {
        OooO0O0.clear();
    }
}
