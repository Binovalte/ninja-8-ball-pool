package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ninja.engine.C2280o000O0O0;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class ActionBarContainer extends FrameLayout {
    public boolean OooOOoo;
    public Drawable OooOo;
    public View OooOo0;
    public View OooOo00;
    public View OooOo0O;
    public Drawable OooOo0o;
    public boolean OooOoO;
    public Drawable OooOoO0;
    public boolean OooOoOO;
    public int OooOoo0;

    @InterfaceC1300am(21)
    public static class OooO00o {
        public static void OooO00o(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public final int OooO00o(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public final boolean OooO0O0(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.OooOo0o;
        if (drawable != null && drawable.isStateful()) {
            this.OooOo0o.setState(getDrawableState());
        }
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null && drawable2.isStateful()) {
            this.OooOo.setState(getDrawableState());
        }
        Drawable drawable3 = this.OooOoO0;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.OooOoO0.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.OooOo00;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.OooOo0o;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.OooOoO0;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.OooOo0 = findViewById(C5554yj.C5557OooO0oO.OooO00o);
        this.OooOo0O = findViewById(C5554yj.C5557OooO0oO.OooO0oo);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.OooOOoo || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z, i, i2, i3, i4);
        View view2 = this.OooOo00;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            int measuredHeight2 = measuredHeight - view2.getMeasuredHeight();
            int i5 = layoutParams.bottomMargin;
            view2.layout(i, measuredHeight2 - i5, i3, measuredHeight - i5);
        }
        if (this.OooOoO) {
            Drawable drawable3 = this.OooOoO0;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.OooOo0o != null) {
                if (this.OooOo0.getVisibility() == 0) {
                    drawable2 = this.OooOo0o;
                    left = this.OooOo0.getLeft();
                    top = this.OooOo0.getTop();
                    right = this.OooOo0.getRight();
                    view = this.OooOo0;
                } else {
                    View view3 = this.OooOo0O;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.OooOo0o.setBounds(0, 0, 0, 0);
                    } else {
                        drawable2 = this.OooOo0o;
                        left = this.OooOo0O.getLeft();
                        top = this.OooOo0O.getTop();
                        right = this.OooOo0O.getRight();
                        view = this.OooOo0O;
                    }
                    z3 = true;
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z3 = true;
            }
            this.OooOoOO = z4;
            if (!z4 || (drawable = this.OooOo) == null) {
                z2 = z3;
            } else {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iOooO00o;
        View view;
        int size;
        int i3;
        if (this.OooOo0 == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.OooOoo0) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.OooOo0 == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View view2 = this.OooOo00;
        if (view2 == null || view2.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (OooO0O0(this.OooOo0)) {
            if (OooO0O0(this.OooOo0O)) {
                iOooO00o = 0;
            } else {
                view = this.OooOo0O;
            }
            if (mode == Integer.MIN_VALUE) {
                size = View.MeasureSpec.getSize(i2);
            } else {
                size = Integer.MAX_VALUE;
            }
            setMeasuredDimension(getMeasuredWidth(), Math.min(iOooO00o + OooO00o(this.OooOo00), size));
        }
        view = this.OooOo0;
        iOooO00o = OooO00o(view);
        if (mode == Integer.MIN_VALUE) {
            size = View.MeasureSpec.getSize(i2);
        } else {
            size = Integer.MAX_VALUE;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iOooO00o + OooO00o(this.OooOo00), size));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.OooOo0o;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.OooOo0o);
        }
        this.OooOo0o = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.OooOo0;
            if (view != null) {
                this.OooOo0o.setBounds(view.getLeft(), this.OooOo0.getTop(), this.OooOo0.getRight(), this.OooOo0.getBottom());
            }
        }
        boolean z = false;
        if (!this.OooOoO ? !(this.OooOo0o != null || this.OooOo != null) : this.OooOoO0 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        OooO00o.OooO00o(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.OooOoO0;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.OooOoO0);
        }
        this.OooOoO0 = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.OooOoO && (drawable2 = this.OooOoO0) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.OooOoO ? !(this.OooOo0o != null || this.OooOo != null) : this.OooOoO0 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        OooO00o.OooO00o(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.OooOo;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.OooOo);
        }
        this.OooOo = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.OooOoOO && (drawable2 = this.OooOo) != null) {
                drawable2.setBounds(this.OooOo00.getLeft(), this.OooOo00.getTop(), this.OooOo00.getRight(), this.OooOo00.getBottom());
            }
        }
        boolean z = false;
        if (!this.OooOoO ? !(this.OooOo0o != null || this.OooOo != null) : this.OooOoO0 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        OooO00o.OooO00o(this);
    }

    public void setTabContainer(C0198OooO0o0 c0198OooO0o0) {
        View view = this.OooOo00;
        if (view != null) {
            removeView(view);
        }
        this.OooOo00 = c0198OooO0o0;
        if (c0198OooO0o0 != null) {
            addView(c0198OooO0o0);
            ViewGroup.LayoutParams layoutParams = c0198OooO0o0.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            c0198OooO0o0.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.OooOOoo = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.OooOo0o;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.OooOo;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.OooOoO0;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(@InterfaceC1485da Drawable drawable) {
        return (drawable == this.OooOo0o && !this.OooOoO) || (drawable == this.OooOo && this.OooOoOO) || ((drawable == this.OooOoO0 && this.OooOoO) || super.verifyDrawable(drawable));
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C2280o000O0O0(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.OooO00o);
        this.OooOo0o = typedArrayObtainStyledAttributes.getDrawable(C5554yj.OooOOO0.OooO0O0);
        this.OooOo = typedArrayObtainStyledAttributes.getDrawable(C5554yj.OooOOO0.OooO0Oo);
        this.OooOoo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5554yj.OooOOO0.OooOOOO, -1);
        boolean z = true;
        if (getId() == C5554yj.C5557OooO0oO.Ooooooo) {
            this.OooOoO = true;
            this.OooOoO0 = typedArrayObtainStyledAttributes.getDrawable(C5554yj.OooOOO0.OooO0OO);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.OooOoO ? this.OooOo0o != null || this.OooOo != null : this.OooOoO0 != null) {
            z = false;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }
}
