package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import com.ninja.engine.A9;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1322b7;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2263o0000o0O;
import com.ninja.engine.C2802o0Oo0oO0;
import com.ninja.engine.C3519oOO0o0o;
import com.ninja.engine.C3710oOOoOOO;
import com.ninja.engine.C4024ok;
import com.ninja.engine.C5395w9;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1082To;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3521oOO0o0oO;
import com.ninja.engine.InterfaceC5269u9;
import com.ninja.engine.InterfaceC5519y9;
import com.ninja.engine.PH;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC5519y9, InterfaceC5269u9, InterfaceC1082To {
    public static final float OoooOOO = 0.5f;
    public static final String OoooOOo = "NestedScrollView";
    public static final int OoooOo0 = 250;
    public static final float OoooOoO = 0.015f;
    public static final float OoooOoo = 0.35f;
    public static final float Ooooo0o = 4.0f;
    public static final int OooooO0 = -1;
    public static final int o000oOoO = 250;
    public final float OooOOoo;

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public EdgeEffect OooOo;
    public final Rect OooOo0;
    public long OooOo00;
    public OverScroller OooOo0O;

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public EdgeEffect OooOo0o;
    public boolean OooOoO;
    public int OooOoO0;
    public boolean OooOoOO;
    public boolean OooOoo;
    public View OooOoo0;
    public VelocityTracker OooOooO;
    public boolean OooOooo;
    public final A9 Oooo;
    public int Oooo0;
    public boolean Oooo000;
    public int Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public final int[] Oooo0OO;
    public int Oooo0o;
    public final int[] Oooo0o0;
    public int Oooo0oO;
    public OooO0o Oooo0oo;

    @PH
    public final C0227OooO0Oo OoooO;
    public float OoooO0;
    public final C5395w9 OoooO00;
    public InterfaceC0228OooO0o0 OoooO0O;

    @PH
    public C3519oOO0o0o OoooOO0;
    public static final float Ooooo00 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final OooO00o OooooOO = new OooO00o();
    public static final int[] OooooOo = {R.attr.fillViewport};

    public static class OooO00o extends C0918OoooOOo {
        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0o(View view, AccessibilityEvent accessibilityEvent) {
            super.OooO0o(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            C2263o0000o0O.Oooo0oO(accessibilityEvent, nestedScrollView.getScrollX());
            C2263o0000o0O.Oooo(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            int scrollRange;
            super.OooO0oO(view, c2247o0000OOO);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            c2247o0000OOO.o0000oOO(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            c2247o0000OOO.oooo00o(true);
            if (nestedScrollView.getScrollY() > 0) {
                c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.OooOOoo);
                c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.OooOooO);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.OooOOo);
                c2247o0000OOO.OooO0O0(C2247o0000OOO.OooO00o.Oooo000);
            }
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooOO0(View view, int i, Bundle bundle) {
            if (super.OooOO0(view, i, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i != 4096) {
                if (i == 8192 || i == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.OooooOO(0, iMax, true);
                    return true;
                }
                if (i != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.OooooOO(0, iMin, true);
            return true;
        }
    }

    @InterfaceC1300am(21)
    public static class OooO0O0 {
        public static boolean OooO00o(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    @InterfaceC1300am(35)
    public static final class OooO0OO {
        public static void OooO00o(View view, float f) {
            try {
                view.setFrameContentVelocity(f);
            } catch (LinkageError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$OooO0Oo, reason: case insensitive filesystem */
    public class C0227OooO0Oo implements InterfaceC3521oOO0o0oO {
        public C0227OooO0Oo() {
        }

        @Override // com.ninja.engine.InterfaceC3521oOO0o0oO
        public boolean OooO00o(float f) {
            if (f == 0.0f) {
                return false;
            }
            OooO0OO();
            NestedScrollView.this.OooOoO((int) f);
            return true;
        }

        @Override // com.ninja.engine.InterfaceC3521oOO0o0oO
        public float OooO0O0() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // com.ninja.engine.InterfaceC3521oOO0o0oO
        public void OooO0OO() {
            NestedScrollView.this.OooOo0O.abortAnimation();
        }
    }

    public static class OooO0o extends View.BaseSavedState {
        public static final Parcelable.Creator<OooO0o> CREATOR = new OooO00o();
        public int OooOOoo;

        public class OooO00o implements Parcelable.Creator<OooO0o> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO0o createFromParcel(Parcel parcel) {
                return new OooO0o(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO0o[] newArray(int i) {
                return new OooO0o[i];
            }
        }

        public OooO0o(Parcel parcel) {
            super(parcel);
            this.OooOOoo = parcel.readInt();
        }

        @InterfaceC1485da
        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.OooOOoo + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOOoo);
        }

        public OooO0o(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC0228OooO0o0 {
        void OooO00o(@InterfaceC1485da NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    public NestedScrollView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private static int OooOOO0(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    public static boolean Oooo0OO(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && Oooo0OO((View) parent, view2);
    }

    @Override // com.ninja.engine.InterfaceC5519y9
    public void OooO(@InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5, @InterfaceC1485da int[] iArr) {
        Oooo0o(i4, i5, iArr);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public boolean OooO00o(int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr, int i5) {
        return this.OoooO00.OooO0oO(i, i2, i3, i4, iArr, i5);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public boolean OooO0O0(int i, int i2, @InterfaceC0711Ka int[] iArr, @InterfaceC0711Ka int[] iArr2, int i3) {
        return this.OoooO00.OooO0Oo(i, i2, iArr, iArr2, i3);
    }

    @Override // com.ninja.engine.InterfaceC5269u9
    public void OooO0OO(int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr, int i5, @InterfaceC1485da int[] iArr2) {
        this.OoooO00.OooO0o0(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public boolean OooO0Oo(int i) {
        return this.OoooO00.OooOO0o(i);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public boolean OooO0o(int i, int i2) {
        return this.OoooO00.OooOOoo(i, i2);
    }

    public final void OooO0o0() {
        this.OooOo0O.abortAnimation();
        OooO0oO(1);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public void OooO0oO(int i) {
        this.OoooO00.OooOo0(i);
    }

    public boolean OooOO0(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !Oooo0o0(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            OoooOO0(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.OooOo0);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.OooOo0);
            OoooOO0(OooOOO(this.OooOo0), 0, 1, true);
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && Oooo0(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final boolean OooOO0O() {
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0) {
            return overScrollMode == 1 && getScrollRange() > 0;
        }
        return true;
    }

    public final boolean OooOO0o() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public int OooOOO(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    public int OooOOOO(int i) {
        int height = getHeight();
        if (i > 0 && C3710oOOoOOO.OooO0Oo(this.OooOo0o) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * C3710oOOoOOO.OooOO0(this.OooOo0o, ((-i) * 4.0f) / height, 0.5f));
            if (iRound != i) {
                this.OooOo0o.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || C3710oOOoOOO.OooO0Oo(this.OooOo) == 0.0f) {
            return i;
        }
        float f = height;
        int iRound2 = Math.round((f / 4.0f) * C3710oOOoOOO.OooOO0(this.OooOo, (i * 4.0f) / f, 0.5f));
        if (iRound2 != i) {
            this.OooOo.finish();
        }
        return i - iRound2;
    }

    public final void OooOOOo(int i) {
        if (i != 0) {
            if (this.Oooo000) {
                OoooOo0(0, i);
            } else {
                scrollBy(0, i);
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOOo(@InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5) {
        Oooo0o(i4, i5, null);
    }

    public final boolean OooOOo0(int i) {
        EdgeEffect edgeEffect;
        if (C3710oOOoOOO.OooO0Oo(this.OooOo0o) != 0.0f) {
            if (OoooOOo(this.OooOo0o, i)) {
                edgeEffect = this.OooOo0o;
                edgeEffect.onAbsorb(i);
            } else {
                i = -i;
                OooOoO(i);
            }
        } else {
            if (C3710oOOoOOO.OooO0Oo(this.OooOo) == 0.0f) {
                return false;
            }
            i = -i;
            if (OoooOOo(this.OooOo, i)) {
                edgeEffect = this.OooOo;
                edgeEffect.onAbsorb(i);
            } else {
                OooOoO(i);
            }
        }
        return true;
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public boolean OooOOoo(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    public boolean OooOo(@InterfaceC1485da KeyEvent keyEvent) {
        this.OooOo0.setEmpty();
        int i = 130;
        if (!OooOO0o()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 19) {
            if (keyCode != 20) {
                if (keyCode != 62) {
                    if (keyCode != 92) {
                        if (keyCode != 93) {
                            if (keyCode == 122) {
                                Oooo(33);
                                return false;
                            }
                            if (keyCode != 123) {
                                return false;
                            }
                        }
                    }
                } else if (keyEvent.isShiftPressed()) {
                    i = 33;
                }
                Oooo(i);
                return false;
            }
            if (!keyEvent.isAltPressed()) {
                return OooOO0(130);
            }
            return OooOoOO(130);
        }
        if (!keyEvent.isAltPressed()) {
            return OooOO0(33);
        }
        return OooOoOO(33);
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo0(@InterfaceC1485da View view, int i) {
        this.Oooo.OooO0o0(view, i);
        OooO0oO(i);
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo00(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        this.Oooo.OooO0OO(view, view2, i, i2);
        OooO0o(2, i2);
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo0O(@InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr, int i3) {
        OooO0O0(i, i2, iArr, null, i3);
    }

    public final void OooOo0o() {
        this.Oooo0O0 = -1;
        this.OooOoo = false;
        OoooO00();
        OooO0oO(0);
        this.OooOo0o.onRelease();
        this.OooOo.onRelease();
    }

    public void OooOoO(int i) {
        if (getChildCount() > 0) {
            this.OooOo0O.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            OoooO0O(true);
            if (C2802o0Oo0oO0.OooOOO0()) {
                OooO0OO.OooO00o(this, Math.abs(this.OooOo0O.getCurrVelocity()));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    public final View OooOoO0(boolean z, int i, int i2) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = focusables.get(i3);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i < bottom && top < i2) {
                boolean z3 = i < top && bottom < i2;
                if (view == null) {
                    view = view2;
                    z2 = z3;
                } else {
                    boolean z4 = (z && top < view.getTop()) || (!z && bottom > view.getBottom());
                    if (z2) {
                        if (z3 && z4) {
                            view = view2;
                        }
                    } else if (z3) {
                        view = view2;
                        z2 = true;
                    } else if (z4) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    public boolean OooOoOO(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.OooOo0;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.OooOo0.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.OooOo0;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.OooOo0;
        return OoooO(i, rect3.top, rect3.bottom);
    }

    public final boolean OooOoo(int i, int i2) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight();
    }

    public final float OooOoo0(int i) {
        double dLog = Math.log((Math.abs(i) * 0.35f) / (this.OooOOoo * 0.015f));
        float f = Ooooo00;
        return (float) (((double) (this.OooOOoo * 0.015f)) * Math.exp((((double) f) / (((double) f) - 1.0d)) * dLog));
    }

    public final void OooOooO() {
        VelocityTracker velocityTracker = this.OooOooO;
        if (velocityTracker == null) {
            this.OooOooO = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public final void OooOooo() {
        this.OooOo0O = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.Oooo00O = viewConfiguration.getScaledTouchSlop();
        this.Oooo00o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.Oooo0 = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public boolean Oooo(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.OooOo0.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.OooOo0;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.OooOo0.top = getScrollY() - height;
            Rect rect2 = this.OooOo0;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.OooOo0;
        int i2 = rect3.top;
        int i3 = height + i2;
        rect3.bottom = i3;
        return OoooO(i, i2, i3);
    }

    public final boolean Oooo0(View view) {
        return !Oooo0o0(view, 0, getHeight());
    }

    public final void Oooo000() {
        if (this.OooOooO == null) {
            this.OooOooO = VelocityTracker.obtain();
        }
    }

    public final void Oooo00O(int i, int i2) {
        this.OooOoO0 = i;
        this.Oooo0O0 = i2;
        OooO0o(2, 0);
    }

    public boolean Oooo00o() {
        return this.OooOooo;
    }

    public boolean Oooo0O0() {
        return this.Oooo000;
    }

    public final void Oooo0o(int i, int i2, @InterfaceC0711Ka int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.OoooO00.OooO0o0(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    public final boolean Oooo0o0(View view, int i, int i2) {
        view.getDrawingRect(this.OooOo0);
        offsetDescendantRectToMyCoords(view, this.OooOo0);
        return this.OooOo0.bottom + i >= getScrollY() && this.OooOo0.top - i <= getScrollY() + i2;
    }

    public final void Oooo0oO(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.Oooo0O0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.OooOoO0 = (int) motionEvent.getY(i);
            this.Oooo0O0 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.OooOooO;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0057  */
    /* JADX WARN: Code duplicated, block: B:40:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x005c  */
    /* JADX WARN: Code duplicated, block: B:42:0x005e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0061  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083 A[ADDED_TO_REGION] */
    public boolean Oooo0oo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        boolean z2;
        boolean z3;
        int overScrollMode = getOverScrollMode();
        boolean z4 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z5 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z6 = overScrollMode == 0 || (overScrollMode == 1 && z4);
        boolean z7 = overScrollMode == 0 || (overScrollMode == 1 && z5);
        int i9 = i3 + i;
        int i10 = !z6 ? 0 : i7;
        int i11 = i4 + i2;
        int i12 = !z7 ? 0 : i8;
        int i13 = -i10;
        int i14 = i10 + i5;
        int i15 = -i12;
        int i16 = i12 + i6;
        if (i9 <= i14) {
            if (i9 < i13) {
                i9 = i13;
            } else {
                z2 = false;
            }
            if (i11 > i16) {
                if (i11 < i15) {
                    i11 = i15;
                } else {
                    z3 = false;
                }
                if (z3 && !OooO0Oo(1)) {
                    this.OooOo0O.springBack(i9, i11, 0, 0, 0, getScrollRange());
                }
                onOverScrolled(i9, i11, z2, z3);
                return !z2 || z3;
            }
            i11 = i16;
            z3 = true;
            if (z3) {
                this.OooOo0O.springBack(i9, i11, 0, 0, 0, getScrollRange());
            }
            onOverScrolled(i9, i11, z2, z3);
            if (z2) {
            }
        }
        i9 = i14;
        z2 = true;
        if (i11 > i16) {
            if (i11 < i15) {
                i11 = i15;
            } else {
                z3 = false;
            }
            if (z3) {
                this.OooOo0O.springBack(i9, i11, 0, 0, 0, getScrollRange());
            }
            onOverScrolled(i9, i11, z2, z3);
            if (z2) {
            }
        }
        i11 = i16;
        z3 = true;
        if (z3) {
            this.OooOo0O.springBack(i9, i11, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i9, i11, z2, z3);
        if (z2) {
        }
    }

    public final boolean OoooO(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View viewOooOoO0 = OooOoO0(z2, i2, i3);
        if (viewOooOoO0 == null) {
            viewOooOoO0 = this;
        }
        if (i2 < scrollY || i3 > i4) {
            OoooOO0(z2 ? i2 - scrollY : i3 - i4, 0, 1, true);
            z = true;
        }
        if (viewOooOoO0 != findFocus()) {
            viewOooOoO0.requestFocus(i);
        }
        return z;
    }

    public final int OoooO0(int i, float f) {
        float fOooOO0;
        EdgeEffect edgeEffect;
        float width = f / getWidth();
        float height = i / getHeight();
        float f2 = 0.0f;
        if (C3710oOOoOOO.OooO0Oo(this.OooOo0o) != 0.0f) {
            fOooOO0 = -C3710oOOoOOO.OooOO0(this.OooOo0o, -height, width);
            if (C3710oOOoOOO.OooO0Oo(this.OooOo0o) == 0.0f) {
                edgeEffect = this.OooOo0o;
                edgeEffect.onRelease();
            }
            f2 = fOooOO0;
        } else if (C3710oOOoOOO.OooO0Oo(this.OooOo) != 0.0f) {
            fOooOO0 = C3710oOOoOOO.OooOO0(this.OooOo, height, 1.0f - width);
            if (C3710oOOoOOO.OooO0Oo(this.OooOo) == 0.0f) {
                edgeEffect = this.OooOo;
                edgeEffect.onRelease();
            }
            f2 = fOooOO0;
        }
        int iRound = Math.round(f2 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    public final void OoooO00() {
        VelocityTracker velocityTracker = this.OooOooO;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.OooOooO = null;
        }
    }

    public final void OoooO0O(boolean z) {
        if (z) {
            OooO0o(2, 1);
        } else {
            OooO0oO(1);
        }
        this.Oooo0oO = getScrollY();
        postInvalidateOnAnimation();
    }

    public final int OoooOO0(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        EdgeEffect edgeEffect;
        VelocityTracker velocityTracker;
        if (i3 == 1) {
            OooO0o(2, i3);
        }
        boolean z2 = false;
        if (OooO0O0(0, i, this.Oooo0o0, this.Oooo0OO, i3)) {
            i4 = i - this.Oooo0o0[1];
            i5 = this.Oooo0OO[1];
        } else {
            i4 = i;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z3 = OooOO0O() && !z;
        boolean z4 = Oooo0oo(0, i4, 0, scrollY, 0, scrollRange, 0, 0, true) && !OooO0Oo(i3);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.Oooo0o0;
        iArr[1] = 0;
        OooO0OO(0, scrollY2, 0, i4 - scrollY2, this.Oooo0OO, i3, iArr);
        int i6 = i5 + this.Oooo0OO[1];
        int i7 = i4 - this.Oooo0o0[1];
        int i8 = scrollY + i7;
        if (i8 < 0) {
            if (z3) {
                C3710oOOoOOO.OooOO0(this.OooOo0o, (-i7) / getHeight(), i2 / getWidth());
                if (!this.OooOo.isFinished()) {
                    edgeEffect = this.OooOo;
                    edgeEffect.onRelease();
                }
            }
        } else if (i8 > scrollRange && z3) {
            C3710oOOoOOO.OooOO0(this.OooOo, i7 / getHeight(), 1.0f - (i2 / getWidth()));
            if (!this.OooOo0o.isFinished()) {
                edgeEffect = this.OooOo0o;
                edgeEffect.onRelease();
            }
        }
        if (this.OooOo0o.isFinished() && this.OooOo.isFinished()) {
            z2 = z4;
        } else {
            postInvalidateOnAnimation();
        }
        if (z2 && i3 == 0 && (velocityTracker = this.OooOooO) != null) {
            velocityTracker.clear();
        }
        if (i3 == 1) {
            OooO0oO(i3);
            this.OooOo0o.onRelease();
            this.OooOo.onRelease();
        }
        return i6;
    }

    public final boolean OoooOOO(Rect rect, boolean z) {
        int iOooOOO = OooOOO(rect);
        boolean z2 = iOooOOO != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iOooOOO);
            } else {
                OoooOo0(0, iOooOOO);
            }
        }
        return z2;
    }

    public final boolean OoooOOo(@InterfaceC1485da EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        return OooOoo0(-i) < C3710oOOoOOO.OooO0Oo(edgeEffect) * ((float) getHeight());
    }

    public final void OoooOo0(int i, int i2) {
        OoooOoo(i, i2, 250, false);
    }

    public final void OoooOoO(int i, int i2, int i3) {
        OoooOoo(i, i2, i3, false);
    }

    public final void OoooOoo(int i, int i2, int i3, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.OooOo00 > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.OooOo0O.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY, i3);
            OoooO0O(z);
        } else {
            if (!this.OooOo0O.isFinished()) {
                OooO0o0();
            }
            scrollBy(i, i2);
        }
        this.OooOo00 = AnimationUtils.currentAnimationTimeMillis();
    }

    public final void Ooooo00(int i, int i2) {
        OooooO0(i, i2, 250, false);
    }

    public final void Ooooo0o(int i, int i2, int i3) {
        OooooO0(i, i2, i3, false);
    }

    public void OooooO0(int i, int i2, int i3, boolean z) {
        OoooOoo(i - getScrollX(), i2 - getScrollY(), i3, z);
    }

    public void OooooOO(int i, int i2, boolean z) {
        OooooO0(i, i2, 250, z);
    }

    public final boolean OooooOo(MotionEvent motionEvent) {
        boolean z;
        if (C3710oOOoOOO.OooO0Oo(this.OooOo0o) != 0.0f) {
            C3710oOOoOOO.OooOO0(this.OooOo0o, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        if (C3710oOOoOOO.OooO0Oo(this.OooOo) == 0.0f) {
            return z;
        }
        C3710oOOoOOO.OooOO0(this.OooOo, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(@InterfaceC1485da View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        EdgeEffect edgeEffect;
        if (this.OooOo0O.isFinished()) {
            return;
        }
        this.OooOo0O.computeScrollOffset();
        int currY = this.OooOo0O.getCurrY();
        int iOooOOOO = OooOOOO(currY - this.Oooo0oO);
        this.Oooo0oO = currY;
        int[] iArr = this.Oooo0o0;
        iArr[1] = 0;
        OooO0O0(0, iOooOOOO, iArr, null, 1);
        int i = iOooOOOO - this.Oooo0o0[1];
        int scrollRange = getScrollRange();
        if (C2802o0Oo0oO0.OooOOO0()) {
            OooO0OO.OooO00o(this, Math.abs(this.OooOo0O.getCurrVelocity()));
        }
        if (i != 0) {
            int scrollY = getScrollY();
            Oooo0oo(0, i, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i2 = i - scrollY2;
            int[] iArr2 = this.Oooo0o0;
            iArr2[1] = 0;
            OooO0OO(0, scrollY2, 0, i2, this.Oooo0OO, 1, iArr2);
            i = i2 - this.Oooo0o0[1];
        }
        if (i != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i < 0) {
                    if (this.OooOo0o.isFinished()) {
                        edgeEffect = this.OooOo0o;
                        edgeEffect.onAbsorb((int) this.OooOo0O.getCurrVelocity());
                    }
                } else if (this.OooOo.isFinished()) {
                    edgeEffect = this.OooOo;
                    edgeEffect.onAbsorb((int) this.OooOo0O.getCurrVelocity());
                }
            }
            OooO0o0();
        }
        if (this.OooOo0O.isFinished()) {
            OooO0oO(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || OooOo(keyEvent);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.OoooO00.OooO00o(f, f2, z);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.OoooO00.OooO0O0(f, f2);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean dispatchNestedPreScroll(int i, int i2, @InterfaceC0711Ka int[] iArr, @InterfaceC0711Ka int[] iArr2) {
        return OooO0O0(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr) {
        return this.OoooO00.OooO0o(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public void draw(@InterfaceC1485da Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.OooOo0o.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (OooO0O0.OooO00o(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (OooO0O0.OooO00o(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.OooOo0o.setSize(width, height);
            if (this.OooOo0o.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.OooOo.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (OooO0O0.OooO00o(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (OooO0O0.OooO00o(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.OooOo.setSize(width2, height2);
        if (this.OooOo.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup, com.ninja.engine.InterfaceC5589z9
    public int getNestedScrollAxes() {
        return this.Oooo.OooO00o();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @PH
    public float getVerticalScrollFactorCompat() {
        if (this.OoooO0 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.OoooO0 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.OoooO0;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean hasNestedScrollingParent() {
        return OooO0Oo(0);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean isNestedScrollingEnabled() {
        return this.OoooO00.OooOOO0();
    }

    @Override // android.view.ViewGroup
    public void measureChild(@InterfaceC1485da View view, int i, int i2) {
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void o000oOoO(View view) {
        view.getDrawingRect(this.OooOo0);
        offsetDescendantRectToMyCoords(view, this.OooOo0);
        int iOooOOO = OooOOO(this.OooOo0);
        if (iOooOOO != 0) {
            scrollBy(0, iOooOOO);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.OooOoOO = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(@InterfaceC1485da MotionEvent motionEvent) {
        int i;
        float axisValue;
        int width;
        if (motionEvent.getAction() == 8 && !this.OooOoo) {
            if (C1322b7.OooOO0o(motionEvent, 2)) {
                i = 9;
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if (C1322b7.OooOO0o(motionEvent, 4194304)) {
                axisValue = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i = 26;
            } else {
                i = 0;
                axisValue = 0.0f;
                width = 0;
            }
            if (axisValue != 0.0f) {
                OoooOO0(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, C1322b7.OooOO0o(motionEvent, 8194));
                if (i != 0) {
                    this.OoooOO0.OooO0oO(motionEvent, i);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@InterfaceC1485da MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.OooOoo) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            int y = (int) motionEvent.getY();
            if (OooOoo((int) motionEvent.getX(), y)) {
                this.OooOoO0 = y;
                this.Oooo0O0 = motionEvent.getPointerId(0);
                OooOooO();
                this.OooOooO.addMovement(motionEvent);
                this.OooOo0O.computeScrollOffset();
                if (!OooooOo(motionEvent) && this.OooOo0O.isFinished()) {
                    z = false;
                }
                this.OooOoo = z;
                OooO0o(2, 0);
            } else {
                if (!OooooOo(motionEvent) && this.OooOo0O.isFinished()) {
                    z = false;
                }
                this.OooOoo = z;
                OoooO00();
            }
        } else if (i == 1) {
            this.OooOoo = false;
            this.Oooo0O0 = -1;
            OoooO00();
            if (this.OooOo0O.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            OooO0oO(0);
        } else if (i == 2) {
            int i2 = this.Oooo0O0;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Invalid pointerId=");
                    sb.append(i2);
                    sb.append(" in onInterceptTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y2 - this.OooOoO0) > this.Oooo00O && (2 & getNestedScrollAxes()) == 0) {
                        this.OooOoo = true;
                        this.OooOoO0 = y2;
                        Oooo000();
                        this.OooOooO.addMovement(motionEvent);
                        this.Oooo0o = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i == 3) {
            this.OooOoo = false;
            this.Oooo0O0 = -1;
            OoooO00();
            if (this.OooOo0O.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            OooO0oO(0);
        } else if (i == 6) {
            Oooo0oO(motionEvent);
        }
        return this.OooOoo;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = 0;
        this.OooOoO = false;
        View view = this.OooOoo0;
        if (view != null && Oooo0OO(view, this)) {
            o000oOoO(this.OooOoo0);
        }
        this.OooOoo0 = null;
        if (!this.OooOoOO) {
            if (this.Oooo0oo != null) {
                scrollTo(getScrollX(), this.Oooo0oo.OooOOoo);
                this.Oooo0oo = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iOooOOO0 = OooOOO0(scrollY, paddingTop, measuredHeight);
            if (iOooOOO0 != scrollY) {
                scrollTo(getScrollX(), iOooOOO0);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.OooOoOO = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.OooOooo && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onNestedFling(@InterfaceC1485da View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        OooOoO((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onNestedPreFling(@InterfaceC1485da View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedPreScroll(@InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr) {
        OooOo0O(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedScroll(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        Oooo0o(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedScrollAccepted(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i) {
        OooOo00(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i) : focusFinder.findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || Oooo0(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof OooO0o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooO0o oooO0o = (OooO0o) parcelable;
        super.onRestoreInstanceState(oooO0o.getSuperState());
        this.Oooo0oo = oooO0o;
        requestLayout();
    }

    @Override // android.view.View
    @InterfaceC1485da
    public Parcelable onSaveInstanceState() {
        OooO0o oooO0o = new OooO0o(super.onSaveInstanceState());
        oooO0o.OooOOoo = getScrollY();
        return oooO0o;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        InterfaceC0228OooO0o0 interfaceC0228OooO0o0 = this.OoooO0O;
        if (interfaceC0228OooO0o0 != null) {
            interfaceC0228OooO0o0.OooO00o(this, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !Oooo0o0(viewFindFocus, 0, i4)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.OooOo0);
        offsetDescendantRectToMyCoords(viewFindFocus, this.OooOo0);
        OooOOOo(OooOOO(this.OooOo0));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onStartNestedScroll(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i) {
        return OooOOoo(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onStopNestedScroll(@InterfaceC1485da View view) {
        OooOo0(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    @Override // android.view.View
    public boolean onTouchEvent(@InterfaceC1485da MotionEvent motionEvent) {
        ViewParent parent;
        Oooo000();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Oooo0o = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.Oooo0o);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.OooOooO;
                velocityTracker.computeCurrentVelocity(1000, this.Oooo0);
                int yVelocity = (int) velocityTracker.getYVelocity(this.Oooo0O0);
                if (Math.abs(yVelocity) >= this.Oooo00o) {
                    if (!OooOOo0(yVelocity)) {
                        int i = -yVelocity;
                        float f = i;
                        if (!dispatchNestedPreFling(0.0f, f)) {
                            dispatchNestedFling(0.0f, f, true);
                            OooOoO(i);
                        }
                    }
                } else if (this.OooOo0O.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                OooOo0o();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.Oooo0O0);
                if (iFindPointerIndex == -1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Invalid pointerId=");
                    sb.append(this.Oooo0O0);
                    sb.append(" in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i2 = this.OooOoO0 - y;
                    int iOoooO0 = i2 - OoooO0(i2, motionEvent.getX(iFindPointerIndex));
                    if (!this.OooOoo && Math.abs(iOoooO0) > this.Oooo00O) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.OooOoo = true;
                        int i3 = this.Oooo00O;
                        iOoooO0 = iOoooO0 > 0 ? iOoooO0 - i3 : iOoooO0 + i3;
                    }
                    if (this.OooOoo) {
                        int iOoooOO0 = OoooOO0(iOoooO0, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.OooOoO0 = y - iOoooOO0;
                        this.Oooo0o += iOoooOO0;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.OooOoo && getChildCount() > 0 && this.OooOo0O.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                OooOo0o();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.OooOoO0 = (int) motionEvent.getY(actionIndex);
                this.Oooo0O0 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                Oooo0oO(motionEvent);
                this.OooOoO0 = (int) motionEvent.getY(motionEvent.findPointerIndex(this.Oooo0O0));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.OooOoo && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.OooOo0O.isFinished()) {
                OooO0o0();
            }
            Oooo00O((int) motionEvent.getY(), motionEvent.getPointerId(0));
        }
        VelocityTracker velocityTracker2 = this.OooOooO;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.OooOoO) {
            this.OooOoo0 = view2;
        } else {
            o000oOoO(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(@InterfaceC1485da View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return OoooOOO(rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            OoooO00();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.OooOoO = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iOooOOO0 = OooOOO0(i, width, width2);
            int iOooOOO1 = OooOOO0(i2, height, height2);
            if (iOooOOO0 == getScrollX() && iOooOOO1 == getScrollY()) {
                return;
            }
            super.scrollTo(iOooOOO0, iOooOOO1);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.OooOooo) {
            this.OooOooo = z;
            requestLayout();
        }
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public void setNestedScrollingEnabled(boolean z) {
        this.OoooO00.OooOOOo(z);
    }

    public void setOnScrollChangeListener(@InterfaceC0711Ka InterfaceC0228OooO0o0 interfaceC0228OooO0o0) {
        this.OoooO0O = interfaceC0228OooO0o0;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.Oooo000 = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean startNestedScroll(int i) {
        return OooO0o(i, 0);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public void stopNestedScroll() {
        OooO0oO(0);
    }

    public NestedScrollView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C4024ok.OooO00o.OooOOOO);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i);
    }

    public NestedScrollView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0 = new Rect();
        this.OooOoO = true;
        this.OooOoOO = false;
        this.OooOoo0 = null;
        this.OooOoo = false;
        this.Oooo000 = true;
        this.Oooo0O0 = -1;
        this.Oooo0OO = new int[2];
        this.Oooo0o0 = new int[2];
        C0227OooO0Oo c0227OooO0Oo = new C0227OooO0Oo();
        this.OoooO = c0227OooO0Oo;
        this.OoooOO0 = new C3519oOO0o0o(getContext(), c0227OooO0Oo);
        this.OooOo0o = C3710oOOoOOO.OooO00o(context, attributeSet);
        this.OooOo = C3710oOOoOOO.OooO00o(context, attributeSet);
        this.OooOOoo = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        OooOooo();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooooOo, i, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.Oooo = new A9(this);
        this.OoooO00 = new C5395w9(this);
        setNestedScrollingEnabled(true);
        C1864jG.o000OOO(this, OooooOO);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }
}
