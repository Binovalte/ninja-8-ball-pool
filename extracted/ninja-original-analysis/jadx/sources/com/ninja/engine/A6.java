package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class A6 {
    public static PointF OooO00o = new PointF();

    public static void OooO(C0759Lq c0759Lq, Path path) {
        path.reset();
        PointF pointFOooO0O0 = c0759Lq.OooO0O0();
        path.moveTo(pointFOooO0O0.x, pointFOooO0O0.y);
        OooO00o.set(pointFOooO0O0.x, pointFOooO0O0.y);
        for (int i = 0; i < c0759Lq.OooO00o().size(); i++) {
            C3381oO0o0o0o c3381oO0o0o0o = c0759Lq.OooO00o().get(i);
            PointF pointFOooO00o = c3381oO0o0o0o.OooO00o();
            PointF pointFOooO0O1 = c3381oO0o0o0o.OooO0O0();
            PointF pointFOooO0OO = c3381oO0o0o0o.OooO0OO();
            if (pointFOooO00o.equals(OooO00o) && pointFOooO0O1.equals(pointFOooO0OO)) {
                path.lineTo(pointFOooO0OO.x, pointFOooO0OO.y);
            } else {
                path.cubicTo(pointFOooO00o.x, pointFOooO00o.y, pointFOooO0O1.x, pointFOooO0O1.y, pointFOooO0OO.x, pointFOooO0OO.y);
            }
            OooO00o.set(pointFOooO0OO.x, pointFOooO0OO.y);
        }
        if (c0759Lq.OooO0Oo()) {
            path.close();
        }
    }

    public static PointF OooO00o(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static double OooO0O0(double d, double d2, double d3) {
        return Math.max(d2, Math.min(d3, d));
    }

    public static float OooO0OO(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int OooO0Oo(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static int OooO0o(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static boolean OooO0o0(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static int OooO0oO(float f, float f2) {
        return OooO0oo((int) f, (int) f2);
    }

    public static int OooO0oo(int i, int i2) {
        return i - (i2 * OooO0o(i, i2));
    }

    public static double OooOO0(double d, double d2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) double d3) {
        return d + (d3 * (d2 - d));
    }

    public static float OooOO0O(float f, float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f3) {
        return f + (f3 * (f2 - f));
    }

    public static int OooOO0o(int i, int i2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static void OooOOO0(C4914oooooo0 c4914oooooo0, int i, List<C4914oooooo0> list, C4914oooooo0 c4914oooooo1, InterfaceC4917oooooo0o interfaceC4917oooooo0o) {
        if (c4914oooooo0.OooO0OO(interfaceC4917oooooo0o.getName(), i)) {
            list.add(c4914oooooo1.OooO00o(interfaceC4917oooooo0o.getName()).OooOO0(interfaceC4917oooooo0o));
        }
    }
}
