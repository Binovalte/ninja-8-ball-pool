package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.oOo0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3808oOo0o00<R> implements RunnableC3459oOO0000.OooO0O0<R>, C3899oOoo00.OooO0o {
    public static final OooO0OO OoooO0 = new OooO0OO();
    public final C3810OooO0o0 OooOOoo;
    public final InterfaceC3789oOo00Oo OooOo;
    public final C3799oOo00oo.OooO00o OooOo0;
    public final AbstractC2079lv OooOo00;
    public final C0447Ag.OooO00o<C3808oOo0o00<?>> OooOo0O;
    public final OooO0OO OooOo0o;
    public final ExecutorServiceC4317oo0o0OOO OooOoO;
    public final ExecutorServiceC4317oo0o0OOO OooOoO0;
    public final ExecutorServiceC4317oo0o0OOO OooOoOO;
    public final AtomicInteger OooOoo;
    public final ExecutorServiceC4317oo0o0OOO OooOoo0;
    public InterfaceC4889ooooOoO OooOooO;
    public boolean OooOooo;
    public volatile boolean Oooo;
    public InterfaceC5371vm<?> Oooo0;
    public boolean Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public EnumC3413oO0oOo Oooo0O0;
    public boolean Oooo0OO;
    public boolean Oooo0o;
    public C4316oo0o0OO0 Oooo0o0;
    public C3799oOo00oo<?> Oooo0oO;
    public RunnableC3459oOO0000<R> Oooo0oo;
    public boolean OoooO00;

    /* JADX INFO: renamed from: com.ninja.engine.oOo0o00$OooO00o */
    public class OooO00o implements Runnable {
        public final InterfaceC5624zm OooOOoo;

        public OooO00o(InterfaceC5624zm interfaceC5624zm) {
            this.OooOOoo = interfaceC5624zm;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.OooOOoo.OooO0oO()) {
                synchronized (C3808oOo0o00.this) {
                    try {
                        if (C3808oOo0o00.this.OooOOoo.OooO0O0(this.OooOOoo)) {
                            C3808oOo0o00.this.OooO0o0(this.OooOOoo);
                        }
                        C3808oOo0o00.this.OooO();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo0o00$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public final InterfaceC5624zm OooOOoo;

        public OooO0O0(InterfaceC5624zm interfaceC5624zm) {
            this.OooOOoo = interfaceC5624zm;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.OooOOoo.OooO0oO()) {
                synchronized (C3808oOo0o00.this) {
                    try {
                        if (C3808oOo0o00.this.OooOOoo.OooO0O0(this.OooOOoo)) {
                            C3808oOo0o00.this.Oooo0oO.OooO0Oo();
                            C3808oOo0o00.this.OooO0oO(this.OooOOoo);
                            C3808oOo0o00.this.OooOOoo(this.OooOOoo);
                        }
                        C3808oOo0o00.this.OooO();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo0o00$OooO0OO */
    @PH
    public static class OooO0OO {
        public <R> C3799oOo00oo<R> OooO00o(InterfaceC5371vm<R> interfaceC5371vm, boolean z, InterfaceC4889ooooOoO interfaceC4889ooooOoO, C3799oOo00oo.OooO00o oooO00o) {
            return new C3799oOo00oo<>(interfaceC5371vm, z, true, interfaceC4889ooooOoO, oooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo0o00$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3809OooO0Oo {
        public final InterfaceC5624zm OooO00o;
        public final Executor OooO0O0;

        public C3809OooO0Oo(InterfaceC5624zm interfaceC5624zm, Executor executor) {
            this.OooO00o = interfaceC5624zm;
            this.OooO0O0 = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3809OooO0Oo) {
                return this.OooO00o.equals(((C3809OooO0Oo) obj).OooO00o);
            }
            return false;
        }

        public int hashCode() {
            return this.OooO00o.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo0o00$OooO0o0, reason: case insensitive filesystem */
    public static final class C3810OooO0o0 implements Iterable<C3809OooO0Oo> {
        public final List<C3809OooO0Oo> OooOOoo;

        public C3810OooO0o0() {
            this(new ArrayList(2));
        }

        public static C3809OooO0Oo OooO0Oo(InterfaceC5624zm interfaceC5624zm) {
            return new C3809OooO0Oo(interfaceC5624zm, C3852oOoOOo00.OooO00o());
        }

        public void OooO00o(InterfaceC5624zm interfaceC5624zm, Executor executor) {
            this.OooOOoo.add(new C3809OooO0Oo(interfaceC5624zm, executor));
        }

        public boolean OooO0O0(InterfaceC5624zm interfaceC5624zm) {
            return this.OooOOoo.contains(OooO0Oo(interfaceC5624zm));
        }

        public C3810OooO0o0 OooO0OO() {
            return new C3810OooO0o0(new ArrayList(this.OooOOoo));
        }

        public void OooO0o0(InterfaceC5624zm interfaceC5624zm) {
            this.OooOOoo.remove(OooO0Oo(interfaceC5624zm));
        }

        public void clear() {
            this.OooOOoo.clear();
        }

        public boolean isEmpty() {
            return this.OooOOoo.isEmpty();
        }

        @Override // java.lang.Iterable
        @InterfaceC1485da
        public Iterator<C3809OooO0Oo> iterator() {
            return this.OooOOoo.iterator();
        }

        public int size() {
            return this.OooOOoo.size();
        }

        public C3810OooO0o0(List<C3809OooO0Oo> list) {
            this.OooOOoo = list;
        }
    }

    public C3808oOo0o00(ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO2, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO3, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO4, InterfaceC3789oOo00Oo interfaceC3789oOo00Oo, C3799oOo00oo.OooO00o oooO00o, C0447Ag.OooO00o<C3808oOo0o00<?>> oooO00o2) {
        this(executorServiceC4317oo0o0OOO, executorServiceC4317oo0o0OOO2, executorServiceC4317oo0o0OOO3, executorServiceC4317oo0o0OOO4, interfaceC3789oOo00Oo, oooO00o, oooO00o2, OoooO0);
    }

    private synchronized void OooOOo() {
        if (this.OooOooO == null) {
            throw new IllegalArgumentException();
        }
        this.OooOOoo.clear();
        this.OooOooO = null;
        this.Oooo0oO = null;
        this.Oooo0 = null;
        this.Oooo0o = false;
        this.Oooo = false;
        this.Oooo0OO = false;
        this.OoooO00 = false;
        this.Oooo0oo.OooOoOO(false);
        this.Oooo0oo = null;
        this.Oooo0o0 = null;
        this.Oooo0O0 = null;
        this.OooOo0O.OooO00o(this);
    }

    public void OooO() {
        C3799oOo00oo<?> c3799oOo00oo;
        synchronized (this) {
            try {
                this.OooOo00.OooO0OO();
                C1760hh.OooO0O0(OooOOO(), "Not yet complete!");
                int iDecrementAndGet = this.OooOoo.decrementAndGet();
                C1760hh.OooO0O0(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    c3799oOo00oo = this.Oooo0oO;
                    OooOOo();
                } else {
                    c3799oOo00oo = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c3799oOo00oo != null) {
            c3799oOo00oo.OooO0oO();
        }
    }

    public synchronized void OooO00o(InterfaceC5624zm interfaceC5624zm, Executor executor) {
        Runnable oooO00o;
        try {
            this.OooOo00.OooO0OO();
            this.OooOOoo.OooO00o(interfaceC5624zm, executor);
            if (this.Oooo0OO) {
                OooOO0O(1);
                oooO00o = new OooO0O0(interfaceC5624zm);
            } else if (this.Oooo0o) {
                OooOO0O(1);
                oooO00o = new OooO00o(interfaceC5624zm);
            } else {
                C1760hh.OooO0O0(!this.Oooo, "Cannot add callbacks to a cancelled EngineJob");
            }
            executor.execute(oooO00o);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.RunnableC3459oOO0000.OooO0O0
    public void OooO0O0(InterfaceC5371vm<R> interfaceC5371vm, EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        synchronized (this) {
            this.Oooo0 = interfaceC5371vm;
            this.Oooo0O0 = enumC3413oO0oOo;
            this.OoooO00 = z;
        }
        OooOOOo();
    }

    @Override // com.ninja.engine.RunnableC3459oOO0000.OooO0O0
    public void OooO0OO(C4316oo0o0OO0 c4316oo0o0OO0) {
        synchronized (this) {
            this.Oooo0o0 = c4316oo0o0OO0;
        }
        OooOOOO();
    }

    @Override // com.ninja.engine.RunnableC3459oOO0000.OooO0O0
    public void OooO0Oo(RunnableC3459oOO0000<?> runnableC3459oOO0000) {
        OooOO0().execute(runnableC3459oOO0000);
    }

    @Override // com.ninja.engine.C3899oOoo00.OooO0o
    @InterfaceC1485da
    public AbstractC2079lv OooO0o() {
        return this.OooOo00;
    }

    @InterfaceC4385oo0ooo("this")
    public void OooO0o0(InterfaceC5624zm interfaceC5624zm) {
        try {
            interfaceC5624zm.OooO0OO(this.Oooo0o0);
        } catch (Throwable th) {
            throw new C2878o0o000OO(th);
        }
    }

    @InterfaceC4385oo0ooo("this")
    public void OooO0oO(InterfaceC5624zm interfaceC5624zm) {
        try {
            interfaceC5624zm.OooO0O0(this.Oooo0oO, this.Oooo0O0, this.OoooO00);
        } catch (Throwable th) {
            throw new C2878o0o000OO(th);
        }
    }

    public void OooO0oo() {
        if (OooOOO()) {
            return;
        }
        this.Oooo = true;
        this.Oooo0oo.OooO0oo();
        this.OooOo.OooO0OO(this, this.OooOooO);
    }

    public final ExecutorServiceC4317oo0o0OOO OooOO0() {
        if (this.Oooo000) {
            return this.OooOoOO;
        }
        return this.Oooo00O ? this.OooOoo0 : this.OooOoO;
    }

    public synchronized void OooOO0O(int i) {
        C3799oOo00oo<?> c3799oOo00oo;
        C1760hh.OooO0O0(OooOOO(), "Not yet complete!");
        if (this.OooOoo.getAndAdd(i) == 0 && (c3799oOo00oo = this.Oooo0oO) != null) {
            c3799oOo00oo.OooO0Oo();
        }
    }

    @PH
    public synchronized C3808oOo0o00<R> OooOO0o(InterfaceC4889ooooOoO interfaceC4889ooooOoO, boolean z, boolean z2, boolean z3, boolean z4) {
        this.OooOooO = interfaceC4889ooooOoO;
        this.OooOooo = z;
        this.Oooo000 = z2;
        this.Oooo00O = z3;
        this.Oooo00o = z4;
        return this;
    }

    public final boolean OooOOO() {
        return this.Oooo0o || this.Oooo0OO || this.Oooo;
    }

    public synchronized boolean OooOOO0() {
        return this.Oooo;
    }

    public void OooOOOO() {
        synchronized (this) {
            try {
                this.OooOo00.OooO0OO();
                if (this.Oooo) {
                    OooOOo();
                    return;
                }
                if (this.OooOOoo.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.Oooo0o) {
                    throw new IllegalStateException("Already failed once");
                }
                this.Oooo0o = true;
                InterfaceC4889ooooOoO interfaceC4889ooooOoO = this.OooOooO;
                C3810OooO0o0 c3810OooO0o0OooO0OO = this.OooOOoo.OooO0OO();
                OooOO0O(c3810OooO0o0OooO0OO.size() + 1);
                this.OooOo.OooO0Oo(this, interfaceC4889ooooOoO, null);
                for (C3809OooO0Oo c3809OooO0Oo : c3810OooO0o0OooO0OO) {
                    c3809OooO0Oo.OooO0O0.execute(new OooO00o(c3809OooO0Oo.OooO00o));
                }
                OooO();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void OooOOOo() {
        synchronized (this) {
            try {
                this.OooOo00.OooO0OO();
                if (this.Oooo) {
                    this.Oooo0.OooO00o();
                    OooOOo();
                    return;
                }
                if (this.OooOOoo.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.Oooo0OO) {
                    throw new IllegalStateException("Already have resource");
                }
                this.Oooo0oO = this.OooOo0o.OooO00o(this.Oooo0, this.OooOooo, this.OooOooO, this.OooOo0);
                this.Oooo0OO = true;
                C3810OooO0o0 c3810OooO0o0OooO0OO = this.OooOOoo.OooO0OO();
                OooOO0O(c3810OooO0o0OooO0OO.size() + 1);
                this.OooOo.OooO0Oo(this, this.OooOooO, this.Oooo0oO);
                for (C3809OooO0Oo c3809OooO0Oo : c3810OooO0o0OooO0OO) {
                    c3809OooO0Oo.OooO0O0.execute(new OooO0O0(c3809OooO0Oo.OooO00o));
                }
                OooO();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean OooOOo0() {
        return this.Oooo00o;
    }

    public synchronized void OooOOoo(InterfaceC5624zm interfaceC5624zm) {
        try {
            this.OooOo00.OooO0OO();
            this.OooOOoo.OooO0o0(interfaceC5624zm);
            if (this.OooOOoo.isEmpty()) {
                OooO0oo();
                if (this.Oooo0OO || this.Oooo0o) {
                    if (this.OooOoo.get() == 0) {
                        OooOOo();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void OooOo00(RunnableC3459oOO0000<R> runnableC3459oOO0000) {
        try {
            this.Oooo0oo = runnableC3459oOO0000;
            (runnableC3459oOO0000.Oooo00o() ? this.OooOoO0 : OooOO0()).execute(runnableC3459oOO0000);
        } catch (Throwable th) {
            throw th;
        }
    }

    @PH
    public C3808oOo0o00(ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO2, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO3, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO4, InterfaceC3789oOo00Oo interfaceC3789oOo00Oo, C3799oOo00oo.OooO00o oooO00o, C0447Ag.OooO00o<C3808oOo0o00<?>> oooO00o2, OooO0OO oooO0OO) {
        this.OooOOoo = new C3810OooO0o0();
        this.OooOo00 = AbstractC2079lv.OooO00o();
        this.OooOoo = new AtomicInteger();
        this.OooOoO0 = executorServiceC4317oo0o0OOO;
        this.OooOoO = executorServiceC4317oo0o0OOO2;
        this.OooOoOO = executorServiceC4317oo0o0OOO3;
        this.OooOoo0 = executorServiceC4317oo0o0OOO4;
        this.OooOo = interfaceC3789oOo00Oo;
        this.OooOo0 = oooO00o;
        this.OooOo0O = oooO00o2;
        this.OooOo0o = oooO0OO;
    }
}
