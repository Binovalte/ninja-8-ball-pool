package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3919oOoo0OO {
    public static final float OooO00o = 0.5f;

    public static void OooO00o(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, float[] fArr) {
        if (f <= 0.5f) {
            fArr[0] = 1.0f - (f * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f * 2.0f) - 1.0f;
        }
    }
}
