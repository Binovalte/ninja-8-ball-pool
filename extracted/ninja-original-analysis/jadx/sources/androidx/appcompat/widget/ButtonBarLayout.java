package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class ButtonBarLayout extends LinearLayout {
    public static final int OooOo0O = 16;
    public boolean OooOOoo;
    public int OooOo0;
    public boolean OooOo00;

    public ButtonBarLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo0 = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o00OO0OO);
        C1864jG.o0OoO0o(this, context, C5554yj.OooOOO0.o00OO0OO, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.OooOOoo = typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00OO0o0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.OooOOoo);
        }
    }

    private void setStacked(boolean z) {
        if (this.OooOo00 != z) {
            if (!z || this.OooOOoo) {
                this.OooOo00 = z;
                setOrientation(z ? 1 : 0);
                setGravity(z ? 8388613 : 80);
                View viewFindViewById = findViewById(C5554yj.C5557OooO0oO.OoooooO);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    public final int OooO00o(int i) {
        int childCount = getChildCount();
        while (i < childCount) {
            if (getChildAt(i).getVisibility() == 0) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final boolean OooO0O0() {
        return this.OooOo00;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        int paddingBottom = 0;
        if (this.OooOOoo) {
            if (size > this.OooOo0 && OooO0O0()) {
                setStacked(false);
            }
            this.OooOo0 = size;
        }
        if (OooO0O0() || View.MeasureSpec.getMode(i) != 1073741824) {
            iMakeMeasureSpec = i;
            z = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z = true;
        }
        super.onMeasure(iMakeMeasureSpec, i2);
        if (this.OooOOoo && !OooO0O0() && (getMeasuredWidthAndState() & C1864jG.OooOoO0) == 16777216) {
            setStacked(true);
            z = true;
        }
        if (z) {
            super.onMeasure(i, i2);
        }
        int iOooO00o = OooO00o(0);
        if (iOooO00o >= 0) {
            View childAt = getChildAt(iOooO00o);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (OooO0O0()) {
                int iOooO00o2 = OooO00o(iOooO00o + 1);
                if (iOooO00o2 >= 0) {
                    paddingTop += getChildAt(iOooO00o2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (C1864jG.Oooooo(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i2 == 0) {
                super.onMeasure(i, i2);
            }
        }
    }

    public void setAllowStacking(boolean z) {
        if (this.OooOOoo != z) {
            this.OooOOoo = z;
            if (!z && OooO0O0()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
