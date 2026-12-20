package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.vC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5338vC {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final boolean OooO00o = false;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final boolean OooO0O0 = true;
    public static final BC OooO0OO;
    public static final K<String, Typeface> OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.vC$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static class OooO00o extends C4173oo00oOOO.C4174OooO0Oo {

        @InterfaceC0711Ka
        public C0752Lm.OooO0o OooOO0;

        public OooO00o(@InterfaceC0711Ka C0752Lm.OooO0o oooO0o) {
            this.OooOO0 = oooO0o;
        }

        @Override // com.ninja.engine.C4173oo00oOOO.C4174OooO0Oo
        public void OooO00o(int i) {
            C0752Lm.OooO0o oooO0o = this.OooOO0;
            if (oooO0o != null) {
                oooO0o.OooO0o(i);
            }
        }

        @Override // com.ninja.engine.C4173oo00oOOO.C4174OooO0Oo
        public void OooO0O0(@InterfaceC1485da Typeface typeface) {
            C0752Lm.OooO0o oooO0o = this.OooOO0;
            if (oooO0o != null) {
                oooO0o.OooO0oO(typeface);
            }
        }
    }

    static {
        BC c5398wC;
        C5396wA.OooO0OO("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            c5398wC = new AC();
        } else if (i >= 28) {
            c5398wC = new C5592zC();
        } else if (i >= 26) {
            c5398wC = new C5522yC();
        } else {
            c5398wC = (i < 24 || !C5456xC.OooOOo()) ? new C5398wC() : new C5456xC();
        }
        OooO0OO = c5398wC;
        OooO0Oo = new K<>(16);
        C5396wA.OooO0o();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public static Typeface OooO(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceOooO0oO = OooO0OO.OooO0oO(context, resources, i, str, i3);
        if (typefaceOooO0oO != null) {
            OooO0Oo.OooOO0(OooOO0(resources, i, str, i2, i3), typefaceOooO0oO);
        }
        return typefaceOooO0oO;
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static void OooO00o() {
        OooO0Oo.OooO0Oo();
    }

    @InterfaceC1485da
    public static Typeface OooO0O0(@InterfaceC1485da Context context, @InterfaceC0711Ka Typeface typeface, int i) {
        if (context != null) {
            return Typeface.create(typeface, i);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @InterfaceC1485da
    public static Typeface OooO0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka Typeface typeface, @InterfaceC4663ooOoOooO(from = 1, to = 1000) int i, boolean z) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        C1827ih.OooO0oO(i, 1, 1000, "weight");
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        return OooO0OO.OooO0oo(context, typeface, i, z);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public static Typeface OooO0Oo(@InterfaceC1485da Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da C4173oo00oOOO.OooO0OO[] oooO0OOArr, int i) {
        C5396wA.OooO0OO("TypefaceCompat.createFromFontInfo");
        try {
            return OooO0OO.OooO0Oo(context, cancellationSignal, oooO0OOArr, i);
        } finally {
            C5396wA.OooO0o();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    @Deprecated
    public static Typeface OooO0o(@InterfaceC1485da Context context, @InterfaceC1485da C4167oo00oO0O.OooO0O0 oooO0O0, @InterfaceC1485da Resources resources, int i, int i2, @InterfaceC0711Ka C0752Lm.OooO0o oooO0o, @InterfaceC0711Ka Handler handler, boolean z) {
        return OooO0oO(context, oooO0O0, resources, i, null, 0, i2, oooO0o, handler, z);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1300am(29)
    @InterfaceC0711Ka
    public static Typeface OooO0o0(@InterfaceC1485da Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da List<C4173oo00oOOO.OooO0OO[]> list, int i) {
        C5396wA.OooO0OO("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return OooO0OO.OooO0o0(context, cancellationSignal, list, i);
        } finally {
            C5396wA.OooO0o();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public static Typeface OooO0oO(@InterfaceC1485da Context context, @InterfaceC1485da C4167oo00oO0O.OooO0O0 oooO0O0, @InterfaceC1485da Resources resources, int i, @InterfaceC0711Ka String str, int i2, int i3, @InterfaceC0711Ka C0752Lm.OooO0o oooO0o, @InterfaceC0711Ka Handler handler, boolean z) {
        Typeface typefaceOooO0O0;
        if (oooO0O0 instanceof C4167oo00oO0O.OooO0o) {
            C4167oo00oO0O.OooO0o oooO0o2 = (C4167oo00oO0O.OooO0o) oooO0O0;
            Typeface typefaceOooOOO = OooOOO(oooO0o2.OooO0Oo());
            if (typefaceOooOOO != null) {
                if (oooO0o != null) {
                    oooO0o.OooO0Oo(typefaceOooOOO, handler);
                }
                return typefaceOooOOO;
            }
            typefaceOooO0O0 = C4173oo00oOOO.OooO0oO(context, oooO0o2.OooO00o() != null ? C5272uC.OooO00o(new Object[]{oooO0o2.OooO0OO(), oooO0o2.OooO00o()}) : C5272uC.OooO00o(new Object[]{oooO0o2.OooO0OO()}), i3, !z ? oooO0o != null : oooO0o2.OooO0O0() != 0, z ? oooO0o2.OooO0o0() : -1, C0752Lm.OooO0o.OooO0o0(handler), new OooO00o(oooO0o));
        } else {
            typefaceOooO0O0 = OooO0OO.OooO0O0(context, (C4167oo00oO0O.C4168OooO0Oo) oooO0O0, resources, i3);
            if (oooO0o != null) {
                if (typefaceOooO0O0 != null) {
                    oooO0o.OooO0Oo(typefaceOooO0O0, handler);
                } else {
                    oooO0o.OooO0OO(-3, handler);
                }
            }
        }
        if (typefaceOooO0O0 != null) {
            OooO0Oo.OooOO0(OooOO0(resources, i, str, i2, i3), typefaceOooO0O0);
        }
        return typefaceOooO0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    @Deprecated
    public static Typeface OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources, int i, String str, int i2) {
        return OooO(context, resources, i, str, 0, i2);
    }

    public static String OooOO0(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    @Deprecated
    public static Typeface OooOO0O(@InterfaceC1485da Resources resources, int i, int i2) {
        return OooOO0o(resources, i, null, 0, i2);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public static Typeface OooOO0o(@InterfaceC1485da Resources resources, int i, @InterfaceC0711Ka String str, int i2, int i3) {
        return OooO0Oo.OooO0o(OooOO0(resources, i, str, i2, i3));
    }

    public static Typeface OooOOO(@InterfaceC0711Ka String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    @InterfaceC0711Ka
    public static Typeface OooOOO0(Context context, Typeface typeface, int i) {
        BC bc = OooO0OO;
        C4167oo00oO0O.C4168OooO0Oo c4168OooO0OoOooOOO = bc.OooOOO(typeface);
        if (c4168OooO0OoOooOOO == null) {
            return null;
        }
        return bc.OooO0O0(context, c4168OooO0OoOooOOO, context.getResources(), i);
    }
}
