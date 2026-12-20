package com.app.framework.fake.service;

import android.os.IInterface;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC0488Cb;
import com.ninja.engine.InterfaceC4844oooo0O0o;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IWindowManagerProxy extends BinderInvocationStub {
    public static final String TAG = "WindowManagerStub";

    @ProxyMethod("openSession")
    public static class OpenSession extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            IWindowSessionProxy iWindowSessionProxy = new IWindowSessionProxy((IInterface) method.invoke(obj, objArr));
            iWindowSessionProxy.injectHook();
            return iWindowSessionProxy.getProxyInvocation();
        }
    }

    public IWindowManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("window"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC4844oooo0O0o) C2762o0OOoOO.create(InterfaceC4844oooo0O0o.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("window"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("window");
        ((InterfaceC0488Cb) C2762o0OOoOO.create(InterfaceC0488Cb.class, null, false))._set_sWindowManagerService(null);
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
