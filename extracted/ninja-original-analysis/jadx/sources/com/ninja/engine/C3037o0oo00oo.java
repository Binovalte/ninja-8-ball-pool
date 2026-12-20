package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o0oo00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3037o0oo00oo extends C4138oo00OOO0 {
    public static final int OooOoo = C1293ak.OooOOO.oO0OOoO;

    @InterfaceC3525oOO0oO00
    public int OooOo;

    @InterfaceC3525oOO0oO00
    public int OooOo0o;
    public final C3025o0oOoooO<Chip> OooOoO;

    @InterfaceC0711Ka
    public InterfaceC3039OooO0o0 OooOoO0;
    public final int OooOoOO;

    @InterfaceC1485da
    public final OooO0o OooOoo0;

    /* JADX INFO: renamed from: com.ninja.engine.o0oo00oo$OooO00o */
    public class OooO00o implements C3025o0oOoooO.OooO0O0 {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C3025o0oOoooO.OooO0O0
        public void OooO00o(Set<Integer> set) {
            if (C3037o0oo00oo.this.OooOoO0 != null) {
                InterfaceC3039OooO0o0 interfaceC3039OooO0o0 = C3037o0oo00oo.this.OooOoO0;
                C3037o0oo00oo c3037o0oo00oo = C3037o0oo00oo.this;
                interfaceC3039OooO0o0.OooO00o(c3037o0oo00oo, c3037o0oo00oo.OooOoO.OooOO0(C3037o0oo00oo.this));
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo00oo$OooO0O0 */
    public class OooO0O0 implements InterfaceC3039OooO0o0 {
        public final /* synthetic */ InterfaceC3038OooO0Oo OooO00o;

        public OooO0O0(InterfaceC3038OooO0Oo interfaceC3038OooO0Oo) {
            this.OooO00o = interfaceC3038OooO0Oo;
        }

        @Override // com.ninja.engine.C3037o0oo00oo.InterfaceC3039OooO0o0
        public void OooO00o(@InterfaceC1485da C3037o0oo00oo c3037o0oo00oo, @InterfaceC1485da List<Integer> list) {
            if (C3037o0oo00oo.this.OooOoO.OooOOO0()) {
                this.OooO00o.OooO00o(c3037o0oo00oo, C3037o0oo00oo.this.getCheckedChipId());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo00oo$OooO0OO */
    public static class OooO0OO extends ViewGroup.MarginLayoutParams {
        public OooO0OO(int i, int i2) {
            super(i, i2);
        }

        public OooO0OO(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public OooO0OO(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public OooO0OO(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo00oo$OooO0Oo, reason: case insensitive filesystem */
    @Deprecated
    public interface InterfaceC3038OooO0Oo {
        void OooO00o(@InterfaceC1485da C3037o0oo00oo c3037o0oo00oo, @InterfaceC4558ooOOOoO int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo00oo$OooO0o */
    public class OooO0o implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroup.OnHierarchyChangeListener OooO00o;

        public OooO0o() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == C3037o0oo00oo.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(C1864jG.OooOooO());
                }
                C3037o0oo00oo.this.OooOoO.OooO0o0((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.OooO00o;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            C3037o0oo00oo c3037o0oo00oo = C3037o0oo00oo.this;
            if (view == c3037o0oo00oo && (view2 instanceof Chip)) {
                c3037o0oo00oo.OooOoO.OooOOOO((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.OooO00o;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }

        public /* synthetic */ OooO0o(C3037o0oo00oo c3037o0oo00oo, OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oo00oo$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC3039OooO0o0 {
        void OooO00o(@InterfaceC1485da C3037o0oo00oo c3037o0oo00oo, @InterfaceC1485da List<Integer> list);
    }

    public C3037o0oo00oo(Context context) {
        this(context, null);
    }

    private int getVisibleChipCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof Chip) && OooOO0(i2)) {
                i++;
            }
        }
        return i;
    }

    public int OooO(@InterfaceC0711Ka View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt instanceof Chip) && OooOO0(i2)) {
                if (((Chip) childAt) == view) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // com.ninja.engine.C4138oo00OOO0
    public boolean OooO0OO() {
        return super.OooO0OO();
    }

    public void OooO0oO(@InterfaceC4558ooOOOoO int i) {
        this.OooOoO.OooO0o(i);
    }

    public void OooO0oo() {
        this.OooOoO.OooO0oo();
    }

    public final boolean OooOO0(int i) {
        return getChildAt(i).getVisibility() == 0;
    }

    public boolean OooOO0O() {
        return this.OooOoO.OooOO0o();
    }

    public boolean OooOO0o() {
        return this.OooOoO.OooOOO0();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof OooO0OO);
    }

    @Override // android.view.ViewGroup
    @InterfaceC1485da
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new OooO0OO(-2, -2);
    }

    @Override // android.view.ViewGroup
    @InterfaceC1485da
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new OooO0OO(getContext(), attributeSet);
    }

    @InterfaceC4558ooOOOoO
    public int getCheckedChipId() {
        return this.OooOoO.OooOO0O();
    }

    @InterfaceC1485da
    public List<Integer> getCheckedChipIds() {
        return this.OooOoO.OooOO0(this);
    }

    @InterfaceC3525oOO0oO00
    public int getChipSpacingHorizontal() {
        return this.OooOo0o;
    }

    @InterfaceC3525oOO0oO00
    public int getChipSpacingVertical() {
        return this.OooOo;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.OooOoOO;
        if (i != -1) {
            this.OooOoO.OooO0o(i);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2247o0000OOO.o000oooO(accessibilityNodeInfo).o0000oo0(C2247o0000OOO.OooO0o.OooO0oo(getRowCount(), OooO0OO() ? getVisibleChipCount() : -1, false, OooOO0o() ? 1 : 2));
    }

    public void setChipSpacing(@InterfaceC3525oOO0oO00 int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(@InterfaceC3525oOO0oO00 int i) {
        if (this.OooOo0o != i) {
            this.OooOo0o = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(@InterfaceC3522oOO0o0oo int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(@InterfaceC3522oOO0o0oo int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(@InterfaceC3525oOO0oO00 int i) {
        if (this.OooOo != i) {
            this.OooOo = i;
            setLineSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(@InterfaceC3522oOO0o0oo int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(@InterfaceC0711Ka Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(@InterfaceC0711Ka InterfaceC3038OooO0Oo interfaceC3038OooO0Oo) {
        if (interfaceC3038OooO0Oo == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new OooO0O0(interfaceC3038OooO0Oo));
        }
    }

    public void setOnCheckedStateChangeListener(@InterfaceC0711Ka InterfaceC3039OooO0o0 interfaceC3039OooO0o0) {
        this.OooOoO0 = interfaceC3039OooO0o0;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.OooOoo0.OooO00o = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.OooOoO.OooOOo0(z);
    }

    @Deprecated
    public void setShowDividerHorizontal(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(@InterfaceC2770o0OOooO int i) {
        setSingleLine(getResources().getBoolean(i));
    }

    public void setSingleSelection(@InterfaceC2770o0OOooO int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    public C3037o0oo00oo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o00);
    }

    @Override // android.view.ViewGroup
    @InterfaceC1485da
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new OooO0OO(layoutParams);
    }

    @Override // com.ninja.engine.C4138oo00OOO0
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    public void setSingleSelection(boolean z) {
        this.OooOoO.OooOOo(z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3037o0oo00oo(Context context, AttributeSet attributeSet, int i) {
        int i2 = OooOoo;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        C3025o0oOoooO<Chip> c3025o0oOoooO = new C3025o0oOoooO<>();
        this.OooOoO = c3025o0oOoooO;
        OooO0o oooO0o = new OooO0o(this, null);
        this.OooOoo0 = oooO0o;
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(getContext(), attributeSet, C1293ak.OooOOOO.o0O0Oo0O, i, i2, new int[0]);
        int dimensionPixelOffset = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.o0O0Oo, 0);
        setChipSpacingHorizontal(typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.o0O0Oooo, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.o0O0OoO0, dimensionPixelOffset));
        setSingleLine(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0OoO, false));
        setSingleSelection(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0OoOo, false));
        setSelectionRequired(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oo0OOoo, false));
        this.OooOoOO = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.o0O0Oo0o, -1);
        typedArrayOooOO0O.recycle();
        c3025o0oOoooO.OooOOOo(new OooO00o());
        super.setOnHierarchyChangeListener(oooO0o);
        C1864jG.o000o0O(this, 1);
    }
}
