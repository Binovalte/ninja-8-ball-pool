package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.ninja.engine.AbstractC2290o000OO0O;
import com.ninja.engine.C2286o000O0oO;
import com.ninja.engine.C2477o00o0;
import com.ninja.engine.C2515o00oO000;
import com.ninja.engine.C4945pA;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.Sz;

/* JADX INFO: renamed from: androidx.appcompat.widget.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C0198OooO0o0 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    public static final String OooOooO = "ScrollingTabContainerView";
    public static final Interpolator OooOooo = new DecelerateInterpolator();
    public static final int Oooo000 = 200;
    public Runnable OooOOoo;
    public int OooOo;
    public C0197OooO0Oo OooOo0;
    public OooO0OO OooOo00;
    public Spinner OooOo0O;
    public boolean OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;
    public final C0007OooO0o0 OooOoo;
    public ViewPropertyAnimator OooOoo0;

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0o0$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ View OooOOoo;

        public OooO00o(View view) {
            this.OooOOoo = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0198OooO0o0.this.smoothScrollTo(this.OooOOoo.getLeft() - ((C0198OooO0o0.this.getWidth() - this.OooOOoo.getWidth()) / 2), 0);
            C0198OooO0o0.this.OooOOoo = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0o0$OooO0O0 */
    public class OooO0O0 extends BaseAdapter {
        public OooO0O0() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C0198OooO0o0.this.OooOo0.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((C0199OooO0Oo) C0198OooO0o0.this.OooOo0.getChildAt(i)).OooO0O0();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return C0198OooO0o0.this.OooO0oO((AbstractC2290o000OO0O.OooO0o) getItem(i), true);
            }
            ((C0199OooO0Oo) view).OooO00o((AbstractC2290o000OO0O.OooO0o) getItem(i));
            return view;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0o0$OooO0OO */
    public class OooO0OO implements View.OnClickListener {
        public OooO0OO() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((C0199OooO0Oo) view).OooO0O0().OooO0oO();
            int childCount = C0198OooO0o0.this.OooOo0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = C0198OooO0o0.this.OooOo0.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0o0$OooO0Oo, reason: case insensitive filesystem */
    public class C0199OooO0Oo extends LinearLayout {
        public static final String OooOoO0 = "androidx.appcompat.app.ActionBar$Tab";
        public final int[] OooOOoo;
        public TextView OooOo0;
        public AbstractC2290o000OO0O.OooO0o OooOo00;
        public ImageView OooOo0O;
        public View OooOo0o;

        public C0199OooO0Oo(Context context, AbstractC2290o000OO0O.OooO0o oooO0o, boolean z) {
            super(context, null, C5554yj.OooO0O0.OooO0oo);
            int[] iArr = {R.attr.background};
            this.OooOOoo = iArr;
            this.OooOo00 = oooO0o;
            Sz szOooo00O = Sz.Oooo00O(context, null, iArr, C5554yj.OooO0O0.OooO0oo, 0);
            if (szOooo00O.OooOoo(0)) {
                setBackgroundDrawable(szOooo00O.OooO0oo(0));
            }
            szOooo00O.Oooo0();
            if (z) {
                setGravity(8388627);
            }
            OooO0OO();
        }

        public void OooO00o(AbstractC2290o000OO0O.OooO0o oooO0o) {
            this.OooOo00 = oooO0o;
            OooO0OO();
        }

        public AbstractC2290o000OO0O.OooO0o OooO0O0() {
            return this.OooOo00;
        }

        public void OooO0OO() {
            AbstractC2290o000OO0O.OooO0o oooO0o = this.OooOo00;
            View viewOooO0O0 = oooO0o.OooO0O0();
            if (viewOooO0O0 != null) {
                ViewParent parent = viewOooO0O0.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewOooO0O0);
                    }
                    addView(viewOooO0O0);
                }
                this.OooOo0o = viewOooO0O0;
                TextView textView = this.OooOo0;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.OooOo0O;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.OooOo0O.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.OooOo0o;
            if (view != null) {
                removeView(view);
                this.OooOo0o = null;
            }
            Drawable drawableOooO0OO = oooO0o.OooO0OO();
            CharSequence charSequenceOooO0o = oooO0o.OooO0o();
            if (drawableOooO0OO != null) {
                if (this.OooOo0O == null) {
                    C2477o00o0 c2477o00o0 = new C2477o00o0(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    c2477o00o0.setLayoutParams(layoutParams);
                    addView(c2477o00o0, 0);
                    this.OooOo0O = c2477o00o0;
                }
                this.OooOo0O.setImageDrawable(drawableOooO0OO);
                this.OooOo0O.setVisibility(0);
            } else {
                ImageView imageView2 = this.OooOo0O;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.OooOo0O.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(charSequenceOooO0o);
            if (z) {
                if (this.OooOo0 == null) {
                    C2515o00oO000 c2515o00oO000 = new C2515o00oO000(getContext(), null, C5554yj.OooO0O0.OooO);
                    c2515o00oO000.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    c2515o00oO000.setLayoutParams(layoutParams2);
                    addView(c2515o00oO000);
                    this.OooOo0 = c2515o00oO000;
                }
                this.OooOo0.setText(charSequenceOooO0o);
                this.OooOo0.setVisibility(0);
            } else {
                TextView textView2 = this.OooOo0;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.OooOo0.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.OooOo0O;
            if (imageView3 != null) {
                imageView3.setContentDescription(oooO0o.OooO00o());
            }
            C4945pA.OooO00o(this, z ? null : oooO0o.OooO00o());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(OooOoO0);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(OooOoO0);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (C0198OooO0o0.this.OooOo > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = C0198OooO0o0.this.OooOo;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0o0$OooO0o0, reason: collision with other inner class name */
    public class C0007OooO0o0 extends AnimatorListenerAdapter {
        public boolean OooO00o = false;
        public int OooO0O0;

        public C0007OooO0o0() {
        }

        public C0007OooO0o0 OooO00o(ViewPropertyAnimator viewPropertyAnimator, int i) {
            this.OooO0O0 = i;
            C0198OooO0o0.this.OooOoo0 = viewPropertyAnimator;
            return this;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO00o = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.OooO00o) {
                return;
            }
            C0198OooO0o0 c0198OooO0o0 = C0198OooO0o0.this;
            c0198OooO0o0.OooOoo0 = null;
            c0198OooO0o0.setVisibility(this.OooO0O0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0198OooO0o0.this.setVisibility(0);
            this.OooO00o = false;
        }
    }

    public C0198OooO0o0(@InterfaceC1485da Context context) {
        super(context);
        this.OooOoo = new C0007OooO0o0();
        setHorizontalScrollBarEnabled(false);
        C2286o000O0oO c2286o000O0oOOooO0O0 = C2286o000O0oO.OooO0O0(context);
        setContentHeight(c2286o000O0oOOooO0O0.OooO0o());
        this.OooOoO0 = c2286o000O0oOOooO0O0.OooO0o0();
        C0197OooO0Oo c0197OooO0OoOooO0o = OooO0o();
        this.OooOo0 = c0197OooO0OoOooO0o;
        addView(c0197OooO0OoOooO0o, new ViewGroup.LayoutParams(-2, -1));
    }

    public final void OooO() {
        if (OooO0oo()) {
            return;
        }
        if (this.OooOo0O == null) {
            this.OooOo0O = OooO0o0();
        }
        removeView(this.OooOo0);
        addView(this.OooOo0O, new ViewGroup.LayoutParams(-2, -1));
        if (this.OooOo0O.getAdapter() == null) {
            this.OooOo0O.setAdapter((SpinnerAdapter) new OooO0O0());
        }
        Runnable runnable = this.OooOOoo;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.OooOOoo = null;
        }
        this.OooOo0O.setSelection(this.OooOoOO);
    }

    public void OooO00o(AbstractC2290o000OO0O.OooO0o oooO0o, int i, boolean z) {
        C0199OooO0Oo c0199OooO0OoOooO0oO = OooO0oO(oooO0o, false);
        this.OooOo0.addView(c0199OooO0OoOooO0oO, i, new C0197OooO0Oo.OooO0O0(0, -1, 1.0f));
        Spinner spinner = this.OooOo0O;
        if (spinner != null) {
            ((OooO0O0) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z) {
            c0199OooO0OoOooO0oO.setSelected(true);
        }
        if (this.OooOo0o) {
            requestLayout();
        }
    }

    public void OooO0O0(AbstractC2290o000OO0O.OooO0o oooO0o, boolean z) {
        C0199OooO0Oo c0199OooO0OoOooO0oO = OooO0oO(oooO0o, false);
        this.OooOo0.addView(c0199OooO0OoOooO0oO, new C0197OooO0Oo.OooO0O0(0, -1, 1.0f));
        Spinner spinner = this.OooOo0O;
        if (spinner != null) {
            ((OooO0O0) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z) {
            c0199OooO0OoOooO0oO.setSelected(true);
        }
        if (this.OooOo0o) {
            requestLayout();
        }
    }

    public void OooO0OO(int i) {
        View childAt = this.OooOo0.getChildAt(i);
        Runnable runnable = this.OooOOoo;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        OooO00o oooO00o = new OooO00o(childAt);
        this.OooOOoo = oooO00o;
        post(oooO00o);
    }

    public void OooO0Oo(int i) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimator = this.OooOoo0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            viewPropertyAnimatorAlpha = animate().alpha(1.0f);
        } else {
            viewPropertyAnimatorAlpha = animate().alpha(0.0f);
        }
        viewPropertyAnimatorAlpha.setDuration(200L);
        viewPropertyAnimatorAlpha.setInterpolator(OooOooo);
        viewPropertyAnimatorAlpha.setListener(this.OooOoo.OooO00o(viewPropertyAnimatorAlpha, i));
        viewPropertyAnimatorAlpha.start();
    }

    public final C0197OooO0Oo OooO0o() {
        C0197OooO0Oo c0197OooO0Oo = new C0197OooO0Oo(getContext(), null, C5554yj.OooO0O0.OooO0oO);
        c0197OooO0Oo.setMeasureWithLargestChildEnabled(true);
        c0197OooO0Oo.setGravity(17);
        c0197OooO0Oo.setLayoutParams(new C0197OooO0Oo.OooO0O0(-2, -1));
        return c0197OooO0Oo;
    }

    public final Spinner OooO0o0() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, C5554yj.OooO0O0.OooOOO0);
        appCompatSpinner.setLayoutParams(new C0197OooO0Oo.OooO0O0(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    public C0199OooO0Oo OooO0oO(AbstractC2290o000OO0O.OooO0o oooO0o, boolean z) {
        C0199OooO0Oo c0199OooO0Oo = new C0199OooO0Oo(getContext(), oooO0o, z);
        if (z) {
            c0199OooO0Oo.setBackgroundDrawable(null);
            c0199OooO0Oo.setLayoutParams(new AbsListView.LayoutParams(-1, this.OooOoO));
        } else {
            c0199OooO0Oo.setFocusable(true);
            if (this.OooOo00 == null) {
                this.OooOo00 = new OooO0OO();
            }
            c0199OooO0Oo.setOnClickListener(this.OooOo00);
        }
        return c0199OooO0Oo;
    }

    public final boolean OooO0oo() {
        Spinner spinner = this.OooOo0O;
        return spinner != null && spinner.getParent() == this;
    }

    public final boolean OooOO0() {
        if (!OooO0oo()) {
            return false;
        }
        removeView(this.OooOo0O);
        addView(this.OooOo0, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.OooOo0O.getSelectedItemPosition());
        return false;
    }

    public void OooOO0O() {
        this.OooOo0.removeAllViews();
        Spinner spinner = this.OooOo0O;
        if (spinner != null) {
            ((OooO0O0) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.OooOo0o) {
            requestLayout();
        }
    }

    public void OooOO0o(int i) {
        this.OooOo0.removeViewAt(i);
        Spinner spinner = this.OooOo0O;
        if (spinner != null) {
            ((OooO0O0) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.OooOo0o) {
            requestLayout();
        }
    }

    public void OooOOO0(int i) {
        ((C0199OooO0Oo) this.OooOo0.getChildAt(i)).OooO0OO();
        Spinner spinner = this.OooOo0O;
        if (spinner != null) {
            ((OooO0O0) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.OooOo0o) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.OooOOoo;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C2286o000O0oO c2286o000O0oOOooO0O0 = C2286o000O0oO.OooO0O0(getContext());
        setContentHeight(c2286o000O0oOOooO0O0.OooO0o());
        this.OooOoO0 = c2286o000O0oOOooO0O0.OooO0o0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.OooOOoo;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ((C0199OooO0Oo) view).OooO0O0().OooO0oO();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iMin;
        int mode = View.MeasureSpec.getMode(i);
        boolean z = mode == 1073741824;
        setFillViewport(z);
        int childCount = this.OooOo0.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            iMin = -1;
        } else {
            if (childCount > 2) {
                this.OooOo = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.OooOo = View.MeasureSpec.getSize(i) / 2;
            }
            iMin = Math.min(this.OooOo, this.OooOoO0);
        }
        this.OooOo = iMin;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.OooOoO, 1073741824);
        if (z || !this.OooOo0o) {
            OooOO0();
        } else {
            this.OooOo0.measure(0, iMakeMeasureSpec);
            if (this.OooOo0.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                OooO();
            } else {
                OooOO0();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.OooOoOO);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z) {
        this.OooOo0o = z;
    }

    public void setContentHeight(int i) {
        this.OooOoO = i;
        requestLayout();
    }

    public void setTabSelected(int i) {
        this.OooOoOO = i;
        int childCount = this.OooOo0.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.OooOo0.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                OooO0OO(i);
            }
            i2++;
        }
        Spinner spinner = this.OooOo0O;
        if (spinner == null || i < 0) {
            return;
        }
        spinner.setSelection(i);
    }
}
