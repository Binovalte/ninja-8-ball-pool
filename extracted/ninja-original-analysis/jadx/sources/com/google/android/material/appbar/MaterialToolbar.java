package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.widget.Toolbar;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1952k5;
import com.ninja.engine.C3139oA;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3630oOOOoOOo;
import com.ninja.engine.C5144s5;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.Ry;

/* JADX INFO: loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    @InterfaceC0711Ka
    public Integer o00Oo0;
    public boolean o00Ooo;
    public boolean o00o0O;

    @InterfaceC0711Ka
    public ImageView.ScaleType o00ooo;

    @InterfaceC0711Ka
    public Boolean oo000o;
    public static final int o00oO0o = C1293ak.OooOOO.oO0oo0O;
    public static final ImageView.ScaleType[] o00oO0O = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    public MaterialToolbar(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC0711Ka
    private Drawable OoooooO(@InterfaceC0711Ka Drawable drawable) {
        if (drawable == null || this.o00Oo0 == null) {
            return drawable;
        }
        Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(drawable.mutate());
        C3603oOOOOoO.OooOOO(drawableOooOOo, this.o00Oo0.intValue());
        return drawableOooOOo;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void OooOoO(int i) {
        Menu menu = getMenu();
        boolean z = menu instanceof C0177OooO0o0;
        if (z) {
            ((C0177OooO0o0) menu).o00Oo0();
        }
        super.OooOoO(i);
        if (z) {
            ((C0177OooO0o0) menu).o00O0O();
        }
    }

    public final Pair<Integer, Integer> OoooOoo(@InterfaceC0711Ka TextView textView, @InterfaceC0711Ka TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    public void Ooooo00() {
        this.o00Oo0 = null;
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            C3603oOOOOoO.OooOOOO(C3603oOOOOoO.OooOOo(navigationIcon.mutate()), null);
            setNavigationIcon(navigationIcon);
        }
    }

    public final void Ooooo0o(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : C3630oOOOoOOo.OooO0oO(background);
        if (colorStateListValueOf != null) {
            C1851j5 c1851j5 = new C1851j5();
            c1851j5.o00o0O(colorStateListValueOf);
            c1851j5.OoooOoo(context);
            c1851j5.o00Ooo(C1864jG.OoooO(this));
            C1864jG.o000OoOo(this, c1851j5);
        }
    }

    public boolean OooooO0() {
        Boolean bool = this.oo000o;
        return bool != null && bool.booleanValue();
    }

    public boolean OooooOO() {
        return this.o00o0O;
    }

    public boolean OooooOo() {
        return this.o00Ooo;
    }

    public final void Oooooo() {
        if (this.o00Ooo || this.o00o0O) {
            TextView textViewOooO = C3139oA.OooO(this);
            TextView textViewOooO0oO = C3139oA.OooO0oO(this);
            if (textViewOooO == null && textViewOooO0oO == null) {
                return;
            }
            Pair<Integer, Integer> pairOoooOoo = OoooOoo(textViewOooO, textViewOooO0oO);
            if (this.o00Ooo && textViewOooO != null) {
                Oooooo0(textViewOooO, pairOoooOoo);
            }
            if (!this.o00o0O || textViewOooO0oO == null) {
                return;
            }
            Oooooo0(textViewOooO0oO, pairOoooOoo);
        }
    }

    public final void Oooooo0(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i += iMax;
            i2 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i, view.getTop(), i2, view.getBottom());
    }

    public final void Ooooooo() {
        ImageView imageViewOooO0Oo = C3139oA.OooO0Oo(this);
        if (imageViewOooO0Oo != null) {
            Boolean bool = this.oo000o;
            if (bool != null) {
                imageViewOooO0Oo.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.o00ooo;
            if (scaleType != null) {
                imageViewOooO0Oo.setScaleType(scaleType);
            }
        }
    }

    @InterfaceC0711Ka
    public ImageView.ScaleType getLogoScaleType() {
        return this.o00ooo;
    }

    @InterfaceC3158oO0000O
    @InterfaceC0711Ka
    public Integer getNavigationIconTint() {
        return this.o00Oo0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o0(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Oooooo();
        Ooooooo();
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public void setElevation(float f) {
        super.setElevation(f);
        C1952k5.OooO0Oo(this, f);
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.oo000o;
        if (bool == null || bool.booleanValue() != z) {
            this.oo000o = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(@InterfaceC1485da ImageView.ScaleType scaleType) {
        if (this.o00ooo != scaleType) {
            this.o00ooo = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@InterfaceC0711Ka Drawable drawable) {
        super.setNavigationIcon(OoooooO(drawable));
    }

    public void setNavigationIconTint(@InterfaceC3158oO0000O int i) {
        this.o00Oo0 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.o00o0O != z) {
            this.o00o0O = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.o00Ooo != z) {
            this.o00Ooo = z;
            requestLayout();
        }
    }

    public MaterialToolbar(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.oO0oOOOO);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = o00oO0o;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oOOOo0, i, i2, new int[0]);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOOOo0Oo)) {
            setNavigationIconTint(typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oOOOo0Oo, -1));
        }
        this.o00Ooo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOOOo0o, false);
        this.o00o0O = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOOOo0o0, false);
        int i3 = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oOOOo0OO, -1);
        if (i3 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = o00oO0O;
            if (i3 < scaleTypeArr.length) {
                this.o00ooo = scaleTypeArr[i3];
            }
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOOOo0O)) {
            this.oo000o = Boolean.valueOf(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOOOo0O, false));
        }
        typedArrayOooOO0O.recycle();
        Ooooo0o(context2);
    }
}
