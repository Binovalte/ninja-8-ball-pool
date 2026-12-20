package com.ninja.engine;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.ninja.engine.Oooo0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public abstract class AbstractC0903Oooo0o0<V> implements o0OOO000<V> {
    public static final long OooOo = 1000;
    public static final boolean OooOo0O = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger OooOo0o = Logger.getLogger(AbstractC0903Oooo0o0.class.getName());
    public static final Object OooOoO;
    public static final OooO0O0 OooOoO0;

    @InterfaceC0711Ka
    public volatile Object OooOOoo;

    @InterfaceC0711Ka
    public volatile OooO OooOo0;

    @InterfaceC0711Ka
    public volatile C0905OooO0o0 OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO */
    public static final class OooO {
        public static final OooO OooO0OO = new OooO(false);

        @InterfaceC0711Ka
        public volatile Thread OooO00o;

        @InterfaceC0711Ka
        public volatile OooO OooO0O0;

        public OooO() {
            AbstractC0903Oooo0o0.OooOoO0.OooO0o0(this, Thread.currentThread());
        }

        public void OooO00o(OooO oooO) {
            AbstractC0903Oooo0o0.OooOoO0.OooO0Oo(this, oooO);
        }

        public void OooO0O0() {
            Thread thread = this.OooO00o;
            if (thread != null) {
                this.OooO00o = null;
                LockSupport.unpark(thread);
            }
        }

        public OooO(boolean z) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO0O0 */
    public static abstract class OooO0O0 {
        public OooO0O0() {
        }

        public abstract boolean OooO00o(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, C0905OooO0o0 c0905OooO0o0, C0905OooO0o0 c0905OooO0o1);

        public abstract boolean OooO0O0(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, Object obj, Object obj2);

        public abstract boolean OooO0OO(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, OooO oooO, OooO oooO2);

        public abstract void OooO0Oo(OooO oooO, OooO oooO2);

        public abstract void OooO0o0(OooO oooO, Thread thread);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO0OO */
    public static final class OooO0OO {
        public static final OooO0OO OooO0OO;
        public static final OooO0OO OooO0Oo;
        public final boolean OooO00o;

        @InterfaceC0711Ka
        public final Throwable OooO0O0;

        static {
            if (AbstractC0903Oooo0o0.OooOo0O) {
                OooO0Oo = null;
                OooO0OO = null;
            } else {
                OooO0Oo = new OooO0OO(false, null);
                OooO0OO = new OooO0OO(true, null);
            }
        }

        public OooO0OO(boolean z, @InterfaceC0711Ka Throwable th) {
            this.OooO00o = z;
            this.OooO0O0 = th;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0904OooO0Oo {
        public static final C0904OooO0Oo OooO0O0 = new C0904OooO0Oo(new OooO00o("Failure occurred while trying to finish a future."));
        public final Throwable OooO00o;

        /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO0Oo$OooO00o */
        public class OooO00o extends Throwable {
            public OooO00o(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public C0904OooO0Oo(Throwable th) {
            this.OooO00o = (Throwable) AbstractC0903Oooo0o0.OooO0o0(th);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO0o */
    public static final class OooO0o extends OooO0O0 {
        public final AtomicReferenceFieldUpdater<OooO, Thread> OooO00o;
        public final AtomicReferenceFieldUpdater<OooO, OooO> OooO0O0;
        public final AtomicReferenceFieldUpdater<AbstractC0903Oooo0o0, OooO> OooO0OO;
        public final AtomicReferenceFieldUpdater<AbstractC0903Oooo0o0, C0905OooO0o0> OooO0Oo;
        public final AtomicReferenceFieldUpdater<AbstractC0903Oooo0o0, Object> OooO0o0;

        public OooO0o(AtomicReferenceFieldUpdater<OooO, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<OooO, OooO> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC0903Oooo0o0, OooO> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC0903Oooo0o0, C0905OooO0o0> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC0903Oooo0o0, Object> atomicReferenceFieldUpdater5) {
            super();
            this.OooO00o = atomicReferenceFieldUpdater;
            this.OooO0O0 = atomicReferenceFieldUpdater2;
            this.OooO0OO = atomicReferenceFieldUpdater3;
            this.OooO0Oo = atomicReferenceFieldUpdater4;
            this.OooO0o0 = atomicReferenceFieldUpdater5;
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public boolean OooO00o(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, C0905OooO0o0 c0905OooO0o0, C0905OooO0o0 c0905OooO0o1) {
            return C0902Oooo0o.OooO00o(this.OooO0Oo, abstractC0903Oooo0o0, c0905OooO0o0, c0905OooO0o1);
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public boolean OooO0O0(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, Object obj, Object obj2) {
            return C0902Oooo0o.OooO00o(this.OooO0o0, abstractC0903Oooo0o0, obj, obj2);
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public boolean OooO0OO(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, OooO oooO, OooO oooO2) {
            return C0902Oooo0o.OooO00o(this.OooO0OO, abstractC0903Oooo0o0, oooO, oooO2);
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public void OooO0Oo(OooO oooO, OooO oooO2) {
            this.OooO0O0.lazySet(oooO, oooO2);
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public void OooO0o0(OooO oooO, Thread thread) {
            this.OooO00o.lazySet(oooO, thread);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO0o0, reason: case insensitive filesystem */
    public static final class C0905OooO0o0 {
        public static final C0905OooO0o0 OooO0Oo = new C0905OooO0o0(null, null);
        public final Runnable OooO00o;
        public final Executor OooO0O0;

        @InterfaceC0711Ka
        public C0905OooO0o0 OooO0OO;

        public C0905OooO0o0(Runnable runnable, Executor executor) {
            this.OooO00o = runnable;
            this.OooO0O0 = executor;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO0oO, reason: case insensitive filesystem */
    public static final class RunnableC0906OooO0oO<V> implements Runnable {
        public final AbstractC0903Oooo0o0<V> OooOOoo;
        public final o0OOO000<? extends V> OooOo00;

        public RunnableC0906OooO0oO(AbstractC0903Oooo0o0<V> abstractC0903Oooo0o0, o0OOO000<? extends V> o0ooo000) {
            this.OooOOoo = abstractC0903Oooo0o0;
            this.OooOo00 = o0ooo000;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.OooOOoo.OooOOoo != this) {
                return;
            }
            if (AbstractC0903Oooo0o0.OooOoO0.OooO0O0(this.OooOOoo, this, AbstractC0903Oooo0o0.OooOO0(this.OooOo00))) {
                AbstractC0903Oooo0o0.OooO0oO(this.OooOOoo);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0o0$OooO0oo, reason: case insensitive filesystem */
    public static final class C0907OooO0oo extends OooO0O0 {
        public C0907OooO0oo() {
            super();
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public boolean OooO00o(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, C0905OooO0o0 c0905OooO0o0, C0905OooO0o0 c0905OooO0o1) {
            synchronized (abstractC0903Oooo0o0) {
                try {
                    if (abstractC0903Oooo0o0.OooOo00 != c0905OooO0o0) {
                        return false;
                    }
                    abstractC0903Oooo0o0.OooOo00 = c0905OooO0o1;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public boolean OooO0O0(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, Object obj, Object obj2) {
            synchronized (abstractC0903Oooo0o0) {
                try {
                    if (abstractC0903Oooo0o0.OooOOoo != obj) {
                        return false;
                    }
                    abstractC0903Oooo0o0.OooOOoo = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public boolean OooO0OO(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0, OooO oooO, OooO oooO2) {
            synchronized (abstractC0903Oooo0o0) {
                try {
                    if (abstractC0903Oooo0o0.OooOo0 != oooO) {
                        return false;
                    }
                    abstractC0903Oooo0o0.OooOo0 = oooO2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public void OooO0Oo(OooO oooO, OooO oooO2) {
            oooO.OooO0O0 = oooO2;
        }

        @Override // com.ninja.engine.AbstractC0903Oooo0o0.OooO0O0
        public void OooO0o0(OooO oooO, Thread thread) {
            oooO.OooO00o = thread;
        }
    }

    static {
        OooO0O0 c0907OooO0oo;
        try {
            c0907OooO0oo = new OooO0o(AtomicReferenceFieldUpdater.newUpdater(OooO.class, Thread.class, "OooO00o"), AtomicReferenceFieldUpdater.newUpdater(OooO.class, OooO.class, "OooO0O0"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0903Oooo0o0.class, OooO.class, "OooOo0"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0903Oooo0o0.class, C0905OooO0o0.class, "OooOo00"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0903Oooo0o0.class, Object.class, "OooOOoo"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c0907OooO0oo = new C0907OooO0oo();
        }
        OooOoO0 = c0907OooO0oo;
        if (th != null) {
            OooOo0o.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        OooOoO = new Object();
    }

    public static CancellationException OooO0Oo(@InterfaceC0711Ka String str, @InterfaceC0711Ka Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    @InterfaceC1485da
    public static <T> T OooO0o0(@InterfaceC0711Ka T t) {
        t.getClass();
        return t;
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
    public static void OooO0oO(AbstractC0903Oooo0o0<?> abstractC0903Oooo0o0) {
        C0905OooO0o0 c0905OooO0o0 = null;
        while (true) {
            abstractC0903Oooo0o0.OooOOOO();
            abstractC0903Oooo0o0.OooO0O0();
            C0905OooO0o0 c0905OooO0o0OooO0o = abstractC0903Oooo0o0.OooO0o(c0905OooO0o0);
            while (c0905OooO0o0OooO0o != null) {
                c0905OooO0o0 = c0905OooO0o0OooO0o.OooO0OO;
                Runnable runnable = c0905OooO0o0OooO0o.OooO00o;
                if (runnable instanceof RunnableC0906OooO0oO) {
                    RunnableC0906OooO0oO runnableC0906OooO0oO = (RunnableC0906OooO0oO) runnable;
                    abstractC0903Oooo0o0 = runnableC0906OooO0oO.OooOOoo;
                    if (abstractC0903Oooo0o0.OooOOoo == runnableC0906OooO0oO) {
                        if (OooOoO0.OooO0O0(abstractC0903Oooo0o0, runnableC0906OooO0oO, OooOO0(runnableC0906OooO0oO.OooOo00))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    OooO0oo(runnable, c0905OooO0o0OooO0o.OooO0O0);
                }
                c0905OooO0o0OooO0o = c0905OooO0o0;
            }
            return;
        }
    }

    public static void OooO0oo(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            OooOo0o.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object OooOO0(o0OOO000<?> o0ooo000) {
        if (o0ooo000 instanceof AbstractC0903Oooo0o0) {
            Object obj = ((AbstractC0903Oooo0o0) o0ooo000).OooOOoo;
            if (!(obj instanceof OooO0OO)) {
                return obj;
            }
            OooO0OO oooO0OO = (OooO0OO) obj;
            if (oooO0OO.OooO00o) {
                return oooO0OO.OooO0O0 != null ? new OooO0OO(false, oooO0OO.OooO0O0) : OooO0OO.OooO0Oo;
            }
            return obj;
        }
        boolean zIsCancelled = o0ooo000.isCancelled();
        if ((!OooOo0O) && zIsCancelled) {
            return OooO0OO.OooO0Oo;
        }
        try {
            Object objOooOO0O = OooOO0O(o0ooo000);
            return objOooOO0O == null ? OooOoO : objOooOO0O;
        } catch (CancellationException e) {
            if (zIsCancelled) {
                return new OooO0OO(false, e);
            }
            return new C0904OooO0Oo(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + o0ooo000, e));
        } catch (ExecutionException e2) {
            return new C0904OooO0Oo(e2.getCause());
        } catch (Throwable th) {
            return new C0904OooO0Oo(th);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static <V> V OooOO0O(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V OooO(Object obj) throws ExecutionException {
        if (obj instanceof OooO0OO) {
            throw OooO0Oo("Task was cancelled.", ((OooO0OO) obj).OooO0O0);
        }
        if (obj instanceof C0904OooO0Oo) {
            throw new ExecutionException(((C0904OooO0Oo) obj).OooO00o);
        }
        if (obj == OooOoO) {
            return null;
        }
        return obj;
    }

    public final void OooO00o(StringBuilder sb) {
        String str = "]";
        try {
            Object objOooOO0O = OooOO0O(this);
            sb.append("SUCCESS, result=[");
            sb.append(OooOo00(objOooOO0O));
            sb.append("]");
        } catch (CancellationException unused) {
            str = "CANCELLED";
            sb.append(str);
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            str = " thrown from get()]";
            sb.append(str);
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append(str);
        }
    }

    @Override // com.ninja.engine.o0OOO000
    public final void OooO0OO(Runnable runnable, Executor executor) {
        OooO0o0(runnable);
        OooO0o0(executor);
        C0905OooO0o0 c0905OooO0o0 = this.OooOo00;
        if (c0905OooO0o0 != C0905OooO0o0.OooO0Oo) {
            C0905OooO0o0 c0905OooO0o1 = new C0905OooO0o0(runnable, executor);
            do {
                c0905OooO0o1.OooO0OO = c0905OooO0o0;
                if (OooOoO0.OooO00o(this, c0905OooO0o0, c0905OooO0o1)) {
                    return;
                } else {
                    c0905OooO0o0 = this.OooOo00;
                }
            } while (c0905OooO0o0 != C0905OooO0o0.OooO0Oo);
        }
        OooO0oo(runnable, executor);
    }

    public final C0905OooO0o0 OooO0o(C0905OooO0o0 c0905OooO0o0) {
        C0905OooO0o0 c0905OooO0o1;
        do {
            c0905OooO0o1 = this.OooOo00;
        } while (!OooOoO0.OooO00o(this, c0905OooO0o1, C0905OooO0o0.OooO0Oo));
        C0905OooO0o0 c0905OooO0o2 = c0905OooO0o0;
        C0905OooO0o0 c0905OooO0o3 = c0905OooO0o1;
        while (c0905OooO0o3 != null) {
            C0905OooO0o0 c0905OooO0o4 = c0905OooO0o3.OooO0OO;
            c0905OooO0o3.OooO0OO = c0905OooO0o2;
            c0905OooO0o2 = c0905OooO0o3;
            c0905OooO0o3 = c0905OooO0o4;
        }
        return c0905OooO0o2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0711Ka
    public String OooOOO() {
        Object obj = this.OooOOoo;
        if (obj instanceof RunnableC0906OooO0oO) {
            return "setFuture=[" + OooOo00(((RunnableC0906OooO0oO) obj).OooOo00) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void OooOOO0(@InterfaceC0711Ka Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(OooOo0());
        }
    }

    public final void OooOOOO() {
        OooO oooO;
        do {
            oooO = this.OooOo0;
        } while (!OooOoO0.OooO0OO(this, oooO, OooO.OooO0OO));
        while (oooO != null) {
            oooO.OooO0O0();
            oooO = oooO.OooO0O0;
        }
    }

    public final void OooOOOo(OooO oooO) {
        oooO.OooO00o = null;
        while (true) {
            OooO oooO2 = this.OooOo0;
            if (oooO2 == OooO.OooO0OO) {
                return;
            }
            OooO oooO3 = null;
            while (oooO2 != null) {
                OooO oooO4 = oooO2.OooO0O0;
                if (oooO2.OooO00o != null) {
                    oooO3 = oooO2;
                } else if (oooO3 != null) {
                    oooO3.OooO0O0 = oooO4;
                    if (oooO3.OooO00o == null) {
                    }
                } else if (!OooOoO0.OooO0OO(this, oooO2, oooO4)) {
                }
                oooO2 = oooO4;
            }
            return;
        }
    }

    public boolean OooOOo(Throwable th) {
        if (!OooOoO0.OooO0O0(this, null, new C0904OooO0Oo((Throwable) OooO0o0(th)))) {
            return false;
        }
        OooO0oO(this);
        return true;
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
    public boolean OooOOo0(@InterfaceC0711Ka V v) {
        if (v == null) {
            v = (V) OooOoO;
        }
        if (!OooOoO0.OooO0O0(this, null, v)) {
            return false;
        }
        OooO0oO(this);
        return true;
    }

    public boolean OooOOoo(o0OOO000<? extends V> o0ooo000) {
        C0904OooO0Oo c0904OooO0Oo;
        OooO0o0(o0ooo000);
        Object obj = this.OooOOoo;
        if (obj == null) {
            if (o0ooo000.isDone()) {
                if (!OooOoO0.OooO0O0(this, null, OooOO0(o0ooo000))) {
                    return false;
                }
                OooO0oO(this);
                return true;
            }
            RunnableC0906OooO0oO runnableC0906OooO0oO = new RunnableC0906OooO0oO(this, o0ooo000);
            if (OooOoO0.OooO0O0(this, null, runnableC0906OooO0oO)) {
                try {
                    o0ooo000.OooO0OO(runnableC0906OooO0oO, EnumC3523oOO0oO.INSTANCE);
                } catch (Throwable th) {
                    try {
                        c0904OooO0Oo = new C0904OooO0Oo(th);
                    } catch (Throwable unused) {
                        c0904OooO0Oo = C0904OooO0Oo.OooO0O0;
                    }
                    OooOoO0.OooO0O0(this, runnableC0906OooO0oO, c0904OooO0Oo);
                }
                return true;
            }
            obj = this.OooOOoo;
        }
        if (obj instanceof OooO0OO) {
            o0ooo000.cancel(((OooO0OO) obj).OooO00o);
        }
        return false;
    }

    public final boolean OooOo0() {
        Object obj = this.OooOOoo;
        return (obj instanceof OooO0OO) && ((OooO0OO) obj).OooO00o;
    }

    public final String OooOo00(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        OooO0OO oooO0OO;
        Object obj = this.OooOOoo;
        if (!(obj == null) && !(obj instanceof RunnableC0906OooO0oO)) {
            return false;
        }
        if (OooOo0O) {
            oooO0OO = new OooO0OO(z, new CancellationException("Future.cancel() was called."));
        } else {
            oooO0OO = z ? OooO0OO.OooO0OO : OooO0OO.OooO0Oo;
        }
        boolean z2 = false;
        AbstractC0903Oooo0o0<V> abstractC0903Oooo0o0 = this;
        while (true) {
            if (OooOoO0.OooO0O0(abstractC0903Oooo0o0, obj, oooO0OO)) {
                if (z) {
                    abstractC0903Oooo0o0.OooOO0o();
                }
                OooO0oO(abstractC0903Oooo0o0);
                if (!(obj instanceof RunnableC0906OooO0oO)) {
                    return true;
                }
                o0OOO000<? extends V> o0ooo000 = ((RunnableC0906OooO0oO) obj).OooOo00;
                if (!(o0ooo000 instanceof AbstractC0903Oooo0o0)) {
                    o0ooo000.cancel(z);
                    return true;
                }
                abstractC0903Oooo0o0 = (AbstractC0903Oooo0o0) o0ooo000;
                obj = abstractC0903Oooo0o0.OooOOoo;
                if (!(obj == null) && !(obj instanceof RunnableC0906OooO0oO)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = abstractC0903Oooo0o0.OooOOoo;
                if (!(obj instanceof RunnableC0906OooO0oO)) {
                    return z2;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.OooOOoo;
        if ((obj2 != null) && (!(obj2 instanceof RunnableC0906OooO0oO))) {
            return OooO(obj2);
        }
        OooO oooO = this.OooOo0;
        if (oooO != OooO.OooO0OO) {
            OooO oooO2 = new OooO();
            do {
                oooO2.OooO00o(oooO);
                if (OooOoO0.OooO0OO(this, oooO, oooO2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            OooOOOo(oooO2);
                            throw new InterruptedException();
                        }
                        obj = this.OooOOoo;
                    } while (!((obj != null) & (!(obj instanceof RunnableC0906OooO0oO))));
                    return OooO(obj);
                }
                oooO = this.OooOo0;
            } while (oooO != OooO.OooO0OO);
        }
        return OooO(this.OooOOoo);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.OooOOoo instanceof OooO0OO;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.OooOOoo;
        return (!(obj instanceof RunnableC0906OooO0oO)) & (obj != null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    public String toString() {
        String strOooOOO;
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (!isCancelled()) {
            if (isDone()) {
                OooO00o(sb);
            } else {
                try {
                    strOooOOO = OooOOO();
                } catch (RuntimeException e) {
                    strOooOOO = "Exception thrown from implementation: " + e.getClass();
                }
                if (strOooOOO != null && !strOooOOO.isEmpty()) {
                    sb.append("PENDING, info=[");
                    sb.append(strOooOOO);
                    sb.append("]");
                } else if (isDone()) {
                    OooO00o(sb);
                } else {
                    str = "PENDING";
                }
            }
            sb.append("]");
            return sb.toString();
        }
        str = "CANCELLED";
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.OooOOoo;
        if ((obj != null) && (!(obj instanceof RunnableC0906OooO0oO))) {
            return OooO(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            OooO oooO = this.OooOo0;
            if (oooO != OooO.OooO0OO) {
                OooO oooO2 = new OooO();
                while (true) {
                    oooO2.OooO00o(oooO);
                    if (OooOoO0.OooO0OO(this, oooO, oooO2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                OooOOOo(oooO2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.OooOOoo;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC0906OooO0oO))) {
                                return OooO(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        OooOOOo(oooO2);
                        break;
                    }
                    oooO = this.OooOo0;
                    if (oooO == OooO.OooO0OO) {
                    }
                }
            }
            return OooO(this.OooOOoo);
        }
        while (nanos > 0) {
            Object obj3 = this.OooOOoo;
            if ((obj3 != null) && (!(obj3 instanceof RunnableC0906OooO0oO))) {
                return OooO(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    public void OooO0O0() {
    }

    public void OooOO0o() {
    }
}
