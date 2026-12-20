package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C5333v7;
import com.ninja.engine.H1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC4561ooOOOoOo;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class SnackbarContentLayout extends LinearLayout implements InterfaceC4561ooOOOoOo {
    public TextView OooOOoo;
    public final TimeInterpolator OooOo0;
    public Button OooOo00;
    public int OooOo0O;

    public SnackbarContentLayout(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static void OooO0Oo(@InterfaceC1485da View view, int i, int i2) {
        if (C1864jG.o0000Oo(view)) {
            C1864jG.o000ooO(view, C1864jG.o00Oo0(view), i, C1864jG.o00O0O(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    @Override // com.ninja.engine.InterfaceC4561ooOOOoOo
    public void OooO00o(int i, int i2) {
        this.OooOOoo.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.OooOOoo.animate().alpha(1.0f).setDuration(j).setInterpolator(this.OooOo0).setStartDelay(j2).start();
        if (this.OooOo00.getVisibility() == 0) {
            this.OooOo00.setAlpha(0.0f);
            this.OooOo00.animate().alpha(1.0f).setDuration(j).setInterpolator(this.OooOo0).setStartDelay(j2).start();
        }
    }

    @Override // com.ninja.engine.InterfaceC4561ooOOOoOo
    public void OooO0O0(int i, int i2) {
        this.OooOOoo.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.OooOOoo.animate().alpha(0.0f).setDuration(j).setInterpolator(this.OooOo0).setStartDelay(j2).start();
        if (this.OooOo00.getVisibility() == 0) {
            this.OooOo00.setAlpha(1.0f);
            this.OooOo00.animate().alpha(0.0f).setDuration(j).setInterpolator(this.OooOo0).setStartDelay(j2).start();
        }
    }

    public void OooO0OO(float f) {
        if (f != 1.0f) {
            this.OooOo00.setTextColor(H1.OooOo00(H1.OooO0Oo(this, C1293ak.OooO0OO.o00OoOO), this.OooOo00.getCurrentTextColor(), f));
        }
    }

    public final boolean OooO0o0(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.OooOOoo.getPaddingTop() == i2 && this.OooOOoo.getPaddingBottom() == i3) {
            return z;
        }
        OooO0Oo(this.OooOOoo, i2, i3);
        return true;
    }

    public Button getActionView() {
        return this.OooOo00;
    }

    public TextView getMessageView() {
        return this.OooOOoo;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.OooOOoo = (TextView) findViewById(C1293ak.C1297OooO0oo.o00oO00o);
        this.OooOo00 = (Button) findViewById(C1293ak.C1297OooO0oo.o00oO00O);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C1293ak.OooO0o.o0OoO0o);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C1293ak.OooO0o.o000OO00);
        Layout layout = this.OooOOoo.getLayout();
        boolean z = layout != null && layout.getLineCount() > 1;
        if (!z || this.OooOo0O <= 0 || this.OooOo00.getMeasuredWidth() <= this.OooOo0O) {
            if (!z) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!OooO0o0(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!OooO0o0(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setMaxInlineActionWidth(int i) {
        this.OooOo0O = i;
    }

    public SnackbarContentLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo0 = C5333v7.OooO0oO(context, C1293ak.OooO0OO.o0oo0O0O, C2399o00O0oOo.OooO0O0);
    }
}
