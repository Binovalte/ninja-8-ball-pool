package com.ninja.engine;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.ninja.engine.oo00oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public abstract class AbstractViewOnTouchListenerC4183oo00oo0o implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float OooOOoo;
    public Runnable OooOo;
    public final int OooOo0;
    public final int OooOo00;
    public final View OooOo0O;
    public Runnable OooOo0o;
    public int OooOoO;
    public boolean OooOoO0;
    public final int[] OooOoOO = new int[2];

    /* JADX INFO: renamed from: com.ninja.engine.oo00oo0o$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC4183oo00oo0o.this.OooOo0O.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oo0o$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC4183oo00oo0o.this.OooO0o0();
        }
    }

    public AbstractViewOnTouchListenerC4183oo00oo0o(View view) {
        this.OooOo0O = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.OooOOoo = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.OooOo00 = tapTimeout;
        this.OooOo0 = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    public static boolean OooO0oo(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    public final boolean OooO(View view, MotionEvent motionEvent) {
        int[] iArr = this.OooOoOO;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    public final void OooO00o() {
        Runnable runnable = this.OooOo;
        if (runnable != null) {
            this.OooOo0O.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.OooOo0o;
        if (runnable2 != null) {
            this.OooOo0O.removeCallbacks(runnable2);
        }
    }

    public abstract InterfaceC1111Us OooO0O0();

    public boolean OooO0OO() {
        InterfaceC1111Us interfaceC1111UsOooO0O0 = OooO0O0();
        if (interfaceC1111UsOooO0O0 == null || interfaceC1111UsOooO0O0.OooO0OO()) {
            return true;
        }
        interfaceC1111UsOooO0O0.OooO00o();
        return true;
    }

    public boolean OooO0Oo() {
        InterfaceC1111Us interfaceC1111UsOooO0O0 = OooO0O0();
        if (interfaceC1111UsOooO0O0 == null || !interfaceC1111UsOooO0O0.OooO0OO()) {
            return true;
        }
        interfaceC1111UsOooO0O0.dismiss();
        return true;
    }

    public final boolean OooO0o(MotionEvent motionEvent) {
        C3647oOOOooOO c3647oOOOooOO;
        View view = this.OooOo0O;
        InterfaceC1111Us interfaceC1111UsOooO0O0 = OooO0O0();
        if (interfaceC1111UsOooO0O0 == null || !interfaceC1111UsOooO0O0.OooO0OO() || (c3647oOOOooOO = (C3647oOOOooOO) interfaceC1111UsOooO0O0.OooOO0O()) == null || !c3647oOOOooOO.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        OooO(view, motionEventObtainNoHistory);
        OooOO0(c3647oOOOooOO, motionEventObtainNoHistory);
        boolean zOooO0o = c3647oOOOooOO.OooO0o(motionEventObtainNoHistory, this.OooOoO);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zOooO0o && (actionMasked != 1 && actionMasked != 3);
    }

    public void OooO0o0() {
        OooO00o();
        View view = this.OooOo0O;
        if (view.isEnabled() && !view.isLongClickable() && OooO0OO()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.OooOoO0 = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public final boolean OooO0oO(MotionEvent motionEvent) {
        View view = this.OooOo0O;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.OooOoO = motionEvent.getPointerId(0);
            if (this.OooOo0o == null) {
                this.OooOo0o = new OooO00o();
            }
            view.postDelayed(this.OooOo0o, this.OooOo00);
            if (this.OooOo == null) {
                this.OooOo = new OooO0O0();
            }
            view.postDelayed(this.OooOo, this.OooOo0);
        } else if (actionMasked == 1) {
            OooO00o();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.OooOoO);
            if (iFindPointerIndex >= 0 && !OooO0oo(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.OooOOoo)) {
                OooO00o();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            OooO00o();
        }
        return false;
    }

    public final boolean OooOO0(View view, MotionEvent motionEvent) {
        int[] iArr = this.OooOoOO;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.OooOoO0;
        if (z2) {
            z = OooO0o(motionEvent) || !OooO0Oo();
        } else {
            z = OooO0oO(motionEvent) && OooO0OO();
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.OooOo0O.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.OooOoO0 = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.OooOoO0 = false;
        this.OooOoO = -1;
        Runnable runnable = this.OooOo0o;
        if (runnable != null) {
            this.OooOo0O.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
