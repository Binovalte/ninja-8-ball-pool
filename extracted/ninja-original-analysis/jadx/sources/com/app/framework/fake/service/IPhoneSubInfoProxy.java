package com.app.framework.fake.service;

import com.app.framework.fake.hook.ClassInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.MethodParameterUtils;
import com.ninja.engine.AbstractC4508ooOO0O0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IPhoneSubInfoProxy extends ClassInvocationStub {
    public static final String TAG = "IPhoneSubInfoProxy";

    @ProxyMethod("getLine1NumberForSubscriber")
    public static class getLine1NumberForSubscriber extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return null;
        }
    }

    public IPhoneSubInfoProxy() {
        if (AbstractC4508ooOO0O0.OooO00o()._check_sServiceHandleCacheEnabled() != null) {
            AbstractC4508ooOO0O0.OooO00o()._set_sServiceHandleCacheEnabled(Boolean.TRUE);
        }
        if (AbstractC4508ooOO0O0.OooO00o()._check_getSubscriberInfoService() != null) {
            AbstractC4508ooOO0O0.OooO00o().getSubscriberInfoService();
        }
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return AbstractC4508ooOO0O0.OooO00o().sIPhoneSubInfo();
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        AbstractC4508ooOO0O0.OooO00o()._set_sIPhoneSubInfo(obj2);
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        MethodParameterUtils.replaceFirstAppPkg(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
