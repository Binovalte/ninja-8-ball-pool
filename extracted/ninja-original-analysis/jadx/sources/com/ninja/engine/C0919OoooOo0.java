package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityRecord;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.OoooOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0919OoooOo0 {
    public static final int OooO = 32768;

    @Deprecated
    public static final int OooO00o = 128;

    @Deprecated
    public static final int OooO0O0 = 256;

    @Deprecated
    public static final int OooO0OO = 512;

    @Deprecated
    public static final int OooO0Oo = 1024;

    @Deprecated
    public static final int OooO0o = 4096;

    @Deprecated
    public static final int OooO0o0 = 2048;

    @Deprecated
    public static final int OooO0oO = 8192;
    public static final int OooO0oo = 16384;
    public static final int OooOO0 = 65536;
    public static final int OooOO0O = 131072;
    public static final int OooOO0o = 262144;
    public static final int OooOOO = 1048576;
    public static final int OooOOO0 = 524288;
    public static final int OooOOOO = 2097152;
    public static final int OooOOOo = 4194304;
    public static final int OooOOo = 16777216;
    public static final int OooOOo0 = 8388608;
    public static final int OooOOoo = 67108864;
    public static final int OooOo = 8;
    public static final int OooOo0 = 1;
    public static final int OooOo00 = 0;
    public static final int OooOo0O = 2;
    public static final int OooOo0o = 4;
    public static final int OooOoO = 32;
    public static final int OooOoO0 = 16;
    public static final int OooOoOO = 64;
    public static final int OooOoo = 256;
    public static final int OooOoo0 = 128;
    public static final int OooOooO = 512;
    public static final int OooOooo = 1024;
    public static final int Oooo000 = 2048;
    public static final int Oooo00O = 4096;
    public static final int Oooo00o = -1;

    /* JADX INFO: renamed from: com.ninja.engine.OoooOo0$OooO00o */
    @InterfaceC1300am(34)
    public static class OooO00o {
        public static boolean OooO00o(AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.isAccessibilityDataSensitive();
        }

        public static void OooO0O0(AccessibilityEvent accessibilityEvent, boolean z) {
            accessibilityEvent.setAccessibilityDataSensitive(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OoooOo0$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    public static void OooO(@InterfaceC1485da AccessibilityEvent accessibilityEvent, boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            OooO00o.OooO0O0(accessibilityEvent, z);
        }
    }

    @InterfaceC0698Jl(expression = "event.appendRecord(record)")
    @Deprecated
    public static void OooO00o(AccessibilityEvent accessibilityEvent, C2263o0000o0O c2263o0000o0O) {
        accessibilityEvent.appendRecord((AccessibilityRecord) c2263o0000o0O.OooO0oO());
    }

    @Deprecated
    public static C2263o0000o0O OooO0O0(AccessibilityEvent accessibilityEvent) {
        return new C2263o0000o0O(accessibilityEvent);
    }

    @InterfaceC0698Jl(expression = "event.getAction()")
    @Deprecated
    public static int OooO0OO(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getAction();
    }

    @InterfaceC0698Jl(expression = "event.getContentChangeTypes()")
    @SuppressLint({"WrongConstant"})
    @Deprecated
    public static int OooO0Oo(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    @Deprecated
    public static C2263o0000o0O OooO0o(AccessibilityEvent accessibilityEvent, int i) {
        return new C2263o0000o0O(accessibilityEvent.getRecord(i));
    }

    @InterfaceC0698Jl(expression = "event.getMovementGranularity()")
    @Deprecated
    public static int OooO0o0(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getMovementGranularity();
    }

    @InterfaceC0698Jl(expression = "event.getRecordCount()")
    @Deprecated
    public static int OooO0oO(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getRecordCount();
    }

    public static boolean OooO0oo(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO00o.OooO00o(accessibilityEvent);
        }
        return false;
    }

    @InterfaceC0698Jl(expression = "event.setAction(action)")
    @Deprecated
    public static void OooOO0(@InterfaceC1485da AccessibilityEvent accessibilityEvent, int i) {
        accessibilityEvent.setAction(i);
    }

    @InterfaceC0698Jl(expression = "event.setContentChangeTypes(changeTypes)")
    @Deprecated
    public static void OooOO0O(@InterfaceC1485da AccessibilityEvent accessibilityEvent, int i) {
        accessibilityEvent.setContentChangeTypes(i);
    }

    @InterfaceC0698Jl(expression = "event.setMovementGranularity(granularity)")
    @Deprecated
    public static void OooOO0o(@InterfaceC1485da AccessibilityEvent accessibilityEvent, int i) {
        accessibilityEvent.setMovementGranularity(i);
    }
}
