package com.app.framework.fake.service.context;

import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC4512ooOO0OO;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ContentServiceStub extends BinderInvocationStub {

    @ProxyMethod("notifyChange")
    public static class NotifyChange extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    @ProxyMethod("registerContentObserver")
    public static class RegisterContentObserver extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    public ContentServiceStub() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("content"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC4512ooOO0OO) C2762o0OOoOO.create(InterfaceC4512ooOO0OO.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("content"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("content");
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
