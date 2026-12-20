package com.app.framework.fake.service;

import com.app.framework.fake.hook.BinderInvocationStub;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC1276aO;

/* JADX INFO: loaded from: classes.dex */
public class ISystemUpdateProxy extends BinderInvocationStub {
    public ISystemUpdateProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("system_update"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC1276aO) C2762o0OOoOO.create(InterfaceC1276aO.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("system_update"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("system_update");
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
