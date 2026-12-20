package com.ninja.engine;

import android.app.PendingIntent;
import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.app.Notification")
public interface InterfaceC1686gb {
    @InterfaceC2654o0O0o00o
    Method _check_setLatestEventInfo(Context context, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent);

    Void setLatestEventInfo(Context context, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent);
}
