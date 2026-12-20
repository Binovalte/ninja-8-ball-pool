package com.app.framework.fake.service;

import android.app.ActivityManager;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.fake.hook.ScanClass;
import com.app.framework.utils.compat.TaskDescriptionCompat;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.HU;
import com.ninja.engine.InterfaceC3066o0ooO;
import com.ninja.engine.UD;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@ScanClass({ActivityManagerCommonProxy.class})
public class IActivityTaskManagerProxy extends BinderInvocationStub {
    public static final String TAG = "ActivityTaskManager";

    @ProxyMethod("setTaskDescription")
    public static class SetTaskDescription extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            objArr[1] = TaskDescriptionCompat.fix((ActivityManager.TaskDescription) objArr[1]);
            return method.invoke(obj, objArr);
        }
    }

    public IActivityTaskManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("activity_task"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC3066o0ooO) C2762o0OOoOO.create(InterfaceC3066o0ooO.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("activity_task"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("activity_task");
        ((HU) C2762o0OOoOO.create(HU.class, null, false)).getService();
        ((UD) C2762o0OOoOO.create(UD.class, ((HU) C2762o0OOoOO.create(HU.class, null, false)).IActivityTaskManagerSingleton(), false))._set_mInstance(((InterfaceC3066o0ooO) C2762o0OOoOO.create(InterfaceC3066o0ooO.class, null, false)).asInterface(this));
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
