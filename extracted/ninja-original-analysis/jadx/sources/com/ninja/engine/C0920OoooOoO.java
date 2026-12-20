package com.ninja.engine;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.OoooOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0920OoooOoO {

    /* JADX INFO: renamed from: com.ninja.engine.OoooOoO$OooO00o */
    @Deprecated
    public interface OooO00o {
        @Deprecated
        void onAccessibilityStateChanged(boolean z);
    }

    /* JADX INFO: renamed from: com.ninja.engine.OoooOoO$OooO0O0 */
    @Deprecated
    public static abstract class OooO0O0 implements OooO00o {
    }

    /* JADX INFO: renamed from: com.ninja.engine.OoooOoO$OooO0OO */
    public static class OooO0OO implements AccessibilityManager.AccessibilityStateChangeListener {
        public OooO00o OooOOoo;

        public OooO0OO(@InterfaceC1485da OooO00o oooO00o) {
            this.OooOOoo = oooO00o;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OooO0OO) {
                return this.OooOOoo.equals(((OooO0OO) obj).OooOOoo);
            }
            return false;
        }

        public int hashCode() {
            return this.OooOOoo.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z) {
            this.OooOOoo.onAccessibilityStateChanged(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OoooOoO$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(34)
    public static class C0921OooO0Oo {
        public static boolean OooO00o(AccessibilityManager accessibilityManager) {
            return accessibilityManager.isRequestFromAccessibilityTool();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OoooOoO$OooO0o */
    public static final class OooO0o implements AccessibilityManager.TouchExplorationStateChangeListener {
        public final InterfaceC0922OooO0o0 OooO00o;

        public OooO0o(@InterfaceC1485da InterfaceC0922OooO0o0 interfaceC0922OooO0o0) {
            this.OooO00o = interfaceC0922OooO0o0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OooO0o) {
                return this.OooO00o.equals(((OooO0o) obj).OooO00o);
            }
            return false;
        }

        public int hashCode() {
            return this.OooO00o.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z) {
            this.OooO00o.onTouchExplorationStateChanged(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OoooOoO$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC0922OooO0o0 {
        void onTouchExplorationStateChanged(boolean z);
    }

    @Deprecated
    public static boolean OooO00o(AccessibilityManager accessibilityManager, OooO00o oooO00o) {
        if (oooO00o == null) {
            return false;
        }
        return accessibilityManager.addAccessibilityStateChangeListener(new OooO0OO(oooO00o));
    }

    @InterfaceC0698Jl(expression = "manager.addTouchExplorationStateChangeListener(listener)")
    @Deprecated
    public static boolean OooO0O0(@InterfaceC1485da AccessibilityManager accessibilityManager, @InterfaceC1485da InterfaceC0922OooO0o0 interfaceC0922OooO0o0) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new OooO0o(interfaceC0922OooO0o0));
    }

    @InterfaceC0698Jl(expression = "manager.getEnabledAccessibilityServiceList(feedbackTypeFlags)")
    @Deprecated
    public static List<AccessibilityServiceInfo> OooO0OO(AccessibilityManager accessibilityManager, int i) {
        return accessibilityManager.getEnabledAccessibilityServiceList(i);
    }

    @InterfaceC0698Jl(expression = "manager.getInstalledAccessibilityServiceList()")
    @Deprecated
    public static List<AccessibilityServiceInfo> OooO0Oo(AccessibilityManager accessibilityManager) {
        return accessibilityManager.getInstalledAccessibilityServiceList();
    }

    @InterfaceC0698Jl(expression = "manager.isTouchExplorationEnabled()")
    @Deprecated
    public static boolean OooO0o(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isTouchExplorationEnabled();
    }

    public static boolean OooO0o0(@InterfaceC1485da AccessibilityManager accessibilityManager) {
        if (Build.VERSION.SDK_INT >= 34) {
            return C0921OooO0Oo.OooO00o(accessibilityManager);
        }
        return true;
    }

    @Deprecated
    public static boolean OooO0oO(AccessibilityManager accessibilityManager, OooO00o oooO00o) {
        if (oooO00o == null) {
            return false;
        }
        return accessibilityManager.removeAccessibilityStateChangeListener(new OooO0OO(oooO00o));
    }

    @InterfaceC0698Jl(expression = "manager.removeTouchExplorationStateChangeListener(listener)")
    @Deprecated
    public static boolean OooO0oo(@InterfaceC1485da AccessibilityManager accessibilityManager, @InterfaceC1485da InterfaceC0922OooO0o0 interfaceC0922OooO0o0) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new OooO0o(interfaceC0922OooO0o0));
    }
}
