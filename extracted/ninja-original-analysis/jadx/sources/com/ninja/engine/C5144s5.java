package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: renamed from: com.ninja.engine.s5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5144s5 {
    public static final int[] OooO00o = {android.R.attr.theme, C1293ak.OooO0OO.oO0o000o};
    public static final int[] OooO0O0 = {C1293ak.OooO0OO.o0o0Oo0o};

    @InterfaceC5439ww
    public static int OooO00o(@InterfaceC1485da Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooO00o);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    @InterfaceC5439ww
    public static int OooO0O0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooO0O0, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @InterfaceC1485da
    public static Context OooO0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        int iOooO0O0 = OooO0O0(context, attributeSet, i, i2);
        boolean z = (context instanceof C3788oOo00OOo) && ((C3788oOo00OOo) context).OooO0OO() == iOooO0O0;
        if (iOooO0O0 == 0 || z) {
            return context;
        }
        C3788oOo00OOo c3788oOo00OOo = new C3788oOo00OOo(context, iOooO0O0);
        int iOooO00o = OooO00o(context, attributeSet);
        if (iOooO00o != 0) {
            c3788oOo00OOo.getTheme().applyStyle(iOooO00o, true);
        }
        return c3788oOo00OOo;
    }
}
