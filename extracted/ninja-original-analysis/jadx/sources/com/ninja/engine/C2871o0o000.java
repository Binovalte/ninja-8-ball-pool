package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: renamed from: com.ninja.engine.o0o000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2871o0o000 {

    @InterfaceC1485da
    public final C2875o0o0000o OooO00o;

    @InterfaceC1485da
    public final C2875o0o0000o OooO0O0;

    @InterfaceC1485da
    public final C2875o0o0000o OooO0OO;

    @InterfaceC1485da
    public final C2875o0o0000o OooO0Oo;

    @InterfaceC1485da
    public final C2875o0o0000o OooO0o;

    @InterfaceC1485da
    public final C2875o0o0000o OooO0o0;

    @InterfaceC1485da
    public final C2875o0o0000o OooO0oO;

    @InterfaceC1485da
    public final Paint OooO0oo;

    public C2871o0o000(@InterfaceC1485da Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C2086m1.OooO0oO(context, C1293ak.OooO0OO.o0o0O0o0, com.google.android.material.datepicker.OooO0o.class.getCanonicalName()), C1293ak.OooOOOO.oOO0oOO0);
        this.OooO00o = C2875o0o0000o.OooO00o(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO0oOoO, 0));
        this.OooO0oO = C2875o0o0000o.OooO00o(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO0oOOo, 0));
        this.OooO0O0 = C2875o0o0000o.OooO00o(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO0oOo, 0));
        this.OooO0OO = C2875o0o0000o.OooO00o(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO0oOoo, 0));
        ColorStateList colorStateListOooO00o = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOO0oo0);
        this.OooO0Oo = C2875o0o0000o.OooO00o(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO0oo0o, 0));
        this.OooO0o0 = C2875o0o0000o.OooO00o(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO0oo0O, 0));
        this.OooO0o = C2875o0o0000o.OooO00o(context, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOO0oo, 0));
        Paint paint = new Paint();
        this.OooO0oo = paint;
        paint.setColor(colorStateListOooO00o.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
