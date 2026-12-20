package com.ninja.engine;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0179OooO0oo;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public abstract class Y8 extends FrameLayout implements androidx.appcompat.view.menu.OooOO0O.OooO00o {
    public static final int OoooOo0 = -1;
    public static final int[] OoooOoO = {android.R.attr.state_checked};
    public static final C1184OooO0Oo OoooOoo;
    public static final C1184OooO0Oo Ooooo00;
    public boolean OooOOoo;
    public int OooOo;

    @InterfaceC0711Ka
    public Drawable OooOo0;
    public ColorStateList OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public float OooOoO;
    public float OooOoO0;
    public float OooOoOO;
    public boolean OooOoo;
    public int OooOoo0;

    @InterfaceC0711Ka
    public final FrameLayout OooOooO;

    @InterfaceC0711Ka
    public final View OooOooo;
    public ValueAnimator Oooo;
    public final TextView Oooo0;
    public final ImageView Oooo000;
    public final ViewGroup Oooo00O;
    public final TextView Oooo00o;
    public int Oooo0O0;

    @InterfaceC5439ww
    public int Oooo0OO;

    @InterfaceC0711Ka
    public ColorStateList Oooo0o;

    @InterfaceC0711Ka
    public C0179OooO0oo Oooo0o0;

    @InterfaceC0711Ka
    public Drawable Oooo0oO;

    @InterfaceC0711Ka
    public Drawable Oooo0oo;
    public int OoooO;
    public float OoooO0;
    public C1184OooO0Oo OoooO00;
    public boolean OoooO0O;
    public int OoooOO0;
    public int OoooOOO;

    @InterfaceC0711Ka
    public C2676o0O0oo00 OoooOOo;
    public boolean o000oOoO;

    public class OooO00o implements View.OnLayoutChangeListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (Y8.this.Oooo000.getVisibility() == 0) {
                Y8 y8 = Y8.this;
                y8.OooOoO0(y8.Oooo000);
            }
        }
    }

    public class OooO0O0 implements Runnable {
        public final /* synthetic */ int OooOOoo;

        public OooO0O0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Y8.this.OooOoO(this.OooOOoo);
        }
    }

    public class OooO0OO implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float OooO00o;

        public OooO0OO(float f) {
            this.OooO00o = f;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Y8.this.OooOOoo(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Y8$OooO0Oo, reason: case insensitive filesystem */
    public static class C1184OooO0Oo {
        public static final float OooO00o = 0.4f;
        public static final float OooO0O0 = 1.0f;
        public static final float OooO0OO = 0.2f;

        public C1184OooO0Oo() {
        }

        public float OooO00o(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
            return C2399o00O0oOo.OooO0O0(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f);
        }

        public float OooO0O0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
            return C2399o00O0oOo.OooO00o(0.4f, 1.0f, f);
        }

        public float OooO0OO(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
            return 1.0f;
        }

        public void OooO0Oo(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2, @InterfaceC1485da View view) {
            view.setScaleX(OooO0O0(f, f2));
            view.setScaleY(OooO0OO(f, f2));
            view.setAlpha(OooO00o(f, f2));
        }

        public /* synthetic */ C1184OooO0Oo(OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Y8$OooO0o0, reason: case insensitive filesystem */
    public static class C1185OooO0o0 extends C1184OooO0Oo {
        public C1185OooO0o0() {
            super(null);
        }

        @Override // com.ninja.engine.Y8.C1184OooO0Oo
        public float OooO0OO(float f, float f2) {
            return OooO0O0(f, f2);
        }

        public /* synthetic */ C1185OooO0o0(OooO00o oooO00o) {
            this();
        }
    }

    static {
        OooO00o oooO00o = null;
        OoooOoo = new C1184OooO0Oo(oooO00o);
        Ooooo00 = new C1185OooO0o0(oooO00o);
    }

    public Y8(@InterfaceC1485da Context context) {
        super(context);
        this.OooOOoo = false;
        this.Oooo0O0 = -1;
        this.Oooo0OO = 0;
        this.OoooO00 = OoooOoo;
        this.OoooO0 = 0.0f;
        this.OoooO0O = false;
        this.OoooO = 0;
        this.OoooOO0 = 0;
        this.o000oOoO = false;
        this.OoooOOO = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.OooOooO = (FrameLayout) findViewById(C1293ak.C1297OooO0oo.oOooo0o);
        this.OooOooo = findViewById(C1293ak.C1297OooO0oo.o00OOOOo);
        ImageView imageView = (ImageView) findViewById(C1293ak.C1297OooO0oo.o00OOOo0);
        this.Oooo000 = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(C1293ak.C1297OooO0oo.o00OOOo);
        this.Oooo00O = viewGroup;
        TextView textView = (TextView) findViewById(C1293ak.C1297OooO0oo.o00OOoo);
        this.Oooo00o = textView;
        TextView textView2 = (TextView) findViewById(C1293ak.C1297OooO0oo.o00OOOoO);
        this.Oooo0 = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.OooOo0O = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.OooOo0o = viewGroup.getPaddingBottom();
        this.OooOo = getResources().getDimensionPixelSize(C1293ak.OooO0o.o0O0o0oO);
        C1864jG.o000o0O(textView, 2);
        C1864jG.o000o0O(textView2, 2);
        setFocusable(true);
        OooO(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new OooO00o());
        }
    }

    public static Drawable OooOO0O(@InterfaceC1485da ColorStateList colorStateList) {
        return new RippleDrawable(C5184sn.OooO00o(colorStateList), null, null);
    }

    public static void OooOo0(@InterfaceC1485da View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    public static void OooOo00(TextView textView, @InterfaceC5439ww int i) {
        Ny.OooOooO(textView, i);
        int iOooO = C1795i5.OooO(textView.getContext(), i, 0);
        if (iOooO != 0) {
            textView.setTextSize(0, iOooO);
        }
    }

    public static void OooOo0O(@InterfaceC1485da View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void OooOoo0(@InterfaceC1485da View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.OooOooO;
        return frameLayout != null ? frameLayout : this.Oooo000;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof Y8) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconHeight() {
        return ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin + getIconOrContainer().getMeasuredHeight();
    }

    private int getSuggestedIconWidth() {
        C2676o0O0oo00 c2676o0O0oo00 = this.OoooOOo;
        int minimumWidth = c2676o0O0oo00 == null ? 0 : c2676o0O0oo00.getMinimumWidth() - this.OoooOOo.OooOo0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.Oooo000.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    public final void OooO(float f, float f2) {
        this.OooOoO0 = f - f2;
        this.OooOoO = (f2 * 1.0f) / f;
        this.OooOoOO = (f * 1.0f) / f2;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public boolean OooO0Oo() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public boolean OooO0o() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void OooO0oO(@InterfaceC1485da C0179OooO0oo c0179OooO0oo, int i) {
        this.Oooo0o0 = c0179OooO0oo;
        setCheckable(c0179OooO0oo.isCheckable());
        setChecked(c0179OooO0oo.isChecked());
        setEnabled(c0179OooO0oo.isEnabled());
        setIcon(c0179OooO0oo.getIcon());
        setTitle(c0179OooO0oo.getTitle());
        setId(c0179OooO0oo.getItemId());
        if (!TextUtils.isEmpty(c0179OooO0oo.getContentDescription())) {
            setContentDescription(c0179OooO0oo.getContentDescription());
        }
        CharSequence tooltipText = !TextUtils.isEmpty(c0179OooO0oo.getTooltipText()) ? c0179OooO0oo.getTooltipText() : c0179OooO0oo.getTitle();
        if (Build.VERSION.SDK_INT > 23) {
            C4945pA.OooO00o(this, tooltipText);
        }
        setVisibility(c0179OooO0oo.isVisible() ? 0 : 8);
        this.OooOOoo = true;
    }

    public void OooOO0() {
        OooOOo();
        this.Oooo0o0 = null;
        this.OoooO0 = 0.0f;
        this.OooOOoo = false;
    }

    @InterfaceC0711Ka
    public final FrameLayout OooOO0o(View view) {
        ImageView imageView = this.Oooo000;
        if (view == imageView && C2671o0O0oOoO.OooO00o) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    public final boolean OooOOO() {
        return this.o000oOoO && this.OooOoo0 == 2;
    }

    public final boolean OooOOO0() {
        return this.OoooOOo != null;
    }

    public final void OooOOOO(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        if (!this.OoooO0O || !this.OooOOoo || !C1864jG.o0000oo(this)) {
            OooOOoo(f, f);
            return;
        }
        ValueAnimator valueAnimator = this.Oooo;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Oooo = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.OoooO0, f);
        this.Oooo = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new OooO0OO(f));
        this.Oooo.setInterpolator(C5333v7.OooO0oO(getContext(), C1293ak.OooO0OO.o0oo0O0O, C2399o00O0oOo.OooO0O0));
        this.Oooo.setDuration(C5333v7.OooO0o(getContext(), C1293ak.OooO0OO.o0oOooo0, getResources().getInteger(C1293ak.OooO.Oooo0o)));
        this.Oooo.start();
    }

    public final void OooOOOo() {
        C0179OooO0oo c0179OooO0oo = this.Oooo0o0;
        if (c0179OooO0oo != null) {
            setChecked(c0179OooO0oo.isChecked());
        }
    }

    public void OooOOo() {
        OooOo(this.Oooo000);
    }

    public final void OooOOo0() {
        Drawable drawableOooOO0O = this.OooOo0;
        RippleDrawable rippleDrawable = null;
        boolean z = true;
        if (this.OooOo00 != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.OoooO0O && getActiveIndicatorDrawable() != null && this.OooOooO != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(C5184sn.OooO0o0(this.OooOo00), null, activeIndicatorDrawable);
                z = false;
            } else if (drawableOooOO0O == null) {
                drawableOooOO0O = OooOO0O(this.OooOo00);
            }
        }
        FrameLayout frameLayout = this.OooOooO;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            this.OooOooO.setForeground(rippleDrawable);
        }
        C1864jG.o000OoOo(this, drawableOooOO0O);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z);
        }
    }

    public final void OooOOoo(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, float f2) {
        View view = this.OooOooo;
        if (view != null) {
            this.OoooO00.OooO0Oo(f, f2, view);
        }
        this.OoooO0 = f;
    }

    public final void OooOo(@InterfaceC0711Ka View view) {
        if (OooOOO0()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                C2671o0O0oOoO.OooOO0(this.OoooOOo, view);
            }
            this.OoooOOo = null;
        }
    }

    public final void OooOo0o(@InterfaceC0711Ka View view) {
        if (OooOOO0() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            C2671o0O0oOoO.OooO0Oo(this.OoooOOo, view, OooOO0o(view));
        }
    }

    public final void OooOoO(int i) {
        if (this.OooOooo == null || i <= 0) {
            return;
        }
        int iMin = Math.min(this.OoooO, i - (this.OoooOOO * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.OooOooo.getLayoutParams();
        layoutParams.height = OooOOO() ? iMin : this.OoooOO0;
        layoutParams.width = iMin;
        this.OooOooo.setLayoutParams(layoutParams);
    }

    public final void OooOoO0(View view) {
        if (OooOOO0()) {
            C2671o0O0oOoO.OooOOO0(this.OoooOOo, view, OooOO0o(view));
        }
    }

    public final void OooOoOO() {
        this.OoooO00 = OooOOO() ? Ooooo00 : OoooOoo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.OooOooO;
        if (frameLayout != null && this.OoooO0O) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @InterfaceC0711Ka
    public Drawable getActiveIndicatorDrawable() {
        View view = this.OooOooo;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    @InterfaceC0711Ka
    public C2676o0O0oo00 getBadge() {
        return this.OoooOOo;
    }

    @InterfaceC3612oOOOo00
    public int getItemBackgroundResId() {
        return C1293ak.C1296OooO0oO.o000o0O;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    @InterfaceC0711Ka
    public C0179OooO0oo getItemData() {
        return this.Oooo0o0;
    }

    @InterfaceC3522oOO0o0oo
    public int getItemDefaultMarginResId() {
        return C1293ak.OooO0o.o0ooo;
    }

    @O00O00OO
    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.Oooo0O0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Oooo00O.getLayoutParams();
        return getSuggestedIconHeight() + (this.Oooo00O.getVisibility() == 0 ? this.OooOo : 0) + layoutParams.topMargin + this.Oooo00O.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Oooo00O.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.Oooo00O.getMeasuredWidth() + layoutParams.rightMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    @InterfaceC1485da
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0179OooO0oo c0179OooO0oo = this.Oooo0o0;
        if (c0179OooO0oo != null && c0179OooO0oo.isCheckable() && this.Oooo0o0.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, OoooOoO);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2676o0O0oo00 c2676o0O0oo00 = this.OoooOOo;
        if (c2676o0O0oo00 != null && c2676o0O0oo00.isVisible()) {
            CharSequence title = this.Oooo0o0.getTitle();
            if (!TextUtils.isEmpty(this.Oooo0o0.getContentDescription())) {
                title = this.Oooo0o0.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.OoooOOo.OooOOo()));
        }
        C2247o0000OOO c2247o0000OOOO000oooO = C2247o0000OOO.o000oooO(accessibilityNodeInfo);
        c2247o0000OOOO000oooO.o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            c2247o0000OOOO000oooO.o0000oOo(false);
            c2247o0000OOOO000oooO.o000OO(C2247o0000OOO.OooO00o.OooOO0);
        }
        c2247o0000OOOO000oooO.o000o00O(getResources().getString(C1293ak.OooOOO0.OoooOoo));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new OooO0O0(i));
    }

    public void setActiveIndicatorDrawable(@InterfaceC0711Ka Drawable drawable) {
        View view = this.OooOooo;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        OooOOo0();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.OoooO0O = z;
        OooOOo0();
        View view = this.OooOooo;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i) {
        this.OoooOO0 = i;
        OooOoO(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.OooOo != i) {
            this.OooOo = i;
            OooOOOo();
        }
    }

    public void setActiveIndicatorMarginHorizontal(@InterfaceC5553yi int i) {
        this.OoooOOO = i;
        OooOoO(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.o000oOoO = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.OoooO = i;
        OooOoO(getWidth());
    }

    public void setBadge(@InterfaceC1485da C2676o0O0oo00 c2676o0O0oo00) {
        if (this.OoooOOo == c2676o0O0oo00) {
            return;
        }
        if (OooOOO0() && this.Oooo000 != null) {
            OooOo(this.Oooo000);
        }
        this.OoooOOo = c2676o0O0oo00;
        ImageView imageView = this.Oooo000;
        if (imageView != null) {
            OooOo0o(imageView);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0085  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a3 A[PHI: r0 r1
      0x00a3: PHI (r0v10 android.view.View) = (r0v5 android.view.View), (r0v14 android.view.View) binds: [B:26:0x00d0, B:19:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x00a3: PHI (r1v17 int) = (r1v15 int), (r1v25 int) binds: [B:26:0x00d0, B:19:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x00b3 A[PHI: r0 r1
      0x00b3: PHI (r0v6 android.view.View) = (r0v5 android.view.View), (r0v14 android.view.View) binds: [B:26:0x00d0, B:19:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r1v16 int) = (r1v15 int), (r1v25 int) binds: [B:26:0x00d0, B:19:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setChecked(boolean z) {
        View iconOrContainer;
        int i;
        TextView textView = this.Oooo0;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.Oooo0;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.Oooo00o;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.Oooo00o;
        textView4.setPivotY(textView4.getBaseline());
        OooOOOO(z ? 1.0f : 0.0f);
        int i2 = this.OooOoo0;
        if (i2 != -1) {
            if (i2 == 0) {
                iconOrContainer = getIconOrContainer();
                i = this.OooOo0O;
                if (z) {
                    OooOo0O(iconOrContainer, i, 49);
                    OooOoo0(this.Oooo00O, this.OooOo0o);
                    this.Oooo0.setVisibility(0);
                } else {
                    OooOo0O(iconOrContainer, i, 17);
                    OooOoo0(this.Oooo00O, 0);
                    this.Oooo0.setVisibility(4);
                }
                this.Oooo00o.setVisibility(4);
            } else if (i2 == 1) {
                OooOoo0(this.Oooo00O, this.OooOo0o);
                if (z) {
                    OooOo0O(getIconOrContainer(), (int) (this.OooOo0O + this.OooOoO0), 49);
                    OooOo0(this.Oooo0, 1.0f, 1.0f, 0);
                    TextView textView5 = this.Oooo00o;
                    float f = this.OooOoO;
                    OooOo0(textView5, f, f, 4);
                } else {
                    OooOo0O(getIconOrContainer(), this.OooOo0O, 49);
                    TextView textView6 = this.Oooo0;
                    float f2 = this.OooOoOO;
                    OooOo0(textView6, f2, f2, 4);
                    OooOo0(this.Oooo00o, 1.0f, 1.0f, 0);
                }
            } else if (i2 == 2) {
                OooOo0O(getIconOrContainer(), this.OooOo0O, 17);
                this.Oooo0.setVisibility(8);
                this.Oooo00o.setVisibility(8);
            }
        } else if (this.OooOoo) {
            iconOrContainer = getIconOrContainer();
            i = this.OooOo0O;
            if (z) {
                OooOo0O(iconOrContainer, i, 49);
                OooOoo0(this.Oooo00O, this.OooOo0o);
                this.Oooo0.setVisibility(0);
            } else {
                OooOo0O(iconOrContainer, i, 17);
                OooOoo0(this.Oooo00O, 0);
                this.Oooo0.setVisibility(4);
            }
            this.Oooo00o.setVisibility(4);
        } else {
            OooOoo0(this.Oooo00O, this.OooOo0o);
            if (z) {
                OooOo0O(getIconOrContainer(), (int) (this.OooOo0O + this.OooOoO0), 49);
                OooOo0(this.Oooo0, 1.0f, 1.0f, 0);
                TextView textView7 = this.Oooo00o;
                float f3 = this.OooOoO;
                OooOo0(textView7, f3, f3, 4);
            } else {
                OooOo0O(getIconOrContainer(), this.OooOo0O, 49);
                TextView textView8 = this.Oooo0;
                float f4 = this.OooOoOO;
                OooOo0(textView8, f4, f4, 4);
                OooOo0(this.Oooo00o, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.Oooo00o.setEnabled(z);
        this.Oooo0.setEnabled(z);
        this.Oooo000.setEnabled(z);
        C1864jG.o000ooo(this, z ? C5118rg.OooO0OO(getContext(), C5118rg.OooO0o0) : null);
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setIcon(@InterfaceC0711Ka Drawable drawable) {
        if (drawable == this.Oooo0oO) {
            return;
        }
        this.Oooo0oO = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = C3603oOOOOoO.OooOOo(drawable).mutate();
            this.Oooo0oo = drawable;
            ColorStateList colorStateList = this.Oooo0o;
            if (colorStateList != null) {
                C3603oOOOOoO.OooOOOO(drawable, colorStateList);
            }
        }
        this.Oooo000.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Oooo000.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.Oooo000.setLayoutParams(layoutParams);
    }

    public void setIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        Drawable drawable;
        this.Oooo0o = colorStateList;
        if (this.Oooo0o0 == null || (drawable = this.Oooo0oo) == null) {
            return;
        }
        C3603oOOOOoO.OooOOOO(drawable, colorStateList);
        this.Oooo0oo.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : C3284oO0O0oO.OooOO0o(getContext(), i));
    }

    public void setItemPaddingBottom(int i) {
        if (this.OooOo0o != i) {
            this.OooOo0o = i;
            OooOOOo();
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.OooOo0O != i) {
            this.OooOo0O = i;
            OooOOOo();
        }
    }

    public void setItemPosition(int i) {
        this.Oooo0O0 = i;
    }

    public void setItemRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo00 = colorStateList;
        OooOOo0();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.OooOoo0 != i) {
            this.OooOoo0 = i;
            OooOoOO();
            OooOoO(getWidth());
            OooOOOo();
        }
    }

    public void setShifting(boolean z) {
        if (this.OooOoo != z) {
            this.OooOoo = z;
            OooOOOo();
        }
    }

    public void setTextAppearanceActive(@InterfaceC5439ww int i) {
        this.Oooo0OO = i;
        OooOo00(this.Oooo0, i);
        OooO(this.Oooo00o.getTextSize(), this.Oooo0.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        setTextAppearanceActive(this.Oooo0OO);
        TextView textView = this.Oooo0;
        textView.setTypeface(textView.getTypeface(), z ? 1 : 0);
    }

    public void setTextAppearanceInactive(@InterfaceC5439ww int i) {
        OooOo00(this.Oooo00o, i);
        OooO(this.Oooo00o.getTextSize(), this.Oooo0.getTextSize());
    }

    public void setTextColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.Oooo00o.setTextColor(colorStateList);
            this.Oooo0.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setTitle(@InterfaceC0711Ka CharSequence charSequence) {
        this.Oooo00o.setText(charSequence);
        this.Oooo0.setText(charSequence);
        C0179OooO0oo c0179OooO0oo = this.Oooo0o0;
        if (c0179OooO0oo == null || TextUtils.isEmpty(c0179OooO0oo.getContentDescription())) {
            setContentDescription(charSequence);
        }
        C0179OooO0oo c0179OooO0oo2 = this.Oooo0o0;
        if (c0179OooO0oo2 != null && !TextUtils.isEmpty(c0179OooO0oo2.getTooltipText())) {
            charSequence = this.Oooo0o0.getTooltipText();
        }
        if (Build.VERSION.SDK_INT > 23) {
            C4945pA.OooO00o(this, charSequence);
        }
    }

    public void setItemBackground(@InterfaceC0711Ka Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.OooOo0 = drawable;
        OooOOo0();
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void OooO0O0(boolean z, char c) {
    }
}
