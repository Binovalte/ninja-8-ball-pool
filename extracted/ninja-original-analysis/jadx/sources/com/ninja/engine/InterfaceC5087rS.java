package com.ninja.engine;

import android.content.Intent;
import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.rS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.IActivityManager")
public interface InterfaceC5087rS {
    @InterfaceC2654o0O0o00o
    Method _check_finishActivity(IBinder iBinder, int i, Intent intent, int i2);

    Boolean finishActivity(IBinder iBinder, int i, Intent intent, int i2);
}
