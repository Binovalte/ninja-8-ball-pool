package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: renamed from: com.ninja.engine.tw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5255tw extends AbstractC2703o0OO0o0 {
    public final AbstractC2699o0OO00oo OooOOOO;
    public final String OooOOOo;
    public final o0OO00OO<Integer, Integer> OooOOo;
    public final boolean OooOOo0;

    @InterfaceC0711Ka
    public o0OO00OO<ColorFilter, ColorFilter> OooOOoo;

    public C5255tw(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C1180Xq c1180Xq) {
        super(c1937k, abstractC2699o0OO00oo, c1180Xq.OooO0O0().OooO0OO(), c1180Xq.OooO0o0().OooO0OO(), c1180Xq.OooO0oO(), c1180Xq.OooO(), c1180Xq.OooOO0(), c1180Xq.OooO0o(), c1180Xq.OooO0Oo());
        this.OooOOOO = abstractC2699o0OO00oo;
        this.OooOOOo = c1180Xq.OooO0oo();
        this.OooOOo0 = c1180Xq.OooOO0O();
        o0OO00OO<Integer, Integer> o0oo00ooOooO00o = c1180Xq.OooO0OO().OooO00o();
        this.OooOOo = o0oo00ooOooO00o;
        o0oo00ooOooO00o.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
    }

    @Override // com.ninja.engine.AbstractC2703o0OO0o0, com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        if (this.OooOOo0) {
            return;
        }
        this.OooO.setColor(((C3159oO0000Oo) this.OooOOo).OooOOOo());
        o0OO00OO<ColorFilter, ColorFilter> o0oo00oo = this.OooOOoo;
        if (o0oo00oo != null) {
            this.OooO.setColorFilter(o0oo00oo.OooO0oo());
        }
        super.OooO0o(canvas, matrix, i);
    }

    @Override // com.ninja.engine.AbstractC2703o0OO0o0, com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        super.OooO0o0(t, f);
        if (t == InterfaceC5509y.OooO0O0) {
            this.OooOOo.OooOOO(f);
            return;
        }
        if (t == InterfaceC5509y.OooOooo) {
            o0OO00OO<ColorFilter, ColorFilter> o0oo00oo = this.OooOOoo;
            if (o0oo00oo != null) {
                this.OooOOOO.OooOooO(o0oo00oo);
            }
            if (f == null) {
                this.OooOOoo = null;
                return;
            }
            C5595zF c5595zF = new C5595zF(f);
            this.OooOOoo = c5595zF;
            c5595zF.OooO00o(this);
            this.OooOOOO.OooOO0(this.OooOOo);
        }
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooOOOo;
    }
}
