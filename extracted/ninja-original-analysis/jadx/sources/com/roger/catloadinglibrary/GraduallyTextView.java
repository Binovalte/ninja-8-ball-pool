package com.roger.catloadinglibrary;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.ninja.engine.C4165oo00oO;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1967kC;
import com.ninja.engine.InterfaceC1993ka;
import com.roger.catloadinglibrary.GraduallyTextView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010*R\u0016\u00107\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u00109\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010.R\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010*R\u0016\u0010<\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010.¨\u0006="}, d2 = {"Lcom/roger/catloadinglibrary/GraduallyTextView;", "Lcom/ninja/engine/oo00oO;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/ninja/engine/hE;", "OooO0o", "()V", "OooO0oo", "OooO", InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0O0, "setDuration", "(I)V", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "OooOoO0", "Landroid/graphics/Paint;", "paint", "Landroid/animation/ValueAnimator;", "OooOoO", "Landroid/animation/ValueAnimator;", "valueAnimator", "", "OooOoOO", "Ljava/lang/CharSequence;", "charSequence", "OooOoo0", "I", "startY", "", "OooOoo", "F", "progress", "", "OooOooO", "Z", "isLoading", "OooOooo", "textLength", "Oooo000", "isStop", "Oooo00O", "localScaleX", "Oooo00o", "Oooo0", "singleDuration", "catloading_release"}, k = 1, mv = {2, 0, 0})
public final class GraduallyTextView extends C4165oo00oO {

    /* JADX INFO: renamed from: OooOoO, reason: from kotlin metadata */
    public ValueAnimator valueAnimator;

    /* JADX INFO: renamed from: OooOoO0, reason: from kotlin metadata */
    public Paint paint;

    /* JADX INFO: renamed from: OooOoOO, reason: from kotlin metadata */
    public CharSequence charSequence;

    /* JADX INFO: renamed from: OooOoo, reason: from kotlin metadata */
    public float progress;

    /* JADX INFO: renamed from: OooOoo0, reason: from kotlin metadata */
    public int startY;

    /* JADX INFO: renamed from: OooOooO, reason: from kotlin metadata */
    public boolean isLoading;

    /* JADX INFO: renamed from: OooOooo, reason: from kotlin metadata */
    public int textLength;

    /* JADX INFO: renamed from: Oooo0, reason: from kotlin metadata */
    public float singleDuration;

    /* JADX INFO: renamed from: Oooo000, reason: from kotlin metadata */
    public boolean isStop;

    /* JADX INFO: renamed from: Oooo00O, reason: from kotlin metadata */
    public float localScaleX;

    /* JADX INFO: renamed from: Oooo00o, reason: from kotlin metadata */
    public int duration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraduallyTextView(@InterfaceC1993ka Context context) {
        super(context);
        C4897ooooo0.OooOOOo(context, "context");
        this.isStop = true;
        this.duration = RecyclerView.o000Ooo;
        OooO0o();
    }

    private final void OooO0o() {
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setStyle(Paint.Style.FILL);
        ValueAnimator valueAnimator = null;
        setBackground(null);
        setCursorVisible(false);
        setFocusable(false);
        setEnabled(false);
        setFocusableInTouchMode(false);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(this.duration);
        this.valueAnimator = duration;
        if (duration == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
            duration = null;
        }
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        ValueAnimator valueAnimator2 = this.valueAnimator;
        if (valueAnimator2 == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
            valueAnimator2 = null;
        }
        valueAnimator2.setRepeatCount(-1);
        ValueAnimator valueAnimator3 = this.valueAnimator;
        if (valueAnimator3 == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
            valueAnimator3 = null;
        }
        valueAnimator3.setRepeatMode(1);
        ValueAnimator valueAnimator4 = this.valueAnimator;
        if (valueAnimator4 == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
        } else {
            valueAnimator = valueAnimator4;
        }
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.oo0oo0o0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                GraduallyTextView.OooO0oO(this.OooO00o, valueAnimator5);
            }
        });
    }

    public static final void OooO0oO(GraduallyTextView graduallyTextView, ValueAnimator valueAnimator) {
        C4897ooooo0.OooOOOo(valueAnimator, ExecutorServiceC4317oo0o0OOO.OooOoO0);
        Object animatedValue = valueAnimator.getAnimatedValue();
        C4897ooooo0.OooOOO(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        graduallyTextView.progress = ((Float) animatedValue).floatValue();
        graduallyTextView.invalidate();
    }

    public final void OooO() {
        this.isLoading = false;
        ValueAnimator valueAnimator = this.valueAnimator;
        CharSequence charSequence = null;
        if (valueAnimator == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
            valueAnimator = null;
        }
        valueAnimator.end();
        ValueAnimator valueAnimator2 = this.valueAnimator;
        if (valueAnimator2 == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
            valueAnimator2 = null;
        }
        valueAnimator2.cancel();
        this.isStop = true;
        CharSequence charSequence2 = this.charSequence;
        if (charSequence2 == null) {
            C4897ooooo0.OoooO0O("charSequence");
        } else {
            charSequence = charSequence2;
        }
        setText(charSequence);
    }

    public final void OooO0oo() {
        if (this.isStop) {
            Editable text = getText();
            C4897ooooo0.OooOOO0(text);
            this.textLength = text.length();
            if (String.valueOf(getText()).length() == 0) {
                return;
            }
            this.isLoading = true;
            this.isStop = false;
            Editable text2 = getText();
            C4897ooooo0.OooOOO0(text2);
            this.charSequence = text2;
            this.localScaleX = getTextScaleX() * 10;
            this.startY = getLineHeight();
            Paint paint = this.paint;
            ValueAnimator valueAnimator = null;
            if (paint == null) {
                C4897ooooo0.OoooO0O("paint");
                paint = null;
            }
            paint.setColor(getCurrentTextColor());
            Paint paint2 = this.paint;
            if (paint2 == null) {
                C4897ooooo0.OoooO0O("paint");
                paint2 = null;
            }
            paint2.setTextSize(getTextSize());
            setMinWidth(getWidth());
            setText("");
            setHint("");
            ValueAnimator valueAnimator2 = this.valueAnimator;
            if (valueAnimator2 == null) {
                C4897ooooo0.OoooO0O("valueAnimator");
            } else {
                valueAnimator = valueAnimator2;
            }
            valueAnimator.start();
            this.singleDuration = 100.0f / this.textLength;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(@InterfaceC1993ka Canvas canvas) {
        Paint paint;
        Paint paint2;
        C4897ooooo0.OooOOOo(canvas, "canvas");
        super.onDraw(canvas);
        if (this.isStop) {
            return;
        }
        Paint paint3 = this.paint;
        if (paint3 == null) {
            C4897ooooo0.OoooO0O("paint");
            paint3 = null;
        }
        paint3.setAlpha(255);
        if (this.progress / this.singleDuration >= 1.0f) {
            CharSequence charSequence = this.charSequence;
            if (charSequence == null) {
                C4897ooooo0.OoooO0O("charSequence");
                charSequence = null;
            }
            String string = charSequence.toString();
            int i = (int) (this.progress / this.singleDuration);
            float f = this.localScaleX;
            float f2 = this.startY;
            Paint paint4 = this.paint;
            if (paint4 == null) {
                C4897ooooo0.OoooO0O("paint");
                paint2 = null;
            } else {
                paint2 = paint4;
            }
            canvas.drawText(string, 0, i, f, f2, paint2);
        }
        Paint paint5 = this.paint;
        if (paint5 == null) {
            C4897ooooo0.OoooO0O("paint");
            paint5 = null;
        }
        float f3 = this.progress;
        float f4 = this.singleDuration;
        paint5.setAlpha((int) (255 * ((f3 % f4) / f4)));
        int i2 = (int) (this.progress / this.singleDuration);
        if (i2 < this.textLength) {
            CharSequence charSequence2 = this.charSequence;
            if (charSequence2 == null) {
                C4897ooooo0.OoooO0O("charSequence");
                charSequence2 = null;
            }
            String strValueOf = String.valueOf(charSequence2.charAt(i2));
            float f5 = this.localScaleX;
            Paint paint6 = this.paint;
            if (paint6 == null) {
                C4897ooooo0.OoooO0O("paint");
                paint6 = null;
            }
            CharSequence charSequence3 = this.charSequence;
            if (charSequence3 == null) {
                C4897ooooo0.OoooO0O("charSequence");
                charSequence3 = null;
            }
            float fMeasureText = f5 + paint6.measureText(charSequence3.subSequence(0, i2).toString());
            float height = getHeight() / 2.0f;
            Paint paint7 = this.paint;
            if (paint7 == null) {
                C4897ooooo0.OoooO0O("paint");
                paint = null;
            } else {
                paint = paint7;
            }
            canvas.drawText(strValueOf, 0, 1, fMeasureText, height, paint);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(@InterfaceC1993ka View changedView, int visibility) {
        C4897ooooo0.OooOOOo(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (this.isLoading) {
            ValueAnimator valueAnimator = null;
            if (visibility == 0) {
                ValueAnimator valueAnimator2 = this.valueAnimator;
                if (valueAnimator2 == null) {
                    C4897ooooo0.OoooO0O("valueAnimator");
                } else {
                    valueAnimator = valueAnimator2;
                }
                valueAnimator.resume();
                return;
            }
            ValueAnimator valueAnimator3 = this.valueAnimator;
            if (valueAnimator3 == null) {
                C4897ooooo0.OoooO0O("valueAnimator");
            } else {
                valueAnimator = valueAnimator3;
            }
            valueAnimator.pause();
        }
    }

    public final void setDuration(int duration) {
        this.duration = duration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraduallyTextView(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet) {
        super(context, attributeSet);
        C4897ooooo0.OooOOOo(context, "context");
        this.isStop = true;
        this.duration = RecyclerView.o000Ooo;
        OooO0o();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraduallyTextView(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C4897ooooo0.OooOOOo(context, "context");
        this.isStop = true;
        this.duration = RecyclerView.o000Ooo;
        OooO0o();
    }
}
