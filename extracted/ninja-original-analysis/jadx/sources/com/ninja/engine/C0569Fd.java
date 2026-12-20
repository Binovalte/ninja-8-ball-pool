package com.ninja.engine;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: com.ninja.engine.Fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0569Fd {

    /* JADX INFO: renamed from: com.ninja.engine.Fd$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static Interpolator OooO00o(float f, float f2) {
            return new PathInterpolator(f, f2);
        }

        public static Interpolator OooO0O0(float f, float f2, float f3, float f4) {
            return new PathInterpolator(f, f2, f3, f4);
        }

        public static Interpolator OooO0OO(Path path) {
            return new PathInterpolator(path);
        }
    }

    @InterfaceC1485da
    public static Interpolator OooO00o(float f, float f2) {
        return OooO00o.OooO00o(f, f2);
    }

    @InterfaceC1485da
    public static Interpolator OooO0O0(float f, float f2, float f3, float f4) {
        return OooO00o.OooO0O0(f, f2, f3, f4);
    }

    @InterfaceC1485da
    public static Interpolator OooO0OO(@InterfaceC1485da Path path) {
        return OooO00o.OooO0OO(path);
    }
}
