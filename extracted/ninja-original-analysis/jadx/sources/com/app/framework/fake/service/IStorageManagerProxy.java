package com.app.framework.fake.service;

import android.os.storage.StorageVolume;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC1475dL;
import com.ninja.engine.InterfaceC5356vS;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IStorageManagerProxy extends BinderInvocationStub {

    @ProxyMethod("getVolumeList")
    public static class GetVolumeList extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            if (objArr == null) {
                StorageVolume[] volumeList = BlackBoxCore.getBStorageManager().getVolumeList(BActivityThread.getBUid(), null, 0, BActivityThread.getUserId());
                return volumeList == null ? method.invoke(obj, objArr) : volumeList;
            }
            try {
                StorageVolume[] volumeList2 = BlackBoxCore.getBStorageManager().getVolumeList(((Integer) objArr[0]).intValue(), (String) objArr[1], ((Integer) objArr[2]).intValue(), BActivityThread.getUserId());
                return volumeList2 == null ? method.invoke(obj, objArr) : volumeList2;
            } catch (Throwable unused) {
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("mkdirs")
    public static class mkdirs extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return 0;
        }
    }

    public IStorageManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("mount"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return BuildCompat.isOreo() ? ((InterfaceC5356vS) C2762o0OOoOO.create(InterfaceC5356vS.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("mount")) : ((InterfaceC1475dL) C2762o0OOoOO.create(InterfaceC1475dL.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("mount"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("mount");
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
