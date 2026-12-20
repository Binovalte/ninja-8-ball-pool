package com.ninja.engine;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.Jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0703Jq {
    public final C1084Tq[] OooO00o = new C1084Tq[4];
    public final Matrix[] OooO0O0 = new Matrix[4];
    public final Matrix[] OooO0OO = new Matrix[4];
    public final PointF OooO0Oo = new PointF();
    public final Path OooO0o0 = new Path();
    public final Path OooO0o = new Path();
    public final C1084Tq OooO0oO = new C1084Tq();
    public final float[] OooO0oo = new float[2];
    public final float[] OooO = new float[2];
    public final Path OooOO0 = new Path();
    public final Path OooOO0O = new Path();
    public boolean OooOO0o = true;

    /* JADX INFO: renamed from: com.ninja.engine.Jq$OooO00o */
    public static class OooO00o {
        public static final C0703Jq OooO00o = new C0703Jq();
    }

    /* JADX INFO: renamed from: com.ninja.engine.Jq$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public interface OooO0O0 {
        void OooO00o(C1084Tq c1084Tq, Matrix matrix, int i);

        void OooO0O0(C1084Tq c1084Tq, Matrix matrix, int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Jq$OooO0OO */
    public static final class OooO0OO {

        @InterfaceC1485da
        public final C0668Iq OooO00o;

        @InterfaceC1485da
        public final Path OooO0O0;

        @InterfaceC1485da
        public final RectF OooO0OO;

        @InterfaceC0711Ka
        public final OooO0O0 OooO0Oo;
        public final float OooO0o0;

        public OooO0OO(@InterfaceC1485da C0668Iq c0668Iq, float f, RectF rectF, @InterfaceC0711Ka OooO0O0 oooO0O0, Path path) {
            this.OooO0Oo = oooO0O0;
            this.OooO00o = c0668Iq;
            this.OooO0o0 = f;
            this.OooO0OO = rectF;
            this.OooO0O0 = path;
        }
    }

    public C0703Jq() {
        for (int i = 0; i < 4; i++) {
            this.OooO00o[i] = new C1084Tq();
            this.OooO0O0[i] = new Matrix();
            this.OooO0OO[i] = new Matrix();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @XD
    @InterfaceC1485da
    public static C0703Jq OooOO0O() {
        return OooO00o.OooO00o;
    }

    public final float OooO(@InterfaceC1485da RectF rectF, int i) {
        float fCenterX;
        float f;
        float[] fArr = this.OooO0oo;
        C1084Tq c1084Tq = this.OooO00o[i];
        fArr[0] = c1084Tq.OooO0OO;
        fArr[1] = c1084Tq.OooO0Oo;
        this.OooO0O0[i].mapPoints(fArr);
        if (i == 1 || i == 3) {
            fCenterX = rectF.centerX();
            f = this.OooO0oo[0];
        } else {
            fCenterX = rectF.centerY();
            f = this.OooO0oo[1];
        }
        return Math.abs(fCenterX - f);
    }

    public final float OooO00o(int i) {
        return ((i + 1) % 4) * 90;
    }

    public final void OooO0O0(@InterfaceC1485da OooO0OO oooO0OO, int i) {
        this.OooO0oo[0] = this.OooO00o[i].OooOO0o();
        this.OooO0oo[1] = this.OooO00o[i].OooOOO0();
        this.OooO0O0[i].mapPoints(this.OooO0oo);
        Path path = oooO0OO.OooO0O0;
        float[] fArr = this.OooO0oo;
        if (i == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.OooO00o[i].OooO0Oo(this.OooO0O0[i], oooO0OO.OooO0O0);
        OooO0O0 oooO0O0 = oooO0OO.OooO0Oo;
        if (oooO0O0 != null) {
            oooO0O0.OooO00o(this.OooO00o[i], this.OooO0O0[i], i);
        }
    }

    public final void OooO0OO(@InterfaceC1485da OooO0OO oooO0OO, int i) {
        C1084Tq c1084Tq;
        Matrix matrix;
        Path path;
        int i2 = (i + 1) % 4;
        this.OooO0oo[0] = this.OooO00o[i].OooOO0();
        this.OooO0oo[1] = this.OooO00o[i].OooOO0O();
        this.OooO0O0[i].mapPoints(this.OooO0oo);
        this.OooO[0] = this.OooO00o[i2].OooOO0o();
        this.OooO[1] = this.OooO00o[i2].OooOOO0();
        this.OooO0O0[i2].mapPoints(this.OooO);
        float[] fArr = this.OooO0oo;
        float f = fArr[0];
        float[] fArr2 = this.OooO;
        float fMax = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fOooO = OooO(oooO0OO.OooO0OO, i);
        this.OooO0oO.OooOOo0(0.0f, 0.0f);
        C3723oOOoOoO0 c3723oOOoOoO0OooOO0 = OooOO0(i, oooO0OO.OooO00o);
        c3723oOOoOoO0OooOO0.OooO0Oo(fMax, fOooO, oooO0OO.OooO0o0, this.OooO0oO);
        this.OooOO0.reset();
        this.OooO0oO.OooO0Oo(this.OooO0OO[i], this.OooOO0);
        if (this.OooOO0o && (c3723oOOoOoO0OooOO0.OooO0OO() || OooOO0o(this.OooOO0, i) || OooOO0o(this.OooOO0, i2))) {
            Path path2 = this.OooOO0;
            path2.op(path2, this.OooO0o, Path.Op.DIFFERENCE);
            this.OooO0oo[0] = this.OooO0oO.OooOO0o();
            this.OooO0oo[1] = this.OooO0oO.OooOOO0();
            this.OooO0OO[i].mapPoints(this.OooO0oo);
            Path path3 = this.OooO0o0;
            float[] fArr3 = this.OooO0oo;
            path3.moveTo(fArr3[0], fArr3[1]);
            c1084Tq = this.OooO0oO;
            matrix = this.OooO0OO[i];
            path = this.OooO0o0;
        } else {
            c1084Tq = this.OooO0oO;
            matrix = this.OooO0OO[i];
            path = oooO0OO.OooO0O0;
        }
        c1084Tq.OooO0Oo(matrix, path);
        OooO0O0 oooO0O0 = oooO0OO.OooO0Oo;
        if (oooO0O0 != null) {
            oooO0O0.OooO0O0(this.OooO0oO, this.OooO0OO[i], i);
        }
    }

    public void OooO0Oo(C0668Iq c0668Iq, float f, RectF rectF, @InterfaceC1485da Path path) {
        OooO0o0(c0668Iq, f, rectF, null, path);
    }

    public final void OooO0o(int i, @InterfaceC1485da RectF rectF, @InterfaceC1485da PointF pointF) {
        float f;
        float f2;
        if (i != 1) {
            if (i != 2) {
                f = i != 3 ? rectF.right : rectF.left;
                f2 = rectF.top;
            } else {
                f = rectF.left;
            }
            pointF.set(f, f2);
        }
        f = rectF.right;
        f2 = rectF.bottom;
        pointF.set(f, f2);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooO0o0(C0668Iq c0668Iq, float f, RectF rectF, OooO0O0 oooO0O0, @InterfaceC1485da Path path) {
        path.rewind();
        this.OooO0o0.rewind();
        this.OooO0o.rewind();
        this.OooO0o.addRect(rectF, Path.Direction.CW);
        OooO0OO oooO0OO = new OooO0OO(c0668Iq, f, rectF, oooO0O0, path);
        for (int i = 0; i < 4; i++) {
            OooOOO0(oooO0OO, i);
            OooOOOO(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            OooO0O0(oooO0OO, i2);
            OooO0OO(oooO0OO, i2);
        }
        path.close();
        this.OooO0o0.close();
        if (this.OooO0o0.isEmpty()) {
            return;
        }
        path.op(this.OooO0o0, Path.Op.UNION);
    }

    public final InterfaceC3335oO0OoO00 OooO0oO(int i, @InterfaceC1485da C0668Iq c0668Iq) {
        if (i == 1) {
            return c0668Iq.OooOO0o();
        }
        if (i != 2) {
            return i != 3 ? c0668Iq.OooOo00() : c0668Iq.OooOOo();
        }
        return c0668Iq.OooOO0();
    }

    public final C3334oO0OoO0 OooO0oo(int i, @InterfaceC1485da C0668Iq c0668Iq) {
        if (i == 1) {
            return c0668Iq.OooOO0O();
        }
        if (i != 2) {
            return i != 3 ? c0668Iq.OooOOoo() : c0668Iq.OooOOo0();
        }
        return c0668Iq.OooO();
    }

    public final C3723oOOoOoO0 OooOO0(int i, @InterfaceC1485da C0668Iq c0668Iq) {
        if (i == 1) {
            return c0668Iq.OooO0oo();
        }
        if (i != 2) {
            return i != 3 ? c0668Iq.OooOOOO() : c0668Iq.OooOOOo();
        }
        return c0668Iq.OooOOO();
    }

    @InterfaceC1300am(19)
    public final boolean OooOO0o(Path path, int i) {
        this.OooOO0O.reset();
        this.OooO00o[i].OooO0Oo(this.OooO0O0[i], this.OooOO0O);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.OooOO0O.computeBounds(rectF, true);
        path.op(this.OooOO0O, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    public void OooOOO(boolean z) {
        this.OooOO0o = z;
    }

    public final void OooOOO0(@InterfaceC1485da OooO0OO oooO0OO, int i) {
        OooO0oo(i, oooO0OO.OooO00o).OooO0OO(this.OooO00o[i], 90.0f, oooO0OO.OooO0o0, oooO0OO.OooO0OO, OooO0oO(i, oooO0OO.OooO00o));
        float fOooO00o = OooO00o(i);
        this.OooO0O0[i].reset();
        OooO0o(i, oooO0OO.OooO0OO, this.OooO0Oo);
        Matrix matrix = this.OooO0O0[i];
        PointF pointF = this.OooO0Oo;
        matrix.setTranslate(pointF.x, pointF.y);
        this.OooO0O0[i].preRotate(fOooO00o);
    }

    public final void OooOOOO(int i) {
        this.OooO0oo[0] = this.OooO00o[i].OooOO0();
        this.OooO0oo[1] = this.OooO00o[i].OooOO0O();
        this.OooO0O0[i].mapPoints(this.OooO0oo);
        float fOooO00o = OooO00o(i);
        this.OooO0OO[i].reset();
        Matrix matrix = this.OooO0OO[i];
        float[] fArr = this.OooO0oo;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.OooO0OO[i].preRotate(fOooO00o);
    }
}
