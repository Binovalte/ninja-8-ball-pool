package com.app.framework.fake.delegate;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IInterface;
import android.util.ArrayMap;
import com.app.framework.BlackBoxCore;
import com.app.framework.fake.service.context.providers.ContentProviderStub;
import com.app.framework.fake.service.context.providers.SystemProviderStub;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C3065o0oo0ooo;
import com.ninja.engine.InterfaceC0695Ji;
import com.ninja.engine.InterfaceC1277aP;
import com.ninja.engine.InterfaceC1484dU;
import com.ninja.engine.InterfaceC2945o0o0OoO0;
import com.ninja.engine.InterfaceC3438oO0ooO0;
import com.ninja.engine.InterfaceC3708oOOoOO0O;
import com.ninja.engine.InterfaceC3896oOoOoooo;
import com.ninja.engine.InterfaceC3933oOoo0oOO;
import com.ninja.engine.InterfaceC4744oooO0o;
import com.ninja.engine.InterfaceC5290uU;
import com.ninja.engine.J5;
import com.ninja.engine.LU;
import com.ninja.engine.TH;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ContentProviderDelegate {
    public static final String TAG = "ContentProviderDelegate";
    private static Set<String> sInjected = new HashSet();

    private static void clearContentProvider(Object obj) {
        if (!BuildCompat.isOreo()) {
            ((InterfaceC3708oOOoOO0O) C2762o0OOoOO.create(InterfaceC3708oOOoOO0O.class, obj, false))._set_mContentProvider(null);
            return;
        }
        Object objMProviderHolder = ((InterfaceC3933oOoo0oOO) C2762o0OOoOO.create(InterfaceC3933oOoo0oOO.class, obj, false)).mProviderHolder();
        if (objMProviderHolder != null) {
            ((LU) C2762o0OOoOO.create(LU.class, objMProviderHolder, false))._set_mContentProvider(null);
        }
    }

    public static void clearSettingProvider() {
        Object objSNameValueCache;
        Object objSNameValueCache2;
        Object objSNameValueCache3 = ((J5) C2762o0OOoOO.create(J5.class, null, false)).sNameValueCache();
        if (objSNameValueCache3 != null) {
            clearContentProvider(objSNameValueCache3);
        }
        Object objSNameValueCache4 = ((InterfaceC4744oooO0o) C2762o0OOoOO.create(InterfaceC4744oooO0o.class, null, false)).sNameValueCache();
        if (objSNameValueCache4 != null) {
            clearContentProvider(objSNameValueCache4);
        }
        int i = Build.VERSION.SDK_INT;
        if (C3065o0oo0ooo.classReady((Class<?>) InterfaceC2945o0o0OoO0.class) != null && (objSNameValueCache2 = ((InterfaceC3438oO0ooO0) C2762o0OOoOO.create(InterfaceC3438oO0ooO0.class, null, false)).sNameValueCache()) != null) {
            clearContentProvider(objSNameValueCache2);
        }
        if (i >= 28) {
            try {
                if (C3065o0oo0ooo.classReady((Class<?>) InterfaceC1484dU.class) == null || (objSNameValueCache = ((InterfaceC5290uU) C2762o0OOoOO.create(InterfaceC5290uU.class, null, false)).sNameValueCache()) == null) {
                    return;
                }
                clearContentProvider(objSNameValueCache);
            } catch (Throwable unused) {
            }
        }
    }

    public static void init() {
        IInterface iInterfaceWrapper;
        clearSettingProvider();
        BlackBoxCore.getContext().getContentResolver().call(Uri.parse("content://settings"), "", (String) null, (Bundle) null);
        for (Object obj : ((ArrayMap) ((InterfaceC3896oOoOoooo) C2762o0OOoOO.create(InterfaceC3896oOoOoooo.class, BlackBoxCore.mainThread(), false)).mProviderMap()).values()) {
            String[] strArrMNames = ((InterfaceC0695Ji) C2762o0OOoOO.create(InterfaceC0695Ji.class, obj, false)).mNames();
            if (strArrMNames != null && strArrMNames.length > 0) {
                String str = strArrMNames[0];
                if (!sInjected.contains(str)) {
                    sInjected.add(str);
                    IInterface iInterfaceMProvider = ((InterfaceC0695Ji) C2762o0OOoOO.create(InterfaceC0695Ji.class, obj, false)).mProvider();
                    str.getClass();
                    switch (str) {
                        case "media":
                        case "telephony":
                        case "settings":
                            iInterfaceWrapper = new SystemProviderStub().wrapper(iInterfaceMProvider, BlackBoxCore.getHostPkg());
                            break;
                        default:
                            iInterfaceWrapper = new ContentProviderStub().wrapper(iInterfaceMProvider, BlackBoxCore.getHostPkg());
                            break;
                    }
                    ((InterfaceC0695Ji) C2762o0OOoOO.create(InterfaceC0695Ji.class, obj, false))._set_mProvider(iInterfaceWrapper);
                    ((InterfaceC0695Ji) C2762o0OOoOO.create(InterfaceC0695Ji.class, obj, false))._set_mNames(new String[]{str});
                }
            }
        }
    }

    public static void update(Object obj, String str) {
        IInterface iInterfaceWrapper;
        IInterface iInterfaceProvider = BuildCompat.isOreo() ? ((TH) C2762o0OOoOO.create(TH.class, obj, false)).provider() : ((InterfaceC1277aP) C2762o0OOoOO.create(InterfaceC1277aP.class, obj, false)).provider();
        if (iInterfaceProvider instanceof Proxy) {
            return;
        }
        str.getClass();
        switch (str) {
            case "media":
            case "telephony":
            case "settings":
                iInterfaceWrapper = new SystemProviderStub().wrapper(iInterfaceProvider, BlackBoxCore.getHostPkg());
                break;
            default:
                iInterfaceWrapper = new ContentProviderStub().wrapper(iInterfaceProvider, BlackBoxCore.getHostPkg());
                break;
        }
        if (BuildCompat.isOreo()) {
            ((TH) C2762o0OOoOO.create(TH.class, obj, false))._set_provider(iInterfaceWrapper);
        } else {
            ((InterfaceC1277aP) C2762o0OOoOO.create(InterfaceC1277aP.class, obj, false))._set_provider(iInterfaceWrapper);
        }
    }
}
