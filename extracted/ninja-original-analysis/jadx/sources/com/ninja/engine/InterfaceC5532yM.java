package com.ninja.engine;

import android.content.Intent;

/* JADX INFO: renamed from: com.ninja.engine.yM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.job.JobWorkItem")
public interface InterfaceC5532yM {
    @InterfaceC4258oo0OOoo
    InterfaceC5532yM _new(Intent intent);

    @InterfaceC2653o0O0o00O
    Intent getIntent();

    @InterfaceC2644o0O0OoOo
    int mDeliveryCount();

    @InterfaceC2644o0O0OoOo
    Object mGrants();

    @InterfaceC2644o0O0OoOo
    int mWorkId();
}
