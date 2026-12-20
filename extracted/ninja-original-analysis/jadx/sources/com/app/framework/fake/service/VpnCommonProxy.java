package com.app.framework.fake.service;

import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.proxy.ProxyVpnService;
import com.app.framework.utils.MethodParameterUtils;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC2190nR;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VpnCommonProxy {

    @ProxyMethod("prepareVpn")
    public static class PrepareVpn extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("establishVpn")
    public static class establishVpn extends MethodHook {
        private void handlePackage(List<String> list) {
            if (list != null && list.contains(BActivityThread.getAppPackageName())) {
                list.add(BlackBoxCore.getHostPkg());
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            InterfaceC2190nR interfaceC2190nR = (InterfaceC2190nR) C2762o0OOoOO.create(InterfaceC2190nR.class, objArr[0], false);
            interfaceC2190nR._set_user(ProxyVpnService.class.getName());
            handlePackage(interfaceC2190nR.allowedApplications());
            handlePackage(interfaceC2190nR.disallowedApplications());
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("setVpnPackageAuthorization")
    public static class setVpnPackageAuthorization extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }
}
