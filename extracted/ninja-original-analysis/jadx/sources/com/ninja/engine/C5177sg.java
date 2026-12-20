package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5177sg implements InterfaceC0515Dd, o0OO00OO.OooO0O0, InterfaceC4917oooooo0o {
    public static final float OooOOOO = 0.47829f;
    public static final float OooOOOo = 0.25f;

    @InterfaceC0711Ka
    public final o0OO00OO<?, Float> OooO;
    public final String OooO0O0;
    public final C1937k OooO0OO;
    public final C5239tg.OooO00o OooO0Oo;
    public final o0OO00OO<?, Float> OooO0o;
    public final boolean OooO0o0;
    public final o0OO00OO<?, PointF> OooO0oO;
    public final o0OO00OO<?, Float> OooO0oo;
    public final o0OO00OO<?, Float> OooOO0;

    @InterfaceC0711Ka
    public final o0OO00OO<?, Float> OooOO0O;
    public final o0OO00OO<?, Float> OooOO0o;
    public boolean OooOOO;
    public final Path OooO00o = new Path();
    public C3219oO00o00 OooOOO0 = new C3219oO00o00();

    /* JADX INFO: renamed from: com.ninja.engine.sg$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C5239tg.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[C5239tg.OooO00o.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C5239tg.OooO00o.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C5177sg(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo, C5239tg c5239tg) {
        o0OO00OO<Float, Float> o0oo00ooOooO00o;
        this.OooO0OO = c1937k;
        this.OooO0O0 = c5239tg.OooO0Oo();
        C5239tg.OooO00o oooO00oOooOO0 = c5239tg.OooOO0();
        this.OooO0Oo = oooO00oOooOO0;
        this.OooO0o0 = c5239tg.OooOO0O();
        o0OO00OO<Float, Float> o0oo00ooOooO00o2 = c5239tg.OooO0oO().OooO00o();
        this.OooO0o = o0oo00ooOooO00o2;
        o0OO00OO<PointF, PointF> o0oo00ooOooO00o3 = c5239tg.OooO0oo().OooO00o();
        this.OooO0oO = o0oo00ooOooO00o3;
        o0OO00OO<Float, Float> o0oo00ooOooO00o4 = c5239tg.OooO().OooO00o();
        this.OooO0oo = o0oo00ooOooO00o4;
        o0OO00OO<Float, Float> o0oo00ooOooO00o5 = c5239tg.OooO0o0().OooO00o();
        this.OooOO0 = o0oo00ooOooO00o5;
        o0OO00OO<Float, Float> o0oo00ooOooO00o6 = c5239tg.OooO0o().OooO00o();
        this.OooOO0o = o0oo00ooOooO00o6;
        C5239tg.OooO00o oooO00o = C5239tg.OooO00o.STAR;
        if (oooO00oOooOO0 == oooO00o) {
            this.OooO = c5239tg.OooO0O0().OooO00o();
            o0oo00ooOooO00o = c5239tg.OooO0OO().OooO00o();
        } else {
            o0oo00ooOooO00o = null;
            this.OooO = null;
        }
        this.OooOO0O = o0oo00ooOooO00o;
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o2);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o3);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o4);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o5);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o6);
        if (oooO00oOooOO0 == oooO00o) {
            abstractC2699o0OO00oo.OooOO0(this.OooO);
            abstractC2699o0OO00oo.OooOO0(this.OooOO0O);
        }
        o0oo00ooOooO00o2.OooO00o(this);
        o0oo00ooOooO00o3.OooO00o(this);
        o0oo00ooOooO00o4.OooO00o(this);
        o0oo00ooOooO00o5.OooO00o(this);
        o0oo00ooOooO00o6.OooO00o(this);
        if (oooO00oOooOO0 == oooO00o) {
            this.OooO.OooO00o(this);
            this.OooOO0O.OooO00o(this);
        }
    }

    private void OooOO0() {
        this.OooOOO = false;
        this.OooO0OO.invalidateSelf();
    }

    public final void OooO() {
        float f;
        float f2;
        double d;
        float fSin;
        float f3;
        float f4;
        float f5;
        float fFloatValue = this.OooO0o.OooO0oo().floatValue();
        o0OO00OO<?, Float> o0oo00oo = this.OooO0oo;
        double radians = Math.toRadians((o0oo00oo == null ? 0.0d : o0oo00oo.OooO0oo().floatValue()) - 90.0d);
        double d2 = fFloatValue;
        float f6 = (float) (6.283185307179586d / d2);
        float f7 = f6 / 2.0f;
        float f8 = fFloatValue - ((int) fFloatValue);
        if (f8 != 0.0f) {
            radians += (double) ((1.0f - f8) * f7);
        }
        float fFloatValue2 = this.OooOO0.OooO0oo().floatValue();
        float fFloatValue3 = this.OooO.OooO0oo().floatValue();
        o0OO00OO<?, Float> o0oo00oo2 = this.OooOO0O;
        float fFloatValue4 = o0oo00oo2 != null ? o0oo00oo2.OooO0oo().floatValue() / 100.0f : 0.0f;
        o0OO00OO<?, Float> o0oo00oo3 = this.OooOO0o;
        float fFloatValue5 = o0oo00oo3 != null ? o0oo00oo3.OooO0oo().floatValue() / 100.0f : 0.0f;
        if (f8 != 0.0f) {
            f3 = ((fFloatValue2 - fFloatValue3) * f8) + fFloatValue3;
            double d3 = f3;
            float fCos = (float) (d3 * Math.cos(radians));
            fSin = (float) (d3 * Math.sin(radians));
            this.OooO00o.moveTo(fCos, fSin);
            d = radians + ((double) ((f6 * f8) / 2.0f));
            f = fCos;
            f2 = f7;
        } else {
            double d4 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d4);
            float fSin2 = (float) (d4 * Math.sin(radians));
            this.OooO00o.moveTo(fCos2, fSin2);
            f = fCos2;
            f2 = f7;
            d = radians + ((double) f2);
            fSin = fSin2;
            f3 = 0.0f;
        }
        double dCeil = Math.ceil(d2) * 2.0d;
        int i = 0;
        float f9 = f2;
        float f10 = f;
        boolean z = false;
        while (true) {
            double d5 = i;
            if (d5 >= dCeil) {
                PointF pointFOooO0oo = this.OooO0oO.OooO0oo();
                this.OooO00o.offset(pointFOooO0oo.x, pointFOooO0oo.y);
                this.OooO00o.close();
                return;
            }
            float f11 = z ? fFloatValue2 : fFloatValue3;
            float f12 = (f3 == 0.0f || d5 != dCeil - 2.0d) ? f9 : (f6 * f8) / 2.0f;
            if (f3 == 0.0f || d5 != dCeil - 1.0d) {
                f3 = f11;
            }
            double d6 = f3;
            double d7 = dCeil;
            float fCos3 = (float) (d6 * Math.cos(d));
            float fSin3 = (float) (d6 * Math.sin(d));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.OooO00o.lineTo(fCos3, fSin3);
                f4 = fFloatValue4;
                f5 = fFloatValue5;
            } else {
                f4 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f10) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f5 = fFloatValue5;
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f13 = z ? f4 : f5;
                float f14 = z ? f5 : f4;
                float f15 = (z ? fFloatValue3 : fFloatValue2) * f13 * 0.47829f;
                float f16 = fCos4 * f15;
                float f17 = f15 * fSin4;
                float f18 = (z ? fFloatValue2 : fFloatValue3) * f14 * 0.47829f;
                float f19 = fCos5 * f18;
                float f20 = f18 * fSin5;
                if (f8 != 0.0f) {
                    if (i == 0) {
                        f16 *= f8;
                        f17 *= f8;
                    } else if (d5 == d7 - 1.0d) {
                        f19 *= f8;
                        f20 *= f8;
                    }
                }
                this.OooO00o.cubicTo(f10 - f16, fSin - f17, fCos3 + f19, fSin3 + f20, fCos3, fSin3);
            }
            d += (double) f12;
            z = !z;
            i++;
            f10 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f5;
            fFloatValue4 = f4;
            f3 = f3;
            f6 = f6;
            dCeil = d7;
        }
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        OooOO0();
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0 = list.get(i);
            if (interfaceC3253oO00ooO0 instanceof KB) {
                KB kb = (KB) interfaceC3253oO00ooO0;
                if (kb.OooOO0() == C1245Zq.OooO00o.SIMULTANEOUSLY) {
                    this.OooOOO0.OooO00o(kb);
                    kb.OooO0Oo(this);
                }
            }
        }
    }

    public final void OooO0Oo() {
        int iFloor = (int) Math.floor(this.OooO0o.OooO0oo().floatValue());
        o0OO00OO<?, Float> o0oo00oo = this.OooO0oo;
        double radians = Math.toRadians((o0oo00oo == null ? 0.0d : o0oo00oo.OooO0oo().floatValue()) - 90.0d);
        double d = iFloor;
        float fFloatValue = this.OooOO0o.OooO0oo().floatValue() / 100.0f;
        float fFloatValue2 = this.OooOO0.OooO0oo().floatValue();
        double d2 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d2);
        float fSin = (float) (Math.sin(radians) * d2);
        this.OooO00o.moveTo(fCos, fSin);
        double d3 = (float) (6.283185307179586d / d);
        double d4 = radians + d3;
        double dCeil = Math.ceil(d);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d4) * d2);
            double d5 = dCeil;
            float fSin2 = (float) (d2 * Math.sin(d4));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.OooO00o.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan3)) * f), fSin2 + (f * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.OooO00o.lineTo(fCos2, fSin2);
            }
            d4 += d3;
            i++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d5;
            d2 = d2;
            d3 = d3;
        }
        PointF pointFOooO0oo = this.OooO0oO.OooO0oo();
        this.OooO00o.offset(pointFOooO0oo.x, pointFOooO0oo.y);
        this.OooO00o.close();
    }

    @Override // com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        o0OO00OO o0oo00oo;
        o0OO00OO<?, Float> o0oo00oo2;
        if (t == InterfaceC5509y.OooOo0) {
            o0oo00oo = this.OooO0o;
        } else if (t == InterfaceC5509y.OooOo0O) {
            o0oo00oo = this.OooO0oo;
        } else {
            if (t != InterfaceC5509y.OooOO0o) {
                if (t != InterfaceC5509y.OooOo0o || (o0oo00oo2 = this.OooO) == null) {
                    if (t == InterfaceC5509y.OooOo) {
                        o0oo00oo = this.OooOO0;
                    } else if (t != InterfaceC5509y.OooOoO0 || (o0oo00oo2 = this.OooOO0O) == null) {
                        if (t != InterfaceC5509y.OooOoO) {
                            return;
                        } else {
                            o0oo00oo = this.OooOO0o;
                        }
                    }
                }
                o0oo00oo2.OooOOO(f);
                return;
            }
            o0oo00oo = this.OooO0oO;
        }
        o0oo00oo.OooOOO(f);
    }

    @Override // com.ninja.engine.InterfaceC0515Dd
    public Path OooO0oO() {
        if (this.OooOOO) {
            return this.OooO00o;
        }
        this.OooO00o.reset();
        if (!this.OooO0o0) {
            int i = OooO00o.OooO00o[this.OooO0Oo.ordinal()];
            if (i == 1) {
                OooO();
            } else if (i == 2) {
                OooO0Oo();
            }
            this.OooO00o.close();
            this.OooOOO0.OooO0O0(this.OooO00o);
        }
        this.OooOOO = true;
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
