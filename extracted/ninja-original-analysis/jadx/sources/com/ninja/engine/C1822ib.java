package com.ninja.engine;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: renamed from: com.ninja.engine.ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1822ib {

    /* JADX INFO: renamed from: com.ninja.engine.ib$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static <T, V> ObjectAnimator OooO00o(T t, Property<T, V> property, Path path) {
            return ObjectAnimator.ofObject(t, property, (TypeConverter) null, path);
        }
    }

    public static <T> ObjectAnimator OooO00o(T t, Property<T, PointF> property, Path path) {
        return OooO00o.OooO00o(t, property, path);
    }
}
