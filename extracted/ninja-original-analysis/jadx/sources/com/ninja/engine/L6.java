package com.ninja.engine;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class L6<Params, Progress, Result> {
    public static final String OooOo = "AsyncTask";
    public static final int OooOoO = 128;
    public static final int OooOoO0 = 5;
    public static final int OooOoOO = 1;
    public static final BlockingQueue<Runnable> OooOoo;
    public static final ThreadFactory OooOoo0;
    public static final Executor OooOooO;
    public static final int OooOooo = 1;
    public static final int Oooo000 = 2;
    public static OooO0o Oooo00O;
    public static volatile Executor Oooo00o;
    public final AbstractCallableC0737OooO0oo<Params, Result> OooOOoo;
    public final FutureTask<Result> OooOo00;
    public volatile EnumC0736OooO0oO OooOo0 = EnumC0736OooO0oO.PENDING;
    public final AtomicBoolean OooOo0O = new AtomicBoolean();
    public final AtomicBoolean OooOo0o = new AtomicBoolean();

    public static class OooO00o implements ThreadFactory {
        public final AtomicInteger OooO00o = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.OooO00o.getAndIncrement());
        }
    }

    public class OooO0O0 extends AbstractCallableC0737OooO0oo<Params, Result> {
        public OooO0O0() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            L6.this.OooOo0o.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) L6.this.OooO0O0(this.OooO00o);
                Binder.flushPendingCommands();
                L6.this.OooOOo0(result);
                return result;
            } catch (Throwable th) {
                try {
                    L6.this.OooOo0O.set(true);
                    throw th;
                } catch (Throwable th2) {
                    L6.this.OooOOo0(result);
                    throw th2;
                }
            }
        }
    }

    public class OooO0OO extends FutureTask<Result> {
        public OooO0OO(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                L6.this.OooOOo(get());
            } catch (InterruptedException unused) {
            } catch (CancellationException unused2) {
                L6.this.OooOOo(null);
            } catch (ExecutionException e) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.L6$OooO0Oo, reason: case insensitive filesystem */
    public static /* synthetic */ class C0734OooO0Oo {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC0736OooO0oO.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC0736OooO0oO.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC0736OooO0oO.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class OooO0o extends Handler {
        public OooO0o() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C0735OooO0o0 c0735OooO0o0 = (C0735OooO0o0) message.obj;
            int i = message.what;
            if (i == 1) {
                c0735OooO0o0.OooO00o.OooO0o(c0735OooO0o0.OooO0O0[0]);
            } else {
                if (i != 2) {
                    return;
                }
                c0735OooO0o0.OooO00o.OooOOOo(c0735OooO0o0.OooO0O0);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.L6$OooO0o0, reason: case insensitive filesystem */
    public static class C0735OooO0o0<Data> {
        public final L6 OooO00o;
        public final Data[] OooO0O0;

        public C0735OooO0o0(L6 l6, Data... dataArr) {
            this.OooO00o = l6;
            this.OooO0O0 = dataArr;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.L6$OooO0oO, reason: case insensitive filesystem */
    public enum EnumC0736OooO0oO {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* JADX INFO: renamed from: com.ninja.engine.L6$OooO0oo, reason: case insensitive filesystem */
    public static abstract class AbstractCallableC0737OooO0oo<Params, Result> implements Callable<Result> {
        public Params[] OooO00o;
    }

    static {
        OooO00o oooO00o = new OooO00o();
        OooOoo0 = oooO00o;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        OooOoo = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, oooO00o);
        OooOooO = threadPoolExecutor;
        Oooo00o = threadPoolExecutor;
    }

    public L6() {
        OooO0O0 oooO0O0 = new OooO0O0();
        this.OooOOoo = oooO0O0;
        this.OooOo00 = new OooO0OO(oooO0O0);
    }

    public static Handler OooO() {
        OooO0o oooO0o;
        synchronized (L6.class) {
            try {
                if (Oooo00O == null) {
                    Oooo00O = new OooO0o();
                }
                oooO0o = Oooo00O;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0o;
    }

    public static void OooO0Oo(Runnable runnable) {
        Oooo00o.execute(runnable);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static void OooOo00(Executor executor) {
        Oooo00o = executor;
    }

    public final boolean OooO00o(boolean z) {
        this.OooOo0O.set(true);
        return this.OooOo00.cancel(z);
    }

    public abstract Result OooO0O0(Params... paramsArr);

    public final L6<Params, Progress, Result> OooO0OO(Params... paramsArr) {
        return OooO0o0(Oooo00o, paramsArr);
    }

    public void OooO0o(Result result) {
        if (OooOO0O()) {
            OooOOO0(result);
        } else {
            OooOOO(result);
        }
        this.OooOo0 = EnumC0736OooO0oO.FINISHED;
    }

    public final L6<Params, Progress, Result> OooO0o0(Executor executor, Params... paramsArr) {
        if (this.OooOo0 == EnumC0736OooO0oO.PENDING) {
            this.OooOo0 = EnumC0736OooO0oO.RUNNING;
            OooOOOO();
            this.OooOOoo.OooO00o = paramsArr;
            executor.execute(this.OooOo00);
            return this;
        }
        int i = C0734OooO0Oo.OooO00o[this.OooOo0.ordinal()];
        if (i == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i != 2) {
            throw new IllegalStateException("We should never reach this state");
        }
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    }

    public final Result OooO0oO() throws ExecutionException, InterruptedException {
        return this.OooOo00.get();
    }

    public final Result OooO0oo(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.OooOo00.get(j, timeUnit);
    }

    public final EnumC0736OooO0oO OooOO0() {
        return this.OooOo0;
    }

    public final boolean OooOO0O() {
        return this.OooOo0O.get();
    }

    public void OooOOO0(Result result) {
        OooOO0o();
    }

    public void OooOOo(Result result) {
        if (this.OooOo0o.get()) {
            return;
        }
        OooOOo0(result);
    }

    public Result OooOOo0(Result result) {
        OooO().obtainMessage(1, new C0735OooO0o0(this, result)).sendToTarget();
        return result;
    }

    public final void OooOOoo(Progress... progressArr) {
        if (OooOO0O()) {
            return;
        }
        OooO().obtainMessage(2, new C0735OooO0o0(this, progressArr)).sendToTarget();
    }

    public void OooOO0o() {
    }

    public void OooOOOO() {
    }

    public void OooOOO(Result result) {
    }

    public void OooOOOo(Progress... progressArr) {
    }
}
