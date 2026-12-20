package com.ninja.engine;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.ninja.engine.o00O0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2378o00O0OO {
    public static final ViewGroup.MarginLayoutParams OooO0O0;
    public LinearLayoutManager OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o00O0OO$OooO00o */
    public class OooO00o implements Comparator<int[]> {
        public OooO00o() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        OooO0O0 = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public C2378o00O0OO(@InterfaceC1485da LinearLayoutManager linearLayoutManager) {
        this.OooO00o = linearLayoutManager;
    }

    public static boolean OooO0OO(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (OooO0OO(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean OooO00o() {
        int top;
        int i;
        int bottom;
        int i2;
        int iO000oOoO = this.OooO00o.o000oOoO();
        if (iO000oOoO == 0) {
            return true;
        }
        boolean z = this.OooO00o.o00O0OOO() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iO000oOoO, 2);
        for (int i3 = 0; i3 < iO000oOoO; i3++) {
            View viewOoooOO0 = this.OooO00o.OoooOO0(i3);
            if (viewOoooOO0 == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = viewOoooOO0.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : OooO0O0;
            int[] iArr2 = iArr[i3];
            if (z) {
                top = viewOoooOO0.getLeft();
                i = marginLayoutParams.leftMargin;
            } else {
                top = viewOoooOO0.getTop();
                i = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i;
            int[] iArr3 = iArr[i3];
            if (z) {
                bottom = viewOoooOO0.getRight();
                i2 = marginLayoutParams.rightMargin;
            } else {
                bottom = viewOoooOO0.getBottom();
                i2 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i2;
        }
        Arrays.sort(iArr, new OooO00o());
        for (int i4 = 1; i4 < iO000oOoO; i4++) {
            if (iArr[i4 - 1][1] != iArr[i4][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i5 = iArr4[1];
        int i6 = iArr4[0];
        return i6 <= 0 && iArr[iO000oOoO - 1][1] >= i5 - i6;
    }

    public final boolean OooO0O0() {
        int iO000oOoO = this.OooO00o.o000oOoO();
        for (int i = 0; i < iO000oOoO; i++) {
            if (OooO0OO(this.OooO00o.OoooOO0(i))) {
                return true;
            }
        }
        return false;
    }

    public boolean OooO0Oo() {
        return (!OooO00o() || this.OooO00o.o000oOoO() <= 1) && OooO0O0();
    }
}
