package com.ninja.engine;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.oO00o00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3222oO00o00o {
    public static final int OooO00o = 15;

    /* JADX INFO: renamed from: com.ninja.engine.oO00o00o$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static Handler OooO00o(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @InterfaceC1485da
    @Deprecated
    public static Executor OooO0O0(@InterfaceC1485da final Handler handler) {
        Objects.requireNonNull(handler);
        return new Executor() { // from class: com.ninja.engine.oO0OOO00
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public static ThreadPoolExecutor OooO0OO(@InterfaceC1485da final String str) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.ninja.engine.oO00o00O
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C3222oO00o00o.OooO0Oo(str, runnable);
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static /* synthetic */ Thread OooO0Oo(String str, Runnable runnable) {
        Thread thread = new Thread(runnable, str);
        thread.setPriority(10);
        return thread;
    }

    public static Handler OooO0o0() {
        return Build.VERSION.SDK_INT >= 28 ? OooO00o.OooO00o(Looper.getMainLooper()) : new Handler(Looper.getMainLooper());
    }
}
