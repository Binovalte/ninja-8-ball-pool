package com.ninja.engine;

import android.content.ContentResolver;
import android.provider.Settings;

/* JADX INFO: renamed from: com.ninja.engine.o00O0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2400o00O0oo {
    public static float OooO00o = 1.0f;

    @PH
    public static void OooO0O0(float f) {
        OooO00o = f;
    }

    public float OooO00o(@InterfaceC1485da ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }
}
