package com.ninja.engine;

import android.graphics.PointF;

/* JADX INFO: renamed from: com.ninja.engine.Zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1227Zd {
    public final PointF OooO00o;
    public final float OooO0O0;
    public final PointF OooO0OO;
    public final float OooO0Oo;

    public C1227Zd(@InterfaceC1485da PointF pointF, float f, @InterfaceC1485da PointF pointF2, float f2) {
        this.OooO00o = (PointF) C1827ih.OooOOO0(pointF, "start == null");
        this.OooO0O0 = f;
        this.OooO0OO = (PointF) C1827ih.OooOOO0(pointF2, "end == null");
        this.OooO0Oo = f2;
    }

    @InterfaceC1485da
    public PointF OooO00o() {
        return this.OooO0OO;
    }

    public float OooO0O0() {
        return this.OooO0Oo;
    }

    @InterfaceC1485da
    public PointF OooO0OO() {
        return this.OooO00o;
    }

    public float OooO0Oo() {
        return this.OooO0O0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1227Zd)) {
            return false;
        }
        C1227Zd c1227Zd = (C1227Zd) obj;
        return Float.compare(this.OooO0O0, c1227Zd.OooO0O0) == 0 && Float.compare(this.OooO0Oo, c1227Zd.OooO0Oo) == 0 && this.OooO00o.equals(c1227Zd.OooO00o) && this.OooO0OO.equals(c1227Zd.OooO0OO);
    }

    public int hashCode() {
        int iHashCode = this.OooO00o.hashCode() * 31;
        float f = this.OooO0O0;
        int iFloatToIntBits = (((iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.OooO0OO.hashCode()) * 31;
        float f2 = this.OooO0Oo;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }

    public String toString() {
        return "PathSegment{start=" + this.OooO00o + ", startFraction=" + this.OooO0O0 + ", end=" + this.OooO0OO + ", endFraction=" + this.OooO0Oo + '}';
    }
}
