package com.app.framework.fake.service;

import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.fake.service.base.PkgMethodProxy;
import com.app.framework.fake.service.base.ValueMethodProxy;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C3468oOO000oO;
import com.ninja.engine.InterfaceC1480dQ;
import com.ninja.engine.InterfaceC1811iL;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IPermissionManagerProxy extends BinderInvocationStub {
    private static final String P = "permissionmgr";
    public static final String TAG = "IPermissionManagerProxy";

    @ProxyMethod("checkUidPermission")
    public static class CheckUidPermission extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[0];
            if (str == null || !IPermissionManagerProxy.isNetworkPermission(str)) {
                return method.invoke(obj, objArr);
            }
            return 0;
        }
    }

    public IPermissionManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService(P));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNetworkPermission(String str) {
        return str.equals("android.permission.INTERNET") || str.equals(C3468oOO000oO.OooO0O0) || str.equals("android.permission.ACCESS_WIFI_STATE") || str.equals("android.permission.CHANGE_NETWORK_STATE") || str.equals("android.permission.CHANGE_WIFI_STATE");
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC1480dQ) C2762o0OOoOO.create(InterfaceC1480dQ.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService(P));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService(P);
        ((InterfaceC1811iL) C2762o0OOoOO.create(InterfaceC1811iL.class, null, true))._set_sPermissionManager(obj2);
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }

    @Override // com.app.framework.fake.hook.BinderInvocationStub, com.app.framework.fake.hook.ClassInvocationStub
    public void onBindMethod() {
        super.onBindMethod();
        Boolean bool = Boolean.TRUE;
        addMethodHook(new ValueMethodProxy("addPermissionAsync", bool));
        addMethodHook(new ValueMethodProxy("addPermission", bool));
        addMethodHook(new ValueMethodProxy("performDexOpt", bool));
        Boolean bool2 = Boolean.FALSE;
        addMethodHook(new ValueMethodProxy("performDexOptIfNeeded", bool2));
        addMethodHook(new ValueMethodProxy("performDexOptSecondary", bool));
        addMethodHook(new ValueMethodProxy("addOnPermissionsChangeListener", 0));
        addMethodHook(new ValueMethodProxy("removeOnPermissionsChangeListener", 0));
        addMethodHook(new ValueMethodProxy("checkDeviceIdentifierAccess", bool2));
        addMethodHook(new PkgMethodProxy("shouldShowRequestPermissionRationale"));
        if (BuildCompat.isOreo()) {
            addMethodHook(new ValueMethodProxy("notifyDexLoad", 0));
            addMethodHook(new ValueMethodProxy("notifyPackageUse", 0));
            addMethodHook(new ValueMethodProxy("setInstantAppCookie", bool2));
            addMethodHook(new ValueMethodProxy("isInstantApp", bool2));
        }
    }
}
