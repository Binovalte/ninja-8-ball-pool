package com.app.framework.fake.service;

import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C5090ra;
import com.ninja.engine.InterfaceC4268oo0Oo0OO;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IAlarmManagerProxy extends BinderInvocationStub {

    @ProxyMethod("set")
    public static class Set extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    public IAlarmManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService(C5090ra.o00000Oo));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC4268oo0Oo0OO) C2762o0OOoOO.create(InterfaceC4268oo0Oo0OO.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService(C5090ra.o00000Oo));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService(C5090ra.o00000Oo);
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
