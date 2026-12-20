package com.app.framework.fake.service;

import android.os.IBinder;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.utils.MethodParameterUtils;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC1553eO;
import com.ninja.engine.NP;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IVibratorServiceProxy extends BinderInvocationStub {
    private static String NAME;

    static {
        NAME = BuildCompat.isS() ? "vibrator_manager" : "vibrator";
    }

    public IVibratorServiceProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService(NAME));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        IBinder service = AbstractC4265oo0Oo00O.OooO00o().getService(NAME);
        return BuildCompat.isS() ? ((InterfaceC1553eO) C2762o0OOoOO.create(InterfaceC1553eO.class, null, false)).asInterface(service) : ((NP) C2762o0OOoOO.create(NP.class, null, false)).asInterface(service);
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService(NAME);
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        MethodParameterUtils.replaceFirstUid(objArr);
        MethodParameterUtils.replaceFirstAppPkg(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
