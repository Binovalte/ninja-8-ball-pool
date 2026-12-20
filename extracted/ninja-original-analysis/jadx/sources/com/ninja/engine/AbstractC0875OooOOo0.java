package com.ninja.engine;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: renamed from: com.ninja.engine.OooOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0875OooOOo0 extends ViewGroup {
    public static final int OooOoOO = 200;
    public final OooO0O0 OooOOoo;
    public SG OooOo;
    public ActionMenuView OooOo0;
    public final Context OooOo00;
    public androidx.appcompat.widget.OooO00o OooOo0O;
    public int OooOo0o;
    public boolean OooOoO;
    public boolean OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.OooOOo0$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0875OooOOo0.this.OooOOOO();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOOo0$OooO0O0 */
    public class OooO0O0 implements UG {
        public boolean OooO00o = false;
        public int OooO0O0;

        public OooO0O0() {
        }

        @Override // com.ninja.engine.UG
        public void OooO00o(View view) {
            this.OooO00o = true;
        }

        @Override // com.ninja.engine.UG
        public void OooO0O0(View view) {
            if (this.OooO00o) {
                return;
            }
            AbstractC0875OooOOo0 abstractC0875OooOOo0 = AbstractC0875OooOOo0.this;
            abstractC0875OooOOo0.OooOo = null;
            AbstractC0875OooOOo0.super.setVisibility(this.OooO0O0);
        }

        @Override // com.ninja.engine.UG
        public void OooO0OO(View view) {
            AbstractC0875OooOOo0.super.setVisibility(0);
            this.OooO00o = false;
        }

        public OooO0O0 OooO0Oo(SG sg, int i) {
            AbstractC0875OooOOo0.this.OooOo = sg;
            this.OooO0O0 = i;
            return this;
        }
    }

    public AbstractC0875OooOOo0(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static int OooOO0O(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    public boolean OooO() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        return oooO00o != null && oooO00o.Oooo0();
    }

    public void OooO0OO(int i) {
        OooOOO(i, 200L).OooOoO0();
    }

    public boolean OooO0Oo() {
        return OooO() && getVisibility() == 0;
    }

    public boolean OooO0o() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o.OooOooo();
        }
        return false;
    }

    public void OooO0o0() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            oooO00o.OooOoo0();
        }
    }

    public boolean OooO0oO() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o.Oooo00O();
        }
        return false;
    }

    public boolean OooO0oo() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o.Oooo00o();
        }
        return false;
    }

    public int OooOO0(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public int OooOO0o(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public SG OooOOO(int i, long j) {
        SG sgOooO0O0;
        SG sg = this.OooOo;
        if (sg != null) {
            sg.OooO0Oo();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            sgOooO0O0 = C1864jG.OooO0oO(this).OooO0O0(1.0f);
        } else {
            sgOooO0O0 = C1864jG.OooO0oO(this).OooO0O0(0.0f);
        }
        sgOooO0O0.OooOOoo(j);
        sgOooO0O0.OooOo0(this.OooOOoo.OooO0Oo(sgOooO0O0, i));
        return sgOooO0O0;
    }

    public void OooOOO0() {
        post(new OooO00o());
    }

    public boolean OooOOOO() {
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o.OoooO00();
        }
        return false;
    }

    public int getAnimatedVisibility() {
        return this.OooOo != null ? this.OooOOoo.OooO0O0 : getVisibility();
    }

    public int getContentHeight() {
        return this.OooOo0o;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C5554yj.OooOOO0.OooO00o, C5554yj.OooO0O0.OooO0o, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(C5554yj.OooOOO0.OooOOOO, 0));
        typedArrayObtainStyledAttributes.recycle();
        androidx.appcompat.widget.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            oooO00o.Oooo0O0(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.OooOoO = false;
        }
        if (!this.OooOoO) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.OooOoO = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.OooOoO = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.OooOoO0 = false;
        }
        if (!this.OooOoO0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.OooOoO0 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.OooOoO0 = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.OooOo0o = i;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            SG sg = this.OooOo;
            if (sg != null) {
                sg.OooO0Oo();
            }
            super.setVisibility(i);
        }
    }

    public AbstractC0875OooOOo0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC0875OooOOo0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new OooO0O0();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C5554yj.OooO0O0.OooO0OO, typedValue, true) || typedValue.resourceId == 0) {
            this.OooOo00 = context;
        } else {
            this.OooOo00 = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
