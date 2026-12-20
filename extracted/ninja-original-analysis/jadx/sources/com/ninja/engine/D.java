package com.ninja.engine;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class D<T> {
    public static Executor OooO0o0 = Executors.newCachedThreadPool();
    public final Set<InterfaceC5201t<T>> OooO00o;
    public final Set<InterfaceC5201t<Throwable>> OooO0O0;
    public final Handler OooO0OO;

    @InterfaceC0711Ka
    public volatile C<T> OooO0Oo;

    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (D.this.OooO0Oo == null) {
                return;
            }
            C c = D.this.OooO0Oo;
            if (c.OooO0O0() != null) {
                D.this.OooO(c.OooO0O0());
            } else {
                D.this.OooO0oO(c.OooO00o());
            }
        }
    }

    public class OooO0O0 extends FutureTask<C<T>> {
        public OooO0O0(Callable<C<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                D.this.OooOO0o(get());
            } catch (InterruptedException | ExecutionException e) {
                D.this.OooOO0o(new C(e));
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public D(Callable<C<T>> callable) {
        this(callable, false);
    }

    public final synchronized void OooO(T t) {
        Iterator it = new ArrayList(this.OooO00o).iterator();
        while (it.hasNext()) {
            ((InterfaceC5201t) it.next()).onResult(t);
        }
    }

    public synchronized D<T> OooO0o(InterfaceC5201t<T> interfaceC5201t) {
        try {
            if (this.OooO0Oo != null && this.OooO0Oo.OooO0O0() != null) {
                interfaceC5201t.onResult(this.OooO0Oo.OooO0O0());
            }
            this.OooO00o.add(interfaceC5201t);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized D<T> OooO0o0(InterfaceC5201t<Throwable> interfaceC5201t) {
        try {
            if (this.OooO0Oo != null && this.OooO0Oo.OooO00o() != null) {
                interfaceC5201t.onResult(this.OooO0Oo.OooO00o());
            }
            this.OooO0O0.add(interfaceC5201t);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final synchronized void OooO0oO(Throwable th) {
        ArrayList arrayList = new ArrayList(this.OooO0O0);
        if (arrayList.isEmpty()) {
            C3487oOO00oo0.OooO0o("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC5201t) it.next()).onResult(th);
        }
    }

    public final void OooO0oo() {
        this.OooO0OO.post(new OooO00o());
    }

    public synchronized D<T> OooOO0(InterfaceC5201t<Throwable> interfaceC5201t) {
        this.OooO0O0.remove(interfaceC5201t);
        return this;
    }

    public synchronized D<T> OooOO0O(InterfaceC5201t<T> interfaceC5201t) {
        this.OooO00o.remove(interfaceC5201t);
        return this;
    }

    public final void OooOO0o(@InterfaceC0711Ka C<T> c) {
        if (this.OooO0Oo != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.OooO0Oo = c;
        OooO0oo();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public D(Callable<C<T>> callable, boolean z) {
        this.OooO00o = new LinkedHashSet(1);
        this.OooO0O0 = new LinkedHashSet(1);
        this.OooO0OO = new Handler(Looper.getMainLooper());
        this.OooO0Oo = null;
        if (!z) {
            OooO0o0.execute(new OooO0O0(callable));
            return;
        }
        try {
            OooOO0o(callable.call());
        } catch (Throwable th) {
            OooOO0o(new C<>(th));
        }
    }
}
