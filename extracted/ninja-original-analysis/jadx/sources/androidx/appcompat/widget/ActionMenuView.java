package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;
import androidx.appcompat.view.menu.OooOO0;
import androidx.appcompat.view.menu.OooOO0O;
import com.ninja.engine.C5076rH;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC5439ww;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends C0197OooO0Oo implements C0177OooO0o0.OooO0O0, OooOO0O {
    public static final String OooooOo = "ActionMenuView";
    public static final int Oooooo = 4;
    public static final int Oooooo0 = 56;
    public C0177OooO0o0 OoooO;
    public Context OoooOO0;
    public boolean OoooOOO;
    public androidx.appcompat.widget.OooO00o OoooOOo;
    public OooOO0.OooO00o OoooOo0;
    public C0177OooO0o0.OooO00o OoooOoO;
    public boolean OoooOoo;
    public int Ooooo00;
    public int Ooooo0o;
    public int OooooO0;
    public InterfaceC0184OooO0o0 OooooOO;
    public int o000oOoO;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public interface OooO00o {
        boolean OooO00o();

        boolean OooO0OO();
    }

    public static class OooO0O0 implements OooOO0.OooO00o {
        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public boolean OooO0OO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            return false;
        }
    }

    public static class OooO0OO extends C0197OooO0Oo.OooO0O0 {

        @ViewDebug.ExportedProperty
        public boolean OooO00o;

        @ViewDebug.ExportedProperty
        public int OooO0O0;

        @ViewDebug.ExportedProperty
        public int OooO0OO;

        @ViewDebug.ExportedProperty
        public boolean OooO0Oo;
        public boolean OooO0o;

        @ViewDebug.ExportedProperty
        public boolean OooO0o0;

        public OooO0OO(int i, int i2) {
            super(i, i2);
            this.OooO00o = false;
        }

        public OooO0OO(int i, int i2, boolean z) {
            super(i, i2);
            this.OooO00o = z;
        }

        public OooO0OO(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public OooO0OO(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public OooO0OO(OooO0OO oooO0OO) {
            super((ViewGroup.LayoutParams) oooO0OO);
            this.OooO00o = oooO0OO.OooO00o;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$OooO0Oo, reason: case insensitive filesystem */
    public class C0183OooO0Oo implements C0177OooO0o0.OooO00o {
        public C0183OooO0Oo() {
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public boolean OooO00o(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
            InterfaceC0184OooO0o0 interfaceC0184OooO0o0 = ActionMenuView.this.OooooOO;
            return interfaceC0184OooO0o0 != null && interfaceC0184OooO0o0.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            C0177OooO0o0.OooO00o oooO00o = ActionMenuView.this.OoooOoO;
            if (oooO00o != null) {
                oooO00o.OooO0O0(c0177OooO0o0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC0184OooO0o0 {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    public static int Oooo(View view, int i, int i2, int i3, int i4) {
        int i5;
        OooO0OO oooO0OO = (OooO0OO) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = false;
        boolean z2 = actionMenuItemView != null && actionMenuItemView.OooO0oo();
        if (i2 > 0) {
            i5 = 2;
            if (!z2 || i2 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i2 * i, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i6 = measuredWidth / i;
                if (measuredWidth % i != 0) {
                    i6++;
                }
                if (!z2 || i6 >= 2) {
                    i5 = i6;
                }
            } else {
                i5 = 0;
            }
        } else {
            i5 = 0;
        }
        if (!oooO0OO.OooO00o && z2) {
            z = true;
        }
        oooO0OO.OooO0Oo = z;
        oooO0OO.OooO0O0 = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, 1073741824), iMakeMeasureSpec);
        return i5;
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO0O0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooO00o(C0179OooO0oo c0179OooO0oo) {
        return this.OoooO.Oooo(c0179OooO0oo, 0);
    }

    @Override // androidx.appcompat.view.menu.OooOO0O
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooO0o0(C0177OooO0o0 c0177OooO0o0) {
        this.OoooO = c0177OooO0o0;
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.ViewGroup
    /* JADX INFO: renamed from: Oooo0, reason: merged with bridge method [inline-methods] */
    public OooO0OO generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        OooO0OO oooO0OO = layoutParams instanceof OooO0OO ? new OooO0OO((OooO0OO) layoutParams) : new OooO0OO(layoutParams);
        if (((LinearLayout.LayoutParams) oooO0OO).gravity <= 0) {
            ((LinearLayout.LayoutParams) oooO0OO).gravity = 16;
        }
        return oooO0OO;
    }

    public void Oooo000() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OoooOOo;
        if (oooO00o != null) {
            oooO00o.OooOoo0();
        }
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.ViewGroup
    /* JADX INFO: renamed from: Oooo00O, reason: merged with bridge method [inline-methods] */
    public OooO0OO generateDefaultLayoutParams() {
        OooO0OO oooO0OO = new OooO0OO(-2, -2);
        ((LinearLayout.LayoutParams) oooO0OO).gravity = 16;
        return oooO0OO;
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.ViewGroup
    /* JADX INFO: renamed from: Oooo00o, reason: merged with bridge method [inline-methods] */
    public OooO0OO generateLayoutParams(AttributeSet attributeSet) {
        return new OooO0OO(getContext(), attributeSet);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public OooO0OO Oooo0O0() {
        OooO0OO oooO0OOGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        oooO0OOGenerateDefaultLayoutParams.OooO00o = true;
        return oooO0OOGenerateDefaultLayoutParams;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo0OO(int i) {
        boolean zOooO00o = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof OooO00o)) {
            zOooO00o = ((OooO00o) childAt).OooO00o();
        }
        return (i <= 0 || !(childAt2 instanceof OooO00o)) ? zOooO00o : zOooO00o | ((OooO00o) childAt2).OooO0OO();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo0o() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OoooOOo;
        return oooO00o != null && oooO00o.Oooo00O();
    }

    public boolean Oooo0o0() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OoooOOo;
        return oooO00o != null && oooO00o.OooOooo();
    }

    public boolean Oooo0oO() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OoooOOo;
        return oooO00o != null && oooO00o.Oooo00o();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo0oo() {
        return this.OoooOOO;
    }

    public boolean OoooO() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OoooOOo;
        return oooO00o != null && oooO00o.OoooO00();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public C0177OooO0o0 OoooO0() {
        return this.OoooO;
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    public final void OoooO00(int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int i4 = size - paddingLeft;
        int i5 = this.Ooooo0o;
        int i6 = i4 / i5;
        int i7 = i4 % i5;
        if (i6 == 0) {
            setMeasuredDimension(i4, 0);
            return;
        }
        int i8 = i5 + (i7 / i6);
        int childCount = getChildCount();
        int iMax = 0;
        int i9 = 0;
        boolean z3 = false;
        int i10 = 0;
        int iMax2 = 0;
        int i11 = 0;
        long j = 0;
        while (i9 < childCount) {
            View childAt = getChildAt(i9);
            int i12 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z4 = childAt instanceof ActionMenuItemView;
                int i13 = i10 + 1;
                if (z4) {
                    int i14 = this.OooooO0;
                    r14 = 0;
                    childAt.setPadding(i14, 0, i14, 0);
                } else {
                    r14 = 0;
                }
                OooO0OO oooO0OO = (OooO0OO) childAt.getLayoutParams();
                oooO0OO.OooO0o = r14;
                oooO0OO.OooO0OO = r14;
                oooO0OO.OooO0O0 = r14;
                oooO0OO.OooO0Oo = r14;
                ((LinearLayout.LayoutParams) oooO0OO).leftMargin = r14;
                ((LinearLayout.LayoutParams) oooO0OO).rightMargin = r14;
                oooO0OO.OooO0o0 = z4 && ((ActionMenuItemView) childAt).OooO0oo();
                int iOooo = Oooo(childAt, i8, oooO0OO.OooO00o ? 1 : i6, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iOooo);
                if (oooO0OO.OooO0Oo) {
                    i11++;
                }
                if (oooO0OO.OooO00o) {
                    z3 = true;
                }
                i6 -= iOooo;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iOooo == 1) {
                    j |= (long) (1 << i9);
                    iMax = iMax;
                }
                i10 = i13;
            }
            i9++;
            size2 = i12;
        }
        int i15 = size2;
        boolean z5 = z3 && i10 == 2;
        boolean z6 = false;
        while (true) {
            if (i11 <= 0 || i6 <= 0) {
                z = z6;
                i3 = iMax;
                break;
            }
            int i16 = 0;
            int i17 = 0;
            int i18 = Integer.MAX_VALUE;
            long j2 = 0;
            while (i17 < childCount) {
                boolean z7 = z6;
                OooO0OO oooO0OO2 = (OooO0OO) getChildAt(i17).getLayoutParams();
                int i19 = iMax;
                if (oooO0OO2.OooO0Oo) {
                    int i20 = oooO0OO2.OooO0O0;
                    if (i20 < i18) {
                        j2 = 1 << i17;
                        i18 = i20;
                        i16 = 1;
                    } else if (i20 == i18) {
                        i16++;
                        j2 |= 1 << i17;
                    }
                }
                i17++;
                iMax = i19;
                z6 = z7;
            }
            z = z6;
            i3 = iMax;
            j |= j2;
            if (i16 > i6) {
                break;
            }
            int i21 = i18 + 1;
            int i22 = 0;
            while (i22 < childCount) {
                View childAt2 = getChildAt(i22);
                OooO0OO oooO0OO3 = (OooO0OO) childAt2.getLayoutParams();
                int i23 = i4;
                int i24 = mode;
                long j3 = 1 << i22;
                if ((j2 & j3) == 0) {
                    if (oooO0OO3.OooO0O0 == i21) {
                        j |= j3;
                    }
                    z5 = z5;
                } else {
                    if (z5 && oooO0OO3.OooO0o0 && i6 == 1) {
                        int i25 = this.OooooO0;
                        childAt2.setPadding(i25 + i8, 0, i25, 0);
                    }
                    oooO0OO3.OooO0O0++;
                    oooO0OO3.OooO0o = true;
                    i6--;
                }
                i22++;
                mode = i24;
                i4 = i23;
                z5 = z5;
            }
            iMax = i3;
            z6 = true;
        }
        boolean z8 = !z3 && i10 == 1;
        if (i6 <= 0 || j == 0 || (i6 >= i10 - 1 && !z8 && iMax2 <= 1)) {
            z2 = z;
        } else {
            float fBitCount = Long.bitCount(j);
            if (!z8) {
                if ((j & 1) != 0 && !((OooO0OO) getChildAt(0).getLayoutParams()).OooO0o0) {
                    fBitCount -= 0.5f;
                }
                int i26 = childCount - 1;
                if ((j & ((long) (1 << i26))) != 0 && !((OooO0OO) getChildAt(i26).getLayoutParams()).OooO0o0) {
                    fBitCount -= 0.5f;
                }
            }
            int i27 = fBitCount > 0.0f ? (int) ((i6 * i8) / fBitCount) : 0;
            z2 = z;
            for (int i28 = 0; i28 < childCount; i28++) {
                if ((j & ((long) (1 << i28))) != 0) {
                    View childAt3 = getChildAt(i28);
                    OooO0OO oooO0OO4 = (OooO0OO) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        oooO0OO4.OooO0OO = i27;
                        oooO0OO4.OooO0o = true;
                        if (i28 == 0 && !oooO0OO4.OooO0o0) {
                            ((LinearLayout.LayoutParams) oooO0OO4).leftMargin = (-i27) / 2;
                        }
                    } else if (oooO0OO4.OooO00o) {
                        oooO0OO4.OooO0OO = i27;
                        oooO0OO4.OooO0o = true;
                        ((LinearLayout.LayoutParams) oooO0OO4).rightMargin = (-i27) / 2;
                    } else {
                        if (i28 != 0) {
                            ((LinearLayout.LayoutParams) oooO0OO4).leftMargin = i27 / 2;
                        }
                        if (i28 != childCount - 1) {
                            ((LinearLayout.LayoutParams) oooO0OO4).rightMargin = i27 / 2;
                        }
                    }
                    z2 = true;
                }
            }
        }
        if (z2) {
            for (int i29 = 0; i29 < childCount; i29++) {
                View childAt4 = getChildAt(i29);
                OooO0OO oooO0OO5 = (OooO0OO) childAt4.getLayoutParams();
                if (oooO0OO5.OooO0o) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((oooO0OO5.OooO0O0 * i8) + oooO0OO5.OooO0OO, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i4, mode != 1073741824 ? i3 : i15);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OoooO0O(OooOO0.OooO00o oooO00o, C0177OooO0o0.OooO00o oooO00o2) {
        this.OoooOo0 = oooO00o;
        this.OoooOoO = oooO00o2;
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof OooO0OO;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.OoooO == null) {
            Context context = getContext();
            C0177OooO0o0 c0177OooO0o0 = new C0177OooO0o0(context);
            this.OoooO = c0177OooO0o0;
            c0177OooO0o0.OoooOo0(new C0183OooO0Oo());
            androidx.appcompat.widget.OooO00o oooO00o = new androidx.appcompat.widget.OooO00o(context);
            this.OoooOOo = oooO00o;
            oooO00o.Oooo0oo(true);
            androidx.appcompat.widget.OooO00o oooO00o2 = this.OoooOOo;
            OooOO0.OooO00o oooO0O0 = this.OoooOo0;
            if (oooO0O0 == null) {
                oooO0O0 = new OooO0O0();
            }
            oooO00o2.OooO0oo(oooO0O0);
            this.OoooO.OooO0OO(this.OoooOOo, this.OoooOO0);
            this.OoooOOo.Oooo0o(this);
        }
        return this.OoooO;
    }

    @InterfaceC0711Ka
    public Drawable getOverflowIcon() {
        getMenu();
        return this.OoooOOo.OooOooO();
    }

    public int getPopupTheme() {
        return this.o000oOoO;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.OooO00o oooO00o = this.OoooOOo;
        if (oooO00o != null) {
            oooO00o.OooO0Oo(false);
            if (this.OoooOOo.Oooo00o()) {
                this.OoooOOo.OooOooo();
                this.OoooOOo.OoooO00();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Oooo000();
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.OoooOoo) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zOooO0O0 = C5076rH.OooO0O0(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                OooO0OO oooO0OO = (OooO0OO) childAt.getLayoutParams();
                if (oooO0OO.OooO00o) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (Oooo0OO(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zOooO0O0) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) oooO0OO).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) oooO0OO).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) oooO0OO).leftMargin) + ((LinearLayout.LayoutParams) oooO0OO).rightMargin;
                    Oooo0OO(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zOooO0O0) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                OooO0OO oooO0OO2 = (OooO0OO) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !oooO0OO2.OooO00o) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) oooO0OO2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) oooO0OO2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            OooO0OO oooO0OO3 = (OooO0OO) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !oooO0OO3.OooO00o) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) oooO0OO3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = i18 + measuredWidth4 + ((LinearLayout.LayoutParams) oooO0OO3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.View
    public void onMeasure(int i, int i2) {
        C0177OooO0o0 c0177OooO0o0;
        boolean z = this.OoooOoo;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.OoooOoo = z2;
        if (z != z2) {
            this.Ooooo00 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.OoooOoo && (c0177OooO0o0 = this.OoooO) != null && size != this.Ooooo00) {
            this.Ooooo00 = size;
            c0177OooO0o0.Oooo0oo(true);
        }
        int childCount = getChildCount();
        if (this.OoooOoo && childCount > 0) {
            OoooO00(i, i2);
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            OooO0OO oooO0OO = (OooO0OO) getChildAt(i3).getLayoutParams();
            ((LinearLayout.LayoutParams) oooO0OO).rightMargin = 0;
            ((LinearLayout.LayoutParams) oooO0OO).leftMargin = 0;
        }
        super.onMeasure(i, i2);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setExpandedActionViewsExclusive(boolean z) {
        this.OoooOOo.Oooo0OO(z);
    }

    public void setOnMenuItemClickListener(InterfaceC0184OooO0o0 interfaceC0184OooO0o0) {
        this.OooooOO = interfaceC0184OooO0o0;
    }

    public void setOverflowIcon(@InterfaceC0711Ka Drawable drawable) {
        getMenu();
        this.OoooOOo.Oooo0oO(drawable);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setOverflowReserved(boolean z) {
        this.OoooOOO = z;
    }

    public void setPopupTheme(@InterfaceC5439ww int i) {
        if (this.o000oOoO != i) {
            this.o000oOoO = i;
            if (i == 0) {
                this.OoooOO0 = getContext();
            } else {
                this.OoooOO0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void setPresenter(androidx.appcompat.widget.OooO00o oooO00o) {
        this.OoooOOo = oooO00o;
        oooO00o.Oooo0o(this);
    }

    public ActionMenuView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.Ooooo0o = (int) (56.0f * f);
        this.OooooO0 = (int) (f * 4.0f);
        this.OoooOO0 = context;
        this.o000oOoO = 0;
    }
}
