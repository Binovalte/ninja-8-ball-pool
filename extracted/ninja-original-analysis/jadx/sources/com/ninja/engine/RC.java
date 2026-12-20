package com.ninja.engine;

import android.app.IServiceConnection;
import android.content.ComponentName;
import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0(IServiceConnection.Stub.DESCRIPTOR)
public interface RC {
    @InterfaceC2654o0O0o00o
    Method _check_connected(ComponentName componentName, IBinder iBinder, boolean z);

    Void connected(ComponentName componentName, IBinder iBinder, boolean z);
}
