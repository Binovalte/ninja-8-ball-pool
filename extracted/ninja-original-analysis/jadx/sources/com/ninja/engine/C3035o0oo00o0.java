package com.ninja.engine;

import android.util.Property;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.o0oo00o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3035o0oo00o0 extends Property<ViewGroup, Float> {
    public static final Property<ViewGroup, Float> OooO00o = new C3035o0oo00o0("childrenAlpha");

    public C3035o0oo00o0(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public Float get(@InterfaceC1485da ViewGroup viewGroup) {
        Float f = (Float) viewGroup.getTag(C1293ak.C1297OooO0oo.o00OO0o0);
        return f != null ? f : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public void set(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da Float f) {
        float fFloatValue = f.floatValue();
        viewGroup.setTag(C1293ak.C1297OooO0oo.o00OO0o0, f);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroup.getChildAt(i).setAlpha(fFloatValue);
        }
    }
}
