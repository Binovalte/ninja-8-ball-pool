package com.ninja.engine;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class IC {
    @InterfaceC0711Ka
    public static Typeface OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da Typeface typeface) {
        return OooO0O0(context.getResources().getConfiguration(), typeface);
    }

    @InterfaceC0711Ka
    public static Typeface OooO0O0(@InterfaceC1485da Configuration configuration, @InterfaceC1485da Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, B5.OooO0o0(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }
}
