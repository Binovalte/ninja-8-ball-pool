package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;

/* JADX INFO: renamed from: com.ninja.engine.al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rect.kt\nandroidx/core/graphics/RectKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,294:1\n278#1,3:296\n211#1,6:299\n114#1:305\n122#1:307\n278#1,3:309\n278#1,3:312\n1#2:295\n1#2:306\n1#2:308\n*S KotlinDebug\n*F\n+ 1 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n161#1:296,3\n207#1:299,6\n220#1:305\n223#1:307\n253#1:309,3\n290#1:312,3\n220#1:306\n223#1:308\n*E\n"})
public final class C1299al {
    public static final float OooO(@InterfaceC1993ka RectF rectF) {
        return rectF.bottom;
    }

    @InterfaceC1993ka
    @SuppressLint({"CheckResult"})
    public static final Rect OooO00o(@InterfaceC1993ka Rect rect, @InterfaceC1993ka Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        return rect3;
    }

    @InterfaceC1993ka
    @SuppressLint({"CheckResult"})
    public static final RectF OooO0O0(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.intersect(rectF2);
        return rectF3;
    }

    public static final float OooO0OO(@InterfaceC1993ka RectF rectF) {
        return rectF.left;
    }

    public static final int OooO0Oo(@InterfaceC1993ka Rect rect) {
        return rect.left;
    }

    public static final int OooO0o(@InterfaceC1993ka Rect rect) {
        return rect.top;
    }

    public static final float OooO0o0(@InterfaceC1993ka RectF rectF) {
        return rectF.top;
    }

    public static final float OooO0oO(@InterfaceC1993ka RectF rectF) {
        return rectF.right;
    }

    public static final int OooO0oo(@InterfaceC1993ka Rect rect) {
        return rect.right;
    }

    public static final int OooOO0(@InterfaceC1993ka Rect rect) {
        return rect.bottom;
    }

    public static final boolean OooOO0O(@InterfaceC1993ka Rect rect, @InterfaceC1993ka Point point) {
        return rect.contains(point.x, point.y);
    }

    public static final boolean OooOO0o(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka PointF pointF) {
        return rectF.contains(pointF.x, pointF.y);
    }

    @InterfaceC1993ka
    public static final Rect OooOOO(@InterfaceC1993ka Rect rect, @InterfaceC1993ka Point point) {
        Rect rect2 = new Rect(rect);
        rect2.offset(-point.x, -point.y);
        return rect2;
    }

    @InterfaceC1993ka
    public static final Rect OooOOO0(@InterfaceC1993ka Rect rect, int i) {
        Rect rect2 = new Rect(rect);
        int i2 = -i;
        rect2.offset(i2, i2);
        return rect2;
    }

    @InterfaceC1993ka
    public static final RectF OooOOOO(@InterfaceC1993ka RectF rectF, float f) {
        RectF rectF2 = new RectF(rectF);
        float f2 = -f;
        rectF2.offset(f2, f2);
        return rectF2;
    }

    @InterfaceC1993ka
    public static final RectF OooOOOo(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka PointF pointF) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(-pointF.x, -pointF.y);
        return rectF2;
    }

    @InterfaceC1993ka
    public static final Region OooOOo(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka RectF rectF2) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Region region = new Region(rect);
        Rect rect2 = new Rect();
        rectF2.roundOut(rect2);
        region.op(rect2, Region.Op.DIFFERENCE);
        return region;
    }

    @InterfaceC1993ka
    public static final Region OooOOo0(@InterfaceC1993ka Rect rect, @InterfaceC1993ka Rect rect2) {
        Region region = new Region(rect);
        region.op(rect2, Region.Op.DIFFERENCE);
        return region;
    }

    @InterfaceC1993ka
    public static final Rect OooOOoo(@InterfaceC1993ka Rect rect, @InterfaceC1993ka Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.union(rect2);
        return rect3;
    }

    @InterfaceC1993ka
    public static final RectF OooOo(@InterfaceC1993ka RectF rectF, float f) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(f, f);
        return rectF2;
    }

    @InterfaceC1993ka
    public static final Rect OooOo0(@InterfaceC1993ka Rect rect, int i) {
        Rect rect2 = new Rect(rect);
        rect2.offset(i, i);
        return rect2;
    }

    @InterfaceC1993ka
    public static final RectF OooOo00(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.union(rectF2);
        return rectF3;
    }

    @InterfaceC1993ka
    public static final Rect OooOo0O(@InterfaceC1993ka Rect rect, @InterfaceC1993ka Point point) {
        Rect rect2 = new Rect(rect);
        rect2.offset(point.x, point.y);
        return rect2;
    }

    @InterfaceC1993ka
    public static final Rect OooOo0o(@InterfaceC1993ka Rect rect, @InterfaceC1993ka Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.union(rect2);
        return rect3;
    }

    @InterfaceC1993ka
    public static final RectF OooOoO(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.union(rectF2);
        return rectF3;
    }

    @InterfaceC1993ka
    public static final RectF OooOoO0(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka PointF pointF) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(pointF.x, pointF.y);
        return rectF2;
    }

    @InterfaceC1993ka
    public static final Rect OooOoOO(@InterfaceC1993ka Rect rect, int i) {
        Rect rect2 = new Rect(rect);
        rect2.top *= i;
        rect2.left *= i;
        rect2.right *= i;
        rect2.bottom *= i;
        return rect2;
    }

    @InterfaceC1993ka
    public static final RectF OooOoo(@InterfaceC1993ka RectF rectF, int i) {
        float f = i;
        RectF rectF2 = new RectF(rectF);
        rectF2.top *= f;
        rectF2.left *= f;
        rectF2.right *= f;
        rectF2.bottom *= f;
        return rectF2;
    }

    @InterfaceC1993ka
    public static final RectF OooOoo0(@InterfaceC1993ka RectF rectF, float f) {
        RectF rectF2 = new RectF(rectF);
        rectF2.top *= f;
        rectF2.left *= f;
        rectF2.right *= f;
        rectF2.bottom *= f;
        return rectF2;
    }

    @InterfaceC1993ka
    public static final Rect OooOooO(@InterfaceC1993ka RectF rectF) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return rect;
    }

    @InterfaceC1993ka
    public static final RectF OooOooo(@InterfaceC1993ka Rect rect) {
        return new RectF(rect);
    }

    @InterfaceC1993ka
    public static final Region Oooo0(@InterfaceC1993ka Rect rect, @InterfaceC1993ka Rect rect2) {
        Region region = new Region(rect);
        region.op(rect2, Region.Op.XOR);
        return region;
    }

    @InterfaceC1993ka
    public static final Region Oooo000(@InterfaceC1993ka Rect rect) {
        return new Region(rect);
    }

    @InterfaceC1993ka
    public static final Region Oooo00O(@InterfaceC1993ka RectF rectF) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return new Region(rect);
    }

    @InterfaceC1993ka
    public static final RectF Oooo00o(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka Matrix matrix) {
        matrix.mapRect(rectF);
        return rectF;
    }

    @InterfaceC1993ka
    public static final Region Oooo0O0(@InterfaceC1993ka RectF rectF, @InterfaceC1993ka RectF rectF2) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Region region = new Region(rect);
        Rect rect2 = new Rect();
        rectF2.roundOut(rect2);
        region.op(rect2, Region.Op.XOR);
        return region;
    }
}
