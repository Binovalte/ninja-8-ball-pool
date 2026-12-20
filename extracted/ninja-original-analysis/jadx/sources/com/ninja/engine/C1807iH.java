package com.ninja.engine;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.iH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1807iH {
    public final C2092m7 OooO00o;
    public HashSet<View> OooO0OO;
    public ArrayList<C1671gH.OooO0O0> OooO0o0;
    public ArrayList<C1671gH> OooO0O0 = new ArrayList<>();
    public String OooO0Oo = "ViewTransitionController";
    public ArrayList<C1671gH.OooO0O0> OooO0o = new ArrayList<>();

    /* JADX INFO: renamed from: com.ninja.engine.iH$OooO00o */
    public class OooO00o implements androidx.constraintlayout.widget.OooOOO0.OooO00o {
        public final /* synthetic */ C1671gH OooOOoo;
        public final /* synthetic */ boolean OooOo0;
        public final /* synthetic */ int OooOo00;
        public final /* synthetic */ int OooOo0O;

        public OooO00o(C1671gH c1671gH, int i, boolean z, int i2) {
            this.OooOOoo = c1671gH;
            this.OooOo00 = i;
            this.OooOo0 = z;
            this.OooOo0O = i2;
        }

        @Override // androidx.constraintlayout.widget.OooOOO0.OooO00o
        public void OooO00o(int i, int i2, int i3) {
            int iOooO0oo = this.OooOOoo.OooO0oo();
            this.OooOOoo.OooOOo(i2);
            if (this.OooOo00 != i || iOooO0oo == i2) {
                return;
            }
            if (this.OooOo0) {
                if (this.OooOo0O == i2) {
                    int childCount = C1807iH.this.OooO00o.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = C1807iH.this.OooO00o.getChildAt(i4);
                        if (this.OooOOoo.OooOOO0(childAt)) {
                            int currentState = C1807iH.this.OooO00o.getCurrentState();
                            androidx.constraintlayout.widget.OooO0o oooO0oO000000o = C1807iH.this.OooO00o.o000000o(currentState);
                            C1671gH c1671gH = this.OooOOoo;
                            C1807iH c1807iH = C1807iH.this;
                            c1671gH.OooO0OO(c1807iH, c1807iH.OooO00o, currentState, oooO0oO000000o, childAt);
                        }
                    }
                    return;
                }
                return;
            }
            if (this.OooOo0O != i2) {
                int childCount2 = C1807iH.this.OooO00o.getChildCount();
                for (int i5 = 0; i5 < childCount2; i5++) {
                    View childAt2 = C1807iH.this.OooO00o.getChildAt(i5);
                    if (this.OooOOoo.OooOOO0(childAt2)) {
                        int currentState2 = C1807iH.this.OooO00o.getCurrentState();
                        androidx.constraintlayout.widget.OooO0o oooO0oO000000o2 = C1807iH.this.OooO00o.o000000o(currentState2);
                        C1671gH c1671gH2 = this.OooOOoo;
                        C1807iH c1807iH2 = C1807iH.this;
                        c1671gH2.OooO0OO(c1807iH2, c1807iH2.OooO00o, currentState2, oooO0oO000000o2, childAt2);
                    }
                }
            }
        }
    }

    public C1807iH(C2092m7 c2092m7) {
        this.OooO00o = c2092m7;
    }

    public final void OooO(C1671gH c1671gH, boolean z) {
        ConstraintLayout.getSharedValues().OooO00o(c1671gH.OooO(), new OooO00o(c1671gH, c1671gH.OooO(), z, c1671gH.OooO0oO()));
    }

    public void OooO0O0(C1671gH c1671gH) {
        boolean z;
        this.OooO0O0.add(c1671gH);
        this.OooO0OO = null;
        if (c1671gH.OooOO0() == 4) {
            z = true;
        } else if (c1671gH.OooOO0() != 5) {
            return;
        } else {
            z = false;
        }
        OooO(c1671gH, z);
    }

    public void OooO0OO(C1671gH.OooO0O0 oooO0O0) {
        if (this.OooO0o0 == null) {
            this.OooO0o0 = new ArrayList<>();
        }
        this.OooO0o0.add(oooO0O0);
    }

    public void OooO0Oo() {
        ArrayList<C1671gH.OooO0O0> arrayList = this.OooO0o0;
        if (arrayList == null) {
            return;
        }
        Iterator<C1671gH.OooO0O0> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().OooO00o();
        }
        this.OooO0o0.removeAll(this.OooO0o);
        this.OooO0o.clear();
        if (this.OooO0o0.isEmpty()) {
            this.OooO0o0 = null;
        }
    }

    public void OooO0o(int i, boolean z) {
        for (C1671gH c1671gH : this.OooO0O0) {
            if (c1671gH.OooO0o0() == i) {
                c1671gH.OooOOOO(z);
                return;
            }
        }
    }

    public boolean OooO0o0(int i, Z6 z6) {
        for (C1671gH c1671gH : this.OooO0O0) {
            if (c1671gH.OooO0o0() == i) {
                c1671gH.OooO0oO.OooO00o(z6);
                return true;
            }
        }
        return false;
    }

    public void OooO0oO() {
        this.OooO00o.invalidate();
    }

    public boolean OooO0oo(int i) {
        for (C1671gH c1671gH : this.OooO0O0) {
            if (c1671gH.OooO0o0() == i) {
                return c1671gH.OooOO0O();
            }
        }
        return false;
    }

    public void OooOO0(int i) {
        C1671gH next;
        Iterator<C1671gH> it = this.OooO0O0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.OooO0o0() != i);
        if (next != null) {
            this.OooO0OO = null;
            this.OooO0O0.remove(next);
        }
    }

    public void OooOO0O(C1671gH.OooO0O0 oooO0O0) {
        this.OooO0o.add(oooO0O0);
    }

    public void OooOO0o(MotionEvent motionEvent) {
        int currentState = this.OooO00o.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.OooO0OO == null) {
            this.OooO0OO = new HashSet<>();
            for (C1671gH c1671gH : this.OooO0O0) {
                int childCount = this.OooO00o.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.OooO00o.getChildAt(i);
                    if (c1671gH.OooOOO0(childAt)) {
                        childAt.getId();
                        this.OooO0OO.add(childAt);
                    }
                }
            }
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<C1671gH.OooO0O0> arrayList = this.OooO0o0;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<C1671gH.OooO0O0> it = this.OooO0o0.iterator();
            while (it.hasNext()) {
                it.next().OooO0Oo(action, x, y);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.OooO0o oooO0oO000000o = this.OooO00o.o000000o(currentState);
            Iterator<C1671gH> it2 = this.OooO0O0.iterator();
            while (it2.hasNext()) {
                C1671gH next = it2.next();
                if (next.OooOo0(action)) {
                    for (View view : this.OooO0OO) {
                        if (next.OooOOO0(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x, (int) y)) {
                                next.OooO0OO(this, this.OooO00o, currentState, oooO0oO000000o, view);
                            }
                            next = next;
                        }
                    }
                }
            }
        }
    }

    public final void OooOOO(C1671gH c1671gH, View... viewArr) {
        int currentState = this.OooO00o.getCurrentState();
        if (c1671gH.OooO0o == 2) {
            c1671gH.OooO0OO(this, this.OooO00o, currentState, null, viewArr);
            return;
        }
        if (currentState == -1) {
            StringBuilder sb = new StringBuilder();
            sb.append("No support for ViewTransition within transition yet. Currently: ");
            sb.append(this.OooO00o.toString());
        } else {
            androidx.constraintlayout.widget.OooO0o oooO0oO000000o = this.OooO00o.o000000o(currentState);
            if (oooO0oO000000o == null) {
                return;
            }
            c1671gH.OooO0OO(this, this.OooO00o, currentState, oooO0oO000000o, viewArr);
        }
    }

    public void OooOOO0(int i, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        for (C1671gH c1671gH : this.OooO0O0) {
            if (c1671gH.OooO0o0() == i) {
                for (View view : viewArr) {
                    if (c1671gH.OooO0Oo(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    OooOOO(c1671gH, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
            }
        }
    }
}
