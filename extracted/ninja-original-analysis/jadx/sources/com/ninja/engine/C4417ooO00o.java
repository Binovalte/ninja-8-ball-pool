package com.ninja.engine;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ContextThemeWrapper;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.ooO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4417ooO00o {
    public static final String OooO00o = "ooO00o";

    @InterfaceC1300am(api = 30)
    public static void OooO00o(@InterfaceC1485da Map<Integer, Integer> map, @InterfaceC1485da TypedArray typedArray, @InterfaceC0711Ka TypedArray typedArray2, @InterfaceC3158oO0000O int i) {
        if (typedArray2 == null) {
            typedArray2 = typedArray;
        }
        for (int i2 = 0; i2 < typedArray.getIndexCount(); i2++) {
            int resourceId = typedArray2.getResourceId(i2, 0);
            if (resourceId != 0 && typedArray.hasValue(i2) && C1009Rm.OooO0O0(typedArray.getType(i2))) {
                map.put(Integer.valueOf(resourceId), Integer.valueOf(H1.OooOOOO(typedArray.getColor(i2, 0), i)));
            }
        }
    }

    @InterfaceC1485da
    public static void OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da C4423ooO00oO0 c4423ooO00oO0) {
        if (OooO0Oo()) {
            Map<Integer, Integer> mapOooO0OO = OooO0OO(context, c4423ooO00oO0);
            int iOooO0o0 = c4423ooO00oO0.OooO0o0(0);
            if (!C1009Rm.OooO00o(context, mapOooO0OO) || iOooO0o0 == 0) {
                return;
            }
            Sy.OooO00o(context, iOooO0o0);
        }
    }

    @InterfaceC1300am(api = 30)
    public static Map<Integer, Integer> OooO0OO(Context context, C4423ooO00oO0 c4423ooO00oO0) {
        HashMap map = new HashMap();
        int iOooO0OO = H1.OooO0OO(context, c4423ooO00oO0.OooO0O0(), OooO00o);
        for (int i : c4423ooO00oO0.OooO0Oo()) {
            map.put(Integer.valueOf(i), Integer.valueOf(H1.OooOOOO(C3284oO0O0oO.OooO0oO(context, i), iOooO0OO)));
        }
        C4421ooO00o0o c4421ooO00o0oOooO0OO = c4423ooO00oO0.OooO0OO();
        if (c4421ooO00o0oOooO0OO != null) {
            int[] iArrOooO0Oo = c4421ooO00o0oOooO0OO.OooO0Oo();
            if (iArrOooO0Oo.length > 0) {
                int iOooO0o0 = c4421ooO00o0oOooO0OO.OooO0o0();
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArrOooO0Oo);
                TypedArray typedArrayObtainStyledAttributes2 = iOooO0o0 != 0 ? new ContextThemeWrapper(context, iOooO0o0).obtainStyledAttributes(iArrOooO0Oo) : null;
                OooO00o(map, typedArrayObtainStyledAttributes, typedArrayObtainStyledAttributes2, iOooO0OO);
                typedArrayObtainStyledAttributes.recycle();
                if (typedArrayObtainStyledAttributes2 != null) {
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return map;
    }

    @InterfaceC3028o0oo0000(api = 30)
    public static boolean OooO0Oo() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @InterfaceC1485da
    public static Context OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da C4423ooO00oO0 c4423ooO00oO0) {
        if (!OooO0Oo()) {
            return context;
        }
        Map<Integer, Integer> mapOooO0OO = OooO0OO(context, c4423ooO00oO0);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, c4423ooO00oO0.OooO0o0(C1293ak.OooOOO.o0Oo0O00));
        contextThemeWrapper.applyOverrideConfiguration(new Configuration());
        return C1009Rm.OooO00o(contextThemeWrapper, mapOooO0OO) ? contextThemeWrapper : context;
    }
}
