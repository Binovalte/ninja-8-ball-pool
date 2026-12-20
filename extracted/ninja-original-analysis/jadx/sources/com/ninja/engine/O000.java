package com.ninja.engine;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class O000 {
    public static final float OooO00o = 100.0f;
    public static C2015ku<WeakReference<Interpolator>> OooO0OO;
    public static final Interpolator OooO0O0 = new LinearInterpolator();
    public static AbstractC4798oooOOoo0.OooO00o OooO0Oo = AbstractC4798oooOOoo0.OooO00o.OooO00o("t", "s", "e", "o", "i", "h", "to", "ti");
    public static AbstractC4798oooOOoo0.OooO00o OooO0o0 = AbstractC4798oooOOoo0.OooO00o.OooO00o("x", "y");

    @InterfaceC0711Ka
    public static WeakReference<Interpolator> OooO00o(int i) {
        WeakReference<Interpolator> weakReferenceOooOO0;
        synchronized (O000.class) {
            weakReferenceOooOO0 = OooO0oO().OooOO0(i);
        }
        return weakReferenceOooOO0;
    }

    public static Interpolator OooO0O0(PointF pointF, PointF pointF2) {
        Interpolator interpolatorOooO0O0;
        pointF.x = A6.OooO0OO(pointF.x, -1.0f, 1.0f);
        pointF.y = A6.OooO0OO(pointF.y, -100.0f, 100.0f);
        pointF2.x = A6.OooO0OO(pointF2.x, -1.0f, 1.0f);
        float fOooO0OO = A6.OooO0OO(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fOooO0OO;
        int iOooO = C1862jF.OooO(pointF.x, pointF.y, pointF2.x, fOooO0OO);
        WeakReference<Interpolator> weakReferenceOooO00o = OooO00o(iOooO);
        Interpolator interpolator = weakReferenceOooO00o != null ? weakReferenceOooO00o.get() : null;
        if (weakReferenceOooO00o == null || interpolator == null) {
            try {
                interpolatorOooO0O0 = C0569Fd.OooO0O0(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                interpolatorOooO0O0 = "The Path cannot loop back on itself.".equals(e.getMessage()) ? C0569Fd.OooO0O0(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = interpolatorOooO0O0;
            try {
                OooO0oo(iOooO, new WeakReference(interpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator;
    }

    public static <T> O0<T> OooO0OO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, C1517e c1517e, float f, AF<T> af, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return OooO0o0(c1517e, abstractC4798oooOOoo0, f, af);
        }
        return z ? OooO0Oo(c1517e, abstractC4798oooOOoo0, f, af) : OooO0o(abstractC4798oooOOoo0, f, af);
    }

    public static <T> O0<T> OooO0Oo(C1517e c1517e, AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f, AF<T> af) throws IOException {
        Interpolator interpolatorOooO0O0;
        T t;
        abstractC4798oooOOoo0.OooO0OO();
        PointF pointFOooO0o0 = null;
        PointF pointFOooO0o1 = null;
        T tOooO00o = null;
        T tOooO00o2 = null;
        PointF pointFOooO0o2 = null;
        PointF pointFOooO0o3 = null;
        boolean z = false;
        float fOooOO0o = 0.0f;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO0Oo)) {
                case 0:
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                    break;
                case 1:
                    tOooO00o2 = af.OooO00o(abstractC4798oooOOoo0, f);
                    break;
                case 2:
                    tOooO00o = af.OooO00o(abstractC4798oooOOoo0, f);
                    break;
                case 3:
                    pointFOooO0o0 = C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, 1.0f);
                    break;
                case 4:
                    pointFOooO0o1 = C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, 1.0f);
                    break;
                case 5:
                    z = abstractC4798oooOOoo0.OooOOO0() == 1;
                    break;
                case 6:
                    pointFOooO0o2 = C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, f);
                    break;
                case 7:
                    pointFOooO0o3 = C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, f);
                    break;
                default:
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        abstractC4798oooOOoo0.OooO0o0();
        if (z) {
            interpolatorOooO0O0 = OooO0O0;
            t = tOooO00o2;
        } else {
            interpolatorOooO0O0 = (pointFOooO0o0 == null || pointFOooO0o1 == null) ? OooO0O0 : OooO0O0(pointFOooO0o0, pointFOooO0o1);
            t = tOooO00o;
        }
        O0<T> o0 = new O0<>(c1517e, tOooO00o2, t, interpolatorOooO0O0, fOooOO0o, null);
        o0.OooOOOO = pointFOooO0o2;
        o0.OooOOOo = pointFOooO0o3;
        return o0;
    }

    public static <T> O0<T> OooO0o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f, AF<T> af) throws IOException {
        return new O0<>(af.OooO00o(abstractC4798oooOOoo0, f));
    }

    /* JADX WARN: Code duplicated, block: B:92:0x01e5  */
    public static <T> O0<T> OooO0o0(C1517e c1517e, AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f, AF<T> af) throws IOException {
        Interpolator interpolatorOooO0O0;
        Interpolator interpolatorOooO0O1;
        Interpolator interpolatorOooO0O2;
        T t;
        O0<T> o0;
        PointF pointF;
        float f2;
        abstractC4798oooOOoo0.OooO0OO();
        PointF pointFOooO0o0 = null;
        boolean z = false;
        PointF pointFOooO0o1 = null;
        PointF pointFOooO0o2 = null;
        PointF pointF2 = null;
        T tOooO00o = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fOooOO0o = 0.0f;
        PointF pointFOooO0o3 = null;
        T tOooO00o2 = null;
        while (abstractC4798oooOOoo0.OooOO0()) {
            switch (abstractC4798oooOOoo0.Oooo0O0(OooO0Oo)) {
                case 0:
                    pointF = pointFOooO0o0;
                    fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
                    pointFOooO0o0 = pointF;
                    break;
                case 1:
                    pointF = pointFOooO0o0;
                    tOooO00o = af.OooO00o(abstractC4798oooOOoo0, f);
                    pointFOooO0o0 = pointF;
                    break;
                case 2:
                    pointF = pointFOooO0o0;
                    tOooO00o2 = af.OooO00o(abstractC4798oooOOoo0, f);
                    pointFOooO0o0 = pointF;
                    break;
                case 3:
                    pointF = pointFOooO0o0;
                    f2 = fOooOO0o;
                    PointF pointF6 = pointFOooO0o3;
                    if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_OBJECT) {
                        abstractC4798oooOOoo0.OooO0OO();
                        float fOooOO0o2 = 0.0f;
                        float fOooOO0o3 = 0.0f;
                        float fOooOO0o4 = 0.0f;
                        float fOooOO0o5 = 0.0f;
                        while (abstractC4798oooOOoo0.OooOO0()) {
                            int iOooo0O0 = abstractC4798oooOOoo0.Oooo0O0(OooO0o0);
                            if (iOooo0O0 == 0) {
                                AbstractC4798oooOOoo0.OooO0O0 oooO0O0OooOoOO = abstractC4798oooOOoo0.OooOoOO();
                                AbstractC4798oooOOoo0.OooO0O0 oooO0O0 = AbstractC4798oooOOoo0.OooO0O0.NUMBER;
                                if (oooO0O0OooOoOO == oooO0O0) {
                                    fOooOO0o4 = (float) abstractC4798oooOOoo0.OooOO0o();
                                    fOooOO0o2 = fOooOO0o4;
                                } else {
                                    abstractC4798oooOOoo0.OooO0O0();
                                    fOooOO0o2 = (float) abstractC4798oooOOoo0.OooOO0o();
                                    fOooOO0o4 = abstractC4798oooOOoo0.OooOoOO() == oooO0O0 ? (float) abstractC4798oooOOoo0.OooOO0o() : fOooOO0o2;
                                    abstractC4798oooOOoo0.OooO0Oo();
                                }
                            } else if (iOooo0O0 != 1) {
                                abstractC4798oooOOoo0.OoooO0O();
                            } else {
                                AbstractC4798oooOOoo0.OooO0O0 oooO0O0OooOoOO2 = abstractC4798oooOOoo0.OooOoOO();
                                AbstractC4798oooOOoo0.OooO0O0 oooO0O1 = AbstractC4798oooOOoo0.OooO0O0.NUMBER;
                                if (oooO0O0OooOoOO2 == oooO0O1) {
                                    fOooOO0o5 = (float) abstractC4798oooOOoo0.OooOO0o();
                                    fOooOO0o3 = fOooOO0o5;
                                } else {
                                    abstractC4798oooOOoo0.OooO0O0();
                                    fOooOO0o3 = (float) abstractC4798oooOOoo0.OooOO0o();
                                    fOooOO0o5 = abstractC4798oooOOoo0.OooOoOO() == oooO0O1 ? (float) abstractC4798oooOOoo0.OooOO0o() : fOooOO0o3;
                                    abstractC4798oooOOoo0.OooO0Oo();
                                }
                            }
                        }
                        PointF pointF7 = new PointF(fOooOO0o2, fOooOO0o3);
                        PointF pointF8 = new PointF(fOooOO0o4, fOooOO0o5);
                        abstractC4798oooOOoo0.OooO0o0();
                        pointF3 = pointF8;
                        pointF2 = pointF7;
                        pointFOooO0o3 = pointF6;
                        fOooOO0o = f2;
                    } else {
                        pointFOooO0o1 = C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, f);
                        fOooOO0o = f2;
                        pointFOooO0o3 = pointF6;
                    }
                    pointFOooO0o0 = pointF;
                    break;
                case 4:
                    if (abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_OBJECT) {
                        abstractC4798oooOOoo0.OooO0OO();
                        float fOooOO0o6 = 0.0f;
                        float f3 = 0.0f;
                        float fOooOO0o7 = 0.0f;
                        float fOooOO0o8 = 0.0f;
                        while (abstractC4798oooOOoo0.OooOO0()) {
                            pointFOooO0o3 = pointFOooO0o3;
                            int iOooo0O1 = abstractC4798oooOOoo0.Oooo0O0(OooO0o0);
                            pointFOooO0o0 = pointFOooO0o0;
                            if (iOooo0O1 == 0) {
                                float f4 = fOooOO0o;
                                AbstractC4798oooOOoo0.OooO0O0 oooO0O0OooOoOO3 = abstractC4798oooOOoo0.OooOoOO();
                                AbstractC4798oooOOoo0.OooO0O0 oooO0O2 = AbstractC4798oooOOoo0.OooO0O0.NUMBER;
                                if (oooO0O0OooOoOO3 == oooO0O2) {
                                    fOooOO0o7 = (float) abstractC4798oooOOoo0.OooOO0o();
                                    fOooOO0o = f4;
                                    fOooOO0o6 = fOooOO0o7;
                                } else {
                                    abstractC4798oooOOoo0.OooO0O0();
                                    fOooOO0o6 = (float) abstractC4798oooOOoo0.OooOO0o();
                                    fOooOO0o7 = abstractC4798oooOOoo0.OooOoOO() == oooO0O2 ? (float) abstractC4798oooOOoo0.OooOO0o() : fOooOO0o6;
                                    abstractC4798oooOOoo0.OooO0Oo();
                                    fOooOO0o = f4;
                                }
                            } else if (iOooo0O1 != 1) {
                                abstractC4798oooOOoo0.OoooO0O();
                            } else {
                                AbstractC4798oooOOoo0.OooO0O0 oooO0O0OooOoOO4 = abstractC4798oooOOoo0.OooOoOO();
                                AbstractC4798oooOOoo0.OooO0O0 oooO0O3 = AbstractC4798oooOOoo0.OooO0O0.NUMBER;
                                if (oooO0O0OooOoOO4 == oooO0O3) {
                                    fOooOO0o8 = (float) abstractC4798oooOOoo0.OooOO0o();
                                    fOooOO0o = fOooOO0o;
                                    f3 = fOooOO0o8;
                                } else {
                                    float f5 = fOooOO0o;
                                    abstractC4798oooOOoo0.OooO0O0();
                                    float fOooOO0o9 = (float) abstractC4798oooOOoo0.OooOO0o();
                                    float fOooOO0o10 = abstractC4798oooOOoo0.OooOoOO() == oooO0O3 ? (float) abstractC4798oooOOoo0.OooOO0o() : fOooOO0o9;
                                    abstractC4798oooOOoo0.OooO0Oo();
                                    fOooOO0o = f5;
                                    fOooOO0o8 = fOooOO0o10;
                                    f3 = fOooOO0o9;
                                }
                            }
                        }
                        pointF = pointFOooO0o0;
                        f2 = fOooOO0o;
                        PointF pointF9 = new PointF(fOooOO0o6, f3);
                        PointF pointF10 = new PointF(fOooOO0o7, fOooOO0o8);
                        abstractC4798oooOOoo0.OooO0o0();
                        pointF5 = pointF10;
                        pointF4 = pointF9;
                        fOooOO0o = f2;
                    } else {
                        pointF = pointFOooO0o0;
                        pointFOooO0o2 = C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, f);
                    }
                    pointFOooO0o0 = pointF;
                    break;
                case 5:
                    z = abstractC4798oooOOoo0.OooOOO0() == 1;
                    break;
                case 6:
                    pointFOooO0o3 = C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, f);
                    break;
                case 7:
                    pointFOooO0o0 = C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, f);
                    break;
                default:
                    abstractC4798oooOOoo0.OoooO0O();
                    break;
            }
        }
        PointF pointF11 = pointFOooO0o0;
        float f6 = fOooOO0o;
        PointF pointF12 = pointFOooO0o3;
        abstractC4798oooOOoo0.OooO0o0();
        if (z) {
            interpolatorOooO0O0 = OooO0O0;
            t = tOooO00o;
        } else {
            if (pointFOooO0o1 == null || pointFOooO0o2 == null) {
                if (pointF2 == null || pointF3 == null || pointF4 == null || pointF5 == null) {
                    interpolatorOooO0O0 = OooO0O0;
                } else {
                    interpolatorOooO0O1 = OooO0O0(pointF2, pointF4);
                    interpolatorOooO0O2 = OooO0O0(pointF3, pointF5);
                    t = tOooO00o2;
                    interpolatorOooO0O0 = null;
                }
                if (interpolatorOooO0O1 != null || interpolatorOooO0O2 == null) {
                    o0 = new O0<>(c1517e, tOooO00o, t, interpolatorOooO0O0, f6, null);
                } else {
                    o0 = new O0<>(c1517e, tOooO00o, t, interpolatorOooO0O1, interpolatorOooO0O2, f6, null);
                }
                o0.OooOOOO = pointF12;
                o0.OooOOOo = pointF11;
                return o0;
            }
            interpolatorOooO0O0 = OooO0O0(pointFOooO0o1, pointFOooO0o2);
            t = tOooO00o2;
        }
        interpolatorOooO0O1 = null;
        interpolatorOooO0O2 = null;
        if (interpolatorOooO0O1 != null) {
            o0 = new O0<>(c1517e, tOooO00o, t, interpolatorOooO0O0, f6, null);
        } else {
            o0 = new O0<>(c1517e, tOooO00o, t, interpolatorOooO0O0, f6, null);
        }
        o0.OooOOOO = pointF12;
        o0.OooOOOo = pointF11;
        return o0;
    }

    public static C2015ku<WeakReference<Interpolator>> OooO0oO() {
        if (OooO0OO == null) {
            OooO0OO = new C2015ku<>();
        }
        return OooO0OO;
    }

    public static void OooO0oo(int i, WeakReference<Interpolator> weakReference) {
        synchronized (O000.class) {
            OooO0OO.OooOo0(i, weakReference);
        }
    }
}
