package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: renamed from: com.ninja.engine.Hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0619Hd extends O0<PointF> {

    @InterfaceC0711Ka
    public Path OooOOoo;
    public final O0<PointF> OooOo00;

    public C0619Hd(C1517e c1517e, O0<PointF> o0) {
        super(c1517e, o0.OooO0O0, o0.OooO0OO, o0.OooO0Oo, o0.OooO0o0, o0.OooO0o, o0.OooO0oO, o0.OooO0oo);
        this.OooOo00 = o0;
        OooO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void OooO() {
        T t;
        T t2;
        T t3 = this.OooO0OO;
        boolean z = (t3 == 0 || (t2 = this.OooO0O0) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.OooO0O0;
        if (t4 == 0 || (t = this.OooO0OO) == 0 || z) {
            return;
        }
        O0<PointF> o0 = this.OooOo00;
        this.OooOOoo = C1862jF.OooO0Oo((PointF) t4, (PointF) t, o0.OooOOOO, o0.OooOOOo);
    }

    @InterfaceC0711Ka
    public Path OooOO0() {
        return this.OooOOoo;
    }
}
