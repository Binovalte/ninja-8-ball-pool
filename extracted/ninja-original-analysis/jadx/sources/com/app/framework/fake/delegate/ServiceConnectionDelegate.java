package com.app.framework.fake.delegate;

import android.app.IServiceConnection;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.app.framework.app.BActivityThread;
import com.app.framework.core.GmsCore;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.RC;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionDelegate extends IServiceConnection.Stub {
    private static final Map<IBinder, ServiceConnectionDelegate> sServiceConnectDelegate = new HashMap();
    private final ComponentName mComponentName;
    private final IServiceConnection mConn;
    private final String mTargetPackage;

    private ServiceConnectionDelegate(IServiceConnection iServiceConnection, ComponentName componentName, String str) {
        this.mConn = iServiceConnection;
        this.mComponentName = componentName;
        this.mTargetPackage = str;
    }

    public static IServiceConnection createProxy(IServiceConnection iServiceConnection, Intent intent) {
        final IBinder iBinderAsBinder = iServiceConnection.asBinder();
        ServiceConnectionDelegate serviceConnectionDelegate = sServiceConnectDelegate.get(iBinderAsBinder);
        if (serviceConnectionDelegate != null) {
            return serviceConnectionDelegate;
        }
        try {
            iBinderAsBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.app.framework.fake.delegate.ServiceConnectionDelegate.1
                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    ServiceConnectionDelegate.sServiceConnectDelegate.remove(iBinderAsBinder);
                    iBinderAsBinder.unlinkToDeath(this, 0);
                }
            }, 0);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        ServiceConnectionDelegate serviceConnectionDelegate2 = new ServiceConnectionDelegate(iServiceConnection, intent.getComponent(), intent.getPackage());
        sServiceConnectDelegate.put(iBinderAsBinder, serviceConnectionDelegate2);
        return serviceConnectionDelegate2;
    }

    public static ServiceConnectionDelegate getDelegate(IBinder iBinder) {
        return sServiceConnectDelegate.get(iBinder);
    }

    private IBinder wrapGmsBrokerIfNeeded(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            ComponentName componentName = this.mComponentName;
            if (GmsCore.GMS_PKG.equals(componentName != null ? componentName.getPackageName() : this.mTargetPackage)) {
                if (!"com.google.android.gms.common.internal.IGmsServiceBroker".equals(iBinder.getInterfaceDescriptor())) {
                    Objects.toString(this.mComponentName);
                    return iBinder;
                }
                String appPackageName = BActivityThread.getAppPackageName();
                if (appPackageName != null) {
                    Objects.toString(this.mComponentName);
                    return new GmsBrokerBinderProxy(iBinder, appPackageName);
                }
            }
        } catch (Exception unused) {
        }
        return iBinder;
    }

    @Override // android.app.IServiceConnection
    public void connected(ComponentName componentName, IBinder iBinder) {
        connected(componentName, iBinder, false);
    }

    @Override // android.app.IServiceConnection.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (Build.VERSION.SDK_INT < 36 || i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel.enforceInterface(IServiceConnection.Stub.DESCRIPTOR);
        ComponentName componentName = parcel.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcel) : null;
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.readStrongBinder();
        connected(componentName, strongBinder, parcel.readInt() != 0);
        return true;
    }

    public void connected(ComponentName componentName, IBinder iBinder, boolean z) {
        if (iBinder != null) {
            try {
                iBinder.getInterfaceDescriptor();
            } catch (Exception unused) {
            }
        }
        Objects.toString(componentName);
        Objects.toString(this.mComponentName);
        IBinder iBinderWrapGmsBrokerIfNeeded = wrapGmsBrokerIfNeeded(iBinder);
        if (componentName == null) {
            componentName = this.mComponentName;
        }
        if (BuildCompat.isOreo()) {
            ((RC) C2762o0OOoOO.create(RC.class, this.mConn, false)).connected(componentName, iBinderWrapGmsBrokerIfNeeded, z);
        } else {
            this.mConn.connected(componentName, iBinderWrapGmsBrokerIfNeeded);
        }
    }
}
