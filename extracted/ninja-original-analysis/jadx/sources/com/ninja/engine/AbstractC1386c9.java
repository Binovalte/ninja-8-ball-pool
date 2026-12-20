package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0177OooO0o0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.c9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1386c9 extends FrameLayout {
    public static final int OooOoO = 0;
    public static final int OooOoO0 = -1;
    public static final int OooOoOO = 1;
    public static final int OooOoo = 1;
    public static final int OooOoo0 = 2;

    @InterfaceC1485da
    public final Z8 OooOOoo;
    public OooO0OO OooOo;

    @InterfaceC1485da
    public final C1324b9 OooOo0;

    @InterfaceC1485da
    public final AbstractC1261a9 OooOo00;
    public MenuInflater OooOo0O;
    public InterfaceC1387OooO0Oo OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.c9$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.c9$OooO0OO */
    public interface OooO0OO {
        void OooO00o(@InterfaceC1485da MenuItem menuItem);
    }

    /* JADX INFO: renamed from: com.ninja.engine.c9$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC1387OooO0Oo {
        boolean OooO00o(@InterfaceC1485da MenuItem menuItem);
    }

    /* JADX INFO: renamed from: com.ninja.engine.c9$OooO0o0, reason: case insensitive filesystem */
    public static class C1388OooO0o0 extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<C1388OooO0o0> CREATOR = new OooO00o();

        @InterfaceC0711Ka
        public Bundle OooOo0;

        /* JADX INFO: renamed from: com.ninja.engine.c9$OooO0o0$OooO00o */
        public class OooO00o implements Parcelable.ClassLoaderCreator<C1388OooO0o0> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC0711Ka
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C1388OooO0o0 createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new C1388OooO0o0(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C1388OooO0o0 createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                return new C1388OooO0o0(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public C1388OooO0o0[] newArray(int i) {
                return new C1388OooO0o0[i];
            }
        }

        public C1388OooO0o0(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            OooO0O0(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        public final void OooO0O0(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            this.OooOo0 = parcel.readBundle(classLoader);
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.OooOo0);
        }

        public C1388OooO0o0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public AbstractC1386c9(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        C1324b9 c1324b9 = new C1324b9();
        this.OooOo0 = c1324b9;
        Context context2 = getContext();
        Sz szOooOO0o = Ry.OooOO0o(context2, attributeSet, C1293ak.OooOOOO.oOOoOoo0, i, i2, C1293ak.OooOOOO.oOOoo0oO, C1293ak.OooOOOO.oOOoo0Oo);
        Z8 z8 = new Z8(context2, getClass(), getMaxItemCount());
        this.OooOOoo = z8;
        AbstractC1261a9 abstractC1261a9OooO0OO = OooO0OO(context2);
        this.OooOo00 = abstractC1261a9OooO0OO;
        c1324b9.OooO0OO(abstractC1261a9OooO0OO);
        c1324b9.OooO00o(1);
        abstractC1261a9OooO0OO.setPresenter(c1324b9);
        z8.OooO0O0(c1324b9);
        c1324b9.OooO(getContext(), z8);
        abstractC1261a9OooO0OO.setIconTintList(szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoo0) ? szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oOOoo0) : abstractC1261a9OooO0OO.OooO0Oo(android.R.attr.textColorSecondary));
        setItemIconSize(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoo00o, getResources().getDimensionPixelSize(C1293ak.OooO0o.oO0OO)));
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoo0oO)) {
            setItemTextAppearanceInactive(szOooOO0o.OooOo0(C1293ak.OooOOOO.oOOoo0oO, 0));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoo0Oo)) {
            setItemTextAppearanceActive(szOooOO0o.OooOo0(C1293ak.OooOOOO.oOOoo0Oo, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOoo0o, true));
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoo0oo)) {
            setItemTextColor(szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oOOoo0oo));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListOooO0oO = C3630oOOOoOOo.OooO0oO(background);
        if (background == null || colorStateListOooO0oO != null) {
            C1851j5 c1851j5 = new C1851j5(C0668Iq.OooO0o0(context2, attributeSet, i, i2).OooOOO0());
            if (colorStateListOooO0oO != null) {
                c1851j5.o00o0O(colorStateListOooO0oO);
            }
            c1851j5.OoooOoo(context2);
            C1864jG.o000OoOo(this, c1851j5);
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoo0O)) {
            setItemPaddingTop(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoo0O, 0));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoo0O0)) {
            setItemPaddingBottom(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoo0O0, 0));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoOoo)) {
            setActiveIndicatorLabelPadding(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoOoo, 0));
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoo000)) {
            setElevation(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoo000, 0));
        }
        C3603oOOOOoO.OooOOOO(getBackground().mutate(), C1795i5.OooO0O0(context2, szOooOO0o, C1293ak.OooOOOO.oOOoOooO));
        setLabelVisibilityMode(szOooOO0o.OooOOOo(C1293ak.OooOOOO.oOOoo, -1));
        int iOooOo0 = szOooOO0o.OooOo0(C1293ak.OooOOOO.oOOoo00O, 0);
        if (iOooOo0 != 0) {
            abstractC1261a9OooO0OO.setItemBackgroundRes(iOooOo0);
        } else {
            setItemRippleColor(C1795i5.OooO0O0(context2, szOooOO0o, C1293ak.OooOOOO.oOOoo0OO));
        }
        int iOooOo1 = szOooOO0o.OooOo0(C1293ak.OooOOOO.oOOoo00, 0);
        if (iOooOo1 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iOooOo1, C1293ak.OooOOOO.oOOoOo0O);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOOoOo, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOOoOo0o, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1293ak.OooOOOO.oOOoOoO, 0));
            setItemActiveIndicatorColor(C1795i5.OooO00o(context2, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOOoOoO0));
            setItemActiveIndicatorShapeAppearance(C0668Iq.OooO0O0(context2, typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOOoOoOo, 0), 0).OooOOO0());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOooO00)) {
            OooO0o(szOooOO0o.OooOo0(C1293ak.OooOOOO.oOOooO00, 0));
        }
        szOooOO0o.Oooo0();
        addView(abstractC1261a9OooO0OO);
        z8.OoooOo0(new OooO00o());
    }

    private MenuInflater getMenuInflater() {
        if (this.OooOo0O == null) {
            this.OooOo0O = new Pw(getContext());
        }
        return this.OooOo0O;
    }

    public void OooO(int i, @InterfaceC0711Ka View.OnTouchListener onTouchListener) {
        this.OooOo00.OooOOo0(i, onTouchListener);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public abstract AbstractC1261a9 OooO0OO(@InterfaceC1485da Context context);

    @InterfaceC0711Ka
    public C2676o0O0oo00 OooO0Oo(int i) {
        return this.OooOo00.OooO(i);
    }

    public void OooO0o(int i) {
        this.OooOo0.OooOO0O(true);
        getMenuInflater().inflate(i, this.OooOOoo);
        this.OooOo0.OooOO0O(false);
        this.OooOo0.OooO0Oo(true);
    }

    @InterfaceC1485da
    public C2676o0O0oo00 OooO0o0(int i) {
        return this.OooOo00.OooOO0(i);
    }

    public boolean OooO0oO() {
        return this.OooOo00.getItemActiveIndicatorEnabled();
    }

    public void OooO0oo(int i) {
        this.OooOo00.OooOOO(i);
    }

    @InterfaceC5553yi
    public int getActiveIndicatorLabelPadding() {
        return this.OooOo00.getActiveIndicatorLabelPadding();
    }

    @InterfaceC0711Ka
    public ColorStateList getItemActiveIndicatorColor() {
        return this.OooOo00.getItemActiveIndicatorColor();
    }

    @InterfaceC5553yi
    public int getItemActiveIndicatorHeight() {
        return this.OooOo00.getItemActiveIndicatorHeight();
    }

    @InterfaceC5553yi
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.OooOo00.getItemActiveIndicatorMarginHorizontal();
    }

    @InterfaceC0711Ka
    public C0668Iq getItemActiveIndicatorShapeAppearance() {
        return this.OooOo00.getItemActiveIndicatorShapeAppearance();
    }

    @InterfaceC5553yi
    public int getItemActiveIndicatorWidth() {
        return this.OooOo00.getItemActiveIndicatorWidth();
    }

    @InterfaceC0711Ka
    public Drawable getItemBackground() {
        return this.OooOo00.getItemBackground();
    }

    @InterfaceC3612oOOOo00
    @Deprecated
    public int getItemBackgroundResource() {
        return this.OooOo00.getItemBackgroundRes();
    }

    @InterfaceC3525oOO0oO00
    public int getItemIconSize() {
        return this.OooOo00.getItemIconSize();
    }

    @InterfaceC0711Ka
    public ColorStateList getItemIconTintList() {
        return this.OooOo00.getIconTintList();
    }

    @InterfaceC5553yi
    public int getItemPaddingBottom() {
        return this.OooOo00.getItemPaddingBottom();
    }

    @InterfaceC5553yi
    public int getItemPaddingTop() {
        return this.OooOo00.getItemPaddingTop();
    }

    @InterfaceC0711Ka
    public ColorStateList getItemRippleColor() {
        return this.OooOo00.getItemRippleColor();
    }

    @InterfaceC5439ww
    public int getItemTextAppearanceActive() {
        return this.OooOo00.getItemTextAppearanceActive();
    }

    @InterfaceC5439ww
    public int getItemTextAppearanceInactive() {
        return this.OooOo00.getItemTextAppearanceInactive();
    }

    @InterfaceC0711Ka
    public ColorStateList getItemTextColor() {
        return this.OooOo00.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.OooOo00.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    @InterfaceC1485da
    public Menu getMenu() {
        return this.OooOOoo;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public androidx.appcompat.view.menu.OooOO0O getMenuView() {
        return this.OooOo00;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public C1324b9 getPresenter() {
        return this.OooOo0;
    }

    @InterfaceC4558ooOOOoO
    public int getSelectedItemId() {
        return this.OooOo00.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o0(this);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@InterfaceC0711Ka Parcelable parcelable) {
        if (!(parcelable instanceof C1388OooO0o0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1388OooO0o0 c1388OooO0o0 = (C1388OooO0o0) parcelable;
        super.onRestoreInstanceState(c1388OooO0o0.OooO00o());
        this.OooOOoo.o000oOoO(c1388OooO0o0.OooOo0);
    }

    @Override // android.view.View
    @InterfaceC1485da
    public Parcelable onSaveInstanceState() {
        C1388OooO0o0 c1388OooO0o0 = new C1388OooO0o0(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c1388OooO0o0.OooOo0 = bundle;
        this.OooOOoo.OoooOOo(bundle);
        return c1388OooO0o0;
    }

    public void setActiveIndicatorLabelPadding(@InterfaceC5553yi int i) {
        this.OooOo00.setActiveIndicatorLabelPadding(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C1952k5.OooO0Oo(this, f);
    }

    public void setItemActiveIndicatorColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo00.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.OooOo00.setItemActiveIndicatorEnabled(z);
    }

    public void setItemActiveIndicatorHeight(@InterfaceC5553yi int i) {
        this.OooOo00.setItemActiveIndicatorHeight(i);
    }

    public void setItemActiveIndicatorMarginHorizontal(@InterfaceC5553yi int i) {
        this.OooOo00.setItemActiveIndicatorMarginHorizontal(i);
    }

    public void setItemActiveIndicatorShapeAppearance(@InterfaceC0711Ka C0668Iq c0668Iq) {
        this.OooOo00.setItemActiveIndicatorShapeAppearance(c0668Iq);
    }

    public void setItemActiveIndicatorWidth(@InterfaceC5553yi int i) {
        this.OooOo00.setItemActiveIndicatorWidth(i);
    }

    public void setItemBackground(@InterfaceC0711Ka Drawable drawable) {
        this.OooOo00.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        this.OooOo00.setItemBackgroundRes(i);
    }

    public void setItemIconSize(@InterfaceC3525oOO0oO00 int i) {
        this.OooOo00.setItemIconSize(i);
    }

    public void setItemIconSizeRes(@InterfaceC3522oOO0o0oo int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo00.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(@InterfaceC5553yi int i) {
        this.OooOo00.setItemPaddingBottom(i);
    }

    public void setItemPaddingTop(@InterfaceC5553yi int i) {
        this.OooOo00.setItemPaddingTop(i);
    }

    public void setItemRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo00.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(@InterfaceC5439ww int i) {
        this.OooOo00.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.OooOo00.setItemTextAppearanceActiveBoldEnabled(z);
    }

    public void setItemTextAppearanceInactive(@InterfaceC5439ww int i) {
        this.OooOo00.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo00.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.OooOo00.getLabelVisibilityMode() != i) {
            this.OooOo00.setLabelVisibilityMode(i);
            this.OooOo0.OooO0Oo(false);
        }
    }

    public void setOnItemReselectedListener(@InterfaceC0711Ka OooO0OO oooO0OO) {
        this.OooOo = oooO0OO;
    }

    public void setOnItemSelectedListener(@InterfaceC0711Ka InterfaceC1387OooO0Oo interfaceC1387OooO0Oo) {
        this.OooOo0o = interfaceC1387OooO0Oo;
    }

    public void setSelectedItemId(@InterfaceC4558ooOOOoO int i) {
        MenuItem menuItemFindItem = this.OooOOoo.findItem(i);
        if (menuItemFindItem == null || this.OooOOoo.OoooO00(menuItemFindItem, this.OooOo0, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    /* JADX INFO: renamed from: com.ninja.engine.c9$OooO00o */
    public class OooO00o implements C0177OooO0o0.OooO00o {
        public OooO00o() {
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public boolean OooO00o(C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
            if (AbstractC1386c9.this.OooOo == null || menuItem.getItemId() != AbstractC1386c9.this.getSelectedItemId()) {
                return (AbstractC1386c9.this.OooOo0o == null || AbstractC1386c9.this.OooOo0o.OooO00o(menuItem)) ? false : true;
            }
            AbstractC1386c9.this.OooOo.OooO00o(menuItem);
            return true;
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public void OooO0O0(C0177OooO0o0 c0177OooO0o0) {
        }
    }
}
