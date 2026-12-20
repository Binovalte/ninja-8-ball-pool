package com.ninja.engine;

import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.nK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.os.Bundle")
public interface InterfaceC2183nK {
    @InterfaceC2654o0O0o00o
    Method _check_getIBinder(String str);

    @InterfaceC2654o0O0o00o
    Method _check_putIBinder(String str, IBinder iBinder);

    IBinder getIBinder(String str);

    Void putIBinder(String str, IBinder iBinder);
}
