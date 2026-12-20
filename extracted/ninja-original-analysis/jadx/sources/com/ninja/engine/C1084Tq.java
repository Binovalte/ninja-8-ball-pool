package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Tq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1084Tq {
    public static final float OooOO0 = 270.0f;
    public static final float OooOO0O = 180.0f;
    public boolean OooO;

    @Deprecated
    public float OooO00o;

    @Deprecated
    public float OooO0O0;

    @Deprecated
    public float OooO0OO;

    @Deprecated
    public float OooO0Oo;

    @Deprecated
    public float OooO0o;

    @Deprecated
    public float OooO0o0;
    public final List<AbstractC1088OooO0oo> OooO0oO = new ArrayList();
    public final List<OooOO0> OooO0oo = new ArrayList();

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO */
    public static class OooO extends AbstractC1088OooO0oo {

        @Deprecated
        public float OooO0O0;

        @Deprecated
        public float OooO0OO;

        @Deprecated
        public float OooO0Oo;

        @Deprecated
        public float OooO0o0;

        private float OooO() {
            return this.OooO0o0;
        }

        private float OooO0oo() {
            return this.OooO0Oo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void OooOO0o(float f) {
            this.OooO0Oo = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void OooOOO0(float f) {
            this.OooO0o0 = f;
        }

        @Override // com.ninja.engine.C1084Tq.AbstractC1088OooO0oo
        public void OooO00o(@InterfaceC1485da Matrix matrix, @InterfaceC1485da Path path) {
            Matrix matrix2 = this.OooO00o;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(OooO0o(), OooO0oO(), OooO0oo(), OooO());
            path.transform(matrix);
        }

        public final float OooO0o() {
            return this.OooO0O0;
        }

        public final float OooO0oO() {
            return this.OooO0OO;
        }

        public final void OooOO0(float f) {
            this.OooO0O0 = f;
        }

        public final void OooOO0O(float f) {
            this.OooO0OO = f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO00o */
    public class OooO00o extends OooOO0 {
        public final /* synthetic */ List OooO0OO;
        public final /* synthetic */ Matrix OooO0Oo;

        public OooO00o(List list, Matrix matrix) {
            this.OooO0OO = list;
            this.OooO0Oo = matrix;
        }

        @Override // com.ninja.engine.C1084Tq.OooOO0
        public void OooO00o(Matrix matrix, C0582Fq c0582Fq, int i, Canvas canvas) {
            Iterator it = this.OooO0OO.iterator();
            while (it.hasNext()) {
                ((OooOO0) it.next()).OooO00o(this.OooO0Oo, c0582Fq, i, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO0O0 */
    public static class OooO0O0 extends OooOO0 {
        public final C1086OooO0o0 OooO0OO;

        public OooO0O0(C1086OooO0o0 c1086OooO0o0) {
            this.OooO0OO = c1086OooO0o0;
        }

        @Override // com.ninja.engine.C1084Tq.OooOO0
        public void OooO00o(Matrix matrix, @InterfaceC1485da C0582Fq c0582Fq, int i, @InterfaceC1485da Canvas canvas) {
            c0582Fq.OooO00o(canvas, matrix, new RectF(this.OooO0OO.OooOO0O(), this.OooO0OO.OooOOOO(), this.OooO0OO.OooOO0o(), this.OooO0OO.OooOO0()), i, this.OooO0OO.OooOOO0(), this.OooO0OO.OooOOO());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO0OO */
    public static class OooO0OO extends OooOO0 {
        public final C1087OooO0oO OooO0OO;
        public final C1087OooO0oO OooO0Oo;
        public final float OooO0o;
        public final float OooO0o0;

        public OooO0OO(C1087OooO0oO c1087OooO0oO, C1087OooO0oO c1087OooO0oO2, float f, float f2) {
            this.OooO0OO = c1087OooO0oO;
            this.OooO0Oo = c1087OooO0oO2;
            this.OooO0o0 = f;
            this.OooO0o = f2;
        }

        @Override // com.ninja.engine.C1084Tq.OooOO0
        public void OooO00o(Matrix matrix, C0582Fq c0582Fq, int i, Canvas canvas) {
            float fOooO0o0 = OooO0o0();
            if (fOooO0o0 > 0.0f) {
                return;
            }
            double dHypot = Math.hypot(this.OooO0OO.OooO0O0 - this.OooO0o0, this.OooO0OO.OooO0OO - this.OooO0o);
            double dHypot2 = Math.hypot(this.OooO0Oo.OooO0O0 - this.OooO0OO.OooO0O0, this.OooO0Oo.OooO0OO - this.OooO0OO.OooO0OO);
            float fMin = (float) Math.min(i, Math.min(dHypot, dHypot2));
            double d = fMin;
            double dTan = Math.tan(Math.toRadians((-fOooO0o0) / 2.0f)) * d;
            if (dHypot > dTan) {
                RectF rectF = new RectF(0.0f, 0.0f, (float) (dHypot - dTan), 0.0f);
                this.OooO00o.set(matrix);
                this.OooO00o.preTranslate(this.OooO0o0, this.OooO0o);
                this.OooO00o.preRotate(OooO0Oo());
                c0582Fq.OooO0O0(canvas, this.OooO00o, rectF, i);
            }
            float f = 2.0f * fMin;
            RectF rectF2 = new RectF(0.0f, 0.0f, f, f);
            this.OooO00o.set(matrix);
            this.OooO00o.preTranslate(this.OooO0OO.OooO0O0, this.OooO0OO.OooO0OO);
            this.OooO00o.preRotate(OooO0Oo());
            this.OooO00o.preTranslate((float) ((-dTan) - d), (-2.0f) * fMin);
            c0582Fq.OooO0OO(canvas, this.OooO00o, rectF2, (int) fMin, 450.0f, fOooO0o0, new float[]{(float) (d + dTan), f});
            if (dHypot2 > dTan) {
                RectF rectF3 = new RectF(0.0f, 0.0f, (float) (dHypot2 - dTan), 0.0f);
                this.OooO00o.set(matrix);
                this.OooO00o.preTranslate(this.OooO0OO.OooO0O0, this.OooO0OO.OooO0OO);
                this.OooO00o.preRotate(OooO0OO());
                this.OooO00o.preTranslate((float) dTan, 0.0f);
                c0582Fq.OooO0O0(canvas, this.OooO00o, rectF3, i);
            }
        }

        public float OooO0OO() {
            return (float) Math.toDegrees(Math.atan((this.OooO0Oo.OooO0OO - this.OooO0OO.OooO0OO) / (this.OooO0Oo.OooO0O0 - this.OooO0OO.OooO0O0)));
        }

        public float OooO0Oo() {
            return (float) Math.toDegrees(Math.atan((this.OooO0OO.OooO0OO - this.OooO0o) / (this.OooO0OO.OooO0O0 - this.OooO0o0)));
        }

        public float OooO0o0() {
            float fOooO0OO = ((OooO0OO() - OooO0Oo()) + 360.0f) % 360.0f;
            return fOooO0OO <= 180.0f ? fOooO0OO : fOooO0OO - 360.0f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO0Oo, reason: case insensitive filesystem */
    public static class C1085OooO0Oo extends OooOO0 {
        public final C1087OooO0oO OooO0OO;
        public final float OooO0Oo;
        public final float OooO0o0;

        public C1085OooO0Oo(C1087OooO0oO c1087OooO0oO, float f, float f2) {
            this.OooO0OO = c1087OooO0oO;
            this.OooO0Oo = f;
            this.OooO0o0 = f2;
        }

        @Override // com.ninja.engine.C1084Tq.OooOO0
        public void OooO00o(Matrix matrix, @InterfaceC1485da C0582Fq c0582Fq, int i, @InterfaceC1485da Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.OooO0OO.OooO0OO - this.OooO0o0, this.OooO0OO.OooO0O0 - this.OooO0Oo), 0.0f);
            this.OooO00o.set(matrix);
            this.OooO00o.preTranslate(this.OooO0Oo, this.OooO0o0);
            this.OooO00o.preRotate(OooO0OO());
            c0582Fq.OooO0O0(canvas, this.OooO00o, rectF, i);
        }

        public float OooO0OO() {
            return (float) Math.toDegrees(Math.atan((this.OooO0OO.OooO0OO - this.OooO0o0) / (this.OooO0OO.OooO0O0 - this.OooO0Oo)));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO0o */
    public static class OooO0o extends AbstractC1088OooO0oo {
        public float OooO0O0;
        public float OooO0OO;
        public float OooO0Oo;
        public float OooO0o;
        public float OooO0o0;
        public float OooO0oO;

        public OooO0o(float f, float f2, float f3, float f4, float f5, float f6) {
            OooO0oo(f);
            OooOO0(f2);
            OooO(f3);
            OooOO0O(f4);
            OooOO0o(f5);
            OooOOO0(f6);
        }

        public final void OooO(float f) {
            this.OooO0Oo = f;
        }

        @Override // com.ninja.engine.C1084Tq.AbstractC1088OooO0oo
        public void OooO00o(@InterfaceC1485da Matrix matrix, @InterfaceC1485da Path path) {
            Matrix matrix2 = this.OooO00o;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO);
            path.transform(matrix);
        }

        public final float OooO0O0() {
            return this.OooO0O0;
        }

        public final float OooO0OO() {
            return this.OooO0Oo;
        }

        public final float OooO0Oo() {
            return this.OooO0OO;
        }

        public final float OooO0o() {
            return this.OooO0o;
        }

        public final float OooO0o0() {
            return this.OooO0OO;
        }

        public final float OooO0oO() {
            return this.OooO0oO;
        }

        public final void OooO0oo(float f) {
            this.OooO0O0 = f;
        }

        public final void OooOO0(float f) {
            this.OooO0OO = f;
        }

        public final void OooOO0O(float f) {
            this.OooO0o0 = f;
        }

        public final void OooOO0o(float f) {
            this.OooO0o = f;
        }

        public final void OooOOO0(float f) {
            this.OooO0oO = f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO0o0, reason: case insensitive filesystem */
    public static class C1086OooO0o0 extends AbstractC1088OooO0oo {
        public static final RectF OooO0oo = new RectF();

        @Deprecated
        public float OooO0O0;

        @Deprecated
        public float OooO0OO;

        @Deprecated
        public float OooO0Oo;

        @Deprecated
        public float OooO0o;

        @Deprecated
        public float OooO0o0;

        @Deprecated
        public float OooO0oO;

        public C1086OooO0o0(float f, float f2, float f3, float f4) {
            OooOOo0(f);
            OooOo0(f2);
            OooOOo(f3);
            OooOOOo(f4);
        }

        @Override // com.ninja.engine.C1084Tq.AbstractC1088OooO0oo
        public void OooO00o(@InterfaceC1485da Matrix matrix, @InterfaceC1485da Path path) {
            Matrix matrix2 = this.OooO00o;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = OooO0oo;
            rectF.set(OooOO0O(), OooOOOO(), OooOO0o(), OooOO0());
            path.arcTo(rectF, OooOOO0(), OooOOO(), false);
            path.transform(matrix);
        }

        public final float OooOO0() {
            return this.OooO0o0;
        }

        public final float OooOO0O() {
            return this.OooO0O0;
        }

        public final float OooOO0o() {
            return this.OooO0Oo;
        }

        public final float OooOOO() {
            return this.OooO0oO;
        }

        public final float OooOOO0() {
            return this.OooO0o;
        }

        public final float OooOOOO() {
            return this.OooO0OO;
        }

        public final void OooOOOo(float f) {
            this.OooO0o0 = f;
        }

        public final void OooOOo(float f) {
            this.OooO0Oo = f;
        }

        public final void OooOOo0(float f) {
            this.OooO0O0 = f;
        }

        public final void OooOOoo(float f) {
            this.OooO0o = f;
        }

        public final void OooOo0(float f) {
            this.OooO0OO = f;
        }

        public final void OooOo00(float f) {
            this.OooO0oO = f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO0oO, reason: case insensitive filesystem */
    public static class C1087OooO0oO extends AbstractC1088OooO0oo {
        public float OooO0O0;
        public float OooO0OO;

        @Override // com.ninja.engine.C1084Tq.AbstractC1088OooO0oo
        public void OooO00o(@InterfaceC1485da Matrix matrix, @InterfaceC1485da Path path) {
            Matrix matrix2 = this.OooO00o;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.OooO0O0, this.OooO0OO);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooO0oo, reason: case insensitive filesystem */
    public static abstract class AbstractC1088OooO0oo {
        public final Matrix OooO00o = new Matrix();

        public abstract void OooO00o(Matrix matrix, Path path);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tq$OooOO0 */
    public static abstract class OooOO0 {
        public static final Matrix OooO0O0 = new Matrix();
        public final Matrix OooO00o = new Matrix();

        public abstract void OooO00o(Matrix matrix, C0582Fq c0582Fq, int i, Canvas canvas);

        public final void OooO0O0(C0582Fq c0582Fq, int i, Canvas canvas) {
            OooO00o(OooO0O0, c0582Fq, i, canvas);
        }
    }

    public C1084Tq() {
        OooOOo0(0.0f, 0.0f);
    }

    public final float OooO() {
        return this.OooO0o;
    }

    public void OooO00o(float f, float f2, float f3, float f4, float f5, float f6) {
        C1086OooO0o0 c1086OooO0o0 = new C1086OooO0o0(f, f2, f3, f4);
        c1086OooO0o0.OooOOoo(f5);
        c1086OooO0o0.OooOo00(f6);
        this.OooO0oO.add(c1086OooO0o0);
        OooO0O0 oooO0O0 = new OooO0O0(c1086OooO0o0);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        OooO0OO(oooO0O0, f5, z ? (180.0f + f7) % 360.0f : f7);
        double d = f7;
        OooOo0(((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))));
        OooOo0O(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))));
    }

    public final void OooO0O0(float f) {
        if (OooO0oo() == f) {
            return;
        }
        float fOooO0oo = ((f - OooO0oo()) + 360.0f) % 360.0f;
        if (fOooO0oo > 180.0f) {
            return;
        }
        C1086OooO0o0 c1086OooO0o0 = new C1086OooO0o0(OooOO0(), OooOO0O(), OooOO0(), OooOO0O());
        c1086OooO0o0.OooOOoo(OooO0oo());
        c1086OooO0o0.OooOo00(fOooO0oo);
        this.OooO0oo.add(new OooO0O0(c1086OooO0o0));
        OooOOoo(f);
    }

    public final void OooO0OO(OooOO0 oooOO0, float f, float f2) {
        OooO0O0(f);
        this.OooO0oo.add(oooOO0);
        OooOOoo(f2);
    }

    public void OooO0Oo(Matrix matrix, Path path) {
        int size = this.OooO0oO.size();
        for (int i = 0; i < size; i++) {
            this.OooO0oO.get(i).OooO00o(matrix, path);
        }
    }

    @InterfaceC1485da
    public OooOO0 OooO0o(Matrix matrix) {
        OooO0O0(OooO());
        return new OooO00o(new ArrayList(this.OooO0oo), new Matrix(matrix));
    }

    public boolean OooO0o0() {
        return this.OooO;
    }

    @InterfaceC1300am(21)
    public void OooO0oO(float f, float f2, float f3, float f4, float f5, float f6) {
        this.OooO0oO.add(new OooO0o(f, f2, f3, f4, f5, f6));
        this.OooO = true;
        OooOo0(f5);
        OooOo0O(f6);
    }

    public final float OooO0oo() {
        return this.OooO0o0;
    }

    public float OooOO0() {
        return this.OooO0OO;
    }

    public float OooOO0O() {
        return this.OooO0Oo;
    }

    public float OooOO0o() {
        return this.OooO00o;
    }

    public void OooOOO(float f, float f2) {
        C1087OooO0oO c1087OooO0oO = new C1087OooO0oO();
        c1087OooO0oO.OooO0O0 = f;
        c1087OooO0oO.OooO0OO = f2;
        this.OooO0oO.add(c1087OooO0oO);
        C1085OooO0Oo c1085OooO0Oo = new C1085OooO0Oo(c1087OooO0oO, OooOO0(), OooOO0O());
        OooO0OO(c1085OooO0Oo, c1085OooO0Oo.OooO0OO() + 270.0f, c1085OooO0Oo.OooO0OO() + 270.0f);
        OooOo0(f);
        OooOo0O(f2);
    }

    public float OooOOO0() {
        return this.OooO0O0;
    }

    public void OooOOOO(float f, float f2, float f3, float f4) {
        if ((Math.abs(f - OooOO0()) < 0.001f && Math.abs(f2 - OooOO0O()) < 0.001f) || (Math.abs(f - f3) < 0.001f && Math.abs(f2 - f4) < 0.001f)) {
            OooOOO(f3, f4);
            return;
        }
        C1087OooO0oO c1087OooO0oO = new C1087OooO0oO();
        c1087OooO0oO.OooO0O0 = f;
        c1087OooO0oO.OooO0OO = f2;
        this.OooO0oO.add(c1087OooO0oO);
        C1087OooO0oO c1087OooO0oO2 = new C1087OooO0oO();
        c1087OooO0oO2.OooO0O0 = f3;
        c1087OooO0oO2.OooO0OO = f4;
        this.OooO0oO.add(c1087OooO0oO2);
        OooO0OO oooO0OO = new OooO0OO(c1087OooO0oO, c1087OooO0oO2, OooOO0(), OooOO0O());
        if (oooO0OO.OooO0o0() > 0.0f) {
            OooOOO(f, f2);
            OooOOO(f3, f4);
        } else {
            OooO0OO(oooO0OO, oooO0OO.OooO0Oo() + 270.0f, oooO0OO.OooO0OO() + 270.0f);
            OooOo0(f3);
            OooOo0O(f4);
        }
    }

    @InterfaceC1300am(21)
    public void OooOOOo(float f, float f2, float f3, float f4) {
        OooO oooO = new OooO();
        oooO.OooOO0(f);
        oooO.OooOO0O(f2);
        oooO.OooOO0o(f3);
        oooO.OooOOO0(f4);
        this.OooO0oO.add(oooO);
        this.OooO = true;
        OooOo0(f3);
        OooOo0O(f4);
    }

    public void OooOOo(float f, float f2, float f3, float f4) {
        OooOo0o(f);
        OooOo(f2);
        OooOo0(f);
        OooOo0O(f2);
        OooOOoo(f3);
        OooOo00((f3 + f4) % 360.0f);
        this.OooO0oO.clear();
        this.OooO0oo.clear();
        this.OooO = false;
    }

    public void OooOOo0(float f, float f2) {
        OooOOo(f, f2, 270.0f, 0.0f);
    }

    public final void OooOOoo(float f) {
        this.OooO0o0 = f;
    }

    public final void OooOo(float f) {
        this.OooO0O0 = f;
    }

    public final void OooOo0(float f) {
        this.OooO0OO = f;
    }

    public final void OooOo00(float f) {
        this.OooO0o = f;
    }

    public final void OooOo0O(float f) {
        this.OooO0Oo = f;
    }

    public final void OooOo0o(float f) {
        this.OooO00o = f;
    }

    public C1084Tq(float f, float f2) {
        OooOOo0(f, f2);
    }
}
