package com.ninja.engine;

import android.os.IBinder;
import android.os.PersistableBundle;

/* JADX INFO: renamed from: com.ninja.engine.zL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.job.JobParameters")
public interface InterfaceC5601zL {
    @InterfaceC2644o0O0OoOo
    IBinder callback();

    @InterfaceC2644o0O0OoOo
    PersistableBundle extras();

    @InterfaceC2644o0O0OoOo
    int jobId();
}
