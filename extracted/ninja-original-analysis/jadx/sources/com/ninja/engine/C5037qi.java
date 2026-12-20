package com.ninja.engine;

import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: renamed from: com.ninja.engine.qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5037qi {

    /* JADX INFO: renamed from: com.ninja.engine.qi$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static <V> PropertyValuesHolder OooO00o(Property<?, V> property, Path path) {
            return PropertyValuesHolder.ofObject(property, (TypeConverter) null, path);
        }
    }

    public static PropertyValuesHolder OooO00o(Property<?, PointF> property, Path path) {
        return OooO00o.OooO00o(property, path);
    }
}
