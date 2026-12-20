package com.ninja.engine;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.ninja.engine.Qp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@Deprecated
public class C0986Qp {
    public static final int OooO = 1;
    public static final int OooOO0 = 0;

    @InterfaceC4385oo0ooo("mLock")
    public HandlerThread OooO0O0;

    @InterfaceC4385oo0ooo("mLock")
    public Handler OooO0OO;
    public final int OooO0o;
    public final int OooO0oO;
    public final String OooO0oo;
    public final Object OooO00o = new Object();
    public Handler.Callback OooO0o0 = new OooO00o();

    @InterfaceC4385oo0ooo("mLock")
    public int OooO0Oo = 0;

    /* JADX INFO: renamed from: com.ninja.engine.Qp$OooO00o */
    public class OooO00o implements Handler.Callback {
        public OooO00o() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                C0986Qp.this.OooO0OO();
                return true;
            }
            if (i != 1) {
                return true;
            }
            C0986Qp.this.OooO0Oo((Runnable) message.obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Qp$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ Callable OooOOoo;
        public final /* synthetic */ InterfaceC0987OooO0Oo OooOo0;
        public final /* synthetic */ Handler OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.Qp$OooO0O0$OooO00o */
        public class OooO00o implements Runnable {
            public final /* synthetic */ Object OooOOoo;

            public OooO00o(Object obj) {
                this.OooOOoo = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                OooO0O0.this.OooOo0.OooO00o(this.OooOOoo);
            }
        }

        public OooO0O0(Callable callable, Handler handler, InterfaceC0987OooO0Oo interfaceC0987OooO0Oo) {
            this.OooOOoo = callable;
            this.OooOo00 = handler;
            this.OooOo0 = interfaceC0987OooO0Oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.OooOOoo.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.OooOo00.post(new OooO00o(objCall));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Qp$OooO0OO */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ AtomicReference OooOOoo;
        public final /* synthetic */ ReentrantLock OooOo0;
        public final /* synthetic */ Callable OooOo00;
        public final /* synthetic */ AtomicBoolean OooOo0O;
        public final /* synthetic */ Condition OooOo0o;

        public OooO0OO(AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.OooOOoo = atomicReference;
            this.OooOo00 = callable;
            this.OooOo0 = reentrantLock;
            this.OooOo0O = atomicBoolean;
            this.OooOo0o = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.OooOOoo.set(this.OooOo00.call());
            } catch (Exception unused) {
            }
            this.OooOo0.lock();
            try {
                this.OooOo0O.set(false);
                this.OooOo0o.signal();
            } finally {
                this.OooOo0.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Qp$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0987OooO0Oo<T> {
        void OooO00o(T t);
    }

    public C0986Qp(String str, int i, int i2) {
        this.OooO0oo = str;
        this.OooO0oO = i;
        this.OooO0o = i2;
    }

    @PH
    public int OooO00o() {
        int i;
        synchronized (this.OooO00o) {
            i = this.OooO0Oo;
        }
        return i;
    }

    @PH
    public boolean OooO0O0() {
        boolean z;
        synchronized (this.OooO00o) {
            z = this.OooO0O0 != null;
        }
        return z;
    }

    public void OooO0OO() {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO0OO.hasMessages(1)) {
                    return;
                }
                this.OooO0O0.quit();
                this.OooO0O0 = null;
                this.OooO0OO = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooO0Oo(Runnable runnable) {
        runnable.run();
        synchronized (this.OooO00o) {
            this.OooO0OO.removeMessages(0);
            Handler handler = this.OooO0OO;
            handler.sendMessageDelayed(handler.obtainMessage(0), this.OooO0o);
        }
    }

    public <T> void OooO0o(Callable<T> callable, InterfaceC0987OooO0Oo<T> interfaceC0987OooO0Oo) {
        OooO0o0(new OooO0O0(callable, C2883o0o000oo.OooO00o(), interfaceC0987OooO0Oo));
    }

    public final void OooO0o0(Runnable runnable) {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO0O0 == null) {
                    HandlerThread handlerThread = new HandlerThread(this.OooO0oo, this.OooO0oO);
                    this.OooO0O0 = handlerThread;
                    handlerThread.start();
                    this.OooO0OO = new Handler(this.OooO0O0.getLooper(), this.OooO0o0);
                    this.OooO0Oo++;
                }
                this.OooO0OO.removeMessages(0);
                Handler handler = this.OooO0OO;
                handler.sendMessage(handler.obtainMessage(1, runnable));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <T> T OooO0oO(Callable<T> callable, int i) throws InterruptedException {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        OooO0o0(new OooO0OO(atomicReference, callable, reentrantLock, atomicBoolean, conditionNewCondition));
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                T t = (T) atomicReference.get();
                reentrantLock.unlock();
                return t;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            do {
                try {
                    nanos = conditionNewCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    T t2 = (T) atomicReference.get();
                    reentrantLock.unlock();
                    return t2;
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
