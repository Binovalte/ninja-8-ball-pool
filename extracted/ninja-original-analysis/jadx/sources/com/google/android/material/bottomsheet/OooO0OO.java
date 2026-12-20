package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2477o00o0;
import com.ninja.engine.C5144s5;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2257o0000o;

/* JADX INFO: loaded from: classes.dex */
public class OooO0OO extends C2477o00o0 implements AccessibilityManager.AccessibilityStateChangeListener {
    public static final int OooOooo = C1293ak.OooOOO.oO00000;
    public boolean OooOo;

    @InterfaceC0711Ka
    public final AccessibilityManager OooOo0O;

    @InterfaceC0711Ka
    public BottomSheetBehavior<?> OooOo0o;
    public boolean OooOoO;
    public boolean OooOoO0;
    public final String OooOoOO;
    public final String OooOoo;
    public final String OooOoo0;
    public final BottomSheetBehavior.AbstractC0371OooO0oO OooOooO;

    public class OooO00o extends BottomSheetBehavior.AbstractC0371OooO0oO {
        public OooO00o() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO0O0(@InterfaceC1485da View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO0OO(@InterfaceC1485da View view, int i) {
            OooO0OO.this.OooOO0O(i);
        }
    }

    public class OooO0O0 extends C0918OoooOOo {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oo(View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            super.OooO0oo(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                OooO0OO.this.OooO0oO();
            }
        }
    }

    public OooO0OO(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC0711Ka
    public static View OooO(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    private void setBottomSheetBehavior(@InterfaceC0711Ka BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior<?> bottomSheetBehavior2 = this.OooOo0o;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.o0000OO(this.OooOooO);
            this.OooOo0o.o0000OoO(null);
        }
        this.OooOo0o = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.o0000OoO(this);
            OooOO0O(this.OooOo0o.getState());
            this.OooOo0o.Oooooo(this.OooOooO);
        }
        OooOO0o();
    }

    public final void OooO0o(String str) {
        if (this.OooOo0O == null) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        this.OooOo0O.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public final boolean OooO0oO() {
        boolean z = false;
        if (!this.OooOoO0) {
            return false;
        }
        OooO0o(this.OooOoo);
        if (!this.OooOo0o.o0000oo() && !this.OooOo0o.o000O0oO()) {
            z = true;
        }
        int state = this.OooOo0o.getState();
        int i = 6;
        if (state == 4) {
            if (!z) {
                i = 3;
            }
        } else if (state != 3) {
            i = this.OooOoO ? 3 : 4;
        } else if (!z) {
            i = 4;
        }
        this.OooOo0o.OooO00o(i);
        return true;
    }

    @InterfaceC0711Ka
    public final BottomSheetBehavior<?> OooO0oo() {
        View viewOooO = this;
        while (true) {
            viewOooO = OooO(viewOooO);
            if (viewOooO == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = viewOooO.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0223OooO0oO) {
                CoordinatorLayout.OooO0OO oooO0OOOooO0o = ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0o();
                if (oooO0OOOooO0o instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) oooO0OOOooO0o;
                }
            }
        }
    }

    public final /* synthetic */ boolean OooOO0(View view, InterfaceC2257o0000o.OooO00o oooO00o) {
        return OooO0oO();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0012  */
    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public final void OooOO0O(int i) {
        String str;
        boolean z;
        if (i != 4) {
            z = i != 3;
            C2247o0000OOO.OooO00o oooO00o = C2247o0000OOO.OooO00o.OooOO0;
            if (this.OooOoO) {
                str = this.OooOoOO;
            } else {
                str = this.OooOoo0;
            }
            C1864jG.o000O0o0(this, oooO00o, str, new InterfaceC2257o0000o() { // from class: com.ninja.engine.o0ooOOOO
                @Override // com.ninja.engine.InterfaceC2257o0000o
                public final boolean OooO00o(View view, InterfaceC2257o0000o.OooO00o oooO00o2) {
                    return this.OooO00o.OooOO0(view, oooO00o2);
                }
            });
        }
        this.OooOoO = z;
        C2247o0000OOO.OooO00o oooO00o2 = C2247o0000OOO.OooO00o.OooOO0;
        if (this.OooOoO) {
            str = this.OooOoOO;
        } else {
            str = this.OooOoo0;
        }
        C1864jG.o000O0o0(this, oooO00o2, str, new InterfaceC2257o0000o() { // from class: com.ninja.engine.o0ooOOOO
            @Override // com.ninja.engine.InterfaceC2257o0000o
            public final boolean OooO00o(View view, InterfaceC2257o0000o.OooO00o oooO00o3) {
                return this.OooO00o.OooOO0(view, oooO00o3);
            }
        });
    }

    public final void OooOO0o() {
        this.OooOoO0 = this.OooOo && this.OooOo0o != null;
        C1864jG.o000o0O(this, this.OooOo0o == null ? 2 : 1);
        setClickable(this.OooOoO0);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z) {
        this.OooOo = z;
        OooOO0o();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(OooO0oo());
        AccessibilityManager accessibilityManager = this.OooOo0O;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.OooOo0O.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.OooOo0O;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    public OooO0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0000ooO);
    }

    public OooO0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(C5144s5.OooO0OO(context, attributeSet, i, OooOooo), attributeSet, i);
        this.OooOoOO = getResources().getString(C1293ak.OooOOO0.OooOooo);
        this.OooOoo0 = getResources().getString(C1293ak.OooOOO0.OooOooO);
        this.OooOoo = getResources().getString(C1293ak.OooOOO0.Oooo00O);
        this.OooOooO = new OooO00o();
        this.OooOo0O = (AccessibilityManager) getContext().getSystemService("accessibility");
        OooOO0o();
        C1864jG.o000OOO(this, new OooO0O0());
    }
}
