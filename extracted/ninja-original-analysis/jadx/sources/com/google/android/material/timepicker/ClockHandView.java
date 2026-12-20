package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ninja.engine.A5;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5333v7;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.InterfaceC4054oo000OO;
import com.ninja.engine.InterfaceC5553yi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {
    public static final int Oooo0oO = 200;
    public final int OooOOoo;
    public float OooOo;
    public final ValueAnimator OooOo0;
    public final TimeInterpolator OooOo00;
    public boolean OooOo0O;
    public float OooOo0o;
    public final int OooOoO;
    public boolean OooOoO0;
    public boolean OooOoOO;
    public final int OooOoo;
    public final List<OooO0OO> OooOoo0;
    public final float OooOooO;
    public final Paint OooOooo;
    public boolean Oooo0;
    public final RectF Oooo000;

    @InterfaceC5553yi
    public final int Oooo00O;
    public float Oooo00o;
    public OooO0O0 Oooo0O0;
    public double Oooo0OO;
    public int Oooo0o;
    public int Oooo0o0;

    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface OooO0O0 {
        void OooO0OO(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f, boolean z);
    }

    public interface OooO0OO {
        void OooO0Oo(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f, boolean z);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }

    @InterfaceC3525oOO0oO00
    public final int OooO(int i) {
        return i == 2 ? Math.round(this.Oooo0o0 * 0.66f) : this.Oooo0o0;
    }

    public void OooO0O0(OooO0OO oooO0OO) {
        this.OooOoo0.add(oooO0OO);
    }

    public final void OooO0OO(float f, float f2) {
        this.Oooo0o = A5.OooO00o((float) (getWidth() / 2), (float) (getHeight() / 2), f, f2) > ((float) OooO(2)) + C5013qH.OooO(getContext(), 12) ? 1 : 2;
    }

    public final void OooO0Oo(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iOooO = OooO(this.Oooo0o);
        float f = width;
        float f2 = iOooO;
        float fCos = (((float) Math.cos(this.Oooo0OO)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.Oooo0OO))) + f3;
        this.OooOooo.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.OooOoo, this.OooOooo);
        double dSin = Math.sin(this.Oooo0OO);
        double dCos = Math.cos(this.Oooo0OO);
        double d = iOooO - this.OooOoo;
        this.OooOooo.setStrokeWidth(this.Oooo00O);
        canvas.drawLine(f, f3, width + ((int) (dCos * d)), height + ((int) (d * dSin)), this.OooOooo);
        canvas.drawCircle(f, f3, this.OooOooO, this.OooOooo);
    }

    public RectF OooO0o() {
        return this.Oooo000;
    }

    public int OooO0o0() {
        return this.Oooo0o;
    }

    public final int OooO0oO(float f, float f2) {
        int degrees = (int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)));
        int i = degrees + 90;
        return i < 0 ? degrees + 450 : i;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = 360.0d)
    public float OooO0oo() {
        return this.Oooo00o;
    }

    public int OooOO0() {
        return this.OooOoo;
    }

    public final Pair<Float, Float> OooOO0O(float f) {
        float fOooO0oo = OooO0oo();
        if (Math.abs(fOooO0oo - f) > 180.0f) {
            if (fOooO0oo > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (fOooO0oo < 180.0f && f > 180.0f) {
                fOooO0oo += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(fOooO0oo), Float.valueOf(f));
    }

    public final boolean OooOO0o(float f, float f2, boolean z, boolean z2, boolean z3) {
        float fOooO0oO = OooO0oO(f, f2);
        boolean z4 = false;
        boolean z5 = OooO0oo() != fOooO0oO;
        if (z2 && z5) {
            return true;
        }
        if (!z5 && !z) {
            return false;
        }
        if (z3 && this.OooOo0O) {
            z4 = true;
        }
        OooOOo(fOooO0oO, z4);
        return true;
    }

    public void OooOOO(boolean z) {
        this.OooOo0O = z;
    }

    public final /* synthetic */ void OooOOO0(ValueAnimator valueAnimator) {
        OooOOoo(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    public void OooOOOO(@InterfaceC3525oOO0oO00 int i) {
        this.Oooo0o0 = i;
        invalidate();
    }

    public void OooOOOo(int i) {
        this.Oooo0o = i;
        invalidate();
    }

    public void OooOOo(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f, boolean z) {
        ValueAnimator valueAnimator = this.OooOo0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            OooOOoo(f, false);
            return;
        }
        Pair<Float, Float> pairOooOO0O = OooOO0O(f);
        this.OooOo0.setFloatValues(((Float) pairOooOO0O.first).floatValue(), ((Float) pairOooOO0O.second).floatValue());
        this.OooOo0.setDuration(this.OooOOoo);
        this.OooOo0.setInterpolator(this.OooOo00);
        this.OooOo0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.OooO00o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.OooO00o.OooOOO0(valueAnimator2);
            }
        });
        this.OooOo0.addListener(new OooO00o());
        this.OooOo0.start();
    }

    public void OooOOo0(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f) {
        OooOOo(f, false);
    }

    public final void OooOOoo(@InterfaceC4054oo000OO(from = 0.0d, to = 360.0d) float f, boolean z) {
        float f2 = f % 360.0f;
        this.Oooo00o = f2;
        this.Oooo0OO = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fOooO = OooO(this.Oooo0o);
        float fCos = width + (((float) Math.cos(this.Oooo0OO)) * fOooO);
        float fSin = height + (fOooO * ((float) Math.sin(this.Oooo0OO)));
        RectF rectF = this.Oooo000;
        int i = this.OooOoo;
        rectF.set(fCos - i, fSin - i, fCos + i, fSin + i);
        Iterator<OooO0OO> it = this.OooOoo0.iterator();
        while (it.hasNext()) {
            it.next().OooO0Oo(f2, z);
        }
        invalidate();
    }

    public void OooOo0(OooO0O0 oooO0O0) {
        this.Oooo0O0 = oooO0O0;
    }

    public void OooOo00(boolean z) {
        if (this.OooOoOO && !z) {
            this.Oooo0o = 1;
        }
        this.OooOoOO = z;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        OooO0Oo(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.OooOo0.isRunning()) {
            return;
        }
        OooOOo0(OooO0oo());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        OooO0O0 oooO0O0;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.OooOo0o);
                int i2 = (int) (y - this.OooOo);
                this.OooOoO0 = (i * i) + (i2 * i2) > this.OooOoO;
                boolean z4 = this.Oooo0;
                z = actionMasked == 1;
                if (this.OooOoOO) {
                    OooO0OO(x, y);
                }
                z2 = z4;
            } else {
                z = false;
                z2 = false;
            }
            z3 = false;
        } else {
            this.OooOo0o = x;
            this.OooOo = y;
            this.OooOoO0 = true;
            this.Oooo0 = false;
            z = false;
            z2 = false;
            z3 = true;
        }
        boolean zOooOO0o = OooOO0o(x, y, z2, z3, z) | this.Oooo0;
        this.Oooo0 = zOooOO0o;
        if (zOooOO0o && z && (oooO0O0 = this.Oooo0O0) != null) {
            oooO0O0.OooO0OO(OooO0oO(x, y), this.OooOoO0);
        }
        return true;
    }

    public ClockHandView(Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0OoO0);
    }

    public ClockHandView(Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0 = new ValueAnimator();
        this.OooOoo0 = new ArrayList();
        Paint paint = new Paint();
        this.OooOooo = paint;
        this.Oooo000 = new RectF();
        this.Oooo0o = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.o0O0o0, i, C1293ak.OooOOO.oO0oOoo0);
        this.OooOOoo = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oOooo0, 200);
        this.OooOo00 = C5333v7.OooO0oO(context, C1293ak.OooO0OO.o0oo0O0O, C2399o00O0oOo.OooO0O0);
        this.Oooo0o0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.o0O0o0OO, 0);
        this.OooOoo = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.o0O0o0Oo, 0);
        Resources resources = getResources();
        this.Oooo00O = resources.getDimensionPixelSize(C1293ak.OooO0o.o0OOoO);
        this.OooOooO = resources.getDimensionPixelSize(C1293ak.OooO0o.o0OOoO0O);
        int color = typedArrayObtainStyledAttributes.getColor(C1293ak.OooOOOO.o0O0o0O, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        OooOOo0(0.0f);
        this.OooOoO = ViewConfiguration.get(context).getScaledTouchSlop();
        C1864jG.o000o0O(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
