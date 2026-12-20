package com.ninja.engine;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.ninja.engine.Pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0958Pl {

    /* JADX INFO: renamed from: com.ninja.engine.Pl$OooO00o */
    public static class OooO00o implements ThreadFactory {
        public String OooO00o;
        public int OooO0O0;

        /* JADX INFO: renamed from: com.ninja.engine.Pl$OooO00o$OooO00o, reason: collision with other inner class name */
        public static class C0074OooO00o extends Thread {
            public final int OooOOoo;

            public C0074OooO00o(Runnable runnable, String str, int i) {
                super(runnable, str);
                this.OooOOoo = i;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.OooOOoo);
                super.run();
            }
        }

        public OooO00o(@InterfaceC1485da String str, int i) {
            this.OooO00o = str;
            this.OooO0O0 = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0074OooO00o(runnable, this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Pl$OooO0O0 */
    public static class OooO0O0 implements Executor {
        public final Handler OooOOoo;

        public OooO0O0(@InterfaceC1485da Handler handler) {
            this.OooOOoo = (Handler) C1827ih.OooOO0o(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@InterfaceC1485da Runnable runnable) {
            if (this.OooOOoo.post((Runnable) C1827ih.OooOO0o(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.OooOOoo + " is shutting down");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Pl$OooO0OO */
    public static class OooO0OO<T> implements Runnable {

        @InterfaceC1485da
        public Callable<T> OooOOoo;

        @InterfaceC1485da
        public Handler OooOo0;

        @InterfaceC1485da
        public InterfaceC3798oOo00oO0<T> OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.Pl$OooO0OO$OooO00o */
        public class OooO00o implements Runnable {
            public final /* synthetic */ InterfaceC3798oOo00oO0 OooOOoo;
            public final /* synthetic */ Object OooOo00;

            public OooO00o(InterfaceC3798oOo00oO0 interfaceC3798oOo00oO0, Object obj) {
                this.OooOOoo = interfaceC3798oOo00oO0;
                this.OooOo00 = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.OooOOoo.accept(this.OooOo00);
            }
        }

        public OooO0OO(@InterfaceC1485da Handler handler, @InterfaceC1485da Callable<T> callable, @InterfaceC1485da InterfaceC3798oOo00oO0<T> interfaceC3798oOo00oO0) {
            this.OooOOoo = callable;
            this.OooOo00 = interfaceC3798oOo00oO0;
            this.OooOo0 = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.OooOOoo.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.OooOo0.post(new OooO00o(this.OooOo00, tCall));
        }
    }

    public static ThreadPoolExecutor OooO00o(@InterfaceC1485da String str, int i, @InterfaceC4663ooOoOooO(from = 0) int i2) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i2, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new OooO00o(str, i));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static Executor OooO0O0(@InterfaceC1485da Handler handler) {
        return new OooO0O0(handler);
    }

    public static <T> void OooO0OO(@InterfaceC1485da Executor executor, @InterfaceC1485da Callable<T> callable, @InterfaceC1485da InterfaceC3798oOo00oO0<T> interfaceC3798oOo00oO0) {
        executor.execute(new OooO0OO(C2883o0o000oo.OooO00o(), callable, interfaceC3798oOo00oO0));
    }

    public static <T> T OooO0Oo(@InterfaceC1485da ExecutorService executorService, @InterfaceC1485da Callable<T> callable, @InterfaceC4663ooOoOooO(from = 0) int i) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw e;
        } catch (ExecutionException e2) {
            throw new RuntimeException(e2);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
