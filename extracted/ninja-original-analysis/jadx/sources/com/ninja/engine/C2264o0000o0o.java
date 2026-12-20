package com.ninja.engine;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: com.ninja.engine.o0000o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2264o0000o0o {
    public static final int OooO = 8;
    public static final int OooO00o = 1;
    public static final int OooO0O0 = 2;
    public static final int OooO0OO = 4;
    public static final int OooO0Oo = 8;
    public static final int OooO0o = -1;
    public static final int OooO0o0 = 32;
    public static final int OooO0oO = 2;
    public static final int OooO0oo = 4;
    public static final int OooOO0 = 16;
    public static final int OooOO0O = 32;

    @InterfaceC1485da
    public static String OooO00o(int i) {
        if (i == 1) {
            return "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT";
        }
        if (i == 2) {
            return "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION";
        }
        if (i != 4) {
            return i != 8 ? "UNKNOWN" : "CAPABILITY_CAN_FILTER_KEY_EVENTS";
        }
        return "CAPABILITY_CAN_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
    }

    @InterfaceC1485da
    public static String OooO0O0(int i) {
        StringBuilder sb = new StringBuilder();
        String str = "[";
        while (true) {
            sb.append(str);
            while (true) {
                if (i <= 0) {
                    sb.append("]");
                    return sb.toString();
                }
                int iNumberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(i);
                i &= ~iNumberOfTrailingZeros;
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                if (iNumberOfTrailingZeros == 1) {
                    str = "FEEDBACK_SPOKEN";
                    break;
                }
                if (iNumberOfTrailingZeros == 2) {
                    str = "FEEDBACK_HAPTIC";
                    break;
                }
                if (iNumberOfTrailingZeros == 4) {
                    str = "FEEDBACK_AUDIBLE";
                    break;
                }
                if (iNumberOfTrailingZeros == 8) {
                    str = "FEEDBACK_VISUAL";
                    break;
                }
                if (iNumberOfTrailingZeros == 16) {
                    str = "FEEDBACK_GENERIC";
                    break;
                }
            }
        }
    }

    @InterfaceC0711Ka
    public static String OooO0OO(int i) {
        if (i == 1) {
            return "DEFAULT";
        }
        if (i == 2) {
            return "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS";
        }
        if (i == 4) {
            return "FLAG_REQUEST_TOUCH_EXPLORATION_MODE";
        }
        if (i == 8) {
            return "FLAG_REQUEST_ENHANCED_WEB_ACCESSIBILITY";
        }
        if (i == 16) {
            return "FLAG_REPORT_VIEW_IDS";
        }
        if (i != 32) {
            return null;
        }
        return "FLAG_REQUEST_FILTER_KEY_EVENTS";
    }

    @InterfaceC0698Jl(expression = "info.getCapabilities()")
    @Deprecated
    public static int OooO0Oo(@InterfaceC1485da AccessibilityServiceInfo accessibilityServiceInfo) {
        return accessibilityServiceInfo.getCapabilities();
    }

    @InterfaceC0698Jl(expression = "info.loadDescription(packageManager)")
    @InterfaceC0711Ka
    @Deprecated
    public static String OooO0o0(@InterfaceC1485da AccessibilityServiceInfo accessibilityServiceInfo, @InterfaceC1485da PackageManager packageManager) {
        return accessibilityServiceInfo.loadDescription(packageManager);
    }
}
