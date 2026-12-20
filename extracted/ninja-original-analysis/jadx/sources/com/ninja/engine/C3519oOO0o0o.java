package com.ninja.engine;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ninja.engine.oOO0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3519oOO0o0o {
    public int OooO;
    public final Context OooO00o;
    public final InterfaceC3521oOO0o0oO OooO0O0;
    public final OooO0O0 OooO0OO;
    public final OooO00o OooO0Oo;
    public float OooO0o;

    @InterfaceC0711Ka
    public VelocityTracker OooO0o0;
    public int OooO0oO;
    public int OooO0oo;
    public final int[] OooOO0;

    /* JADX INFO: renamed from: com.ninja.engine.oOO0o0o$OooO00o */
    @PH
    public interface OooO00o {
        float OooO00o(VelocityTracker velocityTracker, MotionEvent motionEvent, int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0o0o$OooO0O0 */
    @PH
    public interface OooO0O0 {
        void OooO00o(Context context, int[] iArr, MotionEvent motionEvent, int i);
    }

    public C3519oOO0o0o(@InterfaceC1485da Context context, @InterfaceC1485da InterfaceC3521oOO0o0oO interfaceC3521oOO0o0oO) {
        this(context, interfaceC3521oOO0o0oO, new OooO0O0() { // from class: com.ninja.engine.ooooO0O0
            @Override // com.ninja.engine.C3519oOO0o0o.OooO0O0
            public final void OooO00o(Context context2, int[] iArr, MotionEvent motionEvent, int i) {
                C3519oOO0o0o.OooO0OO(context2, iArr, motionEvent, i);
            }
        }, new OooO00o() { // from class: com.ninja.engine.oOO0o0o0
            @Override // com.ninja.engine.C3519oOO0o0o.OooO00o
            public final float OooO00o(VelocityTracker velocityTracker, MotionEvent motionEvent, int i) {
                return C3519oOO0o0o.OooO0o(velocityTracker, motionEvent, i);
            }
        });
    }

    public static void OooO0OO(Context context, int[] iArr, MotionEvent motionEvent, int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = C2179nG.OooO(context, viewConfiguration, motionEvent.getDeviceId(), i, motionEvent.getSource());
        iArr[1] = C2179nG.OooO0oo(context, viewConfiguration, motionEvent.getDeviceId(), i, motionEvent.getSource());
    }

    public static float OooO0o(VelocityTracker velocityTracker, MotionEvent motionEvent, int i) {
        QF.OooO00o(velocityTracker, motionEvent);
        QF.OooO0OO(velocityTracker, 1000);
        return QF.OooO0o0(velocityTracker, i);
    }

    public final boolean OooO0Oo(MotionEvent motionEvent, int i) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.OooO0oo == source && this.OooO == deviceId && this.OooO0oO == i) {
            return false;
        }
        this.OooO0OO.OooO00o(this.OooO00o, this.OooOO0, motionEvent, i);
        this.OooO0oo = source;
        this.OooO = deviceId;
        this.OooO0oO = i;
        return true;
    }

    public final float OooO0o0(MotionEvent motionEvent, int i) {
        if (this.OooO0o0 == null) {
            this.OooO0o0 = VelocityTracker.obtain();
        }
        return this.OooO0Oo.OooO00o(this.OooO0o0, motionEvent, i);
    }

    public void OooO0oO(@InterfaceC1485da MotionEvent motionEvent, int i) {
        boolean zOooO0Oo = OooO0Oo(motionEvent, i);
        if (this.OooOO0[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.OooO0o0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.OooO0o0 = null;
                return;
            }
            return;
        }
        float fOooO0o0 = OooO0o0(motionEvent, i) * this.OooO0O0.OooO0O0();
        float fSignum = Math.signum(fOooO0o0);
        if (zOooO0Oo || (fSignum != Math.signum(this.OooO0o) && fSignum != 0.0f)) {
            this.OooO0O0.OooO0OO();
        }
        float fAbs = Math.abs(fOooO0o0);
        int[] iArr = this.OooOO0;
        if (fAbs < iArr[0]) {
            return;
        }
        int i2 = iArr[1];
        float fMax = Math.max(-i2, Math.min(fOooO0o0, i2));
        this.OooO0o = this.OooO0O0.OooO00o(fMax) ? fMax : 0.0f;
    }

    @PH
    public C3519oOO0o0o(Context context, InterfaceC3521oOO0o0oO interfaceC3521oOO0o0oO, OooO0O0 oooO0O0, OooO00o oooO00o) {
        this.OooO0oO = -1;
        this.OooO0oo = -1;
        this.OooO = -1;
        this.OooOO0 = new int[]{Integer.MAX_VALUE, 0};
        this.OooO00o = context;
        this.OooO0O0 = interfaceC3521oOO0o0oO;
        this.OooO0OO = oooO0O0;
        this.OooO0Oo = oooO00o;
    }
}
