package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC3868oOoOo0
public class C2671o0O0oOoO {
    public static final boolean OooO00o = false;
    public static final String OooO0O0 = "BadgeUtils";

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oOoO$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ Toolbar OooOOoo;
        public final /* synthetic */ C2676o0O0oo00 OooOo0;
        public final /* synthetic */ int OooOo00;
        public final /* synthetic */ FrameLayout OooOo0O;

        public OooO00o(Toolbar toolbar, int i, C2676o0O0oo00 c2676o0O0oo00, FrameLayout frameLayout) {
            this.OooOOoo = toolbar;
            this.OooOo00 = i;
            this.OooOo0 = c2676o0O0oo00;
            this.OooOo0O = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuItemView actionMenuItemViewOooO00o = C3139oA.OooO00o(this.OooOOoo, this.OooOo00);
            if (actionMenuItemViewOooO00o != null) {
                C2671o0O0oOoO.OooOOO(this.OooOo0, this.OooOOoo.getResources());
                C2671o0O0oOoO.OooO0Oo(this.OooOo0, actionMenuItemViewOooO00o, this.OooOo0O);
                C2671o0O0oOoO.OooO0O0(this.OooOo0, actionMenuItemViewOooO00o);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oOoO$OooO0O0 */
    public class OooO0O0 extends C0918OoooOOo {
        public final /* synthetic */ C2676o0O0oo00 OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(View.AccessibilityDelegate accessibilityDelegate, C2676o0O0oo00 c2676o0O0oo00) {
            super(accessibilityDelegate);
            this.OooO0Oo = c2676o0O0oo00;
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o000O000(this.OooO0Oo.OooOOo());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oOoO$OooO0OO */
    public class OooO0OO extends C0918OoooOOo {
        public final /* synthetic */ C2676o0O0oo00 OooO0Oo;

        public OooO0OO(C2676o0O0oo00 c2676o0O0oo00) {
            this.OooO0Oo = c2676o0O0oo00;
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o000O000(this.OooO0Oo.OooOOo());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oOoO$OooO0Oo, reason: case insensitive filesystem */
    public class C2672OooO0Oo extends C0918OoooOOo {
        public C2672OooO0Oo(View.AccessibilityDelegate accessibilityDelegate) {
            super(accessibilityDelegate);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o000O000(null);
        }
    }

    public static void OooO(@InterfaceC1485da View view) {
        C1864jG.o000OOO(view, (Build.VERSION.SDK_INT < 29 || !C1864jG.o00000OO(view)) ? null : new C2672OooO0Oo(view.getAccessibilityDelegate()));
    }

    public static void OooO0O0(@InterfaceC1485da C2676o0O0oo00 c2676o0O0oo00, @InterfaceC1485da View view) {
        C1864jG.o000OOO(view, (Build.VERSION.SDK_INT < 29 || !C1864jG.o00000OO(view)) ? new OooO0OO(c2676o0O0oo00) : new OooO0O0(view.getAccessibilityDelegate(), c2676o0O0oo00));
    }

    public static void OooO0OO(@InterfaceC1485da C2676o0O0oo00 c2676o0O0oo00, @InterfaceC1485da View view) {
        OooO0Oo(c2676o0O0oo00, view, null);
    }

    public static void OooO0Oo(@InterfaceC1485da C2676o0O0oo00 c2676o0O0oo00, @InterfaceC1485da View view, @InterfaceC0711Ka FrameLayout frameLayout) {
        OooOOO0(c2676o0O0oo00, view, frameLayout);
        if (c2676o0O0oo00.OooOOoo() != null) {
            c2676o0O0oo00.OooOOoo().setForeground(c2676o0O0oo00);
        } else {
            if (OooO00o) {
                throw new IllegalArgumentException("Trying to reference null customBadgeParent");
            }
            view.getOverlay().add(c2676o0O0oo00);
        }
    }

    public static void OooO0o(@InterfaceC1485da C2676o0O0oo00 c2676o0O0oo00, @InterfaceC1485da Toolbar toolbar, @InterfaceC4558ooOOOoO int i, @InterfaceC0711Ka FrameLayout frameLayout) {
        toolbar.post(new OooO00o(toolbar, i, c2676o0O0oo00, frameLayout));
    }

    public static void OooO0o0(@InterfaceC1485da C2676o0O0oo00 c2676o0O0oo00, @InterfaceC1485da Toolbar toolbar, @InterfaceC4558ooOOOoO int i) {
        OooO0o(c2676o0O0oo00, toolbar, i, null);
    }

    @InterfaceC1485da
    public static SparseArray<C2676o0O0oo00> OooO0oO(Context context, @InterfaceC1485da C5420wd c5420wd) {
        SparseArray<C2676o0O0oo00> sparseArray = new SparseArray<>(c5420wd.size());
        for (int i = 0; i < c5420wd.size(); i++) {
            int iKeyAt = c5420wd.keyAt(i);
            C4348oo0oOOo.OooO00o oooO00o = (C4348oo0oOOo.OooO00o) c5420wd.valueAt(i);
            sparseArray.put(iKeyAt, oooO00o != null ? C2676o0O0oo00.OooO0oo(context, oooO00o) : null);
        }
        return sparseArray;
    }

    @InterfaceC1485da
    public static C5420wd OooO0oo(@InterfaceC1485da SparseArray<C2676o0O0oo00> sparseArray) {
        C5420wd c5420wd = new C5420wd();
        for (int i = 0; i < sparseArray.size(); i++) {
            int iKeyAt = sparseArray.keyAt(i);
            C2676o0O0oo00 c2676o0O0oo00ValueAt = sparseArray.valueAt(i);
            c5420wd.put(iKeyAt, c2676o0O0oo00ValueAt != null ? c2676o0O0oo00ValueAt.Oooo00O() : null);
        }
        return c5420wd;
    }

    public static void OooOO0(@InterfaceC0711Ka C2676o0O0oo00 c2676o0O0oo00, @InterfaceC1485da View view) {
        if (c2676o0O0oo00 == null) {
            return;
        }
        if (OooO00o || c2676o0O0oo00.OooOOoo() != null) {
            c2676o0O0oo00.OooOOoo().setForeground(null);
        } else {
            view.getOverlay().remove(c2676o0O0oo00);
        }
    }

    public static void OooOO0O(@InterfaceC0711Ka C2676o0O0oo00 c2676o0O0oo00, @InterfaceC1485da Toolbar toolbar, @InterfaceC4558ooOOOoO int i) {
        if (c2676o0O0oo00 == null) {
            return;
        }
        ActionMenuItemView actionMenuItemViewOooO00o = C3139oA.OooO00o(toolbar, i);
        if (actionMenuItemViewOooO00o != null) {
            OooOO0o(c2676o0O0oo00);
            OooOO0(c2676o0O0oo00, actionMenuItemViewOooO00o);
            OooO(actionMenuItemViewOooO00o);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Trying to remove badge from a null menuItemView: ");
            sb.append(i);
        }
    }

    @PH
    public static void OooOO0o(C2676o0O0oo00 c2676o0O0oo00) {
        c2676o0O0oo00.Oooooo(0);
        c2676o0O0oo00.OoooooO(0);
    }

    @PH
    public static void OooOOO(C2676o0O0oo00 c2676o0O0oo00, Resources resources) {
        c2676o0O0oo00.Oooooo(resources.getDimensionPixelOffset(C1293ak.OooO0o.o0Oo0o0O));
        c2676o0O0oo00.OoooooO(resources.getDimensionPixelOffset(C1293ak.OooO0o.o0Oo0o0o));
    }

    public static void OooOOO0(@InterfaceC1485da C2676o0O0oo00 c2676o0O0oo00, @InterfaceC1485da View view, @InterfaceC0711Ka FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        c2676o0O0oo00.setBounds(rect);
        c2676o0O0oo00.o0000(view, frameLayout);
    }

    public static void OooOOOO(@InterfaceC1485da Rect rect, float f, float f2, float f3, float f4) {
        rect.set((int) (f - f3), (int) (f2 - f4), (int) (f + f3), (int) (f2 + f4));
    }
}
