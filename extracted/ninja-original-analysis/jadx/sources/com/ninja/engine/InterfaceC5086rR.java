package com.ninja.engine;

import android.content.Intent;
import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.rR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.IActivityManager")
public interface InterfaceC5086rR {
    @InterfaceC2654o0O0o00o
    Method _check_finishActivity(IBinder iBinder, int i, Intent intent, boolean z);

    Boolean finishActivity(IBinder iBinder, int i, Intent intent, boolean z);
}
