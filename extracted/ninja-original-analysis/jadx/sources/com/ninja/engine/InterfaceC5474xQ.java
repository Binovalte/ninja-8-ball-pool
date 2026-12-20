package com.ninja.engine;

import android.content.IIntentReceiver;
import android.content.Intent;
import android.os.Bundle;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.xQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0(IIntentReceiver.Stub.DESCRIPTOR)
public interface InterfaceC5474xQ {
    @InterfaceC2654o0O0o00o
    Method _check_performReceive(Intent intent, int i, String str, Bundle bundle, boolean z, boolean z2, int i2);

    Void performReceive(Intent intent, int i, String str, Bundle bundle, boolean z, boolean z2, int i2);
}
