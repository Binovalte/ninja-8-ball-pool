package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class ClippableRoundedCornerLayout extends FrameLayout {

    @InterfaceC0711Ka
    public Path OooOOoo;
    public float OooOo00;

    public ClippableRoundedCornerLayout(@InterfaceC1485da Context context) {
        super(context);
    }

    public void OooO00o() {
        this.OooOOoo = null;
        this.OooOo00 = 0.0f;
        invalidate();
    }

    public void OooO0O0(float f, float f2, float f3, float f4, float f5) {
        OooO0Oo(new RectF(f, f2, f3, f4), f5);
    }

    public void OooO0OO(@InterfaceC1485da Rect rect, float f) {
        OooO0O0(rect.left, rect.top, rect.right, rect.bottom, f);
    }

    public void OooO0Oo(@InterfaceC1485da RectF rectF, float f) {
        if (this.OooOOoo == null) {
            this.OooOOoo = new Path();
        }
        this.OooOo00 = f;
        this.OooOOoo.reset();
        this.OooOOoo.addRoundRect(rectF, f, f, Path.Direction.CW);
        this.OooOOoo.close();
        invalidate();
    }

    public void OooO0o0(float f) {
        OooO0O0(getLeft(), getTop(), getRight(), getBottom(), f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.OooOOoo == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.OooOOoo);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public float getCornerRadius() {
        return this.OooOo00;
    }

    public ClippableRoundedCornerLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ClippableRoundedCornerLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
