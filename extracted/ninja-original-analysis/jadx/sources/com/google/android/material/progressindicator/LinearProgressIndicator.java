package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import com.ninja.engine.AbstractC4612ooOo00oo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2612o0O00OOo;
import com.ninja.engine.C3498oOO0OO;
import com.ninja.engine.C4602ooOo0;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2615o0O00Ooo;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.O0O0O0;
import com.ninja.engine.O0o0o;
import com.ninja.engine.O0o0ooo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class LinearProgressIndicator extends com.google.android.material.progressindicator.OooO00o<O0o0ooo> {
    public static final int OoooO = 1;
    public static final int OoooO0 = C1293ak.OooOOO.ooOOoOoo;
    public static final int OoooO0O = 0;
    public static final int OoooOO0 = 0;
    public static final int OoooOOO = 2;
    public static final int OoooOOo = 3;
    public static final int o000oOoO = 1;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    public LinearProgressIndicator(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private void OooOo0() {
        C2612o0O00OOo c2612o0O00OOo = new C2612o0O00OOo((O0o0ooo) this.OooOOoo);
        setIndeterminateDrawable(C4602ooOo0.OooOoo0(getContext(), (O0o0ooo) this.OooOOoo, c2612o0O00OOo));
        setProgressDrawable(C3498oOO0OO.OooOooo(getContext(), (O0o0ooo) this.OooOOoo, c2612o0O00OOo));
    }

    @Override // com.google.android.material.progressindicator.OooO00o
    public void OooOOOo(int i, boolean z) {
        S s = this.OooOOoo;
        if (s != 0 && ((O0o0ooo) s).OooO0oo == 0 && isIndeterminate()) {
            return;
        }
        super.OooOOOo(i, z);
    }

    @Override // com.google.android.material.progressindicator.OooO00o
    /* JADX INFO: renamed from: OooOo00, reason: merged with bridge method [inline-methods] */
    public O0o0ooo OooO(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        return new O0o0ooo(context, attributeSet);
    }

    public int getIndeterminateAnimationType() {
        return ((O0o0ooo) this.OooOOoo).OooO0oo;
    }

    public int getIndicatorDirection() {
        return ((O0o0ooo) this.OooOOoo).OooO;
    }

    @InterfaceC5553yi
    public int getTrackStopIndicatorSize() {
        return ((O0o0ooo) this.OooOOoo).OooOO0O;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S s = this.OooOOoo;
        O0o0ooo o0o0ooo = (O0o0ooo) s;
        boolean z2 = true;
        if (((O0o0ooo) s).OooO != 1 && ((C1864jG.Ooooo0o(this) != 1 || ((O0o0ooo) this.OooOOoo).OooO != 2) && (C1864jG.Ooooo0o(this) != 0 || ((O0o0ooo) this.OooOOoo).OooO != 3))) {
            z2 = false;
        }
        o0o0ooo.OooOO0 = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = i - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i2 - (getPaddingTop() + getPaddingBottom());
        C4602ooOo0<O0o0ooo> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        C3498oOO0OO<O0o0ooo> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    public void setIndeterminateAnimationType(int i) {
        C4602ooOo0<O0o0ooo> indeterminateDrawable;
        AbstractC4612ooOo00oo<ObjectAnimator> o0o0o0;
        if (((O0o0ooo) this.OooOOoo).OooO0oo == i) {
            return;
        }
        if (OooOOoo() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s = this.OooOOoo;
        ((O0o0ooo) s).OooO0oo = i;
        ((O0o0ooo) s).OooO0o0();
        if (i == 0) {
            indeterminateDrawable = getIndeterminateDrawable();
            o0o0o0 = new O0o0o((O0o0ooo) this.OooOOoo);
        } else {
            indeterminateDrawable = getIndeterminateDrawable();
            o0o0o0 = new O0O0O0(getContext(), (O0o0ooo) this.OooOOoo);
        }
        indeterminateDrawable.Oooo00O(o0o0o0);
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.OooO00o
    public void setIndicatorColor(@InterfaceC1485da int... iArr) {
        super.setIndicatorColor(iArr);
        ((O0o0ooo) this.OooOOoo).OooO0o0();
    }

    public void setIndicatorDirection(int i) {
        S s = this.OooOOoo;
        ((O0o0ooo) s).OooO = i;
        O0o0ooo o0o0ooo = (O0o0ooo) s;
        boolean z = true;
        if (i != 1 && ((C1864jG.Ooooo0o(this) != 1 || ((O0o0ooo) this.OooOOoo).OooO != 2) && (C1864jG.Ooooo0o(this) != 0 || i != 3))) {
            z = false;
        }
        o0o0ooo.OooOO0 = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.OooO00o
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((O0o0ooo) this.OooOOoo).OooO0o0();
        invalidate();
    }

    public void setTrackStopIndicatorSize(@InterfaceC5553yi int i) {
        S s = this.OooOOoo;
        if (((O0o0ooo) s).OooOO0O != i) {
            ((O0o0ooo) s).OooOO0O = Math.min(i, ((O0o0ooo) s).OooO00o);
            ((O0o0ooo) this.OooOOoo).OooO0o0();
            invalidate();
        }
    }

    public LinearProgressIndicator(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0000);
    }

    public LinearProgressIndicator(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i) {
        super(context, attributeSet, i, OoooO0);
        OooOo0();
    }
}
