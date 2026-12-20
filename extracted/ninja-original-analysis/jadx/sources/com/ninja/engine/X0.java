package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class X0 {
    public final Path OooO00o = new Path();
    public final Path OooO0O0 = new Path();
    public final Path OooO0OO = new Path();
    public final C0703Jq OooO0Oo = C0703Jq.OooOO0O();
    public C0668Iq OooO0o0;

    public void OooO00o(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 23) {
            canvas.clipPath(this.OooO00o);
        } else {
            canvas.clipPath(this.OooO0O0);
            canvas.clipPath(this.OooO0OO, Region.Op.UNION);
        }
    }

    public void OooO0O0(float f, C0668Iq c0668Iq, C0668Iq c0668Iq2, RectF rectF, RectF rectF2, RectF rectF3, J1.C0674OooO0o0 c0674OooO0o0) {
        C0668Iq c0668IqOooOOo0 = BB.OooOOo0(c0668Iq, c0668Iq2, rectF, rectF3, c0674OooO0o0.OooO0Oo(), c0674OooO0o0.OooO0OO(), f);
        this.OooO0o0 = c0668IqOooOOo0;
        this.OooO0Oo.OooO0Oo(c0668IqOooOOo0, 1.0f, rectF2, this.OooO0O0);
        this.OooO0Oo.OooO0Oo(this.OooO0o0, 1.0f, rectF3, this.OooO0OO);
        if (Build.VERSION.SDK_INT >= 23) {
            this.OooO00o.op(this.OooO0O0, this.OooO0OO, Path.Op.UNION);
        }
    }

    public C0668Iq OooO0OO() {
        return this.OooO0o0;
    }

    public Path OooO0Oo() {
        return this.OooO00o;
    }
}
