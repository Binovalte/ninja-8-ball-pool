package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3730oOOoo0 implements InterfaceC0515Dd, o0OO00OO.OooO0O0, InterfaceC4917oooooo0o {
    public static final float OooO = 0.55228f;
    public final String OooO0O0;
    public final C1937k OooO0OO;
    public final o0OO00OO<?, PointF> OooO0Oo;
    public final C3042o0oo0O0O OooO0o;
    public final o0OO00OO<?, PointF> OooO0o0;
    public boolean OooO0oo;
    public final Path OooO00o = new Path();
    public C3219oO00o00 OooO0oO = new C3219oO00o00();

    public C3730oOOoo0(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C3042o0oo0O0O c3042o0oo0O0O) {
        this.OooO0O0 = c3042o0oo0O0O.OooO0O0();
        this.OooO0OO = c1937k;
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o = c3042o0oo0O0O.OooO0Oo().OooO00o();
        this.OooO0Oo = o0oo00ooOooO00o;
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o2 = c3042o0oo0O0O.OooO0OO().OooO00o();
        this.OooO0o0 = o0oo00ooOooO00o2;
        this.OooO0o = c3042o0oo0O0O;
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o2);
        o0oo00ooOooO00o.OooO00o(this);
        o0oo00ooOooO00o2.OooO00o(this);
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
                    this.OooO0oO.OooO00o(kb);
                    kb.OooO0Oo(this);
                }
            }
        }
    }

    public final void OooO0Oo() {
        this.OooO0oo = false;
        this.OooO0OO.invalidateSelf();
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        o0OO00OO<?, PointF> o0oo00oo;
        if (t == InterfaceC5509y.OooO) {
            o0oo00oo = this.OooO0Oo;
        } else if (t != InterfaceC5509y.OooOO0o) {
            return;
        } else {
            o0oo00oo = this.OooO0o0;
        }
        o0oo00oo.OooOOO(f);
    }

    @Override // com.ninja.engine.InterfaceC0515Dd
    public Path OooO0oO() {
        if (this.OooO0oo) {
            return this.OooO00o;
        }
        this.OooO00o.reset();
        if (!this.OooO0o.OooO0o0()) {
            PointF pointFOooO0oo = this.OooO0Oo.OooO0oo();
            float f = pointFOooO0oo.x / 2.0f;
            float f2 = pointFOooO0oo.y / 2.0f;
            float f3 = f * 0.55228f;
            float f4 = 0.55228f * f2;
            this.OooO00o.reset();
            if (this.OooO0o.OooO0o()) {
                float f5 = -f2;
                this.OooO00o.moveTo(0.0f, f5);
                float f6 = 0.0f - f3;
                float f7 = -f;
                float f8 = 0.0f - f4;
                this.OooO00o.cubicTo(f6, f5, f7, f8, f7, 0.0f);
                float f9 = f4 + 0.0f;
                this.OooO00o.cubicTo(f7, f9, f6, f2, 0.0f, f2);
                float f10 = f3 + 0.0f;
                this.OooO00o.cubicTo(f10, f2, f, f9, f, 0.0f);
                this.OooO00o.cubicTo(f, f8, f10, f5, 0.0f, f5);
            } else {
                float f11 = -f2;
                this.OooO00o.moveTo(0.0f, f11);
                float f12 = f3 + 0.0f;
                float f13 = 0.0f - f4;
                this.OooO00o.cubicTo(f12, f11, f, f13, f, 0.0f);
                float f14 = f4 + 0.0f;
                this.OooO00o.cubicTo(f, f14, f12, f2, 0.0f, f2);
                float f15 = 0.0f - f3;
                float f16 = -f;
                this.OooO00o.cubicTo(f15, f2, f16, f14, f16, 0.0f);
                this.OooO00o.cubicTo(f16, f13, f15, f11, 0.0f, f11);
            }
            PointF pointFOooO0oo2 = this.OooO0o0.OooO0oo();
            this.OooO00o.offset(pointFOooO0oo2.x, pointFOooO0oo2.y);
            this.OooO00o.close();
            this.OooO0oO.OooO0O0(this.OooO00o);
        }
        this.OooO0oo = true;
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public void OooO0oo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        A6.OooOOO0(c4914oooooo0, i, list, c4914oooooo1, this);
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO0O0;
    }
}
