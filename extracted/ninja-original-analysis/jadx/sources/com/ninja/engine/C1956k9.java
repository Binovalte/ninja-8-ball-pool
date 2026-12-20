package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import devlight.io.library.behavior.NavigationTabBarBehavior;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.k9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1956k9 extends View implements NG.OooOO0 {
    public static final float o000 = 0.25f;
    public static final int o0000 = -2;
    public static final int o00000o0 = 7;
    public static final String o00000oO = "Title";
    public static final int o00000oo = -1;
    public static final float o0000O = 0.5f;
    public static final int o0000O0 = 100;
    public static final int o0000O00 = -3;
    public static final int o0000O0O = 300;
    public static final int o0000OO = -1;
    public static final float o0000OOo = 0.0f;
    public static final int o0000Oo = 0;
    public static final float o0000Oo0 = 1.0f;
    public static final int o0000OoO = 255;
    public static final String o0000Ooo = "0";
    public static final float o0000o = 0.2f;
    public static final float o0000o0 = 0.3f;
    public static final float o0000o0O = 0.2f;
    public static final float o0000o0o = 0.2f;
    public static final int o0000oO = 200;
    public static final float o0000oO0 = 0.15f;
    public static final float o0000oOO = 0.25f;
    public static final float o0000oOo = 0.5f;
    public static final int o0000oo = -4;
    public static final float o0000oo0 = 0.75f;
    public static final float o0000ooO = 0.9f;
    public static final float o000O000 = 0.5f;
    public static final float o000OO = 0.5f;
    public static final float o000OoO = 0.75f;
    public final RectF OooOOoo;
    public Bitmap OooOo;
    public final RectF OooOo0;
    public final RectF OooOo00;
    public final Rect OooOo0O;
    public final RectF OooOo0o;
    public Bitmap OooOoO;
    public final Canvas OooOoO0;
    public final Canvas OooOoOO;
    public final Canvas OooOoo;
    public Bitmap OooOoo0;
    public Bitmap OooOooO;
    public final Canvas OooOooo;
    public final Paint Oooo;
    public boolean Oooo0;
    public NavigationTabBarBehavior Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public boolean Oooo0O0;
    public final Paint Oooo0OO;
    public final Paint Oooo0o;
    public final Paint Oooo0o0;
    public final Paint Oooo0oO;
    public final Paint Oooo0oo;
    public final OooOOOO OoooO;
    public final Paint OoooO0;
    public final Paint OoooO00;
    public final ValueAnimator OoooO0O;
    public int OoooOO0;
    public NG OoooOOO;
    public NG.OooOO0 OoooOOo;
    public int OoooOo0;
    public OooOOO OoooOoO;
    public Animator.AnimatorListener OoooOoo;
    public float Ooooo00;
    public float Ooooo0o;
    public float OooooO0;
    public float OooooOO;
    public float OooooOo;
    public float Oooooo;
    public float Oooooo0;
    public float OoooooO;
    public EnumC1963OooOOo Ooooooo;
    public boolean o00000;
    public boolean o000000;
    public boolean o000000O;
    public boolean o000000o;
    public int o00000O;
    public int o00000O0;
    public int o00000OO;
    public Typeface o00000Oo;
    public boolean o000OOo;
    public final List<OooOOO0> o000oOoO;
    public int o00O0O;
    public int o00Oo0;
    public int o00Ooo;
    public int o00o0O;
    public float o00oO0O;
    public float o00oO0o;
    public float o00ooo;
    public boolean o0O0O00;
    public boolean o0OO00O;
    public boolean o0OOO0o;
    public boolean o0Oo0oo;
    public EnumC1961OooOO0o o0OoOo0;
    public float o0ooOO0;
    public boolean o0ooOOo;
    public boolean o0ooOoO;
    public float oo000o;
    public boolean oo0o0Oo;
    public OooOO0O ooOO;
    public static final int o0000OO0 = Color.parseColor("#9f90af");
    public static final int o0000OOO = Color.parseColor("#605271");
    public static final Interpolator o000O0o = new DecelerateInterpolator();
    public static final Interpolator o000Ooo = new AccelerateInterpolator();
    public static final Interpolator o000O0O = new C2631o0O0OO0o();

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO */
    public class OooO implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ OooOOO0 OooO00o;

        public OooO(OooOOO0 oooOOO0) {
            this.OooO00o = oooOOO0;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.OooO00o.OooO0oo = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C1956k9.this.postInvalidate();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ int OooOOoo;

        public OooO00o(int i) {
            this.OooOOoo = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1956k9.this.OooOOoo(this.OooOOoo, true);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO0O0 */
    public class OooO0O0 extends Paint {
        public OooO0O0(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO0OO */
    public class OooO0OO extends Paint {
        public OooO0OO(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO0Oo, reason: case insensitive filesystem */
    public class C1957OooO0Oo extends Paint {
        public C1957OooO0Oo(int i) {
            super(i);
            setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO0o */
    public class OooO0o extends TextPaint {
        public OooO0o(int i) {
            super(i);
            setColor(-1);
            setTextAlign(Paint.Align.CENTER);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO0o0, reason: case insensitive filesystem */
    public class C1958OooO0o0 extends Paint {
        public C1958OooO0o0(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
            setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO0oO, reason: case insensitive filesystem */
    public class C1959OooO0oO extends TextPaint {
        public C1959OooO0oO(int i) {
            super(i);
            setTextAlign(Paint.Align.CENTER);
            setFakeBoldText(true);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooO0oo, reason: case insensitive filesystem */
    public class C1960OooO0oo implements ValueAnimator.AnimatorUpdateListener {
        public C1960OooO0oo() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C1956k9.this.OooOo(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOO0 */
    public class OooOO0 extends AnimatorListenerAdapter {
        public OooOO0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C1956k9.this.o0O0O00) {
                return;
            }
            animator.removeListener(this);
            animator.addListener(this);
            C1956k9 c1956k9 = C1956k9.this;
            OooOOO oooOOO = c1956k9.OoooOoO;
            if (oooOOO != null) {
                oooOOO.OooO0O0(c1956k9.o000oOoO.get(c1956k9.o00o0O), C1956k9.this.o00o0O);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1956k9 c1956k9 = C1956k9.this;
            OooOOO oooOOO = c1956k9.OoooOoO;
            if (oooOOO != null) {
                oooOOO.OooO00o(c1956k9.o000oOoO.get(c1956k9.o00o0O), C1956k9.this.o00o0O);
            }
            animator.removeListener(this);
            animator.addListener(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOO0O */
    public enum OooOO0O {
        TOP,
        BOTTOM;

        public static final int OooOo0 = 0;
        public static final int OooOo0O = 1;
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOO0o, reason: case insensitive filesystem */
    public enum EnumC1961OooOO0o {
        LEFT(0.25f),
        CENTER(0.5f),
        RIGHT(0.75f);

        public static final int OooOo = 1;
        public static final int OooOo0o = 0;
        public static final int OooOoO0 = 2;
        public final float OooOOoo;

        EnumC1961OooOO0o(float f) {
            this.OooOOoo = f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOO */
    public interface OooOOO {
        void OooO00o(OooOOO0 oooOOO0, int i);

        void OooO0O0(OooOOO0 oooOOO0, int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOO0 */
    public static class OooOOO0 {
        public boolean OooO;
        public int OooO00o;
        public final Bitmap OooO0O0;
        public final Bitmap OooO0OO;
        public String OooO0o;
        public String OooO0o0;
        public float OooO0oo;
        public boolean OooOO0;
        public final ValueAnimator OooOO0O;
        public float OooOO0o;
        public float OooOOO0;
        public final Matrix OooO0Oo = new Matrix();
        public String OooO0oO = "";

        /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOO0$OooO00o */
        public class OooO00o extends AnimatorListenerAdapter {
            public OooO00o() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                animator.removeListener(this);
                animator.addListener(this);
                if (OooOOO0.this.OooOO0) {
                    OooOOO0.this.OooOO0 = false;
                } else {
                    OooOOO0 oooOOO0 = OooOOO0.this;
                    oooOOO0.OooO = !oooOOO0.OooO;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (OooOOO0.this.OooOO0) {
                    OooOOO0 oooOOO0 = OooOOO0.this;
                    oooOOO0.OooO0o = oooOOO0.OooO0oO;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                animator.removeListener(this);
                animator.addListener(this);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOO0$OooO0O0 */
        public static class OooO0O0 {
            public final int OooO00o;
            public final Bitmap OooO0O0;
            public Bitmap OooO0OO;
            public String OooO0Oo;
            public String OooO0o0;

            public OooO0O0(Drawable drawable, int i) {
                Bitmap bitmapCreateBitmap;
                this.OooO00o = i;
                if (drawable == null) {
                    bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
                } else {
                    if (!(drawable instanceof BitmapDrawable)) {
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        this.OooO0O0 = bitmapCreateBitmap2;
                        Canvas canvas = new Canvas(bitmapCreateBitmap2);
                        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        drawable.draw(canvas);
                        return;
                    }
                    bitmapCreateBitmap = ((BitmapDrawable) drawable).getBitmap();
                }
                this.OooO0O0 = bitmapCreateBitmap;
            }

            public OooO0O0 OooO(String str) {
                this.OooO0Oo = str;
                return this;
            }

            public OooO0O0 OooO0o(String str) {
                this.OooO0o0 = str;
                return this;
            }

            public OooOOO0 OooO0oO() {
                return new OooOOO0(this);
            }

            public OooO0O0 OooO0oo(Drawable drawable) {
                Bitmap bitmap;
                if (drawable != null) {
                    if (drawable instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable).getBitmap();
                    } else {
                        this.OooO0OO = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(this.OooO0OO);
                        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        drawable.draw(canvas);
                    }
                    return this;
                }
                bitmap = null;
                this.OooO0OO = bitmap;
                return this;
            }
        }

        public OooOOO0(OooO0O0 oooO0O0) {
            this.OooO0o0 = "";
            this.OooO0o = "";
            ValueAnimator valueAnimator = new ValueAnimator();
            this.OooOO0O = valueAnimator;
            this.OooO00o = oooO0O0.OooO00o;
            this.OooO0O0 = oooO0O0.OooO0O0;
            this.OooO0OO = oooO0O0.OooO0OO;
            this.OooO0o0 = oooO0O0.OooO0Oo;
            this.OooO0o = oooO0O0.OooO0o0;
            valueAnimator.addListener(new OooO00o());
        }

        public int OooOOo() {
            return this.OooO00o;
        }

        public String OooOOo0() {
            return this.OooO0o;
        }

        public String OooOOoo() {
            return this.OooO0o0;
        }

        public void OooOo(String str) {
            this.OooO0o0 = str;
        }

        public boolean OooOo0() {
            return this.OooO;
        }

        public void OooOo00() {
            this.OooOO0 = false;
            if (this.OooOO0O.isRunning()) {
                this.OooOO0O.end();
            }
            if (this.OooO) {
                this.OooOO0O.setFloatValues(1.0f, 0.0f);
                this.OooOO0O.setInterpolator(C1956k9.o000Ooo);
                this.OooOO0O.setDuration(200L);
                this.OooOO0O.setRepeatMode(1);
                this.OooOO0O.setRepeatCount(0);
                this.OooOO0O.start();
            }
        }

        public void OooOo0O(String str) {
            this.OooO0o = str;
        }

        public void OooOo0o(int i) {
            this.OooO00o = i;
        }

        public void OooOoO() {
            if (this.OooOO0O.isRunning()) {
                this.OooOO0O.end();
            }
            if (this.OooO) {
                OooOo00();
            } else {
                OooOoO0();
            }
        }

        public void OooOoO0() {
            this.OooOO0 = false;
            if (this.OooOO0O.isRunning()) {
                this.OooOO0O.end();
            }
            if (this.OooO) {
                return;
            }
            this.OooOO0O.setFloatValues(0.0f, 1.0f);
            this.OooOO0O.setInterpolator(C1956k9.o000O0o);
            this.OooOO0O.setDuration(200L);
            this.OooOO0O.setRepeatMode(1);
            this.OooOO0O.setRepeatCount(0);
            this.OooOO0O.start();
        }

        public void OooOoOO(String str) {
            if (this.OooO) {
                if (this.OooOO0O.isRunning()) {
                    this.OooOO0O.end();
                }
                this.OooO0oO = str;
                this.OooOO0 = true;
                this.OooOO0O.setFloatValues(1.0f, 0.0f);
                this.OooOO0O.setDuration(100L);
                this.OooOO0O.setRepeatMode(2);
                this.OooOO0O.setRepeatCount(1);
                this.OooOO0O.start();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOOO */
    public class OooOOOO implements Interpolator {
        public static final float OooO0OO = 1.0f;
        public boolean OooO00o;

        public OooOOOO() {
        }

        public final float OooO0O0(float f, boolean z) {
            this.OooO00o = z;
            return getInterpolation(f);
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return this.OooO00o ? (float) (1.0d - Math.pow(1.0f - f, 2.0d)) : (float) Math.pow(f, 2.0d);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOOo, reason: case insensitive filesystem */
    public class C1962OooOOOo extends Scroller {
        public C1962OooOOOo(Context context) {
            super(context, new AccelerateDecelerateInterpolator());
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, C1956k9.this.OoooOO0);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, C1956k9.this.OoooOO0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOo, reason: case insensitive filesystem */
    public enum EnumC1963OooOOo {
        ALL,
        ACTIVE;

        public static final int OooOo0 = 0;
        public static final int OooOo0O = 1;
    }

    /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOo0, reason: case insensitive filesystem */
    public static class C1964OooOOo0 extends View.BaseSavedState {
        public static final Parcelable.Creator<C1964OooOOo0> CREATOR = new OooO00o();
        public int OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.k9$OooOOo0$OooO00o */
        public static class OooO00o implements Parcelable.Creator<C1964OooOOo0> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C1964OooOOo0 createFromParcel(Parcel parcel) {
                return new C1964OooOOo0(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C1964OooOOo0[] newArray(int i) {
                return new C1964OooOOo0[i];
            }
        }

        public C1964OooOOo0(Parcel parcel) {
            super(parcel);
            this.OooOOoo = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOOoo);
        }

        public /* synthetic */ C1964OooOOo0(Parcel parcel, OooO0O0 oooO0O0) {
            this(parcel);
        }

        public C1964OooOOo0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public C1956k9(Context context) {
        this(context, null);
    }

    public boolean OooO() {
        return this.Oooo00o;
    }

    @Override // com.ninja.engine.NG.OooOO0
    public void OooO00o(int i, float f, int i2) {
        NG.OooOO0 oooOO0 = this.OoooOOo;
        if (oooOO0 != null) {
            oooOO0.OooO00o(i, f, i2);
        }
        if (!this.o00000) {
            int i3 = this.o00o0O;
            this.o000000 = i < i3;
            this.o00Ooo = i3;
            this.o00o0O = i;
            float f2 = this.Ooooo00;
            float f3 = i * f2;
            this.oo000o = f3;
            this.o00oO0o = f3 + f2;
            OooOo(f);
        }
        if (this.OoooO0O.isRunning() || !this.o00000) {
            return;
        }
        this.o00ooo = 0.0f;
        this.o00000 = false;
    }

    @Override // com.ninja.engine.NG.OooOO0
    public void OooO0O0(int i) {
        OooOOO oooOOO;
        this.OoooOo0 = i;
        if (i == 0) {
            NG.OooOO0 oooOO0 = this.OoooOOo;
            if (oooOO0 != null) {
                oooOO0.OooO0OO(this.o00o0O);
            }
            if (this.o0O0O00 && (oooOOO = this.OoooOoO) != null) {
                oooOOO.OooO0O0(this.o000oOoO.get(this.o00o0O), this.o00o0O);
            }
        }
        NG.OooOO0 oooOO1 = this.OoooOOo;
        if (oooOO1 != null) {
            oooOO1.OooO0O0(i);
        }
    }

    public float OooO0Oo(float f) {
        return Math.max(Math.min(f, 1.0f), 0.0f);
    }

    public void OooO0o() {
        NavigationTabBarBehavior navigationTabBarBehavior = this.Oooo000;
        if (navigationTabBarBehavior != null) {
            navigationTabBarBehavior.OooooOO(this, (int) getBarHeight(), true);
        } else if (getParent() == null || !(getParent() instanceof CoordinatorLayout)) {
            OooOOOo();
        } else {
            this.Oooo0 = true;
            this.Oooo0O0 = true;
        }
    }

    public void OooO0o0() {
        this.o00Ooo = -1;
        this.o00o0O = -1;
        float f = this.Ooooo00 * (-1.0f);
        this.oo000o = f;
        this.o00oO0o = f;
        OooOo(0.0f);
    }

    public boolean OooO0oO() {
        return this.oo0o0Oo;
    }

    public boolean OooO0oo() {
        return this.o0ooOoO;
    }

    public boolean OooOO0() {
        return this.o0OOO0o;
    }

    public boolean OooOO0O() {
        return this.o0OO00O;
    }

    public boolean OooOO0o() {
        return this.o0Oo0oo;
    }

    public void OooOOO() {
        requestLayout();
        postInvalidate();
    }

    public boolean OooOOO0() {
        return this.o0ooOOo;
    }

    public void OooOOOO() {
        if (this.OoooOOO == null) {
            return;
        }
        try {
            Field declaredField = NG.class.getDeclaredField("OooOoo0");
            declaredField.setAccessible(true);
            declaredField.set(this.OoooOOO, new C1962OooOOOo(getContext()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void OooOOOo() {
        C1864jG.OooO0oO(this).OooOoo0(getBarHeight()).OooOo00(new C2631o0O0OO0o()).OooOOoo(300L).OooOoO0();
    }

    public void OooOOo() {
        this.OoooO0.setTypeface(this.oo0o0Oo ? this.o00000Oo : Typeface.create(Typeface.DEFAULT, 0));
    }

    public void OooOOo0() {
        C1864jG.OooO0oO(this).OooOoo0(0.0f).OooOo00(o000O0O).OooOOoo(300L).OooOoO0();
    }

    public void OooOOoo(int i, boolean z) {
        float f;
        if (this.OoooO0O.isRunning() || this.o000oOoO.isEmpty()) {
            return;
        }
        int i2 = this.o00o0O;
        if (i2 == -1) {
            z = true;
        }
        if (i == i2) {
            z = true;
        }
        int iMax = Math.max(0, Math.min(i, this.o000oOoO.size() - 1));
        int i3 = this.o00o0O;
        this.o000000 = iMax < i3;
        this.o00Ooo = i3;
        this.o00o0O = iMax;
        this.o00000 = true;
        if (this.o0O0O00) {
            NG ng = this.OoooOOO;
            if (ng == null) {
                throw new IllegalStateException("ViewPager is null.");
            }
            ng.OoooO0O(iMax, !z);
        }
        if (z) {
            f = this.o00o0O * this.Ooooo00;
            this.oo000o = f;
        } else {
            this.oo000o = this.o00oO0O;
            f = this.o00o0O * this.Ooooo00;
        }
        this.o00oO0o = f;
        if (!z) {
            this.OoooO0O.start();
            return;
        }
        OooOo(1.0f);
        OooOOO oooOOO = this.OoooOoO;
        if (oooOOO != null) {
            oooOOO.OooO00o(this.o000oOoO.get(this.o00o0O), this.o00o0O);
        }
        if (!this.o0O0O00) {
            OooOOO oooOOO2 = this.OoooOoO;
            if (oooOOO2 != null) {
                oooOOO2.OooO0O0(this.o000oOoO.get(this.o00o0O), this.o00o0O);
                return;
            }
            return;
        }
        if (!this.OoooOOO.OooOoo0()) {
            this.OoooOOO.OooO0o0();
        }
        if (this.OoooOOO.OooOoo0()) {
            this.OoooOOO.OooOo00(0.0f);
        }
        if (this.OoooOOO.OooOoo0()) {
            this.OoooOOO.OooOOo();
        }
    }

    public void OooOo(float f) {
        this.o00ooo = f;
        float f2 = this.oo000o;
        float fOooO0O0 = this.OoooO.OooO0O0(f, this.o000000);
        float f3 = this.o00oO0o;
        float f4 = this.oo000o;
        this.o00oO0O = f2 + (fOooO0O0 * (f3 - f4));
        this.o0ooOO0 = f4 + this.Ooooo00 + (this.OoooO.OooO0O0(f, !this.o000000) * (this.o00oO0o - this.oo000o));
        postInvalidate();
    }

    public void OooOo0() {
        NavigationTabBarBehavior navigationTabBarBehavior = this.Oooo000;
        if (navigationTabBarBehavior != null) {
            navigationTabBarBehavior.o00O0O(this, true);
        } else {
            OooOOo0();
        }
    }

    public void OooOo00(NG ng, int i) {
        setViewPager(ng);
        this.o00o0O = i;
        if (this.o0O0O00) {
            this.OoooOOO.OoooO0O(i, true);
        }
        postInvalidate();
    }

    public void OooOo0O(OooOOO0 oooOOO0, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i) {
        Paint paint;
        int iOooO0Oo;
        if (this.o0ooOOo && this.Ooooooo == EnumC1963OooOOo.ACTIVE) {
            oooOOO0.OooO0Oo.setTranslate(f, f2 - ((f2 - f3) * f4));
        }
        float f9 = oooOOO0.OooOO0o;
        float f10 = 0.0f;
        if (!this.o0OOO0o) {
            f7 = 0.0f;
        }
        float f11 = f9 + f7;
        oooOOO0.OooO0Oo.postScale(f11, f11, f5, f6);
        this.OoooO00.setTextSize(this.OooooOo * f8);
        if (this.Ooooooo == EnumC1963OooOOo.ACTIVE) {
            this.OoooO00.setAlpha(i);
        }
        if (oooOOO0.OooO0OO == null) {
            paint = this.Oooo0oO;
            iOooO0Oo = 255;
        } else {
            if (f4 <= 0.475f) {
                f10 = 1.0f - (f4 * 2.1f);
            } else {
                float f12 = f4 >= 0.525f ? (f4 - 0.55f) * 1.9f : 0.0f;
                this.Oooo0oO.setAlpha((int) (OooO0Oo(f10) * 255.0f));
                paint = this.Oooo0oo;
                iOooO0Oo = (int) (OooO0Oo(f12) * 255.0f);
            }
            this.Oooo0oO.setAlpha((int) (OooO0Oo(f10) * 255.0f));
            paint = this.Oooo0oo;
            iOooO0Oo = (int) (OooO0Oo(f12) * 255.0f);
        }
        paint.setAlpha(iOooO0Oo);
    }

    public void OooOo0o(OooOOO0 oooOOO0, float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.o0ooOOo && this.Ooooooo == EnumC1963OooOOo.ACTIVE) {
            oooOOO0.OooO0Oo.setTranslate(f, f2);
        }
        oooOOO0.OooO0Oo.postScale(oooOOO0.OooOO0o, oooOOO0.OooOO0o, f5, f6);
        this.OoooO00.setTextSize(this.OooooOo);
        if (this.Ooooooo == EnumC1963OooOOo.ACTIVE) {
            this.OoooO00.setAlpha(0);
        }
        if (oooOOO0.OooO0OO == null) {
            this.Oooo0oO.setAlpha(255);
        } else {
            this.Oooo0oo.setAlpha(0);
        }
    }

    public void OooOoO() {
        if (this.o0Oo0oo) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.o00000O0, PorterDuff.Mode.SRC_IN);
            this.Oooo0oO.setColorFilter(porterDuffColorFilter);
            this.Oooo0oo.setColorFilter(porterDuffColorFilter);
        } else {
            this.Oooo0oO.reset();
            this.Oooo0oo.reset();
        }
        postInvalidate();
    }

    public void OooOoO0(OooOOO0 oooOOO0, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i) {
        float f9;
        if (this.o0ooOOo && this.Ooooooo == EnumC1963OooOOo.ACTIVE) {
            oooOOO0.OooO0Oo.setTranslate(f, f3 + ((f2 - f3) * f4));
        }
        float f10 = 0.0f;
        float f11 = oooOOO0.OooOO0o + (this.o0OOO0o ? oooOOO0.OooOOO0 - f7 : 0.0f);
        oooOOO0.OooO0Oo.postScale(f11, f11, f5, f6);
        this.OoooO00.setTextSize(this.OooooOo * f8);
        if (this.Ooooooo == EnumC1963OooOOo.ACTIVE) {
            this.OoooO00.setAlpha(i);
        }
        if (oooOOO0.OooO0OO == null) {
            this.Oooo0oO.setAlpha(255);
            return;
        }
        if (f4 <= 0.475f) {
            f9 = 1.0f - (f4 * 2.1f);
        } else {
            f10 = f4 >= 0.525f ? (f4 - 0.55f) * 1.9f : 0.0f;
            f9 = 0.0f;
        }
        this.Oooo0oO.setAlpha((int) (OooO0Oo(f10) * 255.0f));
        this.Oooo0oo.setAlpha((int) (OooO0Oo(f9) * 255.0f));
    }

    public int getActiveColor() {
        return this.o00000O;
    }

    public int getAnimationDuration() {
        return this.OoooOO0;
    }

    public int getBadgeBgColor() {
        return this.o00Oo0;
    }

    public OooOO0O getBadgeGravity() {
        return this.ooOO;
    }

    public float getBadgeMargin() {
        return this.Oooooo;
    }

    public EnumC1961OooOO0o getBadgePosition() {
        return this.o0OoOo0;
    }

    public float getBadgeSize() {
        return this.OoooooO;
    }

    public int getBadgeTitleColor() {
        return this.o00O0O;
    }

    public float getBarHeight() {
        return this.OooOOoo.height();
    }

    public int getBgColor() {
        return this.o00000OO;
    }

    public float getCornersRadius() {
        return this.OooooOO;
    }

    public float getIconSizeFraction() {
        return this.OooooO0;
    }

    public int getInactiveColor() {
        return this.o00000O0;
    }

    public int getModelIndex() {
        return this.o00o0O;
    }

    public List<OooOOO0> getModels() {
        return this.o000oOoO;
    }

    public OooOOO getOnTabBarSelectedIndexListener() {
        return this.OoooOoO;
    }

    public EnumC1963OooOOo getTitleMode() {
        return this.Ooooooo;
    }

    public float getTitleSize() {
        return this.OooooOo;
    }

    public Typeface getTypeface() {
        return this.o00000Oo;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
        int i = this.o00o0O;
        OooO0o0();
        post(new OooO00o(i));
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02bc A[PHI: r13 r14 r15 r26
      0x02bc: PHI (r13v22 float) = (r13v20 float), (r13v27 float) binds: [B:89:0x02ec, B:81:0x02a5] A[DONT_GENERATE, DONT_INLINE]
      0x02bc: PHI (r14v10 float) = (r14v9 float), (r14v15 float) binds: [B:89:0x02ec, B:81:0x02a5] A[DONT_GENERATE, DONT_INLINE]
      0x02bc: PHI (r15v4 int) = (r15v3 int), (r15v9 int) binds: [B:89:0x02ec, B:81:0x02a5] A[DONT_GENERATE, DONT_INLINE]
      0x02bc: PHI (r26v2 float) = (r26v1 float), (r26v6 float) binds: [B:89:0x02ec, B:81:0x02a5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        Paint paint;
        int i2;
        float height;
        float width;
        float f2;
        int i3;
        float f3;
        float f4;
        int iHeight = (int) (this.OooOOoo.height() + this.Oooooo);
        Bitmap bitmap = this.OooOo;
        if (bitmap == null || bitmap.isRecycled()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.OooOOoo.width(), iHeight, Bitmap.Config.ARGB_8888);
            this.OooOo = bitmapCreateBitmap;
            this.OooOoO0.setBitmap(bitmapCreateBitmap);
        }
        Bitmap bitmap2 = this.OooOooO;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((int) this.OooOOoo.width(), iHeight, Bitmap.Config.ARGB_8888);
            this.OooOooO = bitmapCreateBitmap2;
            this.OooOooo.setBitmap(bitmapCreateBitmap2);
        }
        Bitmap bitmap3 = this.OooOoO;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((int) this.OooOOoo.width(), iHeight, Bitmap.Config.ARGB_8888);
            this.OooOoO = bitmapCreateBitmap3;
            this.OooOoOO.setBitmap(bitmapCreateBitmap3);
        }
        if (this.o0ooOOo) {
            Bitmap bitmap4 = this.OooOoo0;
            if (bitmap4 == null || bitmap4.isRecycled()) {
                Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap((int) this.OooOOoo.width(), iHeight, Bitmap.Config.ARGB_8888);
                this.OooOoo0 = bitmapCreateBitmap4;
                this.OooOoo.setBitmap(bitmapCreateBitmap4);
            }
        } else {
            this.OooOoo0 = null;
        }
        Canvas canvas2 = this.OooOoO0;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        boolean z = false;
        canvas2.drawColor(0, mode);
        this.OooOooo.drawColor(0, mode);
        this.OooOoOO.drawColor(0, mode);
        if (this.o0ooOOo) {
            this.OooOoo.drawColor(0, mode);
        }
        float f5 = this.OooooOO;
        if (f5 == 0.0f) {
            canvas.drawRect(this.OooOo00, this.Oooo0o0);
        } else {
            canvas.drawRoundRect(this.OooOo00, f5, f5, this.Oooo0o0);
        }
        float f6 = this.ooOO == OooOO0O.TOP ? this.Oooooo : 0.0f;
        for (int i4 = 0; i4 < this.o000oOoO.size(); i4++) {
            this.Oooo0OO.setColor(this.o000oOoO.get(i4).OooOOo());
            if (this.o000OOo) {
                float f7 = this.Ooooo00;
                float f8 = i4 * f7;
                this.OooOoO0.drawRect(f8, f6, f8 + f7, this.OooOOoo.height() + f6, this.Oooo0OO);
            } else {
                float f9 = this.Ooooo00;
                float f10 = f9 * i4;
                this.OooOoO0.drawRect(0.0f, f10, this.OooOOoo.width(), f10 + f9, this.Oooo0OO);
            }
        }
        if (this.o000OOo) {
            this.OooOo0.set(this.o00oO0O, f6, this.o0ooOO0, this.OooOOoo.height() + f6);
        } else {
            this.OooOo0.set(0.0f, this.o00oO0O, this.OooOOoo.width(), this.o0ooOO0);
        }
        float f11 = this.OooooOO;
        if (f11 == 0.0f) {
            this.OooOooo.drawRect(this.OooOo0, this.Oooo0OO);
        } else {
            this.OooOooo.drawRoundRect(this.OooOo0, f11, f11, this.Oooo0OO);
        }
        this.OooOoO0.drawBitmap(this.OooOooO, 0.0f, 0.0f, this.Oooo0o);
        float f12 = this.Ooooo0o + this.Oooooo0 + this.OooooOo;
        int i5 = 0;
        while (true) {
            i = 1;
            if (i5 >= this.o000oOoO.size()) {
                break;
            }
            OooOOO0 oooOOO0 = this.o000oOoO.get(i5);
            float f13 = this.Ooooo00;
            float f14 = i5;
            float f15 = (f13 * f14) + (f13 * 0.5f);
            float fHeight = this.OooOOoo.height() - ((this.OooOOoo.height() - f12) * 0.5f);
            if (this.o000OOo) {
                float f16 = this.Ooooo00;
                width = (f14 * f16) + ((f16 - oooOOO0.OooO0O0.getWidth()) * 0.5f);
                height = (this.OooOOoo.height() - oooOOO0.OooO0O0.getHeight()) * 0.5f;
            } else {
                float fWidth = (this.OooOOoo.width() - oooOOO0.OooO0O0.getWidth()) * 0.5f;
                float f17 = this.Ooooo00;
                height = (f14 * f17) + ((f17 - oooOOO0.OooO0O0.getHeight()) * 0.5f);
                width = fWidth;
            }
            float width2 = width + (oooOOO0.OooO0O0.getWidth() * 0.5f);
            float height2 = height + (oooOOO0.OooO0O0.getHeight() * 0.5f);
            float height3 = height - (oooOOO0.OooO0O0.getHeight() * 0.25f);
            oooOOO0.OooO0Oo.setTranslate(width, (this.o0ooOOo && this.Ooooooo == EnumC1963OooOOo.ALL) ? height3 : height);
            float fOooO0O0 = this.OoooO.OooO0O0(this.o00ooo, true);
            float fOooO0O1 = this.OoooO.OooO0O0(this.o00ooo, z);
            float f18 = oooOOO0.OooOOO0 * fOooO0O0;
            float f19 = oooOOO0.OooOOO0 * fOooO0O1;
            int i6 = (int) (fOooO0O0 * 255.0f);
            int i7 = 255 - ((int) (255.0f * fOooO0O1));
            boolean z2 = this.o0OOO0o;
            float f20 = z2 ? (fOooO0O0 * 0.2f) + 1.0f : 1.0f;
            float f21 = z2 ? 1.2f - (0.2f * fOooO0O1) : f20;
            this.Oooo0oO.setAlpha(255);
            if (oooOOO0.OooO0OO != null) {
                this.Oooo0oo.setAlpha(255);
            }
            if (!this.o00000) {
                f2 = f15;
                i3 = i5;
                f3 = f6;
                int i8 = this.o00o0O;
                if (i3 == i8 + 1) {
                    f4 = fHeight;
                    OooOo0O(oooOOO0, width, height, height3, fOooO0O0, width2, height2, f18, f20, i6);
                } else {
                    f4 = fHeight;
                    if (i3 == i8) {
                        OooOoO0(oooOOO0, width, height, height3, fOooO0O1, width2, height2, f19, f21, i7);
                    } else {
                        OooOo0o(oooOOO0, width, height, f20, f18, width2, height2);
                    }
                }
            } else if (this.o00o0O == i5) {
                f4 = fHeight;
                f2 = f15;
                i3 = i5;
                f3 = f6;
                OooOo0O(oooOOO0, width, height, height3, fOooO0O0, width2, height2, f18, f20, i6);
            } else {
                f4 = fHeight;
                f2 = f15;
                i3 = i5;
                f3 = f6;
                if (this.o00Ooo == i3) {
                    OooOoO0(oooOOO0, width, height, height3, fOooO0O1, width2, height2, f19, f21, i7);
                } else {
                    OooOo0o(oooOOO0, width, height, f20, f18, width2, height2);
                }
            }
            if (oooOOO0.OooO0OO != null ? !(this.Oooo0oO.getAlpha() == 0 || oooOOO0.OooO0O0 == null || oooOOO0.OooO0O0.isRecycled()) : !(oooOOO0.OooO0O0 == null || oooOOO0.OooO0O0.isRecycled())) {
                this.OooOoOO.drawBitmap(oooOOO0.OooO0O0, oooOOO0.OooO0Oo, this.Oooo0oO);
            }
            if (this.Oooo0oo.getAlpha() != 0 && oooOOO0.OooO0OO != null && !oooOOO0.OooO0OO.isRecycled()) {
                this.OooOoOO.drawBitmap(oooOOO0.OooO0OO, oooOOO0.OooO0Oo, this.Oooo0oo);
            }
            if (this.o0ooOOo) {
                this.OooOoo.drawText(isInEditMode() ? "Title" : oooOOO0.OooOOoo(), f2, f4, this.OoooO00);
            }
            i5 = i3 + 1;
            f6 = f3;
            z = false;
        }
        float f22 = f6;
        if (this.o000OOo) {
            f = 0.0f;
            this.OooOo0.set(this.o00oO0O, 0.0f, this.o0ooOO0, this.OooOOoo.height());
        } else {
            f = 0.0f;
        }
        float f23 = this.OooooOO;
        if (f23 == f) {
            if (this.o0Oo0oo) {
                this.OooOoOO.drawRect(this.OooOo0, this.Oooo);
            }
            if (this.o0ooOOo) {
                this.OooOoo.drawRect(this.OooOo0, this.Oooo);
            }
        } else {
            if (this.o0Oo0oo) {
                this.OooOoOO.drawRoundRect(this.OooOo0, f23, f23, this.Oooo);
            }
            if (this.o0ooOOo) {
                Canvas canvas3 = this.OooOoo;
                RectF rectF = this.OooOo0;
                float f24 = this.OooooOO;
                canvas3.drawRoundRect(rectF, f24, f24, this.Oooo);
            }
        }
        canvas.drawBitmap(this.OooOo, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(this.OooOoO, 0.0f, f22, (Paint) null);
        if (this.o0ooOOo) {
            canvas.drawBitmap(this.OooOoo0, 0.0f, f22, (Paint) null);
        }
        if (this.o0ooOoO) {
            OooOO0O oooOO0O = this.ooOO;
            OooOO0O oooOO0O2 = OooOO0O.TOP;
            float fHeight2 = oooOO0O == oooOO0O2 ? this.Oooooo : this.OooOOoo.height();
            float fHeight3 = this.ooOO == oooOO0O2 ? 0.0f : this.OooOOoo.height() - this.Oooooo;
            int i9 = 0;
            while (i9 < this.o000oOoO.size()) {
                OooOOO0 oooOOO1 = this.o000oOoO.get(i9);
                if (isInEditMode() || TextUtils.isEmpty(oooOOO1.OooOOo0())) {
                    oooOOO1.OooOo0O(o0000Ooo);
                }
                this.OoooO0.setTextSize(this.OoooooO * oooOOO1.OooO0oo);
                this.OoooO0.getTextBounds(oooOOO1.OooOOo0(), 0, oooOOO1.OooOOo0().length(), this.OooOo0O);
                float f25 = this.OoooooO * 0.5f;
                float f26 = 0.75f * f25;
                float f27 = this.Ooooo00;
                float f28 = (i9 * f27) + (f27 * this.o0OoOo0.OooOOoo);
                float f29 = this.Oooooo * oooOOO1.OooO0oo;
                if (oooOOO1.OooOOo0().length() == i) {
                    this.OooOo0o.set(f28 - f29, fHeight2 - f29, f28 + f29, f29 + fHeight2);
                } else {
                    this.OooOo0o.set(f28 - Math.max(f29, this.OooOo0O.centerX() + f25), fHeight2 - f29, Math.max(f29, this.OooOo0O.centerX() + f25) + f28, (f26 * 2.0f) + fHeight3 + this.OooOo0O.height());
                }
                if (oooOOO1.OooO0oo == 0.0f) {
                    paint = this.OoooO0;
                    i2 = 0;
                } else {
                    paint = this.OoooO0;
                    i2 = this.o00Oo0;
                    if (i2 == -3) {
                        i2 = this.o00000O;
                    }
                }
                paint.setColor(i2);
                this.OoooO0.setAlpha((int) (oooOOO1.OooO0oo * 255.0f));
                float fHeight4 = this.OooOo0o.height() * 0.5f;
                canvas.drawRoundRect(this.OooOo0o, fHeight4, fHeight4, this.OoooO0);
                if (oooOOO1.OooO0oo == 0.0f) {
                    this.OoooO0.setColor(0);
                } else {
                    Paint paint2 = this.OoooO0;
                    int iOooOOo = this.o00O0O;
                    if (iOooOOo == -3) {
                        iOooOOo = oooOOO1.OooOOo();
                    }
                    paint2.setColor(iOooOOo);
                }
                this.OoooO0.setAlpha((int) (oooOOO1.OooO0oo * 255.0f));
                canvas.drawText(oooOOO1.OooOOo0(), f28, (((((this.OooOo0o.height() * 0.5f) + (this.OooOo0O.height() * 0.5f)) - this.OooOo0O.bottom) + fHeight3) + this.OooOo0O.height()) - (this.OooOo0O.height() * oooOOO1.OooO0oo), this.OoooO0);
                i9++;
                i = 1;
            }
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.o000oOoO.isEmpty() || size == 0 || size2 == 0) {
            return;
        }
        if (size > size2) {
            this.o000OOo = true;
            float size3 = size / this.o000oOoO.size();
            this.Ooooo00 = size3;
            float f = size2;
            if (size3 > f) {
                size3 = f;
            }
            boolean z = this.o0ooOoO;
            if (z) {
                size3 -= size3 * 0.2f;
            }
            float f2 = this.OooooO0;
            if (f2 == -4.0f) {
                f2 = 0.5f;
            }
            this.Ooooo0o = f2 * size3;
            if (this.OooooOo == -2.0f) {
                this.OooooOo = size3 * 0.2f;
            }
            this.Oooooo0 = 0.15f * size3;
            if (z) {
                if (this.OoooooO == -2.0f) {
                    this.OoooooO = size3 * 0.2f * 0.9f;
                }
                Rect rect = new Rect();
                this.OoooO0.setTextSize(this.OoooooO);
                this.OoooO0.getTextBounds(o0000Ooo, 0, 1, rect);
                this.Oooooo = (rect.height() * 0.5f) + (this.OoooooO * 0.5f * 0.75f);
            }
        } else {
            this.Oooo00o = false;
            this.o000OOo = false;
            this.o0ooOOo = false;
            this.o0ooOoO = false;
            float size4 = size2 / this.o000oOoO.size();
            this.Ooooo00 = size4;
            float f3 = size;
            if (size4 > f3) {
                size4 = f3;
            }
            float f4 = this.OooooO0;
            this.Ooooo0o = (int) (size4 * (f4 != -4.0f ? f4 : 0.5f));
        }
        this.OooOOoo.set(0.0f, 0.0f, size, size2 - this.Oooooo);
        float f5 = this.ooOO == OooOO0O.TOP ? this.Oooooo : 0.0f;
        this.OooOo00.set(0.0f, f5, this.OooOOoo.width(), this.OooOOoo.height() + f5);
        for (OooOOO0 oooOOO0 : this.o000oOoO) {
            oooOOO0.OooOO0o = this.Ooooo0o / (oooOOO0.OooO0O0.getWidth() > oooOOO0.OooO0O0.getHeight() ? oooOOO0.OooO0O0.getWidth() : oooOOO0.OooO0O0.getHeight());
            oooOOO0.OooOOO0 = oooOOO0.OooOO0o * (this.o0ooOOo ? 0.2f : 0.3f);
        }
        this.OooOo = null;
        this.OooOooO = null;
        this.OooOoO = null;
        if (this.o0ooOOo) {
            this.OooOoo0 = null;
        }
        if (isInEditMode() || !this.o0O0O00) {
            this.o00000 = true;
            if (isInEditMode()) {
                this.o00o0O = new Random().nextInt(this.o000oOoO.size());
                if (this.o0ooOoO) {
                    for (int i3 = 0; i3 < this.o000oOoO.size(); i3++) {
                        OooOOO0 oooOOO1 = this.o000oOoO.get(i3);
                        if (i3 == this.o00o0O) {
                            oooOOO1.OooO0oo = 1.0f;
                            oooOOO1.OooOoO0();
                        } else {
                            oooOOO1.OooO0oo = 0.0f;
                            oooOOO1.OooOo00();
                        }
                    }
                }
            }
            float f6 = this.o00o0O * this.Ooooo00;
            this.oo000o = f6;
            this.o00oO0o = f6;
            OooOo(1.0f);
        }
        if (this.Oooo00O) {
            return;
        }
        setBehaviorEnabled(this.Oooo00o);
        this.Oooo00O = true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C1964OooOOo0 c1964OooOOo0 = (C1964OooOOo0) parcelable;
        super.onRestoreInstanceState(c1964OooOOo0.getSuperState());
        this.o00o0O = c1964OooOOo0.OooOOoo;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C1964OooOOo0 c1964OooOOo0 = new C1964OooOOo0(super.onSaveInstanceState());
        c1964OooOOo0.OooOOoo = this.o00o0O;
        return c1964OooOOo0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
    
        if (r4.o000000O != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
    
        r2 = true;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NG ng;
        float y;
        if (this.OoooO0O.isRunning() || this.OoooOo0 != 0) {
            return true;
        }
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.o000000O = true;
            if (this.o0O0O00 && this.o0OO00O) {
                if (this.o000OOo) {
                }
                this.o000000o = z;
            }
        } else if (action == 1) {
            if (this.o000000O) {
                playSoundEffect(0);
                setModelIndex((int) ((this.o000OOo ? motionEvent.getX() : motionEvent.getY()) / this.Ooooo00));
            }
            this.o000000o = false;
            this.o000000O = false;
        } else if (action != 2) {
            this.o000000o = false;
            this.o000000O = false;
        } else if (this.o000000o) {
            if (this.o000OOo) {
                ng = this.OoooOOO;
                y = motionEvent.getX();
            } else {
                ng = this.OoooOOO;
                y = motionEvent.getY();
            }
            ng.OoooO0O((int) (y / this.Ooooo00), true);
        }
        return true;
    }

    public void setActiveColor(int i) {
        this.o00000O = i;
        this.Oooo.setColor(i);
        OooOoO();
    }

    public void setAnimationDuration(int i) {
        this.OoooOO0 = i;
        this.OoooO0O.setDuration(i);
        OooOOOO();
    }

    public void setBadgeBgColor(int i) {
        this.o00Oo0 = i;
    }

    public void setBadgeGravity(int i) {
        setBadgeGravity(i != 1 ? OooOO0O.TOP : OooOO0O.BOTTOM);
    }

    public void setBadgePosition(int i) {
        EnumC1961OooOO0o enumC1961OooOO0o;
        if (i != 0) {
            enumC1961OooOO0o = i != 1 ? EnumC1961OooOO0o.RIGHT : EnumC1961OooOO0o.CENTER;
        } else {
            enumC1961OooOO0o = EnumC1961OooOO0o.LEFT;
        }
        setBadgePosition(enumC1961OooOO0o);
    }

    public void setBadgeSize(float f) {
        this.OoooooO = f;
        if (f == -2.0f) {
            requestLayout();
        }
    }

    public void setBadgeTitleColor(int i) {
        this.o00O0O = i;
    }

    public void setBehaviorEnabled(boolean z) {
        this.Oooo00o = z;
        if (getParent() == null || !(getParent() instanceof CoordinatorLayout)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        NavigationTabBarBehavior navigationTabBarBehavior = this.Oooo000;
        if (navigationTabBarBehavior == null) {
            this.Oooo000 = new NavigationTabBarBehavior(z);
        } else {
            navigationTabBarBehavior.o00Oo0(z);
        }
        ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooOOo0(this.Oooo000);
        if (this.Oooo0) {
            this.Oooo0 = false;
            this.Oooo000.OooooOO(this, (int) getBarHeight(), this.Oooo0O0);
        }
    }

    public void setBgColor(int i) {
        this.o00000OO = i;
        this.Oooo0o0.setColor(i);
        postInvalidate();
    }

    public void setCornersRadius(float f) {
        this.OooooOO = f;
        postInvalidate();
    }

    public void setIconSizeFraction(float f) {
        this.OooooO0 = f;
        requestLayout();
    }

    public void setInactiveColor(int i) {
        this.o00000O0 = i;
        this.OoooO00.setColor(i);
        OooOoO();
    }

    public void setIsBadgeUseTypeface(boolean z) {
        this.oo0o0Oo = z;
        OooOOo();
        postInvalidate();
    }

    public void setIsBadged(boolean z) {
        this.o0ooOoO = z;
        requestLayout();
    }

    public void setIsScaled(boolean z) {
        this.o0OOO0o = z;
        requestLayout();
    }

    public void setIsSwiped(boolean z) {
        this.o0OO00O = z;
    }

    public void setIsTinted(boolean z) {
        this.o0Oo0oo = z;
        OooOoO();
    }

    public void setIsTitled(boolean z) {
        this.o0ooOOo = z;
        requestLayout();
    }

    public void setModelIndex(int i) {
        OooOOoo(i, false);
    }

    public void setModels(List<OooOOO0> list) {
        for (OooOOO0 oooOOO0 : list) {
            oooOOO0.OooOO0O.removeAllUpdateListeners();
            oooOOO0.OooOO0O.addUpdateListener(new OooO(oooOOO0));
        }
        this.o000oOoO.clear();
        this.o000oOoO.addAll(list);
        requestLayout();
    }

    public void setOnPageChangeListener(NG.OooOO0 oooOO0) {
        this.OoooOOo = oooOO0;
    }

    public void setOnTabBarSelectedIndexListener(OooOOO oooOOO) {
        this.OoooOoO = oooOOO;
        if (this.OoooOoo == null) {
            this.OoooOoo = new OooOO0();
        }
        this.OoooO0O.removeListener(this.OoooOoo);
        this.OoooO0O.addListener(this.OoooOoo);
    }

    public void setTitleMode(int i) {
        setTitleMode(i != 1 ? EnumC1963OooOOo.ALL : EnumC1963OooOOo.ACTIVE);
    }

    public void setTitleSize(float f) {
        this.OooooOo = f;
        if (f == -2.0f) {
            requestLayout();
        }
    }

    public void setTypeface(Typeface typeface) {
        this.o00000Oo = typeface;
        this.OoooO00.setTypeface(typeface);
        OooOOo();
        postInvalidate();
    }

    public void setViewPager(NG ng) {
        if (ng == null) {
            this.o0O0O00 = false;
            return;
        }
        if (ng.equals(this.OoooOOO)) {
            return;
        }
        NG ng2 = this.OoooOOO;
        if (ng2 != null) {
            ng2.setOnPageChangeListener(null);
        }
        if (ng.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not provide adapter instance.");
        }
        this.o0O0O00 = true;
        this.OoooOOO = ng;
        ng.Oooo0oo(this);
        this.OoooOOO.OooO0OO(this);
        OooOOOO();
        postInvalidate();
    }

    public C1956k9(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setBadgeGravity(OooOO0O oooOO0O) {
        this.ooOO = oooOO0O;
        requestLayout();
    }

    public void setBadgePosition(EnumC1961OooOO0o enumC1961OooOO0o) {
        this.o0OoOo0 = enumC1961OooOO0o;
        postInvalidate();
    }

    public void setTitleMode(EnumC1963OooOOo enumC1963OooOOo) {
        this.Ooooooo = enumC1963OooOOo;
        postInvalidate();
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

    public C1956k9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new RectF();
        this.OooOo00 = new RectF();
        this.OooOo0 = new RectF();
        this.OooOo0O = new Rect();
        this.OooOo0o = new RectF();
        this.OooOoO0 = new Canvas();
        this.OooOoOO = new Canvas();
        this.OooOoo = new Canvas();
        this.OooOooo = new Canvas();
        this.Oooo0OO = new OooO0O0(7);
        this.Oooo0o0 = new OooO0OO(7);
        this.Oooo0o = new C1957OooO0Oo(7);
        this.Oooo0oO = new Paint(7);
        this.Oooo0oo = new Paint(7);
        this.Oooo = new C1958OooO0o0(7);
        this.OoooO00 = new OooO0o(7);
        this.OoooO0 = new C1959OooO0oO(7);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.OoooO0O = valueAnimator;
        this.OoooO = new OooOOOO();
        this.o000oOoO = new ArrayList();
        this.OooooOo = -2.0f;
        this.OoooooO = -2.0f;
        this.o00O0O = -3;
        this.o00Oo0 = -3;
        this.o00Ooo = -1;
        this.o00o0O = -1;
        int i2 = 0;
        setWillNotDraw(false);
        C1864jG.o000oOoo(this, 1, null);
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1207Yj.OooOOO0.o00oo0O0);
        try {
            setIsTitled(typedArrayObtainStyledAttributes.getBoolean(C1207Yj.OooOOO0.o00ooo00, false));
            setIsBadged(typedArrayObtainStyledAttributes.getBoolean(C1207Yj.OooOOO0.o00ooO0, false));
            setIsScaled(typedArrayObtainStyledAttributes.getBoolean(C1207Yj.OooOOO0.o00ooOOo, true));
            setIsTinted(typedArrayObtainStyledAttributes.getBoolean(C1207Yj.OooOOO0.o00ooOo, true));
            setIsSwiped(typedArrayObtainStyledAttributes.getBoolean(C1207Yj.OooOOO0.o00ooOo0, true));
            setTitleSize(typedArrayObtainStyledAttributes.getDimension(C1207Yj.OooOOO0.o00ooOoo, -2.0f));
            setIsBadgeUseTypeface(typedArrayObtainStyledAttributes.getBoolean(C1207Yj.OooOOO0.o00ooO00, false));
            setTitleMode(typedArrayObtainStyledAttributes.getInt(C1207Yj.OooOOO0.o00ooOoO, 0));
            setBadgeSize(typedArrayObtainStyledAttributes.getDimension(C1207Yj.OooOOO0.o0O0o, -2.0f));
            setBadgePosition(typedArrayObtainStyledAttributes.getInt(C1207Yj.OooOOO0.o00oo0oO, 2));
            setBadgeGravity(typedArrayObtainStyledAttributes.getInt(C1207Yj.OooOOO0.o00oo0o, 0));
            setBadgeBgColor(typedArrayObtainStyledAttributes.getColor(C1207Yj.OooOOO0.o00oo0o0, -3));
            setBadgeTitleColor(typedArrayObtainStyledAttributes.getColor(C1207Yj.OooOOO0.o00oo, -3));
            setTypeface(typedArrayObtainStyledAttributes.getString(C1207Yj.OooOOO0.o00ooo0));
            setInactiveColor(typedArrayObtainStyledAttributes.getColor(C1207Yj.OooOOO0.o00ooOO0, o0000OO0));
            setActiveColor(typedArrayObtainStyledAttributes.getColor(C1207Yj.OooOOO0.o00oo0O, -1));
            setBgColor(typedArrayObtainStyledAttributes.getColor(C1207Yj.OooOOO0.o00ooO0O, o0000OOO));
            setAnimationDuration(typedArrayObtainStyledAttributes.getInteger(C1207Yj.OooOOO0.o00oo0Oo, 300));
            setCornersRadius(typedArrayObtainStyledAttributes.getDimension(C1207Yj.OooOOO0.o00ooO0o, 0.0f));
            setIconSizeFraction(typedArrayObtainStyledAttributes.getFloat(C1207Yj.OooOOO0.o00ooO, -4.0f));
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new C1960OooO0oo());
            if (isInEditMode()) {
                try {
                    try {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C1207Yj.OooOOO0.o00ooOO, 0);
                        String[] stringArray = resourceId == 0 ? null : typedArrayObtainStyledAttributes.getResources().getStringArray(resourceId);
                        stringArray = stringArray == null ? typedArrayObtainStyledAttributes.getResources().getStringArray(C1207Yj.OooO0O0.OooO00o) : stringArray;
                        int length = stringArray.length;
                        while (i2 < length) {
                            this.o000oOoO.add(new OooOOO0.OooO0O0(null, Color.parseColor(stringArray[i2])).OooO0oO());
                            i2++;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        String[] stringArray2 = typedArrayObtainStyledAttributes.getResources().getStringArray(C1207Yj.OooO0O0.OooO00o);
                        int length2 = stringArray2.length;
                        while (i2 < length2) {
                            this.o000oOoO.add(new OooOOO0.OooO0O0(null, Color.parseColor(stringArray2[i2])).OooO0oO());
                            i2++;
                        }
                    }
                    requestLayout();
                } catch (Throwable th) {
                    String[] stringArray3 = typedArrayObtainStyledAttributes.getResources().getStringArray(C1207Yj.OooO0O0.OooO00o);
                    int length3 = stringArray3.length;
                    while (i2 < length3) {
                        this.o000oOoO.add(new OooOOO0.OooO0O0(null, Color.parseColor(stringArray3[i2])).OooO0oO());
                        i2++;
                    }
                    requestLayout();
                    throw th;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // com.ninja.engine.NG.OooOO0
    public void OooO0OO(int i) {
    }
}
