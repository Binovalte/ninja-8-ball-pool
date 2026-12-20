package com.ninja.engine;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;

/* JADX INFO: renamed from: com.ninja.engine.o0000oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2266o0000oO0 {
    public static final int OooO0O0 = -1;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 2;
    public static final int OooO0o = 4;
    public static final int OooO0o0 = 3;
    public static final int OooO0oO = 5;
    public static final int OooO0oo = 6;
    public final Object OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o0000oO0$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static boolean OooO(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isAccessibilityFocused();
        }

        public static void OooO00o(AccessibilityWindowInfo accessibilityWindowInfo, Rect rect) {
            accessibilityWindowInfo.getBoundsInScreen(rect);
        }

        public static AccessibilityWindowInfo OooO0O0(AccessibilityWindowInfo accessibilityWindowInfo, int i) {
            return accessibilityWindowInfo.getChild(i);
        }

        public static int OooO0OO(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getChildCount();
        }

        public static int OooO0Oo(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getId();
        }

        public static AccessibilityWindowInfo OooO0o(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getParent();
        }

        public static int OooO0o0(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLayer();
        }

        public static AccessibilityNodeInfo OooO0oO(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getRoot();
        }

        public static int OooO0oo(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getType();
        }

        public static boolean OooOO0(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isActive();
        }

        public static boolean OooOO0O(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isFocused();
        }

        public static AccessibilityWindowInfo OooOO0o() {
            return AccessibilityWindowInfo.obtain();
        }

        public static AccessibilityWindowInfo OooOOO0(AccessibilityWindowInfo accessibilityWindowInfo) {
            return AccessibilityWindowInfo.obtain(accessibilityWindowInfo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000oO0$OooO0O0 */
    @InterfaceC1300am(24)
    public static class OooO0O0 {
        public static AccessibilityNodeInfo OooO00o(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getAnchor();
        }

        public static CharSequence OooO0O0(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTitle();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000oO0$OooO0OO */
    @InterfaceC1300am(26)
    public static class OooO0OO {
        public static boolean OooO00o(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isInPictureInPictureMode();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000oO0$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(30)
    public static class C2267OooO0Oo {
        public static AccessibilityWindowInfo OooO00o() {
            return new AccessibilityWindowInfo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000oO0$OooO0o */
    @InterfaceC1300am(34)
    public static class OooO0o {
        public static LocaleList OooO00o(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLocales();
        }

        public static long OooO0O0(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTransitionTimeMillis();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000oO0$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(33)
    public static class C2268OooO0o0 {
        public static int OooO00o(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getDisplayId();
        }

        public static void OooO0O0(AccessibilityWindowInfo accessibilityWindowInfo, Region region) {
            accessibilityWindowInfo.getRegionInScreen(region);
        }

        public static C2247o0000OOO OooO0OO(Object obj, int i) {
            return C2247o0000OOO.o000oooo(((AccessibilityWindowInfo) obj).getRoot(i));
        }
    }

    public C2266o0000oO0() {
        this.OooO00o = Build.VERSION.SDK_INT >= 30 ? C2267OooO0Oo.OooO00o() : null;
    }

    @InterfaceC0711Ka
    public static C2266o0000oO0 OooOo0(@InterfaceC0711Ka C2266o0000oO0 c2266o0000oO0) {
        if (c2266o0000oO0 == null) {
            return null;
        }
        return OooOoO0(OooO00o.OooOOO0((AccessibilityWindowInfo) c2266o0000oO0.OooO00o));
    }

    @InterfaceC0711Ka
    public static C2266o0000oO0 OooOo00() {
        return OooOoO0(OooO00o.OooOO0o());
    }

    public static String OooOo0o(int i) {
        if (i == 1) {
            return "TYPE_APPLICATION";
        }
        if (i == 2) {
            return "TYPE_INPUT_METHOD";
        }
        if (i != 3) {
            return i != 4 ? "<UNKNOWN>" : "TYPE_ACCESSIBILITY_OVERLAY";
        }
        return "TYPE_SYSTEM";
    }

    public static C2266o0000oO0 OooOoO0(Object obj) {
        if (obj != null) {
            return new C2266o0000oO0(obj);
        }
        return null;
    }

    @InterfaceC0711Ka
    public C2266o0000oO0 OooO() {
        return OooOoO0(OooO00o.OooO0o((AccessibilityWindowInfo) this.OooO00o));
    }

    @InterfaceC0711Ka
    public C2247o0000OOO OooO00o() {
        if (Build.VERSION.SDK_INT >= 24) {
            return C2247o0000OOO.o000oooo(OooO0O0.OooO00o((AccessibilityWindowInfo) this.OooO00o));
        }
        return null;
    }

    public void OooO0O0(@InterfaceC1485da Rect rect) {
        OooO00o.OooO00o((AccessibilityWindowInfo) this.OooO00o, rect);
    }

    @InterfaceC0711Ka
    public C2266o0000oO0 OooO0OO(int i) {
        return OooOoO0(OooO00o.OooO0O0((AccessibilityWindowInfo) this.OooO00o, i));
    }

    public int OooO0Oo() {
        return OooO00o.OooO0OO((AccessibilityWindowInfo) this.OooO00o);
    }

    public int OooO0o() {
        return OooO00o.OooO0Oo((AccessibilityWindowInfo) this.OooO00o);
    }

    public int OooO0o0() {
        if (Build.VERSION.SDK_INT >= 33) {
            return C2268OooO0o0.OooO00o((AccessibilityWindowInfo) this.OooO00o);
        }
        return 0;
    }

    public int OooO0oO() {
        return OooO00o.OooO0o0((AccessibilityWindowInfo) this.OooO00o);
    }

    @InterfaceC1485da
    public oO0000OO OooO0oo() {
        return Build.VERSION.SDK_INT >= 34 ? oO0000OO.OooOOOO(OooO0o.OooO00o((AccessibilityWindowInfo) this.OooO00o)) : oO0000OO.OooO0oO();
    }

    public void OooOO0(@InterfaceC1485da Region region) {
        if (Build.VERSION.SDK_INT >= 33) {
            C2268OooO0o0.OooO0O0((AccessibilityWindowInfo) this.OooO00o, region);
            return;
        }
        Rect rect = new Rect();
        OooO00o.OooO00o((AccessibilityWindowInfo) this.OooO00o, rect);
        region.set(rect);
    }

    @InterfaceC0711Ka
    public C2247o0000OOO OooOO0O() {
        return C2247o0000OOO.o000oooo(OooO00o.OooO0oO((AccessibilityWindowInfo) this.OooO00o));
    }

    @InterfaceC0711Ka
    public C2247o0000OOO OooOO0o(int i) {
        return Build.VERSION.SDK_INT >= 33 ? C2268OooO0o0.OooO0OO(this.OooO00o, i) : OooOO0O();
    }

    public long OooOOO() {
        if (Build.VERSION.SDK_INT >= 34) {
            return OooO0o.OooO0O0((AccessibilityWindowInfo) this.OooO00o);
        }
        return 0L;
    }

    @InterfaceC0711Ka
    public CharSequence OooOOO0() {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO0O0.OooO0O0((AccessibilityWindowInfo) this.OooO00o);
        }
        return null;
    }

    public int OooOOOO() {
        return OooO00o.OooO0oo((AccessibilityWindowInfo) this.OooO00o);
    }

    public boolean OooOOOo() {
        return OooO00o.OooO((AccessibilityWindowInfo) this.OooO00o);
    }

    public boolean OooOOo() {
        return OooO00o.OooOO0O((AccessibilityWindowInfo) this.OooO00o);
    }

    public boolean OooOOo0() {
        return OooO00o.OooOO0((AccessibilityWindowInfo) this.OooO00o);
    }

    public boolean OooOOoo() {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0OO.OooO00o((AccessibilityWindowInfo) this.OooO00o);
        }
        return false;
    }

    @InterfaceC0711Ka
    public AccessibilityWindowInfo OooOo() {
        return (AccessibilityWindowInfo) this.OooO00o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2266o0000oO0)) {
            return false;
        }
        Object obj2 = this.OooO00o;
        Object obj3 = ((C2266o0000oO0) obj).OooO00o;
        if (obj2 == null) {
            return obj3 == null;
        }
        return obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.OooO00o;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @InterfaceC1485da
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Rect rect = new Rect();
        OooO0O0(rect);
        sb.append("AccessibilityWindowInfo[");
        sb.append("id=");
        sb.append(OooO0o());
        sb.append(", type=");
        sb.append(OooOo0o(OooOOOO()));
        sb.append(", layer=");
        sb.append(OooO0oO());
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(OooOOo());
        sb.append(", active=");
        sb.append(OooOOo0());
        sb.append(", hasParent=");
        sb.append(OooO() != null);
        sb.append(", hasChildren=");
        sb.append(OooO0Oo() > 0);
        sb.append(", transitionTime=");
        sb.append(OooOOO());
        sb.append(", locales=");
        sb.append(OooO0oo());
        sb.append(']');
        return sb.toString();
    }

    public C2266o0000oO0(Object obj) {
        this.OooO00o = obj;
    }

    @Deprecated
    public void OooOo0O() {
    }
}
