package com.ninja.engine.view.widgets;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.ninja.engine.C1201Yi;

/* JADX INFO: loaded from: classes2.dex */
public class EnergyRingsView extends View {
    private float angle;
    private ValueAnimator animator;
    private float cx;
    private float cy;
    private final float density;
    private final Paint inner;
    private final Matrix mInner;
    private final Matrix mOuter;
    private final Paint outer;
    private long periodMs;
    private float rInner;
    private float rOuter;
    private SweepGradient shInner;
    private SweepGradient shOuter;

    public EnergyRingsView(Context context) {
        super(context);
        this.outer = new Paint(1);
        this.inner = new Paint(1);
        this.mOuter = new Matrix();
        this.mInner = new Matrix();
        this.periodMs = 16000L;
        this.density = d(context);
        init(context, null);
    }

    private static float d(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    private float dp(float f) {
        return f * this.density;
    }

    private void init(Context context, AttributeSet attributeSet) {
        Paint paint = this.outer;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.outer;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.outer.setStrokeWidth(dp(2.5f));
        this.inner.setStyle(style);
        this.inner.setStrokeCap(cap);
        this.inner.setStrokeWidth(dp(2.5f));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1201Yi.C1206OooOO0o.OooO00o, 0, 0);
            this.periodMs = typedArrayObtainStyledAttributes.getInt(C1201Yi.C1206OooOO0o.OooO0O0, (int) this.periodMs);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(ValueAnimator valueAnimator) {
        this.angle = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    private void start() {
        if (this.animator == null && getVisibility() == 0) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            this.animator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.periodMs);
            this.animator.setRepeatCount(-1);
            this.animator.setInterpolator(new LinearInterpolator());
            this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.oOo00O
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.OooO00o.lambda$start$0(valueAnimator);
                }
            });
            this.animator.start();
        }
    }

    private void stop() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.animator = null;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        start();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        stop();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.shOuter == null) {
            return;
        }
        this.mOuter.setRotate(this.angle, this.cx, this.cy);
        this.shOuter.setLocalMatrix(this.mOuter);
        this.outer.setShader(this.shOuter);
        canvas.drawCircle(this.cx, this.cy, this.rOuter, this.outer);
        this.mInner.setRotate((-this.angle) * 1.35f, this.cx, this.cy);
        this.shInner.setLocalMatrix(this.mInner);
        this.inner.setShader(this.shInner);
        canvas.drawCircle(this.cx, this.cy, this.rInner, this.inner);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i / 2.0f;
        this.cx = f;
        float f2 = i2 / 2.0f;
        this.cy = f2;
        float fMin = Math.min(f, f2) - dp(3.0f);
        this.rOuter = fMin;
        this.rInner = fMin - dp(11.0f);
        SweepGradient sweepGradient = new SweepGradient(this.cx, this.cy, new int[]{3400191, -869015041, 3400191, 1720343807, 3400191}, new float[]{0.0f, 0.16f, 0.4f, 0.72f, 1.0f});
        this.shOuter = sweepGradient;
        this.outer.setShader(sweepGradient);
        SweepGradient sweepGradient2 = new SweepGradient(this.cx, this.cy, new int[]{9067775, -1282777857, -2144083457, 9067775}, new float[]{0.0f, 0.34f, 0.6f, 1.0f});
        this.shInner = sweepGradient2;
        this.inner.setShader(sweepGradient2);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            start();
        } else {
            stop();
        }
    }

    public EnergyRingsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.outer = new Paint(1);
        this.inner = new Paint(1);
        this.mOuter = new Matrix();
        this.mInner = new Matrix();
        this.periodMs = 16000L;
        this.density = d(context);
        init(context, attributeSet);
    }

    public EnergyRingsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.outer = new Paint(1);
        this.inner = new Paint(1);
        this.mOuter = new Matrix();
        this.mInner = new Matrix();
        this.periodMs = 16000L;
        this.density = d(context);
        init(context, attributeSet);
    }
}
