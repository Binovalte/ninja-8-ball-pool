package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.OooOO0;
import com.ninja.engine.A9;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C4659ooOoOoOO;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3458oOO000;
import com.ninja.engine.InterfaceC3464oOO0000o;
import com.ninja.engine.InterfaceC5453x9;
import com.ninja.engine.InterfaceC5519y9;
import com.ninja.engine.InterfaceC5589z9;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC3464oOO0000o, InterfaceC5589z9, InterfaceC5453x9, InterfaceC5519y9 {
    public static final String OoooOo0 = "ActionBarOverlayLayout";
    public static final int OoooOoO = 600;
    public static final int[] OoooOoo = {C5554yj.OooO0O0.OooO0Oo, R.attr.windowContentOverlay};
    public static final C2109mJ Ooooo00 = new C2109mJ.OooO0O0().OooO0oo(C4659ooOoOoOO.OooO0Oo(0, 1, 0, 1)).OooO00o();
    public static final Rect Ooooo0o = new Rect();
    public int OooOOoo;
    public Drawable OooOo;
    public ContentFrameLayout OooOo0;
    public int OooOo00;
    public ActionBarContainer OooOo0O;
    public InterfaceC3458oOO000 OooOo0o;
    public boolean OooOoO;
    public boolean OooOoO0;
    public boolean OooOoOO;
    public int OooOoo;
    public boolean OooOoo0;
    public int OooOooO;
    public final Rect OooOooo;

    @InterfaceC1485da
    public C2109mJ Oooo;
    public final Rect Oooo0;
    public final Rect Oooo000;
    public final Rect Oooo00O;
    public final Rect Oooo00o;
    public final Rect Oooo0O0;
    public final Rect Oooo0OO;

    @InterfaceC1485da
    public C2109mJ Oooo0o;
    public final Rect Oooo0o0;

    @InterfaceC1485da
    public C2109mJ Oooo0oO;

    @InterfaceC1485da
    public C2109mJ Oooo0oo;
    public final AnimatorListenerAdapter OoooO;
    public OverScroller OoooO0;
    public InterfaceC0181OooO0Oo OoooO00;
    public ViewPropertyAnimator OoooO0O;
    public final Runnable OoooOO0;
    public final A9 OoooOOO;
    public final OooO0o OoooOOo;
    public final Runnable o000oOoO;

    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.OoooO0O = null;
            actionBarOverlayLayout.OooOoo0 = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.OoooO0O = null;
            actionBarOverlayLayout.OooOoo0 = false;
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.OooOoO();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.OoooO0O = actionBarOverlayLayout.OooOo0O.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.OoooO);
        }
    }

    public class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.OooOoO();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.OoooO0O = actionBarOverlayLayout.OooOo0O.animate().translationY(-ActionBarOverlayLayout.this.OooOo0O.getHeight()).setListener(ActionBarOverlayLayout.this.OoooO);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0181OooO0Oo {
        void OooO00o();

        void OooO0O0();

        void OooO0OO(boolean z);

        void OooO0Oo();

        void OooO0o(int i);

        void OooO0o0();
    }

    public static final class OooO0o extends View {
        public OooO0o(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$OooO0o0, reason: case insensitive filesystem */
    public static class C0182OooO0o0 extends ViewGroup.MarginLayoutParams {
        public C0182OooO0o0(int i, int i2) {
            super(i, i2);
        }

        public C0182OooO0o0(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0182OooO0o0(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0182OooO0o0(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public ActionBarOverlayLayout(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // com.ninja.engine.InterfaceC5519y9
    public void OooO(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        OooOOo(view, i, i2, i3, i4, i5);
    }

    public final void OooO00o() {
        OooOoO();
        this.o000oOoO.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final boolean OooO0O0(@InterfaceC1485da View view, @InterfaceC1485da Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        C0182OooO0o0 c0182OooO0o0 = (C0182OooO0o0) view.getLayoutParams();
        if (z) {
            int i = ((ViewGroup.MarginLayoutParams) c0182OooO0o0).leftMargin;
            int i2 = rect.left;
            if (i != i2) {
                ((ViewGroup.MarginLayoutParams) c0182OooO0o0).leftMargin = i2;
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        if (z2) {
            int i3 = ((ViewGroup.MarginLayoutParams) c0182OooO0o0).topMargin;
            int i4 = rect.top;
            if (i3 != i4) {
                ((ViewGroup.MarginLayoutParams) c0182OooO0o0).topMargin = i4;
                z5 = true;
            }
        }
        if (z4) {
            int i5 = ((ViewGroup.MarginLayoutParams) c0182OooO0o0).rightMargin;
            int i6 = rect.right;
            if (i5 != i6) {
                ((ViewGroup.MarginLayoutParams) c0182OooO0o0).rightMargin = i6;
                z5 = true;
            }
        }
        if (z3) {
            int i7 = ((ViewGroup.MarginLayoutParams) c0182OooO0o0).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c0182OooO0o0).bottomMargin = i8;
                return true;
            }
        }
        return z5;
    }

    public final boolean OooO0OO() {
        C1864jG.OooOOOO(this.OoooOOo, Ooooo00, this.Oooo00o);
        return !this.Oooo00o.equals(Ooooo0o);
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void OooO0Oo(Menu menu, OooOO0.OooO00o oooO00o) {
        Oooo000();
        this.OooOo0o.OooO0Oo(menu, oooO00o);
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void OooO0o() {
        Oooo000();
        this.OooOo0o.OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public boolean OooO0o0() {
        Oooo000();
        return this.OooOo0o.OooO0o0();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public boolean OooO0oO() {
        Oooo000();
        return this.OooOo0o.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public boolean OooO0oo() {
        Oooo000();
        return this.OooOo0o.OooO0oo();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public boolean OooOO0() {
        Oooo000();
        return this.OooOo0o.OooOO0();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public boolean OooOO0O() {
        Oooo000();
        return this.OooOo0o.OooOO0O();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public boolean OooOO0o() {
        Oooo000();
        return this.OooOo0o.OooOO0o();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void OooOOO(SparseArray<Parcelable> sparseArray) {
        Oooo000();
        this.OooOo0o.OooOoO0(sparseArray);
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public boolean OooOOO0() {
        Oooo000();
        return this.OooOo0o.OooOOO0();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void OooOOOO(int i) {
        Oooo000();
        if (i == 2) {
            this.OooOo0o.OoooO0();
        } else if (i == 5) {
            this.OooOo0o.OoooO();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void OooOOOo() {
        Oooo000();
        this.OooOo0o.OooOOOO();
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOOo(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void OooOOo0(SparseArray<Parcelable> sparseArray) {
        Oooo000();
        this.OooOo0o.Oooo0o0(sparseArray);
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public boolean OooOOoo(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOo, reason: merged with bridge method [inline-methods] */
    public C0182OooO0o0 generateLayoutParams(AttributeSet attributeSet) {
        return new C0182OooO0o0(getContext(), attributeSet);
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo0(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo00(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo0O(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOo0o, reason: merged with bridge method [inline-methods] */
    public C0182OooO0o0 generateDefaultLayoutParams() {
        return new C0182OooO0o0(-1, -1);
    }

    public void OooOoO() {
        removeCallbacks(this.OoooOO0);
        removeCallbacks(this.o000oOoO);
        ViewPropertyAnimator viewPropertyAnimator = this.OoooO0O;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC3458oOO000 OooOoO0(View view) {
        if (view instanceof InterfaceC3458oOO000) {
            return (InterfaceC3458oOO000) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    public final void OooOoOO(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(OoooOoo);
        this.OooOOoo = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.OooOo = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.OoooO0 = new OverScroller(context);
    }

    public boolean OooOoo() {
        return this.OooOoO0;
    }

    public boolean OooOoo0() {
        return this.OooOoOO;
    }

    public final void OooOooO() {
        OooOoO();
        postDelayed(this.o000oOoO, 600L);
    }

    public final void OooOooo() {
        OooOoO();
        postDelayed(this.OoooOO0, 600L);
    }

    public void Oooo000() {
        if (this.OooOo0 == null) {
            this.OooOo0 = (ContentFrameLayout) findViewById(C5554yj.C5557OooO0oO.OooO0O0);
            this.OooOo0O = (ActionBarContainer) findViewById(C5554yj.C5557OooO0oO.OooO0OO);
            this.OooOo0o = OooOoO0(findViewById(C5554yj.C5557OooO0oO.OooO00o));
        }
    }

    public final void Oooo00O() {
        OooOoO();
        this.OoooOO0.run();
    }

    public final boolean Oooo00o(float f) {
        this.OoooO0.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.OoooO0.getFinalY() > this.OooOo0O.getHeight();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0182OooO0o0;
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        super.draw(canvas);
        if (this.OooOo != null) {
            int bottom = this.OooOo0O.getVisibility() == 0 ? (int) (this.OooOo0O.getBottom() + this.OooOo0O.getTranslationY() + 0.5f) : 0;
            this.OooOo.setBounds(0, bottom, getWidth(), this.OooOo.getIntrinsicHeight() + bottom);
            this.OooOo.draw(canvas);
        }
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.OooOo0O;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup, com.ninja.engine.InterfaceC5589z9
    public int getNestedScrollAxes() {
        return this.OoooOOO.OooO00o();
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public CharSequence getTitle() {
        Oooo000();
        return this.OooOo0o.getTitle();
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public WindowInsets onApplyWindowInsets(@InterfaceC1485da WindowInsets windowInsets) {
        Oooo000();
        C2109mJ c2109mJOooo0o0 = C2109mJ.Oooo0o0(windowInsets, this);
        boolean zOooO0O0 = OooO0O0(this.OooOo0O, new Rect(c2109mJOooo0o0.OooOOOo(), c2109mJOooo0o0.OooOOo(), c2109mJOooo0o0.OooOOo0(), c2109mJOooo0o0.OooOOOO()), true, true, false, true);
        C1864jG.OooOOOO(this, c2109mJOooo0o0, this.OooOooo);
        Rect rect = this.OooOooo;
        C2109mJ c2109mJOooOo = c2109mJOooo0o0.OooOo(rect.left, rect.top, rect.right, rect.bottom);
        this.Oooo0o = c2109mJOooOo;
        boolean z = true;
        if (!this.Oooo0oO.equals(c2109mJOooOo)) {
            this.Oooo0oO = this.Oooo0o;
            zOooO0O0 = true;
        }
        if (this.Oooo000.equals(this.OooOooo)) {
            z = zOooO0O0;
        } else {
            this.Oooo000.set(this.OooOooo);
        }
        if (z) {
            requestLayout();
        }
        return c2109mJOooo0o0.OooO00o().OooO0OO().OooO0O0().Oooo0O0();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        OooOoOO(getContext());
        C1864jG.o000O0oO(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OooOoO();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0182OooO0o0 c0182OooO0o0 = (C0182OooO0o0) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c0182OooO0o0).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c0182OooO0o0).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredHeight;
        C2109mJ c2109mJOooO00o;
        Oooo000();
        measureChildWithMargins(this.OooOo0O, i, 0, i2, 0);
        C0182OooO0o0 c0182OooO0o0 = (C0182OooO0o0) this.OooOo0O.getLayoutParams();
        int iMax = Math.max(0, this.OooOo0O.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0182OooO0o0).leftMargin + ((ViewGroup.MarginLayoutParams) c0182OooO0o0).rightMargin);
        int iMax2 = Math.max(0, this.OooOo0O.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0182OooO0o0).topMargin + ((ViewGroup.MarginLayoutParams) c0182OooO0o0).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.OooOo0O.getMeasuredState());
        boolean z = (C1864jG.o000000o(this) & 256) != 0;
        if (z) {
            measuredHeight = this.OooOOoo;
            if (this.OooOoO && this.OooOo0O.getTabContainer() != null) {
                measuredHeight += this.OooOOoo;
            }
        } else {
            measuredHeight = this.OooOo0O.getVisibility() != 8 ? this.OooOo0O.getMeasuredHeight() : 0;
        }
        this.Oooo00O.set(this.OooOooo);
        this.Oooo0oo = this.Oooo0o;
        if (this.OooOoO0 || z || !OooO0OO()) {
            c2109mJOooO00o = new C2109mJ.OooO0O0(this.Oooo0oo).OooO0oo(C4659ooOoOoOO.OooO0Oo(this.Oooo0oo.OooOOOo(), this.Oooo0oo.OooOOo() + measuredHeight, this.Oooo0oo.OooOOo0(), this.Oooo0oo.OooOOOO())).OooO00o();
        } else {
            Rect rect = this.Oooo00O;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            c2109mJOooO00o = this.Oooo0oo.OooOo(0, measuredHeight, 0, 0);
        }
        this.Oooo0oo = c2109mJOooO00o;
        OooO0O0(this.OooOo0, this.Oooo00O, true, true, true, true);
        if (!this.Oooo.equals(this.Oooo0oo)) {
            C2109mJ c2109mJ = this.Oooo0oo;
            this.Oooo = c2109mJ;
            C1864jG.OooOOOo(this.OooOo0, c2109mJ);
        }
        measureChildWithMargins(this.OooOo0, i, 0, i2, 0);
        C0182OooO0o0 c0182OooO0o1 = (C0182OooO0o0) this.OooOo0.getLayoutParams();
        int iMax3 = Math.max(iMax, this.OooOo0.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0182OooO0o1).leftMargin + ((ViewGroup.MarginLayoutParams) c0182OooO0o1).rightMargin);
        int iMax4 = Math.max(iMax2, this.OooOo0.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0182OooO0o1).topMargin + ((ViewGroup.MarginLayoutParams) c0182OooO0o1).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.OooOo0.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.OooOoOO || !z) {
            return false;
        }
        if (Oooo00o(f2)) {
            OooO00o();
        } else {
            Oooo00O();
        }
        this.OooOoo0 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.OooOoo + i2;
        this.OooOoo = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.OoooOOO.OooO0O0(view, view2, i);
        this.OooOoo = getActionBarHideOffset();
        OooOoO();
        InterfaceC0181OooO0Oo interfaceC0181OooO0Oo = this.OoooO00;
        if (interfaceC0181OooO0Oo != null) {
            interfaceC0181OooO0Oo.OooO0o0();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.OooOo0O.getVisibility() != 0) {
            return false;
        }
        return this.OooOoOO;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onStopNestedScroll(View view) {
        if (this.OooOoOO && !this.OooOoo0) {
            if (this.OooOoo <= this.OooOo0O.getHeight()) {
                OooOooo();
            } else {
                OooOooO();
            }
        }
        InterfaceC0181OooO0Oo interfaceC0181OooO0Oo = this.OoooO00;
        if (interfaceC0181OooO0Oo != null) {
            interfaceC0181OooO0Oo.OooO0O0();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        Oooo000();
        int i2 = this.OooOooO ^ i;
        this.OooOooO = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        InterfaceC0181OooO0Oo interfaceC0181OooO0Oo = this.OoooO00;
        if (interfaceC0181OooO0Oo != null) {
            interfaceC0181OooO0Oo.OooO0OO(!z2);
            if (z || !z2) {
                this.OoooO00.OooO00o();
            } else {
                this.OoooO00.OooO0Oo();
            }
        }
        if ((i2 & 256) == 0 || this.OoooO00 == null) {
            return;
        }
        C1864jG.o000O0oO(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.OooOo00 = i;
        InterfaceC0181OooO0Oo interfaceC0181OooO0Oo = this.OoooO00;
        if (interfaceC0181OooO0Oo != null) {
            interfaceC0181OooO0Oo.OooO0o(i);
        }
    }

    public void setActionBarHideOffset(int i) {
        OooOoO();
        this.OooOo0O.setTranslationY(-Math.max(0, Math.min(i, this.OooOo0O.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0181OooO0Oo interfaceC0181OooO0Oo) {
        this.OoooO00 = interfaceC0181OooO0Oo;
        if (getWindowToken() != null) {
            this.OoooO00.OooO0o(this.OooOo00);
            int i = this.OooOooO;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                C1864jG.o000O0oO(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.OooOoO = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.OooOoOO) {
            this.OooOoOO = z;
            if (z) {
                return;
            }
            OooOoO();
            setActionBarHideOffset(0);
        }
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void setIcon(int i) {
        Oooo000();
        this.OooOo0o.setIcon(i);
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void setLogo(int i) {
        Oooo000();
        this.OooOo0o.setLogo(i);
    }

    public void setOverlayMode(boolean z) {
        this.OooOoO0 = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void setUiOptions(int i) {
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void setWindowCallback(Window.Callback callback) {
        Oooo000();
        this.OooOo0o.setWindowCallback(callback);
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void setWindowTitle(CharSequence charSequence) {
        Oooo000();
        this.OooOo0o.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo00 = 0;
        this.OooOooo = new Rect();
        this.Oooo000 = new Rect();
        this.Oooo00O = new Rect();
        this.Oooo00o = new Rect();
        this.Oooo0 = new Rect();
        this.Oooo0O0 = new Rect();
        this.Oooo0OO = new Rect();
        this.Oooo0o0 = new Rect();
        C2109mJ c2109mJ = C2109mJ.OooO0OO;
        this.Oooo0o = c2109mJ;
        this.Oooo0oO = c2109mJ;
        this.Oooo0oo = c2109mJ;
        this.Oooo = c2109mJ;
        this.OoooO = new OooO00o();
        this.OoooOO0 = new OooO0O0();
        this.o000oOoO = new OooO0OO();
        OooOoOO(context);
        this.OoooOOO = new A9(this);
        OooO0o oooO0o = new OooO0o(context);
        this.OoooOOo = oooO0o;
        addView(oooO0o);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0182OooO0o0(layoutParams);
    }

    @Override // com.ninja.engine.InterfaceC3464oOO0000o
    public void setIcon(Drawable drawable) {
        Oooo000();
        this.OooOo0o.setIcon(drawable);
    }
}
