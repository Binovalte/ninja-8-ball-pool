package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C3145oG;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2257o0000o;
import com.ninja.engine.PH;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.OooO0OO<V> {
    public static final int OooOooO = 0;
    public static final int OooOooo = 1;
    public static final int Oooo0 = 2;
    public static final int Oooo000 = 2;
    public static final int Oooo00O = 0;
    public static final int Oooo00o = 1;
    public static final float Oooo0O0 = 0.5f;
    public static final float Oooo0OO = 0.0f;
    public static final float Oooo0o0 = 0.5f;
    public C3145oG OooOOoo;
    public boolean OooOo;
    public boolean OooOo0;
    public OooO0OO OooOo00;
    public boolean OooOo0O;
    public float OooOo0o = 0.0f;
    public int OooOoO0 = 2;
    public float OooOoO = 0.5f;
    public float OooOoOO = 0.0f;
    public float OooOoo0 = 0.5f;
    public final C3145oG.OooO0OO OooOoo = new OooO00o();

    public class OooO00o extends C3145oG.OooO0OO {
        public static final int OooO0Oo = -1;
        public int OooO00o;
        public int OooO0O0 = -1;

        public OooO00o() {
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooO(@InterfaceC1485da View view, int i) {
            this.OooO0O0 = i;
            this.OooO00o = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.OooOo0O = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.OooOo0O = false;
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001c  */
        /* JADX WARN: Code duplicated, block: B:9:0x0012  */
        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO00o(@InterfaceC1485da View view, int i, int i2) {
            int width;
            int width2;
            boolean z = C1864jG.Ooooo0o(view) == 1;
            int i3 = SwipeDismissBehavior.this.OooOoO0;
            if (i3 == 0) {
                if (z) {
                    width = this.OooO00o - view.getWidth();
                    width2 = this.OooO00o;
                } else {
                    width = this.OooO00o;
                    width2 = view.getWidth() + width;
                }
            } else if (i3 != 1) {
                width = this.OooO00o - view.getWidth();
                width2 = view.getWidth() + this.OooO00o;
            } else if (z) {
                width = this.OooO00o;
                width2 = view.getWidth() + width;
            } else {
                width = this.OooO00o - view.getWidth();
                width2 = this.OooO00o;
            }
            return SwipeDismissBehavior.OoooO00(width, i, width2);
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO0O0(@InterfaceC1485da View view, int i, int i2) {
            return view.getTop();
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO0Oo(@InterfaceC1485da View view) {
            return view.getWidth();
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0(int i) {
            OooO0OO oooO0OO = SwipeDismissBehavior.this.OooOo00;
            if (oooO0OO != null) {
                oooO0OO.OooO0O0(i);
            }
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0O(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
            float width = view.getWidth() * SwipeDismissBehavior.this.OooOoOO;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.OooOoo0;
            float fAbs = Math.abs(i - this.OooO00o);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.Oooo(0.0f, 1.0f - SwipeDismissBehavior.OoooO0O(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0o(@InterfaceC1485da View view, float f, float f2) {
            int i;
            boolean z;
            OooO0OO oooO0OO;
            this.OooO0O0 = -1;
            int width = view.getWidth();
            if (OooOOO(view, f)) {
                if (f >= 0.0f) {
                    int left = view.getLeft();
                    int i2 = this.OooO00o;
                    if (left < i2) {
                        i = this.OooO00o - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.OooO00o - width;
                }
                z = true;
            } else {
                i = this.OooO00o;
                z = false;
            }
            if (SwipeDismissBehavior.this.OooOOoo.o000oOoO(i, view.getTop())) {
                C1864jG.o000O00O(view, new RunnableC0363OooO0Oo(view, z));
            } else {
                if (!z || (oooO0OO = SwipeDismissBehavior.this.OooOo00) == null) {
                    return;
                }
                oooO0OO.OooO00o(view);
            }
        }

        public final boolean OooOOO(@InterfaceC1485da View view, float f) {
            if (f == 0.0f) {
                return Math.abs(view.getLeft() - this.OooO00o) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.OooOoO);
            }
            boolean z = C1864jG.Ooooo0o(view) == 1;
            int i = SwipeDismissBehavior.this.OooOoO0;
            if (i == 2) {
                return true;
            }
            if (i == 0) {
                if (z) {
                    if (f >= 0.0f) {
                        return false;
                    }
                } else if (f <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i != 1) {
                return false;
            }
            if (z) {
                if (f <= 0.0f) {
                    return false;
                }
            } else if (f >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public boolean OooOOO0(View view, int i) {
            int i2 = this.OooO0O0;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.Oooo0oo(view);
        }
    }

    public class OooO0O0 implements InterfaceC2257o0000o {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC2257o0000o
        public boolean OooO00o(@InterfaceC1485da View view, @InterfaceC0711Ka InterfaceC2257o0000o.OooO00o oooO00o) {
            if (!SwipeDismissBehavior.this.Oooo0oo(view)) {
                return false;
            }
            boolean z = C1864jG.Ooooo0o(view) == 1;
            int i = SwipeDismissBehavior.this.OooOoO0;
            C1864jG.o0000oO0(view, (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            OooO0OO oooO0OO = SwipeDismissBehavior.this.OooOo00;
            if (oooO0OO != null) {
                oooO0OO.OooO00o(view);
            }
            return true;
        }
    }

    public interface OooO0OO {
        void OooO00o(View view);

        void OooO0O0(int i);
    }

    /* JADX INFO: renamed from: com.google.android.material.behavior.SwipeDismissBehavior$OooO0Oo, reason: case insensitive filesystem */
    public class RunnableC0363OooO0Oo implements Runnable {
        public final View OooOOoo;
        public final boolean OooOo00;

        public RunnableC0363OooO0Oo(View view, boolean z) {
            this.OooOOoo = view;
            this.OooOo00 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO0OO oooO0OO;
            C3145oG c3145oG = SwipeDismissBehavior.this.OooOOoo;
            if (c3145oG != null && c3145oG.OooOOOO(true)) {
                C1864jG.o000O00O(this.OooOOoo, this);
            } else {
                if (!this.OooOo00 || (oooO0OO = SwipeDismissBehavior.this.OooOo00) == null) {
                    return;
                }
                oooO0OO.OooO00o(this.OooOOoo);
            }
        }
    }

    public static float Oooo(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    public static int OoooO00(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    public static float OoooO0O(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOOoo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
        boolean zOooo00O = this.OooOo0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zOooo00O = coordinatorLayout.Oooo00O(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.OooOo0 = zOooo00O;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.OooOo0 = false;
        }
        if (!zOooo00O) {
            return false;
        }
        OoooO0(coordinatorLayout);
        return !this.OooOo0O && this.OooOOoo.OoooOOO(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i) {
        boolean zOooOo00 = super.OooOo00(coordinatorLayout, v, i);
        if (C1864jG.OoooOOo(v) == 0) {
            C1864jG.o000o0O(v, 1);
            Ooooo00(v);
        }
        return zOooOo00;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean Oooo0o0(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (this.OooOOoo == null) {
            return false;
        }
        if (this.OooOo0O && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.OooOOoo.Oooo0o(motionEvent);
        return true;
    }

    public boolean Oooo0oo(@InterfaceC1485da View view) {
        return true;
    }

    public int OoooO() {
        C3145oG c3145oG = this.OooOOoo;
        if (c3145oG != null) {
            return c3145oG.Oooo000();
        }
        return 0;
    }

    public final void OoooO0(ViewGroup viewGroup) {
        if (this.OooOOoo == null) {
            this.OooOOoo = this.OooOo ? C3145oG.OooOOOo(viewGroup, this.OooOo0o, this.OooOoo) : C3145oG.OooOOo0(viewGroup, this.OooOoo);
        }
    }

    @PH
    @InterfaceC0711Ka
    public OooO0OO OoooOO0() {
        return this.OooOo00;
    }

    public void OoooOOO(float f) {
        this.OooOoo0 = Oooo(0.0f, f, 1.0f);
    }

    public void OoooOOo(@InterfaceC0711Ka OooO0OO oooO0OO) {
        this.OooOo00 = oooO0OO;
    }

    public void OoooOo0(float f) {
        this.OooOo0o = f;
        this.OooOo = true;
    }

    public void OoooOoO(float f) {
        this.OooOoOO = Oooo(0.0f, f, 1.0f);
    }

    public void OoooOoo(int i) {
        this.OooOoO0 = i;
    }

    public final void Ooooo00(View view) {
        C1864jG.o000O0Oo(view, 1048576);
        if (Oooo0oo(view)) {
            C1864jG.o000O0o0(view, C2247o0000OOO.OooO00o.OooOoO, null, new OooO0O0());
        }
    }

    public void o000oOoO(float f) {
        this.OooOoO = Oooo(0.0f, f, 1.0f);
    }
}
