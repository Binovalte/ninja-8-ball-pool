package com.ninja.engine;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3847oOoOOOo {

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOOo$OooO00o */
    public static class OooO00o implements Executor {
        public final Handler OooOOoo;

        public OooO00o(@InterfaceC1485da Handler handler) {
            this.OooOOoo = (Handler) C1827ih.OooOO0o(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@InterfaceC1485da Runnable runnable) {
            if (this.OooOOoo.post((Runnable) C1827ih.OooOO0o(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.OooOOoo + " is shutting down");
        }
    }

    @InterfaceC1485da
    public static Executor OooO00o(@InterfaceC1485da Handler handler) {
        return new OooO00o(handler);
    }
}
