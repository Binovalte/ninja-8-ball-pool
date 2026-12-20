package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2517o00oO00O;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class AlertDialogLayout extends C0197OooO0Oo {
    public AlertDialogLayout(@InterfaceC0711Ka Context context) {
        super(context);
    }

    public static int Oooo000(View view) {
        int iOooooo = C1864jG.Oooooo(view);
        if (iOooooo > 0) {
            return iOooooo;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 1) {
                return Oooo000(viewGroup.getChildAt(0));
            }
        }
        return 0;
    }

    public final void OooOOO(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0197OooO0Oo.OooO0O0 oooO0O0 = (C0197OooO0Oo.OooO0O0) childAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) oooO0O0).width == -1) {
                    int i4 = ((LinearLayout.LayoutParams) oooO0O0).height;
                    ((LinearLayout.LayoutParams) oooO0O0).height = childAt.getMeasuredHeight();
                    measureChildWithMargins(childAt, iMakeMeasureSpec, 0, i2, 0);
                    ((LinearLayout.LayoutParams) oooO0O0).height = i4;
                }
            }
        }
    }

    public final void OooOooo(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    public final boolean Oooo00O(int i, int i2) {
        int iCombineMeasuredStates;
        int iOooo000;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                int id = childAt.getId();
                if (id == C5554yj.C5557OooO0oO.o0ooOOo) {
                    view = childAt;
                } else if (id == C5554yj.C5557OooO0oO.OooOOo0) {
                    view2 = childAt;
                } else {
                    if ((id != C5554yj.C5557OooO0oO.OooOo0 && id != C5554yj.C5557OooO0oO.OooOo0o) || view3 != null) {
                        return false;
                    }
                    view3 = childAt;
                }
            }
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (view != null) {
            view.measure(i, 0);
            paddingTop += view.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(0, view.getMeasuredState());
        } else {
            iCombineMeasuredStates = 0;
        }
        if (view2 != null) {
            view2.measure(i, 0);
            iOooo000 = Oooo000(view2);
            measuredHeight = view2.getMeasuredHeight() - iOooo000;
            paddingTop += iOooo000;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
        } else {
            iOooo000 = 0;
            measuredHeight = 0;
        }
        if (view3 != null) {
            view3.measure(i, mode == 0 ? 0 : View.MeasureSpec.makeMeasureSpec(Math.max(0, size - paddingTop), mode));
            measuredHeight2 = view3.getMeasuredHeight();
            paddingTop += measuredHeight2;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
        } else {
            measuredHeight2 = 0;
        }
        int i4 = size - paddingTop;
        if (view2 != null) {
            int i5 = paddingTop - iOooo000;
            int iMin = Math.min(i4, measuredHeight);
            if (iMin > 0) {
                i4 -= iMin;
                iOooo000 += iMin;
            }
            view2.measure(i, View.MeasureSpec.makeMeasureSpec(iOooo000, 1073741824));
            paddingTop = i5 + view2.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
        }
        if (view3 != null && i4 > 0) {
            view3.measure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight2 + i4, mode));
            paddingTop = (paddingTop - measuredHeight2) + view3.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
        }
        int iMax = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2.getVisibility() != 8) {
                iMax = Math.max(iMax, childAt2.getMeasuredWidth());
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(iMax + getPaddingLeft() + getPaddingRight(), i, iCombineMeasuredStates), View.resolveSizeAndState(paddingTop, i2, 0));
        if (mode2 == 1073741824) {
            return true;
        }
        OooOOO(childCount, i2);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int paddingLeft = getPaddingLeft();
        int i7 = i3 - i;
        int paddingRight = i7 - getPaddingRight();
        int paddingRight2 = (i7 - paddingLeft) - getPaddingRight();
        int measuredHeight = getMeasuredHeight();
        int childCount = getChildCount();
        int gravity = getGravity();
        int i8 = gravity & C2517o00oO00O.OooOOOO;
        int i9 = gravity & C4373oo0oo0oo.OooO0Oo;
        int paddingTop = i8 != 16 ? i8 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - measuredHeight : getPaddingTop() + (((i4 - i2) - measuredHeight) / 2);
        Drawable dividerDrawable = getDividerDrawable();
        int intrinsicHeight = dividerDrawable == null ? 0 : dividerDrawable.getIntrinsicHeight();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                C0197OooO0Oo.OooO0O0 oooO0O0 = (C0197OooO0Oo.OooO0O0) childAt.getLayoutParams();
                int i11 = ((LinearLayout.LayoutParams) oooO0O0).gravity;
                if (i11 < 0) {
                    i11 = i9;
                }
                int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(i11, getLayoutDirection()) & 7;
                if (iOooO0Oo != 1) {
                    if (iOooO0Oo != 5) {
                        i6 = ((LinearLayout.LayoutParams) oooO0O0).leftMargin + paddingLeft;
                    } else {
                        i5 = paddingRight - measuredWidth;
                    }
                    if (OooOo0O(i10)) {
                        paddingTop += intrinsicHeight;
                    }
                    int i12 = paddingTop + ((LinearLayout.LayoutParams) oooO0O0).topMargin;
                    OooOooo(childAt, i6, i12, measuredWidth, measuredHeight2);
                    paddingTop = i12 + measuredHeight2 + ((LinearLayout.LayoutParams) oooO0O0).bottomMargin;
                } else {
                    i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) oooO0O0).leftMargin;
                }
                i6 = i5 - ((LinearLayout.LayoutParams) oooO0O0).rightMargin;
                if (OooOo0O(i10)) {
                    paddingTop += intrinsicHeight;
                }
                int i13 = paddingTop + ((LinearLayout.LayoutParams) oooO0O0).topMargin;
                OooOooo(childAt, i6, i13, measuredWidth, measuredHeight2);
                paddingTop = i13 + measuredHeight2 + ((LinearLayout.LayoutParams) oooO0O0).bottomMargin;
            }
        }
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.View
    public void onMeasure(int i, int i2) {
        if (Oooo00O(i, i2)) {
            return;
        }
        super.onMeasure(i, i2);
    }

    public AlertDialogLayout(@InterfaceC0711Ka Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
