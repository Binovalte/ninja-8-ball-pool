package com.ninja.engine;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2086m1 {
    @InterfaceC1485da
    public static TypedValue OooO(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, @InterfaceC1485da String str) {
        TypedValue typedValueOooO00o = OooO00o(context, i);
        if (typedValueOooO00o != null) {
            return typedValueOooO00o;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    @InterfaceC0711Ka
    public static TypedValue OooO00o(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean OooO0O0(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, boolean z) {
        TypedValue typedValueOooO00o = OooO00o(context, i);
        if (typedValueOooO00o == null || typedValueOooO00o.type != 18) {
            return z;
        }
        return typedValueOooO00o.data != 0;
    }

    public static boolean OooO0OO(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, @InterfaceC1485da String str) {
        return OooO0oO(context, i, str) != 0;
    }

    @InterfaceC5553yi
    public static int OooO0Oo(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, @InterfaceC3522oOO0o0oo int i2) {
        TypedValue typedValueOooO00o = OooO00o(context, i);
        return (int) ((typedValueOooO00o == null || typedValueOooO00o.type != 5) ? context.getResources().getDimension(i2) : typedValueOooO00o.getDimension(context.getResources().getDisplayMetrics()));
    }

    @InterfaceC5553yi
    public static int OooO0o(@InterfaceC1485da Context context) {
        return OooO0Oo(context, C1293ak.OooO0OO.o0oOoO0o, C1293ak.OooO0o.oO0Oo);
    }

    public static int OooO0o0(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, int i2) {
        TypedValue typedValueOooO00o = OooO00o(context, i);
        return (typedValueOooO00o == null || typedValueOooO00o.type != 16) ? i2 : typedValueOooO00o.data;
    }

    public static int OooO0oO(@InterfaceC1485da Context context, @InterfaceC2615o0O00Ooo int i, @InterfaceC1485da String str) {
        return OooO(context, i, str).data;
    }

    public static int OooO0oo(@InterfaceC1485da View view, @InterfaceC2615o0O00Ooo int i) {
        return OooOO0(view, i).data;
    }

    @InterfaceC1485da
    public static TypedValue OooOO0(@InterfaceC1485da View view, @InterfaceC2615o0O00Ooo int i) {
        return OooO(view.getContext(), i, view.getClass().getCanonicalName());
    }
}
