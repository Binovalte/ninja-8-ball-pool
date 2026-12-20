package com.ninja.engine.view.widgets;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.ninja.engine.C1201Yi;
import com.ninja.engine.C2515o00oO000;
import com.ninja.engine.RunnableC0608Gt;

/* JADX INFO: loaded from: classes2.dex */
public class SlashRevealTextView extends C2515o00oO000 {
    private static final long AUTO_START_DELAY = 820;
    private static final float[] BLADE_ANGLES = {25.0f, -45.0f, 15.0f, -60.0f, 40.0f, -30.0f};
    private static final long CHAR_MS = 620;
    private static final int GLINT_COLOR = -7709441;
    private static final float SLIDE_DP = 9.0f;
    private static final long STAGGER_MS = 300;
    private ValueAnimator animator;
    private long autoStartDelayMs;
    private final float density;
    private float elapsedMs;
    private final Paint glint;
    private final TextPaint glyphPaint;
    private final Interpolator reveal;
    private long staggerMs;
    private boolean started;
    private long totalMs;
    private float uniformAngleDeg;
    private boolean useUniformAngle;

    public SlashRevealTextView(Context context) {
        this(context, null);
    }

    private float charProgress(int i) {
        float f = this.elapsedMs - (((long) i) * this.staggerMs);
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 620.0f) {
            return 1.0f;
        }
        return f / 620.0f;
    }

    private float dp(float f) {
        return f * this.density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startCut$0(ValueAnimator valueAnimator) {
        this.elapsedMs = valueAnimator.getAnimatedFraction() * this.totalMs;
        invalidate();
    }

    @Override // com.ninja.engine.C2515o00oO000, android.view.View
    public void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        CharSequence text;
        int length;
        float f;
        float f2;
        String str;
        float f3;
        float f4;
        if (this.started && (length = (text = getText()).length()) != 0) {
            String string = text.toString();
            this.glyphPaint.set(getPaint());
            float f5 = 0.0f;
            this.glyphPaint.setLetterSpacing(0.0f);
            int currentTextColor = getCurrentTextColor();
            float letterSpacing = getPaint().getLetterSpacing() * getPaint().getTextSize();
            float f6 = (length - 1) * letterSpacing;
            float[] fArr = new float[length];
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                float fMeasureText = this.glyphPaint.measureText(string, i, i2);
                fArr[i] = fMeasureText;
                f6 += fMeasureText;
                i = i2;
            }
            float f7 = 2.0f;
            float paddingLeft = getPaddingLeft() + ((((getWidth() - getPaddingLeft()) - getPaddingRight()) - f6) / 2.0f);
            float height = getHeight() / 2.0f;
            Paint.FontMetrics fontMetrics = this.glyphPaint.getFontMetrics();
            float f8 = fontMetrics.ascent;
            float f9 = fontMetrics.descent;
            float f10 = height - ((f8 + f9) / 2.0f);
            float f11 = ((f9 - f8) / 2.0f) * 1.1f;
            float fDp = dp(SLIDE_DP);
            float f12 = paddingLeft;
            int i3 = 0;
            while (i3 < length) {
                float f13 = fArr[i3];
                float fCharProgress = charProgress(i3);
                if (fCharProgress <= f5) {
                    f12 += f13 + letterSpacing;
                    str = string;
                    f2 = letterSpacing;
                    f3 = f11;
                    f4 = height;
                } else {
                    if (this.useUniformAngle) {
                        f = this.uniformAngleDeg;
                    } else {
                        float[] fArr2 = BLADE_ANGLES;
                        f = fArr2[i3 % fArr2.length];
                    }
                    float f14 = f;
                    float interpolation = this.reveal.getInterpolation(fCharProgress);
                    float fMin = Math.min(1.0f, 1.6f * fCharProgress);
                    float f15 = f13 / f7;
                    float f16 = f12 + f15;
                    f2 = letterSpacing;
                    double d = f14;
                    str = string;
                    float fAbs = f15 + (((float) Math.abs(Math.sin(Math.toRadians(d)))) * f11) + dp(f7);
                    float f17 = (fAbs * f7 * interpolation) + (-fAbs);
                    float height2 = f13 + getHeight();
                    int iSave = canvas.save();
                    canvas.translate(f16, height);
                    canvas.rotate(f14);
                    float f18 = -height2;
                    canvas.clipRect(f18, f18, f17, height2);
                    canvas.rotate(-f14);
                    canvas.translate(-f16, -height);
                    this.glyphPaint.setColor(currentTextColor);
                    this.glyphPaint.setAlpha((int) (fMin * 255.0f));
                    float f19 = -((1.0f - interpolation) * fDp);
                    double radians = (float) Math.toRadians(d);
                    float fCos = ((float) Math.cos(radians)) * f19;
                    float fSin = f19 * ((float) Math.sin(radians));
                    f3 = f11;
                    f4 = height;
                    canvas.drawText(str, i3, i3 + 1, f12 + fCos, f10 + fSin, (Paint) this.glyphPaint);
                    canvas.restoreToCount(iSave);
                    if (fCharProgress > 0.02f && fCharProgress < 0.98f) {
                        float fSin2 = (float) Math.sin(((double) fCharProgress) * 3.141592653589793d);
                        int iSave2 = canvas.save();
                        canvas.translate(f16, f4);
                        canvas.rotate(f14);
                        this.glint.setColor(GLINT_COLOR);
                        this.glint.setStrokeWidth(dp(6.0f));
                        this.glint.setAlpha((int) (90.0f * fSin2));
                        float f20 = -f3;
                        canvas.drawLine(f17, f20, f17, f3, this.glint);
                        this.glint.setColor(-1);
                        this.glint.setStrokeWidth(dp(2.0f));
                        this.glint.setAlpha((int) (fSin2 * 230.0f));
                        canvas.drawLine(f17, f20, f17, f3, this.glint);
                        canvas.restoreToCount(iSave2);
                    }
                    f12 += f13 + f2;
                }
                i3++;
                f11 = f3;
                height = f4;
                letterSpacing = f2;
                fArr = fArr;
                currentTextColor = currentTextColor;
                length = length;
                string = str;
                f5 = 0.0f;
                f7 = 2.0f;
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.started) {
            return;
        }
        postDelayed(new RunnableC0608Gt(this), this.autoStartDelayMs);
    }

    public void startCut() {
        int length;
        if (this.started || (length = length()) == 0) {
            return;
        }
        this.started = true;
        this.totalMs = (((long) (length - 1)) * this.staggerMs) + CHAR_MS;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.animator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.totalMs);
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.Ft
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.lambda$startCut$0(valueAnimator);
            }
        });
        this.animator.start();
    }

    public SlashRevealTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void startCut(long j) {
        postDelayed(new RunnableC0608Gt(this), j);
    }

    public SlashRevealTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.glyphPaint = new TextPaint(1);
        Paint paint = new Paint(1);
        this.glint = paint;
        this.reveal = new DecelerateInterpolator(1.6f);
        this.autoStartDelayMs = AUTO_START_DELAY;
        this.staggerMs = 300L;
        this.density = context.getResources().getDisplayMetrics().density;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1201Yi.C1206OooOO0o.OooO0OO, i, 0);
            this.autoStartDelayMs = typedArrayObtainStyledAttributes.getInt(C1201Yi.C1206OooOO0o.OooO0o0, 820);
            this.staggerMs = typedArrayObtainStyledAttributes.getInt(C1201Yi.C1206OooOO0o.OooO0Oo, 300);
            if (typedArrayObtainStyledAttributes.hasValue(C1201Yi.C1206OooOO0o.OooO0o)) {
                this.useUniformAngle = true;
                this.uniformAngleDeg = typedArrayObtainStyledAttributes.getFloat(C1201Yi.C1206OooOO0o.OooO0o, 0.0f);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
