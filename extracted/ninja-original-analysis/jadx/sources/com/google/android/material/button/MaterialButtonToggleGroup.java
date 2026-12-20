package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C0876OooOOoo;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5144s5;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2770o0OOooO;
import com.ninja.engine.InterfaceC3335oO0OoO00;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.PH;
import com.ninja.engine.Q0;
import com.ninja.engine.Ry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {
    public static final String OooOoo = "MButtonToggleGroup";
    public static final int OooOooO = C1293ak.OooOOO.oO0o000o;
    public final List<OooO0OO> OooOOoo;
    public boolean OooOo;
    public final LinkedHashSet<InterfaceC0377OooO0Oo> OooOo0;
    public final C0378OooO0o0 OooOo00;
    public final Comparator<MaterialButton> OooOo0O;
    public Integer[] OooOo0o;
    public boolean OooOoO;
    public boolean OooOoO0;

    @InterfaceC4558ooOOOoO
    public final int OooOoOO;
    public Set<Integer> OooOoo0;

    public class OooO00o implements Comparator<MaterialButton> {
        public OooO00o() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    public class OooO0O0 extends C0918OoooOOo {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(0, 1, MaterialButtonToggleGroup.this.OooOO0O(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    public static class OooO0OO {
        public static final InterfaceC3335oO0OoO00 OooO0o0 = new C0876OooOOoo(0.0f);
        public InterfaceC3335oO0OoO00 OooO00o;
        public InterfaceC3335oO0OoO00 OooO0O0;
        public InterfaceC3335oO0OoO00 OooO0OO;
        public InterfaceC3335oO0OoO00 OooO0Oo;

        public OooO0OO(InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00, InterfaceC3335oO0OoO00 interfaceC3335oO0OoO01, InterfaceC3335oO0OoO00 interfaceC3335oO0OoO02, InterfaceC3335oO0OoO00 interfaceC3335oO0OoO03) {
            this.OooO00o = interfaceC3335oO0OoO00;
            this.OooO0O0 = interfaceC3335oO0OoO02;
            this.OooO0OO = interfaceC3335oO0OoO03;
            this.OooO0Oo = interfaceC3335oO0OoO01;
        }

        public static OooO0OO OooO00o(OooO0OO oooO0OO) {
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00 = OooO0o0;
            return new OooO0OO(interfaceC3335oO0OoO00, oooO0OO.OooO0Oo, interfaceC3335oO0OoO00, oooO0OO.OooO0OO);
        }

        public static OooO0OO OooO0O0(OooO0OO oooO0OO, View view) {
            return C5013qH.OooOOoo(view) ? OooO0OO(oooO0OO) : OooO0Oo(oooO0OO);
        }

        public static OooO0OO OooO0OO(OooO0OO oooO0OO) {
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00 = oooO0OO.OooO00o;
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO01 = oooO0OO.OooO0Oo;
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO02 = OooO0o0;
            return new OooO0OO(interfaceC3335oO0OoO00, interfaceC3335oO0OoO01, interfaceC3335oO0OoO02, interfaceC3335oO0OoO02);
        }

        public static OooO0OO OooO0Oo(OooO0OO oooO0OO) {
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00 = OooO0o0;
            return new OooO0OO(interfaceC3335oO0OoO00, interfaceC3335oO0OoO00, oooO0OO.OooO0O0, oooO0OO.OooO0OO);
        }

        public static OooO0OO OooO0o(OooO0OO oooO0OO) {
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00 = oooO0OO.OooO00o;
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO01 = OooO0o0;
            return new OooO0OO(interfaceC3335oO0OoO00, interfaceC3335oO0OoO01, oooO0OO.OooO0O0, interfaceC3335oO0OoO01);
        }

        public static OooO0OO OooO0o0(OooO0OO oooO0OO, View view) {
            return C5013qH.OooOOoo(view) ? OooO0Oo(oooO0OO) : OooO0OO(oooO0OO);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0377OooO0Oo {
        void OooO00o(MaterialButtonToggleGroup materialButtonToggleGroup, @InterfaceC4558ooOOOoO int i, boolean z);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$OooO0o0, reason: case insensitive filesystem */
    public class C0378OooO0o0 implements MaterialButton.OooO0OO {
        public C0378OooO0o0() {
        }

        @Override // com.google.android.material.button.MaterialButton.OooO0OO
        public void OooO00o(@InterfaceC1485da MaterialButton materialButton, boolean z) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        public /* synthetic */ C0378OooO0o0(MaterialButtonToggleGroup materialButtonToggleGroup, OooO00o oooO00o) {
            this();
        }
    }

    public MaterialButtonToggleGroup(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static void OooOo0(C0668Iq.OooO0O0 oooO0O0, @InterfaceC0711Ka OooO0OO oooO0OO) {
        if (oooO0OO == null) {
            oooO0O0.OooOOOO(0.0f);
        } else {
            oooO0O0.Oooo0o0(oooO0OO.OooO00o).OooOoO0(oooO0OO.OooO0Oo).OoooO00(oooO0OO.OooO0O0).OooOooO(oooO0OO.OooO0OO);
        }
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (OooOOO0(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (OooOOO0(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && OooOOO0(i2)) {
                i++;
            }
        }
        return i;
    }

    private void setGeneratedIdIfNeeded(@InterfaceC1485da MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C1864jG.OooOooO());
        }
    }

    private void setupButtonChild(@InterfaceC1485da MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.OooOo00);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void OooO(@InterfaceC4558ooOOOoO int i, boolean z) {
        Iterator<InterfaceC0377OooO0Oo> it = this.OooOo0.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(this, i, z);
        }
    }

    public void OooO0O0(@InterfaceC1485da InterfaceC0377OooO0Oo interfaceC0377OooO0Oo) {
        this.OooOo0.add(interfaceC0377OooO0Oo);
    }

    public final void OooO0OO() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton materialButtonOooOO0 = OooOO0(i);
            int iMin = Math.min(materialButtonOooOO0.getStrokeWidth(), OooOO0(i - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsOooO0Oo = OooO0Oo(materialButtonOooOO0);
            if (getOrientation() == 0) {
                Q0.OooO0oO(layoutParamsOooO0Oo, 0);
                Q0.OooO0oo(layoutParamsOooO0Oo, -iMin);
                layoutParamsOooO0Oo.topMargin = 0;
            } else {
                layoutParamsOooO0Oo.bottomMargin = 0;
                layoutParamsOooO0Oo.topMargin = -iMin;
                Q0.OooO0oo(layoutParamsOooO0Oo, 0);
            }
            materialButtonOooOO0.setLayoutParams(layoutParamsOooO0Oo);
        }
        OooOOo(firstVisibleChildIndex);
    }

    @InterfaceC1485da
    public final LinearLayout.LayoutParams OooO0Oo(@InterfaceC1485da View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    public final void OooO0o(@InterfaceC4558ooOOOoO int i, boolean z) {
        if (i == -1) {
            StringBuilder sb = new StringBuilder();
            sb.append("Button ID is not valid: ");
            sb.append(i);
            return;
        }
        HashSet hashSet = new HashSet(this.OooOoo0);
        if (z && !hashSet.contains(Integer.valueOf(i))) {
            if (this.OooOoO0 && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i));
        } else {
            if (z || !hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            if (!this.OooOoO || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i));
            }
        }
        OooOo0O(hashSet);
    }

    public void OooO0o0(@InterfaceC4558ooOOOoO int i) {
        OooO0o(i, true);
    }

    public void OooO0oO() {
        OooOo0O(new HashSet());
    }

    public void OooO0oo() {
        this.OooOo0.clear();
    }

    public final MaterialButton OooOO0(int i) {
        return (MaterialButton) getChildAt(i);
    }

    public final int OooOO0O(@InterfaceC0711Ka View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) == view) {
                return i;
            }
            if ((getChildAt(i2) instanceof MaterialButton) && OooOOO0(i2)) {
                i++;
            }
        }
        return -1;
    }

    @InterfaceC0711Ka
    public final OooO0OO OooOO0o(int i, int i2, int i3) {
        OooO0OO oooO0OO = this.OooOOoo.get(i);
        if (i2 == i3) {
            return oooO0OO;
        }
        boolean z = getOrientation() == 0;
        if (i == i2) {
            return z ? OooO0OO.OooO0o0(oooO0OO, this) : OooO0OO.OooO0o(oooO0OO);
        }
        if (i == i3) {
            return z ? OooO0OO.OooO0O0(oooO0OO, this) : OooO0OO.OooO00o(oooO0OO);
        }
        return null;
    }

    public boolean OooOOO() {
        return this.OooOoO;
    }

    public final boolean OooOOO0(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    public boolean OooOOOO() {
        return this.OooOoO0;
    }

    public void OooOOOo(@InterfaceC1485da MaterialButton materialButton, boolean z) {
        if (this.OooOo) {
            return;
        }
        OooO0o(materialButton.getId(), z);
    }

    public final void OooOOo(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) OooOO0(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            Q0.OooO0oO(layoutParams, 0);
            Q0.OooO0oo(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    public void OooOOo0(@InterfaceC1485da InterfaceC0377OooO0Oo interfaceC0377OooO0Oo) {
        this.OooOo0.remove(interfaceC0377OooO0Oo);
    }

    public final void OooOOoo(@InterfaceC4558ooOOOoO int i, boolean z) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById instanceof MaterialButton) {
            this.OooOo = true;
            ((MaterialButton) viewFindViewById).setChecked(z);
            this.OooOo = false;
        }
    }

    @PH
    public void OooOo() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton materialButtonOooOO0 = OooOO0(i);
            if (materialButtonOooOO0.getVisibility() != 8) {
                C0668Iq.OooO0O0 oooO0O0OooOo0O = materialButtonOooOO0.getShapeAppearanceModel().OooOo0O();
                OooOo0(oooO0O0OooOo0O, OooOO0o(i, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonOooOO0.setShapeAppearanceModel(oooO0O0OooOo0O.OooOOO0());
            }
        }
    }

    public void OooOo00(@InterfaceC4558ooOOOoO int i) {
        OooO0o(i, false);
    }

    public final void OooOo0O(Set<Integer> set) {
        Set<Integer> set2 = this.OooOoo0;
        this.OooOoo0 = new HashSet(set);
        for (int i = 0; i < getChildCount(); i++) {
            int id = OooOO0(i).getId();
            OooOOoo(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                OooO(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    public final void OooOo0o() {
        TreeMap treeMap = new TreeMap(this.OooOo0O);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(OooOO0(i), Integer.valueOf(i));
        }
        this.OooOo0o = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    public final void OooOoO0() {
        for (int i = 0; i < getChildCount(); i++) {
            OooOO0(i).setA11yClassName((this.OooOoO0 ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MaterialButton) {
            super.addView(view, i, layoutParams);
            MaterialButton materialButton = (MaterialButton) view;
            setGeneratedIdIfNeeded(materialButton);
            setupButtonChild(materialButton);
            OooO0o(materialButton.getId(), materialButton.isChecked());
            C0668Iq shapeAppearanceModel = materialButton.getShapeAppearanceModel();
            this.OooOOoo.add(new OooO0OO(shapeAppearanceModel.OooOOo(), shapeAppearanceModel.OooOO0(), shapeAppearanceModel.OooOo00(), shapeAppearanceModel.OooOO0o()));
            materialButton.setEnabled(isEnabled());
            C1864jG.o000OOO(materialButton, new OooO0O0());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@InterfaceC1485da Canvas canvas) {
        OooOo0o();
        super.dispatchDraw(canvas);
    }

    @InterfaceC4558ooOOOoO
    public int getCheckedButtonId() {
        if (!this.OooOoO0 || this.OooOoo0.isEmpty()) {
            return -1;
        }
        return this.OooOoo0.iterator().next().intValue();
    }

    @InterfaceC1485da
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            int id = OooOO0(i).getId();
            if (this.OooOoo0.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.OooOo0o;
        return (numArr == null || i2 >= numArr.length) ? i2 : numArr[i2].intValue();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.OooOoOO;
        if (i != -1) {
            OooOo0O(Collections.singleton(Integer.valueOf(i)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2247o0000OOO.o000oooO(accessibilityNodeInfo).o0000oo0(C2247o0000OOO.OooO0o.OooO0oo(1, getVisibleButtonCount(), false, OooOOOO() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        OooOo();
        OooO0OO();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.OooOOoo.remove(iIndexOfChild);
        }
        OooOo();
        OooO0OO();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            OooOO0(i).setEnabled(z);
        }
    }

    public void setSelectionRequired(boolean z) {
        this.OooOoO = z;
    }

    public void setSingleSelection(@InterfaceC2770o0OOooO int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    public MaterialButtonToggleGroup(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o00oo0);
    }

    public void setSingleSelection(boolean z) {
        if (this.OooOoO0 != z) {
            this.OooOoO0 = z;
            OooO0oO();
        }
        OooOoO0();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = OooOooO;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOOoo = new ArrayList();
        this.OooOo00 = new C0378OooO0o0(this, null);
        this.OooOo0 = new LinkedHashSet<>();
        this.OooOo0O = new OooO00o();
        this.OooOo = false;
        this.OooOoo0 = new HashSet();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(getContext(), attributeSet, C1293ak.OooOOOO.oOO0oO00, i, i2, new int[0]);
        setSingleSelection(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOO0oO, false));
        this.OooOoOO = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oOO0oO0O, -1);
        this.OooOoO = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOO0oO0o, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOO0oO0, true));
        typedArrayOooOO0O.recycle();
        C1864jG.o000o0O(this, 1);
    }
}
