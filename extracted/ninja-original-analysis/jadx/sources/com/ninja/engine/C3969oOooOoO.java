package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOooOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3969oOooOoO implements InterfaceC3646oOOOooO0, o0OO00OO.OooO0O0, InterfaceC4917oooooo0o {

    @InterfaceC0711Ka
    public o0OO00OO<ColorFilter, ColorFilter> OooO;
    public final Path OooO00o;
    public final Paint OooO0O0;
    public final AbstractC2699o0OO00oo OooO0OO;
    public final String OooO0Oo;
    public final List<InterfaceC0515Dd> OooO0o;
    public final boolean OooO0o0;
    public final o0OO00OO<Integer, Integer> OooO0oO;
    public final o0OO00OO<Integer, Integer> OooO0oo;
    public final C1937k OooOO0;

    public C3969oOooOoO(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C0818Nq c0818Nq) {
        Path path = new Path();
        this.OooO00o = path;
        this.OooO0O0 = new O000o0oO(1);
        this.OooO0o = new ArrayList();
        this.OooO0OO = abstractC2699o0OO00oo;
        this.OooO0Oo = c0818Nq.OooO0Oo();
        this.OooO0o0 = c0818Nq.OooO0o();
        this.OooOO0 = c1937k;
        if (c0818Nq.OooO0O0() == null || c0818Nq.OooO0o0() == null) {
            this.OooO0oO = null;
            this.OooO0oo = null;
            return;
        }
        path.setFillType(c0818Nq.OooO0OO());
        o0OO00OO<Integer, Integer> o0oo00ooOooO00o = c0818Nq.OooO0O0().OooO00o();
        this.OooO0oO = o0oo00ooOooO00o;
        o0oo00ooOooO00o.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
        o0OO00OO<Integer, Integer> o0oo00ooOooO00o2 = c0818Nq.OooO0o0().OooO00o();
        this.OooO0oo = o0oo00ooOooO00o2;
        o0oo00ooOooO00o2.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o2);
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        this.OooOO0.invalidateSelf();
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = list2.get(i);
            if (interfaceC3253oO00ooO0 instanceof InterfaceC0515Dd) {
                this.OooO0o.add((InterfaceC0515Dd) interfaceC3253oO00ooO0);
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        this.OooO00o.reset();
        for (int i = 0; i < this.OooO0o.size(); i++) {
            this.OooO00o.addPath(this.OooO0o.get(i).OooO0oO(), matrix);
        }
        this.OooO00o.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        if (this.OooO0o0) {
            return;
        }
        O0000O00.OooO00o("FillContent#draw");
        this.OooO0O0.setColor(((C3159oO0000Oo) this.OooO0oO).OooOOOo());
        this.OooO0O0.setAlpha(A6.OooO0Oo((int) ((((i / 255.0f) * this.OooO0oo.OooO0oo().intValue()) / 100.0f) * 255.0f), 0, 255));
        o0OO00OO<ColorFilter, ColorFilter> o0oo00oo = this.OooO;
        if (o0oo00oo != null) {
            this.OooO0O0.setColorFilter(o0oo00oo.OooO0oo());
        }
        this.OooO00o.reset();
        for (int i2 = 0; i2 < this.OooO0o.size(); i2++) {
            this.OooO00o.addPath(this.OooO0o.get(i2).OooO0oO(), matrix);
        }
        canvas.drawPath(this.OooO00o, this.OooO0O0);
        O0000O00.OooO0O0("FillContent#draw");
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        o0OO00OO<Integer, Integer> o0oo00oo;
        if (t == InterfaceC5509y.OooO00o) {
            o0oo00oo = this.OooO0oO;
        } else {
            if (t != InterfaceC5509y.OooO0Oo) {
                if (t == InterfaceC5509y.OooOooo) {
                    o0OO00OO<ColorFilter, ColorFilter> o0oo00oo2 = this.OooO;
                    if (o0oo00oo2 != null) {
                        this.OooO0OO.OooOooO(o0oo00oo2);
                    }
                    if (f == null) {
                        this.OooO = null;
                        return;
                    }
                    C5595zF c5595zF = new C5595zF(f);
                    this.OooO = c5595zF;
                    c5595zF.OooO00o(this);
                    this.OooO0OO.OooOO0(this.OooO);
                    return;
                }
                return;
            }
            o0oo00oo = this.OooO0oo;
        }
        o0oo00oo.OooOOO(f);
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public void OooO0oo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        A6.OooOOO0(c4914oooooo0, i, list, c4914oooooo1, this);
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO0Oo;
    }
}
