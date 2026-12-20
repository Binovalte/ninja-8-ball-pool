package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.C0572Fg;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C5146s7;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2877o0o000O0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    @InterfaceC0711Ka
    public Map<View, Integer> OooOooO;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    @InterfaceC2877o0o000O0
    public boolean OoooO0(@InterfaceC1485da View view, @InterfaceC1485da View view2, boolean z, boolean z2) {
        o00ooo(view2, z);
        return super.OoooO0(view, view2, z, z2);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    @InterfaceC1485da
    public FabTransformationBehavior.C0438OooO0o0 o00Ooo(Context context, boolean z) {
        int i = z ? C1293ak.OooO0O0.Oooo00o : C1293ak.OooO0O0.Oooo00O;
        FabTransformationBehavior.C0438OooO0o0 c0438OooO0o0 = new FabTransformationBehavior.C0438OooO0o0();
        c0438OooO0o0.OooO00o = C5146s7.OooO0Oo(context, i);
        c0438OooO0o0.OooO0O0 = new C0572Fg(17, 0.0f, 0.0f);
        return c0438OooO0o0;
    }

    public final void o00ooo(@InterfaceC1485da View view, boolean z) {
        int iIntValue;
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                this.OooOooO = new HashMap(childCount);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0223OooO0oO) && (((CoordinatorLayout.C0223OooO0oO) childAt.getLayoutParams()).OooO0o() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z2) {
                    Map<View, Integer> map = this.OooOooO;
                    if (z) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        iIntValue = 4;
                    } else if (map != null && map.containsKey(childAt)) {
                        iIntValue = this.OooOooO.get(childAt).intValue();
                    }
                    C1864jG.o000o0O(childAt, iIntValue);
                }
            }
            if (z) {
                return;
            }
            this.OooOooO = null;
        }
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
