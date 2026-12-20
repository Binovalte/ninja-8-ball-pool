package com.app.framework.core.system.notification;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.os.Binder;
import com.app.framework.BlackBoxCore;
import com.app.framework.core.system.BProcessManagerService;
import com.app.framework.core.system.ISystemService;
import com.app.framework.core.system.ProcessRecord;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.C0512Da;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C4014oa;
import com.ninja.engine.InterfaceC4743oooO0Ooo;
import com.ninja.engine.O000Oo;
import com.ninja.engine.TL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BNotificationManagerService extends IBNotificationManagerService.Stub implements ISystemService {
    public static final String CHANNEL_BLACK = "@black-";
    public static final String GROUP_BLACK = "@black-group-";
    private static final BNotificationManagerService sService = new BNotificationManagerService();
    private NotificationChannelManager mNotificationChannelManager;
    private final Map<String, NotificationRecord> mNotificationRecords = new HashMap();
    private final NotificationManager mRealNotificationManager = (NotificationManager) BlackBoxCore.getContext().getSystemService("notification");

    public static BNotificationManagerService get() {
        return sService;
    }

    private String getBlackChannelId(String str, int i) {
        if (str == null || str.contains(CHANNEL_BLACK)) {
            return str;
        }
        return str + CHANNEL_BLACK + i;
    }

    private String getBlackGroupId(String str, int i) {
        if (str == null || str.contains(GROUP_BLACK)) {
            return str;
        }
        return str + GROUP_BLACK + i;
    }

    public static int getNotificationId(int i, int i2, String str) {
        return (str + i + i2).hashCode();
    }

    private NotificationRecord getNotificationRecord(String str, int i) {
        NotificationRecord notificationRecord;
        String str2 = str + "-" + i;
        synchronized (this.mNotificationRecords) {
            try {
                notificationRecord = this.mNotificationRecords.get(str2);
                if (notificationRecord == null) {
                    notificationRecord = new NotificationRecord();
                    this.mNotificationRecords.put(str2, notificationRecord);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return notificationRecord;
    }

    private String getRealChannelId(String str) {
        return (str == null || !str.contains(CHANNEL_BLACK)) ? str : str.split(CHANNEL_BLACK)[0];
    }

    private String getRealGroupId(String str) {
        return (str == null || !str.contains(GROUP_BLACK)) ? str : str.split(GROUP_BLACK)[0];
    }

    @TargetApi(26)
    private void handleNotificationChannel(NotificationChannel notificationChannel, int i) {
        InterfaceC4743oooO0Ooo interfaceC4743oooO0Ooo = (InterfaceC4743oooO0Ooo) C2762o0OOoOO.create(InterfaceC4743oooO0Ooo.class, notificationChannel, false);
        interfaceC4743oooO0Ooo._set_mId(getBlackChannelId(interfaceC4743oooO0Ooo.mId(), i));
        notificationChannel.setGroup(getBlackGroupId(notificationChannel.getGroup(), i));
    }

    private void handleNotificationGroup(NotificationChannelGroup notificationChannelGroup, int i) {
        O000Oo o000Oo = (O000Oo) C2762o0OOoOO.create(O000Oo.class, notificationChannelGroup, false);
        o000Oo._set_mId(getBlackGroupId(o000Oo.mId(), i));
        List<NotificationChannel> listMChannels = o000Oo.mChannels();
        if (listMChannels != null) {
            Iterator<NotificationChannel> it = listMChannels.iterator();
            while (it.hasNext()) {
                createNotificationChannel(C4014oa.OooO00o(it.next()), i);
            }
        }
    }

    private void removeNotificationRecord(String str, int i) {
        String str2 = str + "-" + i;
        synchronized (this.mNotificationRecords) {
            this.mNotificationRecords.remove(str2);
        }
    }

    private void resetNotificationChannel(NotificationChannel notificationChannel) {
        InterfaceC4743oooO0Ooo interfaceC4743oooO0Ooo = (InterfaceC4743oooO0Ooo) C2762o0OOoOO.create(InterfaceC4743oooO0Ooo.class, notificationChannel, false);
        interfaceC4743oooO0Ooo._set_mId(getRealChannelId(interfaceC4743oooO0Ooo.mId()));
    }

    private void resetNotificationGroup(NotificationChannelGroup notificationChannelGroup) {
        O000Oo o000Oo = (O000Oo) C2762o0OOoOO.create(O000Oo.class, notificationChannelGroup, false);
        o000Oo._set_mId(getRealGroupId(o000Oo.mId()));
        List<NotificationChannel> listMChannels = o000Oo.mChannels();
        if (listMChannels != null) {
            Iterator<NotificationChannel> it = listMChannels.iterator();
            while (it.hasNext()) {
                resetNotificationChannel(C4014oa.OooO00o(it.next()));
            }
        }
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    public void cancelNotificationWithTag(int i, String str, int i2) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        int notificationId = getNotificationId(i2, i, processRecordFindProcessByPid.getPackageName());
        this.mRealNotificationManager.cancel(notificationId);
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i2);
        synchronized (notificationRecord.mIds) {
            notificationRecord.mIds.remove(Integer.valueOf(notificationId));
        }
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void createNotificationChannel(NotificationChannel notificationChannel, int i) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        handleNotificationChannel(notificationChannel, i);
        this.mRealNotificationManager.createNotificationChannel(notificationChannel);
        resetNotificationChannel(notificationChannel);
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannels) {
            notificationRecord.mNotificationChannels.put(notificationChannel.getId(), notificationChannel);
        }
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        handleNotificationGroup(notificationChannelGroup, i);
        this.mRealNotificationManager.createNotificationChannelGroup(notificationChannelGroup);
        resetNotificationGroup(notificationChannelGroup);
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            notificationRecord.mNotificationChannelGroups.put(notificationChannelGroup.getId(), notificationChannelGroup);
        }
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void deleteNotificationChannel(String str, int i) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannels) {
            try {
                NotificationChannel notificationChannelOooO00o = C4014oa.OooO00o(notificationRecord.mNotificationChannels.remove(str));
                if (notificationChannelOooO00o != null) {
                    this.mRealNotificationManager.deleteNotificationChannel(getBlackChannelId(notificationChannelOooO00o.getId(), i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void deleteNotificationChannelGroup(String str, int i) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            try {
                NotificationChannelGroup notificationChannelGroupOooO00o = C0512Da.OooO00o(notificationRecord.mNotificationChannelGroups.remove(str));
                if (notificationChannelGroupOooO00o != null) {
                    this.mRealNotificationManager.deleteNotificationChannelGroup(getBlackGroupId(notificationChannelGroupOooO00o.getId(), i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void deletePackageNotification(String str, int i) {
        NotificationRecord notificationRecord = getNotificationRecord(str, i);
        if (BuildCompat.isOreo()) {
            Iterator<NotificationChannelGroup> it = notificationRecord.mNotificationChannelGroups.values().iterator();
            while (it.hasNext()) {
                this.mRealNotificationManager.deleteNotificationChannelGroup(getBlackGroupId(C0512Da.OooO00o(it.next()).getId(), i));
            }
            Iterator<NotificationChannel> it2 = notificationRecord.mNotificationChannels.values().iterator();
            while (it2.hasNext()) {
                this.mRealNotificationManager.deleteNotificationChannel(getBlackChannelId(C4014oa.OooO00o(it2.next()).getId(), i));
            }
        }
        Iterator<Integer> it3 = notificationRecord.mIds.iterator();
        while (it3.hasNext()) {
            this.mRealNotificationManager.cancel(it3.next().intValue());
        }
        removeNotificationRecord(str, i);
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    public void enqueueNotificationWithTag(int i, String str, Notification notification, int i2) {
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return;
        }
        int notificationId = getNotificationId(i2, i, processRecordFindProcessByPid.getPackageName());
        if (BuildCompat.isOreo()) {
            TL tl = (TL) C2762o0OOoOO.create(TL.class, notification, false);
            if (tl._check_mChannelId() != null) {
                tl._set_mChannelId(getBlackChannelId(tl.mChannelId(), i2));
            }
            if (tl._check_mGroupKey() != null) {
                tl._set_mGroupKey(getBlackGroupId(tl.mGroupKey(), i2));
            }
        }
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i2);
        synchronized (notificationRecord.mIds) {
            notificationRecord.mIds.add(Integer.valueOf(notificationId));
        }
        this.mRealNotificationManager.notify(notificationId, notification);
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public NotificationChannel getNotificationChannel(String str, int i) {
        NotificationChannel notificationChannelOooO00o;
        ProcessRecord processRecordFindProcessByPid = BProcessManagerService.get().findProcessByPid(Binder.getCallingPid());
        if (processRecordFindProcessByPid == null) {
            return null;
        }
        NotificationRecord notificationRecord = getNotificationRecord(processRecordFindProcessByPid.getPackageName(), i);
        synchronized (notificationRecord.mNotificationChannels) {
            notificationChannelOooO00o = C4014oa.OooO00o(notificationRecord.mNotificationChannels.get(str));
        }
        return notificationChannelOooO00o;
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    public List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i) {
        ArrayList arrayList;
        NotificationRecord notificationRecord = getNotificationRecord(str, i);
        synchronized (notificationRecord.mNotificationChannelGroups) {
            arrayList = new ArrayList(notificationRecord.mNotificationChannelGroups.values());
        }
        return arrayList;
    }

    @Override // com.app.framework.core.system.notification.IBNotificationManagerService
    public List<NotificationChannel> getNotificationChannels(String str, int i) {
        ArrayList arrayList;
        NotificationRecord notificationRecord = getNotificationRecord(str, i);
        synchronized (notificationRecord.mNotificationChannels) {
            arrayList = new ArrayList(notificationRecord.mNotificationChannels.values());
        }
        return arrayList;
    }

    @Override // com.app.framework.core.system.ISystemService
    public void systemReady() {
        this.mNotificationChannelManager = NotificationChannelManager.get();
    }
}
