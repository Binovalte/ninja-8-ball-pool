package com.ninja.engine;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: renamed from: com.ninja.engine.Pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0945Pd<T> extends Property<T, Float> {
    public final Property<T, PointF> OooO00o;
    public final PathMeasure OooO0O0;
    public final float OooO0OO;
    public final float[] OooO0Oo;
    public float OooO0o;
    public final PointF OooO0o0;

    public C0945Pd(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.OooO0Oo = new float[2];
        this.OooO0o0 = new PointF();
        this.OooO00o = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.OooO0O0 = pathMeasure;
        this.OooO0OO = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public Float get(T t) {
        return Float.valueOf(this.OooO0o);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public void set(T t, Float f) {
        this.OooO0o = f.floatValue();
        this.OooO0O0.getPosTan(this.OooO0OO * f.floatValue(), this.OooO0Oo, null);
        PointF pointF = this.OooO0o0;
        float[] fArr = this.OooO0Oo;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.OooO00o.set(t, pointF);
    }
}
