package com.app.framework.fake.service;

import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.MethodParameterUtils;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC0595Gi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ITelephonyRegistryProxy extends BinderInvocationStub {

    @ProxyMethod("listen")
    public static class Listen extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("listenForSubscriber")
    public static class ListenForSubscriber extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }
    }

    public ITelephonyRegistryProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("telephony.registry"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC0595Gi) C2762o0OOoOO.create(InterfaceC0595Gi.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("telephony.registry"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("telephony.registry");
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
