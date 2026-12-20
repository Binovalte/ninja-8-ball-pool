package com.ninja.engine;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.ninja.engine.oo000o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4064oo000o0O extends FrameLayout {
    public static final int OooOooo = 13;
    public static final int Oooo000 = 150;
    public float OooOOoo;
    public long OooOo;
    public float OooOo0;
    public float OooOo00;
    public float OooOo0O;
    public InterfaceC1654g0 OooOo0o;
    public int OooOoO;
    public OooO0O0 OooOoO0;
    public int OooOoOO;
    public boolean OooOoo;
    public int OooOoo0;
    public float OooOooO;

    /* JADX INFO: renamed from: com.ninja.engine.oo000o0O$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ boolean OooOOoo;

        public OooO00o(boolean z) {
            this.OooOOoo = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4064oo000o0O.this.OooOOO();
            C4064oo000o0O c4064oo000o0O = C4064oo000o0O.this;
            c4064oo000o0O.OooOO0o(c4064oo000o0O.OooOoo, this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo000o0O$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public Handler OooOOoo = new Handler(Looper.getMainLooper());
        public float OooOo0;
        public float OooOo00;
        public long OooOo0O;

        public OooO0O0() {
        }

        public void OooO0O0(float f, float f2) {
            this.OooOo00 = f;
            this.OooOo0 = f2;
            this.OooOo0O = System.currentTimeMillis();
            this.OooOOoo.post(this);
        }

        public final void OooO0OO() {
            this.OooOOoo.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4064oo000o0O.this.getRootView() == null || C4064oo000o0O.this.getRootView().getParent() == null) {
                return;
            }
            float fMin = Math.min(1.0f, (System.currentTimeMillis() - this.OooOo0O) / 400.0f);
            C4064oo000o0O.this.OooOO0((this.OooOo00 - C4064oo000o0O.this.getX()) * fMin, (this.OooOo0 - C4064oo000o0O.this.getY()) * fMin);
            if (fMin < 1.0f) {
                this.OooOOoo.post(this);
            }
        }
    }

    public C4064oo000o0O(Context context) {
        this(context, null);
    }

    public final void OooO(boolean z) {
        if (z) {
            this.OooOooO = getY();
        }
    }

    public final void OooO0OO(MotionEvent motionEvent) {
        this.OooOo0 = getX();
        this.OooOo0O = getY();
        this.OooOOoo = motionEvent.getRawX();
        this.OooOo00 = motionEvent.getRawY();
        this.OooOo = System.currentTimeMillis();
    }

    public final void OooO0Oo() {
        this.OooOooO = 0.0f;
    }

    public final void OooO0o() {
        this.OooOoO0 = new OooO0O0();
        this.OooOoo0 = C5135rx.OooO0OO(getContext());
        setClickable(true);
    }

    public void OooO0o0() {
        InterfaceC1654g0 interfaceC1654g0 = this.OooOo0o;
        if (interfaceC1654g0 != null) {
            interfaceC1654g0.OooO0O0(this);
        }
    }

    public boolean OooO0oO() {
        boolean z = getX() < ((float) (this.OooOoO / 2));
        this.OooOoo = z;
        return z;
    }

    public boolean OooO0oo() {
        return System.currentTimeMillis() - this.OooOo < 150;
    }

    public final void OooOO0(float f, float f2) {
        setX(getX() + f);
        setY(getY() + f2);
    }

    public void OooOO0O() {
        OooOO0o(OooO0oO(), false);
    }

    public void OooOO0o(boolean z, boolean z2) {
        float f = z ? 13.0f : this.OooOoO - 13;
        float y = getY();
        if (!z2) {
            float f2 = this.OooOooO;
            if (f2 != 0.0f) {
                OooO0Oo();
                y = f2;
            }
        }
        this.OooOoO0.OooO0O0(f, Math.min(Math.max(0.0f, y), this.OooOoOO - getHeight()));
    }

    public void OooOOO() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            this.OooOoO = viewGroup.getWidth() - getWidth();
            this.OooOoOO = viewGroup.getHeight();
        }
    }

    public void OooOOO0() {
        InterfaceC1654g0 interfaceC1654g0 = this.OooOo0o;
        if (interfaceC1654g0 != null) {
            interfaceC1654g0.OooO00o(this);
        }
    }

    public final void OooOOOO(MotionEvent motionEvent) {
        setX((this.OooOo0 + motionEvent.getRawX()) - this.OooOOoo);
        float rawY = (this.OooOo0O + motionEvent.getRawY()) - this.OooOo00;
        int i = this.OooOoo0;
        if (rawY < i) {
            rawY = i;
        }
        if (rawY > this.OooOoOO - getHeight()) {
            rawY = this.OooOoOO - getHeight();
        }
        setY(rawY);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getParent() != null) {
            boolean z = configuration.orientation == 2;
            OooO(z);
            ((ViewGroup) getParent()).post(new OooO00o(z));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            OooO0OO(motionEvent);
            OooOOO();
            this.OooOoO0.OooO0OO();
        } else if (action == 1) {
            OooO0Oo();
            OooOO0O();
            if (OooO0oo()) {
                OooO0o0();
            }
        } else if (action == 2) {
            OooOOOO(motionEvent);
        }
        return true;
    }

    public void setMagnetViewListener(InterfaceC1654g0 interfaceC1654g0) {
        this.OooOo0o = interfaceC1654g0;
    }

    public C4064oo000o0O(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C4064oo000o0O(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOoo = true;
        OooO0o();
    }
}
