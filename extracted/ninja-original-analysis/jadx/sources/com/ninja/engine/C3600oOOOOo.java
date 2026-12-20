package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3600oOOOOo extends Property<Drawable, Integer> {
    public static final Property<Drawable, Integer> OooO0O0 = new C3600oOOOOo();
    public final WeakHashMap<Drawable, Integer> OooO00o;

    public C3600oOOOOo() {
        super(Integer.class, "drawableAlphaCompat");
        this.OooO00o = new WeakHashMap<>();
    }

    @Override // android.util.Property
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public Integer get(@InterfaceC1485da Drawable drawable) {
        return Integer.valueOf(drawable.getAlpha());
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public void set(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Integer num) {
        drawable.setAlpha(num.intValue());
    }
}
