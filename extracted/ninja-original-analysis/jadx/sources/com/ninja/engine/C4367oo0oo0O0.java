package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4367oo0oo0O0 extends AbstractC2703o0OO0o0 {
    public static final int OooOoO = 32;
    public final String OooOOOO;
    public final boolean OooOOOo;
    public final C4579ooOOoO00<RadialGradient> OooOOo;
    public final C4579ooOOoO00<LinearGradient> OooOOo0;
    public final RectF OooOOoo;
    public final o0OO00OO<PointF, PointF> OooOo;
    public final int OooOo0;
    public final EnumC4369oo0oo0Oo OooOo00;
    public final o0OO00OO<C4360oo0oOooo, C4360oo0oOooo> OooOo0O;
    public final o0OO00OO<PointF, PointF> OooOo0o;

    @InterfaceC0711Ka
    public C5595zF OooOoO0;

    public C4367oo0oo0O0(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C4362oo0oo0 c4362oo0oo0) {
        super(c1937k, abstractC2699o0OO00oo, c4362oo0oo0.OooO0O0().OooO0OO(), c4362oo0oo0.OooO0oO().OooO0OO(), c4362oo0oo0.OooO(), c4362oo0oo0.OooOO0O(), c4362oo0oo0.OooOOO0(), c4362oo0oo0.OooO0oo(), c4362oo0oo0.OooO0OO());
        this.OooOOo0 = new C4579ooOOoO00<>();
        this.OooOOo = new C4579ooOOoO00<>();
        this.OooOOoo = new RectF();
        this.OooOOOO = c4362oo0oo0.OooOO0();
        this.OooOo00 = c4362oo0oo0.OooO0o();
        this.OooOOOo = c4362oo0oo0.OooOOO();
        this.OooOo0 = (int) (c1937k.OooOo().OooO0Oo() / 32.0f);
        o0OO00OO<C4360oo0oOooo, C4360oo0oOooo> o0oo00ooOooO00o = c4362oo0oo0.OooO0o0().OooO00o();
        this.OooOo0O = o0oo00ooOooO00o;
        o0oo00ooOooO00o.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o2 = c4362oo0oo0.OooOO0o().OooO00o();
        this.OooOo0o = o0oo00ooOooO00o2;
        o0oo00ooOooO00o2.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o2);
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o3 = c4362oo0oo0.OooO0Oo().OooO00o();
        this.OooOo = o0oo00ooOooO00o3;
        o0oo00ooOooO00o3.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o3);
    }

    @Override // com.ninja.engine.AbstractC2703o0OO0o0, com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        if (this.OooOOOo) {
            return;
        }
        OooO0OO(this.OooOOoo, matrix, false);
        Shader shaderOooOO0o = this.OooOo00 == EnumC4369oo0oo0Oo.LINEAR ? OooOO0o() : OooOOO0();
        shaderOooOO0o.setLocalMatrix(matrix);
        this.OooO.setShader(shaderOooOO0o);
        super.OooO0o(canvas, matrix, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.AbstractC2703o0OO0o0, com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        super.OooO0o0(t, f);
        if (t == InterfaceC5509y.Oooo000) {
            C5595zF c5595zF = this.OooOoO0;
            if (c5595zF != null) {
                this.OooO0o.OooOooO(c5595zF);
            }
            if (f == null) {
                this.OooOoO0 = null;
                return;
            }
            C5595zF c5595zF2 = new C5595zF(f);
            this.OooOoO0 = c5595zF2;
            c5595zF2.OooO00o(this);
            this.OooO0o.OooOO0(this.OooOoO0);
        }
    }

    public final int[] OooOO0(int[] iArr) {
        C5595zF c5595zF = this.OooOoO0;
        if (c5595zF != null) {
            Integer[] numArr = (Integer[]) c5595zF.OooO0oo();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    public final int OooOO0O() {
        int iRound = Math.round(this.OooOo0o.OooO0o() * this.OooOo0);
        int iRound2 = Math.round(this.OooOo.OooO0o() * this.OooOo0);
        int iRound3 = Math.round(this.OooOo0O.OooO0o() * this.OooOo0);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    public final LinearGradient OooOO0o() {
        long jOooOO0O = OooOO0O();
        LinearGradient linearGradientOooOO0 = this.OooOOo0.OooOO0(jOooOO0O);
        if (linearGradientOooOO0 != null) {
            return linearGradientOooOO0;
        }
        PointF pointFOooO0oo = this.OooOo0o.OooO0oo();
        PointF pointFOooO0oo2 = this.OooOo.OooO0oo();
        C4360oo0oOooo c4360oo0oOoooOooO0oo = this.OooOo0O.OooO0oo();
        LinearGradient linearGradient = new LinearGradient(pointFOooO0oo.x, pointFOooO0oo.y, pointFOooO0oo2.x, pointFOooO0oo2.y, OooOO0(c4360oo0oOoooOooO0oo.OooO00o()), c4360oo0oOoooOooO0oo.OooO0O0(), Shader.TileMode.CLAMP);
        this.OooOOo0.OooOo00(jOooOO0O, linearGradient);
        return linearGradient;
    }

    public final RadialGradient OooOOO0() {
        long jOooOO0O = OooOO0O();
        RadialGradient radialGradientOooOO0 = this.OooOOo.OooOO0(jOooOO0O);
        if (radialGradientOooOO0 != null) {
            return radialGradientOooOO0;
        }
        PointF pointFOooO0oo = this.OooOo0o.OooO0oo();
        PointF pointFOooO0oo2 = this.OooOo.OooO0oo();
        C4360oo0oOooo c4360oo0oOoooOooO0oo = this.OooOo0O.OooO0oo();
        int[] iArrOooOO0 = OooOO0(c4360oo0oOoooOooO0oo.OooO00o());
        float[] fArrOooO0O0 = c4360oo0oOoooOooO0oo.OooO0O0();
        float f = pointFOooO0oo.x;
        float f2 = pointFOooO0oo.y;
        RadialGradient radialGradient = new RadialGradient(f, f2, (float) Math.hypot(pointFOooO0oo2.x - f, pointFOooO0oo2.y - f2), iArrOooOO0, fArrOooO0O0, Shader.TileMode.CLAMP);
        this.OooOOo.OooOo00(jOooOO0O, radialGradient);
        return radialGradient;
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooOOOO;
    }
}
