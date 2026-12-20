package com.ninja.engine;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: com.ninja.engine.oOOoOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3710oOOoOOO {
    public final EdgeEffect OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oOOoOOO$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        private OooO00o() {
        }

        public static void OooO00o(EdgeEffect edgeEffect, float f, float f2) {
            edgeEffect.onPull(f, f2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOoOOO$OooO0O0 */
    @InterfaceC1300am(31)
    public static class OooO0O0 {
        private OooO0O0() {
        }

        public static EdgeEffect OooO00o(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        public static float OooO0O0(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return 0.0f;
            }
        }

        public static float OooO0OO(EdgeEffect edgeEffect, float f, float f2) {
            try {
                return edgeEffect.onPullDistance(f, f2);
            } catch (Throwable unused) {
                edgeEffect.onPull(f, f2);
                return 0.0f;
            }
        }
    }

    @Deprecated
    public C3710oOOoOOO(Context context) {
        this.OooO00o = new EdgeEffect(context);
    }

    @InterfaceC1485da
    public static EdgeEffect OooO00o(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? OooO0O0.OooO00o(context, attributeSet) : new EdgeEffect(context);
    }

    public static float OooO0Oo(@InterfaceC1485da EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return OooO0O0.OooO0O0(edgeEffect);
        }
        return 0.0f;
    }

    public static void OooO0oO(@InterfaceC1485da EdgeEffect edgeEffect, float f, float f2) {
        OooO00o.OooO00o(edgeEffect, f, f2);
    }

    public static float OooOO0(@InterfaceC1485da EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return OooO0O0.OooO0OO(edgeEffect, f, f2);
        }
        OooO0oO(edgeEffect, f, f2);
        return f;
    }

    @Deprecated
    public boolean OooO(float f, float f2) {
        OooO0oO(this.OooO00o, f, f2);
        return true;
    }

    @Deprecated
    public boolean OooO0O0(Canvas canvas) {
        return this.OooO00o.draw(canvas);
    }

    @Deprecated
    public void OooO0OO() {
        this.OooO00o.finish();
    }

    @Deprecated
    public boolean OooO0o(int i) {
        this.OooO00o.onAbsorb(i);
        return true;
    }

    @Deprecated
    public boolean OooO0o0() {
        return this.OooO00o.isFinished();
    }

    @Deprecated
    public boolean OooO0oo(float f) {
        this.OooO00o.onPull(f);
        return true;
    }

    @Deprecated
    public boolean OooOO0O() {
        this.OooO00o.onRelease();
        return this.OooO00o.isFinished();
    }

    @Deprecated
    public void OooOO0o(int i, int i2) {
        this.OooO00o.setSize(i, i2);
    }
}
