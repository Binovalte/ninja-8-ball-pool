package com.ninja.engine;

import android.content.BroadcastReceiver;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.BroadcastReceiver")
public interface G8 {
    @InterfaceC2654o0O0o00o
    Method _check_getPendingResult();

    @InterfaceC2654o0O0o00o
    Method _check_setPendingResult(@InterfaceC2663o0O0oO0("android.content.BroadcastReceiver$PendingResult") Object obj);

    BroadcastReceiver.PendingResult getPendingResult();

    Void setPendingResult(@InterfaceC2663o0O0oO0("android.content.BroadcastReceiver$PendingResult") Object obj);
}
