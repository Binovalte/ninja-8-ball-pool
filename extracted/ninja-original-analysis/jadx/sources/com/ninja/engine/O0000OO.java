package com.ninja.engine;

import android.os.IBinder;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.ActivityThread")
public interface O0000OO {
    @InterfaceC2654o0O0o00o
    Method _check_performNewIntents(IBinder iBinder, List list, boolean z);

    Void performNewIntents(IBinder iBinder, List list, boolean z);
}
