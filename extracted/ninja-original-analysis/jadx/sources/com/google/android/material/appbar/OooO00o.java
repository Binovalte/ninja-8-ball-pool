package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.ninja.engine.B5;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C3102o0ooo0o0;
import com.ninja.engine.C3284oO0O0oO;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3734oOOoo00o;
import com.ninja.engine.C5144s5;
import com.ninja.engine.C5333v7;
import com.ninja.engine.C5360vb;
import com.ninja.engine.C5554yj;
import com.ninja.engine.H1;
import com.ninja.engine.IG;
import com.ninja.engine.InterfaceC0567Fb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4054oo000OO;
import com.ninja.engine.InterfaceC4663ooOoOooO;
import com.ninja.engine.InterfaceC5254tv;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.Ry;
import com.ninja.engine.oOO0OO0O;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o extends FrameLayout {
    public static final int OoooOOo = C1293ak.OooOOO.o0oooO00;
    public static final int OoooOo0 = 600;
    public static final int OoooOoO = 0;
    public static final int OoooOoo = 1;
    public boolean OooOOoo;
    public int OooOo;

    @InterfaceC0711Ka
    public ViewGroup OooOo0;
    public int OooOo00;

    @InterfaceC0711Ka
    public View OooOo0O;
    public View OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;

    @InterfaceC1485da
    public final C3102o0ooo0o0 OooOoo;
    public final Rect OooOoo0;

    @InterfaceC1485da
    public final C3734oOOoo00o OooOooO;
    public boolean OooOooo;
    public AppBarLayout.InterfaceC0360OooO0oO Oooo;
    public int Oooo0;
    public boolean Oooo000;

    @InterfaceC0711Ka
    public Drawable Oooo00O;

    @InterfaceC0711Ka
    public Drawable Oooo00o;
    public boolean Oooo0O0;
    public ValueAnimator Oooo0OO;
    public final TimeInterpolator Oooo0o;
    public long Oooo0o0;
    public final TimeInterpolator Oooo0oO;
    public int Oooo0oo;
    public int OoooO;
    public int OoooO0;
    public int OoooO00;

    @InterfaceC0711Ka
    public C2109mJ OoooO0O;
    public boolean OoooOO0;
    public boolean OoooOOO;
    public int o000oOoO;

    /* JADX INFO: renamed from: com.google.android.material.appbar.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0046OooO00o implements InterfaceC0567Fb {
        public C0046OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, @InterfaceC1485da C2109mJ c2109mJ) {
            return OooO00o.this.OooOOoo(c2109mJ);
        }
    }

    public class OooO0O0 implements ValueAnimator.AnimatorUpdateListener {
        public OooO0O0() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            OooO00o.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public static class OooO0OO extends FrameLayout.LayoutParams {
        public static final float OooO0OO = 0.5f;
        public static final int OooO0Oo = 0;
        public static final int OooO0o = 2;
        public static final int OooO0o0 = 1;
        public int OooO00o;
        public float OooO0O0;

        public OooO0OO(int i, int i2) {
            super(i, i2);
            this.OooO00o = 0;
            this.OooO0O0 = 0.5f;
        }

        public int OooO00o() {
            return this.OooO00o;
        }

        public float OooO0O0() {
            return this.OooO0O0;
        }

        public void OooO0OO(int i) {
            this.OooO00o = i;
        }

        public void OooO0Oo(float f) {
            this.OooO0O0 = f;
        }

        public OooO0OO(int i, int i2, int i3) {
            super(i, i2, i3);
            this.OooO00o = 0;
            this.OooO0O0 = 0.5f;
        }

        public OooO0OO(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO00o = 0;
            this.OooO0O0 = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.o0O0ooo);
            this.OooO00o = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.o0O0oooO, 0);
            OooO0Oo(typedArrayObtainStyledAttributes.getFloat(C1293ak.OooOOOO.o0O0oooo, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public OooO0OO(@InterfaceC1485da ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO00o = 0;
            this.OooO0O0 = 0.5f;
        }

        public OooO0OO(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.OooO00o = 0;
            this.OooO0O0 = 0.5f;
        }

        @InterfaceC1300am(19)
        public OooO0OO(@InterfaceC1485da FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO00o = 0;
            this.OooO0O0 = 0.5f;
        }

        @InterfaceC1300am(19)
        public OooO0OO(@InterfaceC1485da OooO0OO oooO0OO) {
            super((FrameLayout.LayoutParams) oooO0OO);
            this.OooO00o = 0;
            this.OooO0O0 = 0.5f;
            this.OooO00o = oooO0OO.OooO00o;
            this.OooO0O0 = oooO0OO.OooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public class C0361OooO0Oo implements AppBarLayout.InterfaceC0360OooO0oO {
        public C0361OooO0Oo() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC0360OooO0oO, com.google.android.material.appbar.AppBarLayout.OooO0O0
        public void OooO00o(AppBarLayout appBarLayout, int i) {
            int iOooO0o0;
            OooO00o oooO00o = OooO00o.this;
            oooO00o.OoooO00 = i;
            C2109mJ c2109mJ = oooO00o.OoooO0O;
            int iOooOOo = c2109mJ != null ? c2109mJ.OooOOo() : 0;
            int childCount = OooO00o.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = OooO00o.this.getChildAt(i2);
                OooO0OO oooO0OO = (OooO0OO) childAt.getLayoutParams();
                IG igOooOO0O = OooO00o.OooOO0O(childAt);
                int i3 = oooO0OO.OooO00o;
                if (i3 != 1) {
                    if (i3 == 2) {
                        iOooO0o0 = Math.round((-i) * oooO0OO.OooO0O0);
                    }
                } else {
                    iOooO0o0 = B5.OooO0o0(-i, 0, OooO00o.this.OooO(childAt));
                }
                igOooOO0O.OooOO0O(iOooO0o0);
            }
            OooO00o.this.OooOoOO();
            OooO00o oooO00o2 = OooO00o.this;
            if (oooO00o2.Oooo00o != null && iOooOOo > 0) {
                C1864jG.o000Oo0(oooO00o2);
            }
            int height = OooO00o.this.getHeight();
            int iOooooo = (height - C1864jG.Oooooo(OooO00o.this)) - iOooOOo;
            float f = iOooooo;
            OooO00o.this.OooOoo.o000OOo(Math.min(1.0f, (height - OooO00o.this.getScrimVisibleHeightTrigger()) / f));
            OooO00o oooO00o3 = OooO00o.this;
            oooO00o3.OooOoo.o00o0O(oooO00o3.OoooO00 + iOooooo);
            OooO00o.this.OooOoo.oo0o0Oo(Math.abs(i) / f);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0o {
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.OooO00o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1300am(23)
    public interface InterfaceC0362OooO0o0 extends InterfaceC5254tv {
    }

    public OooO00o(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static int OooO0oo(@InterfaceC1485da View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public static CharSequence OooOO0(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    @InterfaceC1485da
    public static IG OooOO0O(@InterfaceC1485da View view) {
        IG ig = (IG) view.getTag(C1293ak.C1297OooO0oo.o0O00);
        if (ig != null) {
            return ig;
        }
        IG ig2 = new IG(view);
        view.setTag(C1293ak.C1297OooO0oo.o0O00, ig2);
        return ig2;
    }

    public static boolean OooOOo0(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    @InterfaceC3158oO0000O
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateListOooOO0o = H1.OooOO0o(getContext(), C1293ak.OooO0OO.o00OoOOo);
        if (colorStateListOooOO0o != null) {
            return colorStateListOooOO0o.getDefaultColor();
        }
        return this.OooOooO.OooO0oO(getResources().getDimension(C1293ak.OooO0o.o0000O00));
    }

    public final int OooO(@InterfaceC1485da View view) {
        return ((getHeight() - OooOO0O(view).OooO0OO()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((OooO0OO) view.getLayoutParams())).bottomMargin;
    }

    public final void OooO00o(int i) {
        OooO0Oo();
        ValueAnimator valueAnimator = this.Oooo0OO;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.Oooo0OO = valueAnimator2;
            valueAnimator2.setInterpolator(i > this.Oooo0 ? this.Oooo0o : this.Oooo0oO);
            this.Oooo0OO.addUpdateListener(new OooO0O0());
        } else if (valueAnimator.isRunning()) {
            this.Oooo0OO.cancel();
        }
        this.Oooo0OO.setDuration(this.Oooo0o0);
        this.Oooo0OO.setIntValues(this.Oooo0, i);
        this.Oooo0OO.start();
    }

    public final TextUtils.TruncateAt OooO0O0(int i) {
        if (i == 0) {
            return TextUtils.TruncateAt.START;
        }
        if (i != 1) {
            return i != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE;
        }
        return TextUtils.TruncateAt.MIDDLE;
    }

    public final void OooO0OO(AppBarLayout appBarLayout) {
        if (OooOOOO()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    public final void OooO0Oo() {
        if (this.OooOOoo) {
            ViewGroup viewGroup = null;
            this.OooOo0 = null;
            this.OooOo0O = null;
            int i = this.OooOo00;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.OooOo0 = viewGroup2;
                if (viewGroup2 != null) {
                    this.OooOo0O = OooO0o0(viewGroup2);
                }
            }
            if (this.OooOo0 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if (OooOOo0(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.OooOo0 = viewGroup;
            }
            OooOoO();
            this.OooOOoo = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public OooO0OO generateDefaultLayoutParams() {
        return new OooO0OO(-1, -1);
    }

    @InterfaceC1485da
    public final View OooO0o0(@InterfaceC1485da View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new OooO0OO(layoutParams);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooOO0o() {
        return this.OoooOOO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooOOO() {
        return this.OooOoo.OoooOOO();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooOOO0() {
        return this.OoooOO0;
    }

    public final boolean OooOOOO() {
        return this.OoooO0 == 1;
    }

    public boolean OooOOOo() {
        return this.OooOooo;
    }

    public final boolean OooOOo(View view) {
        View view2 = this.OooOo0O;
        if (view2 == null || view2 == this) {
            if (view != this.OooOo0) {
                return false;
            }
        } else if (view != view2) {
            return false;
        }
        return true;
    }

    public C2109mJ OooOOoo(@InterfaceC1485da C2109mJ c2109mJ) {
        C2109mJ c2109mJ2 = C1864jG.OoooOOO(this) ? c2109mJ : null;
        if (!C5360vb.OooO00o(this.OoooO0O, c2109mJ2)) {
            this.OoooO0O = c2109mJ2;
            requestLayout();
        }
        return c2109mJ.OooO0OO();
    }

    public final void OooOo(@InterfaceC1485da Drawable drawable, int i, int i2) {
        OooOoO0(drawable, this.OooOo0, i, i2);
    }

    public void OooOo0(boolean z, boolean z2) {
        if (this.Oooo0O0 != z) {
            if (z2) {
                OooO00o(z ? 255 : 0);
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.Oooo0O0 = z;
        }
    }

    public void OooOo00(int i, int i2, int i3, int i4) {
        this.OooOo = i;
        this.OooOoO0 = i2;
        this.OooOoO = i3;
        this.OooOoOO = i4;
        requestLayout();
    }

    public final void OooOo0O(boolean z) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.OooOo0O;
        if (view == null) {
            view = this.OooOo0;
        }
        int iOooO = OooO(view);
        oOO0OO0O.OooO00o(this, this.OooOo0o, this.OooOoo0);
        ViewGroup viewGroup = this.OooOo0;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (Build.VERSION.SDK_INT < 24 || !(viewGroup instanceof android.widget.Toolbar)) {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        } else {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        }
        C3102o0ooo0o0 c3102o0ooo0o0 = this.OooOoo;
        Rect rect = this.OooOoo0;
        int i = rect.left + (z ? titleMarginEnd : titleMarginStart);
        int i2 = rect.top + iOooO + titleMarginTop;
        int i3 = rect.right;
        if (!z) {
            titleMarginStart = titleMarginEnd;
        }
        c3102o0ooo0o0.Oooooo0(i, i2, i3 - titleMarginStart, (rect.bottom + iOooO) - titleMarginBottom);
    }

    public final void OooOo0o() {
        setContentDescription(getTitle());
    }

    public final void OooOoO() {
        View view;
        if (!this.OooOooo && (view = this.OooOo0o) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.OooOo0o);
            }
        }
        if (!this.OooOooo || this.OooOo0 == null) {
            return;
        }
        if (this.OooOo0o == null) {
            this.OooOo0o = new View(getContext());
        }
        if (this.OooOo0o.getParent() == null) {
            this.OooOo0.addView(this.OooOo0o, -1, -1);
        }
    }

    public final void OooOoO0(@InterfaceC1485da Drawable drawable, @InterfaceC0711Ka View view, int i, int i2) {
        if (OooOOOO() && view != null && this.OooOooo) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    public final void OooOoOO() {
        if (this.Oooo00O == null && this.Oooo00o == null) {
            return;
        }
        setScrimsShown(getHeight() + this.OoooO00 < getScrimVisibleHeightTrigger());
    }

    public final void OooOoo() {
        if (this.OooOo0 != null && this.OooOooo && TextUtils.isEmpty(this.OooOoo.Oooo())) {
            setTitle(OooOO0(this.OooOo0));
        }
    }

    public final void OooOoo0(int i, int i2, int i3, int i4, boolean z) {
        View view;
        if (!this.OooOooo || (view = this.OooOo0o) == null) {
            return;
        }
        boolean z2 = C1864jG.o0000oo(view) && this.OooOo0o.getVisibility() == 0;
        this.Oooo000 = z2;
        if (z2 || z) {
            boolean z3 = C1864jG.Ooooo0o(this) == 1;
            OooOo0O(z3);
            this.OooOoo.o00ooo(z3 ? this.OooOoO : this.OooOo, this.OooOoo0.top + this.OooOoO0, (i3 - i) - (z3 ? this.OooOo : this.OooOoO), (i4 - i2) - this.OooOoOO);
            this.OooOoo.OooooO0(z);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof OooO0OO;
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        OooO0Oo();
        if (this.OooOo0 == null && (drawable = this.Oooo00O) != null && this.Oooo0 > 0) {
            drawable.mutate().setAlpha(this.Oooo0);
            this.Oooo00O.draw(canvas);
        }
        if (this.OooOooo && this.Oooo000) {
            if (this.OooOo0 == null || this.Oooo00O == null || this.Oooo0 <= 0 || !OooOOOO() || this.OooOoo.Oooo00O() >= this.OooOoo.Oooo00o()) {
                this.OooOoo.OooOO0o(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.Oooo00O.getBounds(), Region.Op.DIFFERENCE);
                this.OooOoo.OooOO0o(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.Oooo00o == null || this.Oooo0 <= 0) {
            return;
        }
        C2109mJ c2109mJ = this.OoooO0O;
        int iOooOOo = c2109mJ != null ? c2109mJ.OooOOo() : 0;
        if (iOooOOo > 0) {
            this.Oooo00o.setBounds(0, -this.OoooO00, getWidth(), iOooOOo - this.OoooO00);
            this.Oooo00o.mutate().setAlpha(this.Oooo0);
            this.Oooo00o.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.Oooo00O == null || this.Oooo0 <= 0 || !OooOOo(view)) {
            z = false;
        } else {
            OooOoO0(this.Oooo00O, view, getWidth(), getHeight());
            this.Oooo00O.mutate().setAlpha(this.Oooo0);
            this.Oooo00O.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.Oooo00o;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.Oooo00O;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        C3102o0ooo0o0 c3102o0ooo0o0 = this.OooOoo;
        if (c3102o0ooo0o0 != null) {
            state |= c3102o0ooo0o0.o00000Oo(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public int getCollapsedTitleGravity() {
        return this.OooOoo.OooOOo0();
    }

    public float getCollapsedTitleTextSize() {
        return this.OooOoo.OooOo0();
    }

    @InterfaceC1485da
    public Typeface getCollapsedTitleTypeface() {
        return this.OooOoo.OooOo0O();
    }

    @InterfaceC0711Ka
    public Drawable getContentScrim() {
        return this.Oooo00O;
    }

    public int getExpandedTitleGravity() {
        return this.OooOoo.OooOoo();
    }

    public int getExpandedTitleMarginBottom() {
        return this.OooOoOO;
    }

    public int getExpandedTitleMarginEnd() {
        return this.OooOoO;
    }

    public int getExpandedTitleMarginStart() {
        return this.OooOo;
    }

    public int getExpandedTitleMarginTop() {
        return this.OooOoO0;
    }

    public float getExpandedTitleTextSize() {
        return this.OooOoo.OooOooo();
    }

    @InterfaceC1485da
    public Typeface getExpandedTitleTypeface() {
        return this.OooOoo.Oooo000();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1300am(23)
    public int getHyphenationFrequency() {
        return this.OooOoo.Oooo0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int getLineCount() {
        return this.OooOoo.Oooo0O0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1300am(23)
    public float getLineSpacingAdd() {
        return this.OooOoo.Oooo0OO();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1300am(23)
    public float getLineSpacingMultiplier() {
        return this.OooOoo.Oooo0o0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int getMaxLines() {
        return this.OooOoo.Oooo0o();
    }

    public int getScrimAlpha() {
        return this.Oooo0;
    }

    public long getScrimAnimationDuration() {
        return this.Oooo0o0;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.Oooo0oo;
        if (i >= 0) {
            return i + this.OoooO + this.o000oOoO;
        }
        C2109mJ c2109mJ = this.OoooO0O;
        int iOooOOo = c2109mJ != null ? c2109mJ.OooOOo() : 0;
        int iOooooo = C1864jG.Oooooo(this);
        return iOooooo > 0 ? Math.min((iOooooo * 2) + iOooOOo, getHeight()) : getHeight() / 3;
    }

    @InterfaceC0711Ka
    public Drawable getStatusBarScrim() {
        return this.Oooo00o;
    }

    @InterfaceC0711Ka
    public CharSequence getTitle() {
        if (this.OooOooo) {
            return this.OooOoo.Oooo();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.OoooO0;
    }

    @InterfaceC0711Ka
    public TimeInterpolator getTitlePositionInterpolator() {
        return this.OooOoo.Oooo0oo();
    }

    @InterfaceC1485da
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.OooOoo.OoooO0O();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            OooO0OO(appBarLayout);
            C1864jG.o000o00o(this, C1864jG.OoooOOO(appBarLayout));
            if (this.Oooo == null) {
                this.Oooo = new C0361OooO0Oo();
            }
            appBarLayout.OooO0o0(this.Oooo);
            C1864jG.o000O0oO(this);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(@InterfaceC1485da Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.OooOoo.OoooOoo(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.InterfaceC0360OooO0oO interfaceC0360OooO0oO = this.Oooo;
        if (interfaceC0360OooO0oO != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).OooOoo0(interfaceC0360OooO0oO);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C2109mJ c2109mJ = this.OoooO0O;
        if (c2109mJ != null) {
            int iOooOOo = c2109mJ.OooOOo();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!C1864jG.OoooOOO(childAt) && childAt.getTop() < iOooOOo) {
                    C1864jG.o0000oOO(childAt, iOooOOo);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            OooOO0O(getChildAt(i6)).OooO0oo();
        }
        OooOoo0(i, i2, i3, i4, false);
        OooOoo();
        OooOoOO();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            OooOO0O(getChildAt(i7)).OooO00o();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        OooO0Oo();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        C2109mJ c2109mJ = this.OoooO0O;
        int iOooOOo = c2109mJ != null ? c2109mJ.OooOOo() : 0;
        if ((mode == 0 || this.OoooOO0) && iOooOOo > 0) {
            this.OoooO = iOooOOo;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iOooOOo, 1073741824));
        }
        if (this.OoooOOO && this.OooOoo.Oooo0o() > 1) {
            OooOoo();
            OooOoo0(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int iOooOoO = this.OooOoo.OooOoO();
            if (iOooOoO > 1) {
                this.o000oOoO = Math.round(this.OooOoo.OooOoo0()) * (iOooOoO - 1);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.o000oOoO, 1073741824));
            }
        }
        ViewGroup viewGroup = this.OooOo0;
        if (viewGroup != null) {
            View view = this.OooOo0O;
            setMinimumHeight((view == null || view == this) ? OooO0oo(viewGroup) : OooO0oo(view));
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.Oooo00O;
        if (drawable != null) {
            OooOo(drawable, i, i2);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        this.OooOoo.ooOO(i);
    }

    public void setCollapsedTitleTextAppearance(@InterfaceC5439ww int i) {
        this.OooOoo.OoooooO(i);
    }

    public void setCollapsedTitleTextColor(@InterfaceC3158oO0000O int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextSize(float f) {
        this.OooOoo.o00O0O(f);
    }

    public void setCollapsedTitleTypeface(@InterfaceC0711Ka Typeface typeface) {
        this.OooOoo.o00Oo0(typeface);
    }

    public void setContentScrim(@InterfaceC0711Ka Drawable drawable) {
        Drawable drawable2 = this.Oooo00O;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.Oooo00O = drawableMutate;
            if (drawableMutate != null) {
                OooOo(drawableMutate, getWidth(), getHeight());
                this.Oooo00O.setCallback(this);
                this.Oooo00O.setAlpha(this.Oooo0);
            }
            C1864jG.o000Oo0(this);
        }
    }

    public void setContentScrimColor(@InterfaceC3158oO0000O int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(@InterfaceC3612oOOOo00 int i) {
        setContentScrim(C3284oO0O0oO.OooOO0o(getContext(), i));
    }

    public void setExpandedTitleColor(@InterfaceC3158oO0000O int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.OooOoo.o0ooOoO(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.OooOoOO = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.OooOoO = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.OooOo = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.OooOoO0 = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@InterfaceC5439ww int i) {
        this.OooOoo.o00oO0O(i);
    }

    public void setExpandedTitleTextColor(@InterfaceC1485da ColorStateList colorStateList) {
        this.OooOoo.o0ooOOo(colorStateList);
    }

    public void setExpandedTitleTextSize(float f) {
        this.OooOoo.o0OOO0o(f);
    }

    public void setExpandedTitleTypeface(@InterfaceC0711Ka Typeface typeface) {
        this.OooOoo.o0Oo0oo(typeface);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setExtraMultilineHeightEnabled(boolean z) {
        this.OoooOOO = z;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.OoooOO0 = z;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1300am(23)
    public void setHyphenationFrequency(int i) {
        this.OooOoo.o000000(i);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1300am(23)
    public void setLineSpacingAdd(float f) {
        this.OooOoo.o000000o(f);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1300am(23)
    public void setLineSpacingMultiplier(@InterfaceC4054oo000OO(from = 0.0d) float f) {
        this.OooOoo.o00000(f);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setMaxLines(int i) {
        this.OooOoo.o00000O0(i);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.OooOoo.o00000OO(z);
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.Oooo0) {
            if (this.Oooo00O != null && (viewGroup = this.OooOo0) != null) {
                C1864jG.o000Oo0(viewGroup);
            }
            this.Oooo0 = i;
            C1864jG.o000Oo0(this);
        }
    }

    public void setScrimAnimationDuration(@InterfaceC4663ooOoOooO(from = 0) long j) {
        this.Oooo0o0 = j;
    }

    public void setScrimVisibleHeightTrigger(@InterfaceC4663ooOoOooO(from = 0) int i) {
        if (this.Oooo0oo != i) {
            this.Oooo0oo = i;
            OooOoOO();
        }
    }

    public void setScrimsShown(boolean z) {
        OooOo0(z, C1864jG.o0000OO(this) && !isInEditMode());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1300am(23)
    public void setStaticLayoutBuilderConfigurer(@InterfaceC0711Ka InterfaceC0362OooO0o0 interfaceC0362OooO0o0) {
        this.OooOoo.o00000o0(interfaceC0362OooO0o0);
    }

    public void setStatusBarScrim(@InterfaceC0711Ka Drawable drawable) {
        Drawable drawable2 = this.Oooo00o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.Oooo00o = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.Oooo00o.setState(getDrawableState());
                }
                C3603oOOOOoO.OooOOO0(this.Oooo00o, C1864jG.Ooooo0o(this));
                this.Oooo00o.setVisible(getVisibility() == 0, false);
                this.Oooo00o.setCallback(this);
                this.Oooo00o.setAlpha(this.Oooo0);
            }
            C1864jG.o000Oo0(this);
        }
    }

    public void setStatusBarScrimColor(@InterfaceC3158oO0000O int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(@InterfaceC3612oOOOo00 int i) {
        setStatusBarScrim(C3284oO0O0oO.OooOO0o(getContext(), i));
    }

    public void setTitle(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOoo.o0000Ooo(charSequence);
        OooOo0o();
    }

    public void setTitleCollapseMode(int i) {
        this.OoooO0 = i;
        boolean zOooOOOO = OooOOOO();
        this.OooOoo.o0O0O00(zOooOOOO);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            OooO0OO((AppBarLayout) parent);
        }
        if (zOooOOOO && this.Oooo00O == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(@InterfaceC1485da TextUtils.TruncateAt truncateAt) {
        this.OooOoo.o00000oo(truncateAt);
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.OooOooo) {
            this.OooOooo = z;
            OooOo0o();
            OooOoO();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(@InterfaceC0711Ka TimeInterpolator timeInterpolator) {
        this.OooOoo.o00000O(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.Oooo00o;
        if (drawable != null && drawable.isVisible() != z) {
            this.Oooo00o.setVisible(z, false);
        }
        Drawable drawable2 = this.Oooo00O;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.Oooo00O.setVisible(z, false);
    }

    @Override // android.view.View
    public boolean verifyDrawable(@InterfaceC1485da Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.Oooo00O || drawable == this.Oooo00o;
    }

    public OooO00o(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o00O);
    }

    public void setCollapsedTitleTextColor(@InterfaceC1485da ColorStateList colorStateList) {
        this.OooOoo.o0OoOo0(colorStateList);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OooO00o(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = OoooOOo;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOOoo = true;
        this.OooOoo0 = new Rect();
        this.Oooo0oo = -1;
        this.OoooO = 0;
        this.o000oOoO = 0;
        Context context2 = getContext();
        C3102o0ooo0o0 c3102o0ooo0o0 = new C3102o0ooo0o0(this);
        this.OooOoo = c3102o0ooo0o0;
        c3102o0ooo0o0.o00000oO(C2399o00O0oOo.OooO0o0);
        c3102o0ooo0o0.o00000OO(false);
        this.OooOooO = new C3734oOOoo00o(context2);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.o0O0o0o0, i, i2, new int[0]);
        c3102o0ooo0o0.o0ooOoO(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o0O0oo0O, 8388691));
        c3102o0ooo0o0.ooOO(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o0O0o0o, 8388627));
        int dimensionPixelSize = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oooOO0, 0);
        this.OooOoOO = dimensionPixelSize;
        this.OooOoO = dimensionPixelSize;
        this.OooOoO0 = dimensionPixelSize;
        this.OooOo = dimensionPixelSize;
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0oO0o)) {
            this.OooOo = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o0O0oO0o, 0);
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0oO0O)) {
            this.OooOoO = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o0O0oO0O, 0);
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0oO)) {
            this.OooOoO0 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o0O0oO, 0);
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0oO0)) {
            this.OooOoOO = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o0O0oO0, 0);
        }
        this.OooOooo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0oo, true);
        setTitle(typedArrayOooOO0O.getText(C1293ak.OooOOOO.o0O0oOoo));
        c3102o0ooo0o0.o00oO0O(C1293ak.OooOOO.o0O0oOO);
        c3102o0ooo0o0.OoooooO(C5554yj.C5559OooOO0o.o00OO00o);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0oOO0)) {
            c3102o0ooo0o0.o00oO0O(typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.o0O0oOO0, 0));
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0oOo0O0)) {
            c3102o0ooo0o0.OoooooO(typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.o0oOo0O0, 0));
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0ooOO)) {
            setTitleEllipsize(OooO0O0(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o0O0ooOO, -1)));
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0oOO)) {
            c3102o0ooo0o0.o0ooOOo(C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0oOO));
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0o0oO)) {
            c3102o0ooo0o0.o0OoOo0(C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.o0O0o0oO));
        }
        this.Oooo0oo = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.o0O0oOo, -1);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0oOo0)) {
            c3102o0ooo0o0.o00000O0(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o0O0oOo0, 1));
        }
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.o0O0ooO0)) {
            c3102o0ooo0o0.o00000O(AnimationUtils.loadInterpolator(context2, typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.o0O0ooO0, 0)));
        }
        this.Oooo0o0 = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oo0oOOo, 600);
        this.Oooo0o = C5333v7.OooO0oO(context2, C1293ak.OooO0OO.o0oo0OOO, C2399o00O0oOo.OooO0OO);
        this.Oooo0oO = C5333v7.OooO0oO(context2, C1293ak.OooO0OO.o0oo0OOO, C2399o00O0oOo.OooO0Oo);
        setContentScrim(typedArrayOooOO0O.getDrawable(C1293ak.OooOOOO.o0O0o0oo));
        setStatusBarScrim(typedArrayOooOO0O.getDrawable(C1293ak.OooOOOO.o0O0oOoO));
        setTitleCollapseMode(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o0O0oo0, 0));
        this.OooOo00 = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.o0O0ooo0, -1);
        this.OoooOO0 = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0oOOO, false);
        this.OoooOOO = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.o0O0oo00, false);
        typedArrayOooOO0O.recycle();
        setWillNotDraw(false);
        C1864jG.o000oo0o(this, new C0046OooO00o());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new OooO0OO(getContext(), attributeSet);
    }
}
