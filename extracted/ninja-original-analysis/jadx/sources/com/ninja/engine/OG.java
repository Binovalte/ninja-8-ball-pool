package com.ninja.engine;

import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public final class OG {
    public static final String OooO00o = "ViewParentCompat";
    public static int[] OooO0O0;

    @InterfaceC1300am(21)
    public static class OooO00o {
        public static boolean OooO00o(ViewParent viewParent, View view, float f, float f2, boolean z) {
            return viewParent.onNestedFling(view, f, f2, z);
        }

        public static boolean OooO0O0(ViewParent viewParent, View view, float f, float f2) {
            return viewParent.onNestedPreFling(view, f, f2);
        }

        public static void OooO0OO(ViewParent viewParent, View view, int i, int i2, int[] iArr) {
            viewParent.onNestedPreScroll(view, i, i2, iArr);
        }

        public static void OooO0Oo(ViewParent viewParent, View view, int i, int i2, int i3, int i4) {
            viewParent.onNestedScroll(view, i, i2, i3, i4);
        }

        public static boolean OooO0o(ViewParent viewParent, View view, View view2, int i) {
            return viewParent.onStartNestedScroll(view, view2, i);
        }

        public static void OooO0o0(ViewParent viewParent, View view, View view2, int i) {
            viewParent.onNestedScrollAccepted(view, view2, i);
        }

        public static void OooO0oO(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    public static void OooO(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5, @InterfaceC1485da int[] iArr) {
        if (viewParent instanceof InterfaceC5519y9) {
            ((InterfaceC5519y9) viewParent).OooO(view, i, i2, i3, i4, i5, iArr);
            return;
        }
        iArr[0] = iArr[0] + i3;
        iArr[1] = iArr[1] + i4;
        if (viewParent instanceof InterfaceC5453x9) {
            ((InterfaceC5453x9) viewParent).OooOOo(view, i, i2, i3, i4, i5);
            return;
        }
        if (i5 == 0) {
            try {
                OooO00o.OooO0Oo(viewParent, view, i, i2, i3, i4);
            } catch (AbstractMethodError unused) {
                StringBuilder sb = new StringBuilder();
                sb.append("ViewParent ");
                sb.append(viewParent);
                sb.append(" does not implement interface method onNestedScroll");
            }
        }
    }

    public static int[] OooO00o() {
        int[] iArr = OooO0O0;
        if (iArr == null) {
            OooO0O0 = new int[2];
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        return OooO0O0;
    }

    @InterfaceC0698Jl(expression = "parent.notifySubtreeAccessibilityStateChanged(child, source, changeType)")
    @Deprecated
    public static void OooO0O0(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i) {
        viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i);
    }

    public static boolean OooO0OO(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, float f, float f2, boolean z) {
        try {
            return OooO00o.OooO00o(viewParent, view, f, f2, z);
        } catch (AbstractMethodError unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("ViewParent ");
            sb.append(viewParent);
            sb.append(" does not implement interface method onNestedFling");
            return false;
        }
    }

    public static boolean OooO0Oo(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, float f, float f2) {
        try {
            return OooO00o.OooO0O0(viewParent, view, f, f2);
        } catch (AbstractMethodError unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("ViewParent ");
            sb.append(viewParent);
            sb.append(" does not implement interface method onNestedPreFling");
            return false;
        }
    }

    public static void OooO0o(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr, int i3) {
        if (viewParent instanceof InterfaceC5453x9) {
            ((InterfaceC5453x9) viewParent).OooOo0O(view, i, i2, iArr, i3);
            return;
        }
        if (i3 == 0) {
            try {
                OooO00o.OooO0OO(viewParent, view, i, i2, iArr);
            } catch (AbstractMethodError unused) {
                StringBuilder sb = new StringBuilder();
                sb.append("ViewParent ");
                sb.append(viewParent);
                sb.append(" does not implement interface method onNestedPreScroll");
            }
        }
    }

    public static void OooO0o0(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr) {
        OooO0o(viewParent, view, i, i2, iArr, 0);
    }

    public static void OooO0oO(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        OooO(viewParent, view, i, i2, i3, i4, 0, OooO00o());
    }

    public static void OooO0oo(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5) {
        OooO(viewParent, view, i, i2, i3, i4, i5, OooO00o());
    }

    public static void OooOO0(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i) {
        OooOO0O(viewParent, view, view2, i, 0);
    }

    public static void OooOO0O(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        if (viewParent instanceof InterfaceC5453x9) {
            ((InterfaceC5453x9) viewParent).OooOo00(view, view2, i, i2);
            return;
        }
        if (i2 == 0) {
            try {
                OooO00o.OooO0o0(viewParent, view, view2, i);
            } catch (AbstractMethodError unused) {
                StringBuilder sb = new StringBuilder();
                sb.append("ViewParent ");
                sb.append(viewParent);
                sb.append(" does not implement interface method onNestedScrollAccepted");
            }
        }
    }

    public static boolean OooOO0o(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i) {
        return OooOOO0(viewParent, view, view2, i, 0);
    }

    public static void OooOOO(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view) {
        OooOOOO(viewParent, view, 0);
    }

    public static boolean OooOOO0(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        if (viewParent instanceof InterfaceC5453x9) {
            return ((InterfaceC5453x9) viewParent).OooOOoo(view, view2, i, i2);
        }
        if (i2 != 0) {
            return false;
        }
        try {
            return OooO00o.OooO0o(viewParent, view, view2, i);
        } catch (AbstractMethodError unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("ViewParent ");
            sb.append(viewParent);
            sb.append(" does not implement interface method onStartNestedScroll");
            return false;
        }
    }

    public static void OooOOOO(@InterfaceC1485da ViewParent viewParent, @InterfaceC1485da View view, int i) {
        if (viewParent instanceof InterfaceC5453x9) {
            ((InterfaceC5453x9) viewParent).OooOo0(view, i);
            return;
        }
        if (i == 0) {
            try {
                OooO00o.OooO0oO(viewParent, view);
            } catch (AbstractMethodError unused) {
                StringBuilder sb = new StringBuilder();
                sb.append("ViewParent ");
                sb.append(viewParent);
                sb.append(" does not implement interface method onStopNestedScroll");
            }
        }
    }

    @InterfaceC0698Jl(expression = "parent.requestSendAccessibilityEvent(child, event)")
    @Deprecated
    public static boolean OooOOOo(ViewParent viewParent, View view, AccessibilityEvent accessibilityEvent) {
        return viewParent.requestSendAccessibilityEvent(view, accessibilityEvent);
    }
}
