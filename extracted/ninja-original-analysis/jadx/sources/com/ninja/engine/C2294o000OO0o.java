package com.ninja.engine;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.ninja.engine.o000OO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2294o000OO0o {
    public final boolean OooO00o;
    public final Executor OooO0O0;

    @PH
    public final Map<InterfaceC4889ooooOoO, C2295OooO0Oo> OooO0OO;
    public final ReferenceQueue<C3799oOo00oo<?>> OooO0Oo;
    public volatile boolean OooO0o;
    public C3799oOo00oo.OooO00o OooO0o0;

    @InterfaceC0711Ka
    public volatile OooO0OO OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0o$OooO00o */
    public class OooO00o implements ThreadFactory {

        /* JADX INFO: renamed from: com.ninja.engine.o000OO0o$OooO00o$OooO00o, reason: collision with other inner class name */
        public class RunnableC0084OooO00o implements Runnable {
            public final /* synthetic */ Runnable OooOOoo;

            public RunnableC0084OooO00o(Runnable runnable) {
                this.OooOOoo = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.OooOOoo.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@InterfaceC1485da Runnable runnable) {
            return new Thread(new RunnableC0084OooO00o(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0o$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2294o000OO0o.this.OooO0O0();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0o$OooO0OO */
    @PH
    public interface OooO0OO {
        void OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0o$OooO0Oo, reason: case insensitive filesystem */
    @PH
    public static final class C2295OooO0Oo extends WeakReference<C3799oOo00oo<?>> {
        public final InterfaceC4889ooooOoO OooO00o;
        public final boolean OooO0O0;

        @InterfaceC0711Ka
        public InterfaceC5371vm<?> OooO0OO;

        public C2295OooO0Oo(@InterfaceC1485da InterfaceC4889ooooOoO interfaceC4889ooooOoO, @InterfaceC1485da C3799oOo00oo<?> c3799oOo00oo, @InterfaceC1485da ReferenceQueue<? super C3799oOo00oo<?>> referenceQueue, boolean z) {
            super(c3799oOo00oo, referenceQueue);
            this.OooO00o = (InterfaceC4889ooooOoO) C1760hh.OooO0o0(interfaceC4889ooooOoO);
            this.OooO0OO = (c3799oOo00oo.OooO0o() && z) ? (InterfaceC5371vm) C1760hh.OooO0o0(c3799oOo00oo.OooO0o0()) : null;
            this.OooO0O0 = c3799oOo00oo.OooO0o();
        }

        public void OooO00o() {
            this.OooO0OO = null;
            clear();
        }
    }

    public C2294o000OO0o(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new OooO00o()));
    }

    public synchronized void OooO00o(InterfaceC4889ooooOoO interfaceC4889ooooOoO, C3799oOo00oo<?> c3799oOo00oo) {
        C2295OooO0Oo c2295OooO0OoPut = this.OooO0OO.put(interfaceC4889ooooOoO, new C2295OooO0Oo(interfaceC4889ooooOoO, c3799oOo00oo, this.OooO0Oo, this.OooO00o));
        if (c2295OooO0OoPut != null) {
            c2295OooO0OoPut.OooO00o();
        }
    }

    public void OooO0O0() {
        while (!this.OooO0o) {
            try {
                OooO0OO((C2295OooO0Oo) this.OooO0Oo.remove());
                OooO0OO oooO0OO = this.OooO0oO;
                if (oooO0OO != null) {
                    oooO0OO.OooO00o();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void OooO0OO(@InterfaceC1485da C2295OooO0Oo c2295OooO0Oo) {
        InterfaceC5371vm<?> interfaceC5371vm;
        synchronized (this) {
            this.OooO0OO.remove(c2295OooO0Oo.OooO00o);
            if (c2295OooO0Oo.OooO0O0 && (interfaceC5371vm = c2295OooO0Oo.OooO0OO) != null) {
                this.OooO0o0.OooO00o(c2295OooO0Oo.OooO00o, new C3799oOo00oo<>(interfaceC5371vm, true, false, c2295OooO0Oo.OooO00o, this.OooO0o0));
            }
        }
    }

    public synchronized void OooO0Oo(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        C2295OooO0Oo c2295OooO0OoRemove = this.OooO0OO.remove(interfaceC4889ooooOoO);
        if (c2295OooO0OoRemove != null) {
            c2295OooO0OoRemove.OooO00o();
        }
    }

    @PH
    public void OooO0o(OooO0OO oooO0OO) {
        this.OooO0oO = oooO0OO;
    }

    @InterfaceC0711Ka
    public synchronized C3799oOo00oo<?> OooO0o0(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        C2295OooO0Oo c2295OooO0Oo = this.OooO0OO.get(interfaceC4889ooooOoO);
        if (c2295OooO0Oo == null) {
            return null;
        }
        C3799oOo00oo<?> c3799oOo00oo = c2295OooO0Oo.get();
        if (c3799oOo00oo == null) {
            OooO0OO(c2295OooO0Oo);
        }
        return c3799oOo00oo;
    }

    public void OooO0oO(C3799oOo00oo.OooO00o oooO00o) {
        synchronized (oooO00o) {
            synchronized (this) {
                this.OooO0o0 = oooO00o;
            }
        }
    }

    @PH
    public void OooO0oo() {
        this.OooO0o = true;
        Executor executor = this.OooO0O0;
        if (executor instanceof ExecutorService) {
            C3852oOoOOo00.OooO0OO((ExecutorService) executor);
        }
    }

    @PH
    public C2294o000OO0o(boolean z, Executor executor) {
        this.OooO0OO = new HashMap();
        this.OooO0Oo = new ReferenceQueue<>();
        this.OooO00o = z;
        this.OooO0O0 = executor;
        executor.execute(new OooO0O0());
    }
}
