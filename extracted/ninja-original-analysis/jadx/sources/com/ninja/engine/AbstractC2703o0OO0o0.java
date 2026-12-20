package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0OO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2703o0OO0o0 implements o0OO00OO.OooO0O0, InterfaceC4917oooooo0o, InterfaceC3646oOOOooO0 {
    public final Paint OooO;
    public final AbstractC2699o0OO00oo OooO0o;
    public final C1937k OooO0o0;
    public final float[] OooO0oo;
    public final o0OO00OO<?, Float> OooOO0;
    public final o0OO00OO<?, Integer> OooOO0O;
    public final List<o0OO00OO<?, Float>> OooOO0o;

    @InterfaceC0711Ka
    public o0OO00OO<ColorFilter, ColorFilter> OooOOO;

    @InterfaceC0711Ka
    public final o0OO00OO<?, Float> OooOOO0;
    public final PathMeasure OooO00o = new PathMeasure();
    public final Path OooO0O0 = new Path();
    public final Path OooO0OO = new Path();
    public final RectF OooO0Oo = new RectF();
    public final List<OooO0O0> OooO0oO = new ArrayList();

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o0$OooO0O0 */
    public static final class OooO0O0 {
        public final List<InterfaceC0515Dd> OooO00o;

        @InterfaceC0711Ka
        public final KB OooO0O0;

        public OooO0O0(@InterfaceC0711Ka KB kb) {
            this.OooO00o = new ArrayList();
            this.OooO0O0 = kb;
        }
    }

    public AbstractC2703o0OO0o0(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, Paint.Cap cap, Paint.Join join, float f, C2367o00O00O c2367o00O00O, C2366o00O000o c2366o00O000o, List<C2366o00O000o> list, C2366o00O000o c2366o00O000o2) {
        O000o0oO o000o0oO = new O000o0oO(1);
        this.OooO = o000o0oO;
        this.OooO0o0 = c1937k;
        this.OooO0o = abstractC2699o0OO00oo;
        o000o0oO.setStyle(Paint.Style.STROKE);
        o000o0oO.setStrokeCap(cap);
        o000o0oO.setStrokeJoin(join);
        o000o0oO.setStrokeMiter(f);
        this.OooOO0O = c2367o00O00O.OooO00o();
        this.OooOO0 = c2366o00O000o.OooO00o();
        this.OooOOO0 = c2366o00O000o2 == null ? null : c2366o00O000o2.OooO00o();
        this.OooOO0o = new ArrayList(list.size());
        this.OooO0oo = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.OooOO0o.add(list.get(i).OooO00o());
        }
        abstractC2699o0OO00oo.OooOO0(this.OooOO0O);
        abstractC2699o0OO00oo.OooOO0(this.OooOO0);
        for (int i2 = 0; i2 < this.OooOO0o.size(); i2++) {
            abstractC2699o0OO00oo.OooOO0(this.OooOO0o.get(i2));
        }
        o0OO00OO<?, Float> o0oo00oo = this.OooOOO0;
        if (o0oo00oo != null) {
            abstractC2699o0OO00oo.OooOO0(o0oo00oo);
        }
        this.OooOO0O.OooO00o(this);
        this.OooOO0.OooO00o(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.OooOO0o.get(i3).OooO00o(this);
        }
        o0OO00OO<?, Float> o0oo00oo2 = this.OooOOO0;
        if (o0oo00oo2 != null) {
            o0oo00oo2.OooO00o(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00f9  */
    public final void OooO(Canvas canvas, OooO0O0 oooO0O0, Matrix matrix) {
        float f;
        float f2;
        O0000O00.OooO00o("StrokeContent#applyTrimPath");
        if (oooO0O0.OooO0O0 == null) {
            O0000O00.OooO0O0("StrokeContent#applyTrimPath");
            return;
        }
        this.OooO0O0.reset();
        for (int size = oooO0O0.OooO00o.size() - 1; size >= 0; size--) {
            this.OooO0O0.addPath(((InterfaceC0515Dd) oooO0O0.OooO00o.get(size)).OooO0oO(), matrix);
        }
        this.OooO00o.setPath(this.OooO0O0, false);
        float length = this.OooO00o.getLength();
        while (this.OooO00o.nextContour()) {
            length += this.OooO00o.getLength();
        }
        float fFloatValue = (oooO0O0.OooO0O0.OooO0oo().OooO0oo().floatValue() * length) / 360.0f;
        float fFloatValue2 = ((oooO0O0.OooO0O0.OooO().OooO0oo().floatValue() * length) / 100.0f) + fFloatValue;
        float fFloatValue3 = ((oooO0O0.OooO0O0.OooO0o0().OooO0oo().floatValue() * length) / 100.0f) + fFloatValue;
        float f3 = 0.0f;
        for (int size2 = oooO0O0.OooO00o.size() - 1; size2 >= 0; size2--) {
            this.OooO0OO.set(((InterfaceC0515Dd) oooO0O0.OooO00o.get(size2)).OooO0oO());
            this.OooO0OO.transform(matrix);
            this.OooO00o.setPath(this.OooO0OO, false);
            float length2 = this.OooO00o.getLength();
            float fMin = 1.0f;
            if (fFloatValue3 > length) {
                float f4 = fFloatValue3 - length;
                if (f4 >= f3 + length2 || f3 >= f4) {
                    f = f3 + length2;
                    if (f < fFloatValue2 && f3 <= fFloatValue3) {
                        if (f > fFloatValue3 || fFloatValue2 >= f3) {
                            f2 = fFloatValue2 < f3 ? 0.0f : (fFloatValue2 - f3) / length2;
                            if (fFloatValue3 <= f) {
                                fMin = (fFloatValue3 - f3) / length2;
                            }
                        }
                        canvas.drawPath(this.OooO0OO, this.OooO);
                    }
                } else {
                    f2 = fFloatValue2 > length ? (fFloatValue2 - length) / length2 : 0.0f;
                    fMin = Math.min(f4 / length2, 1.0f);
                }
                C1862jF.OooO00o(this.OooO0OO, f2, fMin, 0.0f);
                canvas.drawPath(this.OooO0OO, this.OooO);
            } else {
                f = f3 + length2;
                if (f < fFloatValue2) {
                }
            }
            f3 += length2;
        }
        O0000O00.OooO0O0("StrokeContent#applyTrimPath");
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        this.OooO0o0.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        KB kb = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = list.get(size);
            if (interfaceC3253oO00ooO0 instanceof KB) {
                KB kb2 = (KB) interfaceC3253oO00ooO0;
                if (kb2.OooOO0() == C1245Zq.OooO00o.INDIVIDUALLY) {
                    kb = kb2;
                }
            }
        }
        if (kb != null) {
            kb.OooO0Oo(this);
        }
        OooO0O0 oooO0O0 = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO1 = list2.get(size2);
            if (interfaceC3253oO00ooO1 instanceof KB) {
                KB kb3 = (KB) interfaceC3253oO00ooO1;
                if (kb3.OooOO0() == C1245Zq.OooO00o.INDIVIDUALLY) {
                    if (oooO0O0 != null) {
                        this.OooO0oO.add(oooO0O0);
                    }
                    oooO0O0 = new OooO0O0(kb3);
                    kb3.OooO0Oo(this);
                } else if (!(interfaceC3253oO00ooO1 instanceof InterfaceC0515Dd)) {
                    if (oooO0O0 == null) {
                        oooO0O0 = new OooO0O0(kb);
                    }
                    oooO0O0.OooO00o.add((InterfaceC0515Dd) interfaceC3253oO00ooO1);
                }
            } else if (!(interfaceC3253oO00ooO1 instanceof InterfaceC0515Dd)) {
                if (oooO0O0 == null) {
                    oooO0O0 = new OooO0O0(kb);
                }
                oooO0O0.OooO00o.add((InterfaceC0515Dd) interfaceC3253oO00ooO1);
            }
        }
        if (oooO0O0 != null) {
            this.OooO0oO.add(oooO0O0);
        }
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        O0000O00.OooO00o("StrokeContent#getBounds");
        this.OooO0O0.reset();
        for (int i = 0; i < this.OooO0oO.size(); i++) {
            OooO0O0 oooO0O0 = this.OooO0oO.get(i);
            for (int i2 = 0; i2 < oooO0O0.OooO00o.size(); i2++) {
                this.OooO0O0.addPath(((InterfaceC0515Dd) oooO0O0.OooO00o.get(i2)).OooO0oO(), matrix);
            }
        }
        this.OooO0O0.computeBounds(this.OooO0Oo, false);
        float fOooOOOo = ((C4044oo0000OO) this.OooOO0).OooOOOo();
        RectF rectF2 = this.OooO0Oo;
        float f = fOooOOOo / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.OooO0Oo);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        O0000O00.OooO0O0("StrokeContent#getBounds");
    }

    public final void OooO0Oo(Matrix matrix) {
        O0000O00.OooO00o("StrokeContent#applyDashPattern");
        if (this.OooOO0o.isEmpty()) {
            O0000O00.OooO0O0("StrokeContent#applyDashPattern");
            return;
        }
        float fOooO0oO = C1862jF.OooO0oO(matrix);
        for (int i = 0; i < this.OooOO0o.size(); i++) {
            this.OooO0oo[i] = this.OooOO0o.get(i).OooO0oo().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.OooO0oo;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.OooO0oo;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.OooO0oo;
            fArr3[i] = fArr3[i] * fOooO0oO;
        }
        o0OO00OO<?, Float> o0oo00oo = this.OooOOO0;
        this.OooO.setPathEffect(new DashPathEffect(this.OooO0oo, o0oo00oo == null ? 0.0f : fOooO0oO * o0oo00oo.OooO0oo().floatValue()));
        O0000O00.OooO0O0("StrokeContent#applyDashPattern");
    }

    @Override // com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        O0000O00.OooO00o("StrokeContent#draw");
        if (C1862jF.OooO0oo(matrix)) {
            O0000O00.OooO0O0("StrokeContent#draw");
            return;
        }
        this.OooO.setAlpha(A6.OooO0Oo((int) ((((i / 255.0f) * ((C4666ooOoo0) this.OooOO0O).OooOOOo()) / 100.0f) * 255.0f), 0, 255));
        this.OooO.setStrokeWidth(((C4044oo0000OO) this.OooOO0).OooOOOo() * C1862jF.OooO0oO(matrix));
        if (this.OooO.getStrokeWidth() <= 0.0f) {
            O0000O00.OooO0O0("StrokeContent#draw");
            return;
        }
        OooO0Oo(matrix);
        o0OO00OO<ColorFilter, ColorFilter> o0oo00oo = this.OooOOO;
        if (o0oo00oo != null) {
            this.OooO.setColorFilter(o0oo00oo.OooO0oo());
        }
        for (int i2 = 0; i2 < this.OooO0oO.size(); i2++) {
            OooO0O0 oooO0O0 = this.OooO0oO.get(i2);
            if (oooO0O0.OooO0O0 != null) {
                OooO(canvas, oooO0O0, matrix);
            } else {
                O0000O00.OooO00o("StrokeContent#buildPath");
                this.OooO0O0.reset();
                for (int size = oooO0O0.OooO00o.size() - 1; size >= 0; size--) {
                    this.OooO0O0.addPath(((InterfaceC0515Dd) oooO0O0.OooO00o.get(size)).OooO0oO(), matrix);
                }
                O0000O00.OooO0O0("StrokeContent#buildPath");
                O0000O00.OooO00o("StrokeContent#drawPath");
                canvas.drawPath(this.OooO0O0, this.OooO);
                O0000O00.OooO0O0("StrokeContent#drawPath");
            }
        }
        O0000O00.OooO0O0("StrokeContent#draw");
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    @InterfaceC2877o0o000O0
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        o0OO00OO o0oo00oo;
        if (t == InterfaceC5509y.OooO0Oo) {
            o0oo00oo = this.OooOO0O;
        } else {
            if (t != InterfaceC5509y.OooOOo0) {
                if (t == InterfaceC5509y.OooOooo) {
                    o0OO00OO<ColorFilter, ColorFilter> o0oo00oo2 = this.OooOOO;
                    if (o0oo00oo2 != null) {
                        this.OooO0o.OooOooO(o0oo00oo2);
                    }
                    if (f == null) {
                        this.OooOOO = null;
                        return;
                    }
                    C5595zF c5595zF = new C5595zF(f);
                    this.OooOOO = c5595zF;
                    c5595zF.OooO00o(this);
                    this.OooO0o.OooOO0(this.OooOOO);
                    return;
                }
                return;
            }
            o0oo00oo = this.OooOO0;
        }
        o0oo00oo.OooOOO(f);
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public void OooO0oo(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1) {
        A6.OooOOO0(c4914oooooo0, i, list, c4914oooooo1, this);
    }
}
