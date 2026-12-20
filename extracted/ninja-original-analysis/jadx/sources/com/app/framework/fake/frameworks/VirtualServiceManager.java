package com.app.framework.fake.frameworks;

import android.os.IBinder;
import android.os.IInterface;
import com.app.framework.BlackBoxCore;
import com.app.framework.utils.Reflector;
import java.lang.reflect.ParameterizedType;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class VirtualServiceManager<Service extends IInterface> {
    private static final long GLOBAL_FAILURE_RESET_INTERVAL_MS = 30000;
    private static final long MIN_SERVICE_CREATION_INTERVAL_MS = 50;
    private static final long RETRY_TIMEOUT_MS = 2000;
    public static final String TAG = "VirtualServiceManager";
    private static final AtomicInteger globalServiceFailureCount = new AtomicInteger(0);
    private static long lastGlobalFailureReset = 0;
    private Service mService;
    private final AtomicBoolean mServiceCreationFailed = new AtomicBoolean(false);
    private long mLastRetryTime = 0;
    private long mLastServiceCreationTime = 0;

    private Class<Service> getTClass() {
        return (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    private void markServiceCreationFailed() {
        this.mServiceCreationFailed.set(true);
        this.mLastRetryTime = System.currentTimeMillis();
    }

    public void clearServiceCache() {
        this.mService = null;
        getServiceName();
    }

    public Service getService() {
        if (this.mServiceCreationFailed.get()) {
            if (System.currentTimeMillis() - this.mLastRetryTime < 2000) {
                getServiceName();
                return null;
            }
            this.mServiceCreationFailed.set(false);
        }
        Service service = this.mService;
        if (service != null && service.asBinder().pingBinder() && this.mService.asBinder().isBinderAlive()) {
            return this.mService;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastServiceCreationTime < 50) {
            getServiceName();
            return this.mService;
        }
        try {
            IBinder service2 = BlackBoxCore.get().getService(getServiceName());
            if (service2 == null) {
                getServiceName();
                markServiceCreationFailed();
                return null;
            }
            if (!service2.isBinderAlive()) {
                getServiceName();
                markServiceCreationFailed();
                return null;
            }
            Service service3 = (Service) Reflector.on(getTClass().getName().concat("$Stub")).method("asInterface", IBinder.class).call(service2);
            this.mService = service3;
            if (service3 != null) {
                try {
                    if (!service3.asBinder().isBinderAlive()) {
                        getServiceName();
                        this.mService = null;
                        markServiceCreationFailed();
                        return null;
                    }
                    final Service service4 = this.mService;
                    try {
                        service4.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: com.app.framework.fake.frameworks.VirtualServiceManager.1
                            @Override // android.os.IBinder.DeathRecipient
                            public void binderDied() {
                                try {
                                    IInterface iInterface = service4;
                                    if (iInterface != null && iInterface.asBinder() != null) {
                                        service4.asBinder().unlinkToDeath(this, 0);
                                    }
                                } catch (Exception unused) {
                                    VirtualServiceManager.this.getServiceName();
                                }
                                VirtualServiceManager virtualServiceManager = VirtualServiceManager.this;
                                virtualServiceManager.mService = null;
                                virtualServiceManager.getServiceName();
                            }
                        }, 0);
                    } catch (Exception unused) {
                        getServiceName();
                    }
                    getServiceName();
                    this.mServiceCreationFailed.set(false);
                    this.mLastServiceCreationTime = jCurrentTimeMillis;
                } catch (Exception unused2) {
                    getServiceName();
                    this.mService = null;
                    markServiceCreationFailed();
                    return null;
                }
                getServiceName();
                markServiceCreationFailed();
                return null;
            }
            getServiceName();
            markServiceCreationFailed();
            return this.mService;
        } catch (Throwable unused3) {
            getServiceName();
            markServiceCreationFailed();
            return null;
        }
    }

    public abstract String getServiceName();

    public boolean isServiceHealthy() {
        Service service = this.mService;
        if (service == null) {
            return false;
        }
        try {
            return service.asBinder().pingBinder() && this.mService.asBinder().isBinderAlive();
        } catch (Exception unused) {
            getServiceName();
            return false;
        }
    }
}
