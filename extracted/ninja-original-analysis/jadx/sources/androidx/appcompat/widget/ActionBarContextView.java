package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0177OooO0o0;
import com.ninja.engine.AbstractC0875OooOOo0;
import com.ninja.engine.AbstractC2274o000O;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C5076rH;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.SG;
import com.ninja.engine.Sz;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class ActionBarContextView extends AbstractC0875OooOOo0 {
    public CharSequence OooOoo;
    public CharSequence OooOoo0;
    public View OooOooO;
    public View OooOooo;
    public TextView Oooo0;
    public View Oooo000;
    public LinearLayout Oooo00O;
    public TextView Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;
    public int Oooo0o;
    public boolean Oooo0o0;

    public class OooO00o implements View.OnClickListener {
        public final /* synthetic */ AbstractC2274o000O OooOOoo;

        public OooO00o(AbstractC2274o000O abstractC2274o000O) {
            this.OooOOoo = abstractC2274o000O;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.OooOOoo.OooO0OO();
        }
    }

    public ActionBarContextView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ boolean OooO() {
        return super.OooO();
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ void OooO0OO(int i) {
        super.OooO0OO(i);
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ boolean OooO0Oo() {
        return super.OooO0Oo();
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public boolean OooO0o() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o.OooOooo();
        }
        return false;
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ void OooO0o0() {
        super.OooO0o0();
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ boolean OooO0oO() {
        return super.OooO0oO();
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public boolean OooO0oo() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o.Oooo00o();
        }
        return false;
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ SG OooOOO(int i, long j) {
        return super.OooOOO(i, j);
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ void OooOOO0() {
        super.OooOOO0();
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public boolean OooOOOO() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o.OoooO00();
        }
        return false;
    }

    public void OooOOOo() {
        if (this.OooOooO == null) {
            OooOo00();
        }
    }

    public final void OooOOo() {
        if (this.Oooo00O == null) {
            LayoutInflater.from(getContext()).inflate(C5554yj.OooOO0.OooO00o, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.Oooo00O = linearLayout;
            this.Oooo00o = (TextView) linearLayout.findViewById(C5554yj.C5557OooO0oO.OooO0oO);
            this.Oooo0 = (TextView) this.Oooo00O.findViewById(C5554yj.C5557OooO0oO.OooO0o);
            if (this.Oooo0O0 != 0) {
                this.Oooo00o.setTextAppearance(getContext(), this.Oooo0O0);
            }
            if (this.Oooo0OO != 0) {
                this.Oooo0.setTextAppearance(getContext(), this.Oooo0OO);
            }
        }
        this.Oooo00o.setText(this.OooOoo0);
        this.Oooo0.setText(this.OooOoo);
        boolean z = !TextUtils.isEmpty(this.OooOoo0);
        boolean z2 = !TextUtils.isEmpty(this.OooOoo);
        this.Oooo0.setVisibility(z2 ? 0 : 8);
        this.Oooo00O.setVisibility((z || z2) ? 0 : 8);
        if (this.Oooo00O.getParent() == null) {
            addView(this.Oooo00O);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    public void OooOOo0(AbstractC2274o000O abstractC2274o000O) {
        View viewInflate;
        androidx.appcompat.widget.OooO00o oooO00o;
        View view = this.OooOooO;
        if (view != null) {
            if (view.getParent() == null) {
                viewInflate = this.OooOooO;
            }
            View viewFindViewById = this.OooOooO.findViewById(C5554yj.C5557OooO0oO.OooOOO0);
            this.OooOooo = viewFindViewById;
            viewFindViewById.setOnClickListener(new OooO00o(abstractC2274o000O));
            C0177OooO0o0 c0177OooO0o0 = (C0177OooO0o0) abstractC2274o000O.OooO0o0();
            oooO00o = this.OooOo0O;
            if (oooO00o != null) {
                oooO00o.OooOoo0();
            }
            androidx.appcompat.widget.OooO00o oooO00o2 = new androidx.appcompat.widget.OooO00o(getContext());
            this.OooOo0O = oooO00o2;
            oooO00o2.Oooo0oo(true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            c0177OooO0o0.OooO0OO(this.OooOo0O, this.OooOo00);
            ActionMenuView actionMenuView = (ActionMenuView) this.OooOo0O.OooOOO0(this);
            this.OooOo0 = actionMenuView;
            actionMenuView.setBackground(null);
            addView(this.OooOo0, layoutParams);
        }
        viewInflate = LayoutInflater.from(getContext()).inflate(this.Oooo0o, (ViewGroup) this, false);
        this.OooOooO = viewInflate;
        addView(viewInflate);
        View viewFindViewById2 = this.OooOooO.findViewById(C5554yj.C5557OooO0oO.OooOOO0);
        this.OooOooo = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new OooO00o(abstractC2274o000O));
        C0177OooO0o0 c0177OooO0o1 = (C0177OooO0o0) abstractC2274o000O.OooO0o0();
        oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            oooO00o.OooOoo0();
        }
        androidx.appcompat.widget.OooO00o oooO00o3 = new androidx.appcompat.widget.OooO00o(getContext());
        this.OooOo0O = oooO00o3;
        oooO00o3.Oooo0oo(true);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        c0177OooO0o1.OooO0OO(this.OooOo0O, this.OooOo00);
        ActionMenuView actionMenuView2 = (ActionMenuView) this.OooOo0O.OooOOO0(this);
        this.OooOo0 = actionMenuView2;
        actionMenuView2.setBackground(null);
        addView(this.OooOo0, layoutParams2);
    }

    public boolean OooOOoo() {
        return this.Oooo0o0;
    }

    public void OooOo00() {
        removeAllViews();
        this.Oooo000 = null;
        this.OooOo0 = null;
        this.OooOo0O = null;
        View view = this.OooOooo;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.OooOoo;
    }

    public CharSequence getTitle() {
        return this.OooOoo0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            oooO00o.OooOooo();
            this.OooOo0O.Oooo000();
        }
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean zOooO0O0 = C5076rH.OooO0O0(this);
        int paddingRight = zOooO0O0 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.OooOooO;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.OooOooO.getLayoutParams();
            int i5 = zOooO0O0 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = zOooO0O0 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iOooOO0O = AbstractC0875OooOOo0.OooOO0O(paddingRight, i5, zOooO0O0);
            paddingRight = AbstractC0875OooOOo0.OooOO0O(iOooOO0O + OooOO0o(this.OooOooO, iOooOO0O, paddingTop, paddingTop2, zOooO0O0), i6, zOooO0O0);
        }
        int iOooOO0o = paddingRight;
        LinearLayout linearLayout = this.Oooo00O;
        if (linearLayout != null && this.Oooo000 == null && linearLayout.getVisibility() != 8) {
            iOooOO0o += OooOO0o(this.Oooo00O, iOooOO0o, paddingTop, paddingTop2, zOooO0O0);
        }
        int i7 = iOooOO0o;
        View view2 = this.Oooo000;
        if (view2 != null) {
            OooOO0o(view2, i7, paddingTop, paddingTop2, zOooO0O0);
        }
        int paddingLeft = zOooO0O0 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.OooOo0;
        if (actionMenuView != null) {
            OooOO0o(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zOooO0O0);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.OooOo0o;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.OooOooO;
        if (view != null) {
            int iOooOO0 = OooOO0(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.OooOooO.getLayoutParams();
            paddingLeft = iOooOO0 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.OooOo0;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = OooOO0(this.OooOo0, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.Oooo00O;
        if (linearLayout != null && this.Oooo000 == null) {
            if (this.Oooo0o0) {
                this.Oooo00O.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.Oooo00O.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.Oooo00O.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = OooOO0(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.Oooo000;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.Oooo000.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.OooOo0o > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0
    public void setContentHeight(int i) {
        this.OooOo0o = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.Oooo000;
        if (view2 != null) {
            removeView(view2);
        }
        this.Oooo000 = view;
        if (view != null && (linearLayout = this.Oooo00O) != null) {
            removeView(linearLayout);
            this.Oooo00O = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.OooOoo = charSequence;
        OooOOo();
    }

    public void setTitle(CharSequence charSequence) {
        this.OooOoo0 = charSequence;
        OooOOo();
        C1864jG.o000Oo00(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.Oooo0o0) {
            requestLayout();
        }
        this.Oooo0o0 = z;
    }

    @Override // com.ninja.engine.AbstractC0875OooOOo0, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.OooOoo);
    }

    public ActionBarContextView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Sz szOooo00O = Sz.Oooo00O(context, attributeSet, C5554yj.OooOOO0.Oooo0O0, i, 0);
        setBackground(szOooo00O.OooO0oo(C5554yj.OooOOO0.Oooo0OO));
        this.Oooo0O0 = szOooo00O.OooOo0(C5554yj.OooOOO0.Oooo, 0);
        this.Oooo0OO = szOooo00O.OooOo0(C5554yj.OooOOO0.Oooo0oo, 0);
        this.OooOo0o = szOooo00O.OooOOo0(C5554yj.OooOOO0.Oooo0oO, 0);
        this.Oooo0o = szOooo00O.OooOo0(C5554yj.OooOOO0.Oooo0o, C5554yj.OooOO0.OooO0o);
        szOooo00O.Oooo0();
    }
}
