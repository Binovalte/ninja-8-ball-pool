package com.ninja.engine;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC5260u0 implements Executor {
    public final Handler OooOOoo = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.OooOOoo.post(runnable);
    }
}
