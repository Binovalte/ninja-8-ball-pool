package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3290oO0O0oOO {
    public static final /* synthetic */ <T> T OooO00o(Context context) {
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0ooo);
        return (T) C3284oO0O0oO.OooOOoo(context, Object.class);
    }

    public static final void OooO0O0(@InterfaceC1993ka Context context, @InterfaceC5439ww int i, @InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super TypedArray, C1736hE> interfaceC4234oo0OO00) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, iArr);
        interfaceC4234oo0OO00.OooOoO(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static final void OooO0OO(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet, @InterfaceC1993ka int[] iArr, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super TypedArray, C1736hE> interfaceC4234oo0OO00) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        interfaceC4234oo0OO00.OooOoO(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void OooO0Oo(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        interfaceC4234oo0OO00.OooOoO(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }
}
