package com.ninja.engine;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.TileService;

/* JADX INFO: renamed from: com.ninja.engine.vz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5384vz {
    public static OooO0OO OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.vz$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        public static void OooO00o(TileService tileService, Intent intent) {
            tileService.startActivityAndCollapse(intent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.vz$OooO0O0 */
    @InterfaceC1300am(34)
    public static class OooO0O0 {
        public static void OooO00o(TileService tileService, PendingIntent pendingIntent) {
            tileService.startActivityAndCollapse(pendingIntent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.vz$OooO0OO */
    public interface OooO0OO {
        void OooO00o(Intent intent);

        void OooO0O0(PendingIntent pendingIntent);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static void OooO00o() {
        OooO00o = null;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static void OooO0O0(@InterfaceC1485da OooO0OO oooO0OO) {
        OooO00o = oooO0OO;
    }

    public static void OooO0OO(@InterfaceC1485da TileService tileService, @InterfaceC1485da C0843Of c0843Of) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            OooO0OO oooO0OO = OooO00o;
            if (oooO0OO != null) {
                oooO0OO.OooO0O0(c0843Of.OooO0o());
                return;
            } else {
                OooO0O0.OooO00o(tileService, c0843Of.OooO0o());
                return;
            }
        }
        if (i >= 24) {
            OooO0OO oooO0OO2 = OooO00o;
            if (oooO0OO2 != null) {
                oooO0OO2.OooO00o(c0843Of.OooO0Oo());
            } else {
                OooO00o.OooO00o(tileService, c0843Of.OooO0Oo());
            }
        }
    }
}
