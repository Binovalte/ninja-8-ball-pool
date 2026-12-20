package com.ninja.engine;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@NG.InterfaceC0794OooO0o0
public class Gx extends HorizontalScrollView {
    public static final int o00000 = 1;
    public static final int o000000 = 0;
    public static final int o000000O = 1;
    public static final int o000000o = 0;
    public static final int o00000O = 0;
    public static final int o00000O0 = 2;
    public static final int o00000OO = 1;
    public static final int o00000Oo = 2;
    public static final int o00000o0 = 3;
    public static final int o00000oO = 1;
    public static final int o00000oo = 2;
    public static final int o0000Ooo = 0;
    public static final int o000OOo = 2;

    @InterfaceC3525oOO0oO00(unit = 0)
    public static final int o00oO0O = 56;

    @InterfaceC3525oOO0oO00(unit = 0)
    public static final int o00oO0o = 48;

    @InterfaceC3525oOO0oO00(unit = 0)
    public static final int o00ooo = 72;
    public static final int o0O0O00 = 1;
    public static final String o0OO00O = "TabLayout";
    public static final int o0OOO0o = -1;

    @InterfaceC3525oOO0oO00(unit = 0)
    public static final int o0ooOO0 = 16;
    public static final int o0ooOOo = -1;
    public static final int o0ooOoO = 300;

    @InterfaceC3525oOO0oO00(unit = 0)
    public static final int oo000o = 8;
    public static final int oo0o0Oo = 0;
    public int OooOOoo;
    public int OooOo;

    @InterfaceC0711Ka
    public OooO OooOo0;
    public final ArrayList<OooO> OooOo00;

    @InterfaceC1485da
    public final C0613OooO0oo OooOo0O;
    public int OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public final int OooOoOO;
    public int OooOoo;
    public final int OooOoo0;
    public ColorStateList OooOooO;
    public ColorStateList OooOooo;
    public final int Oooo;
    public PorterDuff.Mode Oooo0;
    public ColorStateList Oooo000;

    @InterfaceC1485da
    public Drawable Oooo00O;
    public int Oooo00o;
    public float Oooo0O0;
    public float Oooo0OO;
    public final int Oooo0o;
    public float Oooo0o0;
    public int Oooo0oO;
    public final int Oooo0oo;
    public int OoooO;
    public int OoooO0;
    public final int OoooO00;
    public int OoooO0O;
    public int OoooOO0;
    public boolean OoooOOO;
    public boolean OoooOOo;
    public int OoooOo0;
    public int OoooOoO;
    public boolean OoooOoo;
    public Ex Ooooo00;
    public final TimeInterpolator Ooooo0o;

    @InterfaceC0711Ka
    public OooO0OO OooooO0;
    public final ArrayList<OooO0OO> OooooOO;

    @InterfaceC0711Ka
    public OooO0OO OooooOo;

    @InterfaceC0711Ka
    public NG Oooooo;
    public ValueAnimator Oooooo0;

    @InterfaceC0711Ka
    public AbstractC1626fd OoooooO;
    public DataSetObserver Ooooooo;
    public int o000oOoO;
    public boolean o00O0O;
    public int o00Oo0;
    public final C0447Ag.OooO00o<OooOOO> o00Ooo;
    public OooOOO0 o0OoOo0;
    public OooO0O0 ooOO;
    public static final int o00o0O = C1293ak.OooOOO.o0oooOO0;
    public static final C0447Ag.OooO00o<OooO> o0Oo0oo = new C0447Ag.OooO0OO(16);

    public static class OooO {
        public static final int OooOO0O = -1;

        @InterfaceC1485da
        public OooOOO OooO;

        @InterfaceC0711Ka
        public Object OooO00o;

        @InterfaceC0711Ka
        public Drawable OooO0O0;

        @InterfaceC0711Ka
        public CharSequence OooO0OO;

        @InterfaceC0711Ka
        public CharSequence OooO0Oo;

        @InterfaceC0711Ka
        public View OooO0o;

        @InterfaceC0711Ka
        public Gx OooO0oo;
        public int OooO0o0 = -1;

        @InterfaceC0610OooO0Oo
        public int OooO0oO = 1;
        public int OooOO0 = -1;

        public int OooO() {
            return this.OooOO0;
        }

        @InterfaceC0711Ka
        public CharSequence OooO0o() {
            OooOOO oooOOO = this.OooO;
            if (oooOOO == null) {
                return null;
            }
            return oooOOO.getContentDescription();
        }

        @InterfaceC0711Ka
        public C2676o0O0oo00 OooO0o0() {
            return this.OooO.getBadge();
        }

        @InterfaceC0711Ka
        public View OooO0oO() {
            return this.OooO0o;
        }

        @InterfaceC0711Ka
        public Drawable OooO0oo() {
            return this.OooO0O0;
        }

        @InterfaceC1485da
        public C2676o0O0oo00 OooOO0() {
            return this.OooO.getOrCreateBadge();
        }

        public int OooOO0O() {
            return this.OooO0o0;
        }

        @InterfaceC0610OooO0Oo
        public int OooOO0o() {
            return this.OooO0oO;
        }

        @InterfaceC0711Ka
        public CharSequence OooOOO() {
            return this.OooO0OO;
        }

        @InterfaceC0711Ka
        public Object OooOOO0() {
            return this.OooO00o;
        }

        public boolean OooOOOO() {
            Gx gx = this.OooO0oo;
            if (gx == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = gx.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.OooO0o0;
        }

        public void OooOOOo() {
            this.OooO.OooOOo();
        }

        public void OooOOo() {
            Gx gx = this.OooO0oo;
            if (gx == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            gx.OoooO0(this);
        }

        public void OooOOo0() {
            this.OooO0oo = null;
            this.OooO = null;
            this.OooO00o = null;
            this.OooO0O0 = null;
            this.OooOO0 = -1;
            this.OooO0OO = null;
            this.OooO0Oo = null;
            this.OooO0o0 = -1;
            this.OooO0o = null;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOOoo(@InterfaceC1513dw int i) {
            Gx gx = this.OooO0oo;
            if (gx != null) {
                return OooOo00(gx.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOo(@InterfaceC0711Ka Drawable drawable) {
            this.OooO0O0 = drawable;
            Gx gx = this.OooO0oo;
            if (gx.OoooO0O == 1 || gx.o000oOoO == 2) {
                gx.Ooooo0o(true);
            }
            OooOooo();
            if (C2671o0O0oOoO.OooO00o && this.OooO.OooOOOO() && this.OooO.OooOo0o.isVisible()) {
                this.OooO.invalidate();
            }
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOo0(@O00O00OO int i) {
            return OooOo0O(LayoutInflater.from(this.OooO.getContext()).inflate(i, (ViewGroup) this.OooO, false));
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOo00(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0Oo = charSequence;
            OooOooo();
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOo0O(@InterfaceC0711Ka View view) {
            this.OooO0o = view;
            OooOooo();
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOo0o(@InterfaceC3612oOOOo00 int i) {
            Gx gx = this.OooO0oo;
            if (gx != null) {
                return OooOo(C2503o00o0o0O.OooO0O0(gx.getContext(), i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public void OooOoO(int i) {
            this.OooO0o0 = i;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOoO0(int i) {
            this.OooOO0 = i;
            OooOOO oooOOO = this.OooO;
            if (oooOOO != null) {
                oooOOO.setId(i);
            }
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOoOO(@InterfaceC0610OooO0Oo int i) {
            this.OooO0oO = i;
            Gx gx = this.OooO0oo;
            if (gx.OoooO0O == 1 || gx.o000oOoO == 2) {
                gx.Ooooo0o(true);
            }
            OooOooo();
            if (C2671o0O0oOoO.OooO00o && this.OooO.OooOOOO() && this.OooO.OooOo0o.isVisible()) {
                this.OooO.invalidate();
            }
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOoo(@InterfaceC1513dw int i) {
            Gx gx = this.OooO0oo;
            if (gx != null) {
                return OooOooO(gx.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOoo0(@InterfaceC0711Ka Object obj) {
            this.OooO00o = obj;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO OooOooO(@InterfaceC0711Ka CharSequence charSequence) {
            if (TextUtils.isEmpty(this.OooO0Oo) && !TextUtils.isEmpty(charSequence)) {
                this.OooO.setContentDescription(charSequence);
            }
            this.OooO0OO = charSequence;
            OooOooo();
            return this;
        }

        public void OooOooo() {
            OooOOO oooOOO = this.OooO;
            if (oooOOO != null) {
                oooOOO.OooOo();
            }
        }
    }

    public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
        public OooO00o() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            Gx.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    public class OooO0O0 implements NG.OooO {
        public boolean OooOOoo;

        public OooO0O0() {
        }

        public void OooO00o(boolean z) {
            this.OooOOoo = z;
        }

        @Override // com.ninja.engine.NG.OooO
        public void OooO0Oo(@InterfaceC1485da NG ng, @InterfaceC0711Ka AbstractC1626fd abstractC1626fd, @InterfaceC0711Ka AbstractC1626fd abstractC1626fd2) {
            Gx gx = Gx.this;
            if (gx.Oooooo == ng) {
                gx.OoooO(abstractC1626fd2, this.OooOOoo);
            }
        }
    }

    @Deprecated
    public interface OooO0OO<T extends OooO> {
        void OooO00o(T t);

        void OooO0O0(T t);

        void OooO0OO(T t);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gx$OooO0Oo, reason: case insensitive filesystem */
    public @interface InterfaceC0610OooO0Oo {
    }

    public interface OooO0o extends OooO0OO<OooO> {
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gx$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0611OooO0o0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gx$OooO0oO, reason: case insensitive filesystem */
    public class C0612OooO0oO extends DataSetObserver {
        public C0612OooO0oO() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            Gx.this.Oooo0O0();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            Gx.this.Oooo0O0();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gx$OooO0oo, reason: case insensitive filesystem */
    public class C0613OooO0oo extends LinearLayout {
        public ValueAnimator OooOOoo;
        public int OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.Gx$OooO0oo$OooO00o */
        public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ View OooO00o;
            public final /* synthetic */ View OooO0O0;

            public OooO00o(View view, View view2) {
                this.OooO00o = view;
                this.OooO0O0 = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
                C0613OooO0oo.this.OooOO0(this.OooO00o, this.OooO0O0, valueAnimator.getAnimatedFraction());
            }
        }

        public C0613OooO0oo(Context context) {
            super(context);
            this.OooOo00 = -1;
            setWillNotDraw(false);
        }

        public void OooO(int i) {
            Rect bounds = Gx.this.Oooo00O.getBounds();
            Gx.this.Oooo00O.setBounds(bounds.left, 0, bounds.right, i);
            requestLayout();
        }

        public void OooO0OO(int i, int i2) {
            ValueAnimator valueAnimator = this.OooOOoo;
            if (valueAnimator != null && valueAnimator.isRunning() && Gx.this.OooOOoo != i) {
                this.OooOOoo.cancel();
            }
            OooOO0O(true, i, i2);
        }

        public boolean OooO0Oo() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        public final void OooO0o(int i) {
            if (Gx.this.o00Oo0 == 0 || (Gx.this.getTabSelectedIndicator().getBounds().left == -1 && Gx.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i);
                Ex ex = Gx.this.Ooooo00;
                Gx gx = Gx.this;
                ex.OooO0OO(gx, childAt, gx.Oooo00O);
                Gx.this.OooOOoo = i;
            }
        }

        public final void OooO0o0() {
            Gx gx = Gx.this;
            if (gx.OooOOoo == -1) {
                gx.OooOOoo = gx.getSelectedTabPosition();
            }
            OooO0o(Gx.this.OooOOoo);
        }

        public final void OooO0oO() {
            OooO0o(Gx.this.getSelectedTabPosition());
        }

        public void OooO0oo(int i, float f) {
            Gx.this.OooOOoo = Math.round(i + f);
            ValueAnimator valueAnimator = this.OooOOoo;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.OooOOoo.cancel();
            }
            OooOO0(getChildAt(i), getChildAt(i + 1), f);
        }

        public final void OooOO0(View view, View view2, float f) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = Gx.this.Oooo00O;
                drawable.setBounds(-1, drawable.getBounds().top, -1, Gx.this.Oooo00O.getBounds().bottom);
            } else {
                Ex ex = Gx.this.Ooooo00;
                Gx gx = Gx.this;
                ex.OooO0Oo(gx, view, view2, f, gx.Oooo00O);
            }
            C1864jG.o000Oo0(this);
        }

        public final void OooOO0O(boolean z, int i, int i2) {
            Gx gx = Gx.this;
            if (gx.OooOOoo == i) {
                return;
            }
            View childAt = getChildAt(gx.getSelectedTabPosition());
            View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                OooO0oO();
                return;
            }
            Gx.this.OooOOoo = i;
            OooO00o oooO00o = new OooO00o(childAt, childAt2);
            if (!z) {
                this.OooOOoo.removeAllUpdateListeners();
                this.OooOOoo.addUpdateListener(oooO00o);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.OooOOoo = valueAnimator;
            valueAnimator.setInterpolator(Gx.this.Ooooo0o);
            valueAnimator.setDuration(i2);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(oooO00o);
            valueAnimator.start();
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0051  */
        @Override // android.view.View
        public void draw(@InterfaceC1485da Canvas canvas) {
            int height;
            int iHeight = Gx.this.Oooo00O.getBounds().height();
            if (iHeight < 0) {
                iHeight = Gx.this.Oooo00O.getIntrinsicHeight();
            }
            int i = Gx.this.OoooOO0;
            if (i != 0) {
                if (i != 1) {
                    height = 0;
                    if (i != 2) {
                        if (i != 3) {
                            iHeight = 0;
                        }
                    }
                } else {
                    height = (getHeight() - iHeight) / 2;
                    iHeight = (getHeight() + iHeight) / 2;
                }
                if (Gx.this.Oooo00O.getBounds().width() > 0) {
                    Rect bounds = Gx.this.Oooo00O.getBounds();
                    Gx.this.Oooo00O.setBounds(bounds.left, height, bounds.right, iHeight);
                    Gx.this.Oooo00O.draw(canvas);
                }
                super.draw(canvas);
            }
            height = getHeight() - iHeight;
            iHeight = getHeight();
            if (Gx.this.Oooo00O.getBounds().width() > 0) {
                Rect bounds2 = Gx.this.Oooo00O.getBounds();
                Gx.this.Oooo00O.setBounds(bounds2.left, height, bounds2.right, iHeight);
                Gx.this.Oooo00O.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.OooOOoo;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                OooO0o0();
            } else {
                OooOO0O(false, Gx.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) != 1073741824) {
                return;
            }
            Gx gx = Gx.this;
            boolean z = true;
            if (gx.OoooO0O == 1 || gx.o000oOoO == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) C5013qH.OooO(getContext(), 16)) * 2)) {
                    boolean z2 = false;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z2 = true;
                        }
                    }
                    z = z2;
                } else {
                    Gx gx2 = Gx.this;
                    gx2.OoooO0O = 0;
                    gx2.Ooooo0o(false);
                }
                if (z) {
                    super.onMeasure(i, i2);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT >= 23 || this.OooOo00 == i) {
                return;
            }
            requestLayout();
            this.OooOo00 = i;
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0 {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0O {
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gx$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0614OooOO0o {
    }

    public final class OooOOO extends LinearLayout {
        public OooO OooOOoo;

        @InterfaceC0711Ka
        public View OooOo;
        public ImageView OooOo0;
        public TextView OooOo00;

        @InterfaceC0711Ka
        public View OooOo0O;

        @InterfaceC0711Ka
        public C2676o0O0oo00 OooOo0o;

        @InterfaceC0711Ka
        public ImageView OooOoO;

        @InterfaceC0711Ka
        public TextView OooOoO0;

        @InterfaceC0711Ka
        public Drawable OooOoOO;
        public int OooOoo0;

        public class OooO00o implements View.OnLayoutChangeListener {
            public final /* synthetic */ View OooO00o;

            public OooO00o(View view) {
                this.OooO00o = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (this.OooO00o.getVisibility() == 0) {
                    OooOOO.this.OooOo0o(this.OooO00o);
                }
            }
        }

        public OooOOO(Context context) {
            super(context);
            this.OooOoo0 = 2;
            OooOoO0(context);
            C1864jG.o000ooO(this, Gx.this.OooOo0o, Gx.this.OooOo, Gx.this.OooOoO0, Gx.this.OooOoO);
            setGravity(17);
            setOrientation(!Gx.this.OoooOOO ? 1 : 0);
            setClickable(true);
            C1864jG.o000ooo(this, C5118rg.OooO0OO(getContext(), C5118rg.OooO0o0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @InterfaceC0711Ka
        public C2676o0O0oo00 getBadge() {
            return this.OooOo0o;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @InterfaceC1485da
        public C2676o0O0oo00 getOrCreateBadge() {
            if (this.OooOo0o == null) {
                this.OooOo0o = C2676o0O0oo00.OooO0o(getContext());
            }
            OooOo0O();
            C2676o0O0oo00 c2676o0O0oo00 = this.OooOo0o;
            if (c2676o0O0oo00 != null) {
                return c2676o0O0oo00;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void OooO(@InterfaceC0711Ka View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new OooO00o(view));
        }

        public final float OooOO0(@InterfaceC1485da Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }

        public final void OooOO0O(boolean z) {
            setClipChildren(z);
            setClipToPadding(z);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
                viewGroup.setClipToPadding(z);
            }
        }

        @InterfaceC1485da
        public final FrameLayout OooOO0o() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        @InterfaceC0711Ka
        public final FrameLayout OooOOO(@InterfaceC1485da View view) {
            if ((view == this.OooOo0 || view == this.OooOo00) && C2671o0O0oOoO.OooO00o) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        public final void OooOOO0(@InterfaceC1485da Canvas canvas) {
            Drawable drawable = this.OooOoOO;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.OooOoOO.draw(canvas);
            }
        }

        public final boolean OooOOOO() {
            return this.OooOo0o != null;
        }

        public final void OooOOOo() {
            ViewGroup viewGroup;
            if (C2671o0O0oOoO.OooO00o) {
                FrameLayout frameLayoutOooOO0o = OooOO0o();
                addView(frameLayoutOooOO0o, 0);
                viewGroup = frameLayoutOooOO0o;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(C1293ak.OooOO0O.Oooo00o, viewGroup, false);
            this.OooOo0 = imageView;
            viewGroup.addView(imageView, 0);
        }

        public final void OooOOo() {
            if (this.OooOo0O != null) {
                OooOo0();
            }
            this.OooOo0o = null;
        }

        public final void OooOOo0() {
            ViewGroup viewGroup;
            if (C2671o0O0oOoO.OooO00o) {
                FrameLayout frameLayoutOooOO0o = OooOO0o();
                addView(frameLayoutOooOO0o);
                viewGroup = frameLayoutOooOO0o;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(C1293ak.OooOO0O.Oooo0, viewGroup, false);
            this.OooOo00 = textView;
            viewGroup.addView(textView);
        }

        public void OooOOoo() {
            setTab(null);
            setSelected(false);
        }

        public final void OooOo() {
            OooOoOO();
            OooO oooO = this.OooOOoo;
            setSelected(oooO != null && oooO.OooOOOO());
        }

        public final void OooOo0() {
            if (OooOOOO()) {
                OooOO0O(true);
                View view = this.OooOo0O;
                if (view != null) {
                    C2671o0O0oOoO.OooOO0(this.OooOo0o, view);
                    this.OooOo0O = null;
                }
            }
        }

        public final void OooOo00(@InterfaceC0711Ka View view) {
            if (OooOOOO() && view != null) {
                OooOO0O(false);
                C2671o0O0oOoO.OooO0Oo(this.OooOo0o, view, OooOOO(view));
                this.OooOo0O = view;
            }
        }

        public final void OooOo0O() {
            OooO oooO;
            View view;
            View view2;
            OooO oooO2;
            if (OooOOOO()) {
                if (this.OooOo == null) {
                    if (this.OooOo0 != null && (oooO2 = this.OooOOoo) != null && oooO2.OooO0oo() != null) {
                        View view3 = this.OooOo0O;
                        view = this.OooOo0;
                        if (view3 != view) {
                            OooOo0();
                            view2 = this.OooOo0;
                            OooOo00(view2);
                            return;
                        }
                        OooOo0o(view);
                        return;
                    }
                    if (this.OooOo00 != null && (oooO = this.OooOOoo) != null && oooO.OooOO0o() == 1) {
                        View view4 = this.OooOo0O;
                        view = this.OooOo00;
                        if (view4 != view) {
                            OooOo0();
                            view2 = this.OooOo00;
                            OooOo00(view2);
                            return;
                        }
                        OooOo0o(view);
                        return;
                    }
                }
                OooOo0();
            }
        }

        public final void OooOo0o(@InterfaceC1485da View view) {
            if (OooOOOO() && view == this.OooOo0O) {
                C2671o0O0oOoO.OooOOO0(this.OooOo0o, view, OooOOO(view));
            }
        }

        public final void OooOoO() {
            setOrientation(!Gx.this.OoooOOO ? 1 : 0);
            TextView textView = this.OooOoO0;
            if (textView == null && this.OooOoO == null) {
                OooOoo0(this.OooOo00, this.OooOo0, true);
            } else {
                OooOoo0(textView, this.OooOoO, false);
            }
        }

        public final void OooOoO0(Context context) {
            int i = Gx.this.Oooo0o;
            if (i != 0) {
                Drawable drawableOooO0O0 = C2503o00o0o0O.OooO0O0(context, i);
                this.OooOoOO = drawableOooO0O0;
                if (drawableOooO0O0 != null && drawableOooO0O0.isStateful()) {
                    this.OooOoOO.setState(getDrawableState());
                }
            } else {
                this.OooOoOO = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (Gx.this.Oooo000 != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListOooO00o = C5184sn.OooO00o(Gx.this.Oooo000);
                boolean z = Gx.this.OoooOoo;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListOooO00o, gradientDrawable3, z ? null : gradientDrawable2);
            }
            C1864jG.o000OoOo(this, rippleDrawable);
            Gx.this.invalidate();
        }

        public final void OooOoOO() {
            TextView textView;
            int i;
            ViewParent parent;
            OooO oooO = this.OooOOoo;
            ImageView imageView = null;
            View viewOooO0oO = oooO != null ? oooO.OooO0oO() : null;
            if (viewOooO0oO != null) {
                ViewParent parent2 = viewOooO0oO.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(viewOooO0oO);
                    }
                    View view = this.OooOo;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.OooOo);
                    }
                    addView(viewOooO0oO);
                }
                this.OooOo = viewOooO0oO;
                TextView textView2 = this.OooOo00;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ImageView imageView2 = this.OooOo0;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.OooOo0.setImageDrawable(null);
                }
                TextView textView3 = (TextView) viewOooO0oO.findViewById(android.R.id.text1);
                this.OooOoO0 = textView3;
                if (textView3 != null) {
                    this.OooOoo0 = Ny.OooOO0O(textView3);
                }
                imageView = (ImageView) viewOooO0oO.findViewById(android.R.id.icon);
            } else {
                View view2 = this.OooOo;
                if (view2 != null) {
                    removeView(view2);
                    this.OooOo = null;
                }
                this.OooOoO0 = null;
            }
            this.OooOoO = imageView;
            if (this.OooOo == null) {
                if (this.OooOo0 == null) {
                    OooOOOo();
                }
                if (this.OooOo00 == null) {
                    OooOOo0();
                    this.OooOoo0 = Ny.OooOO0O(this.OooOo00);
                }
                Ny.OooOooO(this.OooOo00, Gx.this.OooOoOO);
                if (!isSelected() || Gx.this.OooOoo == -1) {
                    textView = this.OooOo00;
                    i = Gx.this.OooOoo0;
                } else {
                    textView = this.OooOo00;
                    i = Gx.this.OooOoo;
                }
                Ny.OooOooO(textView, i);
                ColorStateList colorStateList = Gx.this.OooOooO;
                if (colorStateList != null) {
                    this.OooOo00.setTextColor(colorStateList);
                }
                OooOoo0(this.OooOo00, this.OooOo0, true);
                OooOo0O();
                OooO(this.OooOo0);
                OooO(this.OooOo00);
            } else {
                TextView textView4 = this.OooOoO0;
                if (textView4 != null || this.OooOoO != null) {
                    OooOoo0(textView4, this.OooOoO, false);
                }
            }
            if (oooO == null || TextUtils.isEmpty(oooO.OooO0Oo)) {
                return;
            }
            setContentDescription(oooO.OooO0Oo);
        }

        public final void OooOoo0(@InterfaceC0711Ka TextView textView, @InterfaceC0711Ka ImageView imageView, boolean z) {
            boolean z2;
            OooO oooO = this.OooOOoo;
            Drawable drawableMutate = (oooO == null || oooO.OooO0oo() == null) ? null : C3603oOOOOoO.OooOOo(this.OooOOoo.OooO0oo()).mutate();
            if (drawableMutate != null) {
                C3603oOOOOoO.OooOOOO(drawableMutate, Gx.this.OooOooo);
                PorterDuff.Mode mode = Gx.this.Oooo0;
                if (mode != null) {
                    C3603oOOOOoO.OooOOOo(drawableMutate, mode);
                }
            }
            OooO oooO2 = this.OooOOoo;
            CharSequence charSequenceOooOOO = oooO2 != null ? oooO2.OooOOO() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z3 = !TextUtils.isEmpty(charSequenceOooOOO);
            if (textView != null) {
                z2 = z3 && this.OooOOoo.OooO0oO == 1;
                textView.setText(z3 ? charSequenceOooOOO : null);
                textView.setVisibility(z2 ? 0 : 8);
                if (z3) {
                    setVisibility(0);
                }
            } else {
                z2 = false;
            }
            if (z && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iOooO = (z2 && imageView.getVisibility() == 0) ? (int) C5013qH.OooO(getContext(), 8) : 0;
                if (Gx.this.OoooOOO) {
                    if (iOooO != Q0.OooO0O0(marginLayoutParams)) {
                        Q0.OooO0oO(marginLayoutParams, iOooO);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iOooO != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iOooO;
                    Q0.OooO0oO(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            OooO oooO3 = this.OooOOoo;
            CharSequence charSequence = oooO3 != null ? oooO3.OooO0Oo : null;
            if (Build.VERSION.SDK_INT > 23) {
                if (!z3) {
                    charSequenceOooOOO = charSequence;
                }
                C4945pA.OooO00o(this, charSequenceOooOOO);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.OooOoOO;
            if ((drawable == null || !drawable.isStateful()) ? false : this.OooOoOO.setState(drawableState)) {
                invalidate();
                Gx.this.invalidate();
            }
        }

        public int getContentHeight() {
            View[] viewArr = {this.OooOo00, this.OooOo0, this.OooOo};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i = 0; i < 3; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.OooOo00, this.OooOo0, this.OooOo};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i = 0; i < 3; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        @InterfaceC0711Ka
        public OooO getTab() {
            return this.OooOOoo;
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            C2247o0000OOO c2247o0000OOOO000oooO = C2247o0000OOO.o000oooO(accessibilityNodeInfo);
            C2676o0O0oo00 c2676o0O0oo00 = this.OooOo0o;
            if (c2676o0O0oo00 != null && c2676o0O0oo00.isVisible()) {
                c2247o0000OOOO000oooO.o000O000(this.OooOo0o.OooOOo());
            }
            c2247o0000OOOO000oooO.o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(0, 1, this.OooOOoo.OooOO0O(), 1, false, isSelected()));
            if (isSelected()) {
                c2247o0000OOOO000oooO.o0000oOo(false);
                c2247o0000OOOO000oooO.o000OO(C2247o0000OOO.OooO00o.OooOO0);
            }
            c2247o0000OOOO000oooO.o000o00O(getResources().getString(C1293ak.OooOOO0.OoooOoo));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = Gx.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(Gx.this.Oooo0oO, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.OooOo00 != null) {
                float f = Gx.this.Oooo0O0;
                int i3 = this.OooOoo0;
                ImageView imageView = this.OooOo0;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.OooOo00;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = Gx.this.Oooo0o0;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.OooOo00.getTextSize();
                int lineCount = this.OooOo00.getLineCount();
                int iOooOO0O = Ny.OooOO0O(this.OooOo00);
                if (f != textSize || (iOooOO0O >= 0 && i3 != iOooOO0O)) {
                    if (Gx.this.o000oOoO != 1 || f <= textSize || lineCount != 1 || ((layout = this.OooOo00.getLayout()) != null && OooOO0(layout, 0, f) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.OooOo00.setTextSize(0, f);
                        this.OooOo00.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.OooOOoo == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.OooOOoo.OooOOo();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            isSelected();
            super.setSelected(z);
            TextView textView = this.OooOo00;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.OooOo0;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.OooOo;
            if (view != null) {
                view.setSelected(z);
            }
        }

        public void setTab(@InterfaceC0711Ka OooO oooO) {
            if (oooO != this.OooOOoo) {
                this.OooOOoo = oooO;
                OooOo();
            }
        }
    }

    public static class OooOOO0 implements NG.OooOO0 {

        @InterfaceC1485da
        public final WeakReference<Gx> OooOOoo;
        public int OooOo0;
        public int OooOo00;

        public OooOOO0(Gx gx) {
            this.OooOOoo = new WeakReference<>(gx);
        }

        @Override // com.ninja.engine.NG.OooOO0
        public void OooO00o(int i, float f, int i2) {
            Gx gx = this.OooOOoo.get();
            if (gx != null) {
                int i3 = this.OooOo0;
                gx.OoooOOO(i, f, i3 != 2 || this.OooOo00 == 1, (i3 == 2 && this.OooOo00 == 0) ? false : true, false);
            }
        }

        @Override // com.ninja.engine.NG.OooOO0
        public void OooO0O0(int i) {
            this.OooOo00 = this.OooOo0;
            this.OooOo0 = i;
            Gx gx = this.OooOOoo.get();
            if (gx != null) {
                gx.OooooO0(this.OooOo0);
            }
        }

        @Override // com.ninja.engine.NG.OooOO0
        public void OooO0OO(int i) {
            Gx gx = this.OooOOoo.get();
            if (gx == null || gx.getSelectedTabPosition() == i || i >= gx.getTabCount()) {
                return;
            }
            int i2 = this.OooOo0;
            gx.OoooO0O(gx.OooOooO(i), i2 == 0 || (i2 == 2 && this.OooOo00 == 0));
        }

        public void OooO0Oo() {
            this.OooOo0 = 0;
            this.OooOo00 = 0;
        }
    }

    public Gx(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC1485da
    public static ColorStateList OooOo0O(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    @InterfaceC3525oOO0oO00(unit = 0)
    private int getDefaultHeight() {
        int size = this.OooOo00.size();
        for (int i = 0; i < size; i++) {
            OooO oooO = this.OooOo00.get(i);
            if (oooO != null && oooO.OooO0oo() != null && !TextUtils.isEmpty(oooO.OooOOO())) {
                if (!this.OoooOOO) {
                    return 72;
                }
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i = this.Oooo0oo;
        if (i != -1) {
            return i;
        }
        int i2 = this.o000oOoO;
        if (i2 == 0 || i2 == 2) {
            return this.OoooO00;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.OooOo0O.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        int childCount = this.OooOo0O.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.OooOo0O.getChildAt(i2);
                if ((i2 != i || childAt.isSelected()) && (i2 == i || !childAt.isSelected())) {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                } else {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                    if (childAt instanceof OooOOO) {
                        ((OooOOO) childAt).OooOoOO();
                    }
                }
                i2++;
            }
        }
    }

    public void OooO(@InterfaceC1485da OooO oooO) {
        OooOO0o(oooO, this.OooOo00.isEmpty());
    }

    @Deprecated
    public void OooO0oO(@InterfaceC0711Ka OooO0OO oooO0OO) {
        if (this.OooooOO.contains(oooO0OO)) {
            return;
        }
        this.OooooOO.add(oooO0OO);
    }

    public void OooO0oo(@InterfaceC1485da OooO0o oooO0o) {
        OooO0oO(oooO0o);
    }

    public void OooOO0(@InterfaceC1485da OooO oooO, int i) {
        OooOO0O(oooO, i, this.OooOo00.isEmpty());
    }

    public void OooOO0O(@InterfaceC1485da OooO oooO, int i, boolean z) {
        if (oooO.OooO0oo != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        OooOo0(oooO, i);
        OooOOO(oooO);
        if (z) {
            oooO.OooOOo();
        }
    }

    public void OooOO0o(@InterfaceC1485da OooO oooO, boolean z) {
        OooOO0O(oooO, this.OooOo00.size(), z);
    }

    public final void OooOOO(@InterfaceC1485da OooO oooO) {
        OooOOO oooOOO = oooO.OooO;
        oooOOO.setSelected(false);
        oooOOO.setActivated(false);
        this.OooOo0O.addView(oooOOO, oooO.OooOO0O(), OooOo0o());
    }

    public final void OooOOO0(@InterfaceC1485da Fx fx) {
        OooO oooOOooo0 = Oooo0();
        CharSequence charSequence = fx.OooOOoo;
        if (charSequence != null) {
            oooOOooo0.OooOooO(charSequence);
        }
        Drawable drawable = fx.OooOo00;
        if (drawable != null) {
            oooOOooo0.OooOo(drawable);
        }
        int i = fx.OooOo0;
        if (i != 0) {
            oooOOooo0.OooOo0(i);
        }
        if (!TextUtils.isEmpty(fx.getContentDescription())) {
            oooOOooo0.OooOo00(fx.getContentDescription());
        }
        OooO(oooOOooo0);
    }

    public final void OooOOOO(View view) {
        if (!(view instanceof Fx)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        OooOOO0((Fx) view);
    }

    public final void OooOOOo(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() == null || !C1864jG.o0000OO(this) || this.OooOo0O.OooO0Oo()) {
            OoooOO0(i, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iOooOOoo = OooOOoo(i, 0.0f);
        if (scrollX != iOooOOoo) {
            OooOoo();
            this.Oooooo0.setIntValues(scrollX, iOooOOoo);
            this.Oooooo0.start();
        }
        this.OooOo0O.OooO0OO(i, this.OoooO);
    }

    public final void OooOOo() {
        int i = this.o000oOoO;
        C1864jG.o000ooO(this.OooOo0O, (i == 0 || i == 2) ? Math.max(0, this.OoooO0 - this.OooOo0o) : 0, 0, 0, 0);
        int i2 = this.o000oOoO;
        if (i2 == 0) {
            OooOOo0(this.OoooO0O);
        } else if (i2 == 1 || i2 == 2) {
            this.OooOo0O.setGravity(1);
        }
        Ooooo0o(true);
    }

    public final void OooOOo0(int i) {
        C0613OooO0oo c0613OooO0oo;
        int i2;
        if (i != 0) {
            i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                c0613OooO0oo = this.OooOo0O;
                i2 = C4373oo0oo0oo.OooO0O0;
            } else {
                c0613OooO0oo = this.OooOo0O;
            }
        } else {
            c0613OooO0oo = this.OooOo0O;
            i2 = C4373oo0oo0oo.OooO0O0;
        }
        c0613OooO0oo.setGravity(i2);
    }

    public final int OooOOoo(int i, float f) {
        View childAt;
        int i2 = this.o000oOoO;
        if ((i2 != 0 && i2 != 2) || (childAt = this.OooOo0O.getChildAt(i)) == null) {
            return 0;
        }
        int i3 = i + 1;
        View childAt2 = i3 < this.OooOo0O.getChildCount() ? this.OooOo0O.getChildAt(i3) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i4 = (int) ((width + width2) * 0.5f * f);
        return C1864jG.Ooooo0o(this) == 0 ? left + i4 : left - i4;
    }

    public OooO OooOo() {
        OooO oooOOooO0O0 = o0Oo0oo.OooO0O0();
        return oooOOooO0O0 == null ? new OooO() : oooOOooO0O0;
    }

    public final void OooOo0(@InterfaceC1485da OooO oooO, int i) {
        oooO.OooOoO(i);
        this.OooOo00.add(i, oooO);
        int size = this.OooOo00.size();
        int i2 = -1;
        for (int i3 = i + 1; i3 < size; i3++) {
            if (this.OooOo00.get(i3).OooOO0O() == this.OooOOoo) {
                i2 = i3;
            }
            this.OooOo00.get(i3).OooOoO(i3);
        }
        this.OooOOoo = i2;
    }

    public void OooOo00() {
        this.OooooOO.clear();
    }

    @InterfaceC1485da
    public final LinearLayout.LayoutParams OooOo0o() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        Ooooo00(layoutParams);
        return layoutParams;
    }

    public final void OooOoO(@InterfaceC1485da OooO oooO) {
        for (int size = this.OooooOO.size() - 1; size >= 0; size--) {
            this.OooooOO.get(size).OooO00o(oooO);
        }
    }

    @InterfaceC1485da
    public final OooOOO OooOoO0(@InterfaceC1485da OooO oooO) {
        C0447Ag.OooO00o<OooOOO> oooO00o = this.o00Ooo;
        OooOOO oooOOOOooO0O0 = oooO00o != null ? oooO00o.OooO0O0() : null;
        if (oooOOOOooO0O0 == null) {
            oooOOOOooO0O0 = new OooOOO(getContext());
        }
        oooOOOOooO0O0.setTab(oooO);
        oooOOOOooO0O0.setFocusable(true);
        oooOOOOooO0O0.setMinimumWidth(getTabMinWidth());
        oooOOOOooO0O0.setContentDescription(TextUtils.isEmpty(oooO.OooO0Oo) ? oooO.OooO0OO : oooO.OooO0Oo);
        return oooOOOOooO0O0;
    }

    public final void OooOoOO(@InterfaceC1485da OooO oooO) {
        for (int size = this.OooooOO.size() - 1; size >= 0; size--) {
            this.OooooOO.get(size).OooO0O0(oooO);
        }
    }

    public final void OooOoo() {
        if (this.Oooooo0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.Oooooo0 = valueAnimator;
            valueAnimator.setInterpolator(this.Ooooo0o);
            this.Oooooo0.setDuration(this.OoooO);
            this.Oooooo0.addUpdateListener(new OooO00o());
        }
    }

    public final void OooOoo0(@InterfaceC1485da OooO oooO) {
        for (int size = this.OooooOO.size() - 1; size >= 0; size--) {
            this.OooooOO.get(size).OooO0OO(oooO);
        }
    }

    @InterfaceC0711Ka
    public OooO OooOooO(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.OooOo00.get(i);
    }

    public boolean OooOooo() {
        return this.OoooOoo;
    }

    public void Oooo(int i) {
        OooO oooO = this.OooOo0;
        int iOooOO0O = oooO != null ? oooO.OooOO0O() : 0;
        OoooO00(i);
        OooO oooORemove = this.OooOo00.remove(i);
        if (oooORemove != null) {
            oooORemove.OooOOo0();
            Oooo0OO(oooORemove);
        }
        int size = this.OooOo00.size();
        int i2 = -1;
        for (int i3 = i; i3 < size; i3++) {
            if (this.OooOo00.get(i3).OooOO0O() == this.OooOOoo) {
                i2 = i3;
            }
            this.OooOo00.get(i3).OooOoO(i3);
        }
        this.OooOOoo = i2;
        if (iOooOO0O == i) {
            OoooO0(this.OooOo00.isEmpty() ? null : this.OooOo00.get(Math.max(0, i - 1)));
        }
    }

    @InterfaceC1485da
    public OooO Oooo0() {
        OooO oooOOooOo = OooOo();
        oooOOooOo.OooO0oo = this;
        oooOOooOo.OooO = OooOoO0(oooOOooOo);
        if (oooOOooOo.OooOO0 != -1) {
            oooOOooOo.OooO.setId(oooOOooOo.OooOO0);
        }
        return oooOOooOo;
    }

    public boolean Oooo000() {
        return this.OoooOOO;
    }

    public final boolean Oooo00O() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    public boolean Oooo00o() {
        return this.OoooOOo;
    }

    public void Oooo0O0() {
        int currentItem;
        Oooo0o0();
        AbstractC1626fd abstractC1626fd = this.OoooooO;
        if (abstractC1626fd != null) {
            int iOooO0o0 = abstractC1626fd.OooO0o0();
            for (int i = 0; i < iOooO0o0; i++) {
                OooOO0o(Oooo0().OooOooO(this.OoooooO.OooO0oO(i)), false);
            }
            NG ng = this.Oooooo;
            if (ng == null || iOooO0o0 <= 0 || (currentItem = ng.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            OoooO0(OooOooO(currentItem));
        }
    }

    public boolean Oooo0OO(OooO oooO) {
        return o0Oo0oo.OooO00o(oooO);
    }

    @Deprecated
    public void Oooo0o(@InterfaceC0711Ka OooO0OO oooO0OO) {
        this.OooooOO.remove(oooO0OO);
    }

    public void Oooo0o0() {
        for (int childCount = this.OooOo0O.getChildCount() - 1; childCount >= 0; childCount--) {
            OoooO00(childCount);
        }
        Iterator<OooO> it = this.OooOo00.iterator();
        while (it.hasNext()) {
            OooO next = it.next();
            it.remove();
            next.OooOOo0();
            Oooo0OO(next);
        }
        this.OooOo0 = null;
    }

    public void Oooo0oO(@InterfaceC1485da OooO0o oooO0o) {
        Oooo0o(oooO0o);
    }

    public void Oooo0oo(@InterfaceC1485da OooO oooO) {
        if (oooO.OooO0oo != this) {
            throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
        }
        Oooo(oooO.OooOO0O());
    }

    public void OoooO(@InterfaceC0711Ka AbstractC1626fd abstractC1626fd, boolean z) {
        DataSetObserver dataSetObserver;
        AbstractC1626fd abstractC1626fd2 = this.OoooooO;
        if (abstractC1626fd2 != null && (dataSetObserver = this.Ooooooo) != null) {
            abstractC1626fd2.OooOo0(dataSetObserver);
        }
        this.OoooooO = abstractC1626fd;
        if (z && abstractC1626fd != null) {
            if (this.Ooooooo == null) {
                this.Ooooooo = new C0612OooO0oO();
            }
            abstractC1626fd.OooOOO0(this.Ooooooo);
        }
        Oooo0O0();
    }

    public void OoooO0(@InterfaceC0711Ka OooO oooO) {
        OoooO0O(oooO, true);
    }

    public final void OoooO00(int i) {
        OooOOO oooOOO = (OooOOO) this.OooOo0O.getChildAt(i);
        this.OooOo0O.removeViewAt(i);
        if (oooOOO != null) {
            oooOOO.OooOOoo();
            this.o00Ooo.OooO00o(oooOOO);
        }
        requestLayout();
    }

    public void OoooO0O(@InterfaceC0711Ka OooO oooO, boolean z) {
        OooO oooO2 = this.OooOo0;
        if (oooO2 == oooO) {
            if (oooO2 != null) {
                OooOoO(oooO);
                OooOOOo(oooO.OooOO0O());
                return;
            }
            return;
        }
        int iOooOO0O = oooO != null ? oooO.OooOO0O() : -1;
        if (z) {
            if ((oooO2 == null || oooO2.OooOO0O() == -1) && iOooOO0O != -1) {
                OoooOO0(iOooOO0O, 0.0f, true);
            } else {
                OooOOOo(iOooOO0O);
            }
            if (iOooOO0O != -1) {
                setSelectedTabView(iOooOO0O);
            }
        }
        this.OooOo0 = oooO;
        if (oooO2 != null && oooO2.OooO0oo != null) {
            OooOoo0(oooO2);
        }
        if (oooO != null) {
            OooOoOO(oooO);
        }
    }

    public void OoooOO0(int i, float f, boolean z) {
        o000oOoO(i, f, z, true);
    }

    public void OoooOOO(int i, float f, boolean z, boolean z2, boolean z3) {
        int iRound = Math.round(i + f);
        if (iRound < 0 || iRound >= this.OooOo0O.getChildCount()) {
            return;
        }
        if (z2) {
            this.OooOo0O.OooO0oo(i, f);
        }
        ValueAnimator valueAnimator = this.Oooooo0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.Oooooo0.cancel();
        }
        int iOooOOoo = OooOOoo(i, f);
        int scrollX = getScrollX();
        boolean z4 = (i < getSelectedTabPosition() && iOooOOoo >= scrollX) || (i > getSelectedTabPosition() && iOooOOoo <= scrollX) || i == getSelectedTabPosition();
        if (C1864jG.Ooooo0o(this) == 1) {
            z4 = (i < getSelectedTabPosition() && iOooOOoo <= scrollX) || (i > getSelectedTabPosition() && iOooOOoo >= scrollX) || i == getSelectedTabPosition();
        }
        if (z4 || this.o00Oo0 == 1 || z3) {
            if (i < 0) {
                iOooOOoo = 0;
            }
            scrollTo(iOooOOoo, 0);
        }
        if (z) {
            setSelectedTabView(iRound);
        }
    }

    public void OoooOOo(int i, int i2) {
        setTabTextColors(OooOo0O(i, i2));
    }

    public void OoooOo0(@InterfaceC0711Ka NG ng, boolean z) {
        OoooOoO(ng, z, false);
    }

    public final void OoooOoO(@InterfaceC0711Ka NG ng, boolean z, boolean z2) {
        NG ng2 = this.Oooooo;
        if (ng2 != null) {
            OooOOO0 oooOOO0 = this.o0OoOo0;
            if (oooOOO0 != null) {
                ng2.Oooo0oo(oooOOO0);
            }
            OooO0O0 oooO0O0 = this.ooOO;
            if (oooO0O0 != null) {
                this.Oooooo.Oooo0oO(oooO0O0);
            }
        }
        OooO0OO oooO0OO = this.OooooOo;
        if (oooO0OO != null) {
            Oooo0o(oooO0OO);
            this.OooooOo = null;
        }
        if (ng != null) {
            this.Oooooo = ng;
            if (this.o0OoOo0 == null) {
                this.o0OoOo0 = new OooOOO0(this);
            }
            this.o0OoOo0.OooO0Oo();
            ng.OooO0OO(this.o0OoOo0);
            OooOOOO oooOOOO = new OooOOOO(ng);
            this.OooooOo = oooOOOO;
            OooO0oO(oooOOOO);
            AbstractC1626fd adapter = ng.getAdapter();
            if (adapter != null) {
                OoooO(adapter, z);
            }
            if (this.ooOO == null) {
                this.ooOO = new OooO0O0();
            }
            this.ooOO.OooO00o(z);
            ng.OooO0O0(this.ooOO);
            OoooOO0(ng.getCurrentItem(), 0.0f, true);
        } else {
            this.Oooooo = null;
            OoooO(null, false);
        }
        this.o00O0O = z2;
    }

    public final void OoooOoo() {
        int size = this.OooOo00.size();
        for (int i = 0; i < size; i++) {
            this.OooOo00.get(i).OooOooo();
        }
    }

    public final void Ooooo00(@InterfaceC1485da LinearLayout.LayoutParams layoutParams) {
        float f;
        if (this.o000oOoO == 1 && this.OoooO0O == 0) {
            layoutParams.width = 0;
            f = 1.0f;
        } else {
            layoutParams.width = -2;
            f = 0.0f;
        }
        layoutParams.weight = f;
    }

    public void Ooooo0o(boolean z) {
        for (int i = 0; i < this.OooOo0O.getChildCount(); i++) {
            View childAt = this.OooOo0O.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            Ooooo00((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    public void OooooO0(int i) {
        this.o00Oo0 = i;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        OooOOOO(view);
    }

    public int getSelectedTabPosition() {
        OooO oooO = this.OooOo0;
        if (oooO != null) {
            return oooO.OooOO0O();
        }
        return -1;
    }

    public int getTabCount() {
        return this.OooOo00.size();
    }

    public int getTabGravity() {
        return this.OoooO0O;
    }

    @InterfaceC0711Ka
    public ColorStateList getTabIconTint() {
        return this.OooOooo;
    }

    public int getTabIndicatorAnimationMode() {
        return this.OoooOoO;
    }

    public int getTabIndicatorGravity() {
        return this.OoooOO0;
    }

    public int getTabMaxWidth() {
        return this.Oooo0oO;
    }

    public int getTabMode() {
        return this.o000oOoO;
    }

    @InterfaceC0711Ka
    public ColorStateList getTabRippleColor() {
        return this.Oooo000;
    }

    @InterfaceC1485da
    public Drawable getTabSelectedIndicator() {
        return this.Oooo00O;
    }

    @InterfaceC0711Ka
    public ColorStateList getTabTextColors() {
        return this.OooOooO;
    }

    public void o000oOoO(int i, float f, boolean z, boolean z2) {
        OoooOOO(i, f, z, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o0(this);
        if (this.Oooooo == null) {
            ViewParent parent = getParent();
            if (parent instanceof NG) {
                OoooOoO((NG) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.o00O0O) {
            setupWithViewPager(null);
            this.o00O0O = false;
        }
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        for (int i = 0; i < this.OooOo0O.getChildCount(); i++) {
            View childAt = this.OooOo0O.getChildAt(i);
            if (childAt instanceof OooOOO) {
                ((OooOOO) childAt).OooOOO0(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2247o0000OOO.o000oooO(accessibilityNodeInfo).o0000oo0(C2247o0000OOO.OooO0o.OooO0oo(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return Oooo00O() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iRound = Math.round(C5013qH.OooO(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i2) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int iOooO = this.Oooo;
            if (iOooO <= 0) {
                iOooO = (int) (size - C5013qH.OooO(getContext(), 56));
            }
            this.Oooo0oO = iOooO;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i3 = this.o000oOoO;
            if (i3 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i3 != 1) {
                if (i3 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || Oooo00O()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public void setElevation(float f) {
        super.setElevation(f);
        C1952k5.OooO0Oo(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.OoooOOO != z) {
            this.OoooOOO = z;
            for (int i = 0; i < this.OooOo0O.getChildCount(); i++) {
                View childAt = this.OooOo0O.getChildAt(i);
                if (childAt instanceof OooOOO) {
                    ((OooOOO) childAt).OooOoO();
                }
            }
            OooOOo();
        }
    }

    public void setInlineLabelResource(@InterfaceC2770o0OOooO int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(@InterfaceC0711Ka OooO0OO oooO0OO) {
        OooO0OO oooO0OO2 = this.OooooO0;
        if (oooO0OO2 != null) {
            Oooo0o(oooO0OO2);
        }
        this.OooooO0 = oooO0OO;
        if (oooO0OO != null) {
            OooO0oO(oooO0OO);
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        OooOoo();
        this.Oooooo0.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@InterfaceC3612oOOOo00 int i) {
        setSelectedTabIndicator(i != 0 ? C2503o00o0o0O.OooO0O0(getContext(), i) : null);
    }

    public void setSelectedTabIndicatorColor(@InterfaceC3158oO0000O int i) {
        this.Oooo00o = i;
        C3630oOOOoOOo.OooOOO(this.Oooo00O, i);
        Ooooo0o(false);
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.OoooOO0 != i) {
            this.OoooOO0 = i;
            C1864jG.o000Oo0(this.OooOo0O);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.OoooOo0 = i;
        this.OooOo0O.OooO(i);
    }

    public void setTabGravity(int i) {
        if (this.OoooO0O != i) {
            this.OoooO0O = i;
            OooOOo();
        }
    }

    public void setTabIconTint(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOooo != colorStateList) {
            this.OooOooo = colorStateList;
            OoooOoo();
        }
    }

    public void setTabIconTintResource(@InterfaceC4555ooOOOOoo int i) {
        setTabIconTint(C2503o00o0o0O.OooO00o(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        Ex ex;
        this.OoooOoO = i;
        if (i == 0) {
            ex = new Ex();
        } else if (i == 1) {
            ex = new C3733oOOoo00O();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
            }
            ex = new C3918oOoo0O0O();
        }
        this.Ooooo00 = ex;
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.OoooOOo = z;
        this.OooOo0O.OooO0oO();
        C1864jG.o000Oo0(this.OooOo0O);
    }

    public void setTabMode(int i) {
        if (i != this.o000oOoO) {
            this.o000oOoO = i;
            OooOOo();
        }
    }

    public void setTabRippleColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.Oooo000 != colorStateList) {
            this.Oooo000 = colorStateList;
            for (int i = 0; i < this.OooOo0O.getChildCount(); i++) {
                View childAt = this.OooOo0O.getChildAt(i);
                if (childAt instanceof OooOOO) {
                    ((OooOOO) childAt).OooOoO0(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@InterfaceC4555ooOOOOoo int i) {
        setTabRippleColor(C2503o00o0o0O.OooO00o(getContext(), i));
    }

    public void setTabTextColors(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOooO != colorStateList) {
            this.OooOooO = colorStateList;
            OoooOoo();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@InterfaceC0711Ka AbstractC1626fd abstractC1626fd) {
        OoooO(abstractC1626fd, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.OoooOoo != z) {
            this.OoooOoo = z;
            for (int i = 0; i < this.OooOo0O.getChildCount(); i++) {
                View childAt = this.OooOo0O.getChildAt(i);
                if (childAt instanceof OooOOO) {
                    ((OooOOO) childAt).OooOoO0(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@InterfaceC2770o0OOooO int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(@InterfaceC0711Ka NG ng) {
        OoooOo0(ng, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public Gx(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.oO0O00oo);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        OooOOOO(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(@InterfaceC0711Ka OooO0o oooO0o) {
        setOnTabSelectedListener((OooO0OO) oooO0o);
    }

    public void setSelectedTabIndicator(@InterfaceC0711Ka Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = C3603oOOOOoO.OooOOo(drawable).mutate();
        this.Oooo00O = drawableMutate;
        C3630oOOOoOOo.OooOOO(drawableMutate, this.Oooo00o);
        int intrinsicHeight = this.OoooOo0;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.Oooo00O.getIntrinsicHeight();
        }
        this.OooOo0O.OooO(intrinsicHeight);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Gx(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = o00o0O;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.OooOOoo = -1;
        this.OooOo00 = new ArrayList<>();
        this.OooOoo = -1;
        this.Oooo00o = 0;
        this.Oooo0oO = Integer.MAX_VALUE;
        this.OoooOo0 = -1;
        this.OooooOO = new ArrayList<>();
        this.o00Ooo = new C0447Ag.OooO0O0(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        C0613OooO0oo c0613OooO0oo = new C0613OooO0oo(context2);
        this.OooOo0O = c0613OooO0oo;
        super.addView(c0613OooO0oo, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oo00Oo0, i, i2, C1293ak.OooOOOO.oo00oo0);
        ColorStateList colorStateListOooO0oO = C3630oOOOoOOo.OooO0oO(getBackground());
        if (colorStateListOooO0oO != null) {
            C1851j5 c1851j5 = new C1851j5();
            c1851j5.o00o0O(colorStateListOooO0oO);
            c1851j5.OoooOoo(context2);
            c1851j5.o00Ooo(C1864jG.OoooO(this));
            C1864jG.o000OoOo(this, c1851j5);
        }
        setSelectedTabIndicator(C1795i5.OooO0o0(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oo00Ooo0));
        setSelectedTabIndicatorColor(typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oo00Oooo, 0));
        c0613OooO0oo.OooO(typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00o0o0, -1));
        setSelectedTabIndicatorGravity(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oo00o00, 0));
        setTabIndicatorAnimationMode(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oo00OooO, 0));
        setTabIndicatorFullWidth(typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oo00o000, true));
        int dimensionPixelSize = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00oOoO, 0);
        this.OooOoO = dimensionPixelSize;
        this.OooOoO0 = dimensionPixelSize;
        this.OooOo = dimensionPixelSize;
        this.OooOo0o = dimensionPixelSize;
        this.OooOo0o = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00oOO, dimensionPixelSize);
        this.OooOo = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00oOOO, this.OooOo);
        this.OooOoO0 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00oOo, this.OooOoO0);
        this.OooOoO = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00oOO0, this.OooOoO);
        this.OooOoOO = Ry.OooO0oo(context2) ? C1293ak.OooO0OO.oO0Oo0o0 : C1293ak.OooO0OO.oO0O0Oo;
        int resourceId = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oo00oo0, C1293ak.OooOOO.o0O0ooO0);
        this.OooOoo0 = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, C5554yj.OooOOO0.o00ooOoo);
        try {
            this.Oooo0O0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5554yj.OooOOO0.o00ooo00, 0);
            this.OooOooO = C1795i5.OooO00o(context2, typedArrayObtainStyledAttributes, C5554yj.OooOOO0.o00ooo0o);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oo00oOoo)) {
                this.OooOoo = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oo00oOoo, resourceId);
            }
            int i3 = this.OooOoo;
            if (i3 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i3, C5554yj.OooOOO0.o00ooOoo);
                try {
                    this.Oooo0OO = typedArrayObtainStyledAttributes2.getDimensionPixelSize(C5554yj.OooOOO0.o00ooo00, (int) this.Oooo0O0);
                    ColorStateList colorStateListOooO00o = C1795i5.OooO00o(context2, typedArrayObtainStyledAttributes2, C5554yj.OooOOO0.o00ooo0o);
                    if (colorStateListOooO00o != null) {
                        this.OooOooO = OooOo0O(this.OooOooO.getDefaultColor(), colorStateListOooO00o.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListOooO00o.getDefaultColor()));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th;
                }
            }
            if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oo00oo0O)) {
                this.OooOooO = C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oo00oo0O);
            }
            if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oo00oo00)) {
                this.OooOooO = OooOo0O(this.OooOooO.getDefaultColor(), typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oo00oo00, 0));
            }
            this.OooOooo = C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oo00OoO);
            this.Oooo0 = C5013qH.OooOo0(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oo00OoOo, -1), null);
            this.Oooo000 = C1795i5.OooO00o(context2, typedArrayOooOO0O, C1293ak.OooOOOO.oo00oOOo);
            this.OoooO = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oo00Ooo, 300);
            this.Ooooo0o = C5333v7.OooO0oO(context2, C1293ak.OooO0OO.o0oo0O0O, C2399o00O0oOo.OooO0O0);
            this.Oooo0oo = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00oO0O, -1);
            this.Oooo = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00oO0, -1);
            this.Oooo0o = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oo00Oo0o, 0);
            this.OoooO0 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oo00Oo, 0);
            this.o000oOoO = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oo00oO0o, 1);
            this.OoooO0O = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.oo00OoO0, 0);
            this.OoooOOO = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oo00o00O, false);
            this.OoooOoo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oo00oo0o, false);
            typedArrayOooOO0O.recycle();
            Resources resources = getResources();
            this.Oooo0o0 = resources.getDimensionPixelSize(C1293ak.OooO0o.o000Oo00);
            this.OoooO00 = resources.getDimensionPixelSize(C1293ak.OooO0o.o000OOo0);
            OooOOo();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        OooOOOO(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        OooOOOO(view);
    }

    public static class OooOOOO implements OooO0o {
        public final NG OooO00o;

        public OooOOOO(NG ng) {
            this.OooO00o = ng;
        }

        @Override // com.ninja.engine.Gx.OooO0OO
        public void OooO0O0(@InterfaceC1485da OooO oooO) {
            this.OooO00o.setCurrentItem(oooO.OooOO0O());
        }

        @Override // com.ninja.engine.Gx.OooO0OO
        public void OooO00o(OooO oooO) {
        }

        @Override // com.ninja.engine.Gx.OooO0OO
        public void OooO0OO(OooO oooO) {
        }
    }
}
