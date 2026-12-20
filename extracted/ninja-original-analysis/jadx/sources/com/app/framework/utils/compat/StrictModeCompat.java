package com.app.framework.utils.compat;

import com.ninja.engine.AbstractC4398oo0ooooo;

/* JADX INFO: loaded from: classes.dex */
public class StrictModeCompat {
    public static int DETECT_VM_FILE_URI_EXPOSURE;
    public static int PENALTY_DEATH_ON_FILE_URI_EXPOSURE;

    static {
        DETECT_VM_FILE_URI_EXPOSURE = AbstractC4398oo0ooooo.OooO00o().DETECT_VM_FILE_URI_EXPOSURE() == null ? 8192 : AbstractC4398oo0ooooo.OooO00o().DETECT_VM_FILE_URI_EXPOSURE().intValue();
        PENALTY_DEATH_ON_FILE_URI_EXPOSURE = AbstractC4398oo0ooooo.OooO00o().PENALTY_DEATH_ON_FILE_URI_EXPOSURE() == null ? 67108864 : AbstractC4398oo0ooooo.OooO00o().PENALTY_DEATH_ON_FILE_URI_EXPOSURE().intValue();
    }

    public static boolean disableDeathOnFileUriExposure() {
        try {
            try {
                AbstractC4398oo0ooooo.OooO00o().disableDeathOnFileUriExposure();
                return true;
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        } catch (Throwable unused) {
            AbstractC4398oo0ooooo.OooO00o()._set_sVmPolicyMask(Integer.valueOf(AbstractC4398oo0ooooo.OooO00o().sVmPolicyMask().intValue() & (~(DETECT_VM_FILE_URI_EXPOSURE | PENALTY_DEATH_ON_FILE_URI_EXPOSURE))));
            return true;
        }
    }
}
