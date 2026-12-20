package com.ninja.engine;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.o9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3136o9 extends C1011Ro implements InterfaceC4936p1 {
    public static final int OoooO0O = 1;

    @InterfaceC1485da
    public final C1459d9 OooOoO;
    public final C1528e9 OooOoOO;
    public final int OooOoo;
    public InterfaceC3137OooO0Oo OooOoo0;
    public final int[] OooOooO;
    public MenuInflater OooOooo;

    @InterfaceC5553yi
    public int Oooo0;
    public ViewTreeObserver.OnGlobalLayoutListener Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public final boolean Oooo0O0;

    @InterfaceC5553yi
    public final int Oooo0OO;
    public final C2162n5 Oooo0o;
    public final AbstractC1506dr Oooo0o0;
    public final C4995q1 Oooo0oO;
    public final C3639oOOOoo0O.InterfaceC3641OooO0o0 Oooo0oo;
    public static final int[] Oooo = {android.R.attr.state_checked};
    public static final int[] OoooO00 = {-16842910};
    public static final int OoooO0 = C1293ak.OooOOO.o0oooO0o;

    /* JADX INFO: renamed from: com.ninja.engine.o9$OooO00o */
    public class OooO00o extends C3639oOOOoo0O.AbstractC3643OooO0oo {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C3639oOOOoo0O.AbstractC3643OooO0oo, com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
        public void OooO00o(@InterfaceC1485da View view) {
            C3136o9 c3136o9 = C3136o9.this;
            if (view == c3136o9) {
                final C4995q1 c4995q1 = c3136o9.Oooo0oO;
                Objects.requireNonNull(c4995q1);
                view.post(new Runnable() { // from class: com.ninja.engine.n9
                    @Override // java.lang.Runnable
                    public final void run() {
                        c4995q1.OooO0o0();
                    }
                });
            }
        }

        @Override // com.ninja.engine.C3639oOOOoo0O.AbstractC3643OooO0oo, com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
        public void OooO0O0(@InterfaceC1485da View view) {
            C3136o9 c3136o9 = C3136o9.this;
            if (view == c3136o9) {
                c3136o9.Oooo0oO.OooO0o();
                C3136o9.this.OooOoO0();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o9$OooO0OO */
    public class OooO0OO implements ViewTreeObserver.OnGlobalLayoutListener {
        public OooO0OO() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            C3136o9 c3136o9 = C3136o9.this;
            c3136o9.getLocationOnScreen(c3136o9.OooOooO);
            boolean z = true;
            boolean z2 = C3136o9.this.OooOooO[1] == 0;
            C3136o9.this.OooOoOO.Oooo00O(z2);
            C3136o9 c3136o10 = C3136o9.this;
            c3136o10.setDrawTopInsetForeground(z2 && c3136o10.OooOo0o());
            C3136o9.this.setDrawLeftInsetForeground(C3136o9.this.OooOooO[0] == 0 || C3136o9.this.OooOooO[0] + C3136o9.this.getWidth() == 0);
            Activity activityOooO00o = C3292oO0O0oo0.OooO00o(C3136o9.this.getContext());
            if (activityOooO00o != null) {
                Rect rectOooO0O0 = ZJ.OooO0O0(activityOooO00o);
                boolean z3 = rectOooO0O0.height() - C3136o9.this.getHeight() == C3136o9.this.OooOooO[1];
                boolean z4 = Color.alpha(activityOooO00o.getWindow().getNavigationBarColor()) != 0;
                C3136o9 c3136o11 = C3136o9.this;
                c3136o11.setDrawBottomInsetForeground(z3 && z4 && c3136o11.OooOo0O());
                if (rectOooO0O0.width() != C3136o9.this.OooOooO[0] && rectOooO0O0.width() - C3136o9.this.getWidth() != C3136o9.this.OooOooO[0]) {
                    z = false;
                }
                C3136o9.this.setDrawRightInsetForeground(z);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o9$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC3137OooO0Oo {
        boolean OooO00o(@InterfaceC1485da MenuItem menuItem);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o9$OooO0o0, reason: case insensitive filesystem */
    public static class C3138OooO0o0 extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<C3138OooO0o0> CREATOR = new OooO00o();

        @InterfaceC0711Ka
        public Bundle OooOo0;

        /* JADX INFO: renamed from: com.ninja.engine.o9$OooO0o0$OooO00o */
        public class OooO00o implements Parcelable.ClassLoaderCreator<C3138OooO0o0> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC0711Ka
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C3138OooO0o0 createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new C3138OooO0o0(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C3138OooO0o0 createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                return new C3138OooO0o0(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public C3138OooO0o0[] newArray(int i) {
                return new C3138OooO0o0[i];
            }
        }

        public C3138OooO0o0(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = parcel.readBundle(classLoader);
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.OooOo0);
        }

        public C3138OooO0o0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public C3136o9(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC0711Ka
    private ColorStateList OooOOOO(int i) {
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
        int[] iArr = OoooO00;
        return new ColorStateList(new int[][]{iArr, Oooo, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListOooO00o.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    private MenuInflater getMenuInflater() {
        if (this.OooOooo == null) {
            this.OooOooo = new Pw(getContext());
        }
        return this.OooOooo;
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0OO() {
        Pair<C3639oOOOoo0O, C3639oOOOoo0O.OooO0o> pairOooOoo0 = OooOoo0();
        C3639oOOOoo0O c3639oOOOoo0O = (C3639oOOOoo0O) pairOooOoo0.first;
        C2667o0O0oOO0 c2667o0O0oOO0OooO0OO = this.Oooo0o.OooO0OO();
        if (c2667o0O0oOO0OooO0OO == null || Build.VERSION.SDK_INT < 34) {
            c3639oOOOoo0O.OooO0o(this);
            return;
        }
        this.Oooo0o.OooO0oo(c2667o0O0oOO0OooO0OO, ((C3639oOOOoo0O.OooO0o) pairOooOoo0.second).OooO00o, C3634oOOOoo.OooO0O0(c3639oOOOoo0O, this), C3634oOOOoo.OooO0OO(c3639oOOOoo0O));
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0o() {
        OooOoo0();
        this.Oooo0o.OooO0o();
        OooOoO0();
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0o0(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        this.Oooo0o.OooOO0o(c2667o0O0oOO0, ((C3639oOOOoo0O.OooO0o) OooOoo0().second).OooO00o);
        if (this.Oooo0O0) {
            this.Oooo0 = C2399o00O0oOo.OooO0OO(0, this.Oooo0OO, this.Oooo0o.OooO00o(c2667o0O0oOO0.OooO00o()));
            OooOoO(getWidth(), getHeight());
        }
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0oO(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        OooOoo0();
        this.Oooo0o.OooOO0(c2667o0O0oOO0);
    }

    @Override // com.ninja.engine.C1011Ro
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooO0oo(@InterfaceC1485da C2109mJ c2109mJ) {
        this.OooOoOO.OooOO0O(c2109mJ);
    }

    public void OooOOO(@InterfaceC1485da View view) {
        this.OooOoOO.OooO0OO(view);
    }

    @InterfaceC1485da
    public final Drawable OooOOOo(@InterfaceC1485da Sz sz) {
        return OooOOo0(sz, C1795i5.OooO0O0(getContext(), sz, C1293ak.OooOOOO.oOo0o00));
    }

    public View OooOOo(int i) {
        return this.OooOoOO.OooOOoo(i);
    }

    @InterfaceC1485da
    public final Drawable OooOOo0(@InterfaceC1485da Sz sz, @InterfaceC0711Ka ColorStateList colorStateList) {
        C1851j5 c1851j5 = new C1851j5(C0668Iq.OooO0O0(getContext(), sz.OooOo0(C1293ak.OooOOOO.oOo00O, 0), sz.OooOo0(C1293ak.OooOOOO.oOo00OO, 0)).OooOOO0());
        c1851j5.o00o0O(colorStateList);
        return new InsetDrawable((Drawable) c1851j5, sz.OooO0oO(C1293ak.OooOOOO.oOo00oO, 0), sz.OooO0oO(C1293ak.OooOOOO.oOo00oo, 0), sz.OooO0oO(C1293ak.OooOOOO.oOo00o, 0), sz.OooO0oO(C1293ak.OooOOOO.oOo00Oo, 0));
    }

    public final boolean OooOOoo(@InterfaceC1485da Sz sz) {
        return sz.OooOoo(C1293ak.OooOOOO.oOo00O) || sz.OooOoo(C1293ak.OooOOOO.oOo00OO);
    }

    public final /* synthetic */ void OooOo(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public void OooOo0(int i) {
        this.OooOoOO.Ooooo00(true);
        getMenuInflater().inflate(i, this.OooOoO);
        this.OooOoOO.Ooooo00(false);
        this.OooOoOO.OooO0Oo(false);
    }

    public View OooOo00(@O00O00OO int i) {
        return this.OooOoOO.OooOooO(i);
    }

    public boolean OooOo0O() {
        return this.Oooo00o;
    }

    public boolean OooOo0o() {
        return this.Oooo00O;
    }

    public final void OooOoO(@InterfaceC5553yi int i, @InterfaceC5553yi int i2) {
        if ((getParent() instanceof C3639oOOOoo0O) && (getLayoutParams() instanceof C3639oOOOoo0O.OooO0o)) {
            if ((this.Oooo0 > 0 || this.Oooo0O0) && (getBackground() instanceof C1851j5)) {
                boolean z = C4373oo0oo0oo.OooO0Oo(((C3639oOOOoo0O.OooO0o) getLayoutParams()).OooO00o, C1864jG.Ooooo0o(this)) == 3;
                C1851j5 c1851j5 = (C1851j5) getBackground();
                C0668Iq.OooO0O0 oooO0O0OooOOOO = c1851j5.getShapeAppearanceModel().OooOo0O().OooOOOO(this.Oooo0);
                if (z) {
                    oooO0O0OooOOOO.Oooo0OO(0.0f);
                    oooO0O0OooOOOO.OooOo(0.0f);
                } else {
                    oooO0O0OooOOOO.Oooo(0.0f);
                    oooO0O0OooOOOO.OooOoo(0.0f);
                }
                C0668Iq c0668IqOooOOO0 = oooO0O0OooOOOO.OooOOO0();
                c1851j5.setShapeAppearanceModel(c0668IqOooOOO0);
                this.Oooo0o0.OooO0oO(this, c0668IqOooOOO0);
                this.Oooo0o0.OooO0o(this, new RectF(0.0f, 0.0f, i, i2));
                this.Oooo0o0.OooO(this, true);
            }
        }
    }

    public final void OooOoO0() {
        if (!this.Oooo0O0 || this.Oooo0 == 0) {
            return;
        }
        this.Oooo0 = 0;
        OooOoO(getWidth(), getHeight());
    }

    public void OooOoOO(@InterfaceC1485da View view) {
        this.OooOoOO.Oooo000(view);
    }

    public final void OooOoo() {
        this.Oooo000 = new OooO0OO();
        getViewTreeObserver().addOnGlobalLayoutListener(this.Oooo000);
    }

    @InterfaceC2888o0o00O0o
    public final Pair<C3639oOOOoo0O, C3639oOOOoo0O.OooO0o> OooOoo0() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof C3639oOOOoo0O) && (layoutParams instanceof C3639oOOOoo0O.OooO0o)) {
            return new Pair<>((C3639oOOOoo0O) parent, (C3639oOOOoo0O.OooO0o) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@InterfaceC1485da Canvas canvas) {
        this.Oooo0o0.OooO0o0(canvas, new C2906o0o00ooO.OooO00o() { // from class: com.ninja.engine.m9
            @Override // com.ninja.engine.C2906o0o00ooO.OooO00o
            public final void OooO00o(Canvas canvas2) {
                this.OooO00o.OooOo(canvas2);
            }
        });
    }

    @PH
    public C2162n5 getBackHelper() {
        return this.Oooo0o;
    }

    @InterfaceC0711Ka
    public MenuItem getCheckedItem() {
        return this.OooOoOO.OooOOOO();
    }

    @InterfaceC5553yi
    public int getDividerInsetEnd() {
        return this.OooOoOO.OooOOOo();
    }

    @InterfaceC5553yi
    public int getDividerInsetStart() {
        return this.OooOoOO.OooOOo0();
    }

    public int getHeaderCount() {
        return this.OooOoOO.OooOOo();
    }

    @InterfaceC0711Ka
    public Drawable getItemBackground() {
        return this.OooOoOO.OooOo00();
    }

    @InterfaceC3525oOO0oO00
    public int getItemHorizontalPadding() {
        return this.OooOoOO.OooOo0();
    }

    @InterfaceC3525oOO0oO00
    public int getItemIconPadding() {
        return this.OooOoOO.OooOo0O();
    }

    @InterfaceC0711Ka
    public ColorStateList getItemIconTintList() {
        return this.OooOoOO.OooOoO0();
    }

    public int getItemMaxLines() {
        return this.OooOoOO.OooOo0o();
    }

    @InterfaceC0711Ka
    public ColorStateList getItemTextColor() {
        return this.OooOoOO.OooOo();
    }

    @InterfaceC5553yi
    public int getItemVerticalPadding() {
        return this.OooOoOO.OooOoO();
    }

    @InterfaceC1485da
    public Menu getMenu() {
        return this.OooOoO;
    }

    @InterfaceC5553yi
    public int getSubheaderInsetEnd() {
        return this.OooOoOO.OooOoOO();
    }

    @InterfaceC5553yi
    public int getSubheaderInsetStart() {
        return this.OooOoOO.OooOoo0();
    }

    @Override // com.ninja.engine.C1011Ro, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o0(this);
        ViewParent parent = getParent();
        if ((parent instanceof C3639oOOOoo0O) && this.Oooo0oO.OooO0O0()) {
            C3639oOOOoo0O c3639oOOOoo0O = (C3639oOOOoo0O) parent;
            c3639oOOOoo0O.Oooo0oo(this.Oooo0oo);
            c3639oOOOoo0O.OooO00o(this.Oooo0oo);
            if (c3639oOOOoo0O.OooOooO(this)) {
                this.Oooo0oO.OooO0o0();
            }
        }
    }

    @Override // com.ninja.engine.C1011Ro, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.Oooo000);
        ViewParent parent = getParent();
        if (parent instanceof C3639oOOOoo0O) {
            ((C3639oOOOoo0O) parent).Oooo0oo(this.Oooo0oo);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iMin;
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                iMin = this.OooOoo;
            }
            super.onMeasure(i, i2);
        }
        iMin = Math.min(View.MeasureSpec.getSize(i), this.OooOoo);
        i = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C3138OooO0o0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3138OooO0o0 c3138OooO0o0 = (C3138OooO0o0) parcelable;
        super.onRestoreInstanceState(c3138OooO0o0.OooO00o());
        this.OooOoO.o000oOoO(c3138OooO0o0.OooOo0);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C3138OooO0o0 c3138OooO0o0 = new C3138OooO0o0(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c3138OooO0o0.OooOo0 = bundle;
        this.OooOoO.OoooOOo(bundle);
        return c3138OooO0o0;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        OooOoO(i, i2);
    }

    public void setBottomInsetScrimEnabled(boolean z) {
        this.Oooo00o = z;
    }

    public void setCheckedItem(@InterfaceC4558ooOOOoO int i) {
        MenuItem menuItemFindItem = this.OooOoO.findItem(i);
        if (menuItemFindItem != null) {
            this.OooOoOO.Oooo00o((C0179OooO0oo) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(@InterfaceC5553yi int i) {
        this.OooOoOO.Oooo0(i);
    }

    public void setDividerInsetStart(@InterfaceC5553yi int i) {
        this.OooOoOO.Oooo0O0(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C1952k5.OooO0Oo(this, f);
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setForceCompatClippingEnabled(boolean z) {
        this.Oooo0o0.OooO0oo(this, z);
    }

    public void setItemBackground(@InterfaceC0711Ka Drawable drawable) {
        this.OooOoOO.Oooo0o0(drawable);
    }

    public void setItemBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        setItemBackground(C3284oO0O0oO.OooOO0o(getContext(), i));
    }

    public void setItemHorizontalPadding(@InterfaceC3525oOO0oO00 int i) {
        this.OooOoOO.Oooo0oO(i);
    }

    public void setItemHorizontalPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        this.OooOoOO.Oooo0oO(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconPadding(@InterfaceC3525oOO0oO00 int i) {
        this.OooOoOO.Oooo0oo(i);
    }

    public void setItemIconPaddingResource(int i) {
        this.OooOoOO.Oooo0oo(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconSize(@InterfaceC3525oOO0oO00 int i) {
        this.OooOoOO.Oooo(i);
    }

    public void setItemIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoOO.OoooO00(colorStateList);
    }

    public void setItemMaxLines(int i) {
        this.OooOoOO.OoooO0(i);
    }

    public void setItemTextAppearance(@InterfaceC5439ww int i) {
        this.OooOoOO.OoooO0O(i);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.OooOoOO.OoooO(z);
    }

    public void setItemTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoOO.OoooOO0(colorStateList);
    }

    public void setItemVerticalPadding(@InterfaceC5553yi int i) {
        this.OooOoOO.o000oOoO(i);
    }

    public void setItemVerticalPaddingResource(@InterfaceC3522oOO0o0oo int i) {
        this.OooOoOO.o000oOoO(getResources().getDimensionPixelSize(i));
    }

    public void setNavigationItemSelectedListener(@InterfaceC0711Ka InterfaceC3137OooO0Oo interfaceC3137OooO0Oo) {
        this.OooOoo0 = interfaceC3137OooO0Oo;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        C1528e9 c1528e9 = this.OooOoOO;
        if (c1528e9 != null) {
            c1528e9.OoooOOO(i);
        }
    }

    public void setSubheaderInsetEnd(@InterfaceC5553yi int i) {
        this.OooOoOO.OoooOo0(i);
    }

    public void setSubheaderInsetStart(@InterfaceC5553yi int i) {
        this.OooOoOO.OoooOoO(i);
    }

    public void setTopInsetScrimEnabled(boolean z) {
        this.Oooo00O = z;
    }

    public C3136o9(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0ooO000);
    }

    public void setCheckedItem(@InterfaceC1485da MenuItem menuItem) {
        MenuItem menuItemFindItem = this.OooOoO.findItem(menuItem.getItemId());
        if (menuItemFindItem == null) {
            throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
        }
        this.OooOoOO.Oooo00o((C0179OooO0oo) menuItemFindItem);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3136o9(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        int i4 = OoooO0;
        super(C5144s5.OooO0OO(context, attributeSet, i, i4), attributeSet, i);
        C1528e9 c1528e9 = new C1528e9();
        this.OooOoOO = c1528e9;
        this.OooOooO = new int[2];
        this.Oooo00O = true;
        this.Oooo00o = true;
        this.Oooo0 = 0;
        this.Oooo0o0 = AbstractC1506dr.OooO00o(this);
        this.Oooo0o = new C2162n5(this);
        this.Oooo0oO = new C4995q1(this);
        this.Oooo0oo = new OooO00o();
        Context context2 = getContext();
        C1459d9 c1459d9 = new C1459d9(context2);
        this.OooOoO = c1459d9;
        Sz szOooOO0o = Ry.OooOO0o(context2, attributeSet, C1293ak.OooOOOO.oOOooOoO, i, i4, new int[0]);
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOooo00)) {
            C1864jG.o000OoOo(this, szOooOO0o.OooO0oo(C1293ak.OooOOOO.oOOooo00));
        }
        int iOooO0oO = szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoooOO, 0);
        this.Oooo0 = iOooO0oO;
        this.Oooo0O0 = iOooO0oO == 0;
        this.Oooo0OO = getResources().getDimensionPixelSize(C1293ak.OooO0o.o0oOo0O0);
        Drawable background = getBackground();
        ColorStateList colorStateListOooO0oO = C3630oOOOoOOo.OooO0oO(background);
        if (background == null || colorStateListOooO0oO != null) {
            C1851j5 c1851j5 = new C1851j5(C0668Iq.OooO0o0(context2, attributeSet, i, i4).OooOOO0());
            if (colorStateListOooO0oO != null) {
                c1851j5.o00o0O(colorStateListOooO0oO);
            }
            c1851j5.OoooOoo(context2);
            C1864jG.o000OoOo(this, c1851j5);
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoooOo)) {
            setElevation(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoooOo, 0));
        }
        setFitsSystemWindows(szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOooo0, false));
        this.OooOoo = szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOooo0o, 0);
        ColorStateList colorStateListOooO0Oo = szOooOO0o.OooOoo(C1293ak.OooOOOO.oOoO0ooO) ? szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oOoO0ooO) : null;
        int iOooOo0 = szOooOO0o.OooOoo(C1293ak.OooOOOO.oOoOO000) ? szOooOO0o.OooOo0(C1293ak.OooOOOO.oOoOO000, 0) : 0;
        if (iOooOo0 == 0 && colorStateListOooO0Oo == null) {
            colorStateListOooO0Oo = OooOOOO(android.R.attr.textColorSecondary);
        }
        ColorStateList colorStateListOooO0Oo2 = szOooOO0o.OooOoo(C1293ak.OooOOOO.oOo000O) ? szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oOo000O) : OooOOOO(android.R.attr.textColorSecondary);
        int iOooOo1 = szOooOO0o.OooOoo(C1293ak.OooOOOO.oOo0) ? szOooOO0o.OooOo0(C1293ak.OooOOOO.oOo0, 0) : 0;
        boolean zOooO00o = szOooOO0o.OooO00o(C1293ak.OooOOOO.oOo0O000, true);
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOo000)) {
            setItemIconSize(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOo000, 0));
        }
        ColorStateList colorStateListOooO0Oo3 = szOooOO0o.OooOoo(C1293ak.OooOOOO.oOo0O00) ? szOooOO0o.OooO0Oo(C1293ak.OooOOOO.oOo0O00) : null;
        if (iOooOo1 == 0 && colorStateListOooO0Oo3 == null) {
            colorStateListOooO0Oo3 = OooOOOO(android.R.attr.textColorPrimary);
        }
        Drawable drawableOooO0oo = szOooOO0o.OooO0oo(C1293ak.OooOOOO.oOOoooo);
        if (drawableOooO0oo == null && OooOOoo(szOooOO0o)) {
            drawableOooO0oo = OooOOOo(szOooOO0o);
            ColorStateList colorStateListOooO0O0 = C1795i5.OooO0O0(context2, szOooOO0o, C1293ak.OooOOOO.oOo00O0);
            if (colorStateListOooO0O0 != null) {
                c1528e9.Oooo0o(new RippleDrawable(C5184sn.OooO0o0(colorStateListOooO0O0), null, OooOOo0(szOooOO0o, null)));
            }
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOooooO)) {
            i2 = 0;
            setItemHorizontalPadding(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOooooO, 0));
        } else {
            i2 = 0;
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOo0O00O)) {
            setItemVerticalPadding(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOo0O00O, i2));
        }
        setDividerInsetStart(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoooO, i2));
        setDividerInsetEnd(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOOoooO0, i2));
        setSubheaderInsetStart(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOoO, i2));
        setSubheaderInsetEnd(szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOoO0ooo, i2));
        setTopInsetScrimEnabled(szOooOO0o.OooO00o(C1293ak.OooOOOO.oOoOO00, this.Oooo00O));
        setBottomInsetScrimEnabled(szOooOO0o.OooO00o(C1293ak.OooOOOO.oOOooo, this.Oooo00o));
        int iOooO0oO2 = szOooOO0o.OooO0oO(C1293ak.OooOOOO.oOo0000, i2);
        setItemMaxLines(szOooOO0o.OooOOOO(C1293ak.OooOOOO.oOo000o, 1));
        c1459d9.OoooOo0(new OooO0O0());
        c1528e9.Oooo0OO(1);
        c1528e9.OooO(context2, c1459d9);
        if (iOooOo0 != 0) {
            c1528e9.OoooOoo(iOooOo0);
        }
        c1528e9.OoooOOo(colorStateListOooO0Oo);
        c1528e9.OoooO00(colorStateListOooO0Oo2);
        c1528e9.OoooOOO(getOverScrollMode());
        if (iOooOo1 != 0) {
            c1528e9.OoooO0O(iOooOo1);
        }
        c1528e9.OoooO(zOooO00o);
        c1528e9.OoooOO0(colorStateListOooO0Oo3);
        c1528e9.Oooo0o0(drawableOooO0oo);
        c1528e9.Oooo0oo(iOooO0oO2);
        c1459d9.OooO0O0(c1528e9);
        addView((View) c1528e9.OooOOO0(this));
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOo0oO0o)) {
            i3 = 0;
            OooOo0(szOooOO0o.OooOo0(C1293ak.OooOOOO.oOo0oO0o, 0));
        } else {
            i3 = 0;
        }
        if (szOooOO0o.OooOoo(C1293ak.OooOOOO.oOOoooo0)) {
            OooOo00(szOooOO0o.OooOo0(C1293ak.OooOOOO.oOOoooo0, i3));
        }
        szOooOO0o.Oooo0();
        OooOoo();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o9$OooO0O0 */
    public class OooO0O0 implements C0177OooO0o0.OooO00o {
        public OooO0O0() {
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public boolean OooO00o(C0177OooO0o0 c0177OooO0o0, MenuItem menuItem) {
            InterfaceC3137OooO0Oo interfaceC3137OooO0Oo = C3136o9.this.OooOoo0;
            return interfaceC3137OooO0Oo != null && interfaceC3137OooO0Oo.OooO00o(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public void OooO0O0(C0177OooO0o0 c0177OooO0o0) {
        }
    }
}
