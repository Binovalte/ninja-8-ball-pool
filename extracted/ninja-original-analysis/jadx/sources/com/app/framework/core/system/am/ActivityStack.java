package com.app.framework.core.system.am;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.appcompat.widget.OooO0O0;
import com.app.framework.BlackBoxCore;
import com.app.framework.core.system.BProcessManagerService;
import com.app.framework.core.system.ProcessRecord;
import com.app.framework.core.system.pm.BPackageManagerService;
import com.app.framework.core.system.pm.PackageManagerCompat;
import com.app.framework.proxy.ProxyActivity;
import com.app.framework.proxy.ProxyManifest;
import com.app.framework.proxy.record.ProxyActivityRecord;
import com.app.framework.utils.ComponentUtils;
import com.ninja.engine.AbstractC3690oOOo0o;
import com.ninja.engine.AbstractC4542ooOOO0oO;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C5174sd;
import com.ninja.engine.InterfaceC5354vQ;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class ActivityStack {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int LAUNCH_TIME_OUT = 0;
    public static final String TAG = "ActivityStack";
    private final Map<Integer, TaskRecord> mTasks = new LinkedHashMap();
    private final Set<ActivityRecord> mLaunchingActivities = new HashSet();
    private final Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.app.framework.core.system.am.ActivityStack.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ActivityRecord activityRecord;
            if (message.what == 0 && (activityRecord = (ActivityRecord) message.obj) != null) {
                ActivityStack.this.mLaunchingActivities.remove(activityRecord);
            }
        }
    };
    private final ActivityManager mAms = (ActivityManager) BlackBoxCore.getContext().getSystemService(OooO0O0.OooOOo);

    private void deliverNewIntentLocked(ActivityRecord activityRecord, Intent intent) {
        try {
            activityRecord.processRecord.bActivityThread.handleNewIntent(activityRecord.token, intent);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private ActivityRecord findActivityRecordByComponentName(int i, ComponentName componentName) {
        ActivityRecord activityRecord = null;
        for (TaskRecord taskRecord : this.mTasks.values()) {
            if (i == taskRecord.userId) {
                for (ActivityRecord activityRecord2 : taskRecord.activities) {
                    if (activityRecord2.component.equals(componentName)) {
                        activityRecord = activityRecord2;
                        break;
                    }
                }
            }
        }
        return activityRecord;
    }

    private ActivityRecord findActivityRecordByToken(int i, IBinder iBinder) {
        ActivityRecord activityRecord = null;
        if (iBinder != null) {
            for (TaskRecord taskRecord : this.mTasks.values()) {
                if (i == taskRecord.userId) {
                    for (ActivityRecord activityRecord2 : taskRecord.activities) {
                        if (activityRecord2.token == iBinder) {
                            activityRecord = activityRecord2;
                            break;
                        }
                    }
                }
            }
        }
        return activityRecord;
    }

    private TaskRecord findTaskRecordByTaskAffinityLocked(int i, String str) {
        synchronized (this.mTasks) {
            try {
                for (TaskRecord taskRecord : this.mTasks.values()) {
                    if (i == taskRecord.userId && taskRecord.taskAffinity.equals(str)) {
                        return taskRecord;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private TaskRecord findTaskRecordByTokenLocked(int i, IBinder iBinder) {
        synchronized (this.mTasks) {
            try {
                for (TaskRecord taskRecord : this.mTasks.values()) {
                    if (i == taskRecord.userId) {
                        Iterator<ActivityRecord> it = taskRecord.activities.iterator();
                        while (it.hasNext()) {
                            if (it.next().token == iBinder) {
                                return taskRecord;
                            }
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void finishAllActivity(int i) {
        Iterator<TaskRecord> it = this.mTasks.values().iterator();
        while (it.hasNext()) {
            for (ActivityRecord activityRecord : it.next().activities) {
                if (activityRecord.userId == i && activityRecord.finished) {
                    try {
                        activityRecord.processRecord.bActivityThread.finishActivity(activityRecord.token);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }
    }

    private Intent getStartStubActivityIntentInner(Intent intent, int i, int i2, ProxyActivityRecord proxyActivityRecord, ActivityInfo activityInfo) {
        Intent intent2 = new Intent();
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            Resources resources = PackageManagerCompat.getResources(BlackBoxCore.getContext(), activityInfo.applicationInfo);
            int i3 = activityInfo.theme;
            if (i3 == 0) {
                i3 = activityInfo.applicationInfo.theme;
            }
            typedArrayObtainStyledAttributes = resources.newTheme().obtainStyledAttributes(i3, AbstractC4542ooOOO0oO.OooO00o().Window());
            intent2.setComponent(typedArrayObtainStyledAttributes.getBoolean(AbstractC4542ooOOO0oO.OooO00o().Window_windowIsTranslucent().intValue(), false) ? new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.TransparentProxyActivity(i)) : new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.getProxyActivity(i)));
            activityInfo.toString();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                intent2.setComponent(new ComponentName(BlackBoxCore.getHostPkg(), ProxyManifest.getProxyActivity(i)));
                if (typedArrayObtainStyledAttributes != null) {
                }
                ProxyActivityRecord.saveStub(intent2, intent, proxyActivityRecord.mActivityInfo, proxyActivityRecord.mActivityRecord, proxyActivityRecord.mUserId);
                return intent2;
            } catch (Throwable th2) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th2;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        ProxyActivityRecord.saveStub(intent2, intent, proxyActivityRecord.mActivityInfo, proxyActivityRecord.mActivityRecord, proxyActivityRecord.mUserId);
        return intent2;
    }

    private ActivityRecord getTopActivityRecord() {
        synchronized (this.mTasks) {
            synchronizeTasks();
        }
        LinkedList linkedList = new LinkedList(this.mTasks.values());
        if (linkedList.isEmpty()) {
            return null;
        }
        return ((TaskRecord) linkedList.get(linkedList.size() - 1)).getTopActivityRecord();
    }

    private int realStartActivityLocked(IInterface iInterface, Intent intent, String str, IBinder iBinder, String str2, int i, int i2, Bundle bundle) {
        try {
            ((InterfaceC5354vQ) C2762o0OOoOO.create(InterfaceC5354vQ.class, AbstractC3690oOOo0o.OooO00o().getDefault(), false)).startActivity(iInterface, BlackBoxCore.getHostPkg(), intent, str, iBinder, str2, i, i2 & (-15), null, bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return 0;
    }

    private int startActivityInNewTaskLocked(int i, Intent intent, ActivityInfo activityInfo, IBinder iBinder, int i2) {
        Intent intentStartActivityProcess = startActivityProcess(i, intent, activityInfo, newActivityRecord(intent, activityInfo, iBinder, i));
        intentStartActivityProcess.addFlags(134217728);
        intentStartActivityProcess.addFlags(524288);
        intentStartActivityProcess.addFlags(268435456);
        intentStartActivityProcess.addFlags(i2);
        BlackBoxCore.getContext().startActivity(intentStartActivityProcess);
        return 0;
    }

    private int startActivityInSourceTask(Intent intent, String str, IBinder iBinder, String str2, int i, int i2, Bundle bundle, int i3, ActivityRecord activityRecord, ActivityInfo activityInfo, int i4) {
        Intent intentStartActivityProcess = startActivityProcess(i3, intent, activityInfo, newActivityRecord(intent, activityInfo, iBinder, i3));
        intentStartActivityProcess.setAction(UUID.randomUUID().toString());
        intentStartActivityProcess.addFlags(i4);
        if (iBinder == null) {
            intentStartActivityProcess.addFlags(268435456);
        }
        return realStartActivityLocked(activityRecord.processRecord.appThread, intentStartActivityProcess, str, iBinder, str2, i, i2, bundle);
    }

    private Intent startActivityProcess(int i, Intent intent, ActivityInfo activityInfo, ActivityRecord activityRecord) {
        ProxyActivityRecord proxyActivityRecord = new ProxyActivityRecord(i, activityInfo, intent, activityRecord);
        ProcessRecord processRecordStartProcessLocked = BProcessManagerService.get().startProcessLocked(activityInfo.packageName, activityInfo.processName, i, -1, Binder.getCallingPid());
        if (processRecordStartProcessLocked != null) {
            return getStartStubActivityIntentInner(intent, processRecordStartProcessLocked.bpid, i, proxyActivityRecord, activityInfo);
        }
        throw new RuntimeException("Unable to create process, name:" + activityInfo.name);
    }

    private void synchronizeTasks() {
        List<ActivityManager.RecentTaskInfo> recentTasks = this.mAms.getRecentTasks(100, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int size = recentTasks.size() - 1; size >= 0; size--) {
            ActivityManager.RecentTaskInfo recentTaskInfo = recentTasks.get(size);
            TaskRecord taskRecord = this.mTasks.get(Integer.valueOf(recentTaskInfo.id));
            if (taskRecord != null) {
                linkedHashMap.put(Integer.valueOf(recentTaskInfo.id), taskRecord);
            }
        }
        this.mTasks.clear();
        this.mTasks.putAll(linkedHashMap);
    }

    public boolean containsFlag(Intent intent, int i) {
        return (intent.getFlags() & i) != 0;
    }

    public ComponentName getCallingActivity(IBinder iBinder, int i) {
        ActivityRecord activityRecordFindActivityRecordByToken;
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken2 = findActivityRecordByToken(i, iBinder);
                return (activityRecordFindActivityRecordByToken2 == null || (activityRecordFindActivityRecordByToken = findActivityRecordByToken(i, activityRecordFindActivityRecordByToken2.resultTo)) == null) ? new ComponentName(BlackBoxCore.getHostPkg(), ProxyActivity.P0.class.getName()) : activityRecordFindActivityRecordByToken.component;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getCallingPackage(IBinder iBinder, int i) {
        ActivityRecord activityRecordFindActivityRecordByToken;
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken2 = findActivityRecordByToken(i, iBinder);
                return (activityRecordFindActivityRecordByToken2 == null || (activityRecordFindActivityRecordByToken = findActivityRecordByToken(i, activityRecordFindActivityRecordByToken2.resultTo)) == null) ? BlackBoxCore.getHostPkg() : activityRecordFindActivityRecordByToken.info.packageName;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ActivityRecord newActivityRecord(Intent intent, ActivityInfo activityInfo, IBinder iBinder, int i) {
        ActivityRecord activityRecordCreate = ActivityRecord.create(intent, activityInfo, iBinder, i);
        synchronized (this.mLaunchingActivities) {
            this.mLaunchingActivities.add(activityRecordCreate);
            this.mHandler.sendMessageDelayed(Message.obtain(this.mHandler, 0, activityRecordCreate), 2000L);
        }
        return activityRecordCreate;
    }

    public void onActivityCreated(ProcessRecord processRecord, int i, IBinder iBinder, ActivityRecord activityRecord) {
        synchronized (this.mLaunchingActivities) {
            this.mLaunchingActivities.remove(activityRecord);
            this.mHandler.removeMessages(0, activityRecord);
        }
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                TaskRecord taskRecord = this.mTasks.get(Integer.valueOf(i));
                if (taskRecord == null) {
                    taskRecord = new TaskRecord(i, activityRecord.userId, ComponentUtils.getTaskAffinity(activityRecord.info));
                    taskRecord.rootIntent = activityRecord.intent;
                    this.mTasks.put(Integer.valueOf(i), taskRecord);
                }
                activityRecord.token = iBinder;
                activityRecord.processRecord = processRecord;
                activityRecord.task = taskRecord;
                taskRecord.addTopActivity(activityRecord);
                activityRecord.component.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onActivityDestroyed(int i, IBinder iBinder) {
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken = findActivityRecordByToken(i, iBinder);
                if (activityRecordFindActivityRecordByToken == null) {
                    return;
                }
                activityRecordFindActivityRecordByToken.finished = true;
                activityRecordFindActivityRecordByToken.component.toString();
                activityRecordFindActivityRecordByToken.task.removeActivity(activityRecordFindActivityRecordByToken);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onActivityResumed(int i, IBinder iBinder) {
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken = findActivityRecordByToken(i, iBinder);
                if (activityRecordFindActivityRecordByToken == null) {
                    return;
                }
                activityRecordFindActivityRecordByToken.component.toString();
                activityRecordFindActivityRecordByToken.task.removeActivity(activityRecordFindActivityRecordByToken);
                activityRecordFindActivityRecordByToken.task.addTopActivity(activityRecordFindActivityRecordByToken);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onFinishActivity(int i, IBinder iBinder) {
        synchronized (this.mTasks) {
            try {
                synchronizeTasks();
                ActivityRecord activityRecordFindActivityRecordByToken = findActivityRecordByToken(i, iBinder);
                if (activityRecordFindActivityRecordByToken == null) {
                    return;
                }
                activityRecordFindActivityRecordByToken.finished = true;
                activityRecordFindActivityRecordByToken.component.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int startActivitiesLocked(int i, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
        if (intentArr == null) {
            throw new NullPointerException("intents is null");
        }
        if (strArr == null) {
            throw new NullPointerException("resolvedTypes is null");
        }
        if (intentArr.length != strArr.length) {
            throw new IllegalArgumentException("intents are length different than resolvedTypes");
        }
        for (int i2 = 0; i2 < intentArr.length; i2++) {
            startActivityLocked(i, intentArr[i2], strArr[i2], iBinder, null, -1, 0, bundle);
        }
        return 0;
    }

    public int startActivityLocked(int i, Intent intent, String str, IBinder iBinder, String str2, int i2, int i3, Bundle bundle) {
        ActivityInfo activityInfo;
        TaskRecord taskRecordFindTaskRecordByTaskAffinityLocked;
        TaskRecord taskRecord;
        ActivityRecord activityRecord;
        boolean z;
        ActivityRecord topActivityRecord;
        ActivityRecord activityRecord2;
        synchronized (this.mTasks) {
            synchronizeTasks();
        }
        ResolveInfo resolveInfoResolveActivity = BPackageManagerService.get().resolveActivity(intent, 1, str, i);
        if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
            return 0;
        }
        Objects.toString(activityInfo);
        ActivityInfo activityInfo2 = resolveInfoResolveActivity.activityInfo;
        IBinder iBinder2 = iBinder;
        ActivityRecord activityRecordFindActivityRecordByToken = findActivityRecordByToken(i, iBinder2);
        if (activityRecordFindActivityRecordByToken == null) {
            iBinder2 = null;
        }
        TaskRecord taskRecord2 = activityRecordFindActivityRecordByToken != null ? activityRecordFindActivityRecordByToken.task : null;
        String taskAffinity = ComponentUtils.getTaskAffinity(activityInfo2);
        boolean z2 = containsFlag(intent, C5174sd.OooO0O0) || activityInfo2.launchMode == 1;
        boolean zContainsFlag = containsFlag(intent, 268435456);
        boolean zContainsFlag2 = containsFlag(intent, 67108864);
        boolean zContainsFlag3 = containsFlag(intent, 32768);
        int i4 = activityInfo2.launchMode;
        if (i4 == 0 || i4 == 1 || i4 == 2) {
            taskRecordFindTaskRecordByTaskAffinityLocked = findTaskRecordByTaskAffinityLocked(i, taskAffinity);
            if (taskRecordFindTaskRecordByTaskAffinityLocked == null && !zContainsFlag) {
                taskRecordFindTaskRecordByTaskAffinityLocked = taskRecord2;
            }
        } else {
            taskRecordFindTaskRecordByTaskAffinityLocked = i4 != 3 ? null : findTaskRecordByTaskAffinityLocked(i, taskAffinity);
        }
        if (taskRecordFindTaskRecordByTaskAffinityLocked == null || taskRecordFindTaskRecordByTaskAffinityLocked.needNewTask()) {
            return startActivityInNewTaskLocked(i, intent, activityInfo2, iBinder2, 0);
        }
        this.mAms.moveTaskToFront(taskRecordFindTaskRecordByTaskAffinityLocked.id, 0);
        if (!zContainsFlag2 && !z2 && !zContainsFlag3 && ComponentUtils.intentFilterEquals(taskRecordFindTaskRecordByTaskAffinityLocked.rootIntent, intent) && taskRecordFindTaskRecordByTaskAffinityLocked.rootIntent.getFlags() == intent.getFlags()) {
            return 0;
        }
        ActivityRecord topActivityRecord2 = taskRecordFindTaskRecordByTaskAffinityLocked.getTopActivityRecord();
        ActivityRecord activityRecordFindActivityRecordByComponentName = findActivityRecordByComponentName(i, ComponentUtils.toComponentName(activityInfo2));
        if (!zContainsFlag2 || activityRecordFindActivityRecordByComponentName == null) {
            taskRecord = taskRecord2;
            activityRecord = null;
        } else {
            synchronized (activityRecordFindActivityRecordByComponentName.task.activities) {
                try {
                    int size = activityRecordFindActivityRecordByComponentName.task.activities.size() - 1;
                    while (true) {
                        if (size < 0) {
                            taskRecord = taskRecord2;
                        } else {
                            ActivityRecord activityRecord3 = activityRecordFindActivityRecordByComponentName.task.activities.get(size);
                            if (activityRecord3 != activityRecordFindActivityRecordByComponentName) {
                                activityRecord3.finished = true;
                                activityRecord3.component.toString();
                                size--;
                                taskRecord2 = taskRecord2;
                            } else {
                                taskRecord = taskRecord2;
                                if (z2) {
                                    activityRecord2 = activityRecordFindActivityRecordByComponentName;
                                    break;
                                }
                                activityRecordFindActivityRecordByComponentName.finished = true;
                            }
                        }
                        activityRecord2 = null;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            activityRecord = activityRecord2;
        }
        if (!z2 || zContainsFlag2) {
            z = false;
        } else if (ComponentUtils.intentFilterEquals(topActivityRecord2.intent, intent)) {
            activityRecord = topActivityRecord2;
            z = false;
        } else {
            synchronized (this.mLaunchingActivities) {
                try {
                    z = false;
                    for (ActivityRecord activityRecord4 : this.mLaunchingActivities) {
                        if (!activityRecord4.finished && activityRecord4.component.equals(intent.getComponent())) {
                            z = true;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (activityInfo2.launchMode == 2 && !zContainsFlag2) {
            if (ComponentUtils.intentFilterEquals(topActivityRecord2.intent, intent)) {
                activityRecord = topActivityRecord2;
            } else {
                ActivityRecord activityRecordFindActivityRecordByComponentName2 = findActivityRecordByComponentName(i, ComponentUtils.toComponentName(activityInfo2));
                if (activityRecordFindActivityRecordByComponentName2 != null) {
                    synchronized (taskRecordFindTaskRecordByTaskAffinityLocked.activities) {
                        try {
                            boolean z3 = true;
                            int size2 = taskRecordFindTaskRecordByTaskAffinityLocked.activities.size() - 1;
                            while (size2 >= 0) {
                                ActivityRecord activityRecord5 = taskRecordFindTaskRecordByTaskAffinityLocked.activities.get(size2);
                                if (activityRecord5 == activityRecordFindActivityRecordByComponentName2) {
                                    break;
                                }
                                activityRecord5.finished = z3;
                                size2--;
                                z3 = true;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    activityRecord = activityRecordFindActivityRecordByComponentName2;
                }
            }
        }
        if (activityInfo2.launchMode == 3) {
            activityRecord = topActivityRecord2;
        }
        if (zContainsFlag3 && zContainsFlag) {
            Iterator<ActivityRecord> it = taskRecordFindTaskRecordByTaskAffinityLocked.activities.iterator();
            while (it.hasNext()) {
                it.next().finished = true;
            }
            finishAllActivity(i);
        }
        if (activityRecord != null) {
            deliverNewIntentLocked(activityRecord, intent);
            return 0;
        }
        if (z) {
            return 0;
        }
        if (iBinder2 != null ? !(taskRecord == null || (topActivityRecord = taskRecord.getTopActivityRecord()) == null) : (topActivityRecord = taskRecordFindTaskRecordByTaskAffinityLocked.getTopActivityRecord()) != null) {
            iBinder2 = topActivityRecord.token;
        }
        return startActivityInSourceTask(intent, str, iBinder2, str2, i2, i3, bundle, i, topActivityRecord2, activityInfo2, 0);
    }
}
