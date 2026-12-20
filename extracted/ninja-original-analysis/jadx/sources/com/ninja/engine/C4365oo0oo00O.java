package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4365oo0oo00O implements InterfaceC3646oOOOooO0, o0OO00OO.OooO0O0, InterfaceC4917oooooo0o {
    public static final int OooOOoo = 32;
    public final List<InterfaceC0515Dd> OooO;

    @InterfaceC1485da
    public final String OooO00o;
    public final boolean OooO0O0;
    public final AbstractC2699o0OO00oo OooO0OO;
    public final Path OooO0o;
    public final Paint OooO0oO;
    public final RectF OooO0oo;
    public final EnumC4369oo0oo0Oo OooOO0;
    public final o0OO00OO<C4360oo0oOooo, C4360oo0oOooo> OooOO0O;
    public final o0OO00OO<Integer, Integer> OooOO0o;
    public final o0OO00OO<PointF, PointF> OooOOO;
    public final o0OO00OO<PointF, PointF> OooOOO0;

    @InterfaceC0711Ka
    public o0OO00OO<ColorFilter, ColorFilter> OooOOOO;

    @InterfaceC0711Ka
    public C5595zF OooOOOo;
    public final int OooOOo;
    public final C1937k OooOOo0;
    public final C4579ooOOoO00<LinearGradient> OooO0Oo = new C4579ooOOoO00<>();
    public final C4579ooOOoO00<RadialGradient> OooO0o0 = new C4579ooOOoO00<>();

    public C4365oo0oo00O(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C4363oo0oo00 c4363oo0oo00) {
        Path path = new Path();
        this.OooO0o = path;
        this.OooO0oO = new O000o0oO(1);
        this.OooO0oo = new RectF();
        this.OooO = new ArrayList();
        this.OooO0OO = abstractC2699o0OO00oo;
        this.OooO00o = c4363oo0oo00.OooO0oo();
        this.OooO0O0 = c4363oo0oo00.OooOO0O();
        this.OooOOo0 = c1937k;
        this.OooOO0 = c4363oo0oo00.OooO0o0();
        path.setFillType(c4363oo0oo00.OooO0OO());
        this.OooOOo = (int) (c1937k.OooOo().OooO0Oo() / 32.0f);
        o0OO00OO<C4360oo0oOooo, C4360oo0oOooo> o0oo00ooOooO00o = c4363oo0oo00.OooO0Oo().OooO00o();
        this.OooOO0O = o0oo00ooOooO00o;
        o0oo00ooOooO00o.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
        o0OO00OO<Integer, Integer> o0oo00ooOooO00o2 = c4363oo0oo00.OooO().OooO00o();
        this.OooOO0o = o0oo00ooOooO00o2;
        o0oo00ooOooO00o2.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o2);
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o3 = c4363oo0oo00.OooOO0().OooO00o();
        this.OooOOO0 = o0oo00ooOooO00o3;
        o0oo00ooOooO00o3.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o3);
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o4 = c4363oo0oo00.OooO0O0().OooO00o();
        this.OooOOO = o0oo00ooOooO00o4;
        o0oo00ooOooO00o4.OooO00o(this);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o4);
    }

    private int OooO() {
        int iRound = Math.round(this.OooOOO0.OooO0o() * this.OooOOo);
        int iRound2 = Math.round(this.OooOOO.OooO0o() * this.OooOOo);
        int iRound3 = Math.round(this.OooOO0O.OooO0o() * this.OooOOo);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private int[] OooO0Oo(int[] iArr) {
        C5595zF c5595zF = this.OooOOOo;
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

    private LinearGradient OooOO0() {
        long jOooO = OooO();
        LinearGradient linearGradientOooOO0 = this.OooO0Oo.OooOO0(jOooO);
        if (linearGradientOooOO0 != null) {
            return linearGradientOooOO0;
        }
        PointF pointFOooO0oo = this.OooOOO0.OooO0oo();
        PointF pointFOooO0oo2 = this.OooOOO.OooO0oo();
        C4360oo0oOooo c4360oo0oOoooOooO0oo = this.OooOO0O.OooO0oo();
        LinearGradient linearGradient = new LinearGradient(pointFOooO0oo.x, pointFOooO0oo.y, pointFOooO0oo2.x, pointFOooO0oo2.y, OooO0Oo(c4360oo0oOoooOooO0oo.OooO00o()), c4360oo0oOoooOooO0oo.OooO0O0(), Shader.TileMode.CLAMP);
        this.OooO0Oo.OooOo00(jOooO, linearGradient);
        return linearGradient;
    }

    private RadialGradient OooOO0O() {
        long jOooO = OooO();
        RadialGradient radialGradientOooOO0 = this.OooO0o0.OooOO0(jOooO);
        if (radialGradientOooOO0 != null) {
            return radialGradientOooOO0;
        }
        PointF pointFOooO0oo = this.OooOOO0.OooO0oo();
        PointF pointFOooO0oo2 = this.OooOOO.OooO0oo();
        C4360oo0oOooo c4360oo0oOoooOooO0oo = this.OooOO0O.OooO0oo();
        int[] iArrOooO0Oo = OooO0Oo(c4360oo0oOoooOooO0oo.OooO00o());
        float[] fArrOooO0O0 = c4360oo0oOoooOooO0oo.OooO0O0();
        float f = pointFOooO0oo.x;
        float f2 = pointFOooO0oo.y;
        float fHypot = (float) Math.hypot(pointFOooO0oo2.x - f, pointFOooO0oo2.y - f2);
        RadialGradient radialGradient = new RadialGradient(f, f2, fHypot <= 0.0f ? 0.001f : fHypot, iArrOooO0Oo, fArrOooO0O0, Shader.TileMode.CLAMP);
        this.OooO0o0.OooOo00(jOooO, radialGradient);
        return radialGradient;
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        this.OooOOo0.invalidateSelf();
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = list2.get(i);
            if (interfaceC3253oO00ooO0 instanceof InterfaceC0515Dd) {
                this.OooO.add((InterfaceC0515Dd) interfaceC3253oO00ooO0);
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        this.OooO0o.reset();
        for (int i = 0; i < this.OooO.size(); i++) {
            this.OooO0o.addPath(this.OooO.get(i).OooO0oO(), matrix);
        }
        this.OooO0o.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        if (this.OooO0O0) {
            return;
        }
        O0000O00.OooO00o("GradientFillContent#draw");
        this.OooO0o.reset();
        for (int i2 = 0; i2 < this.OooO.size(); i2++) {
            this.OooO0o.addPath(this.OooO.get(i2).OooO0oO(), matrix);
        }
        this.OooO0o.computeBounds(this.OooO0oo, false);
        Shader shaderOooOO0 = this.OooOO0 == EnumC4369oo0oo0Oo.LINEAR ? OooOO0() : OooOO0O();
        shaderOooOO0.setLocalMatrix(matrix);
        this.OooO0oO.setShader(shaderOooOO0);
        o0OO00OO<ColorFilter, ColorFilter> o0oo00oo = this.OooOOOO;
        if (o0oo00oo != null) {
            this.OooO0oO.setColorFilter(o0oo00oo.OooO0oo());
        }
        this.OooO0oO.setAlpha(A6.OooO0Oo((int) ((((i / 255.0f) * this.OooOO0o.OooO0oo().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.OooO0o, this.OooO0oO);
        O0000O00.OooO0O0("GradientFillContent#draw");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        AbstractC2699o0OO00oo abstractC2699o0OO00oo;
        o0OO00OO<?, ?> o0oo00oo;
        if (t == InterfaceC5509y.OooO0Oo) {
            this.OooOO0o.OooOOO(f);
            return;
        }
        if (t == InterfaceC5509y.OooOooo) {
            o0OO00OO<ColorFilter, ColorFilter> o0oo00oo2 = this.OooOOOO;
            if (o0oo00oo2 != null) {
                this.OooO0OO.OooOooO(o0oo00oo2);
            }
            if (f == null) {
                this.OooOOOO = null;
                return;
            }
            C5595zF c5595zF = new C5595zF(f);
            this.OooOOOO = c5595zF;
            c5595zF.OooO00o(this);
            abstractC2699o0OO00oo = this.OooO0OO;
            o0oo00oo = this.OooOOOO;
        } else {
            if (t != InterfaceC5509y.Oooo000) {
                return;
            }
            C5595zF c5595zF2 = this.OooOOOo;
            if (c5595zF2 != null) {
                this.OooO0OO.OooOooO(c5595zF2);
            }
            if (f == null) {
                this.OooOOOo = null;
                return;
            }
            this.OooO0Oo.OooO0Oo();
            this.OooO0o0.OooO0Oo();
            C5595zF c5595zF3 = new C5595zF(f);
            this.OooOOOo = c5595zF3;
            c5595zF3.OooO00o(this);
            abstractC2699o0OO00oo = this.OooO0OO;
            o0oo00oo = this.OooOOOo;
        }
        abstractC2699o0OO00oo.OooOO0(o0oo00oo);
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public void OooO0oo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        A6.OooOOO0(c4914oooooo0, i, list, c4914oooooo1, this);
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO00o;
    }
}
