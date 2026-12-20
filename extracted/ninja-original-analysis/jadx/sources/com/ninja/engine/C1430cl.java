package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1430cl implements o0OO00OO.OooO0O0, InterfaceC4917oooooo0o, InterfaceC0515Dd {
    public final String OooO0OO;
    public final boolean OooO0Oo;
    public final o0OO00OO<?, PointF> OooO0o;
    public final C1937k OooO0o0;
    public final o0OO00OO<?, PointF> OooO0oO;
    public final o0OO00OO<?, Float> OooO0oo;
    public boolean OooOO0;
    public final Path OooO00o = new Path();
    public final RectF OooO0O0 = new RectF();
    public C3219oO00o00 OooO = new C3219oO00o00();

    public C1430cl(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C1501dl c1501dl) {
        this.OooO0OO = c1501dl.OooO0OO();
        this.OooO0Oo = c1501dl.OooO0o();
        this.OooO0o0 = c1937k;
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o = c1501dl.OooO0Oo().OooO00o();
        this.OooO0o = o0oo00ooOooO00o;
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o2 = c1501dl.OooO0o0().OooO00o();
        this.OooO0oO = o0oo00ooOooO00o2;
        o0OO00OO<Float, Float> o0oo00ooOooO00o3 = c1501dl.OooO0O0().OooO00o();
        this.OooO0oo = o0oo00ooOooO00o3;
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o2);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o3);
        o0oo00ooOooO00o.OooO00o(this);
        o0oo00ooOooO00o2.OooO00o(this);
        o0oo00ooOooO00o3.OooO00o(this);
    }

    private void OooO0Oo() {
        this.OooOO0 = false;
        this.OooO0o0.invalidateSelf();
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        OooO0Oo();
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = list.get(i);
            if (interfaceC3253oO00ooO0 instanceof KB) {
                KB kb = (KB) interfaceC3253oO00ooO0;
                if (kb.OooOO0() == C1245Zq.OooO00o.SIMULTANEOUSLY) {
                    this.OooO.OooO00o(kb);
                    kb.OooO0Oo(this);
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        o0OO00OO o0oo00oo;
        if (t == InterfaceC5509y.OooOO0) {
            o0oo00oo = this.OooO0oO;
        } else if (t == InterfaceC5509y.OooOO0o) {
            o0oo00oo = this.OooO0o;
        } else if (t != InterfaceC5509y.OooOO0O) {
            return;
        } else {
            o0oo00oo = this.OooO0oo;
        }
        o0oo00oo.OooOOO(f);
    }

    @Override // com.ninja.engine.InterfaceC0515Dd
    public Path OooO0oO() {
        if (this.OooOO0) {
            return this.OooO00o;
        }
        this.OooO00o.reset();
        if (!this.OooO0Oo) {
            PointF pointFOooO0oo = this.OooO0oO.OooO0oo();
            float f = pointFOooO0oo.x / 2.0f;
            float f2 = pointFOooO0oo.y / 2.0f;
            o0OO00OO<?, Float> o0oo00oo = this.OooO0oo;
            float fOooOOOo = o0oo00oo == null ? 0.0f : ((C4044oo0000OO) o0oo00oo).OooOOOo();
            float fMin = Math.min(f, f2);
            if (fOooOOOo > fMin) {
                fOooOOOo = fMin;
            }
            PointF pointFOooO0oo2 = this.OooO0o.OooO0oo();
            this.OooO00o.moveTo(pointFOooO0oo2.x + f, (pointFOooO0oo2.y - f2) + fOooOOOo);
            this.OooO00o.lineTo(pointFOooO0oo2.x + f, (pointFOooO0oo2.y + f2) - fOooOOOo);
            if (fOooOOOo > 0.0f) {
                RectF rectF = this.OooO0O0;
                float f3 = pointFOooO0oo2.x;
                float f4 = fOooOOOo * 2.0f;
                float f5 = pointFOooO0oo2.y;
                rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
                this.OooO00o.arcTo(this.OooO0O0, 0.0f, 90.0f, false);
            }
            this.OooO00o.lineTo((pointFOooO0oo2.x - f) + fOooOOOo, pointFOooO0oo2.y + f2);
            if (fOooOOOo > 0.0f) {
                RectF rectF2 = this.OooO0O0;
                float f6 = pointFOooO0oo2.x;
                float f7 = pointFOooO0oo2.y;
                float f8 = fOooOOOo * 2.0f;
                rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
                this.OooO00o.arcTo(this.OooO0O0, 90.0f, 90.0f, false);
            }
            this.OooO00o.lineTo(pointFOooO0oo2.x - f, (pointFOooO0oo2.y - f2) + fOooOOOo);
            if (fOooOOOo > 0.0f) {
                RectF rectF3 = this.OooO0O0;
                float f9 = pointFOooO0oo2.x;
                float f10 = pointFOooO0oo2.y;
                float f11 = fOooOOOo * 2.0f;
                rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
                this.OooO00o.arcTo(this.OooO0O0, 180.0f, 90.0f, false);
            }
            this.OooO00o.lineTo((pointFOooO0oo2.x + f) - fOooOOOo, pointFOooO0oo2.y - f2);
            if (fOooOOOo > 0.0f) {
                RectF rectF4 = this.OooO0O0;
                float f12 = pointFOooO0oo2.x;
                float f13 = fOooOOOo * 2.0f;
                float f14 = pointFOooO0oo2.y;
                rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
                this.OooO00o.arcTo(this.OooO0O0, 270.0f, 90.0f, false);
            }
            this.OooO00o.close();
            this.OooO.OooO0O0(this.OooO00o);
        }
        this.OooOO0 = true;
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public void OooO0oo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        A6.OooOOO0(c4914oooooo0, i, list, c4914oooooo1, this);
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO0OO;
    }
}
