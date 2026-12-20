package com.ninja.engine;

import android.app.Notification;
import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.Notification$Builder")
public interface InterfaceC5181sk {
    @InterfaceC2654o0O0o00o
    Method _check_rebuild(Context context, Notification notification);

    Notification rebuild(Context context, Notification notification);
}
