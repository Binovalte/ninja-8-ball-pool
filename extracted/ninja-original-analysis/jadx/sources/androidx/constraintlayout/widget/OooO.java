package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public class OooO extends View {
    public boolean OooOOoo;

    public OooO(Context context) {
        super(context);
        this.OooOOoo = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@InterfaceC1485da Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.OooOOoo = z;
    }

    public void setGuidelineBegin(int i) {
        ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) getLayoutParams();
        if (this.OooOOoo && oooO0O0.OooO00o == i) {
            return;
        }
        oooO0O0.OooO00o = i;
        setLayoutParams(oooO0O0);
    }

    public void setGuidelineEnd(int i) {
        ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) getLayoutParams();
        if (this.OooOOoo && oooO0O0.OooO0O0 == i) {
            return;
        }
        oooO0O0.OooO0O0 = i;
        setLayoutParams(oooO0O0);
    }

    public void setGuidelinePercent(float f) {
        ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) getLayoutParams();
        if (this.OooOOoo && oooO0O0.OooO0OO == f) {
            return;
        }
        oooO0O0.OooO0OO = f;
        setLayoutParams(oooO0O0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }

    public OooO(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = true;
        super.setVisibility(8);
    }

    public OooO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = true;
        super.setVisibility(8);
    }

    public OooO(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.OooOOoo = true;
        super.setVisibility(8);
    }
}
