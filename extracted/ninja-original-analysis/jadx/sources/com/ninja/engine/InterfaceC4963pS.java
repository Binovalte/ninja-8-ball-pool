package com.ninja.engine;

import android.os.IBinder;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.pS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.servertransaction.ClientTransaction")
public interface InterfaceC4963pS {
    @InterfaceC2644o0O0OoOo
    List<Object> mActivityCallbacks();

    @InterfaceC2644o0O0OoOo
    IBinder mActivityToken();

    @InterfaceC2644o0O0OoOo
    Object mLifecycleStateRequest();
}
