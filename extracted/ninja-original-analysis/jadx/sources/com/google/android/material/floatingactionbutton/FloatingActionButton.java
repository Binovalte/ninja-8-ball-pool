package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2480o00o0000;
import com.ninja.engine.C2487o00o00oO;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3870oOoOo000;
import com.ninja.engine.C3886oOoOoOOo;
import com.ninja.engine.C4062oo000o0;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5146s7;
import com.ninja.engine.FA;
import com.ninja.engine.InterfaceC0635Hq;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1436cr;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2405o00OO000;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3522oOO0o0oo;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC3865oOoOOooO;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.NH;
import com.ninja.engine.PH;
import com.ninja.engine.Ry;
import com.ninja.engine.Tz;
import com.ninja.engine.Xz;
import com.ninja.engine.oOO0OO0O;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends NH implements Tz, Xz, InterfaceC3865oOoOOooO, InterfaceC1436cr, CoordinatorLayout.OooO0O0 {
    public static final int Oooo = 0;
    public static final String Oooo0O0 = "FloatingActionButton";
    public static final String Oooo0OO = "expandableWidgetHelper";
    public static final int Oooo0o = 1;
    public static final int Oooo0o0 = C1293ak.OooOOO.o0oooO0;
    public static final int Oooo0oO = 0;
    public static final int Oooo0oo = -1;
    public static final int OoooO00 = 470;

    @InterfaceC0711Ka
    public ColorStateList OooOo;

    @InterfaceC0711Ka
    public PorterDuff.Mode OooOo0;

    @InterfaceC0711Ka
    public ColorStateList OooOo00;

    @InterfaceC0711Ka
    public ColorStateList OooOo0O;

    @InterfaceC0711Ka
    public PorterDuff.Mode OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;
    public int OooOoo;
    public int OooOoo0;
    public boolean OooOooO;
    public final Rect OooOooo;
    public com.google.android.material.floatingactionbutton.OooO00o Oooo0;
    public final Rect Oooo000;

    @InterfaceC1485da
    public final C2487o00o00oO Oooo00O;

    @InterfaceC1485da
    public final C3870oOoOo000 Oooo00o;

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.OooO0OO<T> {
        public static final boolean OooOo0O = true;
        public Rect OooOOoo;
        public boolean OooOo0;
        public OooO0O0 OooOo00;

        public BaseBehavior() {
            this.OooOo0 = true;
        }

        private static boolean Oooo(@InterfaceC1485da View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0223OooO0oO) {
                return ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0o() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public void OooOOOO(@InterfaceC1485da CoordinatorLayout.C0223OooO0oO c0223OooO0oO) {
            if (c0223OooO0oO.OooO0oo == 0) {
                c0223OooO0oO.OooO0oo = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: Oooo0oO, reason: merged with bridge method [inline-methods] */
        public boolean OooO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da FloatingActionButton floatingActionButton, @InterfaceC1485da Rect rect) {
            Rect rect2 = floatingActionButton.OooOooo;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        public boolean Oooo0oo() {
            return this.OooOo0;
        }

        public void OoooO(boolean z) {
            this.OooOo0 = z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: OoooO0, reason: merged with bridge method [inline-methods] */
        public boolean OooOOOo(CoordinatorLayout coordinatorLayout, @InterfaceC1485da FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                OoooOOO(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!Oooo(view)) {
                return false;
            }
            OoooOOo(view, floatingActionButton);
            return false;
        }

        public final void OoooO00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da FloatingActionButton floatingActionButton) {
            int i;
            Rect rect = floatingActionButton.OooOooo;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C0223OooO0oO c0223OooO0oO = (CoordinatorLayout.C0223OooO0oO) floatingActionButton.getLayoutParams();
            int i2 = 0;
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).rightMargin) {
                i = rect.right;
            } else {
                i = floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c0223OooO0oO).leftMargin ? -rect.left : 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).bottomMargin) {
                i2 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c0223OooO0oO).topMargin) {
                i2 = -rect.top;
            }
            if (i2 != 0) {
                C1864jG.o0000oOO(floatingActionButton, i2);
            }
            if (i != 0) {
                C1864jG.o0000oO0(floatingActionButton, i);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: OoooO0O, reason: merged with bridge method [inline-methods] */
        public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da FloatingActionButton floatingActionButton, int i) {
            List<View> listOooOo0o = coordinatorLayout.OooOo0o(floatingActionButton);
            int size = listOooOo0o.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = listOooOo0o.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (Oooo(view) && OoooOOo(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (OoooOOO(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.Oooo0oO(floatingActionButton, i);
            OoooO00(coordinatorLayout, floatingActionButton);
            return true;
        }

        @PH
        public void OoooOO0(OooO0O0 oooO0O0) {
            this.OooOo00 = oooO0O0;
        }

        public final boolean OoooOOO(CoordinatorLayout coordinatorLayout, @InterfaceC1485da AppBarLayout appBarLayout, @InterfaceC1485da FloatingActionButton floatingActionButton) {
            if (!o000oOoO(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.OooOOoo == null) {
                this.OooOOoo = new Rect();
            }
            Rect rect = this.OooOOoo;
            oOO0OO0O.OooO00o(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.OooOOo0(this.OooOo00, false);
                return true;
            }
            floatingActionButton.OooOoo0(this.OooOo00, false);
            return true;
        }

        public final boolean OoooOOo(@InterfaceC1485da View view, @InterfaceC1485da FloatingActionButton floatingActionButton) {
            if (!o000oOoO(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0223OooO0oO) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.OooOOo0(this.OooOo00, false);
                return true;
            }
            floatingActionButton.OooOoo0(this.OooOo00, false);
            return true;
        }

        public final boolean o000oOoO(@InterfaceC1485da View view, @InterfaceC1485da FloatingActionButton floatingActionButton) {
            return this.OooOo0 && ((CoordinatorLayout.C0223OooO0oO) floatingActionButton.getLayoutParams()).OooO0o0() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oO00Oo0);
            this.OooOo0 = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oO00Oo0O, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        public /* bridge */ /* synthetic */ void OooOOOO(@InterfaceC1485da CoordinatorLayout.C0223OooO0oO c0223OooO0oO) {
            super.OooOOOO(c0223OooO0oO);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: Oooo0oO */
        public /* bridge */ /* synthetic */ boolean OooO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da FloatingActionButton floatingActionButton, @InterfaceC1485da Rect rect) {
            return super.OooO(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean Oooo0oo() {
            return super.Oooo0oo();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ void OoooO(boolean z) {
            super.OoooO(z);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: OoooO0 */
        public /* bridge */ /* synthetic */ boolean OooOOOo(CoordinatorLayout coordinatorLayout, @InterfaceC1485da FloatingActionButton floatingActionButton, View view) {
            return super.OooOOOo(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: OoooO0O */
        public /* bridge */ /* synthetic */ boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da FloatingActionButton floatingActionButton, int i) {
            return super.OooOo00(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        @PH
        public /* bridge */ /* synthetic */ void OoooOO0(OooO0O0 oooO0O0) {
            super.OoooOO0(oooO0O0);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public class OooO00o implements com.google.android.material.floatingactionbutton.OooO00o.OooOO0O {
        public final /* synthetic */ OooO0O0 OooO00o;

        public OooO00o(OooO0O0 oooO0O0) {
            this.OooO00o = oooO0O0;
        }

        @Override // com.google.android.material.floatingactionbutton.OooO00o.OooOO0O
        public void OooO00o() {
            this.OooO00o.OooO0O0(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO00o.OooOO0O
        public void OooO0O0() {
            this.OooO00o.OooO00o(FloatingActionButton.this);
        }
    }

    public static abstract class OooO0O0 {
        public void OooO00o(FloatingActionButton floatingActionButton) {
        }

        public void OooO0O0(FloatingActionButton floatingActionButton) {
        }
    }

    public class OooO0OO implements InterfaceC0635Hq {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.InterfaceC0635Hq
        public void OooO00o(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.OooOooo.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.OooOoo0, i2 + FloatingActionButton.this.OooOoo0, i3 + FloatingActionButton.this.OooOoo0, i4 + FloatingActionButton.this.OooOoo0);
        }

        @Override // com.ninja.engine.InterfaceC0635Hq
        public void OooO0O0(@InterfaceC0711Ka Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // com.ninja.engine.InterfaceC0635Hq
        public boolean OooO0OO() {
            return FloatingActionButton.this.OooOooO;
        }

        @Override // com.ninja.engine.InterfaceC0635Hq
        public float OooO0Oo() {
            return FloatingActionButton.this.getSizeDimension() / 2.0f;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0399OooO0Oo {
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$OooO0o0, reason: case insensitive filesystem */
    public class C0400OooO0o0<T extends FloatingActionButton> implements com.google.android.material.floatingactionbutton.OooO00o.OooOO0 {

        @InterfaceC1485da
        public final FA<T> OooO00o;

        public C0400OooO0o0(FA<T> fa) {
            this.OooO00o = fa;
        }

        @Override // com.google.android.material.floatingactionbutton.OooO00o.OooOO0
        public void OooO00o() {
            this.OooO00o.OooO0O0(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.OooO00o.OooOO0
        public void OooO0O0() {
            this.OooO00o.OooO00o(FloatingActionButton.this);
        }

        public boolean equals(@InterfaceC0711Ka Object obj) {
            return (obj instanceof C0400OooO0o0) && ((C0400OooO0o0) obj).OooO00o.equals(this.OooO00o);
        }

        public int hashCode() {
            return this.OooO00o.hashCode();
        }
    }

    public FloatingActionButton(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private com.google.android.material.floatingactionbutton.OooO00o getImpl() {
        if (this.Oooo0 == null) {
            this.Oooo0 = OooOO0();
        }
        return this.Oooo0;
    }

    public void OooO() {
        setCustomSize(0);
    }

    @Override // com.ninja.engine.InterfaceC3866oOoOOooo
    public boolean OooO00o(boolean z) {
        return this.Oooo00o.OooO0o(z);
    }

    @Override // com.ninja.engine.InterfaceC3866oOoOOooo
    public boolean OooO0O0() {
        return this.Oooo00o.OooO0OO();
    }

    public void OooO0o(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        getImpl().OooO0o0(animatorListener);
    }

    public void OooO0oO(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        getImpl().OooO0o(animatorListener);
    }

    public void OooO0oo(@InterfaceC1485da FA<? extends FloatingActionButton> fa) {
        getImpl().OooO0oO(new C0400OooO0o0(fa));
    }

    @InterfaceC1485da
    public final com.google.android.material.floatingactionbutton.OooO00o OooOO0() {
        return new C4062oo000o0(this, new OooO0OO());
    }

    @Deprecated
    public boolean OooOO0O(@InterfaceC1485da Rect rect) {
        if (!C1864jG.o0000OO(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        OooOo00(rect);
        return true;
    }

    public void OooOO0o(@InterfaceC1485da Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        OooOo00(rect);
    }

    public final void OooOOO(@InterfaceC1485da Rect rect) {
        OooOO0o(rect);
        int i = -this.Oooo0.OooOo0o();
        rect.inset(i, i);
    }

    public final int OooOOO0(int i) {
        int i2 = this.OooOoOO;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            return resources.getDimensionPixelSize(i != 1 ? C1293ak.OooO0o.o0000oOo : C1293ak.OooO0o.o0000oOO);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? OooOOO0(1) : OooOOO0(0);
    }

    public void OooOOOO() {
        OooOOOo(null);
    }

    public void OooOOOo(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        OooOOo0(oooO0O0, true);
    }

    public boolean OooOOo() {
        return getImpl().OooOoO();
    }

    public void OooOOo0(@InterfaceC0711Ka OooO0O0 oooO0O0, boolean z) {
        getImpl().OooOo(OooOoo(oooO0O0), z);
    }

    public boolean OooOOoo() {
        return getImpl().OooOoOO();
    }

    public void OooOo(@InterfaceC1485da FA<? extends FloatingActionButton> fa) {
        getImpl().Oooo0oO(new C0400OooO0o0(fa));
    }

    public final void OooOo0() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.OooOo0O;
        if (colorStateList == null) {
            C3603oOOOOoO.OooO0OO(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.OooOo0o;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C2480o00o0000.OooO0o0(colorForState, mode));
    }

    public final void OooOo00(@InterfaceC1485da Rect rect) {
        int i = rect.left;
        Rect rect2 = this.OooOooo;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public void OooOo0O(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        getImpl().Oooo0o0(animatorListener);
    }

    public void OooOo0o(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        getImpl().Oooo0o(animatorListener);
    }

    public void OooOoO() {
        OooOoOO(null);
    }

    public boolean OooOoO0() {
        return getImpl().OooOOOO();
    }

    public void OooOoOO(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        OooOoo0(oooO0O0, true);
    }

    @InterfaceC0711Ka
    public final com.google.android.material.floatingactionbutton.OooO00o.OooOO0O OooOoo(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        if (oooO0O0 == null) {
            return null;
        }
        return new OooO00o(oooO0O0);
    }

    public void OooOoo0(@InterfaceC0711Ka OooO0O0 oooO0O0, boolean z) {
        getImpl().Oooooo0(OooOoo(oooO0O0), z);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().Oooo000(getDrawableState());
    }

    @Override // android.view.View
    @InterfaceC0711Ka
    public ColorStateList getBackgroundTintList() {
        return this.OooOo00;
    }

    @Override // android.view.View
    @InterfaceC0711Ka
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.OooOo0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0O0
    @InterfaceC1485da
    public CoordinatorLayout.OooO0OO<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().OooOOO();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().OooOOo0();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().OooOo00();
    }

    @InterfaceC0711Ka
    public Drawable getContentBackground() {
        return getImpl().OooOOO0();
    }

    @InterfaceC5553yi
    public int getCustomSize() {
        return this.OooOoOO;
    }

    @Override // com.ninja.engine.InterfaceC3865oOoOOooO
    public int getExpandedComponentIdHint() {
        return this.Oooo00o.OooO0O0();
    }

    @InterfaceC0711Ka
    public C5146s7 getHideMotionSpec() {
        return getImpl().OooOOOo();
    }

    @InterfaceC3158oO0000O
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.OooOo;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @InterfaceC0711Ka
    public ColorStateList getRippleColorStateList() {
        return this.OooOo;
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    @InterfaceC1485da
    public C0668Iq getShapeAppearanceModel() {
        return (C0668Iq) C1827ih.OooOO0o(getImpl().OooOo0());
    }

    @InterfaceC0711Ka
    public C5146s7 getShowMotionSpec() {
        return getImpl().OooOo0O();
    }

    public int getSize() {
        return this.OooOoO;
    }

    public int getSizeDimension() {
        return OooOOO0(this.OooOoO);
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC0711Ka
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // com.ninja.engine.Xz
    @InterfaceC0711Ka
    public ColorStateList getSupportImageTintList() {
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.Xz
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.OooOo0o;
    }

    public boolean getUseCompatPadding() {
        return this.OooOooO;
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().OooOoo0();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().OooOoo();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().OooOooo();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.OooOoo0 = (sizeDimension - this.OooOoo) / 2;
        getImpl().Ooooooo();
        int iMin = Math.min(View.resolveSize(sizeDimension, i), View.resolveSize(sizeDimension, i2));
        Rect rect = this.OooOooo;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C3886oOoOoOOo)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3886oOoOoOOo c3886oOoOoOOo = (C3886oOoOoOOo) parcelable;
        super.onRestoreInstanceState(c3886oOoOoOOo.OooO00o());
        this.Oooo00o.OooO0Oo((Bundle) C1827ih.OooOO0o(c3886oOoOoOOo.OooOo0.get(Oooo0OO)));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        C3886oOoOoOOo c3886oOoOoOOo = new C3886oOoOoOOo(parcelableOnSaveInstanceState);
        c3886oOoOoOOo.OooOo0.put(Oooo0OO, this.Oooo00o.OooO0o0());
        return c3886oOoOoOOo;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@InterfaceC1485da MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            OooOOO(this.Oooo000);
            if (!this.Oooo000.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOo00 != colorStateList) {
            this.OooOo00 = colorStateList;
            getImpl().Oooo(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        if (this.OooOo0 != mode) {
            this.OooOo0 = mode;
            getImpl().OoooO00(mode);
        }
    }

    public void setCompatElevation(float f) {
        getImpl().OoooO0(f);
    }

    public void setCompatElevationResource(@InterfaceC3522oOO0o0oo int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        getImpl().OoooOO0(f);
    }

    public void setCompatHoveredFocusedTranslationZResource(@InterfaceC3522oOO0o0oo int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().OoooOo0(f);
    }

    public void setCompatPressedTranslationZResource(@InterfaceC3522oOO0o0oo int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(@InterfaceC5553yi int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i != this.OooOoOO) {
            this.OooOoOO = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public void setElevation(float f) {
        super.setElevation(f);
        getImpl().o0OoOo0(f);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().OooOOOO()) {
            getImpl().OoooO0O(z);
            requestLayout();
        }
    }

    @Override // com.ninja.engine.InterfaceC3865oOoOOooO
    public void setExpandedComponentIdHint(@InterfaceC4558ooOOOoO int i) {
        this.Oooo00o.OooO0oO(i);
    }

    public void setHideMotionSpec(@InterfaceC0711Ka C5146s7 c5146s7) {
        getImpl().OoooO(c5146s7);
    }

    public void setHideMotionSpecResource(@InterfaceC2405o00OO000 int i) {
        setHideMotionSpec(C5146s7.OooO0Oo(getContext(), i));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@InterfaceC0711Ka Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().OoooooO();
            if (this.OooOo0O != null) {
                OooOo0();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@InterfaceC3612oOOOo00 int i) {
        this.Oooo00O.OooO(i);
        OooOo0();
    }

    public void setMaxImageSize(int i) {
        this.OooOoo = i;
        getImpl().OoooOOO(i);
    }

    public void setRippleColor(@InterfaceC3158oO0000O int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().Oooo0O0();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().Oooo0O0();
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setShadowPaddingEnabled(boolean z) {
        getImpl().OoooOoo(z);
    }

    @Override // com.ninja.engine.InterfaceC1436cr
    public void setShapeAppearanceModel(@InterfaceC1485da C0668Iq c0668Iq) {
        getImpl().Ooooo00(c0668Iq);
    }

    public void setShowMotionSpec(@InterfaceC0711Ka C5146s7 c5146s7) {
        getImpl().Ooooo0o(c5146s7);
    }

    public void setShowMotionSpecResource(@InterfaceC2405o00OO000 int i) {
        setShowMotionSpec(C5146s7.OooO0Oo(getContext(), i));
    }

    public void setSize(int i) {
        this.OooOoOO = 0;
        if (i != this.OooOoO) {
            this.OooOoO = i;
            requestLayout();
        }
    }

    @Override // com.ninja.engine.Tz
    public void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // com.ninja.engine.Tz
    public void setSupportBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // com.ninja.engine.Xz
    public void setSupportImageTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOo0O != colorStateList) {
            this.OooOo0O = colorStateList;
            OooOo0();
        }
    }

    @Override // com.ninja.engine.Xz
    public void setSupportImageTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        if (this.OooOo0o != mode) {
            this.OooOo0o = mode;
            OooOo0();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().Oooo0OO();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().Oooo0OO();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().Oooo0OO();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.OooOooO != z) {
            this.OooOooO = z;
            getImpl().OooOooO();
        }
    }

    @Override // com.ninja.engine.NH, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public FloatingActionButton(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0O0oOOO);
    }

    public void setRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOo != colorStateList) {
            this.OooOo = colorStateList;
            getImpl().OoooOoO(this.OooOo);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = Oooo0o0;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOooo = new Rect();
        this.Oooo000 = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oO00O0oO, i, i2, new int[0]);
        this.OooOo00 = C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oO00O0oo);
        this.OooOo0 = C5013qH.OooOo0(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oO00O, -1), null);
        this.OooOo = C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oO0oOOO0);
        this.OooOoO = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oO00OOO, -1);
        this.OooOoOO = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oO00OO, 0);
        this.OooOoO0 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.ooOOoOoO, 0);
        float dimension = typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.oO0O0OOO, 0.0f);
        float dimension2 = typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.oOo00Oo0, 0.0f);
        float dimension3 = typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.oO00OOo0, 0.0f);
        this.OooOooO = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oO00Oo00, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C1293ak.OooO0o.o0o0O00O);
        setMaxImageSize(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.ooOOoOOo, 0));
        C5146s7 c5146s7OooO0OO = C5146s7.OooO0OO(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oO00OOoo);
        C5146s7 c5146s7OooO0OO2 = C5146s7.OooO0OO(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oO00OOOo);
        C0668Iq c0668IqOooOOO0 = C0668Iq.OooO0oO(context2, attributeSet, i, i2, C0668Iq.OooOOO0).OooOOO0();
        boolean z = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oO00OO0O, false);
        setEnabled(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oO0O0OOo, true));
        typedArrayOooOO0O.recycle();
        C2487o00o00oO c2487o00o00oO = new C2487o00o00oO(this);
        this.Oooo00O = c2487o00o00oO;
        c2487o00o00oO.OooO0oO(attributeSet, i);
        this.Oooo00o = new C3870oOoOo000(this);
        getImpl().Ooooo00(c0668IqOooOOO0);
        getImpl().OooOoO0(this.OooOo00, this.OooOo0, this.OooOo, this.OooOoO0);
        getImpl().OoooOOo(dimensionPixelSize);
        getImpl().OoooO0(dimension);
        getImpl().OoooOO0(dimension2);
        getImpl().OoooOo0(dimension3);
        getImpl().Ooooo0o(c5146s7OooO0OO);
        getImpl().OoooO(c5146s7OooO0OO2);
        getImpl().OoooO0O(z);
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
