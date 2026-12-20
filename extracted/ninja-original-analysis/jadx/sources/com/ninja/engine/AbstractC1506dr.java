package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.dr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public abstract class AbstractC1506dr {

    @InterfaceC0711Ka
    public C0668Iq OooO0OO;
    public boolean OooO00o = false;
    public boolean OooO0O0 = false;
    public RectF OooO0Oo = new RectF();
    public final Path OooO0o0 = new Path();

    @InterfaceC1485da
    public static AbstractC1506dr OooO00o(@InterfaceC1485da View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            return new C1712gr(view);
        }
        return i >= 22 ? new C1640fr(view) : new C1582er();
    }

    public void OooO(@InterfaceC1485da View view, boolean z) {
        this.OooO0O0 = z;
        OooO0O0(view);
    }

    public abstract void OooO0O0(@InterfaceC1485da View view);

    public boolean OooO0OO() {
        return this.OooO00o;
    }

    public final boolean OooO0Oo() {
        RectF rectF = this.OooO0Oo;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    public void OooO0o(@InterfaceC1485da View view, @InterfaceC1485da RectF rectF) {
        this.OooO0Oo = rectF;
        OooOO0O();
        OooO0O0(view);
    }

    public void OooO0o0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da C2906o0o00ooO.OooO00o oooO00o) {
        if (!OooOO0() || this.OooO0o0.isEmpty()) {
            oooO00o.OooO00o(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.OooO0o0);
        oooO00o.OooO00o(canvas);
        canvas.restore();
    }

    public void OooO0oO(@InterfaceC1485da View view, @InterfaceC1485da C0668Iq c0668Iq) {
        this.OooO0OO = c0668Iq;
        OooOO0O();
        OooO0O0(view);
    }

    public void OooO0oo(@InterfaceC1485da View view, boolean z) {
        if (z != this.OooO00o) {
            this.OooO00o = z;
            OooO0O0(view);
        }
    }

    public abstract boolean OooOO0();

    public final void OooOO0O() {
        if (!OooO0Oo() || this.OooO0OO == null) {
            return;
        }
        C0703Jq.OooOO0O().OooO0Oo(this.OooO0OO, 1.0f, this.OooO0Oo, this.OooO0o0);
    }
}
