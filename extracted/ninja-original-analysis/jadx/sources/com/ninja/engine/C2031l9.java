package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2031l9 extends View implements NG.OooOO0 {
    public static final int Ooooo0o = 5;
    public static final String OooooO0 = "Title";
    public static final int OooooOO = -1;
    public static final int OooooOo = 350;
    public static final float Oooooo = 10.0f;
    public static final float Oooooo0 = 2.5f;
    public static final float OoooooO = 5.0f;
    public static final int Ooooooo = -7829368;
    public static final int o00O0O = 0;
    public static final float o00Oo0 = 0.35f;
    public static final float o00Ooo = 0.0f;
    public static final float o00o0O = 1.0f;
    public static final int o0OoOo0 = -1;
    public static final int ooOO = -65536;
    public final RectF OooOOoo;
    public final ValueAnimator OooOo;
    public final Rect OooOo0;
    public final RectF OooOo00;
    public final Paint OooOo0O;
    public final Paint OooOo0o;
    public final InterpolatorC2034OooO0oO OooOoO;
    public final ArgbEvaluator OooOoO0;
    public int OooOoOO;
    public NG OooOoo;
    public String[] OooOoo0;
    public NG.OooOO0 OooOooO;
    public int OooOooo;
    public float Oooo;
    public float Oooo0;
    public OooO0o Oooo000;
    public Animator.AnimatorListener Oooo00O;
    public float Oooo00o;
    public OooOO0O Oooo0O0;
    public OooOO0 Oooo0OO;
    public float Oooo0o;
    public float Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;
    public float OoooO;
    public float OoooO0;
    public float OoooO00;
    public float OoooO0O;
    public boolean OoooOO0;
    public boolean OoooOOO;
    public boolean OoooOOo;
    public boolean OoooOo0;
    public int OoooOoO;
    public int OoooOoo;
    public Typeface Ooooo00;
    public boolean o000oOoO;

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO */
    public static class OooO extends View.BaseSavedState {
        public static final Parcelable.Creator<OooO> CREATOR = new OooO00o();
        public int OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.l9$OooO$OooO00o */
        public static class OooO00o implements Parcelable.Creator<OooO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO createFromParcel(Parcel parcel) {
                return new OooO(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO[] newArray(int i) {
                return new OooO[i];
            }
        }

        public OooO(Parcel parcel) {
            super(parcel);
            this.OooOOoo = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOOoo);
        }

        public /* synthetic */ OooO(Parcel parcel, OooO00o oooO00o) {
            this(parcel);
        }

        public OooO(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO00o */
    public class OooO00o extends Paint {
        public OooO00o(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO0O0 */
    public class OooO0O0 extends TextPaint {
        public OooO0O0(int i) {
            super(i);
            setTextAlign(Paint.Align.CENTER);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO0OO */
    public class OooO0OO implements ValueAnimator.AnimatorUpdateListener {
        public OooO0OO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C2031l9.this.OooOOo0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO0Oo, reason: case insensitive filesystem */
    public class C2032OooO0Oo extends AnimatorListenerAdapter {
        public C2032OooO0Oo() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C2031l9.this.OoooOO0) {
                return;
            }
            animator.removeListener(this);
            animator.addListener(this);
            if (C2031l9.this.Oooo000 != null) {
                C2031l9.this.Oooo000.OooO0O0(C2031l9.this.OooOoo0[C2031l9.this.Oooo0oo], C2031l9.this.Oooo0oo);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C2031l9.this.Oooo000 != null) {
                C2031l9.this.Oooo000.OooO00o(C2031l9.this.OooOoo0[C2031l9.this.Oooo0oo], C2031l9.this.Oooo0oo);
            }
            animator.removeListener(this);
            animator.addListener(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO0o */
    public interface OooO0o {
        void OooO00o(String str, int i);

        void OooO0O0(String str, int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO0o0, reason: case insensitive filesystem */
    public class RunnableC2033OooO0o0 implements Runnable {
        public final /* synthetic */ int OooOOoo;

        public RunnableC2033OooO0o0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2031l9.this.OooOOO0(this.OooOOoo, true);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO0oO, reason: case insensitive filesystem */
    public static class InterpolatorC2034OooO0oO implements Interpolator {
        public float OooO00o;
        public boolean OooO0O0;

        public InterpolatorC2034OooO0oO() {
        }

        public float OooO00o() {
            return this.OooO00o;
        }

        public float OooO0O0(float f, boolean z) {
            this.OooO0O0 = z;
            return getInterpolation(f);
        }

        public void OooO0OO(float f) {
            this.OooO00o = f;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return this.OooO0O0 ? (float) (1.0d - Math.pow(1.0f - f, this.OooO00o * 2.0f)) : (float) Math.pow(f, this.OooO00o * 2.0f);
        }

        public /* synthetic */ InterpolatorC2034OooO0oO(OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooO0oo, reason: case insensitive filesystem */
    public class C2035OooO0oo extends Scroller {
        public C2035OooO0oo(Context context) {
            super(context, new AccelerateDecelerateInterpolator());
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, C2031l9.this.OooOoOO);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, C2031l9.this.OooOoOO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooOO0 */
    public enum OooOO0 {
        BOTTOM,
        TOP;

        public static final int OooOo0 = 0;
        public static final int OooOo0O = 1;
    }

    /* JADX INFO: renamed from: com.ninja.engine.l9$OooOO0O */
    public enum OooOO0O {
        LINE,
        POINT;

        public static final int OooOo0 = 0;
        public static final int OooOo0O = 1;
    }

    public C2031l9(Context context) {
        this(context, null);
    }

    private void OooOO0O() {
        requestLayout();
        postInvalidate();
    }

    private void OooOO0o() {
        if (this.OooOoo == null) {
            return;
        }
        try {
            Field declaredField = NG.class.getDeclaredField("OooOoo0");
            declaredField.setAccessible(true);
            declaredField.set(this.OooOoo, new C2035OooO0oo(getContext()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooOOo0(float f) {
        this.Oooo = f;
        float f2 = this.OoooO00;
        float fOooO0O0 = this.OooOoO.OooO0O0(f, this.o000oOoO);
        float f3 = this.OoooO0;
        float f4 = this.OoooO00;
        this.OoooO0O = f2 + (fOooO0O0 * (f3 - f4));
        this.OoooO = f4 + (this.Oooo0O0 == OooOO0O.LINE ? this.Oooo00o : this.Oooo0o0) + (this.OooOoO.OooO0O0(f, !this.o000oOoO) * (this.OoooO0 - this.OoooO00));
        postInvalidate();
    }

    private void setStripGravity(int i) {
        setStripGravity(i != 1 ? OooOO0.BOTTOM : OooOO0.TOP);
    }

    private void setStripType(int i) {
        setStripType(i != 1 ? OooOO0O.LINE : OooOO0O.POINT);
    }

    @Override // com.ninja.engine.NG.OooOO0
    public void OooO00o(int i, float f, int i2) {
        NG.OooOO0 oooOO0 = this.OooOooO;
        if (oooOO0 != null) {
            oooOO0.OooO00o(i, f, i2);
        }
        if (!this.OoooOo0) {
            int i3 = this.Oooo0oo;
            this.o000oOoO = i < i3;
            this.Oooo0oO = i3;
            this.Oooo0oo = i;
            float f2 = this.Oooo00o;
            float f3 = (i * f2) + (this.Oooo0O0 == OooOO0O.POINT ? 0.5f * f2 : 0.0f);
            this.OoooO00 = f3;
            this.OoooO0 = f3 + f2;
            OooOOo0(f);
        }
        if (this.OooOo.isRunning() || !this.OoooOo0) {
            return;
        }
        this.Oooo = 0.0f;
        this.OoooOo0 = false;
    }

    @Override // com.ninja.engine.NG.OooOO0
    public void OooO0O0(int i) {
        OooO0o oooO0o;
        this.OooOooo = i;
        if (i == 0) {
            NG.OooOO0 oooOO0 = this.OooOooO;
            if (oooOO0 != null) {
                oooOO0.OooO0OO(this.Oooo0oo);
            }
            if (this.OoooOO0 && (oooO0o = this.Oooo000) != null) {
                String[] strArr = this.OooOoo0;
                int i2 = this.Oooo0oo;
                oooO0o.OooO0O0(strArr[i2], i2);
            }
        }
        NG.OooOO0 oooOO1 = this.OooOooO;
        if (oooOO1 != null) {
            oooOO1.OooO0O0(i);
        }
    }

    public void OooOO0() {
        this.Oooo0oO = -1;
        this.Oooo0oo = -1;
        float f = this.Oooo00o * (-1.0f);
        this.OoooO00 = f;
        this.OoooO0 = f;
        OooOOo0(0.0f);
    }

    public void OooOOO(NG ng, int i) {
        setViewPager(ng);
        this.Oooo0oo = i;
        if (this.OoooOO0) {
            this.OooOoo.OoooO0O(i, true);
        }
        postInvalidate();
    }

    public void OooOOO0(int i, boolean z) {
        if (this.OooOo.isRunning()) {
            return;
        }
        String[] strArr = this.OooOoo0;
        if (strArr.length == 0) {
            return;
        }
        int i2 = this.Oooo0oo;
        if (i2 == -1) {
            z = true;
        }
        if (i == i2) {
            return;
        }
        int iMax = Math.max(0, Math.min(i, strArr.length - 1));
        int i3 = this.Oooo0oo;
        this.o000oOoO = iMax < i3;
        this.Oooo0oO = i3;
        this.Oooo0oo = iMax;
        this.OoooOo0 = true;
        if (this.OoooOO0) {
            NG ng = this.OooOoo;
            if (ng == null) {
                throw new IllegalStateException("ViewPager is null.");
            }
            ng.OoooO0O(iMax, !z);
        }
        this.OoooO00 = this.OoooO0O;
        float f = this.Oooo0oo;
        float f2 = this.Oooo00o;
        this.OoooO0 = (f * f2) + (this.Oooo0O0 == OooOO0O.POINT ? f2 * 0.5f : 0.0f);
        if (!z) {
            this.OooOo.start();
            return;
        }
        OooOOo0(1.0f);
        if (this.OoooOO0) {
            if (!this.OooOoo.OooOoo0()) {
                this.OooOoo.OooO0o0();
            }
            if (this.OooOoo.OooOoo0()) {
                this.OooOoo.OooOo00(0.0f);
                this.OooOoo.OooOOo();
            }
        }
    }

    public final void OooOOOO(float f) {
        this.OooOo0o.setColor(((Integer) this.OooOoO0.evaluate(f, Integer.valueOf(this.OoooOoO), Integer.valueOf(this.OoooOoo))).intValue());
    }

    public final void OooOOOo() {
        this.OooOo0o.setColor(this.OoooOoO);
    }

    public final void OooOOo(float f) {
        this.OooOo0o.setColor(((Integer) this.OooOoO0.evaluate(f, Integer.valueOf(this.OoooOoo), Integer.valueOf(this.OoooOoO))).intValue());
    }

    public int getActiveColor() {
        return this.OoooOoo;
    }

    public int getAnimationDuration() {
        return this.OooOoOO;
    }

    public float getCornersRadius() {
        return this.Oooo0o;
    }

    public int getInactiveColor() {
        return this.OoooOoO;
    }

    public OooO0o getOnTabStripSelectedIndexListener() {
        return this.Oooo000;
    }

    public int getStripColor() {
        return this.OooOo0O.getColor();
    }

    public float getStripFactor() {
        return this.OooOoO.OooO00o();
    }

    public OooOO0 getStripGravity() {
        return this.Oooo0OO;
    }

    public OooOO0O getStripType() {
        return this.Oooo0O0;
    }

    public int getTabIndex() {
        return this.Oooo0oo;
    }

    public float getTitleSize() {
        return this.Oooo0;
    }

    public String[] getTitles() {
        return this.OooOoo0;
    }

    public Typeface getTypeface() {
        return this.Ooooo00;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
        int i = this.Oooo0oo;
        OooOO0();
        post(new RunnableC2033OooO0o0(i));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.OooOo00;
        float f = this.OoooO0O;
        OooOO0O oooOO0O = this.Oooo0O0;
        OooOO0O oooOO0O2 = OooOO0O.POINT;
        float f2 = f - (oooOO0O == oooOO0O2 ? this.Oooo0o0 * 0.5f : 0.0f);
        OooOO0 oooOO0 = this.Oooo0OO;
        OooOO0 oooOO1 = OooOO0.BOTTOM;
        rectF.set(f2, oooOO0 == oooOO1 ? this.OooOOoo.height() - this.Oooo0o0 : 0.0f, this.OoooO - (this.Oooo0O0 == oooOO0O2 ? this.Oooo0o0 * 0.5f : 0.0f), this.Oooo0OO == oooOO1 ? this.OooOOoo.height() : this.Oooo0o0);
        float f3 = this.Oooo0o;
        if (f3 == 0.0f) {
            canvas.drawRect(this.OooOo00, this.OooOo0O);
        } else {
            canvas.drawRoundRect(this.OooOo00, f3, f3, this.OooOo0O);
        }
        int i = 0;
        while (true) {
            String[] strArr = this.OooOoo0;
            if (i >= strArr.length) {
                return;
            }
            String str = strArr[i];
            float f4 = this.Oooo00o;
            float f5 = (i * f4) + (f4 * 0.5f);
            this.OooOo0o.getTextBounds(str, 0, str.length(), this.OooOo0);
            float fHeight = (((this.OooOOoo.height() - this.Oooo0o0) * 0.5f) + (this.OooOo0.height() * 0.5f)) - this.OooOo0.bottom;
            float fOooO0O0 = this.OooOoO.OooO0O0(this.Oooo, true);
            float fOooO0O1 = this.OooOoO.OooO0O0(this.Oooo, false);
            if (!this.OoooOo0) {
                int i2 = this.Oooo0oo;
                if (i != i2 && i != i2 + 1) {
                    OooOOOo();
                } else if (i == i2 + 1) {
                    OooOOOO(fOooO0O0);
                } else if (i == i2) {
                    OooOOo(fOooO0O1);
                }
            } else if (this.Oooo0oo == i) {
                OooOOOO(fOooO0O0);
            } else if (this.Oooo0oO == i) {
                OooOOo(fOooO0O1);
            } else {
                OooOOOo();
            }
            canvas.drawText(str, f5, fHeight + (this.Oooo0OO == OooOO0.TOP ? this.Oooo0o0 : 0.0f), this.OooOo0o);
            i++;
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float size = View.MeasureSpec.getSize(i);
        float size2 = View.MeasureSpec.getSize(i2);
        this.OooOOoo.set(0.0f, 0.0f, size, size2);
        String[] strArr = this.OooOoo0;
        if (strArr.length == 0 || size == 0.0f || size2 == 0.0f) {
            return;
        }
        this.Oooo00o = size / strArr.length;
        if (((int) this.Oooo0) == 0) {
            setTitleSize((size2 - this.Oooo0o0) * 0.35f);
        }
        if (isInEditMode() || !this.OoooOO0) {
            this.OoooOo0 = true;
            if (isInEditMode()) {
                this.Oooo0oo = new Random().nextInt(this.OooOoo0.length);
            }
            float f = this.Oooo0oo;
            float f2 = this.Oooo00o;
            float f3 = (f * f2) + (this.Oooo0O0 == OooOO0O.POINT ? f2 * 0.5f : 0.0f);
            this.OoooO00 = f3;
            this.OoooO0 = f3;
            OooOOo0(1.0f);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        OooO oooO = (OooO) parcelable;
        super.onRestoreInstanceState(oooO.getSuperState());
        this.Oooo0oo = oooO.OooOOoo;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        OooO oooO = new OooO(super.onSaveInstanceState());
        oooO.OooOOoo = this.Oooo0oo;
        return oooO;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        if (r4.OoooOOO != false) goto L31;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.OooOo.isRunning() || this.OooOooo != 0) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.OoooOOO = true;
            if (this.OoooOO0) {
                this.OoooOOo = ((int) (motionEvent.getX() / this.Oooo00o)) == this.Oooo0oo;
            }
        } else if (action == 1) {
            if (this.OoooOOO) {
                setTabIndex((int) (motionEvent.getX() / this.Oooo00o));
            }
            this.OoooOOo = false;
            this.OoooOOO = false;
        } else if (action != 2) {
            this.OoooOOo = false;
            this.OoooOOO = false;
        } else if (this.OoooOOo) {
            this.OooOoo.OoooO0O((int) (motionEvent.getX() / this.Oooo00o), true);
        }
        return true;
    }

    public void setActiveColor(int i) {
        this.OoooOoo = i;
        postInvalidate();
    }

    public void setAnimationDuration(int i) {
        this.OooOoOO = i;
        this.OooOo.setDuration(i);
        OooOO0o();
    }

    public void setCornersRadius(float f) {
        this.Oooo0o = f;
        postInvalidate();
    }

    public void setInactiveColor(int i) {
        this.OoooOoO = i;
        postInvalidate();
    }

    public void setOnPageChangeListener(NG.OooOO0 oooOO0) {
        this.OooOooO = oooOO0;
    }

    public void setOnTabStripSelectedIndexListener(OooO0o oooO0o) {
        this.Oooo000 = oooO0o;
        if (this.Oooo00O == null) {
            this.Oooo00O = new C2032OooO0Oo();
        }
        this.OooOo.removeListener(this.Oooo00O);
        this.OooOo.addListener(this.Oooo00O);
    }

    public void setStripColor(int i) {
        this.OooOo0O.setColor(i);
        postInvalidate();
    }

    public void setStripFactor(float f) {
        this.OooOoO.OooO0OO(f);
    }

    public void setStripWeight(float f) {
        this.Oooo0o0 = f;
        requestLayout();
    }

    public void setTabIndex(int i) {
        OooOOO0(i, false);
    }

    public void setTitleSize(float f) {
        this.Oooo0 = f;
        this.OooOo0o.setTextSize(f);
        postInvalidate();
    }

    public void setTitles(int... iArr) {
        String[] strArr = new String[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            strArr[i] = getResources().getString(iArr[i]);
        }
        setTitles(strArr);
    }

    public void setTypeface(Typeface typeface) {
        this.Ooooo00 = typeface;
        this.OooOo0o.setTypeface(typeface);
        postInvalidate();
    }

    public void setViewPager(NG ng) {
        if (ng == null) {
            this.OoooOO0 = false;
            return;
        }
        if (ng.equals(this.OooOoo)) {
            return;
        }
        NG ng2 = this.OooOoo;
        if (ng2 != null) {
            ng2.setOnPageChangeListener(null);
        }
        if (ng.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not provide adapter instance.");
        }
        this.OoooOO0 = true;
        this.OooOoo = ng;
        ng.OooO0OO(this);
        OooOO0o();
        postInvalidate();
    }

    public C2031l9(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setStripGravity(OooOO0 oooOO0) {
        this.Oooo0OO = oooOO0;
        requestLayout();
    }

    public void setStripType(OooOO0O oooOO0O) {
        this.Oooo0O0 = oooOO0O;
        requestLayout();
    }

    public void setTitles(String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = strArr[i].toUpperCase();
        }
        this.OooOoo0 = strArr;
        requestLayout();
    }

    public void setTypeface(String str) {
        Typeface typefaceCreateFromAsset;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            typefaceCreateFromAsset = Typeface.createFromAsset(getContext().getAssets(), str);
        } catch (Exception e) {
            Typeface typefaceCreate = Typeface.create(Typeface.DEFAULT, 0);
            e.printStackTrace();
            typefaceCreateFromAsset = typefaceCreate;
        }
        setTypeface(typefaceCreateFromAsset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2031l9(Context context, AttributeSet attributeSet, int i) {
        String[] strArr;
        String[] strArr2;
        super(context, attributeSet, i);
        this.OooOOoo = new RectF();
        this.OooOo00 = new RectF();
        this.OooOo0 = new Rect();
        this.OooOo0O = new OooO00o(5);
        this.OooOo0o = new OooO0O0(5);
        this.OooOo = new ValueAnimator();
        this.OooOoO0 = new ArgbEvaluator();
        String[] stringArray = null;
        this.OooOoO = new InterpolatorC2034OooO0oO(0 == true ? 1 : 0);
        this.Oooo0oO = -1;
        this.Oooo0oo = -1;
        setWillNotDraw(false);
        C1864jG.o000oOoo(this, 1, null);
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1233Zj.C1238OooOO0o.o000o00o);
        try {
            setStripColor(typedArrayObtainStyledAttributes.getColor(C1233Zj.C1238OooOO0o.o000o0O, -65536));
            setTitleSize(typedArrayObtainStyledAttributes.getDimension(C1233Zj.C1238OooOO0o.o000o0oO, 0.0f));
            setStripWeight(typedArrayObtainStyledAttributes.getDimension(C1233Zj.C1238OooOO0o.o000oo0, 10.0f));
            setStripFactor(typedArrayObtainStyledAttributes.getFloat(C1233Zj.C1238OooOO0o.o000o0Oo, 2.5f));
            setStripType(typedArrayObtainStyledAttributes.getInt(C1233Zj.C1238OooOO0o.o000oOoo, 0));
            setStripGravity(typedArrayObtainStyledAttributes.getInt(C1233Zj.C1238OooOO0o.o000o0o0, 0));
            setTypeface(typedArrayObtainStyledAttributes.getString(C1233Zj.C1238OooOO0o.o000oo00));
            setInactiveColor(typedArrayObtainStyledAttributes.getColor(C1233Zj.C1238OooOO0o.o000o0o, -7829368));
            setActiveColor(typedArrayObtainStyledAttributes.getColor(C1233Zj.C1238OooOO0o.oooo00o, -1));
            setAnimationDuration(typedArrayObtainStyledAttributes.getInteger(C1233Zj.C1238OooOO0o.o000o0O0, OooooOo));
            setCornersRadius(typedArrayObtainStyledAttributes.getDimension(C1233Zj.C1238OooOO0o.o000o0OO, 5.0f));
            try {
                try {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(C1233Zj.C1238OooOO0o.o000o0oo, 0);
                    if (resourceId != 0) {
                        stringArray = typedArrayObtainStyledAttributes.getResources().getStringArray(resourceId);
                    }
                    if (stringArray == null) {
                        if (isInEditMode()) {
                            stringArray = new String[new Random().nextInt(5) + 1];
                            Arrays.fill(stringArray, "Title");
                        } else {
                            stringArray = new String[0];
                        }
                    }
                    setTitles(stringArray);
                } catch (Exception e) {
                    e.printStackTrace();
                    if (isInEditMode()) {
                        strArr2 = new String[new Random().nextInt(5) + 1];
                        Arrays.fill(strArr2, "Title");
                    } else {
                        strArr2 = new String[0];
                    }
                    setTitles(strArr2);
                }
                this.OooOo.setFloatValues(0.0f, 1.0f);
                this.OooOo.setInterpolator(new LinearInterpolator());
                this.OooOo.addUpdateListener(new OooO0OO());
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                if (isInEditMode()) {
                    strArr = new String[new Random().nextInt(5) + 1];
                    Arrays.fill(strArr, "Title");
                } else {
                    strArr = new String[0];
                }
                setTitles(strArr);
                throw th;
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // com.ninja.engine.NG.OooOO0
    public void OooO0OO(int i) {
    }
}
