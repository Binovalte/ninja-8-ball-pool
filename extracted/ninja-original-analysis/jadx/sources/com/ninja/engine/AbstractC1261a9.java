package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;
import java.util.HashSet;

/* JADX INFO: renamed from: com.ninja.engine.a9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public abstract class AbstractC1261a9 extends ViewGroup implements androidx.appcompat.view.menu.OooOO0O {
    public static final int OoooOOo = 5;
    public static final int OoooOo0 = -1;
    public static final int[] OoooOoO = {android.R.attr.state_checked};
    public static final int[] OoooOoo = {-16842910};

    @InterfaceC0711Ka
    public final C5455xB OooOOoo;

    @InterfaceC0711Ka
    public Y8[] OooOo;
    public final C0447Ag.OooO00o<Y8> OooOo0;

    @InterfaceC1485da
    public final View.OnClickListener OooOo00;

    @InterfaceC1485da
    public final SparseArray<View.OnTouchListener> OooOo0O;
    public int OooOo0o;
    public int OooOoO;
    public int OooOoO0;

    @InterfaceC0711Ka
    public ColorStateList OooOoOO;
    public ColorStateList OooOoo;

    @InterfaceC3525oOO0oO00
    public int OooOoo0;

    @InterfaceC0711Ka
    public final ColorStateList OooOooO;

    @InterfaceC5439ww
    public int OooOooo;
    public int Oooo;

    @InterfaceC0711Ka
    public ColorStateList Oooo0;

    @InterfaceC5439ww
    public int Oooo000;
    public boolean Oooo00O;
    public Drawable Oooo00o;
    public int Oooo0O0;

    @InterfaceC1485da
    public final SparseArray<C2676o0O0oo00> Oooo0OO;
    public int Oooo0o;
    public int Oooo0o0;
    public int Oooo0oO;
    public boolean Oooo0oo;
    public boolean OoooO;
    public int OoooO0;
    public int OoooO00;
    public C0668Iq OoooO0O;
    public ColorStateList OoooOO0;
    public C0177OooO0o0 OoooOOO;
    public C1324b9 o000oOoO;

    /* JADX INFO: renamed from: com.ninja.engine.a9$OooO00o */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0179OooO0oo itemData = ((Y8) view).getItemData();
            if (AbstractC1261a9.this.OoooOOO.OoooO00(itemData, AbstractC1261a9.this.o000oOoO, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public AbstractC1261a9(@InterfaceC1485da Context context) {
        super(context);
        this.OooOo0 = new C0447Ag.OooO0OO(5);
        this.OooOo0O = new SparseArray<>(5);
        this.OooOoO0 = 0;
        this.OooOoO = 0;
        this.Oooo0OO = new SparseArray<>(5);
        this.Oooo0o0 = -1;
        this.Oooo0o = -1;
        this.Oooo0oO = -1;
        this.OoooO = false;
        this.OooOooO = OooO0Oo(android.R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.OooOOoo = null;
        } else {
            C2623o0O0O0O c2623o0O0O0O = new C2623o0O0O0O();
            this.OooOOoo = c2623o0O0O0O;
            c2623o0O0O0O.o0000ooO(0);
            c2623o0O0O0O.o00000Oo(C5333v7.OooO0o(getContext(), C1293ak.OooO0OO.o0oo00O0, getResources().getInteger(C1293ak.OooO.Oooo0o)));
            c2623o0O0O0O.o0000Ooo(C5333v7.OooO0oO(getContext(), C1293ak.OooO0OO.o0oo0O, C2399o00O0oOo.OooO0O0));
            c2623o0O0O0O.o0000OO(new Jy());
        }
        this.OooOo00 = new OooO00o();
        C1864jG.o000o0O(this, 1);
    }

    private Y8 getNewItem() {
        Y8 y8OooO0O0 = this.OooOo0.OooO0O0();
        return y8OooO0O0 == null ? OooO0oO(getContext()) : y8OooO0O0;
    }

    private void setBadgeIfNeeded(@InterfaceC1485da Y8 y8) {
        C2676o0O0oo00 c2676o0O0oo00;
        int id = y8.getId();
        if (OooOOO0(id) && (c2676o0O0oo00 = this.Oooo0OO.get(id)) != null) {
            y8.setBadge(c2676o0O0oo00);
        }
    }

    @InterfaceC0711Ka
    public C2676o0O0oo00 OooO(int i) {
        return this.Oooo0OO.get(i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void OooO0OO() {
        removeAllViews();
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                if (y8 != null) {
                    this.OooOo0.OooO00o(y8);
                    y8.OooOO0();
                }
            }
        }
        if (this.OoooOOO.size() == 0) {
            this.OooOoO0 = 0;
            this.OooOoO = 0;
            this.OooOo = null;
            return;
        }
        OooOOOO();
        this.OooOo = new Y8[this.OoooOOO.size()];
        boolean zOooOO0o = OooOO0o(this.OooOo0o, this.OoooOOO.Oooo00o().size());
        for (int i = 0; i < this.OoooOOO.size(); i++) {
            this.o000oOoO.OooOO0O(true);
            this.OoooOOO.getItem(i).setCheckable(true);
            this.o000oOoO.OooOO0O(false);
            Y8 newItem = getNewItem();
            this.OooOo[i] = newItem;
            newItem.setIconTintList(this.OooOoOO);
            newItem.setIconSize(this.OooOoo0);
            newItem.setTextColor(this.OooOooO);
            newItem.setTextAppearanceInactive(this.OooOooo);
            newItem.setTextAppearanceActive(this.Oooo000);
            newItem.setTextAppearanceActiveBoldEnabled(this.Oooo00O);
            newItem.setTextColor(this.OooOoo);
            int i2 = this.Oooo0o0;
            if (i2 != -1) {
                newItem.setItemPaddingTop(i2);
            }
            int i3 = this.Oooo0o;
            if (i3 != -1) {
                newItem.setItemPaddingBottom(i3);
            }
            int i4 = this.Oooo0oO;
            if (i4 != -1) {
                newItem.setActiveIndicatorLabelPadding(i4);
            }
            newItem.setActiveIndicatorWidth(this.Oooo);
            newItem.setActiveIndicatorHeight(this.OoooO00);
            newItem.setActiveIndicatorMarginHorizontal(this.OoooO0);
            newItem.setActiveIndicatorDrawable(OooO0o());
            newItem.setActiveIndicatorResizeable(this.OoooO);
            newItem.setActiveIndicatorEnabled(this.Oooo0oo);
            Drawable drawable = this.Oooo00o;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.Oooo0O0);
            }
            newItem.setItemRippleColor(this.Oooo0);
            newItem.setShifting(zOooOO0o);
            newItem.setLabelVisibilityMode(this.OooOo0o);
            C0179OooO0oo c0179OooO0oo = (C0179OooO0oo) this.OoooOOO.getItem(i);
            newItem.OooO0oO(c0179OooO0oo, 0);
            newItem.setItemPosition(i);
            int itemId = c0179OooO0oo.getItemId();
            newItem.setOnTouchListener(this.OooOo0O.get(itemId));
            newItem.setOnClickListener(this.OooOo00);
            int i5 = this.OooOoO0;
            if (i5 != 0 && itemId == i5) {
                this.OooOoO = i;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.OoooOOO.size() - 1, this.OooOoO);
        this.OooOoO = iMin;
        this.OoooOOO.getItem(iMin).setChecked(true);
    }

    @InterfaceC0711Ka
    public ColorStateList OooO0Oo(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListOooO00o = C2503o00o0o0O.OooO00o(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C5554yj.OooO0O0.o00000OO, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateListOooO00o.getDefaultColor();
        int[] iArr = OoooOoo;
        return new ColorStateList(new int[][]{iArr, OoooOoO, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListOooO00o.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    @InterfaceC0711Ka
    public final Drawable OooO0o() {
        if (this.OoooO0O == null || this.OoooOO0 == null) {
            return null;
        }
        C1851j5 c1851j5 = new C1851j5(this.OoooO0O);
        c1851j5.o00o0O(this.OoooOO0);
        return c1851j5;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O
    public void OooO0o0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        this.OoooOOO = c0177OooO0o0;
    }

    @InterfaceC1485da
    public abstract Y8 OooO0oO(@InterfaceC1485da Context context);

    @InterfaceC0711Ka
    public Y8 OooO0oo(int i) {
        OooOo00(i);
        Y8[] y8Arr = this.OooOo;
        if (y8Arr == null) {
            return null;
        }
        for (Y8 y8 : y8Arr) {
            if (y8.getId() == i) {
                return y8;
            }
        }
        return null;
    }

    public C2676o0O0oo00 OooOO0(int i) {
        OooOo00(i);
        C2676o0O0oo00 c2676o0O0oo00OooO0o = this.Oooo0OO.get(i);
        if (c2676o0O0oo00OooO0o == null) {
            c2676o0O0oo00OooO0o = C2676o0O0oo00.OooO0o(getContext());
            this.Oooo0OO.put(i, c2676o0O0oo00OooO0o);
        }
        Y8 y8OooO0oo = OooO0oo(i);
        if (y8OooO0oo != null) {
            y8OooO0oo.setBadge(c2676o0O0oo00OooO0o);
        }
        return c2676o0O0oo00OooO0o;
    }

    public boolean OooOO0O() {
        return this.OoooO;
    }

    public boolean OooOO0o(int i, int i2) {
        if (i == -1) {
            if (i2 <= 3) {
                return false;
            }
        } else if (i != 0) {
            return false;
        }
        return true;
    }

    public void OooOOO(int i) {
        OooOo00(i);
        Y8 y8OooO0oo = OooO0oo(i);
        if (y8OooO0oo != null) {
            y8OooO0oo.OooOOo();
        }
        this.Oooo0OO.put(i, null);
    }

    public final boolean OooOOO0(int i) {
        return i != -1;
    }

    public final void OooOOOO() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.OoooOOO.size(); i++) {
            hashSet.add(Integer.valueOf(this.OoooOOO.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.Oooo0OO.size(); i2++) {
            int iKeyAt = this.Oooo0OO.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.Oooo0OO.delete(iKeyAt);
            }
        }
    }

    public void OooOOOo(SparseArray<C2676o0O0oo00> sparseArray) {
        for (int i = 0; i < sparseArray.size(); i++) {
            int iKeyAt = sparseArray.keyAt(i);
            if (this.Oooo0OO.indexOfKey(iKeyAt) < 0) {
                this.Oooo0OO.append(iKeyAt, sparseArray.get(iKeyAt));
            }
        }
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                C2676o0O0oo00 c2676o0O0oo00 = this.Oooo0OO.get(y8.getId());
                if (c2676o0O0oo00 != null) {
                    y8.setBadge(c2676o0O0oo00);
                }
            }
        }
    }

    public void OooOOo(int i) {
        int size = this.OoooOOO.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.OoooOOO.getItem(i2);
            if (i == item.getItemId()) {
                this.OooOoO0 = i;
                this.OooOoO = i2;
                item.setChecked(true);
                return;
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void OooOOo0(int i, @InterfaceC0711Ka View.OnTouchListener onTouchListener) {
        SparseArray<View.OnTouchListener> sparseArray = this.OooOo0O;
        if (onTouchListener == null) {
            sparseArray.remove(i);
        } else {
            sparseArray.put(i, onTouchListener);
        }
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                if (y8.getItemData().getItemId() == i) {
                    y8.setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public void OooOOoo() {
        C5455xB c5455xB;
        C0177OooO0o0 c0177OooO0o0 = this.OoooOOO;
        if (c0177OooO0o0 == null || this.OooOo == null) {
            return;
        }
        int size = c0177OooO0o0.size();
        if (size != this.OooOo.length) {
            OooO0OO();
            return;
        }
        int i = this.OooOoO0;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.OoooOOO.getItem(i2);
            if (item.isChecked()) {
                this.OooOoO0 = item.getItemId();
                this.OooOoO = i2;
            }
        }
        if (i != this.OooOoO0 && (c5455xB = this.OooOOoo) != null) {
            C5070rB.OooO0O0(this, c5455xB);
        }
        boolean zOooOO0o = OooOO0o(this.OooOo0o, this.OoooOOO.Oooo00o().size());
        for (int i3 = 0; i3 < size; i3++) {
            this.o000oOoO.OooOO0O(true);
            this.OooOo[i3].setLabelVisibilityMode(this.OooOo0o);
            this.OooOo[i3].setShifting(zOooOO0o);
            this.OooOo[i3].OooO0oO((C0179OooO0oo) this.OoooOOO.getItem(i3), 0);
            this.o000oOoO.OooOO0O(false);
        }
    }

    public final void OooOo00(int i) {
        if (OooOOO0(i)) {
            return;
        }
        throw new IllegalArgumentException(i + " is not a valid view id");
    }

    @InterfaceC5553yi
    public int getActiveIndicatorLabelPadding() {
        return this.Oooo0oO;
    }

    public SparseArray<C2676o0O0oo00> getBadgeDrawables() {
        return this.Oooo0OO;
    }

    @InterfaceC0711Ka
    public ColorStateList getIconTintList() {
        return this.OooOoOO;
    }

    @InterfaceC0711Ka
    public ColorStateList getItemActiveIndicatorColor() {
        return this.OoooOO0;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.Oooo0oo;
    }

    @InterfaceC5553yi
    public int getItemActiveIndicatorHeight() {
        return this.OoooO00;
    }

    @InterfaceC5553yi
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.OoooO0;
    }

    @InterfaceC0711Ka
    public C0668Iq getItemActiveIndicatorShapeAppearance() {
        return this.OoooO0O;
    }

    @InterfaceC5553yi
    public int getItemActiveIndicatorWidth() {
        return this.Oooo;
    }

    @InterfaceC0711Ka
    public Drawable getItemBackground() {
        Y8[] y8Arr = this.OooOo;
        return (y8Arr == null || y8Arr.length <= 0) ? this.Oooo00o : y8Arr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.Oooo0O0;
    }

    @InterfaceC3525oOO0oO00
    public int getItemIconSize() {
        return this.OooOoo0;
    }

    @InterfaceC5553yi
    public int getItemPaddingBottom() {
        return this.Oooo0o;
    }

    @InterfaceC5553yi
    public int getItemPaddingTop() {
        return this.Oooo0o0;
    }

    @InterfaceC0711Ka
    public ColorStateList getItemRippleColor() {
        return this.Oooo0;
    }

    @InterfaceC5439ww
    public int getItemTextAppearanceActive() {
        return this.Oooo000;
    }

    @InterfaceC5439ww
    public int getItemTextAppearanceInactive() {
        return this.OooOooo;
    }

    @InterfaceC0711Ka
    public ColorStateList getItemTextColor() {
        return this.OooOoo;
    }

    public int getLabelVisibilityMode() {
        return this.OooOo0o;
    }

    @InterfaceC0711Ka
    public C0177OooO0o0 getMenu() {
        return this.OoooOOO;
    }

    public int getSelectedItemId() {
        return this.OooOoO0;
    }

    public int getSelectedItemPosition() {
        return this.OooOoO;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O
    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2247o0000OOO.o000oooO(accessibilityNodeInfo).o0000oo0(C2247o0000OOO.OooO0o.OooO0oo(1, this.OoooOOO.Oooo00o().size(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(@InterfaceC5553yi int i) {
        this.Oooo0oO = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setActiveIndicatorLabelPadding(i);
            }
        }
    }

    public void setIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoOO = colorStateList;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OoooOO0 = colorStateList;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setActiveIndicatorDrawable(OooO0o());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.Oooo0oo = z;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setActiveIndicatorEnabled(z);
            }
        }
    }

    public void setItemActiveIndicatorHeight(@InterfaceC5553yi int i) {
        this.OoooO00 = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setActiveIndicatorHeight(i);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(@InterfaceC5553yi int i) {
        this.OoooO0 = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setActiveIndicatorMarginHorizontal(i);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
        this.OoooO = z;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setActiveIndicatorResizeable(z);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(@InterfaceC0711Ka C0668Iq c0668Iq) {
        this.OoooO0O = c0668Iq;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setActiveIndicatorDrawable(OooO0o());
            }
        }
    }

    public void setItemActiveIndicatorWidth(@InterfaceC5553yi int i) {
        this.Oooo = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setActiveIndicatorWidth(i);
            }
        }
    }

    public void setItemBackground(@InterfaceC0711Ka Drawable drawable) {
        this.Oooo00o = drawable;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.Oooo0O0 = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setItemBackground(i);
            }
        }
    }

    public void setItemIconSize(@InterfaceC3525oOO0oO00 int i) {
        this.OooOoo0 = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setIconSize(i);
            }
        }
    }

    public void setItemPaddingBottom(@InterfaceC5553yi int i) {
        this.Oooo0o = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setItemPaddingBottom(i);
            }
        }
    }

    public void setItemPaddingTop(@InterfaceC5553yi int i) {
        this.Oooo0o0 = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setItemPaddingTop(i);
            }
        }
    }

    public void setItemRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.Oooo0 = colorStateList;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(@InterfaceC5439ww int i) {
        this.Oooo000 = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.OooOoo;
                if (colorStateList != null) {
                    y8.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.Oooo00O = z;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setTextAppearanceActiveBoldEnabled(z);
            }
        }
    }

    public void setItemTextAppearanceInactive(@InterfaceC5439ww int i) {
        this.OooOooo = i;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.OooOoo;
                if (colorStateList != null) {
                    y8.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo = colorStateList;
        Y8[] y8Arr = this.OooOo;
        if (y8Arr != null) {
            for (Y8 y8 : y8Arr) {
                y8.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.OooOo0o = i;
    }

    public void setPresenter(@InterfaceC1485da C1324b9 c1324b9) {
        this.o000oOoO = c1324b9;
    }
}
