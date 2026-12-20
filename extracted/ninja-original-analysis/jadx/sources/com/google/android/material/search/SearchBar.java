package com.google.android.material.search;

import android.R;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.C0441Aa;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C0920OoooOoO;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1952k5;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C3139oA;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C5144s5;
import com.ninja.engine.H1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC1953k6;
import com.ninja.engine.InterfaceC2888o0o00O0o;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3522oOO0o0oo;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.Ny;
import com.ninja.engine.Q0;
import com.ninja.engine.Ry;

/* JADX INFO: loaded from: classes.dex */
public class SearchBar extends Toolbar {
    public static final int o000000 = 53;
    public static final String o000000O = "http://schemas.android.com/apk/res-auto";
    public static final int o000OOo = C1293ak.OooOOO.oO00oO0o;
    public final TextView o00Oo0;
    public final boolean o00Ooo;
    public final boolean o00o0O;
    public final boolean o00oO0O;
    public final boolean o00oO0o;
    public final com.google.android.material.search.OooO00o o00ooo;
    public final C0920OoooOoO.InterfaceC0922OooO0o0 o0O0O00;
    public C1851j5 o0OO00O;
    public int o0OOO0o;
    public boolean o0Oo0oo;

    @InterfaceC0711Ka
    public View o0ooOO0;

    @InterfaceC0711Ka
    public Integer o0ooOOo;

    @InterfaceC0711Ka
    public Drawable o0ooOoO;
    public final Drawable oo000o;

    @InterfaceC0711Ka
    public final AccessibilityManager oo0o0Oo;

    public class OooO00o implements View.OnAttachStateChangeListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C0920OoooOoO.OooO0O0(SearchBar.this.oo0o0Oo, SearchBar.this.o0O0O00);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C0920OoooOoO.OooO0oo(SearchBar.this.oo0o0Oo, SearchBar.this.o0O0O00);
        }
    }

    public static abstract class OooO0O0 {
        public void OooO00o() {
        }

        public void OooO0O0() {
        }
    }

    public static class OooO0OO extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooO0OO> CREATOR = new OooO00o();
        public String OooOo0;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooO0OO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO0OO createFromParcel(Parcel parcel) {
                return new OooO0OO(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO0OO createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new OooO0OO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooO0OO[] newArray(int i) {
                return new OooO0OO[i];
            }
        }

        public OooO0OO(Parcel parcel) {
            this(parcel, null);
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.OooOo0);
        }

        public OooO0OO(Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = parcel.readString();
        }

        public OooO0OO(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        public boolean OooOoO;

        public ScrollingViewBehavior() {
            this.OooOoO = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public boolean OooOOOo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da View view, @InterfaceC1485da View view2) {
            boolean zOooOOOo = super.OooOOOo(coordinatorLayout, view, view2);
            if (!this.OooOoO && (view2 instanceof AppBarLayout)) {
                this.OooOoO = true;
                Ooooooo((AppBarLayout) view2);
            }
            return zOooOOOo;
        }

        @Override // com.ninja.engine.AbstractC4435ooO0O0O0
        public boolean OooooOO() {
            return true;
        }

        public final void Ooooooo(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            if (Build.VERSION.SDK_INT == 21) {
                appBarLayout.setOutlineProvider(null);
            } else {
                appBarLayout.setTargetElevation(0.0f);
            }
        }

        public ScrollingViewBehavior(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooOoO = false;
        }
    }

    public SearchBar(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC0711Ka
    private Drawable o0O0O00(@InterfaceC0711Ka Drawable drawable) {
        int iOooO0Oo;
        if (!this.o00oO0o || drawable == null) {
            return drawable;
        }
        Integer num = this.o0ooOOo;
        if (num != null) {
            iOooO0Oo = num.intValue();
        } else {
            iOooO0Oo = H1.OooO0Oo(this, drawable == this.oo000o ? C1293ak.OooO0OO.o00OOooO : C1293ak.OooO0OO.o00OOOoO);
        }
        Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(drawable.mutate());
        C3603oOOOOoO.OooOOO(drawableOooOOo, iOooO0Oo);
        return drawableOooOOo;
    }

    private void setNavigationIconDecorative(boolean z) {
        ImageButton imageButtonOooO0o0 = C3139oA.OooO0o0(this);
        if (imageButtonOooO0o0 == null) {
            return;
        }
        imageButtonOooO0o0.setClickable(!z);
        imageButtonOooO0o0.setFocusable(!z);
        Drawable background = imageButtonOooO0o0.getBackground();
        if (background != null) {
            this.o0ooOoO = background;
        }
        imageButtonOooO0o0.setBackgroundDrawable(z ? null : this.o0ooOoO);
        o00000O0();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void OooOoO(@InterfaceC1953k6 int i) {
        Menu menu = getMenu();
        boolean z = menu instanceof C0177OooO0o0;
        if (z) {
            ((C0177OooO0o0) menu).o00Oo0();
        }
        super.OooOoO(i);
        this.o0OOO0o = i;
        if (z) {
            ((C0177OooO0o0) menu).o00O0O();
        }
    }

    public void OooooOO(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        this.o00ooo.OooO0oo(animatorListenerAdapter);
    }

    public void OooooOo(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        this.o00ooo.OooO(animatorListenerAdapter);
    }

    public void Oooooo() {
        this.o00Oo0.setText("");
    }

    public void Oooooo0(@InterfaceC1485da OooO0O0 oooO0O0) {
        this.o00ooo.OooOO0(oooO0O0);
    }

    @InterfaceC2888o0o00O0o
    public boolean OoooooO(@InterfaceC1485da View view) {
        return Ooooooo(view, null);
    }

    @InterfaceC2888o0o00O0o
    public boolean Ooooooo(@InterfaceC1485da View view, @InterfaceC0711Ka AppBarLayout appBarLayout) {
        return o0OoOo0(view, appBarLayout, false);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.o00Ooo && this.o0ooOO0 == null && !(view instanceof ActionMenuView)) {
            this.o0ooOO0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i, layoutParams);
    }

    @InterfaceC0711Ka
    public View getCenterView() {
        return this.o0ooOO0;
    }

    public float getCompatElevation() {
        C1851j5 c1851j5 = this.o0OO00O;
        return c1851j5 != null ? c1851j5.OooOoO0() : C1864jG.OoooO(this);
    }

    public float getCornerSize() {
        return this.o0OO00O.OoooO();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC3522oOO0o0oo
    public int getDefaultMarginVerticalResource() {
        return C1293ak.OooO0o.o0OO00OO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC3612oOOOo00
    public int getDefaultNavigationIconResource() {
        return C1293ak.C1296OooO0oO.o0000o;
    }

    @InterfaceC0711Ka
    public CharSequence getHint() {
        return this.o00Oo0.getHint();
    }

    public int getMenuResId() {
        return this.o0OOO0o;
    }

    @InterfaceC3158oO0000O
    public int getStrokeColor() {
        return this.o0OO00O.Oooo0oo().getDefaultColor();
    }

    @InterfaceC3525oOO0oO00
    public float getStrokeWidth() {
        return this.o0OO00O.OoooO0();
    }

    @InterfaceC1485da
    public CharSequence getText() {
        return this.o00Oo0.getText();
    }

    @InterfaceC1485da
    public TextView getTextView() {
        return this.o00Oo0;
    }

    public final void o00000() {
        if (this.o00o0O && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C1293ak.OooO0o.oo0ooO);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = ooOO(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = ooOO(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = ooOO(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = ooOO(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    public boolean o000000(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        return this.o00ooo.OooOooO(animatorListenerAdapter);
    }

    public boolean o000000O(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        return this.o00ooo.OooOooo(animatorListenerAdapter);
    }

    public boolean o000000o(@InterfaceC1485da OooO0O0 oooO0O0) {
        return this.o00ooo.Oooo000(oooO0O0);
    }

    public final void o00000O() {
        if (getLayoutParams() instanceof AppBarLayout.C0359OooO0o0) {
            AppBarLayout.C0359OooO0o0 c0359OooO0o0 = (AppBarLayout.C0359OooO0o0) getLayoutParams();
            if (this.o0Oo0oo) {
                if (c0359OooO0o0.OooO0OO() == 0) {
                    c0359OooO0o0.OooO0oo(53);
                }
            } else if (c0359OooO0o0.OooO0OO() == 53) {
                c0359OooO0o0.OooO0oo(0);
            }
        }
    }

    public final void o00000O0() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z = getLayoutDirection() == 1;
        ImageButton imageButtonOooO0o0 = C3139oA.OooO0o0(this);
        if (imageButtonOooO0o0 == null || !imageButtonOooO0o0.isClickable()) {
            width = 0;
        } else {
            width = z ? getWidth() - imageButtonOooO0o0.getLeft() : imageButtonOooO0o0.getRight();
        }
        ActionMenuView actionMenuViewOooO0O0 = C3139oA.OooO0O0(this);
        if (actionMenuViewOooO0O0 != null) {
            right = z ? actionMenuViewOooO0O0.getRight() : getWidth() - actionMenuViewOooO0O0.getLeft();
        }
        float f = -(z ? right : width);
        if (!z) {
            width = right;
        }
        setHandwritingBoundsOffsets(f, 0.0f, -width, 0.0f);
    }

    public final void o00000OO() {
        AccessibilityManager accessibilityManager = this.oo0o0Oo;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && this.oo0o0Oo.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new OooO00o());
        }
    }

    public void o00000Oo() {
        post(new Runnable() { // from class: com.ninja.engine.Xo
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o0Oo0oo();
            }
        });
    }

    public void o00000o0() {
        this.o00ooo.Oooo0OO(this);
    }

    public final void o0000Ooo(@InterfaceC0711Ka AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", C0441Aa.OooO0o0) != null) {
            throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
            throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
        }
    }

    public final void o000OOo(int i, int i2) {
        View view = this.o0ooOO0;
        if (view != null) {
            view.measure(i, i2);
        }
    }

    @InterfaceC2888o0o00O0o
    public boolean o00O0O(@InterfaceC1485da View view) {
        return o00Oo0(view, null);
    }

    @InterfaceC2888o0o00O0o
    public boolean o00Oo0(@InterfaceC1485da View view, @InterfaceC0711Ka AppBarLayout appBarLayout) {
        return o00Ooo(view, appBarLayout, false);
    }

    @InterfaceC2888o0o00O0o
    public boolean o00Ooo(@InterfaceC1485da View view, @InterfaceC0711Ka AppBarLayout appBarLayout, boolean z) {
        if ((view.getVisibility() == 0 || o0ooOOo()) && !o00oO0O()) {
            return false;
        }
        this.o00ooo.Oooo0(this, view, appBarLayout, z);
        return true;
    }

    public final ColorStateList o00o0O(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[0]};
        int iOooOOoo = H1.OooOOoo(i, i2);
        return new ColorStateList(iArr, new int[]{iOooOOoo, iOooOOoo, i});
    }

    public boolean o00oO0O() {
        return this.o00ooo.OooOo();
    }

    public final void o00oO0o(@InterfaceC5439ww int i, String str, String str2) {
        if (i != -1) {
            Ny.OooOooO(this.o00Oo0, i);
        }
        setText(str);
        setHint(str2);
        if (getNavigationIcon() == null) {
            Q0.OooO0oo((ViewGroup.MarginLayoutParams) this.o00Oo0.getLayoutParams(), getResources().getDimensionPixelSize(C1293ak.OooO0o.o0OO00o0));
        }
    }

    public final void o00ooo(C0668Iq c0668Iq, @InterfaceC3158oO0000O int i, float f, float f2, @InterfaceC3158oO0000O int i2) {
        C1851j5 c1851j5 = new C1851j5(c0668Iq);
        this.o0OO00O = c1851j5;
        c1851j5.OoooOoo(getContext());
        this.o0OO00O.o00Ooo(f);
        if (f2 >= 0.0f) {
            this.o0OO00O.o000000O(f2, i2);
        }
        int iOooO0Oo = H1.OooO0Oo(this, C1293ak.OooO0OO.o00OO0OO);
        this.o0OO00O.o00o0O(ColorStateList.valueOf(i));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iOooO0Oo);
        C1851j5 c1851j6 = this.o0OO00O;
        C1864jG.o000OoOo(this, new RippleDrawable(colorStateListValueOf, c1851j6, c1851j6));
    }

    public final void o0OO00O() {
        View view = this.o0ooOO0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i = measuredWidth2 + measuredWidth;
        int measuredHeight = this.o0ooOO0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        oo0o0Oo(this.o0ooOO0, measuredWidth2, measuredHeight2, i, measuredHeight2 + measuredHeight);
    }

    public final /* synthetic */ void o0OOO0o(boolean z) {
        setFocusableInTouchMode(z);
    }

    public final /* synthetic */ void o0Oo0oo() {
        this.o00ooo.Oooo0O0(this);
    }

    @InterfaceC2888o0o00O0o
    public boolean o0OoOo0(@InterfaceC1485da View view, @InterfaceC0711Ka AppBarLayout appBarLayout, boolean z) {
        if ((view.getVisibility() != 0 || o00oO0O()) && !o0ooOOo()) {
            return false;
        }
        this.o00ooo.Oooo00o(this, view, appBarLayout, z);
        return true;
    }

    public boolean o0ooOO0() {
        return this.o0Oo0oo;
    }

    public boolean o0ooOOo() {
        return this.o00ooo.OooOoO0();
    }

    public boolean o0ooOoO() {
        return this.o00ooo.OooOoO();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o(this, this.o0OO00O);
        o00000();
        o00000O();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        int i = Build.VERSION.SDK_INT;
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (i >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        o0OO00O();
        o00000O0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        o000OOo(i, i2);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof OooO0OO)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooO0OO oooO0OO = (OooO0OO) parcelable;
        super.onRestoreInstanceState(oooO0OO.OooO00o());
        setText(oooO0OO.OooOo0);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @InterfaceC1485da
    public Parcelable onSaveInstanceState() {
        OooO0OO oooO0OO = new OooO0OO(super.onSaveInstanceState());
        CharSequence text = getText();
        oooO0OO.OooOo0 = text == null ? null : text.toString();
        return oooO0OO;
    }

    public final void oo000o() {
        setNavigationIcon(getNavigationIcon() == null ? this.oo000o : getNavigationIcon());
        setNavigationIconDecorative(true);
    }

    public final void oo0o0Oo(View view, int i, int i2, int i3, int i4) {
        if (C1864jG.Ooooo0o(this) == 1) {
            view.layout(getMeasuredWidth() - i3, i2, getMeasuredWidth() - i, i4);
        } else {
            view.layout(i, i2, i3, i4);
        }
    }

    public final int ooOO(int i, int i2) {
        return i == 0 ? i2 : i;
    }

    public void setCenterView(@InterfaceC0711Ka View view) {
        View view2 = this.o0ooOO0;
        if (view2 != null) {
            removeView(view2);
            this.o0ooOO0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z) {
        this.o0Oo0oo = z;
        o00000O();
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public void setElevation(float f) {
        super.setElevation(f);
        C1851j5 c1851j5 = this.o0OO00O;
        if (c1851j5 != null) {
            c1851j5.o00Ooo(f);
        }
    }

    public void setHint(@InterfaceC1513dw int i) {
        this.o00Oo0.setHint(i);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@InterfaceC0711Ka Drawable drawable) {
        super.setNavigationIcon(o0O0O00(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.o00oO0O) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z) {
        this.o00ooo.Oooo00O(z);
    }

    public void setStrokeColor(@InterfaceC3158oO0000O int i) {
        if (getStrokeColor() != i) {
            this.o0OO00O.o00000(ColorStateList.valueOf(i));
        }
    }

    public void setStrokeWidth(@InterfaceC3525oOO0oO00 float f) {
        if (getStrokeWidth() != f) {
            this.o0OO00O.o00000OO(f);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(@InterfaceC1513dw int i) {
        this.o00Oo0.setText(i);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public SearchBar(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0OOOo);
    }

    public void setHint(@InterfaceC0711Ka CharSequence charSequence) {
        this.o00Oo0.setHint(charSequence);
    }

    public void setText(@InterfaceC0711Ka CharSequence charSequence) {
        this.o00Oo0.setText(charSequence);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBar(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = o000OOo;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.o0OOO0o = -1;
        this.o0O0O00 = new C0920OoooOoO.InterfaceC0922OooO0o0() { // from class: com.ninja.engine.Yo
            @Override // com.ninja.engine.C0920OoooOoO.InterfaceC0922OooO0o0
            public final void onTouchExplorationStateChanged(boolean z) {
                this.OooO00o.o0OOO0o(z);
            }
        };
        Context context2 = getContext();
        o0000Ooo(attributeSet);
        this.oo000o = C2503o00o0o0O.OooO0O0(context2, getDefaultNavigationIconResource());
        this.o00ooo = new com.google.android.material.search.OooO00o();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oOoOoOO0, i, i2, new int[0]);
        C0668Iq c0668IqOooOOO0 = C0668Iq.OooO0o0(context2, attributeSet, i, i2).OooOOO0();
        int color = typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oOoOoOo, 0);
        float dimension = typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.ooOOO0oO, 0.0f);
        this.o00o0O = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOooOOoo, true);
        this.o0Oo0oo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoOoOoo, true);
        boolean z = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoOoo00, false);
        this.o00oO0O = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOooo0oO, false);
        this.o00oO0o = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoOoo0o, true);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOoOoo0)) {
            this.o0ooOOo = Integer.valueOf(typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oOoOoo0, -1));
        }
        int resourceId = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oOoOoOO, -1);
        String string = typedArrayOooOO0O.getString(C1293ak.OooOOOO.oOoOoOOo);
        String string2 = typedArrayOooOO0O.getString(C1293ak.OooOOOO.oOoOoOo0);
        float dimension2 = typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.oOooo0O0, -1.0f);
        int color2 = typedArrayOooOO0O.getColor(C1293ak.OooOOOO.ooOOO0O0, 0);
        typedArrayOooOO0O.recycle();
        if (!z) {
            oo000o();
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(C1293ak.OooOO0O.o0000oo, this);
        this.o00Ooo = true;
        this.o00Oo0 = (TextView) findViewById(C1293ak.C1297OooO0oo.o00Oo0Oo);
        C1864jG.o000o00O(this, dimension);
        o00oO0o(resourceId, string, string2);
        o00ooo(c0668IqOooOOO0, color, dimension, dimension2, color2);
        this.oo0o0Oo = (AccessibilityManager) getContext().getSystemService("accessibility");
        o00000OO();
    }
}
