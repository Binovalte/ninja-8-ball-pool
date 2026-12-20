package com.app.framework.fake.service;

import android.annotation.TargetApi;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.utils.MethodParameterUtils;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.EU;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(26)
public class IStorageStatsManagerProxy extends BinderInvocationStub {
    public IStorageStatsManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("storagestats"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((EU) C2762o0OOoOO.create(EU.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("storagestats"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("storagestats");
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
