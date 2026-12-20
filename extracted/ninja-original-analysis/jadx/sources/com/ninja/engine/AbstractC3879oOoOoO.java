package com.ninja.engine;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOoOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3879oOoOoO extends C0918OoooOOo {
    public static final int OooOOO = Integer.MIN_VALUE;
    public static final int OooOOOO = -1;
    public static final String OooOOOo = "android.view.View";
    public final View OooO;
    public final AccessibilityManager OooO0oo;
    public OooO0OO OooOO0;
    public static final Rect OooOOo0 = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final C4142oo00OOoO.OooO00o<C2247o0000OOO> OooOOo = new OooO00o();
    public static final C4142oo00OOoO.OooO0O0<C2015ku<C2247o0000OOO>, C2247o0000OOO> OooOOoo = new OooO0O0();
    public final Rect OooO0Oo = new Rect();
    public final Rect OooO0o0 = new Rect();
    public final Rect OooO0o = new Rect();
    public final int[] OooO0oO = new int[2];
    public int OooOO0O = Integer.MIN_VALUE;
    public int OooOO0o = Integer.MIN_VALUE;
    public int OooOOO0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: com.ninja.engine.oOoOoO$OooO00o */
    public class OooO00o implements C4142oo00OOoO.OooO00o<C2247o0000OOO> {
        @Override // com.ninja.engine.C4142oo00OOoO.OooO00o
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void OooO00o(C2247o0000OOO c2247o0000OOO, Rect rect) {
            c2247o0000OOO.OooOOoo(rect);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOoO$OooO0O0 */
    public class OooO0O0 implements C4142oo00OOoO.OooO0O0<C2015ku<C2247o0000OOO>, C2247o0000OOO> {
        @Override // com.ninja.engine.C4142oo00OOoO.OooO0O0
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public C2247o0000OOO OooO00o(C2015ku<C2247o0000OOO> c2015ku, int i) {
            return c2015ku.Oooo00O(i);
        }

        @Override // com.ninja.engine.C4142oo00OOoO.OooO0O0
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public int OooO0O0(C2015ku<C2247o0000OOO> c2015ku) {
            return c2015ku.Oooo000();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOoO$OooO0OO */
    public class OooO0OO extends C2262o0000o0 {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.C2262o0000o0
        public C2247o0000OOO OooO0O0(int i) {
            return C2247o0000OOO.o0000O00(AbstractC3879oOoOoO.this.Oooo0o0(i));
        }

        @Override // com.ninja.engine.C2262o0000o0
        public C2247o0000OOO OooO0Oo(int i) {
            int i2 = i == 2 ? AbstractC3879oOoOoO.this.OooOO0O : AbstractC3879oOoOoO.this.OooOO0o;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return OooO0O0(i2);
        }

        @Override // com.ninja.engine.C2262o0000o0
        public boolean OooO0o(int i, int i2, Bundle bundle) {
            return AbstractC3879oOoOoO.this.OoooO(i, i2, bundle);
        }
    }

    public AbstractC3879oOoOoO(@InterfaceC1485da View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.OooO = view;
        this.OooO0oo = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (C1864jG.OoooOOo(view) == 0) {
            C1864jG.o000o0O(view, 1);
        }
    }

    public static Rect OooOooo(@InterfaceC1485da View view, int i, @InterfaceC1485da Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
        } else if (i == 33) {
            rect.set(0, height, width, height);
        } else if (i == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    public static int Oooo0O0(int i) {
        if (i == 19) {
            return 33;
        }
        if (i != 21) {
            return i != 22 ? 130 : 66;
        }
        return 17;
    }

    @Override // com.ninja.engine.C0918OoooOOo
    public C2262o0000o0 OooO0O0(View view) {
        if (this.OooOO0 == null) {
            this.OooOO0 = new OooO0OO();
        }
        return this.OooOO0;
    }

    @Override // com.ninja.engine.C0918OoooOOo
    public void OooO0o(View view, AccessibilityEvent accessibilityEvent) {
        super.OooO0o(view, accessibilityEvent);
        Oooo0oo(accessibilityEvent);
    }

    @Override // com.ninja.engine.C0918OoooOOo
    public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
        super.OooO0oO(view, c2247o0000OOO);
        OoooO00(c2247o0000OOO);
    }

    public final boolean OooOOO(int i) {
        if (this.OooOO0O != i) {
            return false;
        }
        this.OooOO0O = Integer.MIN_VALUE;
        this.OooO.invalidate();
        OoooOo0(i, 65536);
        return true;
    }

    public final boolean OooOOOO(int i) {
        if (this.OooOO0o != i) {
            return false;
        }
        this.OooOO0o = Integer.MIN_VALUE;
        OoooO0O(i, false);
        OoooOo0(i, 8);
        return true;
    }

    public final boolean OooOOOo() {
        int i = this.OooOO0o;
        return i != Integer.MIN_VALUE && Oooo0oO(i, 16, null);
    }

    public final AccessibilityEvent OooOOo(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        C2247o0000OOO c2247o0000OOOOooo0o0 = Oooo0o0(i);
        accessibilityEventObtain.getText().add(c2247o0000OOOOooo0o0.OoooOoo());
        accessibilityEventObtain.setContentDescription(c2247o0000OOOOooo0o0.OooOooO());
        accessibilityEventObtain.setScrollable(c2247o0000OOOOooo0o0.o00000O0());
        accessibilityEventObtain.setPassword(c2247o0000OOOOooo0o0.o000000o());
        accessibilityEventObtain.setEnabled(c2247o0000OOOOooo0o0.o0OOO0o());
        accessibilityEventObtain.setChecked(c2247o0000OOOOooo0o0.oo000o());
        Oooo(i, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(c2247o0000OOOOooo0o0.OooOoO0());
        C2263o0000o0O.OoooOo0(accessibilityEventObtain, this.OooO, i);
        accessibilityEventObtain.setPackageName(this.OooO.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent OooOOo0(int i, int i2) {
        return i != -1 ? OooOOo(i, i2) : OooOOoo(i2);
    }

    public final AccessibilityEvent OooOOoo(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.OooO.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    public final int OooOo() {
        return this.OooOO0O;
    }

    @InterfaceC1485da
    public final C2247o0000OOO OooOo0() {
        C2247o0000OOO c2247o0000OOOO00000oo = C2247o0000OOO.o00000oo(this.OooO);
        C1864jG.o0000ooO(this.OooO, c2247o0000OOOO00000oo);
        ArrayList arrayList = new ArrayList();
        OooOooO(arrayList);
        if (c2247o0000OOOO00000oo.OooOo() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c2247o0000OOOO00000oo.OooO0Oo(this.OooO, ((Integer) arrayList.get(i)).intValue());
        }
        return c2247o0000OOOO00000oo;
    }

    @InterfaceC1485da
    public final C2247o0000OOO OooOo00(int i) {
        C2247o0000OOO c2247o0000OOOO00000oO = C2247o0000OOO.o00000oO();
        c2247o0000OOOO00000oO.o000O00(true);
        c2247o0000OOOO00000oO.o000O0(true);
        c2247o0000OOOO00000oO.o0000oOO("android.view.View");
        Rect rect = OooOOo0;
        c2247o0000OOOO00000oO.o0000OoO(rect);
        c2247o0000OOOO00000oO.o0000o0(rect);
        c2247o0000OOOO00000oO.o000OoOo(this.OooO);
        OoooO0(i, c2247o0000OOOO00000oO);
        if (c2247o0000OOOO00000oO.OoooOoo() == null && c2247o0000OOOO00000oO.OooOooO() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c2247o0000OOOO00000oO.OooOOoo(this.OooO0o0);
        if (this.OooO0o0.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iOooOOOo = c2247o0000OOOO00000oO.OooOOOo();
        if ((iOooOOOo & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iOooOOOo & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        c2247o0000OOOO00000oO.o000Oo(this.OooO.getContext().getPackageName());
        c2247o0000OOOO00000oO.o000o0Oo(this.OooO, i);
        if (this.OooOO0O == i) {
            c2247o0000OOOO00000oO.o0000OOo(true);
            c2247o0000OOOO00000oO.OooO00o(128);
        } else {
            c2247o0000OOOO00000oO.o0000OOo(false);
            c2247o0000OOOO00000oO.OooO00o(64);
        }
        boolean z = this.OooOO0o == i;
        if (z) {
            c2247o0000OOOO00000oO.OooO00o(2);
        } else if (c2247o0000OOOO00000oO.o0Oo0oo()) {
            c2247o0000OOOO00000oO.OooO00o(1);
        }
        c2247o0000OOOO00000oO.o000O0Oo(z);
        this.OooO.getLocationOnScreen(this.OooO0oO);
        c2247o0000OOOO00000oO.OooOo00(this.OooO0Oo);
        if (this.OooO0Oo.equals(rect)) {
            c2247o0000OOOO00000oO.OooOOoo(this.OooO0Oo);
            if (c2247o0000OOOO00000oO.OooO0O0 != -1) {
                C2247o0000OOO c2247o0000OOOO00000oO2 = C2247o0000OOO.o00000oO();
                for (int i2 = c2247o0000OOOO00000oO.OooO0O0; i2 != -1; i2 = c2247o0000OOOO00000oO2.OooO0O0) {
                    c2247o0000OOOO00000oO2.o000Ooo0(this.OooO, -1);
                    c2247o0000OOOO00000oO2.o0000OoO(OooOOo0);
                    OoooO0(i2, c2247o0000OOOO00000oO2);
                    c2247o0000OOOO00000oO2.OooOOoo(this.OooO0o0);
                    Rect rect2 = this.OooO0Oo;
                    Rect rect3 = this.OooO0o0;
                    rect2.offset(rect3.left, rect3.top);
                }
                c2247o0000OOOO00000oO2.o0000O0();
            }
            this.OooO0Oo.offset(this.OooO0oO[0] - this.OooO.getScrollX(), this.OooO0oO[1] - this.OooO.getScrollY());
        }
        if (this.OooO.getLocalVisibleRect(this.OooO0o)) {
            this.OooO0o.offset(this.OooO0oO[0] - this.OooO.getScrollX(), this.OooO0oO[1] - this.OooO.getScrollY());
            if (this.OooO0Oo.intersect(this.OooO0o)) {
                c2247o0000OOOO00000oO.o0000o0(this.OooO0Oo);
                if (Oooo0(this.OooO0Oo)) {
                    c2247o0000OOOO00000oO.o000ooo0(true);
                }
            }
        }
        return c2247o0000OOOO00000oO;
    }

    public final boolean OooOo0O(@InterfaceC1485da MotionEvent motionEvent) {
        if (!this.OooO0oo.isEnabled() || !this.OooO0oo.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iOooOoo = OooOoo(motionEvent.getX(), motionEvent.getY());
            OoooOoO(iOooOoo);
            return iOooOoo != Integer.MIN_VALUE;
        }
        if (action != 10 || this.OooOOO0 == Integer.MIN_VALUE) {
            return false;
        }
        OoooOoO(Integer.MIN_VALUE);
        return true;
    }

    public final boolean OooOo0o(@InterfaceC1485da KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return Oooo0OO(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return Oooo0OO(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int iOooo0O0 = Oooo0O0(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z = false;
                    while (i < repeatCount && Oooo0OO(iOooo0O0, null)) {
                        i++;
                        z = true;
                    }
                    return z;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        OooOOOo();
        return true;
    }

    public final void OooOoO(int i, Rect rect) {
        Oooo0o0(i).OooOOoo(rect);
    }

    public final C2015ku<C2247o0000OOO> OooOoO0() {
        ArrayList arrayList = new ArrayList();
        OooOooO(arrayList);
        C2015ku<C2247o0000OOO> c2015ku = new C2015ku<>();
        for (int i = 0; i < arrayList.size(); i++) {
            c2015ku.OooOo0(arrayList.get(i).intValue(), OooOo00(arrayList.get(i).intValue()));
        }
        return c2015ku;
    }

    @Deprecated
    public int OooOoOO() {
        return OooOo();
    }

    public abstract int OooOoo(float f, float f2);

    public final int OooOoo0() {
        return this.OooOO0o;
    }

    public abstract void OooOooO(List<Integer> list);

    public final boolean Oooo0(Rect rect) {
        if (rect == null || rect.isEmpty() || this.OooO.getWindowVisibility() != 0) {
            return false;
        }
        View view = this.OooO;
        do {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return parent != null;
            }
            view = (View) parent;
            if (view.getAlpha() <= 0.0f) {
                break;
            }
        } while (view.getVisibility() == 0);
        return false;
    }

    public final void Oooo000() {
        Oooo00o(-1, 1);
    }

    public final void Oooo00O(int i) {
        Oooo00o(i, 0);
    }

    public final void Oooo00o(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.OooO0oo.isEnabled() || (parent = this.OooO.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventOooOOo0 = OooOOo0(i, 2048);
        C0919OoooOo0.OooOO0O(accessibilityEventOooOOo0, i2);
        parent.requestSendAccessibilityEvent(this.OooO, accessibilityEventOooOOo0);
    }

    public final boolean Oooo0OO(int i, @InterfaceC0711Ka Rect rect) {
        Object objOooO0Oo;
        C2015ku<C2247o0000OOO> c2015kuOooOoO0 = OooOoO0();
        int i2 = this.OooOO0o;
        C2247o0000OOO c2247o0000OOOOooOO0 = i2 == Integer.MIN_VALUE ? null : c2015kuOooOoO0.OooOO0(i2);
        if (i == 1 || i == 2) {
            objOooO0Oo = C4142oo00OOoO.OooO0Oo(c2015kuOooOoO0, OooOOoo, OooOOo, c2247o0000OOOOooOO0, i, C1864jG.Ooooo0o(this.OooO) == 1, false);
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i3 = this.OooOO0o;
            if (i3 != Integer.MIN_VALUE) {
                OooOoO(i3, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                OooOooo(this.OooO, i, rect2);
            }
            objOooO0Oo = C4142oo00OOoO.OooO0OO(c2015kuOooOoO0, OooOOoo, OooOOo, c2247o0000OOOOooOO0, rect2, i);
        }
        C2247o0000OOO c2247o0000OOO = (C2247o0000OOO) objOooO0Oo;
        return OoooOOo(c2247o0000OOO != null ? c2015kuOooOoO0.OooOo00(c2015kuOooOoO0.OooOOo0(c2247o0000OOO)) : Integer.MIN_VALUE);
    }

    public final void Oooo0o(boolean z, int i, @InterfaceC0711Ka Rect rect) {
        int i2 = this.OooOO0o;
        if (i2 != Integer.MIN_VALUE) {
            OooOOOO(i2);
        }
        if (z) {
            Oooo0OO(i, rect);
        }
    }

    @InterfaceC1485da
    public C2247o0000OOO Oooo0o0(int i) {
        return i == -1 ? OooOo0() : OooOo00(i);
    }

    public abstract boolean Oooo0oO(int i, int i2, @InterfaceC0711Ka Bundle bundle);

    public boolean OoooO(int i, int i2, Bundle bundle) {
        return i != -1 ? OoooOO0(i, i2, bundle) : o000oOoO(i2, bundle);
    }

    public abstract void OoooO0(int i, @InterfaceC1485da C2247o0000OOO c2247o0000OOO);

    public final boolean OoooOO0(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            return OoooOOo(i);
        }
        if (i2 == 2) {
            return OooOOOO(i);
        }
        if (i2 != 64) {
            return i2 != 128 ? Oooo0oO(i, i2, bundle) : OooOOO(i);
        }
        return OoooOOO(i);
    }

    public final boolean OoooOOO(int i) {
        int i2;
        if (!this.OooO0oo.isEnabled() || !this.OooO0oo.isTouchExplorationEnabled() || (i2 = this.OooOO0O) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            OooOOO(i2);
        }
        this.OooOO0O = i;
        this.OooO.invalidate();
        OoooOo0(i, 32768);
        return true;
    }

    public final boolean OoooOOo(int i) {
        int i2;
        if ((!this.OooO.isFocused() && !this.OooO.requestFocus()) || (i2 = this.OooOO0o) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            OooOOOO(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.OooOO0o = i;
        OoooO0O(i, true);
        OoooOo0(i, 8);
        return true;
    }

    public final boolean OoooOo0(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.OooO0oo.isEnabled() || (parent = this.OooO.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.OooO, OooOOo0(i, i2));
    }

    public final void OoooOoO(int i) {
        int i2 = this.OooOOO0;
        if (i2 == i) {
            return;
        }
        this.OooOOO0 = i;
        OoooOo0(i, 128);
        OoooOo0(i2, 256);
    }

    public final boolean o000oOoO(int i, Bundle bundle) {
        return C1864jG.o000OoO(this.OooO, i, bundle);
    }

    public void Oooo0oo(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
    }

    public void OoooO00(@InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
    }

    public void Oooo(int i, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
    }

    public void OoooO0O(int i, boolean z) {
    }
}
