package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0177OooO0o0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2789o0Oo0O0O extends AbstractC1261a9 {
    public final int Ooooo00;
    public final int Ooooo0o;
    public final int OooooO0;
    public final int OooooOO;
    public boolean OooooOo;
    public final List<Integer> Oooooo0;

    public C2789o0Oo0O0O(@InterfaceC1485da Context context) {
        super(context);
        this.Oooooo0 = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.Ooooo00 = resources.getDimensionPixelSize(C1293ak.OooO0o.o0000OO0);
        this.Ooooo0o = resources.getDimensionPixelSize(C1293ak.OooO0o.o0000OO);
        this.OooooO0 = resources.getDimensionPixelSize(C1293ak.OooO0o.o0000oo);
        this.OooooOO = resources.getDimensionPixelSize(C1293ak.OooO0o.o0000oO);
    }

    @Override // com.ninja.engine.AbstractC1261a9
    @InterfaceC1485da
    public Y8 OooO0oO(@InterfaceC1485da Context context) {
        return new C2787o0Oo0O0(context);
    }

    public boolean OooOo0() {
        return this.OooooOo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                if (C1864jG.Ooooo0o(this) == 1) {
                    int i8 = i5 - measuredWidth;
                    childAt.layout(i8 - childAt.getMeasuredWidth(), 0, i8, i6);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i6);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        C0177OooO0o0 menu = getMenu();
        int size = View.MeasureSpec.getSize(i);
        int size2 = menu.Oooo00o().size();
        int childCount = getChildCount();
        this.Oooooo0.clear();
        int size3 = View.MeasureSpec.getSize(i2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
        if (OooOO0o(getLabelVisibilityMode(), size2) && OooOo0()) {
            View childAt = getChildAt(getSelectedItemPosition());
            int iMax = this.OooooOO;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.OooooO0, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i5 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.Ooooo0o * i5), Math.min(iMax, this.OooooO0));
            int i6 = size - iMin;
            int iMin2 = Math.min(i6 / (i5 != 0 ? i5 : 1), this.Ooooo00);
            int i7 = i6 - (i5 * iMin2);
            int i8 = 0;
            while (i8 < childCount) {
                if (getChildAt(i8).getVisibility() != 8) {
                    i4 = i8 == getSelectedItemPosition() ? iMin : iMin2;
                    if (i7 > 0) {
                        i4++;
                        i7--;
                    }
                } else {
                    i4 = 0;
                }
                this.Oooooo0.add(Integer.valueOf(i4));
                i8++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), this.OooooO0);
            int i9 = size - (size2 * iMin3);
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).getVisibility() == 8) {
                    i3 = 0;
                } else if (i9 > 0) {
                    i3 = iMin3 + 1;
                    i9--;
                } else {
                    i3 = iMin3;
                }
                this.Oooooo0.add(Integer.valueOf(i3));
            }
        }
        int measuredWidth = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.Oooooo0.get(i11).intValue(), 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(measuredWidth, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.OooooOo = z;
    }
}
