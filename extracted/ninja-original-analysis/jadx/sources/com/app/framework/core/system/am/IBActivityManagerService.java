package com.app.framework.core.system.am;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.app.framework.entity.AppConfig;
import com.app.framework.entity.UnbindRecord;
import com.app.framework.entity.am.PendingResultData;
import com.app.framework.entity.am.RunningAppProcessInfo;
import com.app.framework.entity.am.RunningServiceInfo;

/* JADX INFO: loaded from: classes.dex */
public interface IBActivityManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.app.framework.core.system.am.IBActivityManagerService";

    public static class Default implements IBActivityManagerService {
        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public Intent bindService(Intent intent, IBinder iBinder, String str, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void finishBroadcast(PendingResultData pendingResultData) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public ComponentName getCallingActivity(IBinder iBinder, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public String getCallingPackage(IBinder iBinder, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void getIntentSender(IBinder iBinder, String str, int i, int i2) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public String getPackageForIntentSender(IBinder iBinder, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public RunningAppProcessInfo getRunningAppProcesses(String str, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public RunningServiceInfo getRunningServices(String str, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public int getUidForIntentSender(IBinder iBinder, int i) {
            return 0;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public AppConfig initProcess(String str, String str2, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void onActivityCreated(int i, IBinder iBinder, IBinder iBinder2) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void onActivityDestroyed(IBinder iBinder) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void onActivityResumed(IBinder iBinder) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void onFinishActivity(IBinder iBinder) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void onServiceDestroy(Intent intent, int i) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public UnbindRecord onServiceUnbind(Intent intent, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void onStartCommand(Intent intent, int i) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public IBinder peekService(Intent intent, String str, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void restartProcess(String str, String str2, int i) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public Intent sendBroadcast(Intent intent, String str, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public int startActivities(int i, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
            return 0;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void startActivity(Intent intent, int i) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public int startActivityAms(int i, Intent intent, String str, IBinder iBinder, String str2, int i2, int i3, Bundle bundle) {
            return 0;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public ComponentName startService(Intent intent, String str, boolean z, int i) {
            return null;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public int stopService(Intent intent, String str, int i) {
            return 0;
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i) {
        }

        @Override // com.app.framework.core.system.am.IBActivityManagerService
        public void unbindService(IBinder iBinder, int i) {
        }
    }

    public static abstract class Stub extends Binder implements IBActivityManagerService {
        static final int TRANSACTION_acquireContentProviderClient = 14;
        static final int TRANSACTION_bindService = 8;
        static final int TRANSACTION_finishBroadcast = 24;
        static final int TRANSACTION_getCallingActivity = 26;
        static final int TRANSACTION_getCallingPackage = 25;
        static final int TRANSACTION_getIntentSender = 27;
        static final int TRANSACTION_getPackageForIntentSender = 28;
        static final int TRANSACTION_getRunningAppProcesses = 21;
        static final int TRANSACTION_getRunningServices = 22;
        static final int TRANSACTION_getUidForIntentSender = 29;
        static final int TRANSACTION_initProcess = 1;
        static final int TRANSACTION_onActivityCreated = 17;
        static final int TRANSACTION_onActivityDestroyed = 19;
        static final int TRANSACTION_onActivityResumed = 18;
        static final int TRANSACTION_onFinishActivity = 20;
        static final int TRANSACTION_onServiceDestroy = 13;
        static final int TRANSACTION_onServiceUnbind = 12;
        static final int TRANSACTION_onStartCommand = 11;
        static final int TRANSACTION_peekService = 16;
        static final int TRANSACTION_restartProcess = 2;
        static final int TRANSACTION_scheduleBroadcastReceiver = 23;
        static final int TRANSACTION_sendBroadcast = 15;
        static final int TRANSACTION_startActivities = 5;
        static final int TRANSACTION_startActivity = 3;
        static final int TRANSACTION_startActivityAms = 4;
        static final int TRANSACTION_startService = 6;
        static final int TRANSACTION_stopService = 7;
        static final int TRANSACTION_stopServiceToken = 10;
        static final int TRANSACTION_unbindService = 9;

        public static class Proxy implements IBActivityManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, providerInfo, 0);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public Intent bindService(Intent intent, IBinder iBinder, String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Intent) _Parcel.readTypedObject(parcelObtain2, Intent.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void finishBroadcast(PendingResultData pendingResultData) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, pendingResultData, 0);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public ComponentName getCallingActivity(IBinder iBinder, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ComponentName) _Parcel.readTypedObject(parcelObtain2, ComponentName.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public String getCallingPackage(IBinder iBinder, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void getIntentSender(IBinder iBinder, String str, int i, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IBActivityManagerService.DESCRIPTOR;
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public String getPackageForIntentSender(IBinder iBinder, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public RunningAppProcessInfo getRunningAppProcesses(String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (RunningAppProcessInfo) _Parcel.readTypedObject(parcelObtain2, RunningAppProcessInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public RunningServiceInfo getRunningServices(String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (RunningServiceInfo) _Parcel.readTypedObject(parcelObtain2, RunningServiceInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public int getUidForIntentSender(IBinder iBinder, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public AppConfig initProcess(String str, String str2, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (AppConfig) _Parcel.readTypedObject(parcelObtain2, AppConfig.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void onActivityCreated(int i, IBinder iBinder, IBinder iBinder2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeStrongBinder(iBinder2);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void onActivityDestroyed(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void onActivityResumed(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void onFinishActivity(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void onServiceDestroy(Intent intent, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public UnbindRecord onServiceUnbind(Intent intent, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (UnbindRecord) _Parcel.readTypedObject(parcelObtain2, UnbindRecord.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void onStartCommand(Intent intent, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public IBinder peekService(Intent intent, String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void restartProcess(String str, String str2, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    _Parcel.writeTypedObject(parcelObtain, pendingResultData, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public Intent sendBroadcast(Intent intent, String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Intent) _Parcel.readTypedObject(parcelObtain2, Intent.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public int startActivities(int i, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedArray(intentArr, 0);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeStrongBinder(iBinder);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void startActivity(Intent intent, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public int startActivityAms(int i, Intent intent, String str, IBinder iBinder, String str2, int i2, int i3, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public ComponentName startService(Intent intent, String str, boolean z, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ComponentName) _Parcel.readTypedObject(parcelObtain2, ComponentName.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public int stopService(Intent intent, String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, componentName, 0);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.app.framework.core.system.am.IBActivityManagerService
            public void unbindService(IBinder iBinder, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBActivityManagerService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBActivityManagerService.DESCRIPTOR);
        }

        public static IBActivityManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBActivityManagerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBActivityManagerService)) ? new Proxy(iBinder) : (IBActivityManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Parcelable parcelableInitProcess;
            int iStartActivityAms;
            IBinder iBinderAcquireContentProviderClient;
            String callingPackage;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBActivityManagerService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBActivityManagerService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcelableInitProcess = initProcess(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelableInitProcess, 1);
                    return true;
                case 2:
                    restartProcess(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    startActivity((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    iStartActivityAms = startActivityAms(parcel.readInt(), (Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readStrongBinder(), parcel.readString(), parcel.readInt(), parcel.readInt(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 5:
                    iStartActivityAms = startActivities(parcel.readInt(), (Intent[]) parcel.createTypedArray(Intent.CREATOR), parcel.createStringArray(), parcel.readStrongBinder(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 6:
                    parcelableInitProcess = startService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelableInitProcess, 1);
                    return true;
                case 7:
                    iStartActivityAms = stopService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 8:
                    parcelableInitProcess = bindService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readStrongBinder(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelableInitProcess, 1);
                    return true;
                case 9:
                    unbindService(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    stopServiceToken((ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR), parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    onStartCommand((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcelableInitProcess = onServiceUnbind((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelableInitProcess, 1);
                    return true;
                case 13:
                    onServiceDestroy((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    iBinderAcquireContentProviderClient = acquireContentProviderClient((ProviderInfo) _Parcel.readTypedObject(parcel, ProviderInfo.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iBinderAcquireContentProviderClient);
                    return true;
                case 15:
                    parcelableInitProcess = sendBroadcast((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelableInitProcess, 1);
                    return true;
                case 16:
                    iBinderAcquireContentProviderClient = peekService((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iBinderAcquireContentProviderClient);
                    return true;
                case 17:
                    onActivityCreated(parcel.readInt(), parcel.readStrongBinder(), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    onActivityResumed(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    onActivityDestroyed(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 20:
                    onFinishActivity(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcelableInitProcess = getRunningAppProcesses(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelableInitProcess, 1);
                    return true;
                case 22:
                    parcelableInitProcess = getRunningServices(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelableInitProcess, 1);
                    return true;
                case 23:
                    scheduleBroadcastReceiver((Intent) _Parcel.readTypedObject(parcel, Intent.CREATOR), (PendingResultData) _Parcel.readTypedObject(parcel, PendingResultData.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 24:
                    finishBroadcast((PendingResultData) _Parcel.readTypedObject(parcel, PendingResultData.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    callingPackage = getCallingPackage(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(callingPackage);
                    return true;
                case 26:
                    parcelableInitProcess = getCallingActivity(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, parcelableInitProcess, 1);
                    return true;
                case 27:
                    getIntentSender(parcel.readStrongBinder(), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 28:
                    callingPackage = getPackageForIntentSender(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(callingPackage);
                    return true;
                case 29:
                    iStartActivityAms = getUidForIntentSender(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    IBinder acquireContentProviderClient(ProviderInfo providerInfo);

    Intent bindService(Intent intent, IBinder iBinder, String str, int i);

    void finishBroadcast(PendingResultData pendingResultData);

    ComponentName getCallingActivity(IBinder iBinder, int i);

    String getCallingPackage(IBinder iBinder, int i);

    void getIntentSender(IBinder iBinder, String str, int i, int i2);

    String getPackageForIntentSender(IBinder iBinder, int i);

    RunningAppProcessInfo getRunningAppProcesses(String str, int i);

    RunningServiceInfo getRunningServices(String str, int i);

    int getUidForIntentSender(IBinder iBinder, int i);

    AppConfig initProcess(String str, String str2, int i);

    void onActivityCreated(int i, IBinder iBinder, IBinder iBinder2);

    void onActivityDestroyed(IBinder iBinder);

    void onActivityResumed(IBinder iBinder);

    void onFinishActivity(IBinder iBinder);

    void onServiceDestroy(Intent intent, int i);

    UnbindRecord onServiceUnbind(Intent intent, int i);

    void onStartCommand(Intent intent, int i);

    IBinder peekService(Intent intent, String str, int i);

    void restartProcess(String str, String str2, int i);

    void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i);

    Intent sendBroadcast(Intent intent, String str, int i);

    int startActivities(int i, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle);

    void startActivity(Intent intent, int i);

    int startActivityAms(int i, Intent intent, String str, IBinder iBinder, String str2, int i2, int i3, Bundle bundle);

    ComponentName startService(Intent intent, String str, boolean z, int i);

    int stopService(Intent intent, String str, int i);

    void stopServiceToken(ComponentName componentName, IBinder iBinder, int i);

    void unbindService(IBinder iBinder, int i);
}
