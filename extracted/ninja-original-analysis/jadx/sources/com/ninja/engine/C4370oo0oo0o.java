package com.ninja.engine;

import android.app.GrammaticalInflectionManager;
import android.content.Context;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4370oo0oo0o {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 3;

    /* JADX INFO: renamed from: com.ninja.engine.oo0oo0o$OooO00o */
    @InterfaceC1300am(34)
    public static class OooO00o {
        public static int OooO00o(Context context) {
            return OooO0O0(context).getApplicationGrammaticalGender();
        }

        public static GrammaticalInflectionManager OooO0O0(Context context) {
            return (GrammaticalInflectionManager) context.getSystemService(GrammaticalInflectionManager.class);
        }

        public static void OooO0OO(Context context, int i) {
            OooO0O0(context).setRequestedApplicationGrammaticalGender(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0oo0o$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    @InterfaceC2410o00OO0OO
    @InterfaceC5173sc(markerClass = {C2802o0Oo0oO0.OooO0O0.class})
    public static int OooO00o(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO00o.OooO00o(context);
        }
        return 0;
    }

    @InterfaceC2410o00OO0OO
    @InterfaceC5173sc(markerClass = {C2802o0Oo0oO0.OooO0O0.class})
    public static void OooO0O0(@InterfaceC1485da Context context, int i) {
        if (Build.VERSION.SDK_INT >= 34) {
            OooO00o.OooO0OO(context, i);
        }
    }
}
