package com.ninja.engine;

import android.graphics.Point;
import android.graphics.PointF;

/* JADX INFO: renamed from: com.ninja.engine.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nPoint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Point.kt\nandroidx/core/graphics/PointKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"})
public final class C4020og {
    @InterfaceC1993ka
    public static final PointF OooO(@InterfaceC1993ka PointF pointF, float f) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        float f2 = -f;
        pointF2.offset(f2, f2);
        return pointF2;
    }

    public static final float OooO00o(@InterfaceC1993ka PointF pointF) {
        return pointF.x;
    }

    public static final int OooO0O0(@InterfaceC1993ka Point point) {
        return point.x;
    }

    public static final float OooO0OO(@InterfaceC1993ka PointF pointF) {
        return pointF.y;
    }

    public static final int OooO0Oo(@InterfaceC1993ka Point point) {
        return point.y;
    }

    @InterfaceC1993ka
    public static final PointF OooO0o(@InterfaceC1993ka PointF pointF, float f) {
        return new PointF(pointF.x / f, pointF.y / f);
    }

    @InterfaceC1993ka
    public static final Point OooO0o0(@InterfaceC1993ka Point point, float f) {
        return new Point(Math.round(point.x / f), Math.round(point.y / f));
    }

    @InterfaceC1993ka
    public static final Point OooO0oO(@InterfaceC1993ka Point point, int i) {
        Point point2 = new Point(point.x, point.y);
        int i2 = -i;
        point2.offset(i2, i2);
        return point2;
    }

    @InterfaceC1993ka
    public static final Point OooO0oo(@InterfaceC1993ka Point point, @InterfaceC1993ka Point point2) {
        Point point3 = new Point(point.x, point.y);
        point3.offset(-point2.x, -point2.y);
        return point3;
    }

    @InterfaceC1993ka
    public static final PointF OooOO0(@InterfaceC1993ka PointF pointF, @InterfaceC1993ka PointF pointF2) {
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(-pointF2.x, -pointF2.y);
        return pointF3;
    }

    @InterfaceC1993ka
    public static final Point OooOO0O(@InterfaceC1993ka Point point, int i) {
        Point point2 = new Point(point.x, point.y);
        point2.offset(i, i);
        return point2;
    }

    @InterfaceC1993ka
    public static final Point OooOO0o(@InterfaceC1993ka Point point, @InterfaceC1993ka Point point2) {
        Point point3 = new Point(point.x, point.y);
        point3.offset(point2.x, point2.y);
        return point3;
    }

    @InterfaceC1993ka
    public static final PointF OooOOO(@InterfaceC1993ka PointF pointF, @InterfaceC1993ka PointF pointF2) {
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(pointF2.x, pointF2.y);
        return pointF3;
    }

    @InterfaceC1993ka
    public static final PointF OooOOO0(@InterfaceC1993ka PointF pointF, float f) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(f, f);
        return pointF2;
    }

    @InterfaceC1993ka
    public static final Point OooOOOO(@InterfaceC1993ka Point point, float f) {
        return new Point(Math.round(point.x * f), Math.round(point.y * f));
    }

    @InterfaceC1993ka
    public static final PointF OooOOOo(@InterfaceC1993ka PointF pointF, float f) {
        return new PointF(pointF.x * f, pointF.y * f);
    }

    @InterfaceC1993ka
    public static final PointF OooOOo(@InterfaceC1993ka Point point) {
        return new PointF(point);
    }

    @InterfaceC1993ka
    public static final Point OooOOo0(@InterfaceC1993ka PointF pointF) {
        return new Point((int) pointF.x, (int) pointF.y);
    }

    @InterfaceC1993ka
    public static final Point OooOOoo(@InterfaceC1993ka Point point) {
        return new Point(-point.x, -point.y);
    }

    @InterfaceC1993ka
    public static final PointF OooOo00(@InterfaceC1993ka PointF pointF) {
        return new PointF(-pointF.x, -pointF.y);
    }
}
