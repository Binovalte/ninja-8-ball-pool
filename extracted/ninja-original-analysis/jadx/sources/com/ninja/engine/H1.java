package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class H1 {
    public static final int OooO = 10;
    public static final float OooO00o = 1.0f;
    public static final float OooO0O0 = 0.54f;
    public static final float OooO0OO = 0.38f;
    public static final float OooO0Oo = 0.32f;
    public static final int OooO0o = 40;
    public static final float OooO0o0 = 0.12f;
    public static final int OooO0oO = 100;
    public static final int OooO0oo = 90;
    public static final int OooOO0 = 94;
    public static final int OooOO0O = 92;
    public static final int OooOO0o = 80;
    public static final int OooOOO = 30;
    public static final int OooOOO0 = 20;
    public static final int OooOOOO = 90;
    public static final int OooOOOo = 12;
    public static final int OooOOo = 6;
    public static final int OooOOo0 = 17;

    @InterfaceC1485da
    public static C3172oO000o0 OooO(@InterfaceC3158oO0000O int i, boolean z) {
        return z ? new C3172oO000o0(OooO0oO(i, 40), OooO0oO(i, 100), OooO0oO(i, 90), OooO0oO(i, 10)) : new C3172oO000o0(OooO0oO(i, 80), OooO0oO(i, 20), OooO0oO(i, 30), OooO0oO(i, 90));
    }

    @InterfaceC3158oO0000O
    public static int OooO00o(@InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i2) {
        return C3179oO000o0o.OooOooO(i, (Color.alpha(i) * i2) / 255);
    }

    @InterfaceC3158oO0000O
    public static int OooO0O0(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, @InterfaceC3158oO0000O int i2) {
        Integer numOooO0o = OooO0o(context, i);
        return numOooO0o != null ? numOooO0o.intValue() : i2;
    }

    @InterfaceC3158oO0000O
    public static int OooO0OO(Context context, @InterfaceC2615o0O00Ooo int i, String str) {
        return OooOo0o(context, C2086m1.OooO(context, i, str));
    }

    @InterfaceC3158oO0000O
    public static int OooO0Oo(@InterfaceC1485da View view, @InterfaceC2615o0O00Ooo int i) {
        return OooOo0o(view.getContext(), C2086m1.OooOO0(view, i));
    }

    @InterfaceC3158oO0000O
    @InterfaceC0711Ka
    public static Integer OooO0o(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i) {
        TypedValue typedValueOooO00o = C2086m1.OooO00o(context, i);
        if (typedValueOooO00o != null) {
            return Integer.valueOf(OooOo0o(context, typedValueOooO00o));
        }
        return null;
    }

    @InterfaceC3158oO0000O
    public static int OooO0o0(@InterfaceC1485da View view, @InterfaceC2615o0O00Ooo int i, @InterfaceC3158oO0000O int i2) {
        return OooO0O0(view.getContext(), i, i2);
    }

    @InterfaceC3158oO0000O
    public static int OooO0oO(@InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = 100) int i2) {
        C4432ooO0O000 c4432ooO0O000OooO0O0 = C4432ooO0O000.OooO0O0(i);
        c4432ooO0O000OooO0O0.OooOO0(i2);
        return c4432ooO0O000OooO0O0.OooOO0O();
    }

    @InterfaceC3158oO0000O
    public static int OooO0oo(@InterfaceC3158oO0000O int i, @InterfaceC4663ooOoOooO(from = 0, to = 100) int i2, int i3) {
        C4432ooO0O000 c4432ooO0O000OooO0O0 = C4432ooO0O000.OooO0O0(OooO0oO(i, i2));
        c4432ooO0O000OooO0O0.OooO0oO(i3);
        return c4432ooO0O000OooO0O0.OooOO0O();
    }

    @InterfaceC1485da
    public static C3172oO000o0 OooOO0(@InterfaceC1485da Context context, @InterfaceC3158oO0000O int i) {
        return OooO(i, OooOOo(context));
    }

    @InterfaceC1485da
    public static ColorStateList OooOO0O(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, @InterfaceC1485da ColorStateList colorStateList) {
        TypedValue typedValueOooO00o = C2086m1.OooO00o(context, i);
        ColorStateList colorStateListOooOo = typedValueOooO00o != null ? OooOo(context, typedValueOooO00o) : null;
        return colorStateListOooOo == null ? colorStateList : colorStateListOooOo;
    }

    @InterfaceC0711Ka
    public static ColorStateList OooOO0o(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i) {
        TypedValue typedValueOooO00o = C2086m1.OooO00o(context, i);
        if (typedValueOooO00o == null) {
            return null;
        }
        int i2 = typedValueOooO00o.resourceId;
        if (i2 != 0) {
            return C3284oO0O0oO.OooO0oo(context, i2);
        }
        int i3 = typedValueOooO00o.data;
        if (i3 != 0) {
            return ColorStateList.valueOf(i3);
        }
        return null;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC3158oO0000O
    public static int OooOOO(@InterfaceC1485da Context context, @InterfaceC3158oO0000O int i) {
        return OooO0oo(i, OooOOo(context) ? 92 : 17, 6);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC3158oO0000O
    public static int OooOOO0(@InterfaceC1485da Context context, @InterfaceC3158oO0000O int i) {
        return OooO0oo(i, OooOOo(context) ? 94 : 12, 6);
    }

    @InterfaceC3158oO0000O
    public static int OooOOOO(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
        return C2763o0OOoOOO.OooO0O0(i, i2);
    }

    @InterfaceC3158oO0000O
    public static int OooOOOo(@InterfaceC1485da Context context, @InterfaceC3158oO0000O int i) {
        return OooOOOO(i, OooO0OO(context, C1293ak.OooO0OO.o00Oo0O, H1.class.getCanonicalName()));
    }

    public static boolean OooOOo(@InterfaceC1485da Context context) {
        return C2086m1.OooO0O0(context, C1293ak.OooO0OO.o0OooOo, true);
    }

    public static boolean OooOOo0(@InterfaceC3158oO0000O int i) {
        return i != 0 && C3179oO000o0o.OooOOO(i) > 0.5d;
    }

    @InterfaceC3158oO0000O
    public static int OooOOoo(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
        return C3179oO000o0o.OooOo0O(i2, i);
    }

    public static ColorStateList OooOo(@InterfaceC1485da Context context, @InterfaceC1485da TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? C3284oO0O0oO.OooO0oo(context, i) : ColorStateList.valueOf(typedValue.data);
    }

    @InterfaceC3158oO0000O
    public static int OooOo0(@InterfaceC1485da View view, @InterfaceC2615o0O00Ooo int i, @InterfaceC2615o0O00Ooo int i2) {
        return OooOo0O(view, i, i2, 1.0f);
    }

    @InterfaceC3158oO0000O
    public static int OooOo00(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        return OooOOoo(i, C3179oO000o0o.OooOooO(i2, Math.round(Color.alpha(i2) * f)));
    }

    @InterfaceC3158oO0000O
    public static int OooOo0O(@InterfaceC1485da View view, @InterfaceC2615o0O00Ooo int i, @InterfaceC2615o0O00Ooo int i2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        return OooOo00(OooO0Oo(view, i), OooO0Oo(view, i2), f);
    }

    public static int OooOo0o(@InterfaceC1485da Context context, @InterfaceC1485da TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? C3284oO0O0oO.OooO0oO(context, i) : typedValue.data;
    }
}
