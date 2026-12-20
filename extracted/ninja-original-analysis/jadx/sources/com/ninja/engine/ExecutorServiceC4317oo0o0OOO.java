package com.ninja.engine;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorServiceC4317oo0o0OOO implements ExecutorService {
    public static final String OooOo = "source-unlimited";
    public static final String OooOo0 = "disk-cache";
    public static final String OooOo00 = "source";
    public static final int OooOo0O = 1;
    public static final String OooOo0o = "GlideExecutor";
    public static final long OooOoO = TimeUnit.SECONDS.toMillis(10);
    public static final String OooOoO0 = "animation";
    public static final int OooOoOO = 4;
    public static volatile int OooOoo0;
    public final ExecutorService OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0O0 */
    public static final class OooO0O0 {
        public static final long OooO0oo = 0;
        public final boolean OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public String OooO0o;
        public long OooO0oO;

        @InterfaceC1485da
        public ThreadFactory OooO0Oo = new OooO0OO();

        @InterfaceC1485da
        public InterfaceC4319OooO0o0 OooO0o0 = InterfaceC4319OooO0o0.OooO0Oo;

        public OooO0O0(boolean z) {
            this.OooO00o = z;
        }

        public ExecutorServiceC4317oo0o0OOO OooO00o() {
            if (TextUtils.isEmpty(this.OooO0o)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.OooO0o);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.OooO0O0, this.OooO0OO, this.OooO0oO, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC4318OooO0Oo(this.OooO0Oo, this.OooO0o, this.OooO0o0, this.OooO00o));
            if (this.OooO0oO != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new ExecutorServiceC4317oo0o0OOO(threadPoolExecutor);
        }

        public OooO0O0 OooO0O0(String str) {
            this.OooO0o = str;
            return this;
        }

        public OooO0O0 OooO0OO(@InterfaceC4663ooOoOooO(from = 1) int i) {
            this.OooO0O0 = i;
            this.OooO0OO = i;
            return this;
        }

        @Deprecated
        public OooO0O0 OooO0Oo(@InterfaceC1485da ThreadFactory threadFactory) {
            this.OooO0Oo = threadFactory;
            return this;
        }

        public OooO0O0 OooO0o(@InterfaceC1485da InterfaceC4319OooO0o0 interfaceC4319OooO0o0) {
            this.OooO0o0 = interfaceC4319OooO0o0;
            return this;
        }

        public OooO0O0 OooO0o0(long j) {
            this.OooO0oO = j;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0OO */
    public static final class OooO0OO implements ThreadFactory {
        public static final int OooO00o = 9;

        /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0OO$OooO00o */
        public class OooO00o extends Thread {
            public OooO00o(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        public OooO0OO() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@InterfaceC1485da Runnable runnable) {
            return new OooO00o(runnable);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0Oo, reason: case insensitive filesystem */
    public static final class ThreadFactoryC4318OooO0Oo implements ThreadFactory {
        public final ThreadFactory OooO00o;
        public final String OooO0O0;
        public final InterfaceC4319OooO0o0 OooO0OO;
        public final boolean OooO0Oo;
        public final AtomicInteger OooO0o0 = new AtomicInteger();

        /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0Oo$OooO00o */
        public class OooO00o implements Runnable {
            public final /* synthetic */ Runnable OooOOoo;

            public OooO00o(Runnable runnable) {
                this.OooOOoo = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ThreadFactoryC4318OooO0Oo.this.OooO0Oo) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.OooOOoo.run();
                } catch (Throwable th) {
                    ThreadFactoryC4318OooO0Oo.this.OooO0OO.OooO00o(th);
                }
            }
        }

        public ThreadFactoryC4318OooO0Oo(ThreadFactory threadFactory, String str, InterfaceC4319OooO0o0 interfaceC4319OooO0o0, boolean z) {
            this.OooO00o = threadFactory;
            this.OooO0O0 = str;
            this.OooO0OO = interfaceC4319OooO0o0;
            this.OooO0Oo = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@InterfaceC1485da Runnable runnable) {
            Thread threadNewThread = this.OooO00o.newThread(new OooO00o(runnable));
            threadNewThread.setName("glide-" + this.OooO0O0 + "-thread-" + this.OooO0o0.getAndIncrement());
            return threadNewThread;
        }
    }

    @PH
    public ExecutorServiceC4317oo0o0OOO(ExecutorService executorService) {
        this.OooOOoo = executorService;
    }

    @Deprecated
    public static ExecutorServiceC4317oo0o0OOO OooO(int i, String str, InterfaceC4319OooO0o0 interfaceC4319OooO0o0) {
        return OooO0o().OooO0OO(i).OooO0O0(str).OooO0o(interfaceC4319OooO0o0).OooO00o();
    }

    public static int OooO00o() {
        return OooO0O0() >= 4 ? 2 : 1;
    }

    public static int OooO0O0() {
        if (OooOoo0 == 0) {
            OooOoo0 = Math.min(4, C0632Hn.OooO00o());
        }
        return OooOoo0;
    }

    public static OooO0O0 OooO0OO() {
        return new OooO0O0(true).OooO0OO(OooO00o()).OooO0O0(OooOoO0);
    }

    public static ExecutorServiceC4317oo0o0OOO OooO0Oo() {
        return OooO0OO().OooO00o();
    }

    public static OooO0O0 OooO0o() {
        return new OooO0O0(true).OooO0OO(1).OooO0O0(OooOo0);
    }

    @Deprecated
    public static ExecutorServiceC4317oo0o0OOO OooO0o0(int i, InterfaceC4319OooO0o0 interfaceC4319OooO0o0) {
        return OooO0OO().OooO0OO(i).OooO0o(interfaceC4319OooO0o0).OooO00o();
    }

    public static ExecutorServiceC4317oo0o0OOO OooO0oO() {
        return OooO0o().OooO00o();
    }

    @Deprecated
    public static ExecutorServiceC4317oo0o0OOO OooOO0(InterfaceC4319OooO0o0 interfaceC4319OooO0o0) {
        return OooO0o().OooO0o(interfaceC4319OooO0o0).OooO00o();
    }

    public static OooO0O0 OooOO0O() {
        return new OooO0O0(false).OooO0OO(OooO0O0()).OooO0O0(OooOo00);
    }

    public static ExecutorServiceC4317oo0o0OOO OooOO0o() {
        return OooOO0O().OooO00o();
    }

    @Deprecated
    public static ExecutorServiceC4317oo0o0OOO OooOOO(InterfaceC4319OooO0o0 interfaceC4319OooO0o0) {
        return OooOO0O().OooO0o(interfaceC4319OooO0o0).OooO00o();
    }

    @Deprecated
    public static ExecutorServiceC4317oo0o0OOO OooOOO0(int i, String str, InterfaceC4319OooO0o0 interfaceC4319OooO0o0) {
        return OooOO0O().OooO0OO(i).OooO0O0(str).OooO0o(interfaceC4319OooO0o0).OooO00o();
    }

    public static ExecutorServiceC4317oo0o0OOO OooOOOO() {
        return new ExecutorServiceC4317oo0o0OOO(new ThreadPoolExecutor(0, Integer.MAX_VALUE, OooOoO, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC4318OooO0Oo(new OooO0OO(), OooOo, InterfaceC4319OooO0o0.OooO0Oo, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, @InterfaceC1485da TimeUnit timeUnit) throws InterruptedException {
        return this.OooOOoo.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@InterfaceC1485da Runnable runnable) {
        this.OooOOoo.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @InterfaceC1485da
    public <T> List<Future<T>> invokeAll(@InterfaceC1485da Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.OooOOoo.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @InterfaceC1485da
    public <T> T invokeAny(@InterfaceC1485da Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.OooOOoo.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.OooOOoo.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.OooOOoo.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.OooOOoo.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @InterfaceC1485da
    public List<Runnable> shutdownNow() {
        return this.OooOOoo.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @InterfaceC1485da
    public Future<?> submit(@InterfaceC1485da Runnable runnable) {
        return this.OooOOoo.submit(runnable);
    }

    public String toString() {
        return this.OooOOoo.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    @InterfaceC1485da
    public <T> List<Future<T>> invokeAll(@InterfaceC1485da Collection<? extends Callable<T>> collection, long j, @InterfaceC1485da TimeUnit timeUnit) throws InterruptedException {
        return this.OooOOoo.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@InterfaceC1485da Collection<? extends Callable<T>> collection, long j, @InterfaceC1485da TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.OooOOoo.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @InterfaceC1485da
    public <T> Future<T> submit(@InterfaceC1485da Runnable runnable, T t) {
        return this.OooOOoo.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@InterfaceC1485da Callable<T> callable) {
        return this.OooOOoo.submit(callable);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC4319OooO0o0 {
        public static final InterfaceC4319OooO0o0 OooO00o = new OooO00o();
        public static final InterfaceC4319OooO0o0 OooO0O0;
        public static final InterfaceC4319OooO0o0 OooO0OO;
        public static final InterfaceC4319OooO0o0 OooO0Oo;

        /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0o0$OooO0O0 */
        public class OooO0O0 implements InterfaceC4319OooO0o0 {
            @Override // com.ninja.engine.ExecutorServiceC4317oo0o0OOO.InterfaceC4319OooO0o0
            public void OooO00o(Throwable th) {
                if (th != null) {
                    Log.isLoggable(ExecutorServiceC4317oo0o0OOO.OooOo0o, 6);
                }
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0o0$OooO0OO */
        public class OooO0OO implements InterfaceC4319OooO0o0 {
            @Override // com.ninja.engine.ExecutorServiceC4317oo0o0OOO.InterfaceC4319OooO0o0
            public void OooO00o(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            OooO0O0 oooO0O0 = new OooO0O0();
            OooO0O0 = oooO0O0;
            OooO0OO = new OooO0OO();
            OooO0Oo = oooO0O0;
        }

        void OooO00o(Throwable th);

        /* JADX INFO: renamed from: com.ninja.engine.oo0o0OOO$OooO0o0$OooO00o */
        public class OooO00o implements InterfaceC4319OooO0o0 {
            @Override // com.ninja.engine.ExecutorServiceC4317oo0o0OOO.InterfaceC4319OooO0o0
            public void OooO00o(Throwable th) {
            }
        }
    }
}
