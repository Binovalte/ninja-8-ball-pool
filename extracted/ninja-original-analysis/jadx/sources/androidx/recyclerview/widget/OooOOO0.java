package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import com.ninja.engine.C0596Gj;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C4289oo0Ooo0o;
import com.ninja.engine.C4881ooooOOOO;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC4882ooooOOOo;
import com.ninja.engine.PH;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class OooOOO0 extends RecyclerView.OooOOOO implements RecyclerView.InterfaceC0319OooOOo {
    public static final int OooOooo = 1;
    public static final int Oooo = 8;
    public static final int Oooo0 = 16;
    public static final int Oooo000 = 2;
    public static final int Oooo00O = 4;
    public static final int Oooo00o = 8;
    public static final int Oooo0O0 = 32;
    public static final int Oooo0OO = 0;
    public static final int Oooo0o = 2;
    public static final int Oooo0o0 = 1;
    public static final int Oooo0oO = 2;
    public static final int Oooo0oo = 4;
    public static final int OoooO = 8;
    public static final boolean OoooO0 = false;
    public static final String OoooO00 = "ItemTouchHelper";
    public static final int OoooO0O = -1;
    public static final int OoooOO0 = 255;
    public static final int OoooOOO = 16711680;
    public static final int OoooOOo = 1000;
    public static final int o000oOoO = 65280;
    public float OooO;
    public float OooO0Oo;
    public float OooO0o;
    public float OooO0o0;
    public float OooO0oO;
    public float OooO0oo;
    public float OooOO0;
    public float OooOO0O;

    @InterfaceC1485da
    public OooO0o OooOOO0;
    public int OooOOOO;
    public RecyclerView OooOOo;
    public int OooOOo0;
    public List<RecyclerView.AbstractC0333Oooo00o> OooOo0;
    public VelocityTracker OooOo00;
    public List<Integer> OooOo0O;
    public C4289oo0Ooo0o OooOoO;
    public C0294OooO0oO OooOoOO;
    public Rect OooOoo;
    public long OooOooO;
    public final List<View> OooO00o = new ArrayList();
    public final float[] OooO0O0 = new float[2];
    public RecyclerView.AbstractC0333Oooo00o OooO0OO = null;
    public int OooOO0o = -1;
    public int OooOOO = 0;

    @PH
    public List<C0295OooO0oo> OooOOOo = new ArrayList();
    public final Runnable OooOOoo = new OooO00o();
    public RecyclerView.OooOO0O OooOo0o = null;
    public View OooOo = null;
    public int OooOoO0 = -1;
    public final RecyclerView.OooOo00 OooOoo0 = new OooO0O0();

    public static abstract class OooO extends OooO0o {
        public int OooO;
        public int OooOO0;

        public OooO(int i, int i2) {
            this.OooO = i2;
            this.OooOO0 = i;
        }

        @Override // androidx.recyclerview.widget.OooOOO0.OooO0o
        public int OooOO0o(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return OooO0o.OooOo0O(OooOooo(recyclerView, abstractC0333Oooo00o), Oooo000(recyclerView, abstractC0333Oooo00o));
        }

        public int OooOooo(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return this.OooOO0;
        }

        public int Oooo000(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return this.OooO;
        }

        public void Oooo00O(int i) {
            this.OooOO0 = i;
        }

        public void Oooo00o(int i) {
            this.OooO = i;
        }
    }

    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOOO0 oooOOO0 = OooOOO0.this;
            if (oooOOO0.OooO0OO == null || !oooOOO0.OooOooo()) {
                return;
            }
            OooOOO0 oooOOO1 = OooOOO0.this;
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o = oooOOO1.OooO0OO;
            if (abstractC0333Oooo00o != null) {
                oooOOO1.OooOoO(abstractC0333Oooo00o);
            }
            OooOOO0 oooOOO2 = OooOOO0.this;
            oooOOO2.OooOOo.removeCallbacks(oooOOO2.OooOOoo);
            C1864jG.o000O00O(OooOOO0.this.OooOOo, this);
        }
    }

    public class OooO0O0 implements RecyclerView.OooOo00 {
        public OooO0O0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
        public void OooO00o(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da MotionEvent motionEvent) {
            OooOOO0.this.OooOoO.OooO0O0(motionEvent);
            VelocityTracker velocityTracker = OooOOO0.this.OooOo00;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (OooOOO0.this.OooOO0o == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(OooOOO0.this.OooOO0o);
            if (iFindPointerIndex >= 0) {
                OooOOO0.this.OooOOOO(actionMasked, motionEvent, iFindPointerIndex);
            }
            OooOOO0 oooOOO0 = OooOOO0.this;
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o = oooOOO0.OooO0OO;
            if (abstractC0333Oooo00o == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        oooOOO0.Oooo0o(motionEvent, oooOOO0.OooOOOO, iFindPointerIndex);
                        OooOOO0.this.OooOoO(abstractC0333Oooo00o);
                        OooOOO0 oooOOO1 = OooOOO0.this;
                        oooOOO1.OooOOo.removeCallbacks(oooOOO1.OooOOoo);
                        OooOOO0.this.OooOOoo.run();
                        OooOOO0.this.OooOOo.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    OooOOO0 oooOOO2 = OooOOO0.this;
                    if (pointerId == oooOOO2.OooOO0o) {
                        oooOOO2.OooOO0o = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        OooOOO0 oooOOO3 = OooOOO0.this;
                        oooOOO3.Oooo0o(motionEvent, oooOOO3.OooOOOO, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = oooOOO0.OooOo00;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            OooOOO0.this.Oooo000(null, 0);
            OooOOO0.this.OooOO0o = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
        public boolean OooO0OO(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da MotionEvent motionEvent) {
            int iFindPointerIndex;
            C0295OooO0oo c0295OooO0ooOooOOoo;
            OooOOO0.this.OooOoO.OooO0O0(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                OooOOO0.this.OooOO0o = motionEvent.getPointerId(0);
                OooOOO0.this.OooO0Oo = motionEvent.getX();
                OooOOO0.this.OooO0o0 = motionEvent.getY();
                OooOOO0.this.OooOoOO();
                OooOOO0 oooOOO0 = OooOOO0.this;
                if (oooOOO0.OooO0OO == null && (c0295OooO0ooOooOOoo = oooOOO0.OooOOoo(motionEvent)) != null) {
                    OooOOO0 oooOOO1 = OooOOO0.this;
                    oooOOO1.OooO0Oo -= c0295OooO0ooOooOOoo.OooOO0;
                    oooOOO1.OooO0o0 -= c0295OooO0ooOooOOoo.OooOO0O;
                    oooOOO1.OooOOo(c0295OooO0ooOooOOoo.OooO0o0, true);
                    if (OooOOO0.this.OooO00o.remove(c0295OooO0ooOooOOoo.OooO0o0.OooO00o)) {
                        OooOOO0 oooOOO2 = OooOOO0.this;
                        oooOOO2.OooOOO0.OooO0OO(oooOOO2.OooOOo, c0295OooO0ooOooOOoo.OooO0o0);
                    }
                    OooOOO0.this.Oooo000(c0295OooO0ooOooOOoo.OooO0o0, c0295OooO0ooOooOOoo.OooO0o);
                    OooOOO0 oooOOO3 = OooOOO0.this;
                    oooOOO3.Oooo0o(motionEvent, oooOOO3.OooOOOO, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                OooOOO0 oooOOO4 = OooOOO0.this;
                oooOOO4.OooOO0o = -1;
                oooOOO4.Oooo000(null, 0);
            } else {
                int i = OooOOO0.this.OooOO0o;
                if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    OooOOO0.this.OooOOOO(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = OooOOO0.this.OooOo00;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return OooOOO0.this.OooO0OO != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
        public void OooO0o0(boolean z) {
            if (z) {
                OooOOO0.this.Oooo000(null, 0);
            }
        }
    }

    public class OooO0OO extends C0295OooO0oo {
        public final /* synthetic */ int OooOOOO;
        public final /* synthetic */ RecyclerView.AbstractC0333Oooo00o OooOOOo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i, int i2, float f, float f2, float f3, float f4, int i3, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2) {
            super(abstractC0333Oooo00o, i, i2, f, f2, f3, f4);
            this.OooOOOO = i3;
            this.OooOOOo = abstractC0333Oooo00o2;
        }

        @Override // androidx.recyclerview.widget.OooOOO0.C0295OooO0oo, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.OooOO0o) {
                return;
            }
            if (this.OooOOOO <= 0) {
                OooOOO0 oooOOO0 = OooOOO0.this;
                oooOOO0.OooOOO0.OooO0OO(oooOOO0.OooOOo, this.OooOOOo);
            } else {
                OooOOO0.this.OooO00o.add(this.OooOOOo.OooO00o);
                this.OooO = true;
                int i = this.OooOOOO;
                if (i > 0) {
                    OooOOO0.this.OooOoo0(this, i);
                }
            }
            OooOOO0 oooOOO1 = OooOOO0.this;
            View view = oooOOO1.OooOo;
            View view2 = this.OooOOOo.OooO00o;
            if (view == view2) {
                oooOOO1.OooOooO(view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOO0$OooO0Oo, reason: case insensitive filesystem */
    public class RunnableC0292OooO0Oo implements Runnable {
        public final /* synthetic */ C0295OooO0oo OooOOoo;
        public final /* synthetic */ int OooOo00;

        public RunnableC0292OooO0Oo(C0295OooO0oo c0295OooO0oo, int i) {
            this.OooOOoo = c0295OooO0oo;
            this.OooOo00 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = OooOOO0.this.OooOOo;
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            C0295OooO0oo c0295OooO0oo = this.OooOOoo;
            if (c0295OooO0oo.OooOO0o || c0295OooO0oo.OooO0o0.OooOO0() == -1) {
                return;
            }
            RecyclerView.OooOOO0 itemAnimator = OooOOO0.this.OooOOo.getItemAnimator();
            if ((itemAnimator == null || !itemAnimator.OooOOo(null)) && !OooOOO0.this.OooOo()) {
                OooOOO0.this.OooOOO0.OooOooO(this.OooOOoo.OooO0o0, this.OooOo00);
            } else {
                OooOOO0.this.OooOOo.post(this);
            }
        }
    }

    public static abstract class OooO0o {
        public static final int OooO0O0 = 200;
        public static final int OooO0OO = 250;
        public static final int OooO0Oo = 3158064;
        public static final int OooO0o0 = 789516;
        public static final long OooO0oo = 2000;
        public int OooO00o = -1;
        public static final Interpolator OooO0o = new OooO00o();
        public static final Interpolator OooO0oO = new OooO0O0();

        public class OooO00o implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        }

        public class OooO0O0 implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        }

        @InterfaceC1485da
        public static InterfaceC4882ooooOOOo OooO() {
            return C4881ooooOOOO.OooO00o;
        }

        public static int OooO0o0(int i, int i2) {
            int i3;
            int i4 = i & OooO0o0;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i6 = i4 << 1;
                i5 |= (-789517) & i6;
                i3 = (i6 & OooO0o0) << 2;
            }
            return i5 | i3;
        }

        public static int OooOo0(int i, int i2) {
            return i2 << (i * 8);
        }

        public static int OooOo0O(int i, int i2) {
            return OooOo0(2, i) | OooOo0(1, i2) | OooOo0(0, i2 | i);
        }

        public boolean OooO00o(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2) {
            return true;
        }

        @SuppressLint({"UnknownNullness"})
        public RecyclerView.AbstractC0333Oooo00o OooO0O0(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da List<RecyclerView.AbstractC0333Oooo00o> list, int i, int i2) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = i + abstractC0333Oooo00o.OooO00o.getWidth();
            int height = i2 + abstractC0333Oooo00o.OooO00o.getHeight();
            int left2 = i - abstractC0333Oooo00o.OooO00o.getLeft();
            int top2 = i2 - abstractC0333Oooo00o.OooO00o.getTop();
            int size = list.size();
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o3 = list.get(i4);
                if (left2 > 0 && (right = abstractC0333Oooo00o3.OooO00o.getRight() - width) < 0 && abstractC0333Oooo00o3.OooO00o.getRight() > abstractC0333Oooo00o.OooO00o.getRight() && (iAbs4 = Math.abs(right)) > i3) {
                    abstractC0333Oooo00o2 = abstractC0333Oooo00o3;
                    i3 = iAbs4;
                }
                if (left2 < 0 && (left = abstractC0333Oooo00o3.OooO00o.getLeft() - i) > 0 && abstractC0333Oooo00o3.OooO00o.getLeft() < abstractC0333Oooo00o.OooO00o.getLeft() && (iAbs3 = Math.abs(left)) > i3) {
                    abstractC0333Oooo00o2 = abstractC0333Oooo00o3;
                    i3 = iAbs3;
                }
                if (top2 < 0 && (top = abstractC0333Oooo00o3.OooO00o.getTop() - i2) > 0 && abstractC0333Oooo00o3.OooO00o.getTop() < abstractC0333Oooo00o.OooO00o.getTop() && (iAbs2 = Math.abs(top)) > i3) {
                    abstractC0333Oooo00o2 = abstractC0333Oooo00o3;
                    i3 = iAbs2;
                }
                if (top2 > 0 && (bottom = abstractC0333Oooo00o3.OooO00o.getBottom() - height) < 0 && abstractC0333Oooo00o3.OooO00o.getBottom() > abstractC0333Oooo00o.OooO00o.getBottom() && (iAbs = Math.abs(bottom)) > i3) {
                    abstractC0333Oooo00o2 = abstractC0333Oooo00o3;
                    i3 = iAbs;
                }
            }
            return abstractC0333Oooo00o2;
        }

        public void OooO0OO(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            C4881ooooOOOO.OooO00o.OooO00o(abstractC0333Oooo00o.OooO00o);
        }

        public int OooO0Oo(int i, int i2) {
            int i3;
            int i4 = i & OooO0Oo;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & OooO0Oo) >> 2;
            }
            return i5 | i3;
        }

        public final int OooO0o(RecyclerView recyclerView, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return OooO0Oo(OooOO0o(recyclerView, abstractC0333Oooo00o), C1864jG.Ooooo0o(recyclerView));
        }

        public long OooO0oO(@InterfaceC1485da RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.OooOOO0 itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            return i == 8 ? itemAnimator.OooOOOO() : itemAnimator.OooOOOo();
        }

        public int OooO0oo() {
            return 0;
        }

        public final int OooOO0(RecyclerView recyclerView) {
            if (this.OooO00o == -1) {
                this.OooO00o = recyclerView.getResources().getDimensionPixelSize(C0596Gj.OooO0O0.OooO0Oo);
            }
            return this.OooO00o;
        }

        public float OooOO0O(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return 0.5f;
        }

        public abstract int OooOO0o(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o);

        public float OooOOO(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return 0.5f;
        }

        public float OooOOO0(float f) {
            return f;
        }

        public float OooOOOO(float f) {
            return f;
        }

        public boolean OooOOOo(RecyclerView recyclerView, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return (OooO0o(recyclerView, abstractC0333Oooo00o) & OooOOO0.OoooOOO) != 0;
        }

        public int OooOOo(@InterfaceC1485da RecyclerView recyclerView, int i, int i2, int i3, long j) {
            int iSignum = (int) (((int) (((int) Math.signum(i2)) * OooOO0(recyclerView) * OooO0oO.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)))) * OooO0o.getInterpolation(j <= 2000 ? j / 2000.0f : 1.0f));
            if (iSignum == 0) {
                return i2 > 0 ? 1 : -1;
            }
            return iSignum;
        }

        public boolean OooOOo0(RecyclerView recyclerView, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return (OooO0o(recyclerView, abstractC0333Oooo00o) & 65280) != 0;
        }

        public boolean OooOOoo() {
            return true;
        }

        public void OooOo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @SuppressLint({"UnknownNullness"}) RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, float f, float f2, int i, boolean z) {
            C4881ooooOOOO.OooO00o.OooO0OO(canvas, recyclerView, abstractC0333Oooo00o.OooO00o, f, f2, i, z);
        }

        public boolean OooOo00() {
            return true;
        }

        public void OooOo0o(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, float f, float f2, int i, boolean z) {
            C4881ooooOOOO.OooO00o.OooO0Oo(canvas, recyclerView, abstractC0333Oooo00o.OooO00o, f, f2, i, z);
        }

        public void OooOoO(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, List<C0295OooO0oo> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                C0295OooO0oo c0295OooO0oo = list.get(i2);
                int iSave = canvas.save();
                OooOo(canvas, recyclerView, c0295OooO0oo.OooO0o0, c0295OooO0oo.OooOO0, c0295OooO0oo.OooOO0O, c0295OooO0oo.OooO0o, false);
                canvas.restoreToCount(iSave);
            }
            if (abstractC0333Oooo00o != null) {
                int iSave2 = canvas.save();
                OooOo(canvas, recyclerView, abstractC0333Oooo00o, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C0295OooO0oo c0295OooO0oo2 = list.get(i3);
                boolean z2 = c0295OooO0oo2.OooOOO0;
                if (z2 && !c0295OooO0oo2.OooO) {
                    list.remove(i3);
                } else if (!z2) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        public void OooOoO0(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, List<C0295OooO0oo> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0295OooO0oo c0295OooO0oo = list.get(i2);
                c0295OooO0oo.OooO0o0();
                int iSave = canvas.save();
                OooOo0o(canvas, recyclerView, c0295OooO0oo.OooO0o0, c0295OooO0oo.OooOO0, c0295OooO0oo.OooOO0O, c0295OooO0oo.OooO0o, false);
                canvas.restoreToCount(iSave);
            }
            if (abstractC0333Oooo00o != null) {
                int iSave2 = canvas.save();
                OooOo0o(canvas, recyclerView, abstractC0333Oooo00o, f, f2, i, true);
                canvas.restoreToCount(iSave2);
            }
        }

        public abstract boolean OooOoOO(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2);

        public void OooOoo(@InterfaceC0711Ka RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
            if (abstractC0333Oooo00o != null) {
                C4881ooooOOOO.OooO00o.OooO0O0(abstractC0333Oooo00o.OooO00o);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void OooOoo0(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2, int i2, int i3, int i4) {
            RecyclerView.AbstractC0317OooOOOo layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof OooOO0) {
                ((OooOO0) layoutManager).OooO0Oo(abstractC0333Oooo00o.OooO00o, abstractC0333Oooo00o2.OooO00o, i3, i4);
                return;
            }
            if (layoutManager.OooOOoo()) {
                if (layoutManager.OooooO0(abstractC0333Oooo00o2.OooO00o) <= recyclerView.getPaddingLeft()) {
                    recyclerView.o000OoOO(i2);
                }
                if (layoutManager.Oooooo0(abstractC0333Oooo00o2.OooO00o) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.o000OoOO(i2);
                }
            }
            if (layoutManager.OooOo00()) {
                if (layoutManager.Oooooo(abstractC0333Oooo00o2.OooO00o) <= recyclerView.getPaddingTop()) {
                    recyclerView.o000OoOO(i2);
                }
                if (layoutManager.Ooooo00(abstractC0333Oooo00o2.OooO00o) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.o000OoOO(i2);
                }
            }
        }

        public abstract void OooOooO(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOO0$OooO0o0, reason: case insensitive filesystem */
    public class C0293OooO0o0 implements RecyclerView.OooOO0O {
        public C0293OooO0o0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0O
        public int OooO00o(int i, int i2) {
            OooOOO0 oooOOO0 = OooOOO0.this;
            View view = oooOOO0.OooOo;
            if (view == null) {
                return i2;
            }
            int iIndexOfChild = oooOOO0.OooOoO0;
            if (iIndexOfChild == -1) {
                iIndexOfChild = oooOOO0.OooOOo.indexOfChild(view);
                OooOOO0.this.OooOoO0 = iIndexOfChild;
            }
            if (i2 == i - 1) {
                return iIndexOfChild;
            }
            return i2 < iIndexOfChild ? i2 : i2 + 1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOO0$OooO0oO, reason: case insensitive filesystem */
    public class C0294OooO0oO extends GestureDetector.SimpleOnGestureListener {
        public boolean OooO00o = true;

        public C0294OooO0oO() {
        }

        public void OooO00o() {
            this.OooO00o = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewOooOo00;
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oO0Oo0oo;
            if (!this.OooO00o || (viewOooOo00 = OooOOO0.this.OooOo00(motionEvent)) == null || (abstractC0333Oooo00oO0Oo0oo = OooOOO0.this.OooOOo.o0Oo0oo(viewOooOo00)) == null) {
                return;
            }
            OooOOO0 oooOOO0 = OooOOO0.this;
            if (oooOOO0.OooOOO0.OooOOOo(oooOOO0.OooOOo, abstractC0333Oooo00oO0Oo0oo)) {
                int pointerId = motionEvent.getPointerId(0);
                int i = OooOOO0.this.OooOO0o;
                if (pointerId == i) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(iFindPointerIndex);
                    float y = motionEvent.getY(iFindPointerIndex);
                    OooOOO0 oooOOO1 = OooOOO0.this;
                    oooOOO1.OooO0Oo = x;
                    oooOOO1.OooO0o0 = y;
                    oooOOO1.OooO = 0.0f;
                    oooOOO1.OooO0oo = 0.0f;
                    if (oooOOO1.OooOOO0.OooOo00()) {
                        OooOOO0.this.Oooo000(abstractC0333Oooo00oO0Oo0oo, 2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOO0$OooO0oo, reason: case insensitive filesystem */
    @PH
    public static class C0295OooO0oo implements Animator.AnimatorListener {
        public boolean OooO;
        public final float OooO00o;
        public final float OooO0O0;
        public final float OooO0OO;
        public final float OooO0Oo;
        public final int OooO0o;
        public final RecyclerView.AbstractC0333Oooo00o OooO0o0;

        @PH
        public final ValueAnimator OooO0oO;
        public final int OooO0oo;
        public float OooOO0;
        public float OooOO0O;
        public float OooOOO;
        public boolean OooOO0o = false;
        public boolean OooOOO0 = false;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOO0$OooO0oo$OooO00o */
        public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
            public OooO00o() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C0295OooO0oo.this.OooO0OO(valueAnimator.getAnimatedFraction());
            }
        }

        public C0295OooO0oo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i, int i2, float f, float f2, float f3, float f4) {
            this.OooO0o = i2;
            this.OooO0oo = i;
            this.OooO0o0 = abstractC0333Oooo00o;
            this.OooO00o = f;
            this.OooO0O0 = f2;
            this.OooO0OO = f3;
            this.OooO0Oo = f4;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.OooO0oO = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new OooO00o());
            valueAnimatorOfFloat.setTarget(abstractC0333Oooo00o.OooO00o);
            valueAnimatorOfFloat.addListener(this);
            OooO0OO(0.0f);
        }

        public void OooO00o() {
            this.OooO0oO.cancel();
        }

        public void OooO0O0(long j) {
            this.OooO0oO.setDuration(j);
        }

        public void OooO0OO(float f) {
            this.OooOOO = f;
        }

        public void OooO0Oo() {
            this.OooO0o0.Oooo0OO(false);
            this.OooO0oO.start();
        }

        public void OooO0o0() {
            float f = this.OooO00o;
            float f2 = this.OooO0OO;
            this.OooOO0 = f == f2 ? this.OooO0o0.OooO00o.getTranslationX() : f + (this.OooOOO * (f2 - f));
            float f3 = this.OooO0O0;
            float f4 = this.OooO0Oo;
            this.OooOO0O = f3 == f4 ? this.OooO0o0.OooO00o.getTranslationY() : f3 + (this.OooOOO * (f4 - f3));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            OooO0OO(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.OooOOO0) {
                this.OooO0o0.Oooo0OO(true);
            }
            this.OooOOO0 = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public interface OooOO0 {
        void OooO0Oo(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2);
    }

    public OooOOO0(@InterfaceC1485da OooO0o oooO0o) {
        this.OooOOO0 = oooO0o;
    }

    private void OooOOo0() {
        this.OooOOo.o000O0o0(this);
        this.OooOOo.o000O(this.OooOoo0);
        this.OooOOo.o000O0oo(this);
        for (int size = this.OooOOOo.size() - 1; size >= 0; size--) {
            C0295OooO0oo c0295OooO0oo = this.OooOOOo.get(0);
            c0295OooO0oo.OooO00o();
            this.OooOOO0.OooO0OO(this.OooOOo, c0295OooO0oo.OooO0o0);
        }
        this.OooOOOo.clear();
        this.OooOo = null;
        this.OooOoO0 = -1;
        OooOoo();
        Oooo0OO();
    }

    public static boolean OooOoO0(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    private void Oooo00O() {
        this.OooOOo0 = ViewConfiguration.get(this.OooOOo.getContext()).getScaledTouchSlop();
        this.OooOOo.OooOOOo(this);
        this.OooOOo.OooOOoo(this.OooOoo0);
        this.OooOOo.OooOOo(this);
        Oooo0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
    @SuppressLint({"UnknownNullness"})
    public void OooO(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO) {
        float f;
        float f2;
        this.OooOoO0 = -1;
        if (this.OooO0OO != null) {
            OooOo0o(this.OooO0O0);
            float[] fArr = this.OooO0O0;
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.OooOOO0.OooOoO0(canvas, recyclerView, this.OooO0OO, this.OooOOOo, this.OooOOO, f, f2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0319OooOOo
    public void OooO0O0(@InterfaceC1485da View view) {
        OooOooO(view);
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oO0Oo0oo = this.OooOOo.o0Oo0oo(view);
        if (abstractC0333Oooo00oO0Oo0oo == null) {
            return;
        }
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0OO;
        if (abstractC0333Oooo00o != null && abstractC0333Oooo00oO0Oo0oo == abstractC0333Oooo00o) {
            Oooo000(null, 0);
            return;
        }
        OooOOo(abstractC0333Oooo00oO0Oo0oo, false);
        if (this.OooO00o.remove(abstractC0333Oooo00oO0Oo0oo.OooO00o)) {
            this.OooOOO0.OooO0OO(this.OooOOo, abstractC0333Oooo00oO0Oo0oo);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0319OooOOo
    public void OooO0Oo(@InterfaceC1485da View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
    @SuppressLint({"UnknownNullness"})
    public void OooO0oO(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO) {
        rect.setEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
    public void OooOO0O(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        float f;
        float f2;
        if (this.OooO0OO != null) {
            OooOo0o(this.OooO0O0);
            float[] fArr = this.OooO0O0;
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.OooOOO0.OooOoO(canvas, recyclerView, this.OooO0OO, this.OooOOOo, this.OooOOO, f, f2);
    }

    public final void OooOO0o() {
    }

    public final int OooOOO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.OooO0oo > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.OooOo00;
        if (velocityTracker != null && this.OooOO0o > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.OooOOO0.OooOOOO(this.OooO0oO));
            float xVelocity = this.OooOo00.getXVelocity(this.OooOO0o);
            float yVelocity = this.OooOo00.getYVelocity(this.OooOO0o);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= this.OooOOO0.OooOOO0(this.OooO0o) && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.OooOOo.getWidth() * this.OooOOO0.OooOOO(abstractC0333Oooo00o);
        if ((i & i2) == 0 || Math.abs(this.OooO0oo) <= width) {
            return 0;
        }
        return i2;
    }

    public void OooOOO0(@InterfaceC0711Ka RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.OooOOo;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            OooOOo0();
        }
        this.OooOOo = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.OooO0o = resources.getDimension(C0596Gj.OooO0O0.OooO0o);
            this.OooO0oO = resources.getDimension(C0596Gj.OooO0O0.OooO0o0);
            Oooo00O();
        }
    }

    public void OooOOOO(int i, MotionEvent motionEvent, int i2) {
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oOooOo0O;
        int iOooO0o;
        if (this.OooO0OO != null || i != 2 || this.OooOOO == 2 || !this.OooOOO0.OooOOoo() || this.OooOOo.getScrollState() == 1 || (abstractC0333Oooo00oOooOo0O = OooOo0O(motionEvent)) == null || (iOooO0o = (this.OooOOO0.OooO0o(this.OooOOo, abstractC0333Oooo00oOooOo0O) & 65280) >> 8) == 0) {
            return;
        }
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.OooO0Oo;
        float f2 = y - this.OooO0o0;
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        int i3 = this.OooOOo0;
        if (fAbs >= i3 || fAbs2 >= i3) {
            if (fAbs > fAbs2) {
                if (f < 0.0f && (iOooO0o & 4) == 0) {
                    return;
                }
                if (f > 0.0f && (iOooO0o & 8) == 0) {
                    return;
                }
            } else {
                if (f2 < 0.0f && (iOooO0o & 1) == 0) {
                    return;
                }
                if (f2 > 0.0f && (iOooO0o & 2) == 0) {
                    return;
                }
            }
            this.OooO = 0.0f;
            this.OooO0oo = 0.0f;
            this.OooOO0o = motionEvent.getPointerId(0);
            Oooo000(abstractC0333Oooo00oOooOo0O, 1);
        }
    }

    public final int OooOOOo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.OooO > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.OooOo00;
        if (velocityTracker != null && this.OooOO0o > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.OooOOO0.OooOOOO(this.OooO0oO));
            float xVelocity = this.OooOo00.getXVelocity(this.OooOO0o);
            float yVelocity = this.OooOo00.getYVelocity(this.OooOO0o);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= this.OooOOO0.OooOOO0(this.OooO0o) && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.OooOOo.getHeight() * this.OooOOO0.OooOOO(abstractC0333Oooo00o);
        if ((i & i2) == 0 || Math.abs(this.OooO) <= height) {
            return 0;
        }
        return i2;
    }

    public void OooOOo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, boolean z) {
        for (int size = this.OooOOOo.size() - 1; size >= 0; size--) {
            C0295OooO0oo c0295OooO0oo = this.OooOOOo.get(size);
            if (c0295OooO0oo.OooO0o0 == abstractC0333Oooo00o) {
                c0295OooO0oo.OooOO0o |= z;
                if (!c0295OooO0oo.OooOOO0) {
                    c0295OooO0oo.OooO00o();
                }
                this.OooOOOo.remove(size);
                return;
            }
        }
    }

    public C0295OooO0oo OooOOoo(MotionEvent motionEvent) {
        if (this.OooOOOo.isEmpty()) {
            return null;
        }
        View viewOooOo00 = OooOo00(motionEvent);
        for (int size = this.OooOOOo.size() - 1; size >= 0; size--) {
            C0295OooO0oo c0295OooO0oo = this.OooOOOo.get(size);
            if (c0295OooO0oo.OooO0o0.OooO00o == viewOooOo00) {
                return c0295OooO0oo;
            }
        }
        return null;
    }

    public boolean OooOo() {
        int size = this.OooOOOo.size();
        for (int i = 0; i < size; i++) {
            if (!this.OooOOOo.get(i).OooOOO0) {
                return true;
            }
        }
        return false;
    }

    public final List<RecyclerView.AbstractC0333Oooo00o> OooOo0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2 = abstractC0333Oooo00o;
        List<RecyclerView.AbstractC0333Oooo00o> list = this.OooOo0;
        if (list == null) {
            this.OooOo0 = new ArrayList();
            this.OooOo0O = new ArrayList();
        } else {
            list.clear();
            this.OooOo0O.clear();
        }
        int iOooO0oo = this.OooOOO0.OooO0oo();
        int iRound = Math.round(this.OooOO0 + this.OooO0oo) - iOooO0oo;
        int iRound2 = Math.round(this.OooOO0O + this.OooO) - iOooO0oo;
        int i = iOooO0oo * 2;
        int width = abstractC0333Oooo00o2.OooO00o.getWidth() + iRound + i;
        int height = abstractC0333Oooo00o2.OooO00o.getHeight() + iRound2 + i;
        int i2 = (iRound + width) / 2;
        int i3 = (iRound2 + height) / 2;
        RecyclerView.AbstractC0317OooOOOo layoutManager = this.OooOOo.getLayoutManager();
        int iO000oOoO = layoutManager.o000oOoO();
        int i4 = 0;
        while (i4 < iO000oOoO) {
            View viewOoooOO0 = layoutManager.OoooOO0(i4);
            if (viewOoooOO0 != abstractC0333Oooo00o2.OooO00o && viewOoooOO0.getBottom() >= iRound2 && viewOoooOO0.getTop() <= height && viewOoooOO0.getRight() >= iRound && viewOoooOO0.getLeft() <= width) {
                RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oO0Oo0oo = this.OooOOo.o0Oo0oo(viewOoooOO0);
                if (this.OooOOO0.OooO00o(this.OooOOo, this.OooO0OO, abstractC0333Oooo00oO0Oo0oo)) {
                    int iAbs = Math.abs(i2 - ((viewOoooOO0.getLeft() + viewOoooOO0.getRight()) / 2));
                    int iAbs2 = Math.abs(i3 - ((viewOoooOO0.getTop() + viewOoooOO0.getBottom()) / 2));
                    int i5 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = this.OooOo0.size();
                    int i6 = 0;
                    for (int i7 = 0; i7 < size && i5 > this.OooOo0O.get(i7).intValue(); i7++) {
                        i6++;
                    }
                    this.OooOo0.add(i6, abstractC0333Oooo00oO0Oo0oo);
                    this.OooOo0O.add(i6, Integer.valueOf(i5));
                }
            }
            i4++;
            abstractC0333Oooo00o2 = abstractC0333Oooo00o;
        }
        return this.OooOo0;
    }

    public View OooOo00(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0OO;
        if (abstractC0333Oooo00o != null) {
            View view = abstractC0333Oooo00o.OooO00o;
            if (OooOoO0(view, x, y, this.OooOO0 + this.OooO0oo, this.OooOO0O + this.OooO)) {
                return view;
            }
        }
        for (int size = this.OooOOOo.size() - 1; size >= 0; size--) {
            C0295OooO0oo c0295OooO0oo = this.OooOOOo.get(size);
            View view2 = c0295OooO0oo.OooO0o0.OooO00o;
            if (OooOoO0(view2, x, y, c0295OooO0oo.OooOO0, c0295OooO0oo.OooOO0O)) {
                return view2;
            }
        }
        return this.OooOOo.OooooOo(x, y);
    }

    public final RecyclerView.AbstractC0333Oooo00o OooOo0O(MotionEvent motionEvent) {
        View viewOooOo00;
        RecyclerView.AbstractC0317OooOOOo layoutManager = this.OooOOo.getLayoutManager();
        int i = this.OooOO0o;
        if (i == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        float x = motionEvent.getX(iFindPointerIndex) - this.OooO0Oo;
        float y = motionEvent.getY(iFindPointerIndex) - this.OooO0o0;
        float fAbs = Math.abs(x);
        float fAbs2 = Math.abs(y);
        int i2 = this.OooOOo0;
        if (fAbs < i2 && fAbs2 < i2) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManager.OooOOoo()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManager.OooOo00()) && (viewOooOo00 = OooOo00(motionEvent)) != null) {
            return this.OooOOo.o0Oo0oo(viewOooOo00);
        }
        return null;
    }

    public final void OooOo0o(float[] fArr) {
        if ((this.OooOOOO & 12) != 0) {
            fArr[0] = (this.OooOO0 + this.OooO0oo) - this.OooO0OO.OooO00o.getLeft();
        } else {
            fArr[0] = this.OooO0OO.OooO00o.getTranslationX();
        }
        if ((this.OooOOOO & 3) != 0) {
            fArr[1] = (this.OooOO0O + this.OooO) - this.OooO0OO.OooO00o.getTop();
        } else {
            fArr[1] = this.OooO0OO.OooO00o.getTranslationY();
        }
    }

    public void OooOoO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        if (!this.OooOOo.isLayoutRequested() && this.OooOOO == 2) {
            float fOooOO0O = this.OooOOO0.OooOO0O(abstractC0333Oooo00o);
            int i = (int) (this.OooOO0 + this.OooO0oo);
            int i2 = (int) (this.OooOO0O + this.OooO);
            if (Math.abs(i2 - abstractC0333Oooo00o.OooO00o.getTop()) >= abstractC0333Oooo00o.OooO00o.getHeight() * fOooOO0O || Math.abs(i - abstractC0333Oooo00o.OooO00o.getLeft()) >= abstractC0333Oooo00o.OooO00o.getWidth() * fOooOO0O) {
                List<RecyclerView.AbstractC0333Oooo00o> listOooOo0 = OooOo0(abstractC0333Oooo00o);
                if (listOooOo0.size() == 0) {
                    return;
                }
                RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oOooO0O0 = this.OooOOO0.OooO0O0(abstractC0333Oooo00o, listOooOo0, i, i2);
                if (abstractC0333Oooo00oOooO0O0 == null) {
                    this.OooOo0.clear();
                    this.OooOo0O.clear();
                    return;
                }
                int iOooOO0 = abstractC0333Oooo00oOooO0O0.OooOO0();
                int iOooOO1 = abstractC0333Oooo00o.OooOO0();
                if (this.OooOOO0.OooOoOO(this.OooOOo, abstractC0333Oooo00o, abstractC0333Oooo00oOooO0O0)) {
                    this.OooOOO0.OooOoo0(this.OooOOo, abstractC0333Oooo00o, iOooOO1, abstractC0333Oooo00oOooO0O0, iOooOO0, i, i2);
                }
            }
        }
    }

    public void OooOoOO() {
        VelocityTracker velocityTracker = this.OooOo00;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.OooOo00 = VelocityTracker.obtain();
    }

    public final void OooOoo() {
        VelocityTracker velocityTracker = this.OooOo00;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.OooOo00 = null;
        }
    }

    public void OooOoo0(C0295OooO0oo c0295OooO0oo, int i) {
        this.OooOOo.post(new RunnableC0292OooO0Oo(c0295OooO0oo, i));
    }

    public void OooOooO(View view) {
        if (view == this.OooOo) {
            this.OooOo = null;
            if (this.OooOo0o != null) {
                this.OooOOo.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    public boolean OooOooo() {
        int iOooOOo;
        int iOooOOo2;
        int i;
        int width;
        if (this.OooO0OO == null) {
            this.OooOooO = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.OooOooO;
        long j2 = j == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j;
        RecyclerView.AbstractC0317OooOOOo layoutManager = this.OooOOo.getLayoutManager();
        if (this.OooOoo == null) {
            this.OooOoo = new Rect();
        }
        layoutManager.OooOOo(this.OooO0OO.OooO00o, this.OooOoo);
        if (layoutManager.OooOOoo()) {
            int i2 = (int) (this.OooOO0 + this.OooO0oo);
            int paddingLeft = (i2 - this.OooOoo.left) - this.OooOOo.getPaddingLeft();
            float f = this.OooO0oo;
            if (f < 0.0f && paddingLeft < 0) {
                iOooOOo = paddingLeft;
            } else if (f <= 0.0f || (width = ((i2 + this.OooO0OO.OooO00o.getWidth()) + this.OooOoo.right) - (this.OooOOo.getWidth() - this.OooOOo.getPaddingRight())) <= 0) {
                iOooOOo = 0;
            } else {
                iOooOOo = width;
            }
        } else {
            iOooOOo = 0;
        }
        if (layoutManager.OooOo00()) {
            int i3 = (int) (this.OooOO0O + this.OooO);
            int paddingTop = (i3 - this.OooOoo.top) - this.OooOOo.getPaddingTop();
            float f2 = this.OooO;
            if (f2 < 0.0f && paddingTop < 0) {
                iOooOOo2 = paddingTop;
            } else if (f2 <= 0.0f || (iOooOOo2 = ((i3 + this.OooO0OO.OooO00o.getHeight()) + this.OooOoo.bottom) - (this.OooOOo.getHeight() - this.OooOOo.getPaddingBottom())) <= 0) {
                iOooOOo2 = 0;
            }
        } else {
            iOooOOo2 = 0;
        }
        if (iOooOOo != 0) {
            iOooOOo = this.OooOOO0.OooOOo(this.OooOOo, this.OooO0OO.OooO00o.getWidth(), iOooOOo, this.OooOOo.getWidth(), j2);
        }
        int i4 = iOooOOo;
        if (iOooOOo2 != 0) {
            i = i4;
            iOooOOo2 = this.OooOOO0.OooOOo(this.OooOOo, this.OooO0OO.OooO00o.getHeight(), iOooOOo2, this.OooOOo.getHeight(), j2);
        } else {
            i = i4;
        }
        if (i == 0 && iOooOOo2 == 0) {
            this.OooOooO = Long.MIN_VALUE;
            return false;
        }
        if (this.OooOooO == Long.MIN_VALUE) {
            this.OooOooO = jCurrentTimeMillis;
        }
        this.OooOOo.scrollBy(i, iOooOOo2);
        return true;
    }

    public final void Oooo0() {
        this.OooOoOO = new C0294OooO0oO();
        this.OooOoO = new C4289oo0Ooo0o(this.OooOOo.getContext(), this.OooOoOO);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0122  */
    public void Oooo000(@InterfaceC0711Ka RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        boolean z;
        float fSignum;
        float fSignum2;
        int i2;
        if (abstractC0333Oooo00o == this.OooO0OO && i == this.OooOOO) {
            return;
        }
        this.OooOooO = Long.MIN_VALUE;
        int i3 = this.OooOOO;
        OooOOo(abstractC0333Oooo00o, true);
        this.OooOOO = i;
        if (i == 2) {
            if (abstractC0333Oooo00o == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.OooOo = abstractC0333Oooo00o.OooO00o;
            OooOO0o();
        }
        int i4 = (1 << ((i * 8) + 8)) - 1;
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2 = this.OooO0OO;
        if (abstractC0333Oooo00o2 != null) {
            if (abstractC0333Oooo00o2.OooO00o.getParent() != null) {
                int iOooo0o0 = i3 == 2 ? 0 : Oooo0o0(abstractC0333Oooo00o2);
                OooOoo();
                if (iOooo0o0 == 1 || iOooo0o0 == 2) {
                    fSignum = Math.signum(this.OooO) * this.OooOOo.getHeight();
                    fSignum2 = 0.0f;
                } else {
                    fSignum2 = (iOooo0o0 == 4 || iOooo0o0 == 8 || iOooo0o0 == 16 || iOooo0o0 == 32) ? Math.signum(this.OooO0oo) * this.OooOOo.getWidth() : 0.0f;
                    fSignum = 0.0f;
                }
                if (i3 == 2) {
                    i2 = 8;
                } else {
                    i2 = iOooo0o0 > 0 ? 2 : 4;
                }
                OooOo0o(this.OooO0O0);
                float[] fArr = this.OooO0O0;
                float f = fArr[0];
                float f2 = fArr[1];
                OooO0OO oooO0OO = new OooO0OO(abstractC0333Oooo00o2, i2, i3, f, f2, fSignum2, fSignum, iOooo0o0, abstractC0333Oooo00o2);
                oooO0OO.OooO0O0(this.OooOOO0.OooO0oO(this.OooOOo, i2, fSignum2 - f, fSignum - f2));
                this.OooOOOo.add(oooO0OO);
                oooO0OO.OooO0Oo();
                z = true;
            } else {
                OooOooO(abstractC0333Oooo00o2.OooO00o);
                this.OooOOO0.OooO0OO(this.OooOOo, abstractC0333Oooo00o2);
                z = false;
            }
            this.OooO0OO = null;
        } else {
            z = false;
        }
        if (abstractC0333Oooo00o != null) {
            this.OooOOOO = (this.OooOOO0.OooO0o(this.OooOOo, abstractC0333Oooo00o) & i4) >> (this.OooOOO * 8);
            this.OooOO0 = abstractC0333Oooo00o.OooO00o.getLeft();
            this.OooOO0O = abstractC0333Oooo00o.OooO00o.getTop();
            this.OooO0OO = abstractC0333Oooo00o;
            if (i == 2) {
                abstractC0333Oooo00o.OooO00o.performHapticFeedback(0);
            }
        }
        ViewParent parent = this.OooOOo.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(this.OooO0OO != null);
        }
        if (!z) {
            this.OooOOo.getLayoutManager().o000Oooo();
        }
        this.OooOOO0.OooOoo(this.OooO0OO, this.OooOOO);
        this.OooOOo.invalidate();
    }

    public void Oooo00o(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        if (this.OooOOO0.OooOOOo(this.OooOOo, abstractC0333Oooo00o) && abstractC0333Oooo00o.OooO00o.getParent() == this.OooOOo) {
            OooOoOO();
            this.OooO = 0.0f;
            this.OooO0oo = 0.0f;
            Oooo000(abstractC0333Oooo00o, 2);
        }
    }

    public void Oooo0O0(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        if (this.OooOOO0.OooOOo0(this.OooOOo, abstractC0333Oooo00o) && abstractC0333Oooo00o.OooO00o.getParent() == this.OooOOo) {
            OooOoOO();
            this.OooO = 0.0f;
            this.OooO0oo = 0.0f;
            Oooo000(abstractC0333Oooo00o, 1);
        }
    }

    public final void Oooo0OO() {
        C0294OooO0oO c0294OooO0oO = this.OooOoOO;
        if (c0294OooO0oO != null) {
            c0294OooO0oO.OooO00o();
            this.OooOoOO = null;
        }
        if (this.OooOoO != null) {
            this.OooOoO = null;
        }
    }

    public void Oooo0o(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.OooO0Oo;
        this.OooO0oo = f;
        this.OooO = y - this.OooO0o0;
        if ((i & 4) == 0) {
            this.OooO0oo = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.OooO0oo = Math.min(0.0f, this.OooO0oo);
        }
        if ((i & 1) == 0) {
            this.OooO = Math.max(0.0f, this.OooO);
        }
        if ((i & 2) == 0) {
            this.OooO = Math.min(0.0f, this.OooO);
        }
    }

    public final int Oooo0o0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        if (this.OooOOO == 2) {
            return 0;
        }
        int iOooOO0o = this.OooOOO0.OooOO0o(this.OooOOo, abstractC0333Oooo00o);
        int iOooO0Oo = (this.OooOOO0.OooO0Oo(iOooOO0o, C1864jG.Ooooo0o(this.OooOOo)) & 65280) >> 8;
        if (iOooO0Oo == 0) {
            return 0;
        }
        int i = (iOooOO0o & 65280) >> 8;
        if (Math.abs(this.OooO0oo) > Math.abs(this.OooO)) {
            int iOooOOO = OooOOO(abstractC0333Oooo00o, iOooO0Oo);
            if (iOooOOO > 0) {
                return (i & iOooOOO) == 0 ? OooO0o.OooO0o0(iOooOOO, C1864jG.Ooooo0o(this.OooOOo)) : iOooOOO;
            }
            int iOooOOOo = OooOOOo(abstractC0333Oooo00o, iOooO0Oo);
            if (iOooOOOo > 0) {
                return iOooOOOo;
            }
        } else {
            int iOooOOOo2 = OooOOOo(abstractC0333Oooo00o, iOooO0Oo);
            if (iOooOOOo2 > 0) {
                return iOooOOOo2;
            }
            int iOooOOO2 = OooOOO(abstractC0333Oooo00o, iOooO0Oo);
            if (iOooOOO2 > 0) {
                return (i & iOooOOO2) == 0 ? OooO0o.OooO0o0(iOooOOO2, C1864jG.Ooooo0o(this.OooOOo)) : iOooOOO2;
            }
        }
        return 0;
    }
}
