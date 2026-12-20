package com.app.framework.fake.service;

import android.app.Notification;
import com.app.framework.app.BActivityThread;
import com.app.framework.fake.frameworks.BNotificationManager;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.utils.MethodParameterUtils;
import com.app.framework.utils.compat.BuildCompat;
import com.app.framework.utils.compat.ParceledListSliceCompat;
import com.ninja.engine.C0512Da;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C4014oa;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1881jL;
import com.ninja.engine.InterfaceC1884jO;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class INotificationManagerProxy extends BinderInvocationStub {
    public static final String TAG = "INotificationManagerProxy";

    @ProxyMethod("cancelNotificationWithTag")
    public static class CancelNotificationWithTag extends MethodHook {
        public int getIdIndex() {
            return getTagIndex() + 1;
        }

        public int getTagIndex() {
            return BuildCompat.isR() ? 2 : 1;
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[getTagIndex()];
            BNotificationManager.get().cancelNotificationWithTag(((Integer) objArr[getIdIndex()]).intValue(), str);
            return 0;
        }
    }

    @ProxyMethod("createNotificationChannelGroups")
    @InterfaceC1300am(api = 26)
    public static class CreateNotificationChannelGroups extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            Iterator<?> it = ((InterfaceC1884jO) C2762o0OOoOO.create(InterfaceC1884jO.class, objArr[1], false)).getList().iterator();
            while (it.hasNext()) {
                BNotificationManager.get().createNotificationChannelGroup(C0512Da.OooO00o(it.next()));
            }
            return 0;
        }
    }

    @ProxyMethod("createNotificationChannels")
    @InterfaceC1300am(api = 26)
    public static class CreateNotificationChannels extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            List<?> list = ((InterfaceC1884jO) C2762o0OOoOO.create(InterfaceC1884jO.class, objArr[1], false)).getList();
            if (list == null) {
                return 0;
            }
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                BNotificationManager.get().createNotificationChannel(C4014oa.OooO00o(it.next()));
            }
            return 0;
        }
    }

    @ProxyMethod("deleteNotificationChannel")
    public static class DeleteNotificationChannel extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            BNotificationManager.get().deleteNotificationChannel((String) objArr[1]);
            return 0;
        }
    }

    @ProxyMethod("deleteNotificationChannelGroup")
    public static class DeleteNotificationChannelGroup extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            BNotificationManager.get().deleteNotificationChannelGroup((String) objArr[1]);
            return 0;
        }
    }

    @ProxyMethod("enqueueNotificationWithTag")
    public static class EnqueueNotificationWithTag extends MethodHook {
        public int getIdIndex() {
            return getTagIndex() + 1;
        }

        public int getTagIndex() {
            return 2;
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            String str = (String) objArr[getTagIndex()];
            BNotificationManager.get().enqueueNotificationWithTag(((Integer) objArr[getIdIndex()]).intValue(), str, (Notification) MethodParameterUtils.getFirstParam(objArr, Notification.class));
            return 0;
        }
    }

    @ProxyMethod("getNotificationChannel")
    public static class GetNotificationChannel extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return BNotificationManager.get().getNotificationChannel((String) objArr[objArr.length - 1]);
        }
    }

    @ProxyMethod("getNotificationChannelGroups")
    public static class GetNotificationChannelGroups extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ParceledListSliceCompat.create(BNotificationManager.get().getNotificationChannelGroups(BActivityThread.getAppPackageName()));
        }
    }

    @ProxyMethod("getNotificationChannels")
    public static class GetNotificationChannels extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return ParceledListSliceCompat.create(BNotificationManager.get().getNotificationChannels(BActivityThread.getAppPackageName()));
        }
    }

    public INotificationManagerProxy() {
        super(((InterfaceC1881jL) C2762o0OOoOO.create(InterfaceC1881jL.class, null, false)).getService().asBinder());
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC1881jL) C2762o0OOoOO.create(InterfaceC1881jL.class, null, false)).getService();
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        ((InterfaceC1881jL) C2762o0OOoOO.create(InterfaceC1881jL.class, null, false))._set_sService(getProxyInvocation());
        replaceSystemService("notification");
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        MethodParameterUtils.replaceAllAppPkg(objArr);
        return super.invoke(obj, method, objArr);
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
