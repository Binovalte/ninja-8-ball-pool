package com.ninja.engine;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.Activity")
public interface AL {
    @InterfaceC2644o0O0OoOo
    ActivityInfo mActivityInfo();

    @InterfaceC2644o0O0OoOo
    String mEmbeddedID();

    @InterfaceC2644o0O0OoOo
    boolean mFinished();

    @InterfaceC2644o0O0OoOo
    Activity mParent();

    @InterfaceC2644o0O0OoOo
    int mResultCode();

    @InterfaceC2644o0O0OoOo
    Intent mResultData();

    @InterfaceC2644o0O0OoOo
    IBinder mToken();

    @InterfaceC2653o0O0o00O
    void onActivityResult(int i, int i2, Intent intent);
}
