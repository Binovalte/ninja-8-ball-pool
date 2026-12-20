package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import com.ninja.engine.C1864jG;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.PH;

/* JADX INFO: loaded from: classes.dex */
@PH
public class OooOO0O extends RecyclerView.OooOOOO implements RecyclerView.OooOo00 {
    public static final int OooOooO = 0;
    public static final int OooOooo = 1;
    public static final int Oooo = 1200;
    public static final int Oooo0 = 2;
    public static final int Oooo000 = 2;
    public static final int Oooo00O = 0;
    public static final int Oooo00o = 1;
    public static final int Oooo0O0 = 0;
    public static final int Oooo0OO = 1;
    public static final int Oooo0o = 3;
    public static final int Oooo0o0 = 2;
    public static final int Oooo0oO = 500;
    public static final int Oooo0oo = 1500;
    public static final int OoooO0 = 255;
    public static final int OoooO00 = 500;
    public final int OooO;
    public final int OooO00o;
    public final int OooO0O0;
    public final StateListDrawable OooO0OO;
    public final Drawable OooO0Oo;
    public final int OooO0o;
    public final int OooO0o0;
    public final StateListDrawable OooO0oO;
    public final Drawable OooO0oo;
    public final int OooOO0;

    @PH
    public int OooOO0O;

    @PH
    public int OooOO0o;

    @PH
    public int OooOOO;

    @PH
    public float OooOOO0;

    @PH
    public int OooOOOO;

    @PH
    public float OooOOOo;
    public RecyclerView OooOOoo;
    public final ValueAnimator OooOoO;
    public int OooOoOO;
    public final RecyclerView.AbstractC0322OooOo0 OooOoo;
    public final Runnable OooOoo0;
    public static final int[] OoooO0O = {R.attr.state_pressed};
    public static final int[] OoooO = new int[0];
    public int OooOOo0 = 0;
    public int OooOOo = 0;
    public boolean OooOo00 = false;
    public boolean OooOo0 = false;
    public int OooOo0O = 0;
    public int OooOo0o = 0;
    public final int[] OooOo = new int[2];
    public final int[] OooOoO0 = new int[2];

    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOO0O.this.OooOo0o(500);
        }
    }

    public class OooO0O0 extends RecyclerView.AbstractC0322OooOo0 {
        public OooO0O0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0322OooOo0
        public void OooO0O0(RecyclerView recyclerView, int i, int i2) {
            OooOO0O.this.Oooo0O0(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    public class OooO0OO extends AnimatorListenerAdapter {
        public boolean OooO00o = false;

        public OooO0OO() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO00o = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.OooO00o) {
                this.OooO00o = false;
                return;
            }
            if (((Float) OooOO0O.this.OooOoO.getAnimatedValue()).floatValue() == 0.0f) {
                OooOO0O oooOO0O = OooOO0O.this;
                oooOO0O.OooOoOO = 0;
                oooOO0O.Oooo00O(0);
            } else {
                OooOO0O oooOO0O2 = OooOO0O.this;
                oooOO0O2.OooOoOO = 2;
                oooOO0O2.OooOooO();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOO0O$OooO0Oo, reason: case insensitive filesystem */
    public class C0290OooO0Oo implements ValueAnimator.AnimatorUpdateListener {
        public C0290OooO0Oo() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            OooOO0O.this.OooO0OO.setAlpha(iFloatValue);
            OooOO0O.this.OooO0Oo.setAlpha(iFloatValue);
            OooOO0O.this.OooOooO();
        }
    }

    public OooOO0O(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.OooOoO = valueAnimatorOfFloat;
        this.OooOoOO = 0;
        this.OooOoo0 = new OooO00o();
        this.OooOoo = new OooO0O0();
        this.OooO0OO = stateListDrawable;
        this.OooO0Oo = drawable;
        this.OooO0oO = stateListDrawable2;
        this.OooO0oo = drawable2;
        this.OooO0o0 = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.OooO0o = Math.max(i, drawable.getIntrinsicWidth());
        this.OooO = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.OooOO0 = Math.max(i, drawable2.getIntrinsicWidth());
        this.OooO00o = i2;
        this.OooO0O0 = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new OooO0OO());
        valueAnimatorOfFloat.addUpdateListener(new C0290OooO0Oo());
        OooOO0o(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
    public void OooO00o(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da MotionEvent motionEvent) {
        if (this.OooOo0O == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zOooOoo0 = OooOoo0(motionEvent.getX(), motionEvent.getY());
            boolean zOooOoOO = OooOoOO(motionEvent.getX(), motionEvent.getY());
            if (zOooOoo0 || zOooOoOO) {
                if (zOooOoOO) {
                    this.OooOo0o = 1;
                    this.OooOOOo = (int) motionEvent.getX();
                } else if (zOooOoo0) {
                    this.OooOo0o = 2;
                    this.OooOOO0 = (int) motionEvent.getY();
                }
                Oooo00O(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.OooOo0O == 2) {
            this.OooOOO0 = 0.0f;
            this.OooOOOo = 0.0f;
            Oooo00O(1);
            this.OooOo0o = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.OooOo0O == 2) {
            Oooo0();
            if (this.OooOo0o == 1) {
                OooOo(motionEvent.getX());
            }
            if (this.OooOo0o == 2) {
                Oooo0OO(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
    public boolean OooO0OO(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da MotionEvent motionEvent) {
        int i = this.OooOo0O;
        if (i == 1) {
            boolean zOooOoo0 = OooOoo0(motionEvent.getX(), motionEvent.getY());
            boolean zOooOoOO = OooOoOO(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zOooOoo0 && !zOooOoOO) {
                return false;
            }
            if (zOooOoOO) {
                this.OooOo0o = 1;
                this.OooOOOo = (int) motionEvent.getX();
            } else if (zOooOoo0) {
                this.OooOo0o = 2;
                this.OooOOO0 = (int) motionEvent.getY();
            }
            Oooo00O(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
    public void OooO0o0(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
    public void OooOO0O(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (this.OooOOo0 != this.OooOOoo.getWidth() || this.OooOOo != this.OooOOoo.getHeight()) {
            this.OooOOo0 = this.OooOOoo.getWidth();
            this.OooOOo = this.OooOOoo.getHeight();
            Oooo00O(0);
        } else if (this.OooOoOO != 0) {
            if (this.OooOo00) {
                OooOOOo(canvas);
            }
            if (this.OooOo0) {
                OooOOOO(canvas);
            }
        }
    }

    public void OooOO0o(@InterfaceC0711Ka RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.OooOOoo;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            OooOOO();
        }
        this.OooOOoo = recyclerView;
        if (recyclerView != null) {
            Oooo00o();
        }
    }

    public final void OooOOO() {
        this.OooOOoo.o000O0o0(this);
        this.OooOOoo.o000O(this);
        this.OooOOoo.o000OO00(this.OooOoo);
        OooOOO0();
    }

    public final void OooOOO0() {
        this.OooOOoo.removeCallbacks(this.OooOoo0);
    }

    public final void OooOOOO(Canvas canvas) {
        int i = this.OooOOo;
        int i2 = this.OooO;
        int i3 = i - i2;
        int i4 = this.OooOOOO;
        int i5 = this.OooOOO;
        int i6 = i4 - (i5 / 2);
        this.OooO0oO.setBounds(0, 0, i5, i2);
        this.OooO0oo.setBounds(0, 0, this.OooOOo0, this.OooOO0);
        canvas.translate(0.0f, i3);
        this.OooO0oo.draw(canvas);
        canvas.translate(i6, 0.0f);
        this.OooO0oO.draw(canvas);
        canvas.translate(-i6, -i3);
    }

    public final void OooOOOo(Canvas canvas) {
        int i = this.OooOOo0;
        int i2 = this.OooO0o0;
        int i3 = i - i2;
        int i4 = this.OooOO0o;
        int i5 = this.OooOO0O;
        int i6 = i4 - (i5 / 2);
        this.OooO0OO.setBounds(0, 0, i2, i5);
        this.OooO0Oo.setBounds(0, 0, this.OooO0o, this.OooOOo);
        if (OooOoO()) {
            this.OooO0Oo.draw(canvas);
            canvas.translate(this.OooO0o0, i6);
            canvas.scale(-1.0f, 1.0f);
            this.OooO0OO.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            i3 = this.OooO0o0;
        } else {
            canvas.translate(i3, 0.0f);
            this.OooO0Oo.draw(canvas);
            canvas.translate(0.0f, i6);
            this.OooO0OO.draw(canvas);
        }
        canvas.translate(-i3, -i6);
    }

    @PH
    public Drawable OooOOo() {
        return this.OooO0oO;
    }

    public final int[] OooOOo0() {
        int[] iArr = this.OooOoO0;
        int i = this.OooO0O0;
        iArr[0] = i;
        iArr[1] = this.OooOOo0 - i;
        return iArr;
    }

    @PH
    public Drawable OooOOoo() {
        return this.OooO0oo;
    }

    public final void OooOo(float f) {
        int[] iArrOooOOo0 = OooOOo0();
        float fMax = Math.max(iArrOooOOo0[0], Math.min(iArrOooOOo0[1], f));
        if (Math.abs(this.OooOOOO - fMax) < 2.0f) {
            return;
        }
        int iOooo000 = Oooo000(this.OooOOOo, fMax, iArrOooOOo0, this.OooOOoo.computeHorizontalScrollRange(), this.OooOOoo.computeHorizontalScrollOffset(), this.OooOOo0);
        if (iOooo000 != 0) {
            this.OooOOoo.scrollBy(iOooo000, 0);
        }
        this.OooOOOo = fMax;
    }

    @PH
    public Drawable OooOo0() {
        return this.OooO0OO;
    }

    public final int[] OooOo00() {
        int[] iArr = this.OooOo;
        int i = this.OooO0O0;
        iArr[0] = i;
        iArr[1] = this.OooOOo - i;
        return iArr;
    }

    @PH
    public Drawable OooOo0O() {
        return this.OooO0Oo;
    }

    @PH
    public void OooOo0o(int i) {
        int i2 = this.OooOoOO;
        if (i2 == 1) {
            this.OooOoO.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.OooOoOO = 3;
        ValueAnimator valueAnimator = this.OooOoO;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.OooOoO.setDuration(i);
        this.OooOoO.start();
    }

    public final boolean OooOoO() {
        return C1864jG.Ooooo0o(this.OooOOoo) == 1;
    }

    public boolean OooOoO0() {
        return this.OooOo0O == 2;
    }

    @PH
    public boolean OooOoOO(float f, float f2) {
        if (f2 >= this.OooOOo - this.OooO) {
            int i = this.OooOOOO;
            int i2 = this.OooOOO;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    @PH
    public boolean OooOoo() {
        return this.OooOo0O == 1;
    }

    @PH
    public boolean OooOoo0(float f, float f2) {
        if (!OooOoO() ? f >= this.OooOOo0 - this.OooO0o0 : f <= this.OooO0o0) {
            int i = this.OooOO0o;
            int i2 = this.OooOO0O;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    public void OooOooO() {
        this.OooOOoo.invalidate();
    }

    public final void OooOooo(int i) {
        OooOOO0();
        this.OooOOoo.postDelayed(this.OooOoo0, i);
    }

    public void Oooo0() {
        int i = this.OooOoOO;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.OooOoO.cancel();
            }
        }
        this.OooOoOO = 1;
        ValueAnimator valueAnimator = this.OooOoO;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.OooOoO.setDuration(500L);
        this.OooOoO.setStartDelay(0L);
        this.OooOoO.start();
    }

    public final int Oooo000(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    public void Oooo00O(int i) {
        int i2;
        if (i == 2 && this.OooOo0O != 2) {
            this.OooO0OO.setState(OoooO0O);
            OooOOO0();
        }
        if (i == 0) {
            OooOooO();
        } else {
            Oooo0();
        }
        if (this.OooOo0O != 2 || i == 2) {
            if (i == 1) {
                i2 = 1500;
            }
            this.OooOo0O = i;
        }
        this.OooO0OO.setState(OoooO);
        i2 = Oooo;
        OooOooo(i2);
        this.OooOo0O = i;
    }

    public final void Oooo00o() {
        this.OooOOoo.OooOOOo(this);
        this.OooOOoo.OooOOoo(this);
        this.OooOOoo.OooOo00(this.OooOoo);
    }

    public void Oooo0O0(int i, int i2) {
        int iComputeVerticalScrollRange = this.OooOOoo.computeVerticalScrollRange();
        int i3 = this.OooOOo;
        this.OooOo00 = iComputeVerticalScrollRange - i3 > 0 && i3 >= this.OooO00o;
        int iComputeHorizontalScrollRange = this.OooOOoo.computeHorizontalScrollRange();
        int i4 = this.OooOOo0;
        boolean z = iComputeHorizontalScrollRange - i4 > 0 && i4 >= this.OooO00o;
        this.OooOo0 = z;
        boolean z2 = this.OooOo00;
        if (!z2 && !z) {
            if (this.OooOo0O != 0) {
                Oooo00O(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i3;
            this.OooOO0o = (int) ((f * (i2 + (f / 2.0f))) / iComputeVerticalScrollRange);
            this.OooOO0O = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (this.OooOo0) {
            float f2 = i4;
            this.OooOOOO = (int) ((f2 * (i + (f2 / 2.0f))) / iComputeHorizontalScrollRange);
            this.OooOOO = Math.min(i4, (i4 * i4) / iComputeHorizontalScrollRange);
        }
        int i5 = this.OooOo0O;
        if (i5 == 0 || i5 == 1) {
            Oooo00O(1);
        }
    }

    public final void Oooo0OO(float f) {
        int[] iArrOooOo00 = OooOo00();
        float fMax = Math.max(iArrOooOo00[0], Math.min(iArrOooOo00[1], f));
        if (Math.abs(this.OooOO0o - fMax) < 2.0f) {
            return;
        }
        int iOooo000 = Oooo000(this.OooOOO0, fMax, iArrOooOo00, this.OooOOoo.computeVerticalScrollRange(), this.OooOOoo.computeVerticalScrollOffset(), this.OooOOo);
        if (iOooo000 != 0) {
            this.OooOOoo.scrollBy(0, iOooo000);
        }
        this.OooOOO0 = fMax;
    }
}
