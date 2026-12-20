package com.ninja.engine;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3145oG {
    public static final String OooOo = "ViewDragHelper";
    public static final int OooOoO = 0;
    public static final int OooOoO0 = -1;
    public static final int OooOoOO = 1;
    public static final int OooOoo = 1;
    public static final int OooOoo0 = 2;
    public static final int OooOooO = 2;
    public static final int OooOooo = 4;
    public static final int Oooo0 = 2;
    public static final int Oooo000 = 8;
    public static final int Oooo00O = 15;
    public static final int Oooo00o = 1;
    public static final int Oooo0O0 = 3;
    public static final int Oooo0OO = 20;
    public static final int Oooo0o = 600;
    public static final int Oooo0o0 = 256;
    public static final Interpolator Oooo0oO = new OooO00o();
    public int[] OooO;
    public int OooO00o;
    public int OooO0O0;
    public float[] OooO0Oo;
    public float[] OooO0o;
    public float[] OooO0o0;
    public float[] OooO0oO;
    public int[] OooO0oo;
    public int[] OooOO0;
    public int OooOO0O;
    public VelocityTracker OooOO0o;
    public float OooOOO;
    public float OooOOO0;
    public int OooOOOO;
    public final int OooOOOo;
    public OverScroller OooOOo;
    public int OooOOo0;
    public final OooO0OO OooOOoo;
    public boolean OooOo0;
    public View OooOo00;
    public final ViewGroup OooOo0O;
    public int OooO0OO = -1;
    public final Runnable OooOo0o = new OooO0O0();

    /* JADX INFO: renamed from: com.ninja.engine.oG$OooO00o */
    public class OooO00o implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oG$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3145oG.this.OoooO0(0);
        }
    }

    public C3145oG(@InterfaceC1485da Context context, @InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da OooO0OO oooO0OO) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (oooO0OO == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.OooOo0O = viewGroup;
        this.OooOOoo = oooO0OO;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.OooOOOo = i;
        this.OooOOOO = i;
        this.OooO0O0 = viewConfiguration.getScaledTouchSlop();
        this.OooOOO0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.OooOOO = viewConfiguration.getScaledMinimumFlingVelocity();
        this.OooOOo = new OverScroller(context, Oooo0oO);
    }

    public static C3145oG OooOOOo(@InterfaceC1485da ViewGroup viewGroup, float f, @InterfaceC1485da OooO0OO oooO0OO) {
        C3145oG c3145oGOooOOo0 = OooOOo0(viewGroup, oooO0OO);
        c3145oGOooOOo0.OooO0O0 = (int) (c3145oGOooOOo0.OooO0O0 * (1.0f / f));
        return c3145oGOooOOo0;
    }

    public static C3145oG OooOOo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da OooO0OO oooO0OO) {
        return new C3145oG(viewGroup.getContext(), viewGroup, oooO0OO);
    }

    public final float OooO(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        if (fAbs > f3) {
            return f > 0.0f ? f3 : -f3;
        }
        return f;
    }

    public void OooO00o() {
        OooO0OO();
        if (this.OooO00o == 2) {
            int currX = this.OooOOo.getCurrX();
            int currY = this.OooOOo.getCurrY();
            this.OooOOo.abortAnimation();
            int currX2 = this.OooOOo.getCurrX();
            int currY2 = this.OooOOo.getCurrY();
            this.OooOOoo.OooOO0O(this.OooOo00, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        OoooO0(0);
    }

    public boolean OooO0O0(@InterfaceC1485da View view, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && OooO0O0(childAt, true, i, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && (view.canScrollHorizontally(-i) || view.canScrollVertically(-i2));
    }

    public void OooO0OO() {
        this.OooO0OO = -1;
        OooOO0O();
        VelocityTracker velocityTracker = this.OooOO0o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.OooOO0o = null;
        }
    }

    public void OooO0Oo(@InterfaceC1485da View view, int i) {
        if (view.getParent() == this.OooOo0O) {
            this.OooOo00 = view;
            this.OooO0OO = i;
            this.OooOOoo.OooO(view, i);
            OoooO0(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.OooOo0O + C5333v7.OooO0Oo);
    }

    public boolean OooO0o(int i) {
        int length = this.OooO0Oo.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (OooO0oO(i, i2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooO0o0(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.OooO0oo[i] & i2) != i2 || (this.OooOOo0 & i2) == 0 || (this.OooOO0[i] & i2) == i2 || (this.OooO[i] & i2) == i2) {
            return false;
        }
        int i3 = this.OooO0O0;
        if (fAbs <= i3 && fAbs2 <= i3) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.OooOOoo.OooO0oO(i2)) {
            return (this.OooO[i] & i2) == 0 && fAbs > ((float) this.OooO0O0);
        }
        int[] iArr = this.OooOO0;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    public boolean OooO0oO(int i, int i2) {
        if (!Oooo0O0(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.OooO0o[i2] - this.OooO0Oo[i2];
        float f2 = this.OooO0oO[i2] - this.OooO0o0[i2];
        if (z && z2) {
            float f3 = (f * f) + (f2 * f2);
            int i3 = this.OooO0O0;
            return f3 > ((float) (i3 * i3));
        }
        if (z) {
            return Math.abs(f) > ((float) this.OooO0O0);
        }
        return z2 && Math.abs(f2) > ((float) this.OooO0O0);
    }

    public final boolean OooO0oo(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.OooOOoo.OooO0Oo(view) > 0;
        boolean z2 = this.OooOOoo.OooO0o0(view) > 0;
        if (z && z2) {
            float f3 = (f * f) + (f2 * f2);
            int i = this.OooO0O0;
            return f3 > ((float) (i * i));
        }
        if (z) {
            return Math.abs(f) > ((float) this.OooO0O0);
        }
        return z2 && Math.abs(f2) > ((float) this.OooO0O0);
    }

    public final int OooOO0(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        if (iAbs > i3) {
            return i > 0 ? i3 : -i3;
        }
        return i;
    }

    public final void OooOO0O() {
        float[] fArr = this.OooO0Oo;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.OooO0o0, 0.0f);
        Arrays.fill(this.OooO0o, 0.0f);
        Arrays.fill(this.OooO0oO, 0.0f);
        Arrays.fill(this.OooO0oo, 0);
        Arrays.fill(this.OooO, 0);
        Arrays.fill(this.OooOO0, 0);
        this.OooOO0O = 0;
    }

    public final void OooOO0o(int i) {
        if (this.OooO0Oo == null || !Oooo0O0(i)) {
            return;
        }
        this.OooO0Oo[i] = 0.0f;
        this.OooO0o0[i] = 0.0f;
        this.OooO0o[i] = 0.0f;
        this.OooO0oO[i] = 0.0f;
        this.OooO0oo[i] = 0;
        this.OooO[i] = 0;
        this.OooOO0[i] = 0;
        this.OooOO0O = (~(1 << i)) & this.OooOO0O;
    }

    public final int OooOOO(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int iOooOO0 = OooOO0(i3, (int) this.OooOOO, (int) this.OooOOO0);
        int iOooOO1 = OooOO0(i4, (int) this.OooOOO, (int) this.OooOOO0);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iOooOO0);
        int iAbs4 = Math.abs(iOooOO1);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iOooOO0 != 0) {
            f = iAbs3;
            f2 = i5;
        } else {
            f = iAbs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (iOooOO1 != 0) {
            f3 = iAbs4;
            f4 = i5;
        } else {
            f3 = iAbs2;
            f4 = i6;
        }
        return (int) ((OooOOO0(i, iOooOO0, this.OooOOoo.OooO0Oo(view)) * f5) + (OooOOO0(i2, iOooOO1, this.OooOOoo.OooO0o0(view)) * (f3 / f4)));
    }

    public final int OooOOO0(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.OooOo0O.getWidth();
        float f = width / 2;
        float fOooOOoo = f + (OooOOoo(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fOooOOoo / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    public boolean OooOOOO(boolean z) {
        if (this.OooO00o == 2) {
            boolean zComputeScrollOffset = this.OooOOo.computeScrollOffset();
            int currX = this.OooOOo.getCurrX();
            int currY = this.OooOOo.getCurrY();
            int left = currX - this.OooOo00.getLeft();
            int top = currY - this.OooOo00.getTop();
            if (left != 0) {
                C1864jG.o0000oO0(this.OooOo00, left);
            }
            if (top != 0) {
                C1864jG.o0000oOO(this.OooOo00, top);
            }
            if (left != 0 || top != 0) {
                this.OooOOoo.OooOO0O(this.OooOo00, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.OooOOo.getFinalX() && currY == this.OooOOo.getFinalY()) {
                this.OooOOo.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.OooOo0O.post(this.OooOo0o);
                } else {
                    OoooO0(0);
                }
            }
        }
        return this.OooO00o == 2;
    }

    public final void OooOOo(float f, float f2) {
        this.OooOo0 = true;
        this.OooOOoo.OooOO0o(this.OooOo00, f, f2);
        this.OooOo0 = false;
        if (this.OooO00o == 1) {
            OoooO0(0);
        }
    }

    public final float OooOOoo(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public final boolean OooOo(int i, int i2, int i3, int i4) {
        int left = this.OooOo00.getLeft();
        int top = this.OooOo00.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.OooOOo.abortAnimation();
            OoooO0(0);
            return false;
        }
        this.OooOOo.startScroll(left, top, i5, i6, OooOOO(this.OooOo00, i5, i6, i3, i4));
        OoooO0(2);
        return true;
    }

    public final void OooOo0(int i) {
        float[] fArr = this.OooO0Oo;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.OooO0o0;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.OooO0o;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.OooO0oO;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.OooO0oo;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.OooO;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.OooOO0;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.OooO0Oo = fArr2;
            this.OooO0o0 = fArr3;
            this.OooO0o = fArr4;
            this.OooO0oO = fArr5;
            this.OooO0oo = iArr;
            this.OooO = iArr2;
            this.OooOO0 = iArr3;
        }
    }

    public final void OooOo00(int i, int i2, int i3, int i4) {
        int left = this.OooOo00.getLeft();
        int top = this.OooOo00.getTop();
        if (i3 != 0) {
            i = this.OooOOoo.OooO00o(this.OooOo00, i, i3);
            C1864jG.o0000oO0(this.OooOo00, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.OooOOoo.OooO0O0(this.OooOo00, i2, i4);
            C1864jG.o0000oOO(this.OooOo00, i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.OooOOoo.OooOO0O(this.OooOo00, i5, i6, i5 - left, i6 - top);
    }

    @InterfaceC0711Ka
    public View OooOo0O(int i, int i2) {
        for (int childCount = this.OooOo0O.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.OooOo0O.getChildAt(this.OooOOoo.OooO0OO(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void OooOo0o(int i, int i2, int i3, int i4) {
        if (!this.OooOo0) {
            throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
        }
        this.OooOOo.fling(this.OooOo00.getLeft(), this.OooOo00.getTop(), (int) this.OooOO0o.getXVelocity(this.OooO0OO), (int) this.OooOO0o.getYVelocity(this.OooO0OO), i, i3, i2, i4);
        OoooO0(2);
    }

    @InterfaceC0711Ka
    public View OooOoO() {
        return this.OooOo00;
    }

    public int OooOoO0() {
        return this.OooO0OO;
    }

    @InterfaceC5553yi
    public int OooOoOO() {
        return this.OooOOOo;
    }

    public final int OooOoo(int i, int i2) {
        int i3 = i < this.OooOo0O.getLeft() + this.OooOOOO ? 1 : 0;
        if (i2 < this.OooOo0O.getTop() + this.OooOOOO) {
            i3 |= 4;
        }
        if (i > this.OooOo0O.getRight() - this.OooOOOO) {
            i3 |= 2;
        }
        return i2 > this.OooOo0O.getBottom() - this.OooOOOO ? i3 | 8 : i3;
    }

    @InterfaceC5553yi
    public int OooOoo0() {
        return this.OooOOOO;
    }

    public float OooOooO() {
        return this.OooOOO;
    }

    @InterfaceC5553yi
    public int OooOooo() {
        return this.OooO0O0;
    }

    public final void Oooo(float f, float f2, int i) {
        OooOo0(i);
        float[] fArr = this.OooO0Oo;
        this.OooO0o[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.OooO0o0;
        this.OooO0oO[i] = f2;
        fArr2[i] = f2;
        this.OooO0oo[i] = OooOoo((int) f, (int) f2);
        this.OooOO0O |= 1 << i;
    }

    public boolean Oooo0(int i, int i2) {
        return Oooo0O0(i2) && (i & this.OooO0oo[i2]) != 0;
    }

    public int Oooo000() {
        return this.OooO00o;
    }

    public boolean Oooo00O(int i, int i2) {
        return Oooo0o0(this.OooOo00, i, i2);
    }

    public boolean Oooo00o(int i) {
        int length = this.OooO0oo.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (Oooo0(i, i2)) {
                return true;
            }
        }
        return false;
    }

    public boolean Oooo0O0(int i) {
        return ((1 << i) & this.OooOO0O) != 0;
    }

    public final boolean Oooo0OO(int i) {
        if (Oooo0O0(i)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Ignoring pointerId=");
        sb.append(i);
        sb.append(" because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public void Oooo0o(@InterfaceC1485da MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            OooO0OO();
        }
        if (this.OooOO0o == null) {
            this.OooOO0o = VelocityTracker.obtain();
        }
        this.OooOO0o.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewOooOo0O = OooOo0O((int) x, (int) y);
            Oooo(x, y, pointerId);
            OoooOo0(viewOooOo0O, pointerId);
            int i3 = this.OooO0oo[pointerId];
            int i4 = this.OooOOo0;
            if ((i3 & i4) != 0) {
                this.OooOOoo.OooO0oo(i3 & i4, pointerId);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.OooO00o != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (Oooo0OO(pointerId2)) {
                            float x2 = motionEvent.getX(i2);
                            float y2 = motionEvent.getY(i2);
                            float f = x2 - this.OooO0Oo[pointerId2];
                            float f2 = y2 - this.OooO0o0[pointerId2];
                            Oooo0oo(f, f2, pointerId2);
                            if (this.OooO00o != 1) {
                                View viewOooOo0O2 = OooOo0O((int) x2, (int) y2);
                                if (OooO0oo(viewOooOo0O2, f, f2) && OoooOo0(viewOooOo0O2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i2++;
                    }
                } else {
                    if (!Oooo0OO(this.OooO0OO)) {
                        return;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.OooO0OO);
                    float x3 = motionEvent.getX(iFindPointerIndex);
                    float y3 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.OooO0o;
                    int i5 = this.OooO0OO;
                    int i6 = (int) (x3 - fArr[i5]);
                    int i7 = (int) (y3 - this.OooO0oO[i5]);
                    OooOo00(this.OooOo00.getLeft() + i6, this.OooOo00.getTop() + i7, i6, i7);
                }
                OoooO00(motionEvent);
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x4 = motionEvent.getX(actionIndex);
                    float y4 = motionEvent.getY(actionIndex);
                    Oooo(x4, y4, pointerId3);
                    if (this.OooO00o != 0) {
                        if (Oooo00O((int) x4, (int) y4)) {
                            OoooOo0(this.OooOo00, pointerId3);
                            return;
                        }
                        return;
                    } else {
                        OoooOo0(OooOo0O((int) x4, (int) y4), pointerId3);
                        int i8 = this.OooO0oo[pointerId3];
                        int i9 = this.OooOOo0;
                        if ((i8 & i9) != 0) {
                            this.OooOOoo.OooO0oo(i8 & i9, pointerId3);
                            return;
                        }
                        return;
                    }
                }
                if (actionMasked != 6) {
                    return;
                }
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.OooO00o == 1 && pointerId4 == this.OooO0OO) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 >= pointerCount2) {
                            i = -1;
                            break;
                        }
                        int pointerId5 = motionEvent.getPointerId(i2);
                        if (pointerId5 != this.OooO0OO) {
                            View viewOooOo0O3 = OooOo0O((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                            View view = this.OooOo00;
                            if (viewOooOo0O3 == view && OoooOo0(view, pointerId5)) {
                                i = this.OooO0OO;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (i == -1) {
                        Oooo0oO();
                    }
                }
                OooOO0o(pointerId4);
                return;
            }
            if (this.OooO00o == 1) {
                OooOOo(0.0f, 0.0f);
            }
        } else if (this.OooO00o == 1) {
            Oooo0oO();
        }
        OooO0OO();
    }

    public boolean Oooo0o0(@InterfaceC0711Ka View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    public final void Oooo0oO() {
        this.OooOO0o.computeCurrentVelocity(1000, this.OooOOO0);
        OooOOo(OooO(this.OooOO0o.getXVelocity(this.OooO0OO), this.OooOOO, this.OooOOO0), OooO(this.OooOO0o.getYVelocity(this.OooO0OO), this.OooOOO, this.OooOOO0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.ninja.engine.oG$OooO0OO] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void Oooo0oo(float f, float f2, int i) {
        boolean zOooO0o0 = OooO0o0(f, f2, i, 1);
        ?? r0 = zOooO0o0;
        if (OooO0o0(f2, f, i, 4)) {
            r0 = (zOooO0o0 ? 1 : 0) | 4;
        }
        ?? r1 = r0;
        if (OooO0o0(f, f2, i, 2)) {
            r1 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r2 = r1;
        if (OooO0o0(f2, f, i, 8)) {
            r2 = (r1 == true ? 1 : 0) | 8;
        }
        if (r2 != 0) {
            int[] iArr = this.OooO;
            iArr[i] = (iArr[i] | r2) == true ? 1 : 0;
            this.OooOOoo.OooO0o(r2, i);
        }
    }

    public void OoooO(int i) {
        this.OooOOo0 = i;
    }

    public void OoooO0(int i) {
        this.OooOo0O.removeCallbacks(this.OooOo0o);
        if (this.OooO00o != i) {
            this.OooO00o = i;
            this.OooOOoo.OooOO0(i);
            if (this.OooO00o == 0) {
                this.OooOo00 = null;
            }
        }
    }

    public final void OoooO00(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (Oooo0OO(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.OooO0o[pointerId] = x;
                this.OooO0oO[pointerId] = y;
            }
        }
    }

    public void OoooO0O(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        this.OooOOOO = i;
    }

    public void OoooOO0(float f) {
        this.OooOOO = f;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    public boolean OoooOOO(@InterfaceC1485da MotionEvent motionEvent) {
        boolean z;
        View viewOooOo0O;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            OooO0OO();
        }
        if (this.OooOO0o == null) {
            this.OooOO0o = VelocityTracker.obtain();
        }
        this.OooOO0o.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                OooO0OO();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    OooO0OO();
                } else if (actionMasked == 5) {
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    float x = motionEvent.getX(actionIndex);
                    float y = motionEvent.getY(actionIndex);
                    Oooo(x, y, pointerId);
                    int i = this.OooO00o;
                    if (i == 0) {
                        int i2 = this.OooO0oo[pointerId];
                        int i3 = this.OooOOo0;
                        if ((i2 & i3) != 0) {
                            this.OooOOoo.OooO0oo(i2 & i3, pointerId);
                        }
                    } else if (i == 2 && (viewOooOo0O = OooOo0O((int) x, (int) y)) == this.OooOo00) {
                        OoooOo0(viewOooOo0O, pointerId);
                    }
                } else if (actionMasked == 6) {
                    OooOO0o(motionEvent.getPointerId(actionIndex));
                }
            } else if (this.OooO0Oo != null && this.OooO0o0 != null) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    int pointerId2 = motionEvent.getPointerId(i4);
                    if (Oooo0OO(pointerId2)) {
                        float x2 = motionEvent.getX(i4);
                        float y2 = motionEvent.getY(i4);
                        float f = x2 - this.OooO0Oo[pointerId2];
                        float f2 = y2 - this.OooO0o0[pointerId2];
                        View viewOooOo0O2 = OooOo0O((int) x2, (int) y2);
                        boolean z2 = viewOooOo0O2 != null && OooO0oo(viewOooOo0O2, f, f2);
                        if (!z2) {
                            Oooo0oo(f, f2, pointerId2);
                            if (this.OooO00o != 1) {
                                break;
                            }
                        } else {
                            int left = viewOooOo0O2.getLeft();
                            int i5 = (int) f;
                            int iOooO00o = this.OooOOoo.OooO00o(viewOooOo0O2, left + i5, i5);
                            int top = viewOooOo0O2.getTop();
                            int i6 = (int) f2;
                            int iOooO0O0 = this.OooOOoo.OooO0O0(viewOooOo0O2, top + i6, i6);
                            int iOooO0Oo = this.OooOOoo.OooO0Oo(viewOooOo0O2);
                            int iOooO0o0 = this.OooOOoo.OooO0o0(viewOooOo0O2);
                            if ((iOooO0Oo == 0 || (iOooO0Oo > 0 && iOooO00o == left)) && (iOooO0o0 == 0 || (iOooO0o0 > 0 && iOooO0O0 == top))) {
                                break;
                            }
                            Oooo0oo(f, f2, pointerId2);
                            if (this.OooO00o != 1 || (z2 && OoooOo0(viewOooOo0O2, pointerId2))) {
                                break;
                            }
                        }
                    }
                }
                OoooO00(motionEvent);
            }
            z = false;
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            z = false;
            int pointerId3 = motionEvent.getPointerId(0);
            Oooo(x3, y3, pointerId3);
            View viewOooOo0O3 = OooOo0O((int) x3, (int) y3);
            if (viewOooOo0O3 == this.OooOo00 && this.OooO00o == 2) {
                OoooOo0(viewOooOo0O3, pointerId3);
            }
            int i7 = this.OooO0oo[pointerId3];
            int i8 = this.OooOOo0;
            if ((i7 & i8) != 0) {
                this.OooOOoo.OooO0oo(i7 & i8, pointerId3);
            }
        }
        if (this.OooO00o == 1) {
            return true;
        }
        return z;
    }

    public boolean OoooOOo(@InterfaceC1485da View view, int i, int i2) {
        this.OooOo00 = view;
        this.OooO0OO = -1;
        boolean zOooOo = OooOo(i, i2, 0, 0);
        if (!zOooOo && this.OooO00o == 0 && this.OooOo00 != null) {
            this.OooOo00 = null;
        }
        return zOooOo;
    }

    public boolean OoooOo0(View view, int i) {
        if (view == this.OooOo00 && this.OooO0OO == i) {
            return true;
        }
        if (view == null || !this.OooOOoo.OooOOO0(view, i)) {
            return false;
        }
        this.OooO0OO = i;
        OooO0Oo(view, i);
        return true;
    }

    public boolean o000oOoO(int i, int i2) {
        if (this.OooOo0) {
            return OooOo(i, i2, (int) this.OooOO0o.getXVelocity(this.OooO0OO), (int) this.OooOO0o.getYVelocity(this.OooO0OO));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX INFO: renamed from: com.ninja.engine.oG$OooO0OO */
    public static abstract class OooO0OO {
        public int OooO00o(@InterfaceC1485da View view, int i, int i2) {
            return 0;
        }

        public int OooO0O0(@InterfaceC1485da View view, int i, int i2) {
            return 0;
        }

        public int OooO0Oo(@InterfaceC1485da View view) {
            return 0;
        }

        public int OooO0o0(@InterfaceC1485da View view) {
            return 0;
        }

        public boolean OooO0oO(int i) {
            return false;
        }

        public abstract boolean OooOOO0(@InterfaceC1485da View view, int i);

        public int OooO0OO(int i) {
            return i;
        }

        public void OooOO0(int i) {
        }

        public void OooO(@InterfaceC1485da View view, int i) {
        }

        public void OooO0o(int i, int i2) {
        }

        public void OooO0oo(int i, int i2) {
        }

        public void OooOO0o(@InterfaceC1485da View view, float f, float f2) {
        }

        public void OooOO0O(@InterfaceC1485da View view, int i, int i2, @InterfaceC5553yi int i3, @InterfaceC5553yi int i4) {
        }
    }
}
