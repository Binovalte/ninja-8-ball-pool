package com.ninja.engine;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.o00oo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C2549o00oo0Oo extends Yx {
    public static volatile C2549o00oo0Oo OooO0OO;

    @InterfaceC1485da
    public static final Executor OooO0Oo = new Executor() { // from class: com.ninja.engine.o00oo0O0
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C2549o00oo0Oo.OooOO0(runnable);
        }
    };

    @InterfaceC1485da
    public static final Executor OooO0o0 = new Executor() { // from class: com.ninja.engine.o00oo0O
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C2549o00oo0Oo.OooOO0O(runnable);
        }
    };

    @InterfaceC1485da
    public Yx OooO00o;

    @InterfaceC1485da
    public final Yx OooO0O0;

    public C2549o00oo0Oo() {
        C3488oOO00ooO c3488oOO00ooO = new C3488oOO00ooO();
        this.OooO0O0 = c3488oOO00ooO;
        this.OooO00o = c3488oOO00ooO;
    }

    @InterfaceC1485da
    public static Executor OooO() {
        return OooO0Oo;
    }

    @InterfaceC1485da
    public static Executor OooO0oO() {
        return OooO0o0;
    }

    @InterfaceC1485da
    public static C2549o00oo0Oo OooO0oo() {
        if (OooO0OO != null) {
            return OooO0OO;
        }
        synchronized (C2549o00oo0Oo.class) {
            try {
                if (OooO0OO == null) {
                    OooO0OO = new C2549o00oo0Oo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return OooO0OO;
    }

    public static /* synthetic */ void OooOO0(Runnable runnable) {
        OooO0oo().OooO0Oo(runnable);
    }

    public static /* synthetic */ void OooOO0O(Runnable runnable) {
        OooO0oo().OooO00o(runnable);
    }

    @Override // com.ninja.engine.Yx
    public void OooO00o(@InterfaceC1485da Runnable runnable) {
        this.OooO00o.OooO00o(runnable);
    }

    @Override // com.ninja.engine.Yx
    public boolean OooO0OO() {
        return this.OooO00o.OooO0OO();
    }

    @Override // com.ninja.engine.Yx
    public void OooO0Oo(@InterfaceC1485da Runnable runnable) {
        this.OooO00o.OooO0Oo(runnable);
    }

    public void OooOO0o(@InterfaceC0711Ka Yx yx) {
        if (yx == null) {
            yx = this.OooO0O0;
        }
        this.OooO00o = yx;
    }
}
