package com.ninja.engine;

import android.animation.TypeEvaluator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3059o0oo0oOo extends C3056o0oo0o0o.OooO00o {

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0oOo$OooO0O0 */
    public static class OooO0O0 implements TypeEvaluator<C3061OooO0o0> {
        public static final TypeEvaluator<C3061OooO0o0> OooO0O0 = new OooO0O0();
        public final C3061OooO0o0 OooO00o = new C3061OooO0o0();

        @Override // android.animation.TypeEvaluator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C3061OooO0o0 evaluate(float f, @InterfaceC1485da C3061OooO0o0 c3061OooO0o0, @InterfaceC1485da C3061OooO0o0 c3061OooO0o1) {
            this.OooO00o.OooO0O0(A5.OooO0o(c3061OooO0o0.OooO00o, c3061OooO0o1.OooO00o, f), A5.OooO0o(c3061OooO0o0.OooO0O0, c3061OooO0o1.OooO0O0, f), A5.OooO0o(c3061OooO0o0.OooO0OO, c3061OooO0o1.OooO0OO, f));
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0oOo$OooO0OO */
    public static class OooO0OO extends Property<InterfaceC3059o0oo0oOo, C3061OooO0o0> {
        public static final Property<InterfaceC3059o0oo0oOo, C3061OooO0o0> OooO00o = new OooO0OO("circularReveal");

        public OooO0OO(String str) {
            super(C3061OooO0o0.class, str);
        }

        @Override // android.util.Property
        @InterfaceC0711Ka
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C3061OooO0o0 get(@InterfaceC1485da InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo) {
            return interfaceC3059o0oo0oOo.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(@InterfaceC1485da InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo, @InterfaceC0711Ka C3061OooO0o0 c3061OooO0o0) {
            interfaceC3059o0oo0oOo.setRevealInfo(c3061OooO0o0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0oOo$OooO0Oo, reason: case insensitive filesystem */
    public static class C3060OooO0Oo extends Property<InterfaceC3059o0oo0oOo, Integer> {
        public static final Property<InterfaceC3059o0oo0oOo, Integer> OooO00o = new C3060OooO0Oo("circularRevealScrimColor");

        public C3060OooO0Oo(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Integer get(@InterfaceC1485da InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo) {
            return Integer.valueOf(interfaceC3059o0oo0oOo.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(@InterfaceC1485da InterfaceC3059o0oo0oOo interfaceC3059o0oo0oOo, @InterfaceC1485da Integer num) {
            interfaceC3059o0oo0oOo.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0oOo$OooO0o0, reason: case insensitive filesystem */
    public static class C3061OooO0o0 {
        public static final float OooO0Oo = Float.MAX_VALUE;
        public float OooO00o;
        public float OooO0O0;
        public float OooO0OO;

        public C3061OooO0o0() {
        }

        public boolean OooO00o() {
            return this.OooO0OO == Float.MAX_VALUE;
        }

        public void OooO0O0(float f, float f2, float f3) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
            this.OooO0OO = f3;
        }

        public void OooO0OO(@InterfaceC1485da C3061OooO0o0 c3061OooO0o0) {
            OooO0O0(c3061OooO0o0.OooO00o, c3061OooO0o0.OooO0O0, c3061OooO0o0.OooO0OO);
        }

        public C3061OooO0o0(float f, float f2, float f3) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
            this.OooO0OO = f3;
        }

        public C3061OooO0o0(@InterfaceC1485da C3061OooO0o0 c3061OooO0o0) {
            this(c3061OooO0o0.OooO00o, c3061OooO0o0.OooO0O0, c3061OooO0o0.OooO0OO);
        }
    }

    void OooO00o();

    void OooO0O0();

    void draw(Canvas canvas);

    @InterfaceC0711Ka
    Drawable getCircularRevealOverlayDrawable();

    @InterfaceC3158oO0000O
    int getCircularRevealScrimColor();

    @InterfaceC0711Ka
    C3061OooO0o0 getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(@InterfaceC0711Ka Drawable drawable);

    void setCircularRevealScrimColor(@InterfaceC3158oO0000O int i);

    void setRevealInfo(@InterfaceC0711Ka C3061OooO0o0 c3061OooO0o0);
}
