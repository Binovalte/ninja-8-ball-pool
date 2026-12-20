package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.ninja.engine.AbstractC3632oOOOoOo0;
import com.ninja.engine.AbstractC3645oOOOooO;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2400o00O0oo;
import com.ninja.engine.C3498oOO0OO;
import com.ninja.engine.C4602ooOo0;
import com.ninja.engine.C5144s5;
import com.ninja.engine.H1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2615o0O00Ooo;
import com.ninja.engine.InterfaceC2679o0O0ooO;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.PH;
import com.ninja.engine.Ry;
import com.ninja.engine.o0OO0OoO;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooO00o<S extends o0OO0OoO> extends ProgressBar {
    public static final int Oooo = 255;
    public static final int Oooo0 = 2;
    public static final int Oooo00O = 0;
    public static final int Oooo00o = 1;
    public static final int Oooo0O0 = 0;
    public static final int Oooo0OO = 1;
    public static final int Oooo0o = 3;
    public static final int Oooo0o0 = 2;
    public static final int Oooo0oO = C1293ak.OooOOO.oO0oO0o0;
    public static final float Oooo0oo = 0.2f;
    public static final int OoooO00 = 1000;
    public S OooOOoo;
    public final int OooOo;
    public boolean OooOo0;
    public int OooOo00;
    public boolean OooOo0O;
    public final int OooOo0o;
    public C2400o00O0oo OooOoO;
    public long OooOoO0;
    public boolean OooOoOO;
    public final Runnable OooOoo;
    public int OooOoo0;
    public final Runnable OooOooO;
    public final InterfaceC2679o0O0ooO.OooO00o OooOooo;
    public final InterfaceC2679o0O0ooO.OooO00o Oooo000;

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.OooO00o$OooO00o, reason: collision with other inner class name */
    public class RunnableC0055OooO00o implements Runnable {
        public RunnableC0055OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO00o.this.OooOO0o();
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO00o.this.OooOO0O();
            OooO00o.this.OooOoO0 = -1L;
        }
    }

    public class OooO0OO extends InterfaceC2679o0O0ooO.OooO00o {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.InterfaceC2679o0O0ooO.OooO00o
        public void OooO0O0(Drawable drawable) {
            OooO00o.this.setIndeterminate(false);
            OooO00o oooO00o = OooO00o.this;
            oooO00o.OooOOOo(oooO00o.OooOo00, OooO00o.this.OooOo0);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public class C0406OooO0Oo extends InterfaceC2679o0O0ooO.OooO00o {
        public C0406OooO0Oo() {
        }

        @Override // com.ninja.engine.InterfaceC2679o0O0ooO.OooO00o
        public void OooO0O0(Drawable drawable) {
            super.OooO0O0(drawable);
            if (OooO00o.this.OooOoOO) {
                return;
            }
            OooO00o oooO00o = OooO00o.this;
            oooO00o.setVisibility(oooO00o.OooOoo0);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0o {
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.OooO00o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0407OooO0o0 {
    }

    public OooO00o(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        super(C5144s5.OooO0OO(context, attributeSet, i, Oooo0oO), attributeSet, i);
        this.OooOoO0 = -1L;
        this.OooOoOO = false;
        this.OooOoo0 = 4;
        this.OooOoo = new RunnableC0055OooO00o();
        this.OooOooO = new OooO0O0();
        this.OooOooo = new OooO0OO();
        this.Oooo000 = new C0406OooO0Oo();
        Context context2 = getContext();
        this.OooOOoo = (S) OooO(context2, attributeSet);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.o00o00, i, i2, new int[0]);
        this.OooOo0o = typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o00o0, -1);
        this.OooOo = Math.min(typedArrayOooOO0O.getInt(C1293ak.OooOOOO.o00o00oO, -1), 1000);
        typedArrayOooOO0O.recycle();
        this.OooOoO = new C2400o00O0oo();
        this.OooOo0O = true;
    }

    @InterfaceC0711Ka
    private AbstractC3645oOOOooO<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().OooOooO();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().Oooo000();
    }

    public abstract S OooO(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet);

    public void OooO0oo(boolean z) {
        if (this.OooOo0O) {
            ((AbstractC3632oOOOoOo0) getCurrentDrawable()).OooOo0o(OooOOoo(), false, z);
        }
    }

    public void OooOO0() {
        if (getVisibility() != 0) {
            removeCallbacks(this.OooOoo);
            return;
        }
        removeCallbacks(this.OooOooO);
        long jUptimeMillis = SystemClock.uptimeMillis() - this.OooOoO0;
        int i = this.OooOo;
        if (jUptimeMillis >= i) {
            this.OooOooO.run();
        } else {
            postDelayed(this.OooOooO, ((long) i) - jUptimeMillis);
        }
    }

    public final void OooOO0O() {
        ((AbstractC3632oOOOoOo0) getCurrentDrawable()).OooOo0o(false, false, true);
        if (OooOOO()) {
            setVisibility(4);
        }
    }

    public final void OooOO0o() {
        if (this.OooOo > 0) {
            this.OooOoO0 = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    public final boolean OooOOO() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    public boolean OooOOO0() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    public final void OooOOOO() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().OooOoo().OooO0Oo(this.OooOooo);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().OooO0Oo(this.Oooo000);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().OooO0Oo(this.Oooo000);
        }
    }

    public void OooOOOo(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.OooOo00 = i;
            this.OooOo0 = z;
            this.OooOoOO = true;
            if (!getIndeterminateDrawable().isVisible() || this.OooOoO.OooO00o(getContext().getContentResolver()) == 0.0f) {
                this.OooOooo.OooO0O0(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().OooOoo().OooO0o();
            }
        }
    }

    public final void OooOOo() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().OooO0O0(this.Oooo000);
            getIndeterminateDrawable().OooOoo().OooOO0();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().OooO0O0(this.Oooo000);
        }
    }

    public void OooOOo0() {
        if (this.OooOo0o <= 0) {
            this.OooOoo.run();
        } else {
            removeCallbacks(this.OooOoo);
            postDelayed(this.OooOoo, this.OooOo0o);
        }
    }

    public boolean OooOOoo() {
        return C1864jG.o0000oo(this) && getWindowVisibility() == 0 && OooOOO0();
    }

    @Override // android.widget.ProgressBar
    @InterfaceC0711Ka
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.OooOOoo.OooO0o;
    }

    @InterfaceC1485da
    public int[] getIndicatorColor() {
        return this.OooOOoo.OooO0OO;
    }

    @InterfaceC5553yi
    public int getIndicatorTrackGapSize() {
        return this.OooOOoo.OooO0oO;
    }

    public int getShowAnimationBehavior() {
        return this.OooOOoo.OooO0o0;
    }

    @InterfaceC3158oO0000O
    public int getTrackColor() {
        return this.OooOOoo.OooO0Oo;
    }

    @InterfaceC5553yi
    public int getTrackCornerRadius() {
        return this.OooOOoo.OooO0O0;
    }

    @InterfaceC5553yi
    public int getTrackThickness() {
        return this.OooOOoo.OooO00o;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OooOOOO();
        if (OooOOoo()) {
            OooOO0o();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.OooOooO);
        removeCallbacks(this.OooOoo);
        ((AbstractC3632oOOOoOo0) getCurrentDrawable()).OooOOO0();
        OooOOo();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(@InterfaceC1485da Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        try {
            AbstractC3645oOOOooO<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.OooO0o() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i) : currentDrawingDelegate.OooO0o() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.OooO0o0() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i2) : currentDrawingDelegate.OooO0o0() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@InterfaceC1485da View view, int i) {
        super.onVisibilityChanged(view, i);
        OooO0oo(i == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        OooO0oo(false);
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setAnimatorDurationScaleProvider(@InterfaceC1485da C2400o00O0oo c2400o00O0oo) {
        this.OooOoO = c2400o00O0oo;
        if (getProgressDrawable() != null) {
            getProgressDrawable().OooOo0 = c2400o00O0oo;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().OooOo0 = c2400o00O0oo;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.OooOOoo.OooO0o = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            AbstractC3632oOOOoOo0 abstractC3632oOOOoOo0 = (AbstractC3632oOOOoOo0) getCurrentDrawable();
            if (abstractC3632oOOOoOo0 != null) {
                abstractC3632oOOOoOo0.OooOOO0();
            }
            super.setIndeterminate(z);
            AbstractC3632oOOOoOo0 abstractC3632oOOOoOo1 = (AbstractC3632oOOOoOo0) getCurrentDrawable();
            if (abstractC3632oOOOoOo1 != null) {
                abstractC3632oOOOoOo1.OooOo0o(OooOOoo(), false, false);
            }
            if ((abstractC3632oOOOoOo1 instanceof C4602ooOo0) && OooOOoo()) {
                ((C4602ooOo0) abstractC3632oOOOoOo1).OooOoo().OooO();
            }
            this.OooOoOO = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@InterfaceC0711Ka Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof C4602ooOo0)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((AbstractC3632oOOOoOo0) drawable).OooOOO0();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(@InterfaceC3158oO0000O int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{H1.OooO0O0(getContext(), C1293ak.OooO0OO.o00Oo0O, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.OooOOoo.OooO0OO = iArr;
        getIndeterminateDrawable().OooOoo().OooO0OO();
        invalidate();
    }

    public void setIndicatorTrackGapSize(@InterfaceC5553yi int i) {
        S s = this.OooOOoo;
        if (s.OooO0oO != i) {
            s.OooO0oO = i;
            s.OooO0o0();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        OooOOOo(i, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@InterfaceC0711Ka Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof C3498oOO0OO)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            C3498oOO0OO c3498oOO0OO = (C3498oOO0OO) drawable;
            c3498oOO0OO.OooOOO0();
            super.setProgressDrawable(c3498oOO0OO);
            c3498oOO0OO.Oooo0OO(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.OooOOoo.OooO0o0 = i;
        invalidate();
    }

    public void setTrackColor(@InterfaceC3158oO0000O int i) {
        S s = this.OooOOoo;
        if (s.OooO0Oo != i) {
            s.OooO0Oo = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(@InterfaceC5553yi int i) {
        S s = this.OooOOoo;
        if (s.OooO0O0 != i) {
            s.OooO0O0 = Math.min(i, s.OooO00o / 2);
            invalidate();
        }
    }

    public void setTrackThickness(@InterfaceC5553yi int i) {
        S s = this.OooOOoo;
        if (s.OooO00o != i) {
            s.OooO00o = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i != 0 && i != 4 && i != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.OooOoo0 = i;
    }

    @Override // android.widget.ProgressBar
    @InterfaceC0711Ka
    public C4602ooOo0<S> getIndeterminateDrawable() {
        return (C4602ooOo0) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    @InterfaceC0711Ka
    public C3498oOO0OO<S> getProgressDrawable() {
        return (C3498oOO0OO) super.getProgressDrawable();
    }
}
