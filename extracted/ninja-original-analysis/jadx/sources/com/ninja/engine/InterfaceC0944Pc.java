package com.ninja.engine;

import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.Pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.Instrumentation")
public interface InterfaceC0944Pc {
    @InterfaceC2654o0O0o00o
    Method _check_execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, AL al, Intent intent, int i, Bundle bundle);

    Instrumentation.ActivityResult execStartActivity(Context context, IBinder iBinder, IBinder iBinder2, AL al, Intent intent, int i, Bundle bundle);
}
