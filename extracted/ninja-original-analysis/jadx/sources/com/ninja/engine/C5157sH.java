package com.ninja.engine;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.sH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5157sH {
    public static final C5343vH OooO00o;
    public static final String OooO0O0 = "ViewUtils";
    public static final Property<View, Float> OooO0OO;
    public static final Property<View, Rect> OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.sH$OooO00o */
    public class OooO00o extends Property<View, Float> {
        public OooO00o(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C5157sH.OooO0O0(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            C5157sH.OooO0o(view, f.floatValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sH$OooO0O0 */
    public class OooO0O0 extends Property<View, Rect> {
        public OooO0O0(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        C5343vH bh;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            bh = new EH();
        } else if (i >= 23) {
            bh = new DH();
        } else {
            bh = i >= 22 ? new BH() : new C5597zH();
        }
        OooO00o = bh;
        OooO0OO = new OooO00o(Float.class, "translationAlpha");
        OooO0Oo = new OooO0O0(Rect.class, "clipBounds");
    }

    public static void OooO(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        OooO00o.OooOO0(view, matrix);
    }

    public static void OooO00o(@InterfaceC1485da View view) {
        OooO00o.OooO00o(view);
    }

    public static float OooO0O0(@InterfaceC1485da View view) {
        return OooO00o.OooO0OO(view);
    }

    public static void OooO0OO(@InterfaceC1485da View view) {
        OooO00o.OooO0Oo(view);
    }

    public static void OooO0Oo(@InterfaceC1485da View view, @InterfaceC0711Ka Matrix matrix) {
        OooO00o.OooO0o0(view, matrix);
    }

    public static void OooO0o(@InterfaceC1485da View view, float f) {
        OooO00o.OooO0oO(view, f);
    }

    public static void OooO0o0(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        OooO00o.OooO0o(view, i, i2, i3, i4);
    }

    public static void OooO0oO(@InterfaceC1485da View view, int i) {
        OooO00o.OooO0oo(view, i);
    }

    public static void OooO0oo(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix) {
        OooO00o.OooO(view, matrix);
    }
}
