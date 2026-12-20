package com.ninja.engine;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.ninja.engine.g9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1663g9 extends AbstractC1261a9 {

    @InterfaceC5553yi
    public int Ooooo00;
    public final FrameLayout.LayoutParams Ooooo0o;

    public C1663g9(@InterfaceC1485da Context context) {
        super(context);
        this.Ooooo00 = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.Ooooo0o = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    @Override // com.ninja.engine.AbstractC1261a9
    @InterfaceC1485da
    public Y8 OooO0oO(@InterfaceC1485da Context context) {
        return new C1601f9(context);
    }

    public final int OooOo(int i, int i2, int i3, View view) {
        int iOooOo0O = view == null ? OooOo0O(i, i2, i3) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int iOooOo0o = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != view) {
                iOooOo0o += OooOo0o(childAt, i, iOooOo0O);
            }
        }
        return iOooOo0o;
    }

    public boolean OooOo0() {
        return (this.Ooooo0o.gravity & C2517o00oO00O.OooOOOO) == 48;
    }

    public final int OooOo0O(int i, int i2, int i3) {
        int iMax = i2 / Math.max(1, i3);
        int size = this.Ooooo00;
        if (size == -1) {
            size = View.MeasureSpec.getSize(i);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, iMax), 0);
    }

    public final int OooOo0o(View view, int i, int i2) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        view.measure(i, i2);
        return view.getMeasuredHeight();
    }

    public final int OooOoO0(int i, int i2, int i3) {
        int iOooOo0o;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            iOooOo0o = OooOo0o(childAt, i, OooOo0O(i, i2, i3));
            i2 -= iOooOo0o;
            i3--;
        } else {
            iOooOo0o = 0;
        }
        return iOooOo0o + OooOo(i, i2, i3, childAt);
    }

    @InterfaceC5553yi
    public int getItemMinimumHeight() {
        return this.Ooooo00;
    }

    public int getMenuGravity() {
        return this.Ooooo0o.gravity;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i6;
                childAt.layout(0, i6, i5, measuredHeight);
                i6 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = getMenu().Oooo00o().size();
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.resolveSizeAndState((size2 <= 1 || !OooOO0o(getLabelVisibilityMode(), size2)) ? OooOo(i, size, size2, null) : OooOoO0(i, size, size2), i2, 0));
    }

    public void setItemMinimumHeight(@InterfaceC5553yi int i) {
        if (this.Ooooo00 != i) {
            this.Ooooo00 = i;
            requestLayout();
        }
    }

    public void setMenuGravity(int i) {
        FrameLayout.LayoutParams layoutParams = this.Ooooo0o;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            setLayoutParams(layoutParams);
        }
    }
}
