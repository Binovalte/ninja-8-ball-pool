package com.ninja.engine;

import android.util.FloatProperty;

/* JADX INFO: renamed from: com.ninja.engine.oo0OOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4246oo0OOOO<T> {
    public final String OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oo0OOOO$OooO00o */
    public static class OooO00o extends AbstractC4246oo0OOOO<T> {
        public final /* synthetic */ FloatProperty OooO0O0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, FloatProperty floatProperty) {
            super(str);
            this.OooO0O0 = floatProperty;
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        public float OooO0O0(T t) {
            return ((Float) this.OooO0O0.get(t)).floatValue();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        public void OooO0OO(T t, float f) {
            this.OooO0O0.setValue(t, f);
        }
    }

    public AbstractC4246oo0OOOO(String str) {
        this.OooO00o = str;
    }

    @InterfaceC1300am(24)
    public static <T> AbstractC4246oo0OOOO<T> OooO00o(FloatProperty<T> floatProperty) {
        return new OooO00o(floatProperty.getName(), floatProperty);
    }

    public abstract float OooO0O0(T t);

    public abstract void OooO0OO(T t, float f);
}
