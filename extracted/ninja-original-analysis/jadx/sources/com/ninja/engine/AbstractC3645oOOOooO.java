package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.ninja.engine.o0OO0OoO;

/* JADX INFO: renamed from: com.ninja.engine.oOOOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3645oOOOooO<S extends o0OO0OoO> {
    public S OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOooO$OooO00o */
    public static class OooO00o {

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public float OooO00o;

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public float OooO0O0;

        @InterfaceC3158oO0000O
        public int OooO0OO;

        @InterfaceC5553yi
        public int OooO0Oo;
    }

    public AbstractC3645oOOOooO(S s) {
        this.OooO00o = s;
    }

    public abstract void OooO00o(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect, @InterfaceC4054oo000OO(from = C3843oOoOOOO.OooOoO0, to = C3348oO0OooO0.OooO00o) float f, boolean z, boolean z2);

    public abstract void OooO0O0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2);

    public abstract void OooO0OO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC1485da OooO00o oooO00o, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i);

    public abstract void OooO0Oo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Paint paint, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, @InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2, @InterfaceC5553yi int i3);

    public abstract int OooO0o();

    public abstract int OooO0o0();

    public void OooO0oO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da Rect rect, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, boolean z, boolean z2) {
        this.OooO00o.OooO0o0();
        OooO00o(canvas, rect, f, z, z2);
    }
}
