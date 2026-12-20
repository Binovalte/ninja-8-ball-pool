package com.ninja.engine;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.oOo00OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3784oOo00OO implements InterfaceC3789oOo00Oo, T5.OooO00o, C3799oOo00oo.OooO00o {
    public static final int OooOO0 = 150;
    public final C4776oooOOO OooO00o;
    public final C3797oOo00oO OooO0O0;
    public final T5 OooO0OO;
    public final OooO0O0 OooO0Oo;
    public final OooO0OO OooO0o;
    public final C0662Im OooO0o0;
    public final OooO00o OooO0oO;
    public final C2294o000OO0o OooO0oo;
    public static final String OooO = "Engine";
    public static final boolean OooOO0O = Log.isLoggable(OooO, 2);

    /* JADX INFO: renamed from: com.ninja.engine.oOo00OO$OooO00o */
    @PH
    public static class OooO00o {
        public final RunnableC3459oOO0000.InterfaceC3461OooO0o0 OooO00o;
        public final C0447Ag.OooO00o<RunnableC3459oOO0000<?>> OooO0O0 = C3899oOoo00.OooO0o0(150, new C0110OooO00o());
        public int OooO0OO;

        /* JADX INFO: renamed from: com.ninja.engine.oOo00OO$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0110OooO00o implements C3899oOoo00.InterfaceC3900OooO0Oo<RunnableC3459oOO0000<?>> {
            public C0110OooO00o() {
            }

            @Override // com.ninja.engine.C3899oOoo00.InterfaceC3900OooO0Oo
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public RunnableC3459oOO0000<?> OooO00o() {
                OooO00o oooO00o = OooO00o.this;
                return new RunnableC3459oOO0000<>(oooO00o.OooO00o, oooO00o.OooO0O0);
            }
        }

        public OooO00o(RunnableC3459oOO0000.InterfaceC3461OooO0o0 interfaceC3461OooO0o0) {
            this.OooO00o = interfaceC3461OooO0o0;
        }

        public <R> RunnableC3459oOO0000<R> OooO00o(com.bumptech.glide.OooO0OO oooO0OO, Object obj, C3793oOo00o c3793oOo00o, InterfaceC4889ooooOoO interfaceC4889ooooOoO, int i, int i2, Class<?> cls, Class<R> cls2, EnumC0594Gh enumC0594Gh, AbstractC3541oOO0oo0o abstractC3541oOO0oo0o, Map<Class<?>, EA<?>> map, boolean z, boolean z2, boolean z3, C0466Bc c0466Bc, RunnableC3459oOO0000.OooO0O0<R> oooO0O0) {
            RunnableC3459oOO0000 runnableC3459oOO0000 = (RunnableC3459oOO0000) C1760hh.OooO0o0(this.OooO0O0.OooO0O0());
            int i3 = this.OooO0OO;
            this.OooO0OO = i3 + 1;
            return runnableC3459oOO0000.OooOOo(oooO0OO, obj, c3793oOo00o, interfaceC4889ooooOoO, i, i2, cls, cls2, enumC0594Gh, abstractC3541oOO0oo0o, map, z, z2, z3, c0466Bc, oooO0O0, i3);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo00OO$OooO0O0 */
    @PH
    public static class OooO0O0 {
        public final ExecutorServiceC4317oo0o0OOO OooO00o;
        public final ExecutorServiceC4317oo0o0OOO OooO0O0;
        public final ExecutorServiceC4317oo0o0OOO OooO0OO;
        public final ExecutorServiceC4317oo0o0OOO OooO0Oo;
        public final C3799oOo00oo.OooO00o OooO0o;
        public final InterfaceC3789oOo00Oo OooO0o0;
        public final C0447Ag.OooO00o<C3808oOo0o00<?>> OooO0oO = C3899oOoo00.OooO0o0(150, new OooO00o());

        /* JADX INFO: renamed from: com.ninja.engine.oOo00OO$OooO0O0$OooO00o */
        public class OooO00o implements C3899oOoo00.InterfaceC3900OooO0Oo<C3808oOo0o00<?>> {
            public OooO00o() {
            }

            @Override // com.ninja.engine.C3899oOoo00.InterfaceC3900OooO0Oo
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C3808oOo0o00<?> OooO00o() {
                OooO0O0 oooO0O0 = OooO0O0.this;
                return new C3808oOo0o00<>(oooO0O0.OooO00o, oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0Oo, oooO0O0.OooO0o0, oooO0O0.OooO0o, oooO0O0.OooO0oO);
            }
        }

        public OooO0O0(ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO2, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO3, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO4, InterfaceC3789oOo00Oo interfaceC3789oOo00Oo, C3799oOo00oo.OooO00o oooO00o) {
            this.OooO00o = executorServiceC4317oo0o0OOO;
            this.OooO0O0 = executorServiceC4317oo0o0OOO2;
            this.OooO0OO = executorServiceC4317oo0o0OOO3;
            this.OooO0Oo = executorServiceC4317oo0o0OOO4;
            this.OooO0o0 = interfaceC3789oOo00Oo;
            this.OooO0o = oooO00o;
        }

        public <R> C3808oOo0o00<R> OooO00o(InterfaceC4889ooooOoO interfaceC4889ooooOoO, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((C3808oOo0o00) C1760hh.OooO0o0(this.OooO0oO.OooO0O0())).OooOO0o(interfaceC4889ooooOoO, z, z2, z3, z4);
        }

        @PH
        public void OooO0O0() {
            C3852oOoOOo00.OooO0OO(this.OooO00o);
            C3852oOoOOo00.OooO0OO(this.OooO0O0);
            C3852oOoOOo00.OooO0OO(this.OooO0OO);
            C3852oOoOOo00.OooO0OO(this.OooO0Oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo00OO$OooO0OO */
    public static class OooO0OO implements RunnableC3459oOO0000.InterfaceC3461OooO0o0 {
        public final InterfaceC3538oOO0oo0.OooO00o OooO00o;
        public volatile InterfaceC3538oOO0oo0 OooO0O0;

        public OooO0OO(InterfaceC3538oOO0oo0.OooO00o oooO00o) {
            this.OooO00o = oooO00o;
        }

        @Override // com.ninja.engine.RunnableC3459oOO0000.InterfaceC3461OooO0o0
        public InterfaceC3538oOO0oo0 OooO00o() {
            if (this.OooO0O0 == null) {
                synchronized (this) {
                    try {
                        if (this.OooO0O0 == null) {
                            this.OooO0O0 = this.OooO00o.OooO00o();
                        }
                        if (this.OooO0O0 == null) {
                            this.OooO0O0 = new C3540oOO0oo0O();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.OooO0O0;
        }

        @PH
        public synchronized void OooO0O0() {
            if (this.OooO0O0 == null) {
                return;
            }
            this.OooO0O0.clear();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo00OO$OooO0Oo, reason: case insensitive filesystem */
    public class C3785OooO0Oo {
        public final C3808oOo0o00<?> OooO00o;
        public final InterfaceC5624zm OooO0O0;

        public C3785OooO0Oo(InterfaceC5624zm interfaceC5624zm, C3808oOo0o00<?> c3808oOo0o00) {
            this.OooO0O0 = interfaceC5624zm;
            this.OooO00o = c3808oOo0o00;
        }

        public void OooO00o() {
            synchronized (C3784oOo00OO.this) {
                this.OooO00o.OooOOoo(this.OooO0O0);
            }
        }
    }

    @PH
    public C3784oOo00OO(T5 t5, InterfaceC3538oOO0oo0.OooO00o oooO00o, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO2, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO3, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO4, C4776oooOOO c4776oooOOO, C3797oOo00oO c3797oOo00oO, C2294o000OO0o c2294o000OO0o, OooO0O0 oooO0O0, OooO00o oooO00o2, C0662Im c0662Im, boolean z) {
        this.OooO0OO = t5;
        OooO0OO oooO0OO = new OooO0OO(oooO00o);
        this.OooO0o = oooO0OO;
        C2294o000OO0o c2294o000OO0o2 = c2294o000OO0o == null ? new C2294o000OO0o(z) : c2294o000OO0o;
        this.OooO0oo = c2294o000OO0o2;
        c2294o000OO0o2.OooO0oO(this);
        this.OooO0O0 = c3797oOo00oO == null ? new C3797oOo00oO() : c3797oOo00oO;
        this.OooO00o = c4776oooOOO == null ? new C4776oooOOO() : c4776oooOOO;
        this.OooO0Oo = oooO0O0 == null ? new OooO0O0(executorServiceC4317oo0o0OOO, executorServiceC4317oo0o0OOO2, executorServiceC4317oo0o0OOO3, executorServiceC4317oo0o0OOO4, this, this) : oooO0O0;
        this.OooO0oO = oooO00o2 == null ? new OooO00o(oooO0OO) : oooO00o2;
        this.OooO0o0 = c0662Im == null ? new C0662Im() : c0662Im;
        t5.OooO0oO(this);
    }

    public static void OooOO0O(String str, long j, InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(C4699ooo00O0.OooO00o(j));
        sb.append("ms, key: ");
        sb.append(interfaceC4889ooooOoO);
    }

    public final C3799oOo00oo<?> OooO(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        C3799oOo00oo<?> c3799oOo00ooOooO0o = OooO0o(interfaceC4889ooooOoO);
        if (c3799oOo00ooOooO0o != null) {
            c3799oOo00ooOooO0o.OooO0Oo();
            this.OooO0oo.OooO00o(interfaceC4889ooooOoO, c3799oOo00ooOooO0o);
        }
        return c3799oOo00ooOooO0o;
    }

    @Override // com.ninja.engine.C3799oOo00oo.OooO00o
    public void OooO00o(InterfaceC4889ooooOoO interfaceC4889ooooOoO, C3799oOo00oo<?> c3799oOo00oo) {
        this.OooO0oo.OooO0Oo(interfaceC4889ooooOoO);
        if (c3799oOo00oo.OooO0o()) {
            this.OooO0OO.OooO0o(interfaceC4889ooooOoO, c3799oOo00oo);
        } else {
            this.OooO0o0.OooO00o(c3799oOo00oo, false);
        }
    }

    @Override // com.ninja.engine.T5.OooO00o
    public void OooO0O0(@InterfaceC1485da InterfaceC5371vm<?> interfaceC5371vm) {
        this.OooO0o0.OooO00o(interfaceC5371vm, true);
    }

    @Override // com.ninja.engine.InterfaceC3789oOo00Oo
    public synchronized void OooO0OO(C3808oOo0o00<?> c3808oOo0o00, InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        this.OooO00o.OooO0o0(interfaceC4889ooooOoO, c3808oOo0o00);
    }

    @Override // com.ninja.engine.InterfaceC3789oOo00Oo
    public synchronized void OooO0Oo(C3808oOo0o00<?> c3808oOo0o00, InterfaceC4889ooooOoO interfaceC4889ooooOoO, C3799oOo00oo<?> c3799oOo00oo) {
        if (c3799oOo00oo != null) {
            try {
                if (c3799oOo00oo.OooO0o()) {
                    this.OooO0oo.OooO00o(interfaceC4889ooooOoO, c3799oOo00oo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.OooO00o.OooO0o0(interfaceC4889ooooOoO, c3808oOo0o00);
    }

    public final C3799oOo00oo<?> OooO0o(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        InterfaceC5371vm<?> interfaceC5371vmOooO0oo = this.OooO0OO.OooO0oo(interfaceC4889ooooOoO);
        if (interfaceC5371vmOooO0oo == null) {
            return null;
        }
        return interfaceC5371vmOooO0oo instanceof C3799oOo00oo ? (C3799oOo00oo) interfaceC5371vmOooO0oo : new C3799oOo00oo<>(interfaceC5371vmOooO0oo, true, true, interfaceC4889ooooOoO, this);
    }

    public void OooO0o0() {
        this.OooO0o.OooO00o().clear();
    }

    public <R> C3785OooO0Oo OooO0oO(com.bumptech.glide.OooO0OO oooO0OO, Object obj, InterfaceC4889ooooOoO interfaceC4889ooooOoO, int i, int i2, Class<?> cls, Class<R> cls2, EnumC0594Gh enumC0594Gh, AbstractC3541oOO0oo0o abstractC3541oOO0oo0o, Map<Class<?>, EA<?>> map, boolean z, boolean z2, C0466Bc c0466Bc, boolean z3, boolean z4, boolean z5, boolean z6, InterfaceC5624zm interfaceC5624zm, Executor executor) {
        long jOooO0O0 = OooOO0O ? C4699ooo00O0.OooO0O0() : 0L;
        C3793oOo00o c3793oOo00oOooO00o = this.OooO0O0.OooO00o(obj, interfaceC4889ooooOoO, i, i2, map, cls, cls2, c0466Bc);
        synchronized (this) {
            try {
                C3799oOo00oo<?> c3799oOo00ooOooOO0 = OooOO0(c3793oOo00oOooO00o, z3, jOooO0O0);
                if (c3799oOo00ooOooOO0 == null) {
                    return OooOOO(oooO0OO, obj, interfaceC4889ooooOoO, i, i2, cls, cls2, enumC0594Gh, abstractC3541oOO0oo0o, map, z, z2, c0466Bc, z3, z4, z5, z6, interfaceC5624zm, executor, c3793oOo00oOooO00o, jOooO0O0);
                }
                interfaceC5624zm.OooO0O0(c3799oOo00ooOooOO0, EnumC3413oO0oOo.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0711Ka
    public final C3799oOo00oo<?> OooO0oo(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        C3799oOo00oo<?> c3799oOo00ooOooO0o0 = this.OooO0oo.OooO0o0(interfaceC4889ooooOoO);
        if (c3799oOo00ooOooO0o0 != null) {
            c3799oOo00ooOooO0o0.OooO0Oo();
        }
        return c3799oOo00ooOooO0o0;
    }

    @InterfaceC0711Ka
    public final C3799oOo00oo<?> OooOO0(C3793oOo00o c3793oOo00o, boolean z, long j) {
        if (!z) {
            return null;
        }
        C3799oOo00oo<?> c3799oOo00ooOooO0oo = OooO0oo(c3793oOo00o);
        if (c3799oOo00ooOooO0oo != null) {
            if (OooOO0O) {
                OooOO0O("Loaded resource from active resources", j, c3793oOo00o);
            }
            return c3799oOo00ooOooO0oo;
        }
        C3799oOo00oo<?> c3799oOo00ooOooO = OooO(c3793oOo00o);
        if (c3799oOo00ooOooO == null) {
            return null;
        }
        if (OooOO0O) {
            OooOO0O("Loaded resource from cache", j, c3793oOo00o);
        }
        return c3799oOo00ooOooO;
    }

    public void OooOO0o(InterfaceC5371vm<?> interfaceC5371vm) {
        if (!(interfaceC5371vm instanceof C3799oOo00oo)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C3799oOo00oo) interfaceC5371vm).OooO0oO();
    }

    public final <R> C3785OooO0Oo OooOOO(com.bumptech.glide.OooO0OO oooO0OO, Object obj, InterfaceC4889ooooOoO interfaceC4889ooooOoO, int i, int i2, Class<?> cls, Class<R> cls2, EnumC0594Gh enumC0594Gh, AbstractC3541oOO0oo0o abstractC3541oOO0oo0o, Map<Class<?>, EA<?>> map, boolean z, boolean z2, C0466Bc c0466Bc, boolean z3, boolean z4, boolean z5, boolean z6, InterfaceC5624zm interfaceC5624zm, Executor executor, C3793oOo00o c3793oOo00o, long j) {
        C3808oOo0o00<?> c3808oOo0o00OooO00o = this.OooO00o.OooO00o(c3793oOo00o, z6);
        if (c3808oOo0o00OooO00o != null) {
            c3808oOo0o00OooO00o.OooO00o(interfaceC5624zm, executor);
            if (OooOO0O) {
                OooOO0O("Added to existing load", j, c3793oOo00o);
            }
            return new C3785OooO0Oo(interfaceC5624zm, c3808oOo0o00OooO00o);
        }
        C3808oOo0o00<R> c3808oOo0o00OooO00o2 = this.OooO0Oo.OooO00o(c3793oOo00o, z3, z4, z5, z6);
        RunnableC3459oOO0000<R> runnableC3459oOO0000OooO00o = this.OooO0oO.OooO00o(oooO0OO, obj, c3793oOo00o, interfaceC4889ooooOoO, i, i2, cls, cls2, enumC0594Gh, abstractC3541oOO0oo0o, map, z, z2, z6, c0466Bc, c3808oOo0o00OooO00o2);
        this.OooO00o.OooO0Oo(c3793oOo00o, c3808oOo0o00OooO00o2);
        c3808oOo0o00OooO00o2.OooO00o(interfaceC5624zm, executor);
        c3808oOo0o00OooO00o2.OooOo00(runnableC3459oOO0000OooO00o);
        if (OooOO0O) {
            OooOO0O("Started new load", j, c3793oOo00o);
        }
        return new C3785OooO0Oo(interfaceC5624zm, c3808oOo0o00OooO00o2);
    }

    @PH
    public void OooOOO0() {
        this.OooO0Oo.OooO0O0();
        this.OooO0o.OooO0O0();
        this.OooO0oo.OooO0oo();
    }

    public C3784oOo00OO(T5 t5, InterfaceC3538oOO0oo0.OooO00o oooO00o, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO2, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO3, ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO4, boolean z) {
        this(t5, oooO00o, executorServiceC4317oo0o0OOO, executorServiceC4317oo0o0OOO2, executorServiceC4317oo0o0OOO3, executorServiceC4317oo0o0OOO4, null, null, null, null, null, null, z);
    }
}
