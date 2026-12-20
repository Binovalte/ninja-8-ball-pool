package com.ninja.engine;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.app.ServiceStartArgs")
public interface UR {
    @InterfaceC4258oo0OOoo
    UR _new(boolean z, int i, int i2, Intent intent);

    @InterfaceC2644o0O0OoOo
    Intent args();

    @InterfaceC2644o0O0OoOo
    int flags();

    @InterfaceC2644o0O0OoOo
    int startId();

    @InterfaceC2644o0O0OoOo
    boolean taskRemoved();
}
