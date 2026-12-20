package com.app.framework.fake.service;

import com.app.framework.fake.hook.BinderInvocationStub;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC4007oOooooo0;

/* JADX INFO: loaded from: classes.dex */
public class IWifiScannerProxy extends BinderInvocationStub {
    public IWifiScannerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("wifiscanner"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC4007oOooooo0) C2762o0OOoOO.create(InterfaceC4007oOooooo0.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("wifiscanner"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("wifiscanner");
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
