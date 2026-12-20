package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.ninja.engine.ooO0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4430ooO0O0<V extends View> extends HG<V> {
    public static final int OooOoo = -1;
    public boolean OooOo;

    @InterfaceC0711Ka
    public Runnable OooOo0O;
    public OverScroller OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;

    @InterfaceC0711Ka
    public VelocityTracker OooOoo0;

    /* JADX INFO: renamed from: com.ninja.engine.ooO0O0$OooO00o */
    public class OooO00o implements Runnable {
        public final CoordinatorLayout OooOOoo;
        public final V OooOo00;

        public OooO00o(CoordinatorLayout coordinatorLayout, V v) {
            this.OooOOoo = coordinatorLayout;
            this.OooOo00 = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.OooOo00 == null || (overScroller = AbstractC4430ooO0O0.this.OooOo0o) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC4430ooO0O0.this.Ooooo0o(this.OooOOoo, this.OooOo00);
                return;
            }
            AbstractC4430ooO0O0 abstractC4430ooO0O0 = AbstractC4430ooO0O0.this;
            abstractC4430ooO0O0.OooooOO(this.OooOOoo, this.OooOo00, abstractC4430ooO0O0.OooOo0o.getCurrY());
            C1864jG.o000O00O(this.OooOo00, this);
        }
    }

    public AbstractC4430ooO0O0() {
        this.OooOoO0 = -1;
        this.OooOoOO = -1;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOOoo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.OooOoOO < 0) {
            this.OooOoOO = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.OooOo) {
            int i = this.OooOoO0;
            if (i == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y - this.OooOoO) > this.OooOoOO) {
                this.OooOoO = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.OooOoO0 = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = OoooOOO(v) && coordinatorLayout.Oooo00O(v, x, y2);
            this.OooOo = z;
            if (z) {
                this.OooOoO = y2;
                this.OooOoO0 = motionEvent.getPointerId(0);
                OoooOOo();
                OverScroller overScroller = this.OooOo0o;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.OooOo0o.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.OooOoo0;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean Oooo0o0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.OooOoo0;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.OooOoo0.computeCurrentVelocity(1000);
                OoooOo0(coordinatorLayout, v, -OoooOoo(v), 0, this.OooOoo0.getYVelocity(this.OooOoO0));
                z = true;
            }
            this.OooOo = false;
            this.OooOoO0 = -1;
            velocityTracker = this.OooOoo0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.OooOoo0 = null;
            }
            velocityTracker2 = this.OooOoo0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.OooOo) {
                return true;
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.OooOoO0);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int i = this.OooOoO - y;
            this.OooOoO = y;
            OooooO0(coordinatorLayout, v, i, OoooOoO(v), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i2 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.OooOoO0 = motionEvent.getPointerId(i2);
                this.OooOoO = (int) (motionEvent.getY(i2) + 0.5f);
            }
        }
        z = false;
        velocityTracker2 = this.OooOoo0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.OooOo || z;
        z = false;
        this.OooOo = false;
        this.OooOoO0 = -1;
        velocityTracker = this.OooOoo0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.OooOoo0 = null;
        }
        velocityTracker2 = this.OooOoo0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.OooOo) {
            return true;
        }
    }

    public boolean OoooOOO(V v) {
        return false;
    }

    public final void OoooOOo() {
        if (this.OooOoo0 == null) {
            this.OooOoo0 = VelocityTracker.obtain();
        }
    }

    public final boolean OoooOo0(CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i, int i2, float f) {
        Runnable runnable = this.OooOo0O;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.OooOo0O = null;
        }
        if (this.OooOo0o == null) {
            this.OooOo0o = new OverScroller(v.getContext());
        }
        this.OooOo0o.fling(0, Oooo0oo(), 0, Math.round(f), 0, 0, i, i2);
        if (!this.OooOo0o.computeScrollOffset()) {
            Ooooo0o(coordinatorLayout, v);
            return false;
        }
        OooO00o oooO00o = new OooO00o(coordinatorLayout, v);
        this.OooOo0O = oooO00o;
        C1864jG.o000O00O(v, oooO00o);
        return true;
    }

    public int OoooOoO(@InterfaceC1485da V v) {
        return -v.getHeight();
    }

    public int OoooOoo(@InterfaceC1485da V v) {
        return v.getHeight();
    }

    public int Ooooo00() {
        return Oooo0oo();
    }

    public final int OooooO0(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return OooooOo(coordinatorLayout, v, Ooooo00() - i, i2, i3);
    }

    public int OooooOO(CoordinatorLayout coordinatorLayout, V v, int i) {
        return OooooOo(coordinatorLayout, v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int OooooOo(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int iOooO0o0;
        int iOooo0oo = Oooo0oo();
        if (i2 == 0 || iOooo0oo < i2 || iOooo0oo > i3 || iOooo0oo == (iOooO0o0 = B5.OooO0o0(i, i2, i3))) {
            return 0;
        }
        OoooOO0(iOooO0o0);
        return iOooo0oo - iOooO0o0;
    }

    public AbstractC4430ooO0O0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOoO0 = -1;
        this.OooOoOO = -1;
    }

    public void Ooooo0o(CoordinatorLayout coordinatorLayout, V v) {
    }
}
