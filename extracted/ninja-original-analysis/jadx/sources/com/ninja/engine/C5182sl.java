package com.ninja.engine;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nRegion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Region.kt\nandroidx/core/graphics/RegionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n51#1:119\n31#1:121\n36#1:123\n1#2:118\n1#2:120\n1#2:122\n1#2:124\n*S KotlinDebug\n*F\n+ 1 Region.kt\nandroidx/core/graphics/RegionKt\n*L\n55#1:119\n58#1:121\n61#1:123\n55#1:120\n58#1:122\n61#1:124\n*E\n"})
public final class C5182sl {

    /* JADX INFO: renamed from: com.ninja.engine.sl$OooO00o */
    public static final class OooO00o implements Iterator<Rect>, InterfaceC4855oooo0o0o {
        public final RegionIterator OooOOoo;
        public boolean OooOo0;
        public final Rect OooOo00;

        public OooO00o(Region region) {
            RegionIterator regionIterator = new RegionIterator(region);
            this.OooOOoo = regionIterator;
            Rect rect = new Rect();
            this.OooOo00 = rect;
            this.OooOo0 = regionIterator.next(rect);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Rect next() {
            if (!this.OooOo0) {
                throw new IndexOutOfBoundsException();
            }
            Rect rect = new Rect(this.OooOo00);
            this.OooOo0 = this.OooOOoo.next(this.OooOo00);
            return rect;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOo0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @InterfaceC1993ka
    public static final Region OooO(@InterfaceC1993ka Region region, @InterfaceC1993ka Rect rect) {
        Region region2 = new Region(region);
        region2.union(rect);
        return region2;
    }

    @InterfaceC1993ka
    public static final Region OooO00o(@InterfaceC1993ka Region region, @InterfaceC1993ka Rect rect) {
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.INTERSECT);
        return region2;
    }

    @InterfaceC1993ka
    public static final Region OooO0O0(@InterfaceC1993ka Region region, @InterfaceC1993ka Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.INTERSECT);
        return region3;
    }

    public static final boolean OooO0OO(@InterfaceC1993ka Region region, @InterfaceC1993ka Point point) {
        return region.contains(point.x, point.y);
    }

    public static final void OooO0Oo(@InterfaceC1993ka Region region, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Rect, C1736hE> interfaceC4234oo0OO00) {
        RegionIterator regionIterator = new RegionIterator(region);
        while (true) {
            Rect rect = new Rect();
            if (!regionIterator.next(rect)) {
                return;
            } else {
                interfaceC4234oo0OO00.OooOoO(rect);
            }
        }
    }

    @InterfaceC1993ka
    public static final Region OooO0o(@InterfaceC1993ka Region region, @InterfaceC1993ka Rect rect) {
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.DIFFERENCE);
        return region2;
    }

    @InterfaceC1993ka
    public static final Iterator<Rect> OooO0o0(@InterfaceC1993ka Region region) {
        return new OooO00o(region);
    }

    @InterfaceC1993ka
    public static final Region OooO0oO(@InterfaceC1993ka Region region, @InterfaceC1993ka Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.DIFFERENCE);
        return region3;
    }

    @InterfaceC1993ka
    public static final Region OooO0oo(@InterfaceC1993ka Region region) {
        Region region2 = new Region(region.getBounds());
        region2.op(region, Region.Op.DIFFERENCE);
        return region2;
    }

    @InterfaceC1993ka
    public static final Region OooOO0(@InterfaceC1993ka Region region, @InterfaceC1993ka Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.UNION);
        return region3;
    }

    @InterfaceC1993ka
    public static final Region OooOO0O(@InterfaceC1993ka Region region, @InterfaceC1993ka Rect rect) {
        Region region2 = new Region(region);
        region2.union(rect);
        return region2;
    }

    @InterfaceC1993ka
    public static final Region OooOO0o(@InterfaceC1993ka Region region, @InterfaceC1993ka Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.UNION);
        return region3;
    }

    @InterfaceC1993ka
    public static final Region OooOOO(@InterfaceC1993ka Region region, @InterfaceC1993ka Rect rect) {
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.XOR);
        return region2;
    }

    @InterfaceC1993ka
    public static final Region OooOOO0(@InterfaceC1993ka Region region) {
        Region region2 = new Region(region.getBounds());
        region2.op(region, Region.Op.DIFFERENCE);
        return region2;
    }

    @InterfaceC1993ka
    public static final Region OooOOOO(@InterfaceC1993ka Region region, @InterfaceC1993ka Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.XOR);
        return region3;
    }
}
