package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;

/* JADX INFO: renamed from: com.ninja.engine.oOOO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3565oOOO00o {
    public static final int OooO00o = 3840;
    public static final int OooO0O0 = 2160;

    /* JADX INFO: renamed from: com.ninja.engine.oOOO00o$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        @InterfaceC1485da
        public static OooO0O0 OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da Display display) {
            Display.Mode mode = display.getMode();
            Point pointOooO00o = C3565oOOO00o.OooO00o(context, display);
            return (pointOooO00o == null || OooO0Oo(mode, pointOooO00o)) ? new OooO0O0(mode, true) : new OooO0O0(mode, pointOooO00o);
        }

        @InterfaceC1485da
        @SuppressLint({"ArrayReturn"})
        public static OooO0O0[] OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da Display display) {
            Display.Mode[] supportedModes = display.getSupportedModes();
            OooO0O0[] oooO0O0Arr = new OooO0O0[supportedModes.length];
            Display.Mode mode = display.getMode();
            Point pointOooO00o = C3565oOOO00o.OooO00o(context, display);
            if (pointOooO00o == null || OooO0Oo(mode, pointOooO00o)) {
                for (int i = 0; i < supportedModes.length; i++) {
                    oooO0O0Arr[i] = new OooO0O0(supportedModes[i], OooO0o0(supportedModes[i], mode));
                }
            } else {
                for (int i2 = 0; i2 < supportedModes.length; i2++) {
                    oooO0O0Arr[i2] = OooO0o0(supportedModes[i2], mode) ? new OooO0O0(supportedModes[i2], pointOooO00o) : new OooO0O0(supportedModes[i2], false);
                }
            }
            return oooO0O0Arr;
        }

        public static boolean OooO0OO(@InterfaceC1485da Display display) {
            Display.Mode mode = display.getMode();
            for (Display.Mode mode2 : display.getSupportedModes()) {
                if (mode.getPhysicalHeight() < mode2.getPhysicalHeight() || mode.getPhysicalWidth() < mode2.getPhysicalWidth()) {
                    return false;
                }
            }
            return true;
        }

        public static boolean OooO0Oo(Display.Mode mode, Point point) {
            return (mode.getPhysicalWidth() == point.x && mode.getPhysicalHeight() == point.y) || (mode.getPhysicalWidth() == point.y && mode.getPhysicalHeight() == point.x);
        }

        public static boolean OooO0o0(Display.Mode mode, Display.Mode mode2) {
            return mode.getPhysicalWidth() == mode2.getPhysicalWidth() && mode.getPhysicalHeight() == mode2.getPhysicalHeight();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO00o$OooO0O0 */
    public static final class OooO0O0 {
        public final Display.Mode OooO00o;
        public final Point OooO0O0;
        public final boolean OooO0OO;

        /* JADX INFO: renamed from: com.ninja.engine.oOOO00o$OooO0O0$OooO00o */
        @InterfaceC1300am(23)
        public static class OooO00o {
            public static int OooO00o(Display.Mode mode) {
                return mode.getPhysicalHeight();
            }

            public static int OooO0O0(Display.Mode mode) {
                return mode.getPhysicalWidth();
            }
        }

        public OooO0O0(@InterfaceC1485da Point point) {
            C1827ih.OooOOO0(point, "physicalSize == null");
            this.OooO0O0 = point;
            this.OooO00o = null;
            this.OooO0OO = true;
        }

        public int OooO00o() {
            return this.OooO0O0.y;
        }

        public int OooO0O0() {
            return this.OooO0O0.x;
        }

        @Deprecated
        public boolean OooO0OO() {
            return this.OooO0OO;
        }

        @InterfaceC1300am(23)
        @InterfaceC0711Ka
        public Display.Mode OooO0Oo() {
            return this.OooO00o;
        }

        @InterfaceC1300am(23)
        public OooO0O0(@InterfaceC1485da Display.Mode mode, @InterfaceC1485da Point point) {
            C1827ih.OooOOO0(mode, "mode == null, can't wrap a null reference");
            C1827ih.OooOOO0(point, "physicalSize == null");
            this.OooO0O0 = point;
            this.OooO00o = mode;
            this.OooO0OO = true;
        }

        @InterfaceC1300am(23)
        public OooO0O0(@InterfaceC1485da Display.Mode mode, boolean z) {
            C1827ih.OooOOO0(mode, "mode == null, can't wrap a null reference");
            this.OooO0O0 = new Point(OooO00o.OooO0O0(mode), OooO00o.OooO00o(mode));
            this.OooO00o = mode;
            this.OooO0OO = z;
        }
    }

    public static Point OooO(@InterfaceC1485da String str) throws NumberFormatException {
        String[] strArrSplit = str.trim().split("x", -1);
        if (strArrSplit.length == 2) {
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            if (i > 0 && i2 > 0) {
                return new Point(i, i2);
            }
        }
        throw new NumberFormatException();
    }

    public static Point OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da Display display) {
        Point pointOooOO0 = OooOO0(Build.VERSION.SDK_INT < 28 ? "sys.display-size" : "vendor.display-size", display);
        if (pointOooOO0 != null) {
            return pointOooOO0;
        }
        if (OooO0oO(context) && OooO0o(display)) {
            return new Point(OooO00o, OooO0O0);
        }
        return null;
    }

    @InterfaceC1485da
    public static Point OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da Display display) {
        Point pointOooO00o = OooO00o(context, display);
        if (pointOooO00o != null) {
            return pointOooO00o;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point;
    }

    @InterfaceC1485da
    public static OooO0O0 OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da Display display) {
        return Build.VERSION.SDK_INT >= 23 ? OooO00o.OooO00o(context, display) : new OooO0O0(OooO0O0(context, display));
    }

    @InterfaceC1485da
    @SuppressLint({"ArrayReturn"})
    public static OooO0O0[] OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da Display display) {
        return Build.VERSION.SDK_INT >= 23 ? OooO00o.OooO0O0(context, display) : new OooO0O0[]{OooO0OO(context, display)};
    }

    public static boolean OooO0o(@InterfaceC1485da Display display) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0OO(display);
        }
        return true;
    }

    @InterfaceC0711Ka
    public static String OooO0o0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean OooO0oO(@InterfaceC1485da Context context) {
        return OooO0oo(context) && "Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd");
    }

    public static boolean OooO0oo(@InterfaceC1485da Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    @InterfaceC0711Ka
    public static Point OooOO0(@InterfaceC1485da String str, @InterfaceC1485da Display display) {
        if (display.getDisplayId() != 0) {
            return null;
        }
        String strOooO0o0 = OooO0o0(str);
        if (!TextUtils.isEmpty(strOooO0o0) && strOooO0o0 != null) {
            try {
                return OooO(strOooO0o0);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }
}
