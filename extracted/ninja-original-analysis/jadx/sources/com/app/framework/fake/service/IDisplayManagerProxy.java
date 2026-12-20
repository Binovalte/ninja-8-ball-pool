package com.app.framework.fake.service;

import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.MethodParameterUtils;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC4964pT;
import com.ninja.engine.YS;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IDisplayManagerProxy extends ClassInvocationStub {

    @ProxyMethod("createVirtualDisplay")
    public static class CreateVirtualDisplay extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public String getMethodName() {
            return "createVirtualDisplay";
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((YS) C2762o0OOoOO.create(YS.class, ((InterfaceC4964pT) C2762o0OOoOO.create(InterfaceC4964pT.class, null, false)).getInstance(), false)).mDm();
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        ((YS) C2762o0OOoOO.create(YS.class, ((InterfaceC4964pT) C2762o0OOoOO.create(InterfaceC4964pT.class, null, false)).getInstance(), false))._set_mDm(getProxyInvocation());
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return ((YS) C2762o0OOoOO.create(YS.class, ((InterfaceC4964pT) C2762o0OOoOO.create(InterfaceC4964pT.class, null, false)).getInstance(), false)).mDm() != getProxyInvocation();
    }
}
