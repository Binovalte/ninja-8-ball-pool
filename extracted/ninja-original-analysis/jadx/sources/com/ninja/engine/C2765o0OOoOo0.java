package com.ninja.engine;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.o0OOoOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2765o0OOoOo0 {

    /* JADX INFO: renamed from: com.ninja.engine.o0OOoOo0$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        public static ColorFilter OooO00o(int i, Object obj) {
            return new BlendModeColorFilter(i, (BlendMode) obj);
        }
    }

    @InterfaceC0711Ka
    public static ColorFilter OooO00o(int i, @InterfaceC1485da EnumC2764o0OOoOo enumC2764o0OOoOo) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object objOooO00o = C2767o0OOoo0.OooO0O0.OooO00o(enumC2764o0OOoOo);
            if (objOooO00o != null) {
                return OooO00o.OooO00o(i, objOooO00o);
            }
            return null;
        }
        PorterDuff.Mode modeOooO00o = C2767o0OOoo0.OooO00o(enumC2764o0OOoOo);
        if (modeOooO00o != null) {
            return new PorterDuffColorFilter(i, modeOooO00o);
        }
        return null;
    }
}
