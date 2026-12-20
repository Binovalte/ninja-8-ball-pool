package com.ninja.engine;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2158n1 extends C2421o00OOOOo {
    public static final int OooOooo = 15;
    public static final String Oooo000 = "SwitchAccess";

    @InterfaceC0711Ka
    public final AccessibilityManager OooOo;

    @InterfaceC1485da
    public final O0OO0OO OooOo0o;

    @O00O00OO
    public final int OooOoO;

    @InterfaceC1485da
    public final Rect OooOoO0;
    public final float OooOoOO;
    public int OooOoo;

    @InterfaceC0711Ka
    public ColorStateList OooOoo0;

    @InterfaceC0711Ka
    public ColorStateList OooOooO;

    /* JADX INFO: renamed from: com.ninja.engine.n1$OooO00o */
    public class OooO00o implements AdapterView.OnItemClickListener {
        public OooO00o() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C2158n1 c2158n1 = C2158n1.this;
            C2158n1.this.OooOO0o(i < 0 ? c2158n1.OooOo0o.OooOoo() : c2158n1.getAdapter().getItem(i));
            AdapterView.OnItemClickListener onItemClickListener = C2158n1.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i < 0) {
                    view = C2158n1.this.OooOo0o.Oooo000();
                    i = C2158n1.this.OooOo0o.OooOooo();
                    j = C2158n1.this.OooOo0o.OooOooO();
                }
                onItemClickListener.onItemClick(C2158n1.this.OooOo0o.OooOO0O(), view, i, j);
            }
            C2158n1.this.OooOo0o.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.n1$OooO0O0 */
    public class OooO0O0<T> extends ArrayAdapter<String> {

        @InterfaceC0711Ka
        public ColorStateList OooOOoo;

        @InterfaceC0711Ka
        public ColorStateList OooOo00;

        public OooO0O0(Context context, @InterfaceC1485da int i, String[] strArr) {
            super(context, i, strArr);
            OooO0o();
        }

        @InterfaceC0711Ka
        public final ColorStateList OooO00o() {
            if (!OooO0OO() || !OooO0Oo()) {
                return null;
            }
            int[] iArr = {android.R.attr.state_hovered, -16842919};
            int[] iArr2 = {android.R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{H1.OooOOoo(C2158n1.this.OooOoo, C2158n1.this.OooOooO.getColorForState(iArr2, 0)), H1.OooOOoo(C2158n1.this.OooOoo, C2158n1.this.OooOooO.getColorForState(iArr, 0)), C2158n1.this.OooOoo});
        }

        @InterfaceC0711Ka
        public final Drawable OooO0O0() {
            if (!OooO0OO()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(C2158n1.this.OooOoo);
            if (this.OooOo00 == null) {
                return colorDrawable;
            }
            C3603oOOOOoO.OooOOOO(colorDrawable, this.OooOOoo);
            return new RippleDrawable(this.OooOo00, colorDrawable, null);
        }

        public final boolean OooO0OO() {
            return C2158n1.this.OooOoo != 0;
        }

        public final boolean OooO0Oo() {
            return C2158n1.this.OooOooO != null;
        }

        public void OooO0o() {
            this.OooOo00 = OooO0o0();
            this.OooOOoo = OooO00o();
        }

        public final ColorStateList OooO0o0() {
            if (!OooO0Oo()) {
                return null;
            }
            int[] iArr = {android.R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{C2158n1.this.OooOooO.getColorForState(iArr, 0), 0});
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, @InterfaceC0711Ka View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                C1864jG.o000OoOo(textView, C2158n1.this.getText().toString().contentEquals(textView.getText()) ? OooO0O0() : null);
            }
            return view2;
        }
    }

    public C2158n1(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public final boolean OooO() {
        AccessibilityManager accessibilityManager = this.OooOo;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    @InterfaceC0711Ka
    public final TextInputLayout OooO0o() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public final boolean OooO0oO() {
        return OooO() || OooO0oo();
    }

    public final boolean OooO0oo() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.OooOo;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.OooOo.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains(Oooo000)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int OooOO0() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutOooO0o = OooO0o();
        int i = 0;
        if (adapter == null || textInputLayoutOooO0o == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.OooOo0o.OooOooo()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutOooO0o);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableOooO = this.OooOo0o.OooO();
        if (drawableOooO != null) {
            drawableOooO.getPadding(this.OooOoO0);
            Rect rect = this.OooOoO0;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutOooO0o.getEndIconView().getMeasuredWidth();
    }

    public final void OooOO0O() {
        TextInputLayout textInputLayoutOooO0o = OooO0o();
        if (textInputLayoutOooO0o != null) {
            textInputLayoutOooO0o.o00000o0();
        }
    }

    public final <T extends ListAdapter & Filterable> void OooOO0o(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (OooO0oO()) {
            this.OooOo0o.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    @InterfaceC0711Ka
    public ColorStateList getDropDownBackgroundTintList() {
        return this.OooOoo0;
    }

    @Override // android.widget.TextView
    @InterfaceC0711Ka
    public CharSequence getHint() {
        TextInputLayout textInputLayoutOooO0o = OooO0o();
        return (textInputLayoutOooO0o == null || !textInputLayoutOooO0o.Ooooo0o()) ? super.getHint() : textInputLayoutOooO0o.getHint();
    }

    public float getPopupElevation() {
        return this.OooOoOO;
    }

    public int getSimpleItemSelectedColor() {
        return this.OooOoo;
    }

    @InterfaceC0711Ka
    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.OooOooO;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutOooO0o = OooO0o();
        if (textInputLayoutOooO0o != null && textInputLayoutOooO0o.Ooooo0o() && super.getHint() == null && C5510y0.OooO0Oo()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.OooOo0o.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), OooOO0()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (OooO0oO()) {
            return;
        }
        super.onWindowFocusChanged(z);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(@InterfaceC0711Ka T t) {
        super.setAdapter(t);
        this.OooOo0o.OooOOo0(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        O0OO0OO o0oo0oo = this.OooOo0o;
        if (o0oo0oo != null) {
            o0oo0oo.OooO0O0(drawable);
        }
    }

    public void setDropDownBackgroundTint(@InterfaceC3158oO0000O int i) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i));
    }

    public void setDropDownBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo0 = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C1851j5) {
            ((C1851j5) dropDownBackground).o00o0O(this.OooOoo0);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(@InterfaceC0711Ka AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.OooOo0o.Oooooo0(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i) {
        super.setRawInputType(i);
        OooOO0O();
    }

    public void setSimpleItemSelectedColor(int i) {
        this.OooOoo = i;
        if (getAdapter() instanceof OooO0O0) {
            ((OooO0O0) getAdapter()).OooO0o();
        }
    }

    public void setSimpleItemSelectedRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOooO = colorStateList;
        if (getAdapter() instanceof OooO0O0) {
            ((OooO0O0) getAdapter()).OooO0o();
        }
    }

    public void setSimpleItems(@InterfaceC2575o00oooo int i) {
        setSimpleItems(getResources().getStringArray(i));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (OooO0oO()) {
            this.OooOo0o.OooO00o();
        } else {
            super.showDropDown();
        }
    }

    public C2158n1(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.OooooOo);
    }

    public void setSimpleItems(@InterfaceC1485da String[] strArr) {
        setAdapter(new OooO0O0(getContext(), this.OooOoO, strArr));
    }

    public C2158n1(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(C5144s5.OooO0OO(context, attributeSet, i, 0), attributeSet, i);
        this.OooOoO0 = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oOO0O0OO, i, C1293ak.OooOOO.o0oOoOo, new int[0]);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOO0O0Oo) && typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oOO0O0Oo, 0) == 0) {
            setKeyListener(null);
        }
        this.OooOoO = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oOO0O0oo, C1293ak.OooOO0O.o00oO0O);
        this.OooOoOO = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.oOO0O0o0, C1293ak.OooO0o.o0o00OOO);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOO0O0o)) {
            this.OooOoo0 = ColorStateList.valueOf(typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oOO0O0o, 0));
        }
        this.OooOoo = typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oOO0O, 0);
        this.OooOooO = C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oOO0OO0);
        this.OooOo = (AccessibilityManager) context2.getSystemService("accessibility");
        O0OO0OO o0oo0oo = new O0OO0OO(context2);
        this.OooOo0o = o0oo0oo;
        o0oo0oo.OooooO0(true);
        o0oo0oo.OoooO0O(this);
        o0oo0oo.OoooOoo(2);
        o0oo0oo.OooOOo0(getAdapter());
        o0oo0oo.OooooOo(new OooO00o());
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOO0OO0O)) {
            setSimpleItems(typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oOO0OO0O, 0));
        }
        typedArrayOooOO0O.recycle();
    }
}
