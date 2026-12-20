package com.ninja.engine;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.ninja.engine.Ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ThreadFactoryC0657Ih implements ThreadFactory {
    public final int OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.Ih$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ Runnable OooOOoo;

        public OooO00o(Runnable runnable) {
            this.OooOOoo = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Process.setThreadPriority(ThreadFactoryC0657Ih.this.OooO00o);
            } catch (Throwable unused) {
            }
            this.OooOOoo.run();
        }
    }

    public ThreadFactoryC0657Ih(int i) {
        this.OooO00o = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(new OooO00o(runnable));
    }
}
