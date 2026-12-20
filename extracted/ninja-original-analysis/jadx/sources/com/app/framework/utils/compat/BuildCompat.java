package com.app.framework.utils.compat;

import android.os.Build;
import com.ninja.engine.C5510y0;

/* JADX INFO: loaded from: classes.dex */
public class BuildCompat {
    private static ROMType sRomType;

    public enum ROMType {
        EMUI,
        MIUI,
        FLYME,
        COLOR_OS,
        LETV,
        VIVO,
        _360,
        SAMSUNG,
        OTHER
    }

    public static int getPreviewSDKInt() {
        if (Build.VERSION.SDK_INT < 23) {
            return 0;
        }
        try {
            return Build.VERSION.PREVIEW_SDK_INT;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static ROMType getROMType() {
        ROMType rOMType;
        if (sRomType == null) {
            if (isEMUI()) {
                rOMType = ROMType.EMUI;
            } else if (isMIUI()) {
                rOMType = ROMType.MIUI;
            } else if (isFlyme()) {
                rOMType = ROMType.FLYME;
            } else if (isColorOS()) {
                rOMType = ROMType.COLOR_OS;
            } else if (is360UI()) {
                rOMType = ROMType._360;
            } else if (isLetv()) {
                rOMType = ROMType.LETV;
            } else if (isVivo()) {
                rOMType = ROMType.VIVO;
            } else {
                rOMType = isSamsung() ? ROMType.SAMSUNG : ROMType.OTHER;
            }
            sRomType = rOMType;
        }
        return sRomType;
    }

    public static boolean is360UI() {
        String str = SystemPropertiesCompat.get("ro.build.uiversion");
        return str != null && str.toUpperCase().contains("360UI");
    }

    public static boolean isColorOS() {
        return SystemPropertiesCompat.isExist("ro.build.version.opporom") || SystemPropertiesCompat.isExist("ro.rom.different.version");
    }

    public static boolean isEMUI() {
        if (Build.DISPLAY.toUpperCase().startsWith("EMUI")) {
            return true;
        }
        String str = SystemPropertiesCompat.get("ro.build.version.emui");
        return str != null && str.contains("EmotionUI");
    }

    public static boolean isFlyme() {
        return Build.DISPLAY.toLowerCase().contains("flyme");
    }

    public static boolean isL() {
        return true;
    }

    public static boolean isLetv() {
        return Build.MANUFACTURER.equalsIgnoreCase("Letv");
    }

    public static boolean isM() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static boolean isMIUI() {
        return SystemPropertiesCompat.getInt("ro.miui.ui.version.code", 0) > 0;
    }

    public static boolean isN() {
        int i = Build.VERSION.SDK_INT;
        if (i < 24) {
            return i >= 23 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isN_MR1() {
        int i = Build.VERSION.SDK_INT;
        if (i < 25) {
            return i >= 24 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isOreo() {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return i >= 25 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isPie() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return i >= 27 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isQ() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return i >= 28 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isR() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            return i >= 29 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isS() {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            return i >= 30 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isSamsung() {
        return C5510y0.OooO0O0.equalsIgnoreCase(Build.BRAND) || C5510y0.OooO0O0.equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean isTiramisu() {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            return i >= 32 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isU() {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            return i >= 33 && Build.VERSION.PREVIEW_SDK_INT == 1;
        }
        return true;
    }

    public static boolean isVivo() {
        return SystemPropertiesCompat.isExist("ro.vivo.os.build.display.id");
    }
}
