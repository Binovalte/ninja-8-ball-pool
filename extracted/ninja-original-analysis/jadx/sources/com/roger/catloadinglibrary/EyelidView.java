package com.roger.catloadinglibrary;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1967kC;
import com.ninja.engine.InterfaceC1993ka;
import com.roger.catloadinglibrary.EyelidView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0011J\u000f\u0010#\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00102¨\u0006:"}, d2 = {"Lcom/roger/catloadinglibrary/EyelidView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "Lcom/ninja/engine/hE;", "setColor", "(I)V", "OooO0o0", "()V", "OooO0Oo", "OooO0o", InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0O0, "setDuration", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "", "fromFull", "setFromFull", "(Z)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "OooO0O0", "OooO0oO", "()Z", "Landroid/animation/ValueAnimator;", "OooOOoo", "Landroid/animation/ValueAnimator;", "valueAnimator", "Landroid/graphics/Paint;", "OooOo00", "Landroid/graphics/Paint;", "paint", "", "OooOo0", "F", "progress", "OooOo0O", "Z", "isLoading", "OooOo0o", "isStop", "OooOo", "I", "OooOoO0", "isFromFull", "catloading_release"}, k = 1, mv = {2, 0, 0})
public final class EyelidView extends View {

    /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
    public ValueAnimator valueAnimator;

    /* JADX INFO: renamed from: OooOo, reason: from kotlin metadata */
    public int duration;

    /* JADX INFO: renamed from: OooOo0, reason: from kotlin metadata */
    public float progress;

    /* JADX INFO: renamed from: OooOo00, reason: from kotlin metadata */
    public Paint paint;

    /* JADX INFO: renamed from: OooOo0O, reason: from kotlin metadata */
    public boolean isLoading;

    /* JADX INFO: renamed from: OooOo0o, reason: from kotlin metadata */
    public boolean isStop;

    /* JADX INFO: renamed from: OooOoO0, reason: from kotlin metadata */
    public boolean isFromFull;

    public EyelidView(@InterfaceC0687Ja Context context) {
        super(context);
        this.isStop = true;
        this.duration = 1000;
        OooO0O0();
    }

    public static final void OooO0OO(EyelidView eyelidView, ValueAnimator valueAnimator) {
        C4897ooooo0.OooOOOo(valueAnimator, ExecutorServiceC4317oo0o0OOO.OooOoO0);
        Object animatedValue = valueAnimator.getAnimatedValue();
        C4897ooooo0.OooOOO(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        eyelidView.progress = ((Float) animatedValue).floatValue();
        eyelidView.invalidate();
    }

    public final void OooO0O0() {
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setColor(C1864jG.OooOoO0);
        Paint paint2 = this.paint;
        ValueAnimator valueAnimator = null;
        if (paint2 == null) {
            C4897ooooo0.OoooO0O("paint");
            paint2 = null;
        }
        paint2.setStyle(Paint.Style.FILL);
        setBackground(null);
        setFocusable(false);
        setEnabled(false);
        setFocusableInTouchMode(false);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.duration);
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
        valueAnimator3.setRepeatMode(2);
        ValueAnimator valueAnimator4 = this.valueAnimator;
        if (valueAnimator4 == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
        } else {
            valueAnimator = valueAnimator4;
        }
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.oOoOoOoo
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                EyelidView.OooO0OO(this.OooO00o, valueAnimator5);
            }
        });
    }

    public final void OooO0Oo() {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
            valueAnimator = null;
        }
        valueAnimator.start();
    }

    public final void OooO0o() {
        this.isLoading = false;
        ValueAnimator valueAnimator = this.valueAnimator;
        ValueAnimator valueAnimator2 = null;
        if (valueAnimator == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
            valueAnimator = null;
        }
        valueAnimator.end();
        ValueAnimator valueAnimator3 = this.valueAnimator;
        if (valueAnimator3 == null) {
            C4897ooooo0.OoooO0O("valueAnimator");
        } else {
            valueAnimator2 = valueAnimator3;
        }
        valueAnimator2.cancel();
        this.isStop = true;
    }

    public final void OooO0o0() {
        if (this.isStop) {
            this.isLoading = true;
            this.isStop = false;
            ValueAnimator valueAnimator = this.valueAnimator;
            if (valueAnimator == null) {
                C4897ooooo0.OoooO0O("valueAnimator");
                valueAnimator = null;
            }
            valueAnimator.start();
        }
    }

    public final boolean OooO0oO() {
        return !this.isLoading && this.progress <= 0.001f;
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1993ka Canvas canvas) {
        C4897ooooo0.OooOOOo(canvas, "canvas");
        super.onDraw(canvas);
        if (this.isStop) {
            return;
        }
        float height = (!this.isFromFull ? this.progress : 1.0f - this.progress) * getHeight();
        if (height >= getHeight() / 2) {
            height = getHeight() / 2;
        }
        float f = height;
        float width = getWidth();
        Paint paint = this.paint;
        if (paint == null) {
            C4897ooooo0.OoooO0O("paint");
            paint = null;
        }
        canvas.drawRect(0.0f, 0.0f, width, f, paint);
    }

    @Override // android.view.View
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

    public final void setColor(int color) {
        Paint paint = this.paint;
        if (paint == null) {
            C4897ooooo0.OoooO0O("paint");
            paint = null;
        }
        paint.setColor(color);
    }

    public final void setDuration(int duration) {
        this.duration = duration;
    }

    public final void setFromFull(boolean fromFull) {
        this.isFromFull = fromFull;
    }

    public EyelidView(@InterfaceC0687Ja Context context, @InterfaceC0687Ja AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isStop = true;
        this.duration = 1000;
        OooO0O0();
    }

    public EyelidView(@InterfaceC0687Ja Context context, @InterfaceC0687Ja AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isStop = true;
        this.duration = 1000;
        OooO0O0();
    }
}
