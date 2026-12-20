package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.ninja.engine.pG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4951pG {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;

    /* JADX INFO: renamed from: com.ninja.engine.pG$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static int OooO00o(ViewGroup viewGroup) {
            return viewGroup.getNestedScrollAxes();
        }

        public static boolean OooO0O0(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }

        public static void OooO0OO(ViewGroup viewGroup, boolean z) {
            viewGroup.setTransitionGroup(z);
        }
    }

    @InterfaceC0698Jl(expression = "group.getLayoutMode()")
    @Deprecated
    public static int OooO00o(@InterfaceC1485da ViewGroup viewGroup) {
        return viewGroup.getLayoutMode();
    }

    public static int OooO0O0(@InterfaceC1485da ViewGroup viewGroup) {
        return OooO00o.OooO00o(viewGroup);
    }

    public static boolean OooO0OO(@InterfaceC1485da ViewGroup viewGroup) {
        return OooO00o.OooO0O0(viewGroup);
    }

    @InterfaceC0698Jl(expression = "group.onRequestSendAccessibilityEvent(child, event)")
    @Deprecated
    public static boolean OooO0Oo(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return viewGroup.onRequestSendAccessibilityEvent(view, accessibilityEvent);
    }

    @InterfaceC0698Jl(expression = "group.setMotionEventSplittingEnabled(split)")
    @Deprecated
    public static void OooO0o(ViewGroup viewGroup, boolean z) {
        viewGroup.setMotionEventSplittingEnabled(z);
    }

    @InterfaceC0698Jl(expression = "group.setLayoutMode(mode)")
    @Deprecated
    public static void OooO0o0(@InterfaceC1485da ViewGroup viewGroup, int i) {
        viewGroup.setLayoutMode(i);
    }

    public static void OooO0oO(@InterfaceC1485da ViewGroup viewGroup, boolean z) {
        OooO00o.OooO0OO(viewGroup, z);
    }
}
