package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1#2:191\n1855#3,2:192\n*S KotlinDebug\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n*L\n154#1:192,2\n*E\n"})
public final class C4228oo0O0oo {

    @InterfaceC1993ka
    public final Executor OooO00o;

    @InterfaceC1993ka
    public final InterfaceC4236oo0OO00o<C1736hE> OooO0O0;

    @InterfaceC1993ka
    public final Object OooO0OO;

    @InterfaceC4385oo0ooo("lock")
    public int OooO0Oo;

    @InterfaceC4385oo0ooo("lock")
    public boolean OooO0o;

    @InterfaceC4385oo0ooo("lock")
    public boolean OooO0o0;

    @InterfaceC4385oo0ooo("lock")
    @InterfaceC1993ka
    public final List<InterfaceC4236oo0OO00o<C1736hE>> OooO0oO;

    @InterfaceC1993ka
    public final Runnable OooO0oo;

    public C4228oo0O0oo(@InterfaceC1993ka Executor executor, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(executor, "executor");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "reportFullyDrawn");
        this.OooO00o = executor;
        this.OooO0O0 = interfaceC4236oo0OO00o;
        this.OooO0OO = new Object();
        this.OooO0oO = new ArrayList();
        this.OooO0oo = new Runnable() { // from class: com.ninja.engine.oo0O0oo0
            @Override // java.lang.Runnable
            public final void run() {
                C4228oo0O0oo.OooO(this.OooOOoo);
            }
        };
    }

    public static final void OooO(C4228oo0O0oo c4228oo0O0oo) {
        C4897ooooo0.OooOOOo(c4228oo0O0oo, "this$0");
        synchronized (c4228oo0O0oo.OooO0OO) {
            try {
                c4228oo0O0oo.OooO0o0 = false;
                if (c4228oo0O0oo.OooO0Oo == 0 && !c4228oo0O0oo.OooO0o) {
                    c4228oo0O0oo.OooO0O0.OooOO0O();
                    c4228oo0O0oo.OooO0Oo();
                }
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0O0(@InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        boolean z;
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "callback");
        synchronized (this.OooO0OO) {
            if (this.OooO0o) {
                z = true;
            } else {
                this.OooO0oO.add(interfaceC4236oo0OO00o);
                z = false;
            }
        }
        if (z) {
            interfaceC4236oo0OO00o.OooOO0O();
        }
    }

    public final void OooO0OO() {
        synchronized (this.OooO0OO) {
            try {
                if (!this.OooO0o) {
                    this.OooO0Oo++;
                }
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public final void OooO0Oo() {
        synchronized (this.OooO0OO) {
            try {
                this.OooO0o = true;
                Iterator<T> it = this.OooO0oO.iterator();
                while (it.hasNext()) {
                    ((InterfaceC4236oo0OO00o) it.next()).OooOO0O();
                }
                this.OooO0oO.clear();
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0o() {
        if (this.OooO0o0 || this.OooO0Oo != 0) {
            return;
        }
        this.OooO0o0 = true;
        this.OooO00o.execute(this.OooO0oo);
    }

    public final boolean OooO0o0() {
        boolean z;
        synchronized (this.OooO0OO) {
            z = this.OooO0o;
        }
        return z;
    }

    public final void OooO0oO(@InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "callback");
        synchronized (this.OooO0OO) {
            this.OooO0oO.remove(interfaceC4236oo0OO00o);
            C1736hE c1736hE = C1736hE.OooO00o;
        }
    }

    public final void OooO0oo() {
        int i;
        synchronized (this.OooO0OO) {
            try {
                if (!this.OooO0o && (i = this.OooO0Oo) > 0) {
                    this.OooO0Oo = i - 1;
                    OooO0o();
                }
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
