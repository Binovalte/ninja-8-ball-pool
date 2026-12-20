package com.ninja.engine;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.uF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.location.LocationManager$GnssStatusListenerTransport")
public interface InterfaceC5275uF {
    @InterfaceC2654o0O0o00o
    Method _check_onSvStatusChanged(int i, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3, int i2, int i3, int i4, long[] jArr);

    Void onSvStatusChanged(int i, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3, int i2, int i3, int i4, long[] jArr);
}
