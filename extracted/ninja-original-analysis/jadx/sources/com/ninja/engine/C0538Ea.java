package com.ninja.engine;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0538Ea {
    public static final int OooO = 1000;
    public static final String OooO0OO = "NotifManCompat";
    public static final String OooO0Oo = "checkOpNoThrow";
    public static final String OooO0o = "android.support.useSideChannel";
    public static final String OooO0o0 = "OP_POST_NOTIFICATION";
    public static final String OooO0oO = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
    public static final int OooO0oo = 19;
    public static final int OooOO0 = 6;
    public static final String OooOO0O = "enabled_notification_listeners";

    @InterfaceC4385oo0ooo("sEnabledNotificationListenersLock")
    public static String OooOOO0 = null;

    @InterfaceC4385oo0ooo("sLock")
    public static ServiceConnectionC0543OooOO0o OooOOOo = null;
    public static final int OooOOo = 2;
    public static final int OooOOo0 = 1;
    public static final int OooOOoo = 3;
    public static final int OooOo = 1;
    public static final int OooOo0 = 0;
    public static final int OooOo00 = 4;
    public static final int OooOo0O = -1000;
    public static final int OooOo0o = 0;
    public static final int OooOoO = 3;
    public static final int OooOoO0 = 2;
    public static final int OooOoOO = 4;
    public static final int OooOoo0 = 5;
    public final Context OooO00o;
    public final NotificationManager OooO0O0;
    public static final Object OooOO0o = new Object();

    @InterfaceC4385oo0ooo("sEnabledNotificationListenersLock")
    public static Set<String> OooOOO = new HashSet();
    public static final Object OooOOOO = new Object();

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO */
    public static class OooO {
        public final String OooO00o;
        public final int OooO0O0;
        public Notification OooO0OO;

        public OooO(int i, @InterfaceC1485da Notification notification) {
            this(null, i, notification);
        }

        public OooO(@InterfaceC0711Ka String str, int i, @InterfaceC1485da Notification notification) {
            this.OooO00o = str;
            this.OooO0O0 = i;
            this.OooO0OO = notification;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        public static List<StatusBarNotification> OooO00o(NotificationManager notificationManager) {
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            return activeNotifications == null ? new ArrayList() : Arrays.asList(activeNotifications);
        }

        public static int OooO0O0(NotificationManager notificationManager) {
            return notificationManager.getCurrentInterruptionFilter();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO0O0 */
    @InterfaceC1300am(24)
    public static class OooO0O0 {
        public static boolean OooO00o(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        public static int OooO0O0(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO0OO */
    @InterfaceC1300am(26)
    public static class OooO0OO {
        public static NotificationChannel OooO(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        public static void OooO00o(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        public static void OooO0O0(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        public static void OooO0OO(NotificationManager notificationManager, List<NotificationChannelGroup> list) {
            notificationManager.createNotificationChannelGroups(list);
        }

        public static void OooO0Oo(NotificationManager notificationManager, List<NotificationChannel> list) {
            notificationManager.createNotificationChannels(list);
        }

        public static void OooO0o(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        public static void OooO0o0(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        public static String OooO0oO(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        public static String OooO0oo(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        public static List<NotificationChannelGroup> OooOO0(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        public static List<NotificationChannel> OooOO0O(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(28)
    public static class C0539OooO0Oo {
        public static NotificationChannelGroup OooO00o(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO0o */
    @InterfaceC1300am(34)
    public static class OooO0o {
        public static boolean OooO00o(NotificationManager notificationManager) {
            return notificationManager.canUseFullScreenIntent();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(30)
    public static class C0540OooO0o0 {
        public static NotificationChannel OooO00o(NotificationManager notificationManager, String str, String str2) {
            return notificationManager.getNotificationChannel(str, str2);
        }

        public static String OooO0O0(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO0oO, reason: case insensitive filesystem */
    public static class C0541OooO0oO implements OooOOO0 {
        public final String OooO00o;
        public final int OooO0O0;
        public final String OooO0OO;
        public final boolean OooO0Oo;

        public C0541OooO0oO(String str) {
            this.OooO00o = str;
            this.OooO0O0 = 0;
            this.OooO0OO = null;
            this.OooO0Oo = true;
        }

        @Override // com.ninja.engine.C0538Ea.OooOOO0
        public void OooO00o(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.OooO0Oo) {
                iNotificationSideChannel.cancelAll(this.OooO00o);
            } else {
                iNotificationSideChannel.cancel(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
        }

        @InterfaceC1485da
        public String toString() {
            return "CancelTask[packageName:" + this.OooO00o + ", id:" + this.OooO0O0 + ", tag:" + this.OooO0OO + ", all:" + this.OooO0Oo + "]";
        }

        public C0541OooO0oO(String str, int i, String str2) {
            this.OooO00o = str;
            this.OooO0O0 = i;
            this.OooO0OO = str2;
            this.OooO0Oo = false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0542OooO0oo {
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooOO0 */
    public static class OooOO0 implements OooOOO0 {
        public final String OooO00o;
        public final int OooO0O0;
        public final String OooO0OO;
        public final Notification OooO0Oo;

        public OooOO0(String str, int i, String str2, Notification notification) {
            this.OooO00o = str;
            this.OooO0O0 = i;
            this.OooO0OO = str2;
            this.OooO0Oo = notification;
        }

        @Override // com.ninja.engine.C0538Ea.OooOOO0
        public void OooO00o(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
        }

        @InterfaceC1485da
        public String toString() {
            return "NotifyTask[packageName:" + this.OooO00o + ", id:" + this.OooO0O0 + ", tag:" + this.OooO0OO + "]";
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooOO0O */
    public static class OooOO0O {
        public final ComponentName OooO00o;
        public final IBinder OooO0O0;

        public OooOO0O(ComponentName componentName, IBinder iBinder) {
            this.OooO00o = componentName;
            this.OooO0O0 = iBinder;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooOO0o, reason: case insensitive filesystem */
    public static class ServiceConnectionC0543OooOO0o implements Handler.Callback, ServiceConnection {
        public static final int OooO = 1;
        public static final int OooO0oo = 0;
        public static final int OooOO0 = 2;
        public static final int OooOO0O = 3;
        public final Context OooO0OO;
        public final HandlerThread OooO0Oo;
        public final Handler OooO0o0;
        public final Map<ComponentName, OooO00o> OooO0o = new HashMap();
        public Set<String> OooO0oO = new HashSet();

        /* JADX INFO: renamed from: com.ninja.engine.Ea$OooOO0o$OooO00o */
        public static class OooO00o {
            public final ComponentName OooO00o;
            public INotificationSideChannel OooO0OO;
            public boolean OooO0O0 = false;
            public ArrayDeque<OooOOO0> OooO0Oo = new ArrayDeque<>();
            public int OooO0o0 = 0;

            public OooO00o(ComponentName componentName) {
                this.OooO00o = componentName;
            }
        }

        public ServiceConnectionC0543OooOO0o(Context context) {
            this.OooO0OO = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.OooO0Oo = handlerThread;
            handlerThread.start();
            this.OooO0o0 = new Handler(handlerThread.getLooper(), this);
        }

        public final void OooO(OooO00o oooO00o) {
            if (this.OooO0o0.hasMessages(3, oooO00o.OooO00o)) {
                return;
            }
            int i = oooO00o.OooO0o0;
            int i2 = i + 1;
            oooO00o.OooO0o0 = i2;
            if (i2 <= 6) {
                int i3 = (1 << i) * 1000;
                if (Log.isLoggable(C0538Ea.OooO0OO, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Scheduling retry for ");
                    sb.append(i3);
                    sb.append(" ms");
                }
                this.OooO0o0.sendMessageDelayed(this.OooO0o0.obtainMessage(3, oooO00o.OooO00o), i3);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Giving up on delivering ");
            sb2.append(oooO00o.OooO0Oo.size());
            sb2.append(" tasks to ");
            sb2.append(oooO00o.OooO00o);
            sb2.append(" after ");
            sb2.append(oooO00o.OooO0o0);
            sb2.append(" retries");
            oooO00o.OooO0Oo.clear();
        }

        public final boolean OooO00o(OooO00o oooO00o) {
            if (oooO00o.OooO0O0) {
                return true;
            }
            boolean zBindService = this.OooO0OO.bindService(new Intent(C0538Ea.OooO0oO).setComponent(oooO00o.OooO00o), this, 33);
            oooO00o.OooO0O0 = zBindService;
            if (zBindService) {
                oooO00o.OooO0o0 = 0;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to bind to listener ");
                sb.append(oooO00o.OooO00o);
                this.OooO0OO.unbindService(this);
            }
            return oooO00o.OooO0O0;
        }

        public final void OooO0O0(OooO00o oooO00o) {
            if (oooO00o.OooO0O0) {
                this.OooO0OO.unbindService(this);
                oooO00o.OooO0O0 = false;
            }
            oooO00o.OooO0OO = null;
        }

        public final void OooO0OO(OooOOO0 oooOOO0) {
            OooOO0();
            for (OooO00o oooO00o : this.OooO0o.values()) {
                oooO00o.OooO0Oo.add(oooOOO0);
                OooO0oO(oooO00o);
            }
        }

        public final void OooO0Oo(ComponentName componentName) {
            OooO00o oooO00o = this.OooO0o.get(componentName);
            if (oooO00o != null) {
                OooO0oO(oooO00o);
            }
        }

        public final void OooO0o(ComponentName componentName) {
            OooO00o oooO00o = this.OooO0o.get(componentName);
            if (oooO00o != null) {
                OooO0O0(oooO00o);
            }
        }

        public final void OooO0o0(ComponentName componentName, IBinder iBinder) {
            OooO00o oooO00o = this.OooO0o.get(componentName);
            if (oooO00o != null) {
                oooO00o.OooO0OO = INotificationSideChannel.Stub.asInterface(iBinder);
                oooO00o.OooO0o0 = 0;
                OooO0oO(oooO00o);
            }
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0091  */
        /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
        public final void OooO0oO(OooO00o oooO00o) {
            StringBuilder sb;
            String str;
            if (Log.isLoggable(C0538Ea.OooO0OO, 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Processing component ");
                sb2.append(oooO00o.OooO00o);
                sb2.append(", ");
                sb2.append(oooO00o.OooO0Oo.size());
                sb2.append(" queued tasks");
            }
            if (oooO00o.OooO0Oo.isEmpty()) {
                return;
            }
            if (!OooO00o(oooO00o) || oooO00o.OooO0OO == null) {
                OooO(oooO00o);
                return;
            }
            while (true) {
                OooOOO0 oooOOO0Peek = oooO00o.OooO0Oo.peek();
                if (oooOOO0Peek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable(C0538Ea.OooO0OO, 3)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Sending task ");
                        sb3.append(oooOOO0Peek);
                    }
                    oooOOO0Peek.OooO00o(oooO00o.OooO0OO);
                    oooO00o.OooO0Oo.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable(C0538Ea.OooO0OO, 3)) {
                        sb = new StringBuilder();
                        str = "Remote service has died: ";
                        sb.append(str);
                        sb.append(oooO00o.OooO00o);
                    }
                } catch (RemoteException unused2) {
                    sb = new StringBuilder();
                    str = "RemoteException communicating with ";
                    sb.append(str);
                    sb.append(oooO00o.OooO00o);
                    if (oooO00o.OooO0Oo.isEmpty()) {
                    }
                    OooO(oooO00o);
                }
            }
            if (oooO00o.OooO0Oo.isEmpty()) {
                OooO(oooO00o);
            }
        }

        public void OooO0oo(OooOOO0 oooOOO0) {
            this.OooO0o0.obtainMessage(0, oooOOO0).sendToTarget();
        }

        public final void OooOO0() {
            Set<String> setOooOo00 = C0538Ea.OooOo00(this.OooO0OO);
            if (setOooOo00.equals(this.OooO0oO)) {
                return;
            }
            this.OooO0oO = setOooOo00;
            List<ResolveInfo> listQueryIntentServices = this.OooO0OO.getPackageManager().queryIntentServices(new Intent().setAction(C0538Ea.OooO0oO), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setOooOo00.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Permission present on component ");
                        sb.append(componentName);
                        sb.append(", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.OooO0o.containsKey(componentName2)) {
                    if (Log.isLoggable(C0538Ea.OooO0OO, 3)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Adding listener record for ");
                        sb2.append(componentName2);
                    }
                    this.OooO0o.put(componentName2, new OooO00o(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, OooO00o>> it = this.OooO0o.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, OooO00o> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable(C0538Ea.OooO0OO, 3)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Removing listener record for ");
                        sb3.append(next.getKey());
                    }
                    OooO0O0(next.getValue());
                    it.remove();
                }
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                OooO0OO((OooOOO0) message.obj);
                return true;
            }
            if (i == 1) {
                OooOO0O oooOO0O = (OooOO0O) message.obj;
                OooO0o0(oooOO0O.OooO00o, oooOO0O.OooO0O0);
                return true;
            }
            if (i == 2) {
                OooO0o((ComponentName) message.obj);
                return true;
            }
            if (i != 3) {
                return false;
            }
            OooO0Oo((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable(C0538Ea.OooO0OO, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Connected to service ");
                sb.append(componentName);
            }
            this.OooO0o0.obtainMessage(1, new OooOO0O(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable(C0538Ea.OooO0OO, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Disconnected from service ");
                sb.append(componentName);
            }
            this.OooO0o0.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ea$OooOOO0 */
    public interface OooOOO0 {
        void OooO00o(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    @PH
    public C0538Ea(@InterfaceC1485da NotificationManager notificationManager, @InterfaceC1485da Context context) {
        this.OooO00o = context;
        this.OooO0O0 = notificationManager;
    }

    @InterfaceC1485da
    public static C0538Ea OooOOo0(@InterfaceC1485da Context context) {
        return new C0538Ea(context);
    }

    @InterfaceC1485da
    public static Set<String> OooOo00(@InterfaceC1485da Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), OooOO0O);
        synchronized (OooOO0o) {
            if (string != null) {
                try {
                    if (!string.equals(OooOOO0)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        OooOOO = hashSet;
                        OooOOO0 = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = OooOOO;
        }
        return set;
    }

    public static boolean Oooo0O0(Notification notification) {
        Bundle bundleOooOOO = C5090ra.OooOOO(notification);
        return bundleOooOOO != null && bundleOooOOO.getBoolean(OooO0o);
    }

    public void OooO(@InterfaceC1485da C4966pa c4966pa) {
        OooO0oo(c4966pa.OooO0o());
    }

    public boolean OooO00o() {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO0O0.OooO00o(this.OooO0O0);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.OooO00o.getSystemService("appops");
        ApplicationInfo applicationInfo = this.OooO00o.getApplicationInfo();
        String packageName = this.OooO00o.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod(OooO0Oo, cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField(OooO0o0).get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public boolean OooO0O0() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return true;
        }
        if (i < 34) {
            return this.OooO00o.checkSelfPermission("android.permission.USE_FULL_SCREEN_INTENT") == 0;
        }
        return OooO0o.OooO00o(this.OooO0O0);
    }

    public void OooO0OO(int i) {
        OooO0Oo(null, i);
    }

    public void OooO0Oo(@InterfaceC0711Ka String str, int i) {
        this.OooO0O0.cancel(str, i);
    }

    public void OooO0o(@InterfaceC1485da NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO0OO.OooO00o(this.OooO0O0, notificationChannel);
        }
    }

    public void OooO0o0() {
        this.OooO0O0.cancelAll();
    }

    public void OooO0oO(@InterfaceC1485da C2194na c2194na) {
        OooO0o(c2194na.OooOOO0());
    }

    public void OooO0oo(@InterfaceC1485da NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO0OO.OooO0O0(this.OooO0O0, notificationChannelGroup);
        }
    }

    public void OooOO0(@InterfaceC1485da List<NotificationChannelGroup> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO0OO.OooO0OO(this.OooO0O0, list);
        }
    }

    public void OooOO0O(@InterfaceC1485da List<C4966pa> list) {
        if (Build.VERSION.SDK_INT < 26 || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C4966pa> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().OooO0o());
        }
        OooO0OO.OooO0OO(this.OooO0O0, arrayList);
    }

    public void OooOO0o(@InterfaceC1485da List<NotificationChannel> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO0OO.OooO0Oo(this.OooO0O0, list);
        }
    }

    public void OooOOO(@InterfaceC1485da String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO0OO.OooO0o0(this.OooO0O0, str);
        }
    }

    public void OooOOO0(@InterfaceC1485da List<C2194na> list) {
        if (Build.VERSION.SDK_INT < 26 || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C2194na> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().OooOOO0());
        }
        OooO0OO.OooO0Oo(this.OooO0O0, arrayList);
    }

    public void OooOOOO(@InterfaceC1485da String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO0OO.OooO0o(this.OooO0O0, str);
        }
    }

    public void OooOOOo(@InterfaceC1485da Collection<String> collection) {
        if (Build.VERSION.SDK_INT >= 26) {
            Iterator<NotificationChannel> it = OooO0OO.OooOO0O(this.OooO0O0).iterator();
            while (it.hasNext()) {
                NotificationChannel notificationChannelOooO00o = C4014oa.OooO00o(it.next());
                if (!collection.contains(OooO0OO.OooO0oO(notificationChannelOooO00o)) && (Build.VERSION.SDK_INT < 30 || !collection.contains(C0540OooO0o0.OooO0O0(notificationChannelOooO00o)))) {
                    OooO0OO.OooO0o0(this.OooO0O0, OooO0OO.OooO0oO(notificationChannelOooO00o));
                }
            }
        }
    }

    @InterfaceC1485da
    public List<StatusBarNotification> OooOOo() {
        return Build.VERSION.SDK_INT >= 23 ? OooO00o.OooO00o(this.OooO0O0) : new ArrayList();
    }

    public int OooOOoo() {
        if (Build.VERSION.SDK_INT < 23) {
            return 0;
        }
        return OooO00o.OooO0O0(this.OooO0O0);
    }

    @InterfaceC0711Ka
    public C2194na OooOo(@InterfaceC1485da String str) {
        NotificationChannel notificationChannelOooOo0O;
        if (Build.VERSION.SDK_INT < 26 || (notificationChannelOooOo0O = OooOo0O(str)) == null) {
            return null;
        }
        return new C2194na(notificationChannelOooOo0O);
    }

    public int OooOo0() {
        return Build.VERSION.SDK_INT >= 24 ? OooO0O0.OooO0O0(this.OooO0O0) : OooOo0O;
    }

    @InterfaceC0711Ka
    public NotificationChannel OooOo0O(@InterfaceC1485da String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0OO.OooO(this.OooO0O0, str);
        }
        return null;
    }

    @InterfaceC0711Ka
    public NotificationChannel OooOo0o(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
        return Build.VERSION.SDK_INT >= 30 ? C0540OooO0o0.OooO00o(this.OooO0O0, str, str2) : OooOo0O(str);
    }

    @InterfaceC0711Ka
    public NotificationChannelGroup OooOoO(@InterfaceC1485da String str) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return C0539OooO0Oo.OooO00o(this.OooO0O0, str);
        }
        if (i >= 26) {
            Iterator<NotificationChannelGroup> it = OooOoo0().iterator();
            while (it.hasNext()) {
                NotificationChannelGroup notificationChannelGroupOooO00o = C0512Da.OooO00o(it.next());
                if (OooO0OO.OooO0oo(notificationChannelGroupOooO00o).equals(str)) {
                    return notificationChannelGroupOooO00o;
                }
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public C2194na OooOoO0(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
        NotificationChannel notificationChannelOooOo0o;
        if (Build.VERSION.SDK_INT < 26 || (notificationChannelOooOo0o = OooOo0o(str, str2)) == null) {
            return null;
        }
        return new C2194na(notificationChannelOooOo0o);
    }

    @InterfaceC0711Ka
    public C4966pa OooOoOO(@InterfaceC1485da String str) {
        NotificationChannelGroup notificationChannelGroupOooOoO;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            NotificationChannelGroup notificationChannelGroupOooOoO2 = OooOoO(str);
            if (notificationChannelGroupOooOoO2 != null) {
                return new C4966pa(notificationChannelGroupOooOoO2);
            }
            return null;
        }
        if (i < 26 || (notificationChannelGroupOooOoO = OooOoO(str)) == null) {
            return null;
        }
        return new C4966pa(notificationChannelGroupOooOoO, OooOooO());
    }

    @InterfaceC1485da
    public List<C4966pa> OooOoo() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            List<NotificationChannelGroup> listOooOoo0 = OooOoo0();
            if (!listOooOoo0.isEmpty()) {
                List<NotificationChannel> listEmptyList = i >= 28 ? Collections.emptyList() : OooOooO();
                ArrayList arrayList = new ArrayList(listOooOoo0.size());
                Iterator<NotificationChannelGroup> it = listOooOoo0.iterator();
                while (it.hasNext()) {
                    NotificationChannelGroup notificationChannelGroupOooO00o = C0512Da.OooO00o(it.next());
                    arrayList.add(Build.VERSION.SDK_INT >= 28 ? new C4966pa(notificationChannelGroupOooO00o) : new C4966pa(notificationChannelGroupOooO00o, listEmptyList));
                }
                return arrayList;
            }
        }
        return Collections.emptyList();
    }

    @InterfaceC1485da
    public List<NotificationChannelGroup> OooOoo0() {
        return Build.VERSION.SDK_INT >= 26 ? OooO0OO.OooOO0(this.OooO0O0) : Collections.emptyList();
    }

    @InterfaceC1485da
    public List<NotificationChannel> OooOooO() {
        return Build.VERSION.SDK_INT >= 26 ? OooO0OO.OooOO0O(this.OooO0O0) : Collections.emptyList();
    }

    @InterfaceC1485da
    public List<C2194na> OooOooo() {
        if (Build.VERSION.SDK_INT >= 26) {
            List<NotificationChannel> listOooOooO = OooOooO();
            if (!listOooOooO.isEmpty()) {
                ArrayList arrayList = new ArrayList(listOooOooO.size());
                Iterator<NotificationChannel> it = listOooOooO.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C2194na(C4014oa.OooO00o(it.next())));
                }
                return arrayList;
            }
        }
        return Collections.emptyList();
    }

    public final void Oooo0(OooOOO0 oooOOO0) {
        synchronized (OooOOOO) {
            try {
                if (OooOOOo == null) {
                    OooOOOo = new ServiceConnectionC0543OooOO0o(this.OooO00o.getApplicationContext());
                }
                OooOOOo.OooO0oo(oooOOO0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    public void Oooo000(int i, @InterfaceC1485da Notification notification) {
        Oooo00O(null, i, notification);
    }

    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    public void Oooo00O(@InterfaceC0711Ka String str, int i, @InterfaceC1485da Notification notification) {
        if (!Oooo0O0(notification)) {
            this.OooO0O0.notify(str, i, notification);
        } else {
            Oooo0(new OooOO0(this.OooO00o.getPackageName(), i, str, notification));
            this.OooO0O0.cancel(str, i);
        }
    }

    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    public void Oooo00o(@InterfaceC1485da List<OooO> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            OooO oooO = list.get(i);
            Oooo00O(oooO.OooO00o, oooO.OooO0O0, oooO.OooO0OO);
        }
    }

    public C0538Ea(Context context) {
        this.OooO00o = context;
        this.OooO0O0 = (NotificationManager) context.getSystemService("notification");
    }
}
