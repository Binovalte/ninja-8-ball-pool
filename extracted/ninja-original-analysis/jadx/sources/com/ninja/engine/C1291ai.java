package com.ninja.engine;

import android.content.Context;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.ninja.engine.ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC4821oooOooO0(name = "Profiling")
public final class C1291ai {

    @InterfaceC1993ka
    public static final String OooO00o = "KEY_DURATION_MS";

    @InterfaceC1993ka
    public static final String OooO0O0 = "KEY_SAMPLING_INTERVAL_BYTES";

    @InterfaceC1993ka
    public static final String OooO0OO = "KEY_TRACK_JAVA_ALLOCATIONS";

    @InterfaceC1993ka
    public static final String OooO0Oo = "KEY_FREQUENCY_HZ";

    @InterfaceC1993ka
    public static final String OooO0o = "KEY_BUFFER_FILL_POLICY";

    @InterfaceC1993ka
    public static final String OooO0o0 = "KEY_SIZE_KB";
    public static final int OooO0oO = 1;
    public static final int OooO0oo = 2;

    /* JADX INFO: renamed from: com.ninja.engine.ai$OooO00o */
    @InterfaceC3445oO0oooO0(c = "androidx.core.os.Profiling$registerForAllProfilingResults$1", f = "Profiling.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC0950Ph<? super ProfilingResult>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ Context OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.ai$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0080OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
            public final /* synthetic */ Consumer<ProfilingResult> OooOo0;
            public final /* synthetic */ ProfilingManager OooOo00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0080OooO00o(ProfilingManager profilingManager, Consumer<ProfilingResult> consumer) {
                super(0);
                this.OooOo00 = profilingManager;
                this.OooOo0 = consumer;
            }

            public final void OooO0OO() {
                this.OooOo00.unregisterForAllProfilingResults(this.OooOo0);
            }

            @Override // com.ninja.engine.InterfaceC4236oo0OO00o
            public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
                OooO0OO();
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Context context, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = context;
        }

        public static final void OooooO0(InterfaceC0950Ph interfaceC0950Ph, ProfilingResult profilingResult) {
            C4897ooooo0.OooOOOO(profilingResult, "result");
            interfaceC0950Ph.Oooo0oo(profilingResult);
        }

        public static final void OooooOo(Runnable runnable) {
            runnable.run();
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(Object obj, InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoO0, interfaceC3787oOo00OOO);
            oooO00o.OooOo = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        public final Object Oooo00O(Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                final InterfaceC0950Ph interfaceC0950Ph = (InterfaceC0950Ph) this.OooOo;
                Consumer consumer = new Consumer() { // from class: com.ninja.engine.Yh
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        C1291ai.OooO00o.OooooO0(interfaceC0950Ph, (ProfilingResult) obj2);
                    }
                };
                ProfilingManager profilingManager = (ProfilingManager) this.OooOoO0.getSystemService(ProfilingManager.class);
                profilingManager.registerForAllProfilingResults(new Executor() { // from class: com.ninja.engine.Zh
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        C1291ai.OooO00o.OooooOo(runnable);
                    }
                }, consumer);
                C0080OooO00o c0080OooO00o = new C0080OooO00o(profilingManager, consumer);
                this.OooOo0o = 1;
                if (C0805Nh.OooO00o(interfaceC0950Ph, c0080OooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        /* JADX INFO: renamed from: OoooOoo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(InterfaceC0950Ph<? super ProfilingResult> interfaceC0950Ph, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC0950Ph, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    @InterfaceC1300am(api = 35)
    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<ProfilingResult> OooO00o(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        return C4081oo00O00o.OooOOoo(new OooO00o(context, null));
    }

    @InterfaceC1300am(api = 35)
    public static final void OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka Executor executor, @InterfaceC1993ka Consumer<ProfilingResult> consumer) {
        C4897ooooo0.OooOOOo(context, "context");
        C4897ooooo0.OooOOOo(executor, "executor");
        C4897ooooo0.OooOOOo(consumer, "listener");
        ((ProfilingManager) context.getSystemService(ProfilingManager.class)).registerForAllProfilingResults(executor, consumer);
    }

    @InterfaceC1300am(api = 35)
    public static final void OooO0OO(@InterfaceC1993ka Context context, @InterfaceC1993ka C1356bi c1356bi, @InterfaceC0687Ja Executor executor, @InterfaceC0687Ja Consumer<ProfilingResult> consumer) {
        C4897ooooo0.OooOOOo(context, "context");
        C4897ooooo0.OooOOOo(c1356bi, "profilingRequest");
        ((ProfilingManager) context.getSystemService(ProfilingManager.class)).requestProfiling(c1356bi.OooO0OO(), c1356bi.OooO0O0(), c1356bi.OooO0Oo(), c1356bi.OooO00o(), executor, consumer);
    }

    @InterfaceC1300am(api = 35)
    public static final void OooO0Oo(@InterfaceC1993ka Context context, @InterfaceC1993ka Consumer<ProfilingResult> consumer) {
        C4897ooooo0.OooOOOo(context, "context");
        C4897ooooo0.OooOOOo(consumer, "listener");
        ((ProfilingManager) context.getSystemService(ProfilingManager.class)).unregisterForAllProfilingResults(consumer);
    }
}
