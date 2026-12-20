package com.ninja.engine;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.oOO00ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C3488oOO00ooO extends Yx {
    public final Object OooO00o = new Object();
    public final ExecutorService OooO0O0 = Executors.newFixedThreadPool(4, new OooO00o());

    @InterfaceC0711Ka
    public volatile Handler OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.oOO00ooO$OooO00o */
    public class OooO00o implements ThreadFactory {
        public static final String OooO0OO = "arch_disk_io_";
        public final AtomicInteger OooO00o = new AtomicInteger(0);

        public OooO00o() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(OooO0OO + this.OooO00o.getAndIncrement());
            return thread;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO00ooO$OooO0O0 */
    @InterfaceC1300am(28)
    public static class OooO0O0 {
        @InterfaceC1485da
        public static Handler OooO00o(@InterfaceC1485da Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @InterfaceC1485da
    public static Handler OooO0o0(@InterfaceC1485da Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO0O0.OooO00o(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // com.ninja.engine.Yx
    public void OooO00o(@InterfaceC1485da Runnable runnable) {
        this.OooO0O0.execute(runnable);
    }

    @Override // com.ninja.engine.Yx
    public boolean OooO0OO() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // com.ninja.engine.Yx
    public void OooO0Oo(@InterfaceC1485da Runnable runnable) {
        if (this.OooO0OO == null) {
            synchronized (this.OooO00o) {
                try {
                    if (this.OooO0OO == null) {
                        this.OooO0OO = OooO0o0(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.OooO0OO.post(runnable);
    }
}
