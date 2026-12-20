package com.ninja.engine;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class DA {

    @InterfaceC1485da
    public o0OO00OO<Float, Float> OooO;
    public final Matrix OooO00o = new Matrix();
    public final Matrix OooO0O0;
    public final Matrix OooO0OO;
    public final Matrix OooO0Oo;

    @InterfaceC1485da
    public o0OO00OO<PointF, PointF> OooO0o;
    public final float[] OooO0o0;

    @InterfaceC1485da
    public o0OO00OO<?, PointF> OooO0oO;

    @InterfaceC1485da
    public o0OO00OO<C5185so, C5185so> OooO0oo;

    @InterfaceC1485da
    public o0OO00OO<Integer, Integer> OooOO0;

    @InterfaceC0711Ka
    public C4044oo0000OO OooOO0O;

    @InterfaceC0711Ka
    public C4044oo0000OO OooOO0o;

    @InterfaceC0711Ka
    public o0OO00OO<?, Float> OooOOO;

    @InterfaceC0711Ka
    public o0OO00OO<?, Float> OooOOO0;

    public DA(C2374o00O0O0 c2374o00O0O0) {
        this.OooO0o = c2374o00O0O0.OooO0OO() == null ? null : c2374o00O0O0.OooO0OO().OooO00o();
        this.OooO0oO = c2374o00O0O0.OooO0o() == null ? null : c2374o00O0O0.OooO0o().OooO00o();
        this.OooO0oo = c2374o00O0O0.OooO0oo() == null ? null : c2374o00O0O0.OooO0oo().OooO00o();
        this.OooO = c2374o00O0O0.OooO0oO() == null ? null : c2374o00O0O0.OooO0oO().OooO00o();
        C4044oo0000OO c4044oo0000OO = c2374o00O0O0.OooO() == null ? null : (C4044oo0000OO) c2374o00O0O0.OooO().OooO00o();
        this.OooOO0O = c4044oo0000OO;
        if (c4044oo0000OO != null) {
            this.OooO0O0 = new Matrix();
            this.OooO0OO = new Matrix();
            this.OooO0Oo = new Matrix();
            this.OooO0o0 = new float[9];
        } else {
            this.OooO0O0 = null;
            this.OooO0OO = null;
            this.OooO0Oo = null;
            this.OooO0o0 = null;
        }
        this.OooOO0o = c2374o00O0O0.OooOO0() == null ? null : (C4044oo0000OO) c2374o00O0O0.OooOO0().OooO00o();
        if (c2374o00O0O0.OooO0o0() != null) {
            this.OooOO0 = c2374o00O0O0.OooO0o0().OooO00o();
        }
        if (c2374o00O0O0.OooOO0O() != null) {
            this.OooOOO0 = c2374o00O0O0.OooOO0O().OooO00o();
        } else {
            this.OooOOO0 = null;
        }
        if (c2374o00O0O0.OooO0Oo() != null) {
            this.OooOOO = c2374o00O0O0.OooO0Oo().OooO00o();
        } else {
            this.OooOOO = null;
        }
    }

    @InterfaceC0711Ka
    public o0OO00OO<?, Float> OooO() {
        return this.OooOOO0;
    }

    public void OooO00o(AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        abstractC2699o0OO00oo.OooOO0(this.OooOO0);
        abstractC2699o0OO00oo.OooOO0(this.OooOOO0);
        abstractC2699o0OO00oo.OooOO0(this.OooOOO);
        abstractC2699o0OO00oo.OooOO0(this.OooO0o);
        abstractC2699o0OO00oo.OooOO0(this.OooO0oO);
        abstractC2699o0OO00oo.OooOO0(this.OooO0oo);
        abstractC2699o0OO00oo.OooOO0(this.OooO);
        abstractC2699o0OO00oo.OooOO0(this.OooOO0O);
        abstractC2699o0OO00oo.OooOO0(this.OooOO0o);
    }

    public void OooO0O0(o0OO00OO.OooO0O0 oooO0O0) {
        o0OO00OO<Integer, Integer> o0oo00oo = this.OooOO0;
        if (o0oo00oo != null) {
            o0oo00oo.OooO00o(oooO0O0);
        }
        o0OO00OO<?, Float> o0oo00oo2 = this.OooOOO0;
        if (o0oo00oo2 != null) {
            o0oo00oo2.OooO00o(oooO0O0);
        }
        o0OO00OO<?, Float> o0oo00oo3 = this.OooOOO;
        if (o0oo00oo3 != null) {
            o0oo00oo3.OooO00o(oooO0O0);
        }
        o0OO00OO<PointF, PointF> o0oo00oo4 = this.OooO0o;
        if (o0oo00oo4 != null) {
            o0oo00oo4.OooO00o(oooO0O0);
        }
        o0OO00OO<?, PointF> o0oo00oo5 = this.OooO0oO;
        if (o0oo00oo5 != null) {
            o0oo00oo5.OooO00o(oooO0O0);
        }
        o0OO00OO<C5185so, C5185so> o0oo00oo6 = this.OooO0oo;
        if (o0oo00oo6 != null) {
            o0oo00oo6.OooO00o(oooO0O0);
        }
        o0OO00OO<Float, Float> o0oo00oo7 = this.OooO;
        if (o0oo00oo7 != null) {
            o0oo00oo7.OooO00o(oooO0O0);
        }
        C4044oo0000OO c4044oo0000OO = this.OooOO0O;
        if (c4044oo0000OO != null) {
            c4044oo0000OO.OooO00o(oooO0O0);
        }
        C4044oo0000OO c4044oo0000OO2 = this.OooOO0o;
        if (c4044oo0000OO2 != null) {
            c4044oo0000OO2.OooO00o(oooO0O0);
        }
    }

    public <T> boolean OooO0OO(T t, @InterfaceC0711Ka F<T> f) {
        C4044oo0000OO c4044oo0000OO;
        o0OO00OO o0oo00oo;
        C4044oo0000OO c4044oo0000OO2;
        o0OO00OO<?, Float> o0oo00oo2;
        if (t == InterfaceC5509y.OooO0o0) {
            o0oo00oo = this.OooO0o;
            if (o0oo00oo == null) {
                this.OooO0o = new C5595zF(f, new PointF());
                return true;
            }
        } else if (t == InterfaceC5509y.OooO0o) {
            o0oo00oo = this.OooO0oO;
            if (o0oo00oo == null) {
                this.OooO0oO = new C5595zF(f, new PointF());
                return true;
            }
        } else {
            if (t == InterfaceC5509y.OooO0oO) {
                o0OO00OO<?, PointF> o0oo00oo3 = this.OooO0oO;
                if (o0oo00oo3 instanceof C0486Bu) {
                    ((C0486Bu) o0oo00oo3).OooOOo(f);
                    return true;
                }
            }
            if (t == InterfaceC5509y.OooO0oo) {
                o0OO00OO<?, PointF> o0oo00oo4 = this.OooO0oO;
                if (o0oo00oo4 instanceof C0486Bu) {
                    ((C0486Bu) o0oo00oo4).OooOOoo(f);
                    return true;
                }
            }
            if (t == InterfaceC5509y.OooOOO0) {
                o0oo00oo = this.OooO0oo;
                if (o0oo00oo == null) {
                    this.OooO0oo = new C5595zF(f, new C5185so());
                    return true;
                }
            } else if (t == InterfaceC5509y.OooOOO) {
                o0oo00oo = this.OooO;
                if (o0oo00oo == null) {
                    this.OooO = new C5595zF(f, Float.valueOf(0.0f));
                    return true;
                }
            } else {
                if (t != InterfaceC5509y.OooO0OO) {
                    if (t != InterfaceC5509y.OooOoOO || (o0oo00oo2 = this.OooOOO0) == null) {
                        if (t != InterfaceC5509y.OooOoo0 || (o0oo00oo2 = this.OooOOO) == null) {
                            if (t == InterfaceC5509y.OooOOOO && (c4044oo0000OO2 = this.OooOO0O) != null) {
                                if (c4044oo0000OO2 == null) {
                                    this.OooOO0O = new C4044oo0000OO(Collections.singletonList(new O0(Float.valueOf(0.0f))));
                                }
                                o0oo00oo = this.OooOO0O;
                            } else {
                                if (t != InterfaceC5509y.OooOOOo || (c4044oo0000OO = this.OooOO0o) == null) {
                                    return false;
                                }
                                if (c4044oo0000OO == null) {
                                    this.OooOO0o = new C4044oo0000OO(Collections.singletonList(new O0(Float.valueOf(0.0f))));
                                }
                                o0oo00oo = this.OooOO0o;
                            }
                        } else if (o0oo00oo2 == null) {
                            this.OooOOO = new C5595zF(f, 100);
                            return true;
                        }
                    } else if (o0oo00oo2 == null) {
                        this.OooOOO0 = new C5595zF(f, 100);
                        return true;
                    }
                    o0oo00oo2.OooOOO(f);
                    return true;
                }
                o0oo00oo = this.OooOO0;
                if (o0oo00oo == null) {
                    this.OooOO0 = new C5595zF(f, 100);
                    return true;
                }
            }
        }
        o0oo00oo.OooOOO(f);
        return true;
    }

    public final void OooO0Oo() {
        for (int i = 0; i < 9; i++) {
            this.OooO0o0[i] = 0.0f;
        }
    }

    public Matrix OooO0o() {
        this.OooO00o.reset();
        o0OO00OO<?, PointF> o0oo00oo = this.OooO0oO;
        if (o0oo00oo != null) {
            PointF pointFOooO0oo = o0oo00oo.OooO0oo();
            float f = pointFOooO0oo.x;
            if (f != 0.0f || pointFOooO0oo.y != 0.0f) {
                this.OooO00o.preTranslate(f, pointFOooO0oo.y);
            }
        }
        o0OO00OO<Float, Float> o0oo00oo2 = this.OooO;
        if (o0oo00oo2 != null) {
            float fFloatValue = o0oo00oo2 instanceof C5595zF ? o0oo00oo2.OooO0oo().floatValue() : ((C4044oo0000OO) o0oo00oo2).OooOOOo();
            if (fFloatValue != 0.0f) {
                this.OooO00o.preRotate(fFloatValue);
            }
        }
        if (this.OooOO0O != null) {
            C4044oo0000OO c4044oo0000OO = this.OooOO0o;
            float fCos = c4044oo0000OO == null ? 0.0f : (float) Math.cos(Math.toRadians((-c4044oo0000OO.OooOOOo()) + 90.0f));
            C4044oo0000OO c4044oo0000OO2 = this.OooOO0o;
            float fSin = c4044oo0000OO2 == null ? 1.0f : (float) Math.sin(Math.toRadians((-c4044oo0000OO2.OooOOOo()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.OooOO0O.OooOOOo()));
            OooO0Oo();
            float[] fArr = this.OooO0o0;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.OooO0O0.setValues(fArr);
            OooO0Oo();
            float[] fArr2 = this.OooO0o0;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.OooO0OO.setValues(fArr2);
            OooO0Oo();
            float[] fArr3 = this.OooO0o0;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.OooO0Oo.setValues(fArr3);
            this.OooO0OO.preConcat(this.OooO0O0);
            this.OooO0Oo.preConcat(this.OooO0OO);
            this.OooO00o.preConcat(this.OooO0Oo);
        }
        o0OO00OO<C5185so, C5185so> o0oo00oo3 = this.OooO0oo;
        if (o0oo00oo3 != null) {
            C5185so c5185soOooO0oo = o0oo00oo3.OooO0oo();
            if (c5185soOooO0oo.OooO0O0() != 1.0f || c5185soOooO0oo.OooO0OO() != 1.0f) {
                this.OooO00o.preScale(c5185soOooO0oo.OooO0O0(), c5185soOooO0oo.OooO0OO());
            }
        }
        o0OO00OO<PointF, PointF> o0oo00oo4 = this.OooO0o;
        if (o0oo00oo4 != null) {
            PointF pointFOooO0oo2 = o0oo00oo4.OooO0oo();
            float f3 = pointFOooO0oo2.x;
            if (f3 != 0.0f || pointFOooO0oo2.y != 0.0f) {
                this.OooO00o.preTranslate(-f3, -pointFOooO0oo2.y);
            }
        }
        return this.OooO00o;
    }

    @InterfaceC0711Ka
    public o0OO00OO<?, Float> OooO0o0() {
        return this.OooOOO;
    }

    public Matrix OooO0oO(float f) {
        o0OO00OO<?, PointF> o0oo00oo = this.OooO0oO;
        PointF pointFOooO0oo = o0oo00oo == null ? null : o0oo00oo.OooO0oo();
        o0OO00OO<C5185so, C5185so> o0oo00oo2 = this.OooO0oo;
        C5185so c5185soOooO0oo = o0oo00oo2 == null ? null : o0oo00oo2.OooO0oo();
        this.OooO00o.reset();
        if (pointFOooO0oo != null) {
            this.OooO00o.preTranslate(pointFOooO0oo.x * f, pointFOooO0oo.y * f);
        }
        if (c5185soOooO0oo != null) {
            double d = f;
            this.OooO00o.preScale((float) Math.pow(c5185soOooO0oo.OooO0O0(), d), (float) Math.pow(c5185soOooO0oo.OooO0OO(), d));
        }
        o0OO00OO<Float, Float> o0oo00oo3 = this.OooO;
        if (o0oo00oo3 != null) {
            float fFloatValue = o0oo00oo3.OooO0oo().floatValue();
            o0OO00OO<PointF, PointF> o0oo00oo4 = this.OooO0o;
            PointF pointFOooO0oo2 = o0oo00oo4 != null ? o0oo00oo4.OooO0oo() : null;
            this.OooO00o.preRotate(fFloatValue * f, pointFOooO0oo2 == null ? 0.0f : pointFOooO0oo2.x, pointFOooO0oo2 != null ? pointFOooO0oo2.y : 0.0f);
        }
        return this.OooO00o;
    }

    @InterfaceC0711Ka
    public o0OO00OO<?, Integer> OooO0oo() {
        return this.OooOO0;
    }

    public void OooOO0(float f) {
        o0OO00OO<Integer, Integer> o0oo00oo = this.OooOO0;
        if (o0oo00oo != null) {
            o0oo00oo.OooOOO0(f);
        }
        o0OO00OO<?, Float> o0oo00oo2 = this.OooOOO0;
        if (o0oo00oo2 != null) {
            o0oo00oo2.OooOOO0(f);
        }
        o0OO00OO<?, Float> o0oo00oo3 = this.OooOOO;
        if (o0oo00oo3 != null) {
            o0oo00oo3.OooOOO0(f);
        }
        o0OO00OO<PointF, PointF> o0oo00oo4 = this.OooO0o;
        if (o0oo00oo4 != null) {
            o0oo00oo4.OooOOO0(f);
        }
        o0OO00OO<?, PointF> o0oo00oo5 = this.OooO0oO;
        if (o0oo00oo5 != null) {
            o0oo00oo5.OooOOO0(f);
        }
        o0OO00OO<C5185so, C5185so> o0oo00oo6 = this.OooO0oo;
        if (o0oo00oo6 != null) {
            o0oo00oo6.OooOOO0(f);
        }
        o0OO00OO<Float, Float> o0oo00oo7 = this.OooO;
        if (o0oo00oo7 != null) {
            o0oo00oo7.OooOOO0(f);
        }
        C4044oo0000OO c4044oo0000OO = this.OooOO0O;
        if (c4044oo0000OO != null) {
            c4044oo0000OO.OooOOO0(f);
        }
        C4044oo0000OO c4044oo0000OO2 = this.OooOO0o;
        if (c4044oo0000OO2 != null) {
            c4044oo0000OO2.OooOOO0(f);
        }
    }
}
