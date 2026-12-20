package com.ninja.engine;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.app.INotificationSideChannel;

/* JADX INFO: renamed from: com.ninja.engine.Ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC0464Ba extends Service {

    /* JADX INFO: renamed from: com.ninja.engine.Ba$OooO00o */
    public class OooO00o extends INotificationSideChannel.Stub {
        public OooO00o() {
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void cancel(String str, int i, String str2) throws RemoteException {
            AbstractServiceC0464Ba.this.OooO0OO(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                AbstractServiceC0464Ba.this.OooO00o(str, i, str2);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void cancelAll(String str) {
            AbstractServiceC0464Ba.this.OooO0OO(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                AbstractServiceC0464Ba.this.OooO0O0(str);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void notify(String str, int i, String str2, Notification notification) throws RemoteException {
            AbstractServiceC0464Ba.this.OooO0OO(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                AbstractServiceC0464Ba.this.OooO0Oo(str, i, str2, notification);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    public abstract void OooO00o(String str, int i, String str2);

    public abstract void OooO0O0(String str);

    public void OooO0OO(int i, String str) {
        for (String str2 : getPackageManager().getPackagesForUid(i)) {
            if (str2.equals(str)) {
                return;
            }
        }
        throw new SecurityException("NotificationSideChannelService: Uid " + i + " is not authorized for package " + str);
    }

    public abstract void OooO0Oo(String str, int i, String str2, Notification notification);

    @Override // android.app.Service
    @InterfaceC3497oOO0O0oo(api = 19, message = "SDKs past 19 have no need for side channeling.")
    public IBinder onBind(Intent intent) {
        intent.getAction().equals(C0538Ea.OooO0oO);
        return null;
    }
}
