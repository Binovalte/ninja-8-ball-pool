package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.C0596Gj;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C0919OoooOo0;
import com.ninja.engine.C1322b7;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2179nG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C3710oOOoOOO;
import com.ninja.engine.C5333v7;
import com.ninja.engine.C5395w9;
import com.ninja.engine.C5423wg;
import com.ninja.engine.C5590zA;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1082To;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC5211t9;
import com.ninja.engine.InterfaceC5269u9;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.PH;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC1082To, InterfaceC5211t9, InterfaceC5269u9 {
    public static final int o000 = -1;
    public static boolean o0000O0 = false;
    public static boolean o0000O0O = false;
    public static final float o0000OO = 0.35f;
    public static final float o0000OO0 = 0.015f;
    public static final boolean o0000OOo;
    public static final boolean o0000Oo;
    public static final boolean o0000Oo0;
    public static final boolean o0000OoO;
    public static final boolean o0000o = false;
    public static final boolean o0000o0;
    public static final boolean o0000o0O;
    public static final float o0000o0o = 4.0f;
    public static final String o0000oO = "RecyclerView";
    public static final int o0000oO0 = 0;
    public static final int o0000oOO = 1;
    public static final int o0000oOo = 1;
    public static final int o0000oo0 = -1;
    public static final long o0000ooO = -1;
    public static final int o000O = 1;
    public static final String o000O0 = "RV OnBindView";
    public static final String o000O00 = "RV FullInvalidate";
    public static final int o000O000 = 0;
    public static final String o000O00O = "RV PartialInvalidate";
    public static final String o000O0O = "RV Scroll";
    public static final String o000O0O0 = "RV CreateView";
    public static final String o000O0Oo = "RV Prefetch";
    public static final int o000O0o = Integer.MIN_VALUE;
    public static final Class<?>[] o000O0o0;
    public static final int o000O0oO = -1;
    public static final int o000O0oo = 0;
    public static final boolean o000OO = false;
    public static final int o000OO00 = 2;
    public static final String o000OO0O = "RV Nested Prefetch";
    public static final Interpolator o000OO0o;
    public static final C0331OooOooo o000OOO;
    public static final String o000Oo0 = "RV OnLayout";
    public static final int o000OoO = 1;
    public static final int o000Ooo = 2000;
    public static final long o0OoO0o = Long.MAX_VALUE;
    public final float OooOOoo;
    public C0284OooO0o0 OooOo;
    public final OooOo OooOo0;
    public final C0325OooOoO OooOo00;
    public C0327OooOoOO OooOo0O;
    public androidx.recyclerview.widget.OooO00o OooOo0o;
    public boolean OooOoO;
    public final C0309OooOooO OooOoO0;
    public final Runnable OooOoOO;
    public final Rect OooOoo;
    public final Rect OooOoo0;
    public final RectF OooOooO;
    public AbstractC0314OooO0oo OooOooo;
    public int Oooo;
    public final ArrayList<OooOOOO> Oooo0;

    @PH
    public AbstractC0317OooOOOo Oooo000;
    public InterfaceC0326OooOoO0 Oooo00O;
    public final List<InterfaceC0326OooOoO0> Oooo00o;
    public final ArrayList<OooOo00> Oooo0O0;
    public OooOo00 Oooo0OO;
    public boolean Oooo0o;
    public boolean Oooo0o0;
    public boolean Oooo0oO;

    @PH
    public boolean Oooo0oo;
    public int OoooO;
    public boolean OoooO0;
    public boolean OoooO00;
    public boolean OoooO0O;
    public boolean OoooOO0;
    public List<InterfaceC0319OooOOo> OoooOOO;
    public boolean OoooOOo;
    public boolean OoooOo0;
    public int OoooOoO;
    public int OoooOoo;

    @InterfaceC1485da
    public C0315OooOO0o Ooooo00;
    public EdgeEffect Ooooo0o;
    public EdgeEffect OooooO0;
    public EdgeEffect OooooOO;
    public EdgeEffect OooooOo;
    public int Oooooo;
    public OooOOO0 Oooooo0;
    public int OoooooO;
    public VelocityTracker Ooooooo;
    public int o0000;
    public OooOO0O o00000;
    public OooOOO0.OooO0OO o000000;
    public boolean o000000O;
    public C0301OooOo0O o000000o;
    public C5395w9 o00000O;
    public final int[] o00000O0;
    public final int[] o00000OO;
    public final int[] o00000Oo;
    public final int[] o00000o0;
    public Runnable o00000oO;
    public boolean o00000oo;
    public int o0000O00;

    @PH
    public final List<AbstractC0333Oooo00o> o0000Ooo;
    public final C0309OooOooO.OooO0O0 o0000oo;
    public boolean o000OOo;
    public final AccessibilityManager o000oOoO;
    public int o00O0O;
    public int o00Oo0;
    public int o00Ooo;
    public AbstractC0321OooOOoo o00o0O;
    public float o00oO0O;
    public float o00oO0o;
    public final int o00ooo;
    public boolean o0O0O00;
    public AbstractC0322OooOo0 o0OO00O;
    public RunnableC0291OooOO0o.OooO0O0 o0OOO0o;
    public final C0330OooOooO o0Oo0oo;
    public int o0OoOo0;
    public boolean o0ooOO0;
    public final RunnableC0332Oooo00O o0ooOOo;
    public RunnableC0291OooOO0o o0ooOoO;
    public final int oo000o;
    public List<AbstractC0322OooOo0> oo0o0Oo;
    public int ooOO;
    public static final int[] o0000O = {R.attr.nestedScrollingEnabled};
    public static final float o0000OOO = (float) (Math.log(0.78d) / Math.log(0.9d));

    public static class OooO extends Observable<OooOO0> {
        public boolean OooO00o() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void OooO0O0() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((OooOO0) ((Observable) this).mObservers.get(size)).OooO00o();
            }
        }

        public void OooO0OO(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((OooOO0) ((Observable) this).mObservers.get(size)).OooO0o0(i, i2, 1);
            }
        }

        public void OooO0Oo(int i, int i2) {
            OooO0o0(i, i2, null);
        }

        public void OooO0o(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((OooOO0) ((Observable) this).mObservers.get(size)).OooO0Oo(i, i2);
            }
        }

        public void OooO0o0(int i, int i2, @InterfaceC0711Ka Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((OooOO0) ((Observable) this).mObservers.get(size)).OooO0OO(i, i2, obj);
            }
        }

        public void OooO0oO(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((OooOO0) ((Observable) this).mObservers.get(size)).OooO0o(i, i2);
            }
        }

        public void OooO0oo() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((OooOO0) ((Observable) this).mObservers.get(size)).OooO0oO();
            }
        }
    }

    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.Oooo0oo || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.Oooo0o0) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.OoooO0) {
                recyclerView2.OoooO00 = true;
            } else {
                recyclerView2.Oooo0OO();
            }
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOOO0 oooOOO0 = RecyclerView.this.Oooooo0;
            if (oooOOO0 != null) {
                oooOOO0.OooOo();
            }
            RecyclerView.this.o000000O = false;
        }
    }

    public class OooO0OO implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooO0Oo, reason: case insensitive filesystem */
    public class C0311OooO0Oo implements C0309OooOooO.OooO0O0 {
        public C0311OooO0Oo() {
        }

        @Override // androidx.recyclerview.widget.C0309OooOooO.OooO0O0
        public void OooO00o(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.Oooo000.o000OOoO(abstractC0333Oooo00o.OooO00o, recyclerView.OooOo0);
        }

        @Override // androidx.recyclerview.widget.C0309OooOooO.OooO0O0
        public void OooO0O0(AbstractC0333Oooo00o abstractC0333Oooo00o, OooOOO0.C0316OooO0Oo c0316OooO0Oo, OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
            RecyclerView.this.OooOo0O(abstractC0333Oooo00o, c0316OooO0Oo, c0316OooO0Oo2);
        }

        @Override // androidx.recyclerview.widget.C0309OooOooO.OooO0O0
        public void OooO0OO(AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC0711Ka OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
            RecyclerView.this.OooOo0.Oooo(abstractC0333Oooo00o);
            RecyclerView.this.OooOo(abstractC0333Oooo00o, c0316OooO0Oo, c0316OooO0Oo2);
        }

        @Override // androidx.recyclerview.widget.C0309OooOooO.OooO0O0
        public void OooO0Oo(AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
            abstractC0333Oooo00o.Oooo0OO(false);
            RecyclerView recyclerView = RecyclerView.this;
            boolean z = recyclerView.OoooOOo;
            OooOOO0 oooOOO0 = recyclerView.Oooooo0;
            if (z) {
                if (!oooOOO0.OooO0O0(abstractC0333Oooo00o, abstractC0333Oooo00o, c0316OooO0Oo, c0316OooO0Oo2)) {
                    return;
                }
            } else if (!oooOOO0.OooO0Oo(abstractC0333Oooo00o, c0316OooO0Oo, c0316OooO0Oo2)) {
                return;
            }
            RecyclerView.this.o000O000();
        }
    }

    public class OooO0o implements androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o {
        public OooO0o() {
        }

        public void OooO(androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O0) {
            int i = oooO0O0.OooO00o;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.Oooo000.o0000ooO(recyclerView, oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
                return;
            }
            if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.Oooo000.o000OoO(recyclerView2, oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.Oooo000.o000Ooo(recyclerView3, oooO0O0.OooO0O0, oooO0O0.OooO0Oo, oooO0O0.OooO0OO);
            } else {
                if (i != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.Oooo000.o000O000(recyclerView4, oooO0O0.OooO0O0, oooO0O0.OooO0Oo, 1);
            }
        }

        @Override // androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o
        public void OooO00o(int i, int i2) {
            RecyclerView.this.o0000o0(i, i2);
            RecyclerView.this.o0O0O00 = true;
        }

        @Override // androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o
        public void OooO0O0(androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O0) {
            OooO(oooO0O0);
        }

        @Override // androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o
        public void OooO0OO(int i, int i2, Object obj) {
            RecyclerView.this.o000o0oO(i, i2, obj);
            RecyclerView.this.o000OOo = true;
        }

        @Override // androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o
        public void OooO0Oo(androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O0) {
            OooO(oooO0O0);
        }

        @Override // androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o
        public void OooO0o(int i, int i2) {
            RecyclerView.this.o0000o0O(i, i2, false);
            RecyclerView.this.o0O0O00 = true;
        }

        @Override // androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o
        public AbstractC0333Oooo00o OooO0o0(int i) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO00ooo = RecyclerView.this.o00ooo(i, true);
            if (abstractC0333Oooo00oO00ooo == null) {
                return null;
            }
            if (!RecyclerView.this.OooOo.OooOOO(abstractC0333Oooo00oO00ooo.OooO00o)) {
                return abstractC0333Oooo00oO00ooo;
            }
            boolean z = RecyclerView.o0000O0O;
            return null;
        }

        @Override // androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o
        public void OooO0oO(int i, int i2) {
            RecyclerView.this.o0000OoO(i, i2);
            RecyclerView.this.o0O0O00 = true;
        }

        @Override // androidx.recyclerview.widget.OooO00o.InterfaceC0027OooO00o
        public void OooO0oo(int i, int i2) {
            RecyclerView.this.o0000o0O(i, i2, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.o0O0O00 = true;
            recyclerView.o0Oo0oo.OooO0Oo += i2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooO0o0, reason: case insensitive filesystem */
    public class C0312OooO0o0 implements C0284OooO0o0.OooO0O0 {
        public C0312OooO0o0() {
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public void OooO(View view, int i) {
            RecyclerView.this.addView(view, i);
            RecyclerView.this.Oooo0oo(view);
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public View OooO00o(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public void OooO0O0(View view) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (abstractC0333Oooo00oO0OO00O != null) {
                abstractC0333Oooo00oO0OO00O.Oooo000(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public int OooO0OO() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public void OooO0Oo() {
            int iOooO0OO = OooO0OO();
            for (int i = 0; i < iOooO0OO; i++) {
                View viewOooO00o = OooO00o(i);
                RecyclerView.this.Oooo(viewOooO00o);
                viewOooO00o.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public AbstractC0333Oooo00o OooO0o(View view) {
            return RecyclerView.o0OO00O(view);
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public int OooO0o0(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public void OooO0oO(int i) {
            View viewOooO00o = OooO00o(i);
            if (viewOooO00o != null) {
                AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(viewOooO00o);
                if (abstractC0333Oooo00oO0OO00O != null) {
                    if (abstractC0333Oooo00oO0OO00O.OooOoo0() && !abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + abstractC0333Oooo00oO0OO00O + RecyclerView.this.OooooO0());
                    }
                    if (RecyclerView.o0000O0O) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("tmpDetach ");
                        sb.append(abstractC0333Oooo00oO0OO00O);
                    }
                    abstractC0333Oooo00oO0OO00O.OooO0O0(256);
                }
            } else if (RecyclerView.o0000O0) {
                throw new IllegalArgumentException("No view at offset " + i + RecyclerView.this.OooooO0());
            }
            RecyclerView.this.detachViewFromParent(i);
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public void OooO0oo(View view) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (abstractC0333Oooo00oO0OO00O != null) {
                abstractC0333Oooo00oO0OO00O.Oooo00O(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public void OooOO0(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.Oooo(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }

        @Override // androidx.recyclerview.widget.C0284OooO0o0.OooO0O0
        public void OooOO0O(View view, int i, ViewGroup.LayoutParams layoutParams) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (abstractC0333Oooo00oO0OO00O != null) {
                if (!abstractC0333Oooo00oO0OO00O.OooOoo0() && !abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + abstractC0333Oooo00oO0OO00O + RecyclerView.this.OooooO0());
                }
                if (RecyclerView.o0000O0O) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("reAttach ");
                    sb.append(abstractC0333Oooo00oO0OO00O);
                }
                abstractC0333Oooo00oO0OO00O.OooO0o();
            } else if (RecyclerView.o0000O0) {
                throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + i + RecyclerView.this.OooooO0());
            }
            RecyclerView.this.attachViewToParent(view, i, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooO0oO, reason: case insensitive filesystem */
    public static /* synthetic */ class C0313OooO0oO {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[AbstractC0314OooO0oo.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[AbstractC0314OooO0oo.OooO00o.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[AbstractC0314OooO0oo.OooO00o.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooO0oo, reason: case insensitive filesystem */
    public static abstract class AbstractC0314OooO0oo<VH extends AbstractC0333Oooo00o> {
        public final OooO OooO00o = new OooO();
        public boolean OooO0O0 = false;
        public OooO00o OooO0OO = OooO00o.ALLOW;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooO0oo$OooO00o */
        public enum OooO00o {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public int OooO(int i) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void OooO0OO(@InterfaceC1485da VH vh, int i) {
            boolean z = vh.OooOOoo == null;
            if (z) {
                vh.OooO0OO = i;
                if (OooOO0o()) {
                    vh.OooO0o0 = OooO0oo(i);
                }
                vh.Oooo0O0(1, 519);
                C5590zA.OooO0O0(RecyclerView.o000O0);
            }
            vh.OooOOoo = this;
            if (RecyclerView.o0000O0) {
                if (vh.OooO00o.getParent() == null && C1864jG.o0000oo(vh.OooO00o) != vh.OooOoo0()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + vh.OooOoo0() + ", attached to window: " + C1864jG.o0000oo(vh.OooO00o) + ", holder: " + vh);
                }
                if (vh.OooO00o.getParent() == null && C1864jG.o0000oo(vh.OooO00o)) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + vh);
                }
            }
            OooOoO0(vh, i, vh.OooOOoo());
            if (z) {
                vh.OooO0Oo();
                ViewGroup.LayoutParams layoutParams = vh.OooO00o.getLayoutParams();
                if (layoutParams instanceof C0320OooOOo0) {
                    ((C0320OooOOo0) layoutParams).OooO0OO = true;
                }
                C5590zA.OooO0Oo();
            }
        }

        public boolean OooO0Oo() {
            int i = C0313OooO0oO.OooO00o[this.OooO0OO.ordinal()];
            if (i != 1) {
                return i != 2 || OooO0oO() > 0;
            }
            return false;
        }

        public int OooO0o(@InterfaceC1485da AbstractC0314OooO0oo<? extends AbstractC0333Oooo00o> abstractC0314OooO0oo, @InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
            if (abstractC0314OooO0oo == this) {
                return i;
            }
            return -1;
        }

        @InterfaceC1485da
        public final VH OooO0o0(@InterfaceC1485da ViewGroup viewGroup, int i) {
            try {
                C5590zA.OooO0O0(RecyclerView.o000O0O0);
                VH vh = (VH) OooOoO(viewGroup, i);
                if (vh.OooO00o.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.OooO0o = i;
                C5590zA.OooO0Oo();
                return vh;
            } catch (Throwable th) {
                C5590zA.OooO0Oo();
                throw th;
            }
        }

        public abstract int OooO0oO();

        public long OooO0oo(int i) {
            return -1L;
        }

        @InterfaceC1485da
        public final OooO00o OooOO0() {
            return this.OooO0OO;
        }

        public final boolean OooOO0O() {
            return this.OooO00o.OooO00o();
        }

        public final boolean OooOO0o() {
            return this.OooO0O0;
        }

        public final void OooOOO(int i) {
            this.OooO00o.OooO0Oo(i, 1);
        }

        public final void OooOOO0() {
            this.OooO00o.OooO0O0();
        }

        public final void OooOOOO(int i, @InterfaceC0711Ka Object obj) {
            this.OooO00o.OooO0o0(i, 1, obj);
        }

        public final void OooOOOo(int i) {
            this.OooO00o.OooO0o(i, 1);
        }

        public final void OooOOo(int i, int i2) {
            this.OooO00o.OooO0Oo(i, i2);
        }

        public final void OooOOo0(int i, int i2) {
            this.OooO00o.OooO0OO(i, i2);
        }

        public final void OooOOoo(int i, int i2, @InterfaceC0711Ka Object obj) {
            this.OooO00o.OooO0o0(i, i2, obj);
        }

        public abstract void OooOo(@InterfaceC1485da VH vh, int i);

        public final void OooOo0(int i, int i2) {
            this.OooO00o.OooO0oO(i, i2);
        }

        public final void OooOo00(int i, int i2) {
            this.OooO00o.OooO0o(i, i2);
        }

        public final void OooOo0O(int i) {
            this.OooO00o.OooO0oO(i, 1);
        }

        public void OooOo0o(@InterfaceC1485da RecyclerView recyclerView) {
        }

        @InterfaceC1485da
        public abstract VH OooOoO(@InterfaceC1485da ViewGroup viewGroup, int i);

        public void OooOoO0(@InterfaceC1485da VH vh, int i, @InterfaceC1485da List<Object> list) {
            OooOo(vh, i);
        }

        public void OooOoOO(@InterfaceC1485da RecyclerView recyclerView) {
        }

        public void OooOoo(@InterfaceC1485da VH vh) {
        }

        public boolean OooOoo0(@InterfaceC1485da VH vh) {
            return false;
        }

        public void OooOooO(@InterfaceC1485da VH vh) {
        }

        public void OooOooo(@InterfaceC1485da VH vh) {
        }

        public void Oooo0(@InterfaceC1485da OooOO0 oooOO0) {
            this.OooO00o.unregisterObserver(oooOO0);
        }

        public void Oooo000(@InterfaceC1485da OooOO0 oooOO0) {
            this.OooO00o.registerObserver(oooOO0);
        }

        public void Oooo00O(boolean z) {
            if (OooOO0O()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.OooO0O0 = z;
        }

        public void Oooo00o(@InterfaceC1485da OooO00o oooO00o) {
            this.OooO0OO = oooO00o;
            this.OooO00o.OooO0oo();
        }
    }

    public static abstract class OooOO0 {
        public void OooO00o() {
        }

        public void OooO0O0(int i, int i2) {
        }

        public void OooO0OO(int i, int i2, @InterfaceC0711Ka Object obj) {
            OooO0O0(i, i2);
        }

        public void OooO0Oo(int i, int i2) {
        }

        public void OooO0o(int i, int i2) {
        }

        public void OooO0o0(int i, int i2, int i3) {
        }

        public void OooO0oO() {
        }
    }

    public interface OooOO0O {
        int OooO00o(int i, int i2);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOO0o, reason: case insensitive filesystem */
    public static class C0315OooOO0o {
        public static final int OooO00o = 0;
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 3;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOO0o$OooO00o */
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }

        @InterfaceC1485da
        public EdgeEffect OooO00o(@InterfaceC1485da RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public class OooOOO implements OooOOO0.OooO0OO {
        public OooOOO() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0.OooO0OO
        public void OooO00o(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            abstractC0333Oooo00o.Oooo0OO(true);
            if (abstractC0333Oooo00o.OooO0oo != null && abstractC0333Oooo00o.OooO == null) {
                abstractC0333Oooo00o.OooO0oo = null;
            }
            abstractC0333Oooo00o.OooO = null;
            if (abstractC0333Oooo00o.Oooo0o() || RecyclerView.this.o000O0O0(abstractC0333Oooo00o.OooO00o) || !abstractC0333Oooo00o.OooOoo0()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC0333Oooo00o.OooO00o, false);
        }
    }

    public static abstract class OooOOO0 {
        public static final int OooO = 4;
        public static final int OooO0oO = 2;
        public static final int OooO0oo = 8;
        public static final int OooOO0 = 2048;
        public static final int OooOO0O = 4096;
        public OooO0OO OooO00o = null;
        public ArrayList<OooO0O0> OooO0O0 = new ArrayList<>();
        public long OooO0OO = 120;
        public long OooO0Oo = 120;
        public long OooO0o0 = 250;
        public long OooO0o = 250;

        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }

        public interface OooO0O0 {
            void OooO00o();
        }

        public interface OooO0OO {
            void OooO00o(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOO0$OooO0Oo, reason: case insensitive filesystem */
        public static class C0316OooO0Oo {
            public int OooO00o;
            public int OooO0O0;
            public int OooO0OO;
            public int OooO0Oo;
            public int OooO0o0;

            @InterfaceC1485da
            public C0316OooO0Oo OooO00o(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
                return OooO0O0(abstractC0333Oooo00o, 0);
            }

            @InterfaceC1485da
            public C0316OooO0Oo OooO0O0(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
                View view = abstractC0333Oooo00o.OooO00o;
                this.OooO00o = view.getLeft();
                this.OooO0O0 = view.getTop();
                this.OooO0OO = view.getRight();
                this.OooO0Oo = view.getBottom();
                return this;
            }
        }

        public static int OooO0o0(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            int i = abstractC0333Oooo00o.OooOO0;
            int i2 = i & 14;
            if (abstractC0333Oooo00o.OooOo()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i2;
            }
            int iOooOOo0 = abstractC0333Oooo00o.OooOOo0();
            int iOooOO0 = abstractC0333Oooo00o.OooOO0();
            return (iOooOOo0 == -1 || iOooOO0 == -1 || iOooOOo0 == iOooOO0) ? i2 : i2 | 2048;
        }

        public final void OooO(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
            OooOo0(abstractC0333Oooo00o);
        }

        public abstract boolean OooO00o(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC0711Ka C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da C0316OooO0Oo c0316OooO0Oo2);

        public abstract boolean OooO0O0(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o2, @InterfaceC1485da C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da C0316OooO0Oo c0316OooO0Oo2);

        public abstract boolean OooO0OO(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da C0316OooO0Oo c0316OooO0Oo, @InterfaceC0711Ka C0316OooO0Oo c0316OooO0Oo2);

        public abstract boolean OooO0Oo(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da C0316OooO0Oo c0316OooO0Oo2);

        public boolean OooO0o(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return true;
        }

        public boolean OooO0oO(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da List<Object> list) {
            return OooO0o(abstractC0333Oooo00o);
        }

        public final void OooO0oo(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
            OooOo00(abstractC0333Oooo00o);
            OooO0OO oooO0OO = this.OooO00o;
            if (oooO0OO != null) {
                oooO0OO.OooO00o(abstractC0333Oooo00o);
            }
        }

        public final void OooOO0() {
            int size = this.OooO0O0.size();
            for (int i = 0; i < size; i++) {
                this.OooO0O0.get(i).OooO00o();
            }
            this.OooO0O0.clear();
        }

        public abstract void OooOO0O(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o);

        public abstract void OooOO0o();

        public long OooOOO() {
            return this.OooO0o;
        }

        public long OooOOO0() {
            return this.OooO0OO;
        }

        public long OooOOOO() {
            return this.OooO0o0;
        }

        public long OooOOOo() {
            return this.OooO0Oo;
        }

        public final boolean OooOOo(@InterfaceC0711Ka OooO0O0 oooO0O0) {
            boolean zOooOOo0 = OooOOo0();
            if (oooO0O0 != null) {
                if (zOooOOo0) {
                    this.OooO0O0.add(oooO0O0);
                } else {
                    oooO0O0.OooO00o();
                }
            }
            return zOooOOo0;
        }

        public abstract boolean OooOOo0();

        @InterfaceC1485da
        public C0316OooO0Oo OooOOoo() {
            return new C0316OooO0Oo();
        }

        public abstract void OooOo();

        public void OooOo0(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
        }

        public void OooOo00(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
        }

        @InterfaceC1485da
        public C0316OooO0Oo OooOo0O(@InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
            return OooOOoo().OooO00o(abstractC0333Oooo00o);
        }

        @InterfaceC1485da
        public C0316OooO0Oo OooOo0o(@InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, int i, @InterfaceC1485da List<Object> list) {
            return OooOOoo().OooO00o(abstractC0333Oooo00o);
        }

        public void OooOoO(long j) {
            this.OooO0o = j;
        }

        public void OooOoO0(long j) {
            this.OooO0OO = j;
        }

        public void OooOoOO(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
        }

        public void OooOoo(long j) {
            this.OooO0Oo = j;
        }

        public void OooOoo0(long j) {
            this.OooO0o0 = j;
        }
    }

    public static abstract class OooOOOO {
        public void OooO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da C0330OooOooO c0330OooOooO) {
            OooO0oo(canvas, recyclerView);
        }

        @Deprecated
        public void OooO0o(@InterfaceC1485da Rect rect, int i, @InterfaceC1485da RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void OooO0oO(@InterfaceC1485da Rect rect, @InterfaceC1485da View view, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da C0330OooOooO c0330OooOooO) {
            OooO0o(rect, ((C0320OooOOo0) view.getLayoutParams()).OooO0Oo(), recyclerView);
        }

        @Deprecated
        public void OooO0oo(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView) {
        }

        @Deprecated
        public void OooOO0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView) {
        }

        public void OooOO0O(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da C0330OooOooO c0330OooOooO) {
            OooOO0(canvas, recyclerView);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOo, reason: case insensitive filesystem */
    public interface InterfaceC0319OooOOo {
        void OooO0O0(@InterfaceC1485da View view);

        void OooO0Oo(@InterfaceC1485da View view);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOo0, reason: case insensitive filesystem */
    public static class C0320OooOOo0 extends ViewGroup.MarginLayoutParams {
        public AbstractC0333Oooo00o OooO00o;
        public final Rect OooO0O0;
        public boolean OooO0OO;
        public boolean OooO0Oo;

        public C0320OooOOo0(int i, int i2) {
            super(i, i2);
            this.OooO0O0 = new Rect();
            this.OooO0OO = true;
            this.OooO0Oo = false;
        }

        public boolean OooO() {
            return this.OooO00o.OooOooO();
        }

        public int OooO00o() {
            return this.OooO00o.OooOO0();
        }

        public int OooO0O0() {
            return this.OooO00o.OooOOO0();
        }

        @Deprecated
        public int OooO0OO() {
            return this.OooO00o.OooOOO0();
        }

        public int OooO0Oo() {
            return this.OooO00o.OooOOOo();
        }

        public boolean OooO0o() {
            return this.OooO00o.OooOoo();
        }

        @Deprecated
        public int OooO0o0() {
            return this.OooO00o.OooOOo();
        }

        public boolean OooO0oO() {
            return this.OooO00o.OooOoO();
        }

        public boolean OooO0oo() {
            return this.OooO00o.OooOo();
        }

        public C0320OooOOo0(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO0O0 = new Rect();
            this.OooO0OO = true;
            this.OooO0Oo = false;
        }

        public C0320OooOOo0(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO0O0 = new Rect();
            this.OooO0OO = true;
            this.OooO0Oo = false;
        }

        public C0320OooOOo0(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.OooO0O0 = new Rect();
            this.OooO0OO = true;
            this.OooO0Oo = false;
        }

        public C0320OooOOo0(C0320OooOOo0 c0320OooOOo0) {
            super((ViewGroup.LayoutParams) c0320OooOOo0);
            this.OooO0O0 = new Rect();
            this.OooO0OO = true;
            this.OooO0Oo = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOoo, reason: case insensitive filesystem */
    public static abstract class AbstractC0321OooOOoo {
        public abstract boolean OooO00o(int i, int i2);
    }

    public final class OooOo {
        public static final int OooOO0 = 2;
        public final ArrayList<AbstractC0333Oooo00o> OooO00o;
        public ArrayList<AbstractC0333Oooo00o> OooO0O0;
        public final ArrayList<AbstractC0333Oooo00o> OooO0OO;
        public final List<AbstractC0333Oooo00o> OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public C0324OooOo0o OooO0oO;
        public Oooo000 OooO0oo;

        public OooOo() {
            ArrayList<AbstractC0333Oooo00o> arrayList = new ArrayList<>();
            this.OooO00o = arrayList;
            this.OooO0O0 = null;
            this.OooO0OO = new ArrayList<>();
            this.OooO0Oo = Collections.unmodifiableList(arrayList);
            this.OooO0o0 = 2;
            this.OooO0o = 2;
        }

        public AbstractC0333Oooo00o OooO(int i) {
            int size;
            int iOooOOO;
            ArrayList<AbstractC0333Oooo00o> arrayList = this.OooO0O0;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0O0.get(i2);
                    if (!abstractC0333Oooo00o.OoooO00() && abstractC0333Oooo00o.OooOOOo() == i) {
                        abstractC0333Oooo00o.OooO0O0(32);
                        return abstractC0333Oooo00o;
                    }
                }
                if (RecyclerView.this.OooOooo.OooOO0o() && (iOooOOO = RecyclerView.this.OooOo0o.OooOOO(i)) > 0 && iOooOOO < RecyclerView.this.OooOooo.OooO0oO()) {
                    long jOooO0oo = RecyclerView.this.OooOooo.OooO0oo(iOooOOO);
                    for (int i3 = 0; i3 < size; i3++) {
                        AbstractC0333Oooo00o abstractC0333Oooo00o2 = this.OooO0O0.get(i3);
                        if (!abstractC0333Oooo00o2.OoooO00() && abstractC0333Oooo00o2.OooOOO() == jOooO0oo) {
                            abstractC0333Oooo00o2.OooO0O0(32);
                            return abstractC0333Oooo00o2;
                        }
                    }
                }
            }
            return null;
        }

        public void OooO00o(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, boolean z) {
            RecyclerView.OooOoo(abstractC0333Oooo00o);
            View view = abstractC0333Oooo00o.OooO00o;
            C0301OooOo0O c0301OooOo0O = RecyclerView.this.o000000o;
            if (c0301OooOo0O != null) {
                C0918OoooOOo c0918OoooOOoOooOOO = c0301OooOo0O.OooOOO();
                C1864jG.o000OOO(view, c0918OoooOOoOooOOO instanceof C0301OooOo0O.OooO00o ? ((C0301OooOo0O.OooO00o) c0918OoooOOoOooOOO).OooOOO(view) : null);
            }
            if (z) {
                OooO0oo(abstractC0333Oooo00o);
            }
            abstractC0333Oooo00o.OooOOoo = null;
            abstractC0333Oooo00o.OooOOo = null;
            OooOO0().OooOO0o(abstractC0333Oooo00o);
        }

        public final void OooO0O0(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            if (RecyclerView.this.o0000oo()) {
                View view = abstractC0333Oooo00o.OooO00o;
                if (C1864jG.OoooOOo(view) == 0) {
                    C1864jG.o000o0O(view, 1);
                }
                C0301OooOo0O c0301OooOo0O = RecyclerView.this.o000000o;
                if (c0301OooOo0O == null) {
                    return;
                }
                C0918OoooOOo c0918OoooOOoOooOOO = c0301OooOo0O.OooOOO();
                if (c0918OoooOOoOooOOO instanceof C0301OooOo0O.OooO00o) {
                    ((C0301OooOo0O.OooO00o) c0918OoooOOoOooOOO).OooOOOO(view);
                }
                C1864jG.o000OOO(view, c0918OoooOOoOooOOO);
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x005a  */
        public void OooO0OO(@InterfaceC1485da View view, int i) {
            C0320OooOOo0 c0320OooOOo0;
            ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (abstractC0333Oooo00oO0OO00O == null) {
                throw new IllegalArgumentException("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter" + RecyclerView.this.OooooO0());
            }
            int iOooOOO = RecyclerView.this.OooOo0o.OooOOO(i);
            if (iOooOOO < 0 || iOooOOO >= RecyclerView.this.OooOooo.OooO0oO()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iOooOOO + ").state:" + RecyclerView.this.o0Oo0oo.OooO0Oo() + RecyclerView.this.OooooO0());
            }
            Oooo0oO(abstractC0333Oooo00oO0OO00O, iOooOOO, i, Long.MAX_VALUE);
            ViewGroup.LayoutParams layoutParams = abstractC0333Oooo00oO0OO00O.OooO00o.getLayoutParams();
            if (layoutParams != null) {
                if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    c0320OooOOo0 = (C0320OooOOo0) layoutParams;
                } else {
                    layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                }
                c0320OooOOo0.OooO0OO = true;
                c0320OooOOo0.OooO00o = abstractC0333Oooo00oO0OO00O;
                c0320OooOOo0.OooO0Oo = abstractC0333Oooo00oO0OO00O.OooO00o.getParent() == null;
            }
            layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
            c0320OooOOo0 = (C0320OooOOo0) layoutParamsGenerateLayoutParams;
            abstractC0333Oooo00oO0OO00O.OooO00o.setLayoutParams(c0320OooOOo0);
            c0320OooOOo0.OooO0OO = true;
            c0320OooOOo0.OooO00o = abstractC0333Oooo00oO0OO00O;
            c0320OooOOo0.OooO0Oo = abstractC0333Oooo00oO0OO00O.OooO00o.getParent() == null;
        }

        public void OooO0Oo() {
            this.OooO00o.clear();
            Oooo000();
        }

        public void OooO0o() {
            this.OooO00o.clear();
            ArrayList<AbstractC0333Oooo00o> arrayList = this.OooO0O0;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public void OooO0o0() {
            int size = this.OooO0OO.size();
            for (int i = 0; i < size; i++) {
                this.OooO0OO.get(i).OooO0OO();
            }
            int size2 = this.OooO00o.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.OooO00o.get(i2).OooO0OO();
            }
            ArrayList<AbstractC0333Oooo00o> arrayList = this.OooO0O0;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.OooO0O0.get(i3).OooO0OO();
                }
            }
        }

        public int OooO0oO(int i) {
            if (i >= 0 && i < RecyclerView.this.o0Oo0oo.OooO0Oo()) {
                return !RecyclerView.this.o0Oo0oo.OooOO0() ? i : RecyclerView.this.OooOo0o.OooOOO(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.o0Oo0oo.OooO0Oo() + RecyclerView.this.OooooO0());
        }

        public void OooO0oo(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
            InterfaceC0326OooOoO0 interfaceC0326OooOoO0 = RecyclerView.this.Oooo00O;
            if (interfaceC0326OooOoO0 != null) {
                interfaceC0326OooOoO0.OooO00o(abstractC0333Oooo00o);
            }
            int size = RecyclerView.this.Oooo00o.size();
            for (int i = 0; i < size; i++) {
                RecyclerView.this.Oooo00o.get(i).OooO00o(abstractC0333Oooo00o);
            }
            AbstractC0314OooO0oo abstractC0314OooO0oo = RecyclerView.this.OooOooo;
            if (abstractC0314OooO0oo != null) {
                abstractC0314OooO0oo.OooOooo(abstractC0333Oooo00o);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.o0Oo0oo != null) {
                recyclerView.OooOoO0.OooOOo0(abstractC0333Oooo00o);
            }
            if (RecyclerView.o0000O0O) {
                StringBuilder sb = new StringBuilder();
                sb.append("dispatchViewRecycled: ");
                sb.append(abstractC0333Oooo00o);
            }
        }

        public C0324OooOo0o OooOO0() {
            if (this.OooO0oO == null) {
                this.OooO0oO = new C0324OooOo0o();
                OooOo0O();
            }
            return this.OooO0oO;
        }

        public int OooOO0O() {
            return this.OooO00o.size();
        }

        @InterfaceC1485da
        public List<AbstractC0333Oooo00o> OooOO0o() {
            return this.OooO0Oo;
        }

        public AbstractC0333Oooo00o OooOOO(int i, boolean z) {
            View viewOooO0o0;
            int size = this.OooO00o.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO00o.get(i2);
                if (!abstractC0333Oooo00o.OoooO00() && abstractC0333Oooo00o.OooOOOo() == i && !abstractC0333Oooo00o.OooOo() && (RecyclerView.this.o0Oo0oo.OooO0oo || !abstractC0333Oooo00o.OooOoO())) {
                    abstractC0333Oooo00o.OooO0O0(32);
                    return abstractC0333Oooo00o;
                }
            }
            if (!z && (viewOooO0o0 = RecyclerView.this.OooOo.OooO0o0(i)) != null) {
                AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(viewOooO0o0);
                RecyclerView.this.OooOo.OooOOoo(viewOooO0o0);
                int iOooOOO0 = RecyclerView.this.OooOo.OooOOO0(viewOooO0o0);
                if (iOooOOO0 != -1) {
                    RecyclerView.this.OooOo.OooO0Oo(iOooOOO0);
                    Oooo0O0(viewOooO0o0);
                    abstractC0333Oooo00oO0OO00O.OooO0O0(8224);
                    return abstractC0333Oooo00oO0OO00O;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + abstractC0333Oooo00oO0OO00O + RecyclerView.this.OooooO0());
            }
            int size2 = this.OooO0OO.size();
            for (int i3 = 0; i3 < size2; i3++) {
                AbstractC0333Oooo00o abstractC0333Oooo00o2 = this.OooO0OO.get(i3);
                if (!abstractC0333Oooo00o2.OooOo() && abstractC0333Oooo00o2.OooOOOo() == i && !abstractC0333Oooo00o2.OooOo0O()) {
                    if (!z) {
                        this.OooO0OO.remove(i3);
                    }
                    if (RecyclerView.o0000O0O) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("getScrapOrHiddenOrCachedHolderForPosition(");
                        sb.append(i);
                        sb.append(") found match in cache: ");
                        sb.append(abstractC0333Oooo00o2);
                    }
                    return abstractC0333Oooo00o2;
                }
            }
            return null;
        }

        public AbstractC0333Oooo00o OooOOO0(long j, int i, boolean z) {
            for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
                AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO00o.get(size);
                if (abstractC0333Oooo00o.OooOOO() == j && !abstractC0333Oooo00o.OoooO00()) {
                    if (i == abstractC0333Oooo00o.OooOOOO()) {
                        abstractC0333Oooo00o.OooO0O0(32);
                        if (abstractC0333Oooo00o.OooOoO() && !RecyclerView.this.o0Oo0oo.OooOO0()) {
                            abstractC0333Oooo00o.Oooo0O0(2, 14);
                        }
                        return abstractC0333Oooo00o;
                    }
                    if (!z) {
                        this.OooO00o.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC0333Oooo00o.OooO00o, false);
                        OooOooo(abstractC0333Oooo00o.OooO00o);
                    }
                }
            }
            int size2 = this.OooO0OO.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC0333Oooo00o abstractC0333Oooo00o2 = this.OooO0OO.get(size2);
                if (abstractC0333Oooo00o2.OooOOO() == j && !abstractC0333Oooo00o2.OooOo0O()) {
                    if (i == abstractC0333Oooo00o2.OooOOOO()) {
                        if (!z) {
                            this.OooO0OO.remove(size2);
                        }
                        return abstractC0333Oooo00o2;
                    }
                    if (!z) {
                        Oooo00O(size2);
                        return null;
                    }
                }
            }
        }

        public View OooOOOO(int i) {
            return this.OooO00o.get(i).OooO00o;
        }

        @InterfaceC1485da
        public View OooOOOo(int i) {
            return OooOOo0(i, false);
        }

        public final void OooOOo(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    OooOOo((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public View OooOOo0(int i, boolean z) {
            return Oooo0oo(i, z, Long.MAX_VALUE).OooO00o;
        }

        public final void OooOOoo(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            View view = abstractC0333Oooo00o.OooO00o;
            if (view instanceof ViewGroup) {
                OooOOo((ViewGroup) view, false);
            }
        }

        public void OooOo(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.OooO0OO.size();
            for (int i7 = 0; i7 < size; i7++) {
                AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0OO.get(i7);
                if (abstractC0333Oooo00o != null && (i6 = abstractC0333Oooo00o.OooO0OO) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        abstractC0333Oooo00o.OooOooo(i2 - i, false);
                    } else {
                        abstractC0333Oooo00o.OooOooo(i3, false);
                    }
                    if (RecyclerView.o0000O0O) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("offsetPositionRecordsForMove cached child ");
                        sb.append(i7);
                        sb.append(" holder ");
                        sb.append(abstractC0333Oooo00o);
                    }
                }
            }
        }

        public void OooOo0() {
            int size = this.OooO0OO.size();
            for (int i = 0; i < size; i++) {
                AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0OO.get(i);
                if (abstractC0333Oooo00o != null) {
                    abstractC0333Oooo00o.OooO0O0(6);
                    abstractC0333Oooo00o.OooO00o(null);
                }
            }
            AbstractC0314OooO0oo abstractC0314OooO0oo = RecyclerView.this.OooOooo;
            if (abstractC0314OooO0oo == null || !abstractC0314OooO0oo.OooOO0o()) {
                Oooo000();
            }
        }

        public void OooOo00() {
            int size = this.OooO0OO.size();
            for (int i = 0; i < size; i++) {
                C0320OooOOo0 c0320OooOOo0 = (C0320OooOOo0) this.OooO0OO.get(i).OooO00o.getLayoutParams();
                if (c0320OooOOo0 != null) {
                    c0320OooOOo0.OooO0OO = true;
                }
            }
        }

        public final void OooOo0O() {
            if (this.OooO0oO != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.OooOooo == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.OooO0oO.OooO0O0(RecyclerView.this.OooOooo);
            }
        }

        public void OooOo0o(int i, int i2) {
            int size = this.OooO0OO.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0OO.get(i3);
                if (abstractC0333Oooo00o != null && abstractC0333Oooo00o.OooO0OO >= i) {
                    if (RecyclerView.o0000O0O) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("offsetPositionRecordsForInsert cached ");
                        sb.append(i3);
                        sb.append(" holder ");
                        sb.append(abstractC0333Oooo00o);
                        sb.append(" now at position ");
                        sb.append(abstractC0333Oooo00o.OooO0OO + i2);
                    }
                    abstractC0333Oooo00o.OooOooo(i2, false);
                }
            }
        }

        public void OooOoO(AbstractC0314OooO0oo<?> abstractC0314OooO0oo, AbstractC0314OooO0oo<?> abstractC0314OooO0oo2, boolean z) {
            OooO0Oo();
            OooOooO(abstractC0314OooO0oo, true);
            OooOO0().OooOO0O(abstractC0314OooO0oo, abstractC0314OooO0oo2, z);
            OooOo0O();
        }

        public void OooOoO0(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
                AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0OO.get(size);
                if (abstractC0333Oooo00o != null) {
                    int i4 = abstractC0333Oooo00o.OooO0OO;
                    if (i4 >= i3) {
                        if (RecyclerView.o0000O0O) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("offsetPositionRecordsForRemove cached ");
                            sb.append(size);
                            sb.append(" holder ");
                            sb.append(abstractC0333Oooo00o);
                            sb.append(" now at position ");
                            sb.append(abstractC0333Oooo00o.OooO0OO - i2);
                        }
                        abstractC0333Oooo00o.OooOooo(-i2, z);
                    } else if (i4 >= i) {
                        abstractC0333Oooo00o.OooO0O0(8);
                        Oooo00O(size);
                    }
                }
            }
        }

        public void OooOoOO() {
            OooOo0O();
        }

        public final void OooOoo(AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
            OooOooO(abstractC0314OooO0oo, false);
        }

        public void OooOoo0() {
            for (int i = 0; i < this.OooO0OO.size(); i++) {
                C5423wg.OooO0O0(this.OooO0OO.get(i).OooO00o);
            }
            OooOoo(RecyclerView.this.OooOooo);
        }

        public final void OooOooO(AbstractC0314OooO0oo<?> abstractC0314OooO0oo, boolean z) {
            C0324OooOo0o c0324OooOo0o = this.OooO0oO;
            if (c0324OooOo0o != null) {
                c0324OooOo0o.OooO0o0(abstractC0314OooO0oo, z);
            }
        }

        public void OooOooo(View view) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            abstractC0333Oooo00oO0OO00O.OooOOO = null;
            abstractC0333Oooo00oO0OO00O.OooOOOO = false;
            abstractC0333Oooo00oO0OO00O.OooO0o0();
            Oooo0(abstractC0333Oooo00oO0OO00O);
        }

        public void Oooo(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            (abstractC0333Oooo00o.OooOOOO ? this.OooO0O0 : this.OooO00o).remove(abstractC0333Oooo00o);
            abstractC0333Oooo00o.OooOOO = null;
            abstractC0333Oooo00o.OooOOOO = false;
            abstractC0333Oooo00o.OooO0o0();
        }

        public void Oooo0(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            boolean z;
            boolean z2 = false;
            boolean z3 = true;
            if (abstractC0333Oooo00o.OooOoOO() || abstractC0333Oooo00o.OooO00o.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(abstractC0333Oooo00o.OooOoOO());
                sb.append(" isAttached:");
                sb.append(abstractC0333Oooo00o.OooO00o.getParent() != null);
                sb.append(RecyclerView.this.OooooO0());
                throw new IllegalArgumentException(sb.toString());
            }
            if (abstractC0333Oooo00o.OooOoo0()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC0333Oooo00o + RecyclerView.this.OooooO0());
            }
            if (abstractC0333Oooo00o.Oooo0oO()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.OooooO0());
            }
            boolean zOooO0oo = abstractC0333Oooo00o.OooO0oo();
            AbstractC0314OooO0oo abstractC0314OooO0oo = RecyclerView.this.OooOooo;
            boolean z4 = abstractC0314OooO0oo != null && zOooO0oo && abstractC0314OooO0oo.OooOoo0(abstractC0333Oooo00o);
            if (RecyclerView.o0000O0 && this.OooO0OO.contains(abstractC0333Oooo00o)) {
                throw new IllegalArgumentException("cached view received recycle internal? " + abstractC0333Oooo00o + RecyclerView.this.OooooO0());
            }
            if (z4 || abstractC0333Oooo00o.OooOoO0()) {
                if (this.OooO0o <= 0 || abstractC0333Oooo00o.OooOo00(526)) {
                    z = false;
                } else {
                    int size = this.OooO0OO.size();
                    if (size >= this.OooO0o && size > 0) {
                        Oooo00O(0);
                        size--;
                    }
                    if (RecyclerView.o0000OoO && size > 0 && !RecyclerView.this.o0OOO0o.OooO0Oo(abstractC0333Oooo00o.OooO0OO)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.o0OOO0o.OooO0Oo(this.OooO0OO.get(i).OooO0OO)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.OooO0OO.add(size, abstractC0333Oooo00o);
                    z = true;
                }
                if (z) {
                    z2 = z;
                } else {
                    OooO00o(abstractC0333Oooo00o, true);
                    z2 = z;
                }
                RecyclerView.this.OooOoO0.OooOOo0(abstractC0333Oooo00o);
                if (z2 && !z3 && zOooO0oo) {
                    C5423wg.OooO0O0(abstractC0333Oooo00o.OooO00o);
                    abstractC0333Oooo00o.OooOOoo = null;
                    abstractC0333Oooo00o.OooOOo = null;
                    return;
                }
                return;
            }
            if (RecyclerView.o0000O0O) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists");
                sb2.append(RecyclerView.this.OooooO0());
            }
            z3 = false;
            RecyclerView.this.OooOoO0.OooOOo0(abstractC0333Oooo00o);
            if (z2) {
            }
        }

        public void Oooo000() {
            for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
                Oooo00O(size);
            }
            this.OooO0OO.clear();
            if (RecyclerView.o0000OoO) {
                RecyclerView.this.o0OOO0o.OooO0O0();
            }
        }

        public void Oooo00O(int i) {
            if (RecyclerView.o0000O0O) {
                StringBuilder sb = new StringBuilder();
                sb.append("Recycling cached view at index ");
                sb.append(i);
            }
            AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0OO.get(i);
            if (RecyclerView.o0000O0O) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CachedViewHolder to be recycled: ");
                sb2.append(abstractC0333Oooo00o);
            }
            OooO00o(abstractC0333Oooo00o, true);
            this.OooO0OO.remove(i);
        }

        public void Oooo00o(@InterfaceC1485da View view) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (abstractC0333Oooo00oO0OO00O.OooOoo0()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (abstractC0333Oooo00oO0OO00O.OooOoOO()) {
                abstractC0333Oooo00oO0OO00O.Oooo();
            } else if (abstractC0333Oooo00oO0OO00O.OoooO00()) {
                abstractC0333Oooo00oO0OO00O.OooO0o0();
            }
            Oooo0(abstractC0333Oooo00oO0OO00O);
            if (RecyclerView.this.Oooooo0 == null || abstractC0333Oooo00oO0OO00O.OooOoO0()) {
                return;
            }
            RecyclerView.this.Oooooo0.OooOO0O(abstractC0333Oooo00oO0OO00O);
        }

        public void Oooo0O0(View view) {
            ArrayList<AbstractC0333Oooo00o> arrayList;
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (!abstractC0333Oooo00oO0OO00O.OooOo00(12) && abstractC0333Oooo00oO0OO00O.OooOoo() && !RecyclerView.this.OooOoOO(abstractC0333Oooo00oO0OO00O)) {
                if (this.OooO0O0 == null) {
                    this.OooO0O0 = new ArrayList<>();
                }
                abstractC0333Oooo00oO0OO00O.Oooo0o0(this, true);
                arrayList = this.OooO0O0;
            } else {
                if (abstractC0333Oooo00oO0OO00O.OooOo() && !abstractC0333Oooo00oO0OO00O.OooOoO() && !RecyclerView.this.OooOooo.OooOO0o()) {
                    throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.OooooO0());
                }
                abstractC0333Oooo00oO0OO00O.Oooo0o0(this, false);
                arrayList = this.OooO00o;
            }
            arrayList.add(abstractC0333Oooo00oO0OO00O);
        }

        public void Oooo0OO(C0324OooOo0o c0324OooOo0o) {
            OooOoo(RecyclerView.this.OooOooo);
            C0324OooOo0o c0324OooOo0o2 = this.OooO0oO;
            if (c0324OooOo0o2 != null) {
                c0324OooOo0o2.OooO0Oo();
            }
            this.OooO0oO = c0324OooOo0o;
            if (c0324OooOo0o != null && RecyclerView.this.getAdapter() != null) {
                this.OooO0oO.OooO00o();
            }
            OooOo0O();
        }

        public void Oooo0o(int i) {
            this.OooO0o0 = i;
            OoooO00();
        }

        public void Oooo0o0(Oooo000 oooo000) {
            this.OooO0oo = oooo000;
        }

        public final boolean Oooo0oO(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, int i, int i2, long j) {
            abstractC0333Oooo00o.OooOOoo = null;
            abstractC0333Oooo00o.OooOOo = RecyclerView.this;
            int iOooOOOO = abstractC0333Oooo00o.OooOOOO();
            long nanoTime = RecyclerView.this.getNanoTime();
            boolean z = false;
            if (j != Long.MAX_VALUE && !this.OooO0oO.OooOOOo(iOooOOOO, nanoTime, j)) {
                return false;
            }
            if (abstractC0333Oooo00o.OooOoo0()) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.attachViewToParent(abstractC0333Oooo00o.OooO00o, recyclerView.getChildCount(), abstractC0333Oooo00o.OooO00o.getLayoutParams());
                z = true;
            }
            RecyclerView.this.OooOooo.OooO0OO(abstractC0333Oooo00o, i);
            if (z) {
                RecyclerView.this.detachViewFromParent(abstractC0333Oooo00o.OooO00o);
            }
            this.OooO0oO.OooO0o(abstractC0333Oooo00o.OooOOOO(), RecyclerView.this.getNanoTime() - nanoTime);
            OooO0O0(abstractC0333Oooo00o);
            if (RecyclerView.this.o0Oo0oo.OooOO0()) {
                abstractC0333Oooo00o.OooO0oO = i2;
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0200  */
        /* JADX WARN: Code duplicated, block: B:109:0x0242  */
        /* JADX WARN: Code duplicated, block: B:111:0x0250  */
        /* JADX WARN: Code duplicated, block: B:113:0x0258  */
        /* JADX WARN: Code duplicated, block: B:114:0x025f  */
        /* JADX WARN: Code duplicated, block: B:117:0x0265 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:119:0x0268  */
        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:75:0x0162 A[PHI: r1 r4
          0x0162: PHI (r1v12 androidx.recyclerview.widget.RecyclerView$Oooo00o) = (r1v11 androidx.recyclerview.widget.RecyclerView$Oooo00o), (r1v33 androidx.recyclerview.widget.RecyclerView$Oooo00o) binds: [B:28:0x005d, B:62:0x0118] A[DONT_GENERATE, DONT_INLINE]
          0x0162: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:62:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:85:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:91:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:93:0x01ed  */
        @InterfaceC0711Ka
        public AbstractC0333Oooo00o Oooo0oo(int i, boolean z, long j) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0Oo0oo;
            boolean z2;
            AbstractC0333Oooo00o abstractC0333Oooo00o;
            boolean z3;
            boolean zOooo0oO;
            ViewGroup.LayoutParams layoutParams;
            C0320OooOOo0 c0320OooOOo0;
            ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
            int iOooOOO;
            RecyclerView recyclerViewO0OoOo0;
            Oooo000 oooo000;
            View viewOooO00o;
            if (i < 0 || i >= RecyclerView.this.o0Oo0oo.OooO0Oo()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i + C5333v7.OooO0OO + i + "). Item count:" + RecyclerView.this.o0Oo0oo.OooO0Oo() + RecyclerView.this.OooooO0());
            }
            if (RecyclerView.this.o0Oo0oo.OooOO0()) {
                abstractC0333Oooo00oO0Oo0oo = OooO(i);
                z2 = abstractC0333Oooo00oO0Oo0oo != null;
                if (abstractC0333Oooo00oO0Oo0oo == null && (abstractC0333Oooo00oO0Oo0oo = OooOOO(i, z)) != null) {
                    if (OoooO0(abstractC0333Oooo00oO0Oo0oo)) {
                        z2 = true;
                    } else {
                        if (!z) {
                            abstractC0333Oooo00oO0Oo0oo.OooO0O0(4);
                            if (abstractC0333Oooo00oO0Oo0oo.OooOoOO()) {
                                RecyclerView.this.removeDetachedView(abstractC0333Oooo00oO0Oo0oo.OooO00o, false);
                                abstractC0333Oooo00oO0Oo0oo.Oooo();
                            } else if (abstractC0333Oooo00oO0Oo0oo.OoooO00()) {
                                abstractC0333Oooo00oO0Oo0oo.OooO0o0();
                            }
                            Oooo0(abstractC0333Oooo00oO0Oo0oo);
                        }
                        abstractC0333Oooo00oO0Oo0oo = null;
                    }
                }
                if (abstractC0333Oooo00oO0Oo0oo == null) {
                    abstractC0333Oooo00o = abstractC0333Oooo00oO0Oo0oo;
                } else {
                    iOooOOO = RecyclerView.this.OooOo0o.OooOOO(i);
                    if (iOooOOO >= 0 || iOooOOO >= RecyclerView.this.OooOooo.OooO0oO()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iOooOOO + ").state:" + RecyclerView.this.o0Oo0oo.OooO0Oo() + RecyclerView.this.OooooO0());
                    }
                    int iOooO = RecyclerView.this.OooOooo.OooO(iOooOOO);
                    if (RecyclerView.this.OooOooo.OooOO0o() && (abstractC0333Oooo00oO0Oo0oo = OooOOO0(RecyclerView.this.OooOooo.OooO0oo(iOooOOO), iOooO, z)) != null) {
                        abstractC0333Oooo00oO0Oo0oo.OooO0OO = iOooOOO;
                        z2 = true;
                    }
                    if (abstractC0333Oooo00oO0Oo0oo == null && (oooo000 = this.OooO0oo) != null && (viewOooO00o = oooo000.OooO00o(this, i, iOooO)) != null) {
                        abstractC0333Oooo00oO0Oo0oo = RecyclerView.this.o0Oo0oo(viewOooO00o);
                        if (abstractC0333Oooo00oO0Oo0oo == null) {
                            throw new IllegalArgumentException("getViewForPositionAndType returned a view which does not have a ViewHolder" + RecyclerView.this.OooooO0());
                        }
                        if (abstractC0333Oooo00oO0Oo0oo.Oooo0oO()) {
                            throw new IllegalArgumentException("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view." + RecyclerView.this.OooooO0());
                        }
                    }
                    if (abstractC0333Oooo00oO0Oo0oo == null) {
                        if (RecyclerView.o0000O0O) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("tryGetViewHolderForPositionByDeadline(");
                            sb.append(i);
                            sb.append(") fetching from shared pool");
                        }
                        AbstractC0333Oooo00o abstractC0333Oooo00oOooO0oo = OooOO0().OooO0oo(iOooO);
                        if (abstractC0333Oooo00oOooO0oo != null) {
                            abstractC0333Oooo00oOooO0oo.Oooo00o();
                            if (RecyclerView.o0000OOo) {
                                OooOOoo(abstractC0333Oooo00oOooO0oo);
                            }
                        }
                        abstractC0333Oooo00oO0Oo0oo = abstractC0333Oooo00oOooO0oo;
                    }
                    if (abstractC0333Oooo00oO0Oo0oo == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j != Long.MAX_VALUE && !this.OooO0oO.OooOOo0(iOooO, nanoTime, j)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        AbstractC0333Oooo00o abstractC0333Oooo00oOooO0o0 = recyclerView.OooOooo.OooO0o0(recyclerView, iOooO);
                        if (RecyclerView.o0000OoO && (recyclerViewO0OoOo0 = RecyclerView.o0OoOo0(abstractC0333Oooo00oOooO0o0.OooO00o)) != null) {
                            abstractC0333Oooo00oOooO0o0.OooO0O0 = new WeakReference<>(recyclerViewO0OoOo0);
                        }
                        this.OooO0oO.OooO0oO(iOooO, RecyclerView.this.getNanoTime() - nanoTime);
                        boolean z4 = RecyclerView.o0000O0O;
                        abstractC0333Oooo00o = abstractC0333Oooo00oOooO0o0;
                    } else {
                        abstractC0333Oooo00o = abstractC0333Oooo00oO0Oo0oo;
                    }
                }
                z3 = z2;
                if (z3 && !RecyclerView.this.o0Oo0oo.OooOO0() && abstractC0333Oooo00o.OooOo00(8192)) {
                    abstractC0333Oooo00o.Oooo0O0(0, 8192);
                    if (RecyclerView.this.o0Oo0oo.OooOO0O) {
                        int iOooO0o0 = OooOOO0.OooO0o0(abstractC0333Oooo00o) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.o000Oo0(abstractC0333Oooo00o, recyclerView2.Oooooo0.OooOo0o(recyclerView2.o0Oo0oo, abstractC0333Oooo00o, iOooO0o0, abstractC0333Oooo00o.OooOOoo()));
                    }
                }
                if (RecyclerView.this.o0Oo0oo.OooOO0() || !abstractC0333Oooo00o.OooOo0o()) {
                    if (abstractC0333Oooo00o.OooOo0o() || abstractC0333Oooo00o.OooOooO() || abstractC0333Oooo00o.OooOo()) {
                        if (!RecyclerView.o0000O0 && abstractC0333Oooo00o.OooOoO()) {
                            throw new IllegalStateException("Removed holder should be bound and it should come here only in pre-layout. Holder: " + abstractC0333Oooo00o + RecyclerView.this.OooooO0());
                        }
                        zOooo0oO = Oooo0oO(abstractC0333Oooo00o, RecyclerView.this.OooOo0o.OooOOO(i), i, j);
                    }
                    layoutParams = abstractC0333Oooo00o.OooO00o.getLayoutParams();
                    if (layoutParams != null) {
                        if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                            c0320OooOOo0 = (C0320OooOOo0) layoutParams;
                        } else {
                            layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                        }
                        c0320OooOOo0.OooO00o = abstractC0333Oooo00o;
                        c0320OooOOo0.OooO0Oo = !z3 && zOooo0oO;
                        return abstractC0333Oooo00o;
                    }
                    layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                    c0320OooOOo0 = (C0320OooOOo0) layoutParamsGenerateLayoutParams;
                    abstractC0333Oooo00o.OooO00o.setLayoutParams(c0320OooOOo0);
                    c0320OooOOo0.OooO00o = abstractC0333Oooo00o;
                    c0320OooOOo0.OooO0Oo = !z3 && zOooo0oO;
                    return abstractC0333Oooo00o;
                }
                abstractC0333Oooo00o.OooO0oO = i;
                zOooo0oO = false;
                layoutParams = abstractC0333Oooo00o.OooO00o.getLayoutParams();
                if (layoutParams != null) {
                    if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                    } else {
                        c0320OooOOo0 = (C0320OooOOo0) layoutParams;
                    }
                    c0320OooOOo0.OooO00o = abstractC0333Oooo00o;
                    c0320OooOOo0.OooO0Oo = !z3 && zOooo0oO;
                    return abstractC0333Oooo00o;
                }
                layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                c0320OooOOo0 = (C0320OooOOo0) layoutParamsGenerateLayoutParams;
                abstractC0333Oooo00o.OooO00o.setLayoutParams(c0320OooOOo0);
                c0320OooOOo0.OooO00o = abstractC0333Oooo00o;
                c0320OooOOo0.OooO0Oo = !z3 && zOooo0oO;
                return abstractC0333Oooo00o;
            }
            abstractC0333Oooo00oO0Oo0oo = null;
            if (abstractC0333Oooo00oO0Oo0oo == null) {
                if (OoooO0(abstractC0333Oooo00oO0Oo0oo)) {
                    if (!z) {
                        abstractC0333Oooo00oO0Oo0oo.OooO0O0(4);
                        if (abstractC0333Oooo00oO0Oo0oo.OooOoOO()) {
                            RecyclerView.this.removeDetachedView(abstractC0333Oooo00oO0Oo0oo.OooO00o, false);
                            abstractC0333Oooo00oO0Oo0oo.Oooo();
                        } else if (abstractC0333Oooo00oO0Oo0oo.OoooO00()) {
                            abstractC0333Oooo00oO0Oo0oo.OooO0o0();
                        }
                        Oooo0(abstractC0333Oooo00oO0Oo0oo);
                    }
                    abstractC0333Oooo00oO0Oo0oo = null;
                } else {
                    z2 = true;
                }
            }
            if (abstractC0333Oooo00oO0Oo0oo == null) {
                iOooOOO = RecyclerView.this.OooOo0o.OooOOO(i);
                if (iOooOOO >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iOooOOO + ").state:" + RecyclerView.this.o0Oo0oo.OooO0Oo() + RecyclerView.this.OooooO0());
            }
            abstractC0333Oooo00o = abstractC0333Oooo00oO0Oo0oo;
            z3 = z2;
            if (z3) {
                abstractC0333Oooo00o.Oooo0O0(0, 8192);
                if (RecyclerView.this.o0Oo0oo.OooOO0O) {
                    int iOooO0o1 = OooOOO0.OooO0o0(abstractC0333Oooo00o) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.o000Oo0(abstractC0333Oooo00o, recyclerView3.Oooooo0.OooOo0o(recyclerView3.o0Oo0oo, abstractC0333Oooo00o, iOooO0o1, abstractC0333Oooo00o.OooOOoo()));
                }
            }
            if (RecyclerView.this.o0Oo0oo.OooOO0()) {
                if (abstractC0333Oooo00o.OooOo0o()) {
                }
                if (!RecyclerView.o0000O0) {
                }
                zOooo0oO = Oooo0oO(abstractC0333Oooo00o, RecyclerView.this.OooOo0o.OooOOO(i), i, j);
            } else {
                if (abstractC0333Oooo00o.OooOo0o()) {
                }
                if (!RecyclerView.o0000O0) {
                }
                zOooo0oO = Oooo0oO(abstractC0333Oooo00o, RecyclerView.this.OooOo0o.OooOOO(i), i, j);
            }
            layoutParams = abstractC0333Oooo00o.OooO00o.getLayoutParams();
            if (layoutParams != null) {
                if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                } else {
                    c0320OooOOo0 = (C0320OooOOo0) layoutParams;
                }
                c0320OooOOo0.OooO00o = abstractC0333Oooo00o;
                c0320OooOOo0.OooO0Oo = !z3 && zOooo0oO;
                return abstractC0333Oooo00o;
            }
            layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
            c0320OooOOo0 = (C0320OooOOo0) layoutParamsGenerateLayoutParams;
            abstractC0333Oooo00o.OooO00o.setLayoutParams(c0320OooOOo0);
            c0320OooOOo0.OooO00o = abstractC0333Oooo00o;
            c0320OooOOo0.OooO0Oo = !z3 && zOooo0oO;
            return abstractC0333Oooo00o;
        }

        public boolean OoooO0(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            if (abstractC0333Oooo00o.OooOoO()) {
                if (!RecyclerView.o0000O0 || RecyclerView.this.o0Oo0oo.OooOO0()) {
                    return RecyclerView.this.o0Oo0oo.OooOO0();
                }
                throw new IllegalStateException("should not receive a removed view unless it is pre layout" + RecyclerView.this.OooooO0());
            }
            int i = abstractC0333Oooo00o.OooO0OO;
            if (i >= 0 && i < RecyclerView.this.OooOooo.OooO0oO()) {
                if (RecyclerView.this.o0Oo0oo.OooOO0() || RecyclerView.this.OooOooo.OooO(abstractC0333Oooo00o.OooO0OO) == abstractC0333Oooo00o.OooOOOO()) {
                    return !RecyclerView.this.OooOooo.OooOO0o() || abstractC0333Oooo00o.OooOOO() == RecyclerView.this.OooOooo.OooO0oo(abstractC0333Oooo00o.OooO0OO);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC0333Oooo00o + RecyclerView.this.OooooO0());
        }

        public void OoooO00() {
            AbstractC0317OooOOOo abstractC0317OooOOOo = RecyclerView.this.Oooo000;
            this.OooO0o = this.OooO0o0 + (abstractC0317OooOOOo != null ? abstractC0317OooOOOo.OooOOO0 : 0);
            for (int size = this.OooO0OO.size() - 1; size >= 0 && this.OooO0OO.size() > this.OooO0o; size--) {
                Oooo00O(size);
            }
        }

        public void OoooO0O(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
                AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooO0OO.get(size);
                if (abstractC0333Oooo00o != null && (i3 = abstractC0333Oooo00o.OooO0OO) >= i && i3 < i4) {
                    abstractC0333Oooo00o.OooO0O0(2);
                    Oooo00O(size);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOo0, reason: case insensitive filesystem */
    public static abstract class AbstractC0322OooOo0 {
        public void OooO00o(@InterfaceC1485da RecyclerView recyclerView, int i) {
        }

        public void OooO0O0(@InterfaceC1485da RecyclerView recyclerView, int i, int i2) {
        }
    }

    public interface OooOo00 {
        void OooO00o(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da MotionEvent motionEvent);

        boolean OooO0OO(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da MotionEvent motionEvent);

        void OooO0o0(boolean z);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOo0O, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0323OooOo0O {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOo0o, reason: case insensitive filesystem */
    public static class C0324OooOo0o {
        public static final int OooO0Oo = 5;
        public SparseArray<OooO00o> OooO00o = new SparseArray<>();
        public int OooO0O0 = 0;
        public Set<AbstractC0314OooO0oo<?>> OooO0OO = Collections.newSetFromMap(new IdentityHashMap());

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOo0o$OooO00o */
        public static class OooO00o {
            public final ArrayList<AbstractC0333Oooo00o> OooO00o = new ArrayList<>();
            public int OooO0O0 = 5;
            public long OooO0OO = 0;
            public long OooO0Oo = 0;
        }

        public int OooO(int i) {
            return OooOO0(i).OooO00o.size();
        }

        public void OooO00o() {
            this.OooO0O0++;
        }

        public void OooO0O0(@InterfaceC1485da AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
            this.OooO0OO.add(abstractC0314OooO0oo);
        }

        public void OooO0OO() {
            for (int i = 0; i < this.OooO00o.size(); i++) {
                OooO00o oooO00oValueAt = this.OooO00o.valueAt(i);
                Iterator<AbstractC0333Oooo00o> it = oooO00oValueAt.OooO00o.iterator();
                while (it.hasNext()) {
                    C5423wg.OooO0O0(it.next().OooO00o);
                }
                oooO00oValueAt.OooO00o.clear();
            }
        }

        public void OooO0Oo() {
            this.OooO0O0--;
        }

        public void OooO0o(int i, long j) {
            OooO00o oooO00oOooOO0 = OooOO0(i);
            oooO00oOooOO0.OooO0Oo = OooOOO0(oooO00oOooOO0.OooO0Oo, j);
        }

        public void OooO0o0(@InterfaceC1485da AbstractC0314OooO0oo<?> abstractC0314OooO0oo, boolean z) {
            this.OooO0OO.remove(abstractC0314OooO0oo);
            if (this.OooO0OO.size() != 0 || z) {
                return;
            }
            for (int i = 0; i < this.OooO00o.size(); i++) {
                SparseArray<OooO00o> sparseArray = this.OooO00o;
                ArrayList<AbstractC0333Oooo00o> arrayList = sparseArray.get(sparseArray.keyAt(i)).OooO00o;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    C5423wg.OooO0O0(arrayList.get(i2).OooO00o);
                }
            }
        }

        public void OooO0oO(int i, long j) {
            OooO00o oooO00oOooOO0 = OooOO0(i);
            oooO00oOooOO0.OooO0OO = OooOOO0(oooO00oOooOO0.OooO0OO, j);
        }

        @InterfaceC0711Ka
        public AbstractC0333Oooo00o OooO0oo(int i) {
            OooO00o oooO00o = this.OooO00o.get(i);
            if (oooO00o == null || oooO00o.OooO00o.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC0333Oooo00o> arrayList = oooO00o.OooO00o;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).OooOo0O()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        public final OooO00o OooOO0(int i) {
            OooO00o oooO00o = this.OooO00o.get(i);
            if (oooO00o != null) {
                return oooO00o;
            }
            OooO00o oooO00o2 = new OooO00o();
            this.OooO00o.put(i, oooO00o2);
            return oooO00o2;
        }

        public void OooOO0O(AbstractC0314OooO0oo<?> abstractC0314OooO0oo, AbstractC0314OooO0oo<?> abstractC0314OooO0oo2, boolean z) {
            if (abstractC0314OooO0oo != null) {
                OooO0Oo();
            }
            if (!z && this.OooO0O0 == 0) {
                OooO0OO();
            }
            if (abstractC0314OooO0oo2 != null) {
                OooO00o();
            }
        }

        public void OooOO0o(AbstractC0333Oooo00o abstractC0333Oooo00o) {
            int iOooOOOO = abstractC0333Oooo00o.OooOOOO();
            ArrayList<AbstractC0333Oooo00o> arrayList = OooOO0(iOooOOOO).OooO00o;
            if (this.OooO00o.get(iOooOOOO).OooO0O0 <= arrayList.size()) {
                C5423wg.OooO0O0(abstractC0333Oooo00o.OooO00o);
            } else {
                if (RecyclerView.o0000O0 && arrayList.contains(abstractC0333Oooo00o)) {
                    throw new IllegalArgumentException("this scrap item already exists");
                }
                abstractC0333Oooo00o.Oooo00o();
                arrayList.add(abstractC0333Oooo00o);
            }
        }

        public void OooOOO(int i, int i2) {
            OooO00o oooO00oOooOO0 = OooOO0(i);
            oooO00oOooOO0.OooO0O0 = i2;
            ArrayList<AbstractC0333Oooo00o> arrayList = oooO00oOooOO0.OooO00o;
            while (arrayList.size() > i2) {
                arrayList.remove(arrayList.size() - 1);
            }
        }

        public long OooOOO0(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        public int OooOOOO() {
            int size = 0;
            for (int i = 0; i < this.OooO00o.size(); i++) {
                ArrayList<AbstractC0333Oooo00o> arrayList = this.OooO00o.valueAt(i).OooO00o;
                if (arrayList != null) {
                    size += arrayList.size();
                }
            }
            return size;
        }

        public boolean OooOOOo(int i, long j, long j2) {
            long j3 = OooOO0(i).OooO0Oo;
            return j3 == 0 || j + j3 < j2;
        }

        public boolean OooOOo0(int i, long j, long j2) {
            long j3 = OooOO0(i).OooO0OO;
            return j3 == 0 || j + j3 < j2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOoO, reason: case insensitive filesystem */
    public class C0325OooOoO extends OooOO0 {
        public C0325OooOoO() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO00o() {
            RecyclerView.this.OooOoO(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.o0Oo0oo.OooO0oO = true;
            recyclerView.o000Ooo(true);
            if (RecyclerView.this.OooOo0o.OooOOo0()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0OO(int i, int i2, Object obj) {
            RecyclerView.this.OooOoO(null);
            if (RecyclerView.this.OooOo0o.OooOOoo(i, i2, obj)) {
                OooO0oo();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0Oo(int i, int i2) {
            RecyclerView.this.OooOoO(null);
            if (RecyclerView.this.OooOo0o.OooOo00(i, i2)) {
                OooO0oo();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0o(int i, int i2) {
            RecyclerView.this.OooOoO(null);
            if (RecyclerView.this.OooOo0o.OooOo0O(i, i2)) {
                OooO0oo();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0o0(int i, int i2, int i3) {
            RecyclerView.this.OooOoO(null);
            if (RecyclerView.this.OooOo0o.OooOo0(i, i2, i3)) {
                OooO0oo();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO0oO() {
            AbstractC0314OooO0oo abstractC0314OooO0oo;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.OooOo0O == null || (abstractC0314OooO0oo = recyclerView.OooOooo) == null || !abstractC0314OooO0oo.OooO0Oo()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        public void OooO0oo() {
            if (RecyclerView.o0000Oo) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.Oooo0o && recyclerView.Oooo0o0) {
                    C1864jG.o000O00O(recyclerView, recyclerView.OooOoOO);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.OoooOO0 = true;
            recyclerView2.requestLayout();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOoO0, reason: case insensitive filesystem */
    public interface InterfaceC0326OooOoO0 {
        void OooO00o(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOoOO, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static class C0327OooOoOO extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<C0327OooOoOO> CREATOR = new OooO00o();
        public Parcelable OooOo0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOoOO$OooO00o */
        public class OooO00o implements Parcelable.ClassLoaderCreator<C0327OooOoOO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0327OooOoOO createFromParcel(Parcel parcel) {
                return new C0327OooOoOO(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0327OooOoOO createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0327OooOoOO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public C0327OooOoOO[] newArray(int i) {
                return new C0327OooOoOO[i];
            }
        }

        public C0327OooOoOO(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = parcel.readParcelable(classLoader == null ? AbstractC0317OooOOOo.class.getClassLoader() : classLoader);
        }

        public void OooO0O0(C0327OooOoOO c0327OooOoOO) {
            this.OooOo0 = c0327OooOoOO.OooOo0;
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.OooOo0, 0);
        }

        public C0327OooOoOO(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOoo, reason: case insensitive filesystem */
    public static abstract class AbstractC0328OooOoo {
        public RecyclerView OooO0O0;
        public AbstractC0317OooOOOo OooO0OO;
        public boolean OooO0Oo;
        public View OooO0o;
        public boolean OooO0o0;
        public boolean OooO0oo;
        public int OooO00o = -1;
        public final OooO00o OooO0oO = new OooO00o(0, 0);

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOoo$OooO00o */
        public static class OooO00o {
            public static final int OooO0oo = Integer.MIN_VALUE;
            public int OooO00o;
            public int OooO0O0;
            public int OooO0OO;
            public int OooO0Oo;
            public boolean OooO0o;
            public Interpolator OooO0o0;
            public int OooO0oO;

            public OooO00o(@InterfaceC5553yi int i, @InterfaceC5553yi int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public void OooO(@InterfaceC5553yi int i) {
                this.OooO0o = true;
                this.OooO00o = i;
            }

            public int OooO00o() {
                return this.OooO0OO;
            }

            @InterfaceC5553yi
            public int OooO0O0() {
                return this.OooO00o;
            }

            @InterfaceC5553yi
            public int OooO0OO() {
                return this.OooO0O0;
            }

            @InterfaceC0711Ka
            public Interpolator OooO0Oo() {
                return this.OooO0o0;
            }

            public void OooO0o(int i) {
                this.OooO0Oo = i;
            }

            public boolean OooO0o0() {
                return this.OooO0Oo >= 0;
            }

            public void OooO0oO(RecyclerView recyclerView) {
                int i = this.OooO0Oo;
                if (i >= 0) {
                    this.OooO0Oo = -1;
                    recyclerView.o0000O(i);
                    this.OooO0o = false;
                } else {
                    if (!this.OooO0o) {
                        this.OooO0oO = 0;
                        return;
                    }
                    OooOOO0();
                    recyclerView.o0ooOOo.OooO0o0(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0o0);
                    this.OooO0oO++;
                    this.OooO0o = false;
                }
            }

            public void OooO0oo(int i) {
                this.OooO0o = true;
                this.OooO0OO = i;
            }

            public void OooOO0(@InterfaceC5553yi int i) {
                this.OooO0o = true;
                this.OooO0O0 = i;
            }

            public void OooOO0O(@InterfaceC0711Ka Interpolator interpolator) {
                this.OooO0o = true;
                this.OooO0o0 = interpolator;
            }

            public void OooOO0o(@InterfaceC5553yi int i, @InterfaceC5553yi int i2, int i3, @InterfaceC0711Ka Interpolator interpolator) {
                this.OooO00o = i;
                this.OooO0O0 = i2;
                this.OooO0OO = i3;
                this.OooO0o0 = interpolator;
                this.OooO0o = true;
            }

            public final void OooOOO0() {
                if (this.OooO0o0 != null && this.OooO0OO < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.OooO0OO < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public OooO00o(@InterfaceC5553yi int i, @InterfaceC5553yi int i2, int i3) {
                this(i, i2, i3, null);
            }

            public OooO00o(@InterfaceC5553yi int i, @InterfaceC5553yi int i2, int i3, @InterfaceC0711Ka Interpolator interpolator) {
                this.OooO0Oo = -1;
                this.OooO0o = false;
                this.OooO0oO = 0;
                this.OooO00o = i;
                this.OooO0O0 = i2;
                this.OooO0OO = i3;
                this.OooO0o0 = interpolator;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOoo$OooO0O0 */
        public interface OooO0O0 {
            @InterfaceC0711Ka
            PointF OooO0OO(int i);
        }

        public boolean OooO() {
            return this.OooO0o0;
        }

        @InterfaceC0711Ka
        public PointF OooO00o(int i) {
            Object objOooO0o0 = OooO0o0();
            if (objOooO0o0 instanceof OooO0O0) {
                return ((OooO0O0) objOooO0o0).OooO0OO(i);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("You should override computeScrollVectorForPosition when the LayoutManager does not implement ");
            sb.append(OooO0O0.class.getCanonicalName());
            return null;
        }

        public View OooO0O0(int i) {
            return this.OooO0O0.Oooo000.Oooo0oo(i);
        }

        public int OooO0OO() {
            return this.OooO0O0.Oooo000.o000oOoO();
        }

        public int OooO0Oo(View view) {
            return this.OooO0O0.o0ooOoO(view);
        }

        public int OooO0o() {
            return this.OooO00o;
        }

        @InterfaceC0711Ka
        public AbstractC0317OooOOOo OooO0o0() {
            return this.OooO0OO;
        }

        @Deprecated
        public void OooO0oO(int i) {
            this.OooO0O0.o000OoOO(i);
        }

        public boolean OooO0oo() {
            return this.OooO0Oo;
        }

        public void OooOO0(@InterfaceC1485da PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        public void OooOO0O(int i, int i2) {
            PointF pointFOooO00o;
            RecyclerView recyclerView = this.OooO0O0;
            if (this.OooO00o == -1 || recyclerView == null) {
                OooOOoo();
            }
            if (this.OooO0Oo && this.OooO0o == null && this.OooO0OO != null && (pointFOooO00o = OooO00o(this.OooO00o)) != null) {
                float f = pointFOooO00o.x;
                if (f != 0.0f || pointFOooO00o.y != 0.0f) {
                    recyclerView.o000Oo((int) Math.signum(f), (int) Math.signum(pointFOooO00o.y), null);
                }
            }
            this.OooO0Oo = false;
            View view = this.OooO0o;
            if (view != null) {
                if (OooO0Oo(view) == this.OooO00o) {
                    OooOOOo(this.OooO0o, recyclerView.o0Oo0oo, this.OooO0oO);
                    this.OooO0oO.OooO0oO(recyclerView);
                    OooOOoo();
                } else {
                    this.OooO0o = null;
                }
            }
            if (this.OooO0o0) {
                OooOOO0(i, i2, recyclerView.o0Oo0oo, this.OooO0oO);
                boolean zOooO0o0 = this.OooO0oO.OooO0o0();
                this.OooO0oO.OooO0oO(recyclerView);
                if (zOooO0o0 && this.OooO0o0) {
                    this.OooO0Oo = true;
                    recyclerView.o0ooOOo.OooO0Oo();
                }
            }
        }

        public void OooOO0o(View view) {
            if (OooO0Oo(view) == OooO0o()) {
                this.OooO0o = view;
                boolean z = RecyclerView.o0000O0O;
            }
        }

        public abstract void OooOOO();

        public abstract void OooOOO0(@InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da OooO00o oooO00o);

        public abstract void OooOOOO();

        public abstract void OooOOOo(@InterfaceC1485da View view, @InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da OooO00o oooO00o);

        public void OooOOo(RecyclerView recyclerView, AbstractC0317OooOOOo abstractC0317OooOOOo) {
            recyclerView.o0ooOOo.OooO0o();
            if (this.OooO0oo) {
                StringBuilder sb = new StringBuilder();
                sb.append("An instance of ");
                sb.append(getClass().getSimpleName());
                sb.append(" was started more than once. Each instance of");
                sb.append(getClass().getSimpleName());
                sb.append(" is intended to only be used once. You should create a new instance for each use.");
            }
            this.OooO0O0 = recyclerView;
            this.OooO0OO = abstractC0317OooOOOo;
            int i = this.OooO00o;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.o0Oo0oo.OooO00o = i;
            this.OooO0o0 = true;
            this.OooO0Oo = true;
            this.OooO0o = OooO0O0(OooO0o());
            OooOOO();
            this.OooO0O0.o0ooOOo.OooO0Oo();
            this.OooO0oo = true;
        }

        public void OooOOo0(int i) {
            this.OooO00o = i;
        }

        public final void OooOOoo() {
            if (this.OooO0o0) {
                this.OooO0o0 = false;
                OooOOOO();
                this.OooO0O0.o0Oo0oo.OooO00o = -1;
                this.OooO0o = null;
                this.OooO00o = -1;
                this.OooO0Oo = false;
                this.OooO0OO.o000O0o0(this);
                this.OooO0OO = null;
                this.OooO0O0 = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOoo0, reason: case insensitive filesystem */
    public static class C0329OooOoo0 implements OooOo00 {
        @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
        public void OooO00o(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da MotionEvent motionEvent) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
        public boolean OooO0OO(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da MotionEvent motionEvent) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOo00
        public void OooO0o0(boolean z) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOooO, reason: case insensitive filesystem */
    public static class C0330OooOooO {
        public static final int OooOOo = 1;
        public static final int OooOOoo = 2;
        public static final int OooOo00 = 4;
        public SparseArray<Object> OooO0O0;
        public long OooOOO;
        public int OooOOO0;
        public int OooOOOO;
        public int OooOOOo;
        public int OooOOo0;
        public int OooO00o = -1;
        public int OooO0OO = 0;
        public int OooO0Oo = 0;
        public int OooO0o0 = 1;
        public int OooO0o = 0;
        public boolean OooO0oO = false;
        public boolean OooO0oo = false;
        public boolean OooO = false;
        public boolean OooOO0 = false;
        public boolean OooOO0O = false;
        public boolean OooOO0o = false;

        public boolean OooO() {
            return this.OooOO0;
        }

        public void OooO00o(int i) {
            if ((this.OooO0o0 & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.OooO0o0));
        }

        public boolean OooO0O0() {
            return this.OooO0oO;
        }

        public <T> T OooO0OO(int i) {
            SparseArray<Object> sparseArray = this.OooO0O0;
            if (sparseArray == null) {
                return null;
            }
            return (T) sparseArray.get(i);
        }

        public int OooO0Oo() {
            return this.OooO0oo ? this.OooO0OO - this.OooO0Oo : this.OooO0o;
        }

        public int OooO0o() {
            return this.OooOOo0;
        }

        public int OooO0o0() {
            return this.OooOOOo;
        }

        public int OooO0oO() {
            return this.OooO00o;
        }

        public boolean OooO0oo() {
            return this.OooO00o != -1;
        }

        public boolean OooOO0() {
            return this.OooO0oo;
        }

        public void OooOO0O(AbstractC0314OooO0oo abstractC0314OooO0oo) {
            this.OooO0o0 = 1;
            this.OooO0o = abstractC0314OooO0oo.OooO0oO();
            this.OooO0oo = false;
            this.OooO = false;
            this.OooOO0 = false;
        }

        public void OooOO0o(int i, Object obj) {
            if (this.OooO0O0 == null) {
                this.OooO0O0 = new SparseArray<>();
            }
            this.OooO0O0.put(i, obj);
        }

        public boolean OooOOO() {
            return this.OooOO0o;
        }

        public void OooOOO0(int i) {
            SparseArray<Object> sparseArray = this.OooO0O0;
            if (sparseArray == null) {
                return;
            }
            sparseArray.remove(i);
        }

        public boolean OooOOOO() {
            return this.OooOO0O;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.OooO00o + ", mData=" + this.OooO0O0 + ", mItemCount=" + this.OooO0o + ", mIsMeasuring=" + this.OooOO0 + ", mPreviousLayoutItemCount=" + this.OooO0OO + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.OooO0Oo + ", mStructureChanged=" + this.OooO0oO + ", mInPreLayout=" + this.OooO0oo + ", mRunSimpleAnimations=" + this.OooOO0O + ", mRunPredictiveAnimations=" + this.OooOO0o + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOooo, reason: case insensitive filesystem */
    public static class C0331OooOooo extends C0315OooOO0o {
        @Override // androidx.recyclerview.widget.RecyclerView.C0315OooOO0o
        @InterfaceC1485da
        public EdgeEffect OooO00o(@InterfaceC1485da RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class Oooo000 {
        @InterfaceC0711Ka
        public abstract View OooO00o(@InterfaceC1485da OooOo oooOo, int i, int i2);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$Oooo00O, reason: case insensitive filesystem */
    public class RunnableC0332Oooo00O implements Runnable {
        public int OooOOoo;
        public boolean OooOo;
        public OverScroller OooOo0;
        public int OooOo00;
        public Interpolator OooOo0O;
        public boolean OooOo0o;

        public RunnableC0332Oooo00O() {
            Interpolator interpolator = RecyclerView.o000OO0o;
            this.OooOo0O = interpolator;
            this.OooOo0o = false;
            this.OooOo = false;
            this.OooOo0 = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public final int OooO00o(int i, int i2) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), RecyclerView.o000Ooo);
        }

        public void OooO0O0(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.OooOo00 = 0;
            this.OooOOoo = 0;
            Interpolator interpolator = this.OooOo0O;
            Interpolator interpolator2 = RecyclerView.o000OO0o;
            if (interpolator != interpolator2) {
                this.OooOo0O = interpolator2;
                this.OooOo0 = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.OooOo0.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            OooO0Oo();
        }

        public final void OooO0OO() {
            RecyclerView.this.removeCallbacks(this);
            C1864jG.o000O00O(RecyclerView.this, this);
        }

        public void OooO0Oo() {
            if (this.OooOo0o) {
                this.OooOo = true;
            } else {
                OooO0OO();
            }
        }

        public void OooO0o() {
            RecyclerView.this.removeCallbacks(this);
            this.OooOo0.abortAnimation();
        }

        public void OooO0o0(int i, int i2, int i3, @InterfaceC0711Ka Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = OooO00o(i, i2);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.o000OO0o;
            }
            if (this.OooOo0O != interpolator) {
                this.OooOo0O = interpolator;
                this.OooOo0 = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.OooOo00 = 0;
            this.OooOOoo = 0;
            RecyclerView.this.setScrollState(2);
            this.OooOo0.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.OooOo0.computeScrollOffset();
            }
            OooO0Oo();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.Oooo000 == null) {
                OooO0o();
                return;
            }
            this.OooOo = false;
            this.OooOo0o = true;
            recyclerView.Oooo0OO();
            OverScroller overScroller = this.OooOo0;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i4 = currX - this.OooOOoo;
                int i5 = currY - this.OooOo00;
                this.OooOOoo = currX;
                this.OooOo00 = currY;
                int iOooo00o = RecyclerView.this.Oooo00o(i4);
                int iOooo0O0 = RecyclerView.this.Oooo0O0(i5);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.o00000o0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.OooO0O0(iOooo00o, iOooo0O0, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.o00000o0;
                    iOooo00o -= iArr2[0];
                    iOooo0O0 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.Oooo00O(iOooo00o, iOooo0O0);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.OooOooo != null) {
                    int[] iArr3 = recyclerView3.o00000o0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.o000Oo(iOooo00o, iOooo0O0, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.o00000o0;
                    i2 = iArr4[0];
                    i = iArr4[1];
                    iOooo00o -= i2;
                    iOooo0O0 -= i;
                    AbstractC0328OooOoo abstractC0328OooOoo = recyclerView4.Oooo000.OooO0oO;
                    if (abstractC0328OooOoo != null && !abstractC0328OooOoo.OooO0oo() && abstractC0328OooOoo.OooO()) {
                        int iOooO0Oo = RecyclerView.this.o0Oo0oo.OooO0Oo();
                        if (iOooO0Oo == 0) {
                            abstractC0328OooOoo.OooOOoo();
                        } else {
                            if (abstractC0328OooOoo.OooO0o() >= iOooO0Oo) {
                                abstractC0328OooOoo.OooOOo0(iOooO0Oo - 1);
                            }
                            abstractC0328OooOoo.OooOO0O(i2, i);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.Oooo0.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.o00000o0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.OooO0OO(i2, i, iOooo00o, iOooo0O0, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.o00000o0;
                int i6 = iOooo00o - iArr6[0];
                int i7 = iOooo0O0 - iArr6[1];
                if (i2 != 0 || i != 0) {
                    recyclerView6.OoooOOO(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i6 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i7 != 0));
                AbstractC0328OooOoo abstractC0328OooOoo2 = RecyclerView.this.Oooo000.OooO0oO;
                if ((abstractC0328OooOoo2 == null || !abstractC0328OooOoo2.OooO0oo()) && z) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i6 < 0) {
                            i3 = -currVelocity;
                        } else {
                            i3 = i6 > 0 ? currVelocity : 0;
                        }
                        if (i7 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i7 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.OooO0oo(i3, currVelocity);
                    }
                    if (RecyclerView.o0000OoO) {
                        RecyclerView.this.o0OOO0o.OooO0O0();
                    }
                } else {
                    OooO0Oo();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC0291OooOO0o runnableC0291OooOO0o = recyclerView7.o0ooOoO;
                    if (runnableC0291OooOO0o != null) {
                        runnableC0291OooOO0o.OooO0o(recyclerView7, i2, i);
                    }
                }
            }
            AbstractC0328OooOoo abstractC0328OooOoo3 = RecyclerView.this.Oooo000.OooO0oO;
            if (abstractC0328OooOoo3 != null && abstractC0328OooOoo3.OooO0oo()) {
                abstractC0328OooOoo3.OooOO0O(0, 0);
            }
            this.OooOo0o = false;
            if (this.OooOo) {
                OooO0OO();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.OooO0oO(1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$Oooo00o, reason: case insensitive filesystem */
    public static abstract class AbstractC0333Oooo00o {
        public static final int OooOo = 16;
        public static final int OooOo0 = 2;
        public static final int OooOo00 = 1;
        public static final int OooOo0O = 4;
        public static final int OooOo0o = 8;
        public static final int OooOoO = 128;
        public static final int OooOoO0 = 32;
        public static final int OooOoOO = 256;
        public static final int OooOoo = 1024;
        public static final int OooOoo0 = 512;
        public static final int OooOooO = 2048;
        public static final int OooOooo = 4096;
        public static final int Oooo000 = -1;
        public static final int Oooo00O = 8192;
        public static final List<Object> Oooo00o = Collections.emptyList();

        @InterfaceC1485da
        public final View OooO00o;
        public WeakReference<RecyclerView> OooO0O0;
        public int OooOO0;
        public RecyclerView OooOOo;
        public AbstractC0314OooO0oo<? extends AbstractC0333Oooo00o> OooOOoo;
        public int OooO0OO = -1;
        public int OooO0Oo = -1;
        public long OooO0o0 = -1;
        public int OooO0o = -1;
        public int OooO0oO = -1;
        public AbstractC0333Oooo00o OooO0oo = null;
        public AbstractC0333Oooo00o OooO = null;
        public List<Object> OooOO0O = null;
        public List<Object> OooOO0o = null;
        public int OooOOO0 = 0;
        public OooOo OooOOO = null;
        public boolean OooOOOO = false;
        public int OooOOOo = 0;

        @PH
        public int OooOOo0 = -1;

        public AbstractC0333Oooo00o(@InterfaceC1485da View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.OooO00o = view;
        }

        public void OooO(int i, int i2, boolean z) {
            OooO0O0(8);
            OooOooo(i2, z);
            this.OooO0OO = i;
        }

        public void OooO00o(Object obj) {
            if (obj == null) {
                OooO0O0(1024);
            } else if ((1024 & this.OooOO0) == 0) {
                OooO0oO();
                this.OooOO0O.add(obj);
            }
        }

        public void OooO0O0(int i) {
            this.OooOO0 = i | this.OooOO0;
        }

        public void OooO0OO() {
            this.OooO0Oo = -1;
            this.OooO0oO = -1;
        }

        public void OooO0Oo() {
            List<Object> list = this.OooOO0O;
            if (list != null) {
                list.clear();
            }
            this.OooOO0 &= -1025;
        }

        public void OooO0o() {
            this.OooOO0 &= -257;
        }

        public void OooO0o0() {
            this.OooOO0 &= -33;
        }

        public final void OooO0oO() {
            if (this.OooOO0O == null) {
                ArrayList arrayList = new ArrayList();
                this.OooOO0O = arrayList;
                this.OooOO0o = Collections.unmodifiableList(arrayList);
            }
        }

        public boolean OooO0oo() {
            return (this.OooOO0 & 16) == 0 && C1864jG.o0000(this.OooO00o);
        }

        public final int OooOO0() {
            RecyclerView recyclerView = this.OooOOo;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.o00oO0o(this);
        }

        @Deprecated
        public final int OooOO0O() {
            return OooOOO0();
        }

        @InterfaceC0711Ka
        public final AbstractC0314OooO0oo<? extends AbstractC0333Oooo00o> OooOO0o() {
            return this.OooOOoo;
        }

        public final long OooOOO() {
            return this.OooO0o0;
        }

        public final int OooOOO0() {
            RecyclerView recyclerView;
            AbstractC0314OooO0oo adapter;
            int iO00oO0o;
            if (this.OooOOoo == null || (recyclerView = this.OooOOo) == null || (adapter = recyclerView.getAdapter()) == null || (iO00oO0o = this.OooOOo.o00oO0o(this)) == -1) {
                return -1;
            }
            return adapter.OooO0o(this.OooOOoo, this, iO00oO0o);
        }

        public final int OooOOOO() {
            return this.OooO0o;
        }

        public final int OooOOOo() {
            int i = this.OooO0oO;
            return i == -1 ? this.OooO0OO : i;
        }

        @Deprecated
        public final int OooOOo() {
            int i = this.OooO0oO;
            return i == -1 ? this.OooO0OO : i;
        }

        public final int OooOOo0() {
            return this.OooO0Oo;
        }

        public List<Object> OooOOoo() {
            if ((this.OooOO0 & 1024) != 0) {
                return Oooo00o;
            }
            List<Object> list = this.OooOO0O;
            return (list == null || list.size() == 0) ? Oooo00o : this.OooOO0o;
        }

        public boolean OooOo() {
            return (this.OooOO0 & 4) != 0;
        }

        public boolean OooOo0() {
            return (this.OooOO0 & 512) != 0 || OooOo();
        }

        public boolean OooOo00(int i) {
            return (i & this.OooOO0) != 0;
        }

        public boolean OooOo0O() {
            return (this.OooO00o.getParent() == null || this.OooO00o.getParent() == this.OooOOo) ? false : true;
        }

        public boolean OooOo0o() {
            return (this.OooOO0 & 1) != 0;
        }

        public boolean OooOoO() {
            return (this.OooOO0 & 8) != 0;
        }

        public final boolean OooOoO0() {
            return (this.OooOO0 & 16) == 0 && !C1864jG.o0000(this.OooO00o);
        }

        public boolean OooOoOO() {
            return this.OooOOO != null;
        }

        public boolean OooOoo() {
            return (this.OooOO0 & 2) != 0;
        }

        public boolean OooOoo0() {
            return (this.OooOO0 & 256) != 0;
        }

        public boolean OooOooO() {
            return (this.OooOO0 & 2) != 0;
        }

        public void OooOooo(int i, boolean z) {
            if (this.OooO0Oo == -1) {
                this.OooO0Oo = this.OooO0OO;
            }
            if (this.OooO0oO == -1) {
                this.OooO0oO = this.OooO0OO;
            }
            if (z) {
                this.OooO0oO += i;
            }
            this.OooO0OO += i;
            if (this.OooO00o.getLayoutParams() != null) {
                ((C0320OooOOo0) this.OooO00o.getLayoutParams()).OooO0OO = true;
            }
        }

        public void Oooo() {
            this.OooOOO.Oooo(this);
        }

        public void Oooo0() {
            if (this.OooO0Oo == -1) {
                this.OooO0Oo = this.OooO0OO;
            }
        }

        public void Oooo000(RecyclerView recyclerView) {
            int iOoooOOo = this.OooOOo0;
            if (iOoooOOo == -1) {
                iOoooOOo = C1864jG.OoooOOo(this.OooO00o);
            }
            this.OooOOOo = iOoooOOo;
            recyclerView.o000Ooo0(this, 4);
        }

        public void Oooo00O(RecyclerView recyclerView) {
            recyclerView.o000Ooo0(this, this.OooOOOo);
            this.OooOOOo = 0;
        }

        public void Oooo00o() {
            if (RecyclerView.o0000O0 && OooOoo0()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.OooOO0 = 0;
            this.OooO0OO = -1;
            this.OooO0Oo = -1;
            this.OooO0o0 = -1L;
            this.OooO0oO = -1;
            this.OooOOO0 = 0;
            this.OooO0oo = null;
            this.OooO = null;
            OooO0Oo();
            this.OooOOOo = 0;
            this.OooOOo0 = -1;
            RecyclerView.OooOoo(this);
        }

        public void Oooo0O0(int i, int i2) {
            this.OooOO0 = (i & i2) | (this.OooOO0 & (~i2));
        }

        public final void Oooo0OO(boolean z) {
            int i;
            int i2 = this.OooOOO0;
            int i3 = z ? i2 - 1 : i2 + 1;
            this.OooOOO0 = i3;
            if (i3 < 0) {
                this.OooOOO0 = 0;
                if (RecyclerView.o0000O0) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for ");
                sb.append(this);
            } else {
                if (!z && i3 == 1) {
                    i = this.OooOO0 | 16;
                } else if (z && i3 == 0) {
                    i = this.OooOO0 & (-17);
                }
                this.OooOO0 = i;
            }
            if (RecyclerView.o0000O0O) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("setIsRecyclable val:");
                sb2.append(z);
                sb2.append(":");
                sb2.append(this);
            }
        }

        public boolean Oooo0o() {
            return (this.OooOO0 & 16) != 0;
        }

        public void Oooo0o0(OooOo oooOo, boolean z) {
            this.OooOOO = oooOo;
            this.OooOOOO = z;
        }

        public boolean Oooo0oO() {
            return (this.OooOO0 & 128) != 0;
        }

        public void Oooo0oo() {
            this.OooOO0 &= -129;
        }

        public boolean OoooO00() {
            return (this.OooOO0 & 32) != 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.OooO0OO + " id=" + this.OooO0o0 + ", oldPos=" + this.OooO0Oo + ", pLpos:" + this.OooO0oO);
            if (OooOoOO()) {
                sb.append(" scrap ");
                sb.append(this.OooOOOO ? "[changeScrap]" : "[attachedScrap]");
            }
            if (OooOo()) {
                sb.append(" invalid");
            }
            if (!OooOo0o()) {
                sb.append(" unbound");
            }
            if (OooOooO()) {
                sb.append(" update");
            }
            if (OooOoO()) {
                sb.append(" removed");
            }
            if (Oooo0oO()) {
                sb.append(" ignored");
            }
            if (OooOoo0()) {
                sb.append(" tmpDetached");
            }
            if (!OooOoO0()) {
                sb.append(" not recyclable(" + this.OooOOO0 + C5333v7.OooO0Oo);
            }
            if (OooOo0()) {
                sb.append(" undefined adapter position");
            }
            if (this.OooO00o.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        o0000OOo = false;
        o0000Oo0 = i >= 23;
        o0000Oo = true;
        o0000OoO = true;
        o0000o0 = false;
        o0000o0O = false;
        Class<?> cls = Integer.TYPE;
        o000O0o0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        o000OO0o = new OooO0OO();
        o000OOO = new C0331OooOooo();
    }

    public RecyclerView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static void OooOoo(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o) {
        WeakReference<RecyclerView> weakReference = abstractC0333Oooo00o.OooO0O0;
        if (weakReference == null) {
            return;
        }
        Object parent = weakReference.get();
        while (true) {
            View view = (View) parent;
            while (true) {
                if (view == null) {
                    abstractC0333Oooo00o.OooO0O0 = null;
                    return;
                } else {
                    if (view == abstractC0333Oooo00o.OooO00o) {
                        return;
                    }
                    parent = view.getParent();
                    if (parent instanceof View) {
                        break;
                    } else {
                        view = null;
                    }
                }
            }
        }
    }

    private C5395w9 getScrollingChildHelper() {
        if (this.o00000O == null) {
            this.o00000O = new C5395w9(this);
        }
        return this.o00000O;
    }

    private float o00000(int i) {
        double dLog = Math.log((Math.abs(i) * 0.35f) / (this.OooOOoo * 0.015f));
        float f = o0000OOO;
        return (float) (((double) (this.OooOOoo * 0.015f)) * Math.exp((((double) f) / (((double) f) - 1.0d)) * dLog));
    }

    private int o000O0Oo(int i, float f) {
        float fOooOO0;
        EdgeEffect edgeEffect;
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect2 = this.OooooO0;
        float f2 = 0.0f;
        if (edgeEffect2 == null || C3710oOOoOOO.OooO0Oo(edgeEffect2) == 0.0f) {
            EdgeEffect edgeEffect3 = this.OooooOo;
            if (edgeEffect3 != null && C3710oOOoOOO.OooO0Oo(edgeEffect3) != 0.0f) {
                if (canScrollVertically(1)) {
                    edgeEffect = this.OooooOo;
                    edgeEffect.onRelease();
                    invalidate();
                } else {
                    fOooOO0 = C3710oOOoOOO.OooOO0(this.OooooOo, height, 1.0f - width);
                    if (C3710oOOoOOO.OooO0Oo(this.OooooOo) == 0.0f) {
                        this.OooooOo.onRelease();
                    }
                    f2 = fOooOO0;
                    invalidate();
                }
            }
        } else if (canScrollVertically(-1)) {
            edgeEffect = this.OooooO0;
            edgeEffect.onRelease();
            invalidate();
        } else {
            fOooOO0 = -C3710oOOoOOO.OooOO0(this.OooooO0, -height, width);
            if (C3710oOOoOOO.OooO0Oo(this.OooooO0) == 0.0f) {
                this.OooooO0.onRelease();
            }
            f2 = fOooOO0;
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    private boolean o000o0O(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.Ooooo0o;
        if (edgeEffect == null || C3710oOOoOOO.OooO0Oo(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z = false;
        } else {
            C3710oOOoOOO.OooOO0(this.Ooooo0o, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z = true;
        }
        EdgeEffect edgeEffect2 = this.OooooOO;
        if (edgeEffect2 != null && C3710oOOoOOO.OooO0Oo(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            C3710oOOoOOO.OooOO0(this.OooooOO, 0.0f, motionEvent.getY() / getHeight());
            z = true;
        }
        EdgeEffect edgeEffect3 = this.OooooO0;
        if (edgeEffect3 != null && C3710oOOoOOO.OooO0Oo(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            C3710oOOoOOO.OooOO0(this.OooooO0, 0.0f, motionEvent.getX() / getWidth());
            z = true;
        }
        EdgeEffect edgeEffect4 = this.OooooOo;
        if (edgeEffect4 == null || C3710oOOoOOO.OooO0Oo(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z;
        }
        C3710oOOoOOO.OooOO0(this.OooooOo, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public static void o0O0O00(View view, Rect rect) {
        C0320OooOOo0 c0320OooOOo0 = (C0320OooOOo0) view.getLayoutParams();
        Rect rect2 = c0320OooOOo0.OooO0O0;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin);
    }

    public static AbstractC0333Oooo00o o0OO00O(View view) {
        if (view == null) {
            return null;
        }
        return ((C0320OooOOo0) view.getLayoutParams()).OooO00o;
    }

    @InterfaceC0711Ka
    public static RecyclerView o0OoOo0(@InterfaceC1485da View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewO0OoOo0 = o0OoOo0(viewGroup.getChildAt(i));
            if (recyclerViewO0OoOo0 != null) {
                return recyclerViewO0OoOo0;
            }
        }
        return null;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        o0000O0 = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        o0000O0O = z;
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public boolean OooO00o(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().OooO0oO(i, i2, i3, i4, iArr, i5);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public boolean OooO0O0(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().OooO0Oo(i, i2, iArr, iArr2, i3);
    }

    @Override // com.ninja.engine.InterfaceC5269u9
    public final void OooO0OO(int i, int i2, int i3, int i4, int[] iArr, int i5, @InterfaceC1485da int[] iArr2) {
        getScrollingChildHelper().OooO0o0(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public boolean OooO0Oo(int i) {
        return getScrollingChildHelper().OooOO0o(i);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public boolean OooO0o(int i, int i2) {
        return getScrollingChildHelper().OooOOoo(i, i2);
    }

    @Override // com.ninja.engine.InterfaceC5211t9
    public void OooO0oO(int i) {
        getScrollingChildHelper().OooOo0(i);
    }

    public void OooO0oo(int i, int i2) {
        if (i < 0) {
            OoooOoo();
            if (this.Ooooo0o.isFinished()) {
                this.Ooooo0o.onAbsorb(-i);
            }
        } else if (i > 0) {
            Ooooo00();
            if (this.OooooOO.isFinished()) {
                this.OooooOO.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            Ooooo0o();
            if (this.OooooO0.isFinished()) {
                this.OooooO0.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            OoooOoO();
            if (this.OooooOo.isFinished()) {
                this.OooooOo.onAbsorb(i2);
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        C1864jG.o000Oo0(this);
    }

    public final void OooOOOO(AbstractC0333Oooo00o abstractC0333Oooo00o) {
        View view = abstractC0333Oooo00o.OooO00o;
        boolean z = view.getParent() == this;
        this.OooOo0.Oooo(o0Oo0oo(view));
        if (abstractC0333Oooo00o.OooOoo0()) {
            this.OooOo.OooO0OO(view, -1, view.getLayoutParams(), true);
            return;
        }
        C0284OooO0o0 c0284OooO0o0 = this.OooOo;
        if (z) {
            c0284OooO0o0.OooOO0O(view);
        } else {
            c0284OooO0o0.OooO0O0(view, true);
        }
    }

    public void OooOOOo(@InterfaceC1485da OooOOOO oooOOOO) {
        OooOOo0(oooOOOO, -1);
    }

    public void OooOOo(@InterfaceC1485da InterfaceC0319OooOOo interfaceC0319OooOOo) {
        if (this.OoooOOO == null) {
            this.OoooOOO = new ArrayList();
        }
        this.OoooOOO.add(interfaceC0319OooOOo);
    }

    public void OooOOo0(@InterfaceC1485da OooOOOO oooOOOO, int i) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.OooOOO("Cannot add item decoration during a scroll  or layout");
        }
        if (this.Oooo0.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.Oooo0.add(oooOOOO);
        } else {
            this.Oooo0.add(i, oooOOOO);
        }
        o0000OO0();
        requestLayout();
    }

    public void OooOOoo(@InterfaceC1485da OooOo00 oooOo00) {
        this.Oooo0O0.add(oooOo00);
    }

    public void OooOo(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC0711Ka OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
        OooOOOO(abstractC0333Oooo00o);
        abstractC0333Oooo00o.Oooo0OO(false);
        if (this.Oooooo0.OooO0OO(abstractC0333Oooo00o, c0316OooO0Oo, c0316OooO0Oo2)) {
            o000O000();
        }
    }

    public void OooOo0(@InterfaceC1485da InterfaceC0326OooOoO0 interfaceC0326OooOoO0) {
        C1827ih.OooO0O0(interfaceC0326OooOoO0 != null, "'listener' arg cannot be null.");
        this.Oooo00o.add(interfaceC0326OooOoO0);
    }

    public void OooOo00(@InterfaceC1485da AbstractC0322OooOo0 abstractC0322OooOo0) {
        if (this.oo0o0Oo == null) {
            this.oo0o0Oo = new ArrayList();
        }
        this.oo0o0Oo.add(abstractC0322OooOo0);
    }

    public void OooOo0O(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC0711Ka OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
        abstractC0333Oooo00o.Oooo0OO(false);
        if (this.Oooooo0.OooO00o(abstractC0333Oooo00o, c0316OooO0Oo, c0316OooO0Oo2)) {
            o000O000();
        }
    }

    public final void OooOo0o(@InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da AbstractC0333Oooo00o abstractC0333Oooo00o2, @InterfaceC1485da OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da OooOOO0.C0316OooO0Oo c0316OooO0Oo2, boolean z, boolean z2) {
        abstractC0333Oooo00o.Oooo0OO(false);
        if (z) {
            OooOOOO(abstractC0333Oooo00o);
        }
        if (abstractC0333Oooo00o != abstractC0333Oooo00o2) {
            if (z2) {
                OooOOOO(abstractC0333Oooo00o2);
            }
            abstractC0333Oooo00o.OooO0oo = abstractC0333Oooo00o2;
            OooOOOO(abstractC0333Oooo00o);
            this.OooOo0.Oooo(abstractC0333Oooo00o);
            abstractC0333Oooo00o2.Oooo0OO(false);
            abstractC0333Oooo00o2.OooO = abstractC0333Oooo00o;
        }
        if (this.Oooooo0.OooO0O0(abstractC0333Oooo00o, abstractC0333Oooo00o2, c0316OooO0Oo, c0316OooO0Oo2)) {
            o000O000();
        }
    }

    public void OooOoO(String str) {
        if (o0000O0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + OooooO0());
        }
        if (this.OoooOoo > 0) {
            new IllegalStateException("" + OooooO0());
        }
    }

    public void OooOoO0(String str) {
        if (o0000O0()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + OooooO0());
        }
        throw new IllegalStateException(str + OooooO0());
    }

    public boolean OooOoOO(AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OooOOO0 oooOOO0 = this.Oooooo0;
        return oooOOO0 == null || oooOOO0.OooO0oO(abstractC0333Oooo00o, abstractC0333Oooo00o.OooOOoo());
    }

    public final void OooOoo0() {
        o000OOoO();
        setScrollState(0);
    }

    public void OooOooO() {
        int iOooOO0 = this.OooOo.OooOO0();
        for (int i = 0; i < iOooOO0; i++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i));
            if (!abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                abstractC0333Oooo00oO0OO00O.OooO0OO();
            }
        }
        this.OooOo0.OooO0o0();
    }

    public void OooOooo() {
        List<InterfaceC0319OooOOo> list = this.OoooOOO;
        if (list != null) {
            list.clear();
        }
    }

    public void Oooo(View view) {
        AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(view);
        o0000o(view);
        AbstractC0314OooO0oo abstractC0314OooO0oo = this.OooOooo;
        if (abstractC0314OooO0oo != null && abstractC0333Oooo00oO0OO00O != null) {
            abstractC0314OooO0oo.OooOooO(abstractC0333Oooo00oO0OO00O);
        }
        List<InterfaceC0319OooOOo> list = this.OoooOOO;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.OoooOOO.get(size).OooO0O0(view);
            }
        }
    }

    public final int Oooo0(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && C3710oOOoOOO.OooO0Oo(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i2) / 4.0f) * C3710oOOoOOO.OooOO0(edgeEffect, ((-i) * 4.0f) / i2, 0.5f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || C3710oOOoOOO.OooO0Oo(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round((f / 4.0f) * C3710oOOoOOO.OooOO0(edgeEffect2, (i * 4.0f) / f, 0.5f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public void Oooo000() {
        List<AbstractC0322OooOo0> list = this.oo0o0Oo;
        if (list != null) {
            list.clear();
        }
    }

    public void Oooo00O(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.Ooooo0o;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.Ooooo0o.onRelease();
            zIsFinished = this.Ooooo0o.isFinished();
        }
        EdgeEffect edgeEffect2 = this.OooooOO;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.OooooOO.onRelease();
            zIsFinished |= this.OooooOO.isFinished();
        }
        EdgeEffect edgeEffect3 = this.OooooO0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.OooooO0.onRelease();
            zIsFinished |= this.OooooO0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.OooooOo;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.OooooOo.onRelease();
            zIsFinished |= this.OooooOo.isFinished();
        }
        if (zIsFinished) {
            C1864jG.o000Oo0(this);
        }
    }

    public int Oooo00o(int i) {
        return Oooo0(i, this.Ooooo0o, this.OooooOO, getWidth());
    }

    public int Oooo0O0(int i) {
        return Oooo0(i, this.OooooO0, this.OooooOo, getHeight());
    }

    public void Oooo0OO() {
        if (!this.Oooo0oo || this.OoooOOo) {
            C5590zA.OooO0O0(o000O00);
            OoooO0();
            C5590zA.OooO0Oo();
            return;
        }
        if (this.OooOo0o.OooOOo0()) {
            if (this.OooOo0o.OooOOOo(4) && !this.OooOo0o.OooOOOo(11)) {
                C5590zA.OooO0O0(o000O00O);
                o000o0O0();
                o0000oO0();
                this.OooOo0o.OooOo();
                if (!this.OoooO00) {
                    if (o00000Oo()) {
                        OoooO0();
                    } else {
                        this.OooOo0o.OooOO0();
                    }
                }
                o000o0OO(true);
                o0000oOO();
            } else {
                if (!this.OooOo0o.OooOOo0()) {
                    return;
                }
                C5590zA.OooO0O0(o000O00);
                OoooO0();
            }
            C5590zA.OooO0Oo();
        }
    }

    public void Oooo0o(int i, int i2) {
        setMeasuredDimension(AbstractC0317OooOOOo.OooOo0O(i, getPaddingLeft() + getPaddingRight(), C1864jG.OoooooO(this)), AbstractC0317OooOOOo.OooOo0O(i2, getPaddingTop() + getPaddingBottom(), C1864jG.Oooooo(this)));
    }

    public final void Oooo0o0(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strO000000 = o000000(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strO000000, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC0317OooOOOo.class);
                try {
                    constructor = clsAsSubclass.getConstructor(o000O0o0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strO000000, e2);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC0317OooOOOo) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strO000000, e3);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strO000000, e4);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strO000000, e5);
            } catch (InstantiationException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strO000000, e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strO000000, e7);
            }
        }
    }

    public final boolean Oooo0oO(int i, int i2) {
        Ooooooo(this.o00000O0);
        int[] iArr = this.o00000O0;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    public void Oooo0oo(View view) {
        AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(view);
        o0000o0o(view);
        AbstractC0314OooO0oo abstractC0314OooO0oo = this.OooOooo;
        if (abstractC0314OooO0oo != null && abstractC0333Oooo00oO0OO00O != null) {
            abstractC0314OooO0oo.OooOoo(abstractC0333Oooo00oO0OO00O);
        }
        List<InterfaceC0319OooOOo> list = this.OoooOOO;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.OoooOOO.get(size).OooO0Oo(view);
            }
        }
    }

    public final void OoooO() {
        o000o0O0();
        o0000oO0();
        this.o0Oo0oo.OooO00o(6);
        this.OooOo0o.OooOO0O();
        this.o0Oo0oo.OooO0o = this.OooOooo.OooO0oO();
        this.o0Oo0oo.OooO0Oo = 0;
        if (this.OooOo0O != null && this.OooOooo.OooO0Oo()) {
            Parcelable parcelable = this.OooOo0O.OooOo0;
            if (parcelable != null) {
                this.Oooo000.o000O0Oo(parcelable);
            }
            this.OooOo0O = null;
        }
        C0330OooOooO c0330OooOooO = this.o0Oo0oo;
        c0330OooOooO.OooO0oo = false;
        this.Oooo000.o000O0O(this.OooOo0, c0330OooOooO);
        C0330OooOooO c0330OooOooO2 = this.o0Oo0oo;
        c0330OooOooO2.OooO0oO = false;
        c0330OooOooO2.OooOO0O = c0330OooOooO2.OooOO0O && this.Oooooo0 != null;
        c0330OooOooO2.OooO0o0 = 4;
        o0000oOO();
        o000o0OO(false);
    }

    public void OoooO0() {
        if (this.OooOooo == null || this.Oooo000 == null) {
            return;
        }
        this.o0Oo0oo.OooOO0 = false;
        boolean z = this.o00000oo && !(this.o0000 == getWidth() && this.o0000O00 == getHeight());
        this.o0000 = 0;
        this.o0000O00 = 0;
        this.o00000oo = false;
        if (this.o0Oo0oo.OooO0o0 != 1) {
            if (!this.OooOo0o.OooOOo() && !z && this.Oooo000.o000000() == getWidth() && this.Oooo000.Ooooooo() == getHeight()) {
                this.Oooo000.o000o0O0(this);
            }
            OoooOO0();
        }
        OoooO0O();
        this.Oooo000.o000o0O0(this);
        OoooO();
        OoooOO0();
    }

    public final void OoooO00() {
        int i = this.OoooO;
        this.OoooO = 0;
        if (i == 0 || !o0000oo()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        C0919OoooOo0.OooOO0O(accessibilityEventObtain, i);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    public final void OoooO0O() {
        this.o0Oo0oo.OooO00o(1);
        OooooOO(this.o0Oo0oo);
        this.o0Oo0oo.OooOO0 = false;
        o000o0O0();
        this.OooOoO0.OooO0o();
        o0000oO0();
        o000O0o();
        o000Oo00();
        C0330OooOooO c0330OooOooO = this.o0Oo0oo;
        c0330OooOooO.OooO = c0330OooOooO.OooOO0O && this.o000OOo;
        this.o000OOo = false;
        this.o0O0O00 = false;
        c0330OooOooO.OooO0oo = c0330OooOooO.OooOO0o;
        c0330OooOooO.OooO0o = this.OooOooo.OooO0oO();
        Ooooooo(this.o00000O0);
        if (this.o0Oo0oo.OooOO0O) {
            int iOooO0oO = this.OooOo.OooO0oO();
            for (int i = 0; i < iOooO0oO; i++) {
                AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO0o(i));
                if (!abstractC0333Oooo00oO0OO00O.Oooo0oO() && (!abstractC0333Oooo00oO0OO00O.OooOo() || this.OooOooo.OooOO0o())) {
                    this.OooOoO0.OooO0o0(abstractC0333Oooo00oO0OO00O, this.Oooooo0.OooOo0o(this.o0Oo0oo, abstractC0333Oooo00oO0OO00O, OooOOO0.OooO0o0(abstractC0333Oooo00oO0OO00O), abstractC0333Oooo00oO0OO00O.OooOOoo()));
                    if (this.o0Oo0oo.OooO && abstractC0333Oooo00oO0OO00O.OooOoo() && !abstractC0333Oooo00oO0OO00O.OooOoO() && !abstractC0333Oooo00oO0OO00O.Oooo0oO() && !abstractC0333Oooo00oO0OO00O.OooOo()) {
                        this.OooOoO0.OooO0OO(o00oO0O(abstractC0333Oooo00oO0OO00O), abstractC0333Oooo00oO0OO00O);
                    }
                }
            }
        }
        if (this.o0Oo0oo.OooOO0o) {
            o000Oo0O();
            C0330OooOooO c0330OooOooO2 = this.o0Oo0oo;
            boolean z = c0330OooOooO2.OooO0oO;
            c0330OooOooO2.OooO0oO = false;
            this.Oooo000.o000O0O(this.OooOo0, c0330OooOooO2);
            this.o0Oo0oo.OooO0oO = z;
            for (int i2 = 0; i2 < this.OooOo.OooO0oO(); i2++) {
                AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O2 = o0OO00O(this.OooOo.OooO0o(i2));
                if (!abstractC0333Oooo00oO0OO00O2.Oooo0oO() && !this.OooOoO0.OooO(abstractC0333Oooo00oO0OO00O2)) {
                    int iOooO0o0 = OooOOO0.OooO0o0(abstractC0333Oooo00oO0OO00O2);
                    boolean zOooOo00 = abstractC0333Oooo00oO0OO00O2.OooOo00(8192);
                    if (!zOooOo00) {
                        iOooO0o0 |= 4096;
                    }
                    OooOOO0.C0316OooO0Oo c0316OooO0OoOooOo0o = this.Oooooo0.OooOo0o(this.o0Oo0oo, abstractC0333Oooo00oO0OO00O2, iOooO0o0, abstractC0333Oooo00oO0OO00O2.OooOOoo());
                    if (zOooOo00) {
                        o000Oo0(abstractC0333Oooo00oO0OO00O2, c0316OooO0OoOooOo0o);
                    } else {
                        this.OooOoO0.OooO00o(abstractC0333Oooo00oO0OO00O2, c0316OooO0OoOooOo0o);
                    }
                }
            }
        }
        OooOooO();
        o0000oOO();
        o000o0OO(false);
        this.o0Oo0oo.OooO0o0 = 2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    public final void OoooOO0() {
        this.o0Oo0oo.OooO00o(4);
        o000o0O0();
        o0000oO0();
        C0330OooOooO c0330OooOooO = this.o0Oo0oo;
        c0330OooOooO.OooO0o0 = 1;
        if (c0330OooOooO.OooOO0O) {
            for (int iOooO0oO = this.OooOo.OooO0oO() - 1; iOooO0oO >= 0; iOooO0oO--) {
                AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO0o(iOooO0oO));
                if (!abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                    long jO00oO0O = o00oO0O(abstractC0333Oooo00oO0OO00O);
                    OooOOO0.C0316OooO0Oo c0316OooO0OoOooOo0O = this.Oooooo0.OooOo0O(this.o0Oo0oo, abstractC0333Oooo00oO0OO00O);
                    AbstractC0333Oooo00o abstractC0333Oooo00oOooO0oO = this.OooOoO0.OooO0oO(jO00oO0O);
                    if (abstractC0333Oooo00oOooO0oO == null || abstractC0333Oooo00oOooO0oO.Oooo0oO()) {
                        this.OooOoO0.OooO0Oo(abstractC0333Oooo00oO0OO00O, c0316OooO0OoOooOo0O);
                    } else {
                        boolean zOooO0oo = this.OooOoO0.OooO0oo(abstractC0333Oooo00oOooO0oO);
                        boolean zOooO0oo2 = this.OooOoO0.OooO0oo(abstractC0333Oooo00oO0OO00O);
                        if (zOooO0oo && abstractC0333Oooo00oOooO0oO == abstractC0333Oooo00oO0OO00O) {
                            this.OooOoO0.OooO0Oo(abstractC0333Oooo00oO0OO00O, c0316OooO0OoOooOo0O);
                        } else {
                            OooOOO0.C0316OooO0Oo c0316OooO0OoOooOOO = this.OooOoO0.OooOOO(abstractC0333Oooo00oOooO0oO);
                            this.OooOoO0.OooO0Oo(abstractC0333Oooo00oO0OO00O, c0316OooO0OoOooOo0O);
                            OooOOO0.C0316OooO0Oo c0316OooO0OoOooOOO0 = this.OooOoO0.OooOOO0(abstractC0333Oooo00oO0OO00O);
                            if (c0316OooO0OoOooOOO == null) {
                                o00000O0(jO00oO0O, abstractC0333Oooo00oO0OO00O, abstractC0333Oooo00oOooO0oO);
                            } else {
                                OooOo0o(abstractC0333Oooo00oOooO0oO, abstractC0333Oooo00oO0OO00O, c0316OooO0OoOooOOO, c0316OooO0OoOooOOO0, zOooO0oo, zOooO0oo2);
                            }
                        }
                    }
                }
            }
            this.OooOoO0.OooOOOO(this.o0000oo);
        }
        this.Oooo000.o000OOo0(this.OooOo0);
        C0330OooOooO c0330OooOooO2 = this.o0Oo0oo;
        c0330OooOooO2.OooO0OO = c0330OooOooO2.OooO0o;
        this.OoooOOo = false;
        this.OoooOo0 = false;
        c0330OooOooO2.OooOO0O = false;
        c0330OooOooO2.OooOO0o = false;
        this.Oooo000.OooO0oo = false;
        ArrayList<AbstractC0333Oooo00o> arrayList = this.OooOo0.OooO0O0;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo.OooOOO) {
            abstractC0317OooOOOo.OooOOO0 = 0;
            abstractC0317OooOOOo.OooOOO = false;
            this.OooOo0.OoooO00();
        }
        this.Oooo000.o000Oo0(this.o0Oo0oo);
        o0000oOO();
        o000o0OO(false);
        this.OooOoO0.OooO0o();
        int[] iArr = this.o00000O0;
        if (Oooo0oO(iArr[0], iArr[1])) {
            OoooOOO(0, 0);
        }
        o000O00();
        o000OOo0();
    }

    public void OoooOOO(int i, int i2) {
        this.OoooOoo++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        o000(i, i2);
        AbstractC0322OooOo0 abstractC0322OooOo0 = this.o0OO00O;
        if (abstractC0322OooOo0 != null) {
            abstractC0322OooOo0.OooO0O0(this, i, i2);
        }
        List<AbstractC0322OooOo0> list = this.oo0o0Oo;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.oo0o0Oo.get(size).OooO0O0(this, i, i2);
            }
        }
        this.OoooOoo--;
    }

    public void OoooOOo() {
        int i;
        for (int size = this.o0000Ooo.size() - 1; size >= 0; size--) {
            AbstractC0333Oooo00o abstractC0333Oooo00o = this.o0000Ooo.get(size);
            if (abstractC0333Oooo00o.OooO00o.getParent() == this && !abstractC0333Oooo00o.Oooo0oO() && (i = abstractC0333Oooo00o.OooOOo0) != -1) {
                C1864jG.o000o0O(abstractC0333Oooo00o.OooO00o, i);
                abstractC0333Oooo00o.OooOOo0 = -1;
            }
        }
        this.o0000Ooo.clear();
    }

    public final boolean OoooOo0(MotionEvent motionEvent) {
        OooOo00 oooOo00 = this.Oooo0OO;
        if (oooOo00 == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return OoooooO(motionEvent);
        }
        oooOo00.OooO00o(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.Oooo0OO = null;
        }
        return true;
    }

    public void OoooOoO() {
        int measuredWidth;
        int measuredHeight;
        if (this.OooooOo != null) {
            return;
        }
        EdgeEffect edgeEffectOooO00o = this.Ooooo00.OooO00o(this, 3);
        this.OooooOo = edgeEffectOooO00o;
        if (this.OooOoO) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectOooO00o.setSize(measuredWidth, measuredHeight);
    }

    public void OoooOoo() {
        int measuredHeight;
        int measuredWidth;
        if (this.Ooooo0o != null) {
            return;
        }
        EdgeEffect edgeEffectOooO00o = this.Ooooo00.OooO00o(this, 0);
        this.Ooooo0o = edgeEffectOooO00o;
        if (this.OooOoO) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectOooO00o.setSize(measuredHeight, measuredWidth);
    }

    public void Ooooo00() {
        int measuredHeight;
        int measuredWidth;
        if (this.OooooOO != null) {
            return;
        }
        EdgeEffect edgeEffectOooO00o = this.Ooooo00.OooO00o(this, 2);
        this.OooooOO = edgeEffectOooO00o;
        if (this.OooOoO) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectOooO00o.setSize(measuredHeight, measuredWidth);
    }

    public void Ooooo0o() {
        int measuredWidth;
        int measuredHeight;
        if (this.OooooO0 != null) {
            return;
        }
        EdgeEffect edgeEffectOooO00o = this.Ooooo00.OooO00o(this, 1);
        this.OooooO0 = edgeEffectOooO00o;
        if (this.OooOoO) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectOooO00o.setSize(measuredWidth, measuredHeight);
    }

    public String OooooO0() {
        return " " + super.toString() + ", adapter:" + this.OooOooo + ", layout:" + this.Oooo000 + ", context:" + getContext();
    }

    public final void OooooOO(C0330OooOooO c0330OooOooO) {
        if (getScrollState() != 2) {
            c0330OooOooO.OooOOOo = 0;
            c0330OooOooO.OooOOo0 = 0;
        } else {
            OverScroller overScroller = this.o0ooOOo.OooOo0;
            c0330OooOooO.OooOOOo = overScroller.getFinalX() - overScroller.getCurrX();
            c0330OooOooO.OooOOo0 = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    @InterfaceC0711Ka
    public View OooooOo(float f, float f2) {
        for (int iOooO0oO = this.OooOo.OooO0oO() - 1; iOooO0oO >= 0; iOooO0oO--) {
            View viewOooO0o = this.OooOo.OooO0o(iOooO0oO);
            float translationX = viewOooO0o.getTranslationX();
            float translationY = viewOooO0o.getTranslationY();
            if (f >= viewOooO0o.getLeft() + translationX && f <= viewOooO0o.getRight() + translationX && f2 >= viewOooO0o.getTop() + translationY && f2 <= viewOooO0o.getBottom() + translationY) {
                return viewOooO0o;
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public AbstractC0333Oooo00o Oooooo(@InterfaceC1485da View view) {
        View viewOooooo0 = Oooooo0(view);
        if (viewOooooo0 == null) {
            return null;
        }
        return o0Oo0oo(viewOooooo0);
    }

    @InterfaceC0711Ka
    public View Oooooo0(@InterfaceC1485da View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean OoooooO(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.Oooo0O0.size();
        for (int i = 0; i < size; i++) {
            OooOo00 oooOo00 = this.Oooo0O0.get(i);
            if (oooOo00.OooO0OO(this, motionEvent) && action != 3) {
                this.Oooo0OO = oooOo00;
                return true;
            }
        }
        return false;
    }

    public final void Ooooooo(int[] iArr) {
        int iOooO0oO = this.OooOo.OooO0oO();
        if (iOooO0oO == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iOooO0oO; i3++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO0o(i3));
            if (!abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                int iOooOOOo = abstractC0333Oooo00oO0OO00O.OooOOOo();
                if (iOooOOOo < i) {
                    i = iOooOOOo;
                }
                if (iOooOOOo > i2) {
                    i2 = iOooOOOo;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null || !abstractC0317OooOOOo.o0000OOo(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0320OooOOo0) && this.Oooo000.OooOo0((C0320OooOOo0) layoutParams);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    public int computeHorizontalScrollExtent() {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null && abstractC0317OooOOOo.OooOOoo()) {
            return this.Oooo000.OooOoO0(this.o0Oo0oo);
        }
        return 0;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    public int computeHorizontalScrollOffset() {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null && abstractC0317OooOOOo.OooOOoo()) {
            return this.Oooo000.OooOoO(this.o0Oo0oo);
        }
        return 0;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    public int computeHorizontalScrollRange() {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null && abstractC0317OooOOOo.OooOOoo()) {
            return this.Oooo000.OooOoOO(this.o0Oo0oo);
        }
        return 0;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    public int computeVerticalScrollExtent() {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null && abstractC0317OooOOOo.OooOo00()) {
            return this.Oooo000.OooOoo0(this.o0Oo0oo);
        }
        return 0;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    public int computeVerticalScrollOffset() {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null && abstractC0317OooOOOo.OooOo00()) {
            return this.Oooo000.OooOoo(this.o0Oo0oo);
        }
        return 0;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC1082To
    public int computeVerticalScrollRange() {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null && abstractC0317OooOOOo.OooOo00()) {
            return this.Oooo000.OooOooO(this.o0Oo0oo);
        }
        return 0;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().OooO00o(f, f2, z);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().OooO0O0(f, f2);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().OooO0OO(i, i2, iArr, iArr2);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().OooO0o(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        float paddingRight;
        int paddingBottom;
        super.draw(canvas);
        int size = this.Oooo0.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            this.Oooo0.get(i).OooOO0O(canvas, this, this.o0Oo0oo);
        }
        EdgeEffect edgeEffect = this.Ooooo0o;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom2 = this.OooOoO ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.Ooooo0o;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.OooooO0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.OooOoO) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.OooooO0;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.OooooOO;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.OooOoO ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.OooooOO;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.OooooOo;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.OooOoO) {
                paddingRight = (-getWidth()) + getPaddingRight();
                paddingBottom = (-getHeight()) + getPaddingBottom();
            } else {
                paddingRight = -getWidth();
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.OooooOo;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.Oooooo0 == null || this.Oooo0.size() <= 0 || !this.Oooooo0.OooOOo0()) ? z : true) {
            C1864jG.o000Oo0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View viewO0000o0;
        boolean z;
        View viewO0000oo0 = this.Oooo000.o0000oo0(view, i);
        if (viewO0000oo0 != null) {
            return viewO0000oo0;
        }
        boolean z2 = (this.OooOooo == null || this.Oooo000 == null || o0000O0() || this.OoooO0) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i == 2 || i == 1)) {
            if (this.Oooo000.OooOo00()) {
                int i2 = i == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (o0000o0) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.Oooo000.OooOOoo()) {
                int i3 = (this.Oooo000.o00O0O() == 1) ^ (i == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i3) == null;
                if (o0000o0) {
                    i = i3;
                }
                z = z3;
            }
            if (z) {
                Oooo0OO();
                if (Oooooo0(view) == null) {
                    return null;
                }
                o000o0O0();
                this.Oooo000.o0000o0(view, i, this.OooOo0, this.o0Oo0oo);
                o000o0OO(false);
            }
            viewO0000o0 = focusFinder.findNextFocus(this, view, i);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus == null && z2) {
                Oooo0OO();
                if (Oooooo0(view) == null) {
                    return null;
                }
                o000o0O0();
                viewO0000o0 = this.Oooo000.o0000o0(view, i, this.OooOo0, this.o0Oo0oo);
                o000o0OO(false);
            } else {
                viewO0000o0 = viewFindNextFocus;
            }
        }
        if (viewO0000o0 == null || viewO0000o0.hasFocusable()) {
            return o000OO(view, viewO0000o0, i) ? viewO0000o0 : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        o000OOO(viewO0000o0, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            return abstractC0317OooOOOo.Oooo();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + OooooO0());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            return abstractC0317OooOOOo.OoooO00(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + OooooO0());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @InterfaceC0711Ka
    public AbstractC0314OooO0oo getAdapter() {
        return this.OooOooo;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        return abstractC0317OooOOOo != null ? abstractC0317OooOOOo.OoooO0O() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        OooOO0O oooOO0O = this.o00000;
        return oooOO0O == null ? super.getChildDrawingOrder(i, i2) : oooOO0O.OooO00o(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.OooOoO;
    }

    @InterfaceC0711Ka
    public C0301OooOo0O getCompatAccessibilityDelegate() {
        return this.o000000o;
    }

    @InterfaceC1485da
    public C0315OooOO0o getEdgeEffectFactory() {
        return this.Ooooo00;
    }

    @InterfaceC0711Ka
    public OooOOO0 getItemAnimator() {
        return this.Oooooo0;
    }

    public int getItemDecorationCount() {
        return this.Oooo0.size();
    }

    @InterfaceC0711Ka
    public AbstractC0317OooOOOo getLayoutManager() {
        return this.Oooo000;
    }

    public int getMaxFlingVelocity() {
        return this.oo000o;
    }

    public int getMinFlingVelocity() {
        return this.o00ooo;
    }

    public long getNanoTime() {
        if (o0000OoO) {
            return System.nanoTime();
        }
        return 0L;
    }

    @InterfaceC0711Ka
    public AbstractC0321OooOOoo getOnFlingListener() {
        return this.o00o0O;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.o0ooOO0;
    }

    @InterfaceC1485da
    public C0324OooOo0o getRecycledViewPool() {
        return this.OooOo0.OooOO0();
    }

    public int getScrollState() {
        return this.Oooooo;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().OooOO0O();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.Oooo0o0;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.OoooO0;
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().OooOOO0();
    }

    public void o000(@InterfaceC5553yi int i, @InterfaceC5553yi int i2) {
    }

    public void o0000() {
        this.OooooOo = null;
        this.OooooO0 = null;
        this.OooooOO = null;
        this.Ooooo0o = null;
    }

    public final String o000000(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    public Rect o000000O(View view) {
        C0320OooOOo0 c0320OooOOo0 = (C0320OooOOo0) view.getLayoutParams();
        if (!c0320OooOOo0.OooO0OO) {
            return c0320OooOOo0.OooO0O0;
        }
        if (this.o0Oo0oo.OooOO0() && (c0320OooOOo0.OooO0o() || c0320OooOOo0.OooO0oo())) {
            return c0320OooOOo0.OooO0O0;
        }
        Rect rect = c0320OooOOo0.OooO0O0;
        rect.set(0, 0, 0, 0);
        int size = this.Oooo0.size();
        for (int i = 0; i < size; i++) {
            this.OooOoo0.set(0, 0, 0, 0);
            this.Oooo0.get(i).OooO0oO(this.OooOoo0, view, this, this.o0Oo0oo);
            int i2 = rect.left;
            Rect rect2 = this.OooOoo0;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c0320OooOOo0.OooO0OO = false;
        return rect;
    }

    @InterfaceC1485da
    public OooOOOO o000000o(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return this.Oooo0.get(i);
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public boolean o00000O() {
        return this.Oooo0o;
    }

    public final void o00000O0(long j, AbstractC0333Oooo00o abstractC0333Oooo00o, AbstractC0333Oooo00o abstractC0333Oooo00o2) {
        int iOooO0oO = this.OooOo.OooO0oO();
        for (int i = 0; i < iOooO0oO; i++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO0o(i));
            if (abstractC0333Oooo00oO0OO00O != abstractC0333Oooo00o && o00oO0O(abstractC0333Oooo00oO0OO00O) == j) {
                AbstractC0314OooO0oo abstractC0314OooO0oo = this.OooOooo;
                if (abstractC0314OooO0oo == null || !abstractC0314OooO0oo.OooOO0o()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + abstractC0333Oooo00oO0OO00O + " \n View Holder 2:" + abstractC0333Oooo00o + OooooO0());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + abstractC0333Oooo00oO0OO00O + " \n View Holder 2:" + abstractC0333Oooo00o + OooooO0());
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Problem while matching changed view holders with the newones. The pre-layout information for the change holder ");
        sb.append(abstractC0333Oooo00o2);
        sb.append(" cannot be found but it is necessary for ");
        sb.append(abstractC0333Oooo00o);
        sb.append(OooooO0());
    }

    public boolean o00000OO() {
        return !this.Oooo0oo || this.OoooOOo || this.OooOo0o.OooOOo0();
    }

    public final boolean o00000Oo() {
        int iOooO0oO = this.OooOo.OooO0oO();
        for (int i = 0; i < iOooO0oO; i++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO0o(i));
            if (abstractC0333Oooo00oO0OO00O != null && !abstractC0333Oooo00oO0OO00O.Oooo0oO() && abstractC0333Oooo00oO0OO00O.OooOoo()) {
                return true;
            }
        }
        return false;
    }

    public void o00000o0() {
        this.OooOo0o = new androidx.recyclerview.widget.OooO00o(new OooO0o());
    }

    public final void o00000oO() {
        this.OooOo = new C0284OooO0o0(new C0312OooO0o0());
    }

    @PH
    public void o00000oo(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.OooOO0O(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C0596Gj.OooO0O0.OooO00o), resources.getDimensionPixelSize(C0596Gj.OooO0O0.OooO0OO), resources.getDimensionPixelOffset(C0596Gj.OooO0O0.OooO0O0));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + OooooO0());
        }
    }

    public void o0000O(int i) {
        if (this.Oooo000 == null) {
            return;
        }
        setScrollState(2);
        this.Oooo000.o000o00O(i);
        awakenScrollBars();
    }

    public boolean o0000O0() {
        return this.OoooOoO > 0;
    }

    public void o0000O00() {
        if (this.Oooo0.size() == 0) {
            return;
        }
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.OooOOO("Cannot invalidate item decorations during a scroll or layout");
        }
        o0000OO0();
        requestLayout();
    }

    @Deprecated
    public boolean o0000O0O() {
        return isLayoutSuppressed();
    }

    public void o0000OO() {
        int iOooOO0 = this.OooOo.OooOO0();
        for (int i = 0; i < iOooOO0; i++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i));
            if (abstractC0333Oooo00oO0OO00O != null && !abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                abstractC0333Oooo00oO0OO00O.OooO0O0(6);
            }
        }
        o0000OO0();
        this.OooOo0.OooOo0();
    }

    public void o0000OO0() {
        int iOooOO0 = this.OooOo.OooOO0();
        for (int i = 0; i < iOooOO0; i++) {
            ((C0320OooOOo0) this.OooOo.OooO(i).getLayoutParams()).OooO0OO = true;
        }
        this.OooOo0.OooOo00();
    }

    public void o0000OOO(int i, int i2) {
        o0000OOo(i, i2, null, 1);
    }

    public final void o0000OOo(int i, int i2, @InterfaceC0711Ka MotionEvent motionEvent, int i3) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null || this.OoooO0) {
            return;
        }
        int[] iArr = this.o00000o0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zOooOOoo = abstractC0317OooOOOo.OooOOoo();
        boolean zOooOo00 = this.Oooo000.OooOo00();
        int i4 = zOooOo00 ? (zOooOOoo ? 1 : 0) | 2 : zOooOOoo ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iO000O0 = i - o000O0(i, height);
        int iO000O0Oo = i2 - o000O0Oo(i2, width);
        OooO0o(i4, i3);
        if (OooO0O0(zOooOOoo ? iO000O0 : 0, zOooOo00 ? iO000O0Oo : 0, this.o00000o0, this.o00000OO, i3)) {
            int[] iArr2 = this.o00000o0;
            iO000O0 -= iArr2[0];
            iO000O0Oo -= iArr2[1];
        }
        o000Oo0o(zOooOOoo ? iO000O0 : 0, zOooOo00 ? iO000O0Oo : 0, motionEvent, i3);
        RunnableC0291OooOO0o runnableC0291OooOO0o = this.o0ooOoO;
        if (runnableC0291OooOO0o != null && (iO000O0 != 0 || iO000O0Oo != 0)) {
            runnableC0291OooOO0o.OooO0o(this, iO000O0, iO000O0Oo);
        }
        OooO0oO(i3);
    }

    public void o0000Oo(@InterfaceC5553yi int i) {
        int iOooO0oO = this.OooOo.OooO0oO();
        for (int i2 = 0; i2 < iOooO0oO; i2++) {
            this.OooOo.OooO0o(i2).offsetTopAndBottom(i);
        }
    }

    public void o0000Oo0(@InterfaceC5553yi int i) {
        int iOooO0oO = this.OooOo.OooO0oO();
        for (int i2 = 0; i2 < iOooO0oO; i2++) {
            this.OooOo.OooO0o(i2).offsetLeftAndRight(i);
        }
    }

    public void o0000OoO(int i, int i2) {
        int iOooOO0 = this.OooOo.OooOO0();
        for (int i3 = 0; i3 < iOooOO0; i3++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i3));
            if (abstractC0333Oooo00oO0OO00O != null && !abstractC0333Oooo00oO0OO00O.Oooo0oO() && abstractC0333Oooo00oO0OO00O.OooO0OO >= i) {
                if (o0000O0O) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("offsetPositionRecordsForInsert attached child ");
                    sb.append(i3);
                    sb.append(" holder ");
                    sb.append(abstractC0333Oooo00oO0OO00O);
                    sb.append(" now at position ");
                    sb.append(abstractC0333Oooo00oO0OO00O.OooO0OO + i2);
                }
                abstractC0333Oooo00oO0OO00O.OooOooo(i2, false);
                this.o0Oo0oo.OooO0oO = true;
            }
        }
        this.OooOo0.OooOo0o(i, i2);
        requestLayout();
    }

    @SuppressLint({"InlinedApi"})
    public final void o0000Ooo() {
        if (C1864jG.OoooOo0(this) == 0) {
            C1864jG.o000o0Oo(this, 8);
        }
    }

    public void o0000o(@InterfaceC1485da View view) {
    }

    public void o0000o0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iOooOO0 = this.OooOo.OooOO0();
        if (i < i2) {
            i5 = -1;
            i4 = i;
            i3 = i2;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i7 = 0; i7 < iOooOO0; i7++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i7));
            if (abstractC0333Oooo00oO0OO00O != null && (i6 = abstractC0333Oooo00oO0OO00O.OooO0OO) >= i4 && i6 <= i3) {
                if (o0000O0O) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("offsetPositionRecordsForMove attached child ");
                    sb.append(i7);
                    sb.append(" holder ");
                    sb.append(abstractC0333Oooo00oO0OO00O);
                }
                if (abstractC0333Oooo00oO0OO00O.OooO0OO == i) {
                    abstractC0333Oooo00oO0OO00O.OooOooo(i2 - i, false);
                } else {
                    abstractC0333Oooo00oO0OO00O.OooOooo(i5, false);
                }
                this.o0Oo0oo.OooO0oO = true;
            }
        }
        this.OooOo0.OooOo(i, i2);
        requestLayout();
    }

    public void o0000o0O(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iOooOO0 = this.OooOo.OooOO0();
        for (int i4 = 0; i4 < iOooOO0; i4++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i4));
            if (abstractC0333Oooo00oO0OO00O != null && !abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                int i5 = abstractC0333Oooo00oO0OO00O.OooO0OO;
                if (i5 >= i3) {
                    if (o0000O0O) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("offsetPositionRecordsForRemove attached child ");
                        sb.append(i4);
                        sb.append(" holder ");
                        sb.append(abstractC0333Oooo00oO0OO00O);
                        sb.append(" now at position ");
                        sb.append(abstractC0333Oooo00oO0OO00O.OooO0OO - i2);
                    }
                    abstractC0333Oooo00oO0OO00O.OooOooo(-i2, z);
                } else if (i5 >= i) {
                    if (o0000O0O) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("offsetPositionRecordsForRemove attached child ");
                        sb2.append(i4);
                        sb2.append(" holder ");
                        sb2.append(abstractC0333Oooo00oO0OO00O);
                        sb2.append(" now REMOVED");
                    }
                    abstractC0333Oooo00oO0OO00O.OooO(i - 1, -i2, z);
                }
                this.o0Oo0oo.OooO0oO = true;
            }
        }
        this.OooOo0.OooOoO0(i, i2, z);
        requestLayout();
    }

    public void o0000o0o(@InterfaceC1485da View view) {
    }

    public boolean o0000oO() {
        OooOOO0 oooOOO0 = this.Oooooo0;
        return oooOOO0 != null && oooOOO0.OooOOo0();
    }

    public void o0000oO0() {
        this.OoooOoO++;
    }

    public void o0000oOO() {
        o0000oOo(true);
    }

    public void o0000oOo(boolean z) {
        int i = this.OoooOoO - 1;
        this.OoooOoO = i;
        if (i < 1) {
            if (o0000O0 && i < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + OooooO0());
            }
            this.OoooOoO = 0;
            if (z) {
                OoooO00();
                OoooOOo();
            }
        }
    }

    public boolean o0000oo() {
        AccessibilityManager accessibilityManager = this.o000oOoO;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public final void o0000oo0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.OoooooO) {
            int i = actionIndex == 0 ? 1 : 0;
            this.OoooooO = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.o00O0O = x;
            this.o0OoOo0 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.o00Oo0 = y;
            this.ooOO = y;
        }
    }

    public void o0000ooO(int i) {
    }

    public void o000O(@InterfaceC1485da OooOo00 oooOo00) {
        this.Oooo0O0.remove(oooOo00);
        if (this.Oooo0OO == oooOo00) {
            this.Oooo0OO = null;
        }
    }

    public final int o000O0(int i, float f) {
        float fOooOO0;
        EdgeEffect edgeEffect;
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect2 = this.Ooooo0o;
        float f2 = 0.0f;
        if (edgeEffect2 == null || C3710oOOoOOO.OooO0Oo(edgeEffect2) == 0.0f) {
            EdgeEffect edgeEffect3 = this.OooooOO;
            if (edgeEffect3 != null && C3710oOOoOOO.OooO0Oo(edgeEffect3) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    edgeEffect = this.OooooOO;
                    edgeEffect.onRelease();
                    invalidate();
                } else {
                    fOooOO0 = C3710oOOoOOO.OooOO0(this.OooooOO, width, height);
                    if (C3710oOOoOOO.OooO0Oo(this.OooooOO) == 0.0f) {
                        this.OooooOO.onRelease();
                    }
                    f2 = fOooOO0;
                    invalidate();
                }
            }
        } else if (canScrollHorizontally(-1)) {
            edgeEffect = this.Ooooo0o;
            edgeEffect.onRelease();
            invalidate();
        } else {
            fOooOO0 = -C3710oOOoOOO.OooOO0(this.Ooooo0o, -width, 1.0f - height);
            if (C3710oOOoOOO.OooO0Oo(this.Ooooo0o) == 0.0f) {
                this.Ooooo0o.onRelease();
            }
            f2 = fOooOO0;
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    public final void o000O00() {
        View viewFindViewById;
        if (!this.o0ooOO0 || this.OooOooo == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!o0000o0O || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.OooOo.OooOOO(focusedChild)) {
                    return;
                }
            } else if (this.OooOo.OooO0oO() == 0) {
                requestFocus();
                return;
            }
        }
        View viewOoOO = null;
        AbstractC0333Oooo00o abstractC0333Oooo00oO00Oo0 = (this.o0Oo0oo.OooOOO == -1 || !this.OooOooo.OooOO0o()) ? null : o00Oo0(this.o0Oo0oo.OooOOO);
        if (abstractC0333Oooo00oO00Oo0 != null && !this.OooOo.OooOOO(abstractC0333Oooo00oO00Oo0.OooO00o) && abstractC0333Oooo00oO00Oo0.OooO00o.hasFocusable()) {
            viewOoOO = abstractC0333Oooo00oO00Oo0.OooO00o;
        } else if (this.OooOo.OooO0oO() > 0) {
            viewOoOO = ooOO();
        }
        if (viewOoOO != null) {
            int i = this.o0Oo0oo.OooOOOO;
            if (i != -1 && (viewFindViewById = viewOoOO.findViewById(i)) != null && viewFindViewById.isFocusable()) {
                viewOoOO = viewFindViewById;
            }
            viewOoOO.requestFocus();
        }
    }

    public void o000O000() {
        if (this.o000000O || !this.Oooo0o0) {
            return;
        }
        C1864jG.o000O00O(this, this.o00000oO);
        this.o000000O = true;
    }

    public final void o000O00O() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.Ooooo0o;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.Ooooo0o.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.OooooO0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.OooooO0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.OooooOO;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.OooooOO.isFinished();
        }
        EdgeEffect edgeEffect4 = this.OooooOo;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.OooooOo.isFinished();
        }
        if (zIsFinished) {
            C1864jG.o000Oo0(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    public final void o000O0O(float f, float f2, float f3, float f4) {
        boolean z;
        EdgeEffect edgeEffect;
        float width;
        float height;
        boolean z2 = true;
        if (f2 >= 0.0f) {
            if (f2 > 0.0f) {
                Ooooo00();
                edgeEffect = this.OooooOO;
                width = f2 / getWidth();
                height = f3 / getHeight();
            } else {
                z = false;
            }
            if (f4 < 0.0f) {
                Ooooo0o();
                C3710oOOoOOO.OooOO0(this.OooooO0, (-f4) / getHeight(), f / getWidth());
            } else if (f4 > 0.0f) {
                OoooOoO();
                C3710oOOoOOO.OooOO0(this.OooooOo, f4 / getHeight(), 1.0f - (f / getWidth()));
            } else {
                z2 = z;
            }
            if (z2 && f2 == 0.0f && f4 == 0.0f) {
                return;
            }
            C1864jG.o000Oo0(this);
        }
        OoooOoo();
        edgeEffect = this.Ooooo0o;
        width = (-f2) / getWidth();
        height = 1.0f - (f3 / getHeight());
        C3710oOOoOOO.OooOO0(edgeEffect, width, height);
        z = true;
        if (f4 < 0.0f) {
            Ooooo0o();
            C3710oOOoOOO.OooOO0(this.OooooO0, (-f4) / getHeight(), f / getWidth());
        } else if (f4 > 0.0f) {
            OoooOoO();
            C3710oOOoOOO.OooOO0(this.OooooOo, f4 / getHeight(), 1.0f - (f / getWidth()));
        } else {
            z2 = z;
        }
        if (z2) {
        }
        C1864jG.o000Oo0(this);
    }

    public boolean o000O0O0(View view) {
        o000o0O0();
        boolean zOooOOo = this.OooOo.OooOOo(view);
        if (zOooOOo) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(view);
            this.OooOo0.Oooo(abstractC0333Oooo00oO0OO00O);
            this.OooOo0.Oooo0(abstractC0333Oooo00oO0OO00O);
            if (o0000O0O) {
                StringBuilder sb = new StringBuilder();
                sb.append("after removing animated view: ");
                sb.append(view);
                sb.append(", ");
                sb.append(this);
            }
        }
        o000o0OO(!zOooOOo);
        return zOooOOo;
    }

    public final void o000O0o() {
        boolean z;
        if (this.OoooOOo) {
            this.OooOo0o.OooOoO();
            if (this.OoooOo0) {
                this.Oooo000.o000(this);
            }
        }
        if (o000OoO()) {
            this.OooOo0o.OooOo();
        } else {
            this.OooOo0o.OooOO0O();
        }
        boolean z2 = this.o0O0O00 || this.o000OOo;
        this.o0Oo0oo.OooOO0O = this.Oooo0oo && this.Oooooo0 != null && ((z = this.OoooOOo) || z2 || this.Oooo000.OooO0oo) && (!z || this.OooOooo.OooOO0o());
        C0330OooOooO c0330OooOooO = this.o0Oo0oo;
        c0330OooOooO.OooOO0o = c0330OooOooO.OooOO0O && z2 && !this.OoooOOo && o000OoO();
    }

    public void o000O0o0(@InterfaceC1485da OooOOOO oooOOOO) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.OooOOO("Cannot remove item decoration during a scroll  or layout");
        }
        this.Oooo0.remove(oooOOOO);
        if (this.Oooo0.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        o0000OO0();
        requestLayout();
    }

    public void o000O0oO(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            o000O0o0(o000000o(i));
            return;
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public void o000O0oo(@InterfaceC1485da InterfaceC0319OooOOo interfaceC0319OooOOo) {
        List<InterfaceC0319OooOOo> list = this.OoooOOO;
        if (list == null) {
            return;
        }
        list.remove(interfaceC0319OooOOo);
    }

    public final boolean o000OO(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || view2 == view || Oooooo0(view2) == null) {
            return false;
        }
        if (view == null || Oooooo0(view) == null) {
            return true;
        }
        this.OooOoo0.set(0, 0, view.getWidth(), view.getHeight());
        this.OooOoo.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.OooOoo0);
        offsetDescendantRectToMyCoords(view2, this.OooOoo);
        byte b = -1;
        int i3 = this.Oooo000.o00O0O() == 1 ? -1 : 1;
        Rect rect = this.OooOoo0;
        int i4 = rect.left;
        Rect rect2 = this.OooOoo;
        int i5 = rect2.left;
        if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
            i2 = 1;
        } else {
            int i6 = rect.right;
            int i7 = rect2.right;
            i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
            b = 1;
        } else {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if ((i10 <= i11 && i8 < i11) || i8 <= i9) {
                b = 0;
            }
        }
        if (i == 1) {
            return b < 0 || (b == 0 && i2 * i3 < 0);
        }
        if (i == 2) {
            return b > 0 || (b == 0 && i2 * i3 > 0);
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return b < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return b > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i + OooooO0());
    }

    public void o000OO00(@InterfaceC1485da AbstractC0322OooOo0 abstractC0322OooOo0) {
        List<AbstractC0322OooOo0> list = this.oo0o0Oo;
        if (list != null) {
            list.remove(abstractC0322OooOo0);
        }
    }

    public void o000OO0O() {
        OooOOO0 oooOOO0 = this.Oooooo0;
        if (oooOOO0 != null) {
            oooOOO0.OooOO0o();
        }
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.o000OOO(this.OooOo0);
            this.Oooo000.o000OOo0(this.OooOo0);
        }
        this.OooOo0.OooO0Oo();
    }

    public void o000OO0o() {
        AbstractC0333Oooo00o abstractC0333Oooo00o;
        int iOooO0oO = this.OooOo.OooO0oO();
        for (int i = 0; i < iOooO0oO; i++) {
            View viewOooO0o = this.OooOo.OooO0o(i);
            AbstractC0333Oooo00o abstractC0333Oooo00oO0Oo0oo = o0Oo0oo(viewOooO0o);
            if (abstractC0333Oooo00oO0Oo0oo != null && (abstractC0333Oooo00o = abstractC0333Oooo00oO0Oo0oo.OooO) != null) {
                View view = abstractC0333Oooo00o.OooO00o;
                int left = viewOooO0o.getLeft();
                int top = viewOooO0o.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    public final void o000OOO(@InterfaceC1485da View view, @InterfaceC0711Ka View view2) {
        View view3 = view2 != null ? view2 : view;
        this.OooOoo0.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0320OooOOo0) {
            C0320OooOOo0 c0320OooOOo0 = (C0320OooOOo0) layoutParams;
            if (!c0320OooOOo0.OooO0OO) {
                Rect rect = c0320OooOOo0.OooO0O0;
                Rect rect2 = this.OooOoo0;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.OooOoo0);
            offsetRectIntoDescendantCoords(view, this.OooOoo0);
        }
        this.Oooo000.o000Ooo0(this, view, this.OooOoo0, !this.Oooo0oo, view2 == null);
    }

    public final int o000OOo(View view) {
        int id;
        loop0: while (true) {
            id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                }
            }
            break loop0;
        }
        return id;
    }

    public final void o000OOo0() {
        C0330OooOooO c0330OooOooO = this.o0Oo0oo;
        c0330OooOooO.OooOOO = -1L;
        c0330OooOooO.OooOOO0 = -1;
        c0330OooOooO.OooOOOO = -1;
    }

    public final void o000OOoO() {
        VelocityTracker velocityTracker = this.Ooooooo;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        OooO0oO(0);
        o000O00O();
    }

    public void o000Oo(int i, int i2, @InterfaceC0711Ka int[] iArr) {
        o000o0O0();
        o0000oO0();
        C5590zA.OooO0O0(o000O0O);
        OooooOO(this.o0Oo0oo);
        int iO000o00 = i != 0 ? this.Oooo000.o000o00(i, this.OooOo0, this.o0Oo0oo) : 0;
        int iO000o00o = i2 != 0 ? this.Oooo000.o000o00o(i2, this.OooOo0, this.o0Oo0oo) : 0;
        C5590zA.OooO0Oo();
        o000OO0o();
        o0000oOO();
        o000o0OO(false);
        if (iArr != null) {
            iArr[0] = iO000o00;
            iArr[1] = iO000o00o;
        }
    }

    public void o000Oo0(AbstractC0333Oooo00o abstractC0333Oooo00o, OooOOO0.C0316OooO0Oo c0316OooO0Oo) {
        abstractC0333Oooo00o.Oooo0O0(0, 8192);
        if (this.o0Oo0oo.OooO && abstractC0333Oooo00o.OooOoo() && !abstractC0333Oooo00o.OooOoO() && !abstractC0333Oooo00o.Oooo0oO()) {
            this.OooOoO0.OooO0OO(o00oO0O(abstractC0333Oooo00o), abstractC0333Oooo00o);
        }
        this.OooOoO0.OooO0o0(abstractC0333Oooo00o, c0316OooO0Oo);
    }

    public final void o000Oo00() {
        int iOooOO0;
        View focusedChild = (this.o0ooOO0 && hasFocus() && this.OooOooo != null) ? getFocusedChild() : null;
        AbstractC0333Oooo00o abstractC0333Oooo00oOooooo = focusedChild != null ? Oooooo(focusedChild) : null;
        if (abstractC0333Oooo00oOooooo == null) {
            o000OOo0();
            return;
        }
        this.o0Oo0oo.OooOOO = this.OooOooo.OooOO0o() ? abstractC0333Oooo00oOooooo.OooOOO() : -1L;
        C0330OooOooO c0330OooOooO = this.o0Oo0oo;
        if (this.OoooOOo) {
            iOooOO0 = -1;
        } else {
            iOooOO0 = abstractC0333Oooo00oOooooo.OooOoO() ? abstractC0333Oooo00oOooooo.OooO0Oo : abstractC0333Oooo00oOooooo.OooOO0();
        }
        c0330OooOooO.OooOOO0 = iOooOO0;
        this.o0Oo0oo.OooOOOO = o000OOo(abstractC0333Oooo00oOooooo.OooO00o);
    }

    public void o000Oo0O() {
        int iOooOO0 = this.OooOo.OooOO0();
        for (int i = 0; i < iOooOO0; i++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i));
            if (o0000O0 && abstractC0333Oooo00oO0OO00O.OooO0OO == -1 && !abstractC0333Oooo00oO0OO00O.OooOoO()) {
                throw new IllegalStateException("view holder cannot have position -1 unless it is removed" + OooooO0());
            }
            if (!abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                abstractC0333Oooo00oO0OO00O.Oooo0();
            }
        }
    }

    public boolean o000Oo0o(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        Oooo0OO();
        if (this.OooOooo != null) {
            int[] iArr = this.o00000o0;
            iArr[0] = 0;
            iArr[1] = 0;
            o000Oo(i, i2, iArr);
            int[] iArr2 = this.o00000o0;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i4 = i9;
            i5 = i8;
            i6 = i - i8;
            i7 = i2 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.Oooo0.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.o00000o0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        OooO0OO(i5, i4, i6, i7, this.o00000OO, i3, iArr3);
        int[] iArr4 = this.o00000o0;
        int i10 = iArr4[0];
        int i11 = i6 - i10;
        int i12 = iArr4[1];
        int i13 = i7 - i12;
        boolean z = (i10 == 0 && i12 == 0) ? false : true;
        int i14 = this.o00O0O;
        int[] iArr5 = this.o00000OO;
        int i15 = iArr5[0];
        this.o00O0O = i14 - i15;
        int i16 = this.o00Oo0;
        int i17 = iArr5[1];
        this.o00Oo0 = i16 - i17;
        int[] iArr6 = this.o00000Oo;
        iArr6[0] = iArr6[0] + i15;
        iArr6[1] = iArr6[1] + i17;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C1322b7.OooOO0o(motionEvent, 8194)) {
                o000O0O(motionEvent.getX(), i11, motionEvent.getY(), i13);
            }
            Oooo00O(i, i2);
        }
        if (i5 != 0 || i4 != 0) {
            OoooOOO(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i5 == 0 && i4 == 0) ? false : true;
    }

    public final boolean o000OoO() {
        return this.Oooooo0 != null && this.Oooo000.o000ooO();
    }

    public void o000OoOO(int i) {
        if (this.OoooO0) {
            return;
        }
        o000o0Oo();
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null) {
            return;
        }
        abstractC0317OooOOOo.o000o00O(i);
        awakenScrollBars();
    }

    public final void o000OoOo(@InterfaceC0711Ka AbstractC0314OooO0oo<?> abstractC0314OooO0oo, boolean z, boolean z2) {
        AbstractC0314OooO0oo abstractC0314OooO0oo2 = this.OooOooo;
        if (abstractC0314OooO0oo2 != null) {
            abstractC0314OooO0oo2.Oooo0(this.OooOo00);
            this.OooOooo.OooOoOO(this);
        }
        if (!z || z2) {
            o000OO0O();
        }
        this.OooOo0o.OooOoO();
        AbstractC0314OooO0oo<?> abstractC0314OooO0oo3 = this.OooOooo;
        this.OooOooo = abstractC0314OooO0oo;
        if (abstractC0314OooO0oo != null) {
            abstractC0314OooO0oo.Oooo000(this.OooOo00);
            abstractC0314OooO0oo.OooOo0o(this);
        }
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.o0000OOO(abstractC0314OooO0oo3, this.OooOooo);
        }
        this.OooOo0.OooOoO(abstractC0314OooO0oo3, this.OooOooo, z);
        this.o0Oo0oo.OooO0oO = true;
    }

    public void o000Ooo(boolean z) {
        this.OoooOo0 = z | this.OoooOo0;
        this.OoooOOo = true;
        o0000OO();
    }

    @PH
    public boolean o000Ooo0(AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        if (!o0000O0()) {
            C1864jG.o000o0O(abstractC0333Oooo00o.OooO00o, i);
            return true;
        }
        abstractC0333Oooo00o.OooOOo0 = i;
        this.o0000Ooo.add(abstractC0333Oooo00o);
        return false;
    }

    public final boolean o000OooO(@InterfaceC1485da EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        return o00000(-i) < C3710oOOoOOO.OooO0Oo(edgeEffect) * ((float) i2);
    }

    public boolean o000Oooo(AccessibilityEvent accessibilityEvent) {
        if (!o0000O0()) {
            return false;
        }
        int iOooO0Oo = accessibilityEvent != null ? C0919OoooOo0.OooO0Oo(accessibilityEvent) : 0;
        this.OoooO |= iOooO0Oo != 0 ? iOooO0Oo : 0;
        return true;
    }

    public void o000o00(@InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC0711Ka Interpolator interpolator) {
        o000o00O(i, i2, interpolator, Integer.MIN_VALUE);
    }

    public void o000o000(@InterfaceC5553yi int i, @InterfaceC5553yi int i2) {
        o000o00(i, i2, null);
    }

    public void o000o00O(@InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC0711Ka Interpolator interpolator, int i3) {
        o000o00o(i, i2, interpolator, i3, false);
    }

    public void o000o00o(@InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC0711Ka Interpolator interpolator, int i3, boolean z) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null || this.OoooO0) {
            return;
        }
        if (!abstractC0317OooOOOo.OooOOoo()) {
            i = 0;
        }
        if (!this.Oooo000.OooOo00()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            OooO0o(i4, 1);
        }
        this.o0ooOOo.OooO0o0(i, i2, i3, interpolator);
    }

    public void o000o0O0() {
        int i = this.Oooo + 1;
        this.Oooo = i;
        if (i != 1 || this.OoooO0) {
            return;
        }
        this.OoooO00 = false;
    }

    public void o000o0OO(boolean z) {
        if (this.Oooo < 1) {
            if (o0000O0) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + OooooO0());
            }
            this.Oooo = 1;
        }
        if (!z && !this.OoooO0) {
            this.OoooO00 = false;
        }
        if (this.Oooo == 1) {
            if (z && this.OoooO00 && !this.OoooO0 && this.Oooo000 != null && this.OooOooo != null) {
                OoooO0();
            }
            if (!this.OoooO0) {
                this.OoooO00 = false;
            }
        }
        this.Oooo--;
    }

    public void o000o0Oo() {
        setScrollState(0);
        o000o0o0();
    }

    public void o000o0o(@InterfaceC0711Ka AbstractC0314OooO0oo abstractC0314OooO0oo, boolean z) {
        setLayoutFrozen(false);
        o000OoOo(abstractC0314OooO0oo, true, z);
        o000Ooo(true);
        requestLayout();
    }

    public final void o000o0o0() {
        this.o0ooOOo.OooO0o();
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.o000ooO0();
        }
    }

    public void o000o0oO(int i, int i2, Object obj) {
        int i3;
        int iOooOO0 = this.OooOo.OooOO0();
        int i4 = i + i2;
        for (int i5 = 0; i5 < iOooOO0; i5++) {
            View viewOooO = this.OooOo.OooO(i5);
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(viewOooO);
            if (abstractC0333Oooo00oO0OO00O != null && !abstractC0333Oooo00oO0OO00O.Oooo0oO() && (i3 = abstractC0333Oooo00oO0OO00O.OooO0OO) >= i && i3 < i4) {
                abstractC0333Oooo00oO0OO00O.OooO0O0(2);
                abstractC0333Oooo00oO0OO00O.OooO00o(obj);
                ((C0320OooOOo0) viewOooO.getLayoutParams()).OooO0OO = true;
            }
        }
        this.OooOo0.OoooO0O(i, i2);
    }

    public void o000oOoO(int i) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.o000O0O0(i);
        }
        o0000ooO(i);
        AbstractC0322OooOo0 abstractC0322OooOo0 = this.o0OO00O;
        if (abstractC0322OooOo0 != null) {
            abstractC0322OooOo0.OooO00o(this, i);
        }
        List<AbstractC0322OooOo0> list = this.oo0o0Oo;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.oo0o0Oo.get(size).OooO00o(this, i);
            }
        }
    }

    @InterfaceC0711Ka
    public AbstractC0333Oooo00o o00O0O(int i) {
        AbstractC0333Oooo00o abstractC0333Oooo00o = null;
        if (this.OoooOOo) {
            return null;
        }
        int iOooOO0 = this.OooOo.OooOO0();
        for (int i2 = 0; i2 < iOooOO0; i2++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i2));
            if (abstractC0333Oooo00oO0OO00O != null && !abstractC0333Oooo00oO0OO00O.OooOoO() && o00oO0o(abstractC0333Oooo00oO0OO00O) == i) {
                if (!this.OooOo.OooOOO(abstractC0333Oooo00oO0OO00O.OooO00o)) {
                    return abstractC0333Oooo00oO0OO00O;
                }
                abstractC0333Oooo00o = abstractC0333Oooo00oO0OO00O;
            }
        }
        return abstractC0333Oooo00o;
    }

    public AbstractC0333Oooo00o o00Oo0(long j) {
        AbstractC0314OooO0oo abstractC0314OooO0oo = this.OooOooo;
        AbstractC0333Oooo00o abstractC0333Oooo00o = null;
        if (abstractC0314OooO0oo != null && abstractC0314OooO0oo.OooOO0o()) {
            int iOooOO0 = this.OooOo.OooOO0();
            for (int i = 0; i < iOooOO0; i++) {
                AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i));
                if (abstractC0333Oooo00oO0OO00O != null && !abstractC0333Oooo00oO0OO00O.OooOoO() && abstractC0333Oooo00oO0OO00O.OooOOO() == j) {
                    if (!this.OooOo.OooOOO(abstractC0333Oooo00oO0OO00O.OooO00o)) {
                        return abstractC0333Oooo00oO0OO00O;
                    }
                    abstractC0333Oooo00o = abstractC0333Oooo00oO0OO00O;
                }
            }
        }
        return abstractC0333Oooo00o;
    }

    @InterfaceC0711Ka
    public AbstractC0333Oooo00o o00Ooo(int i) {
        return o00ooo(i, false);
    }

    @InterfaceC0711Ka
    @Deprecated
    public AbstractC0333Oooo00o o00o0O(int i) {
        return o00ooo(i, false);
    }

    public long o00oO0O(AbstractC0333Oooo00o abstractC0333Oooo00o) {
        return this.OooOooo.OooOO0o() ? abstractC0333Oooo00o.OooOOO() : abstractC0333Oooo00o.OooO0OO;
    }

    public int o00oO0o(AbstractC0333Oooo00o abstractC0333Oooo00o) {
        if (abstractC0333Oooo00o.OooOo00(524) || !abstractC0333Oooo00o.OooOo0o()) {
            return -1;
        }
        return this.OooOo0o.OooO0o(abstractC0333Oooo00o.OooO0OO);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    @InterfaceC0711Ka
    public AbstractC0333Oooo00o o00ooo(int i, boolean z) {
        int iOooOO0 = this.OooOo.OooOO0();
        AbstractC0333Oooo00o abstractC0333Oooo00o = null;
        for (int i2 = 0; i2 < iOooOO0; i2++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(this.OooOo.OooO(i2));
            if (abstractC0333Oooo00oO0OO00O != null && !abstractC0333Oooo00oO0OO00O.OooOoO()) {
                if (z) {
                    if (abstractC0333Oooo00oO0OO00O.OooO0OO != i) {
                        continue;
                    } else {
                        if (this.OooOo.OooOOO(abstractC0333Oooo00oO0OO00O.OooO00o)) {
                            return abstractC0333Oooo00oO0OO00O;
                        }
                        abstractC0333Oooo00o = abstractC0333Oooo00oO0OO00O;
                    }
                } else if (abstractC0333Oooo00oO0OO00O.OooOOOo() != i) {
                    continue;
                } else {
                    if (this.OooOo.OooOOO(abstractC0333Oooo00oO0OO00O.OooO00o)) {
                        return abstractC0333Oooo00oO0OO00O;
                    }
                    abstractC0333Oooo00o = abstractC0333Oooo00oO0OO00O;
                }
            }
        }
        return abstractC0333Oooo00o;
    }

    @Deprecated
    public int o0OOO0o(@InterfaceC1485da View view) {
        return o0ooOO0(view);
    }

    public AbstractC0333Oooo00o o0Oo0oo(@InterfaceC1485da View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return o0OO00O(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public void o0OoO0o(@InterfaceC1485da InterfaceC0326OooOoO0 interfaceC0326OooOoO0) {
        this.Oooo00o.remove(interfaceC0326OooOoO0);
    }

    public int o0ooOO0(@InterfaceC1485da View view) {
        AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(view);
        if (abstractC0333Oooo00oO0OO00O != null) {
            return abstractC0333Oooo00oO0OO00O.OooOO0();
        }
        return -1;
    }

    public long o0ooOOo(@InterfaceC1485da View view) {
        AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O;
        AbstractC0314OooO0oo abstractC0314OooO0oo = this.OooOooo;
        if (abstractC0314OooO0oo == null || !abstractC0314OooO0oo.OooOO0o() || (abstractC0333Oooo00oO0OO00O = o0OO00O(view)) == null) {
            return -1L;
        }
        return abstractC0333Oooo00oO0OO00O.OooOOO();
    }

    public int o0ooOoO(@InterfaceC1485da View view) {
        AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(view);
        if (abstractC0333Oooo00oO0OO00O != null) {
            return abstractC0333Oooo00oO0OO00O.OooOOOo();
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.OoooOoO = 0;
        this.Oooo0o0 = true;
        this.Oooo0oo = this.Oooo0oo && !isLayoutRequested();
        this.OooOo0.OooOoOO();
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.Oooo0OO(this);
        }
        this.o000000O = false;
        if (o0000OoO) {
            ThreadLocal<RunnableC0291OooOO0o> threadLocal = RunnableC0291OooOO0o.OooOo0o;
            RunnableC0291OooOO0o runnableC0291OooOO0o = threadLocal.get();
            this.o0ooOoO = runnableC0291OooOO0o;
            if (runnableC0291OooOO0o == null) {
                this.o0ooOoO = new RunnableC0291OooOO0o();
                Display displayOoooO0O = C1864jG.OoooO0O(this);
                if (isInEditMode() || displayOoooO0O == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayOoooO0O.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                RunnableC0291OooOO0o runnableC0291OooOO0o2 = this.o0ooOoO;
                runnableC0291OooOO0o2.OooOo0 = (long) (1.0E9f / refreshRate);
                threadLocal.set(runnableC0291OooOO0o2);
            }
            this.o0ooOoO.OooO00o(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC0291OooOO0o runnableC0291OooOO0o;
        super.onDetachedFromWindow();
        OooOOO0 oooOOO0 = this.Oooooo0;
        if (oooOOO0 != null) {
            oooOOO0.OooOO0o();
        }
        o000o0Oo();
        this.Oooo0o0 = false;
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            abstractC0317OooOOOo.Oooo0o0(this, this.OooOo0);
        }
        this.o0000Ooo.clear();
        removeCallbacks(this.o00000oO);
        this.OooOoO0.OooOO0();
        this.OooOo0.OooOoo0();
        C5423wg.OooO0OO(this);
        if (!o0000OoO || (runnableC0291OooOO0o = this.o0ooOoO) == null) {
            return;
        }
        runnableC0291OooOO0o.OooOO0(this);
        this.o0ooOoO = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.Oooo0.size();
        for (int i = 0; i < size; i++) {
            this.Oooo0.get(i).OooO(canvas, this, this.o0Oo0oo);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.Oooo000 != null && !this.OoooO0 && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.Oooo000.OooOo00() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.Oooo000.OooOOoo() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.Oooo000.OooOo00()) {
                    f = -axisValue2;
                } else if (this.Oooo000.OooOOoo()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                }
            } else {
                f = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                o0000OOo((int) (axisValue * this.o00oO0o), (int) (f * this.o00oO0O), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.OoooO0) {
            return false;
        }
        this.Oooo0OO = null;
        if (OoooooO(motionEvent)) {
            OooOoo0();
            return true;
        }
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null) {
            return false;
        }
        boolean zOooOOoo = abstractC0317OooOOOo.OooOOoo();
        boolean zOooOo00 = this.Oooo000.OooOo00();
        if (this.Ooooooo == null) {
            this.Ooooooo = VelocityTracker.obtain();
        }
        this.Ooooooo.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.OoooO0O) {
                this.OoooO0O = false;
            }
            this.OoooooO = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.o00O0O = x;
            this.o0OoOo0 = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.o00Oo0 = y;
            this.ooOO = y;
            if (o000o0O(motionEvent) || this.Oooooo == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                OooO0oO(1);
            }
            int[] iArr = this.o00000Oo;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = zOooOOoo;
            if (zOooOo00) {
                i = (zOooOOoo ? 1 : 0) | 2;
            }
            OooO0o(i, 0);
        } else if (actionMasked == 1) {
            this.Ooooooo.clear();
            OooO0oO(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.OoooooO);
            if (iFindPointerIndex < 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("Error processing scroll; pointer index for id ");
                sb.append(this.OoooooO);
                sb.append(" not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.Oooooo != 1) {
                int i2 = x2 - this.o0OoOo0;
                int i3 = y2 - this.ooOO;
                if (!zOooOOoo || Math.abs(i2) <= this.o00Ooo) {
                    z = false;
                } else {
                    this.o00O0O = x2;
                    z = true;
                }
                if (zOooOo00 && Math.abs(i3) > this.o00Ooo) {
                    this.o00Oo0 = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            OooOoo0();
        } else if (actionMasked == 5) {
            this.OoooooO = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.o00O0O = x3;
            this.o0OoOo0 = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.o00Oo0 = y3;
            this.ooOO = y3;
        } else if (actionMasked == 6) {
            o0000oo0(motionEvent);
        }
        return this.Oooooo == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C5590zA.OooO0O0(o000Oo0);
        OoooO0();
        C5590zA.OooO0Oo();
        this.Oooo0oo = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null) {
            Oooo0o(i, i2);
            return;
        }
        boolean z = false;
        if (abstractC0317OooOOOo.o00000OO()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.Oooo000.o000O00(this.OooOo0, this.o0Oo0oo, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.o00000oo = z;
            if (z || this.OooOooo == null) {
                return;
            }
            if (this.o0Oo0oo.OooO0o0 == 1) {
                OoooO0O();
            }
            this.Oooo000.o000o0OO(i, i2);
            this.o0Oo0oo.OooOO0 = true;
            OoooO();
            this.Oooo000.o000o0o(i, i2);
            if (this.Oooo000.o000oo00()) {
                this.Oooo000.o000o0OO(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.o0Oo0oo.OooOO0 = true;
                OoooO();
                this.Oooo000.o000o0o(i, i2);
            }
            this.o0000 = getMeasuredWidth();
            this.o0000O00 = getMeasuredHeight();
            return;
        }
        if (this.Oooo0o) {
            this.Oooo000.o000O00(this.OooOo0, this.o0Oo0oo, i, i2);
            return;
        }
        if (this.OoooOO0) {
            o000o0O0();
            o0000oO0();
            o000O0o();
            o0000oOO();
            C0330OooOooO c0330OooOooO = this.o0Oo0oo;
            if (c0330OooOooO.OooOO0o) {
                c0330OooOooO.OooO0oo = true;
            } else {
                this.OooOo0o.OooOO0O();
                this.o0Oo0oo.OooO0oo = false;
            }
            this.OoooOO0 = false;
            o000o0OO(false);
        } else if (this.o0Oo0oo.OooOO0o) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC0314OooO0oo abstractC0314OooO0oo = this.OooOooo;
        if (abstractC0314OooO0oo != null) {
            this.o0Oo0oo.OooO0o = abstractC0314OooO0oo.OooO0oO();
        } else {
            this.o0Oo0oo.OooO0o = 0;
        }
        o000o0O0();
        this.Oooo000.o000O00(this.OooOo0, this.o0Oo0oo, i, i2);
        o000o0OO(false);
        this.o0Oo0oo.OooO0oo = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (o0000O0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0327OooOoOO)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0327OooOoOO c0327OooOoOO = (C0327OooOoOO) parcelable;
        this.OooOo0O = c0327OooOoOO;
        super.onRestoreInstanceState(c0327OooOoOO.OooO00o());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0327OooOoOO c0327OooOoOO = new C0327OooOoOO(super.onSaveInstanceState());
        C0327OooOoOO c0327OooOoOO2 = this.OooOo0O;
        if (c0327OooOoOO2 != null) {
            c0327OooOoOO.OooO0O0(c0327OooOoOO2);
        } else {
            AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
            c0327OooOoOO.OooOo0 = abstractC0317OooOOOo != null ? abstractC0317OooOOOo.o000OO0O() : null;
        }
        return c0327OooOoOO;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        o0000();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d4 A[PHI: r0
      0x00d4: PHI (r0v37 int) = (r0v26 int), (r0v41 int) binds: [B:41:0x00bf, B:46:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.OoooO0 || this.OoooO0O) {
            return false;
        }
        if (OoooOo0(motionEvent)) {
            OooOoo0();
            return true;
        }
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null) {
            return false;
        }
        boolean zOooOOoo = abstractC0317OooOOOo.OooOOoo();
        boolean zOooOo00 = this.Oooo000.OooOo00();
        if (this.Ooooooo == null) {
            this.Ooooooo = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.o00000Oo;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.o00000Oo;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.Ooooooo.addMovement(motionEventObtain);
                this.Ooooooo.computeCurrentVelocity(1000, this.oo000o);
                float f = zOooOOoo ? -this.Ooooooo.getXVelocity(this.OoooooO) : 0.0f;
                float f2 = zOooOo00 ? -this.Ooooooo.getYVelocity(this.OoooooO) : 0.0f;
                if ((f == 0.0f && f2 == 0.0f) || !oo000o((int) f, (int) f2)) {
                    setScrollState(0);
                }
                o000OOoO();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.OoooooO);
                if (iFindPointerIndex < 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Error processing scroll; pointer index for id ");
                    sb.append(this.OoooooO);
                    sb.append(" not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.o00O0O - x;
                int iMax2 = this.o00Oo0 - y;
                if (this.Oooooo != 1) {
                    if (zOooOOoo) {
                        int i = this.o00Ooo;
                        iMax = iMax > 0 ? Math.max(0, iMax - i) : Math.min(0, iMax + i);
                        if (iMax != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (zOooOo00) {
                        int i2 = this.o00Ooo;
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i2) : Math.min(0, iMax2 + i2);
                        if (iMax2 != 0) {
                            z = true;
                        }
                    }
                    if (z) {
                        setScrollState(1);
                    }
                }
                if (this.Oooooo == 1) {
                    int[] iArr3 = this.o00000o0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iO000O0 = iMax - o000O0(iMax, motionEvent.getY());
                    int iO000O0Oo = iMax2 - o000O0Oo(iMax2, motionEvent.getX());
                    if (OooO0O0(zOooOOoo ? iO000O0 : 0, zOooOo00 ? iO000O0Oo : 0, this.o00000o0, this.o00000OO, 0)) {
                        int[] iArr4 = this.o00000o0;
                        iO000O0 -= iArr4[0];
                        iO000O0Oo -= iArr4[1];
                        int[] iArr5 = this.o00000Oo;
                        int i3 = iArr5[0];
                        int[] iArr6 = this.o00000OO;
                        iArr5[0] = i3 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int i4 = iO000O0Oo;
                    int[] iArr7 = this.o00000OO;
                    this.o00O0O = x - iArr7[0];
                    this.o00Oo0 = y - iArr7[1];
                    if (o000Oo0o(zOooOOoo ? iO000O0 : 0, zOooOo00 ? i4 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    RunnableC0291OooOO0o runnableC0291OooOO0o = this.o0ooOoO;
                    if (runnableC0291OooOO0o != null && (iO000O0 != 0 || i4 != 0)) {
                        runnableC0291OooOO0o.OooO0o(this, iO000O0, i4);
                    }
                }
            } else if (actionMasked == 3) {
                OooOoo0();
            } else if (actionMasked == 5) {
                this.OoooooO = motionEvent.getPointerId(actionIndex);
                int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.o00O0O = x2;
                this.o0OoOo0 = x2;
                int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.o00Oo0 = y2;
                this.ooOO = y2;
            } else if (actionMasked == 6) {
                o0000oo0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.OoooooO = motionEvent.getPointerId(0);
        int x3 = (int) (motionEvent.getX() + 0.5f);
        this.o00O0O = x3;
        this.o0OoOo0 = x3;
        int y3 = (int) (motionEvent.getY() + 0.5f);
        this.o00Oo0 = y3;
        this.ooOO = y3;
        int i5 = zOooOOoo;
        if (zOooOo00) {
            i5 = (zOooOOoo ? 1 : 0) | 2;
        }
        OooO0o(i5, 0);
        this.Ooooooo.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean oo000o(int i, int i2) {
        int iMax;
        int i3;
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null || this.OoooO0) {
            return false;
        }
        int iOooOOoo = abstractC0317OooOOOo.OooOOoo();
        boolean zOooOo00 = this.Oooo000.OooOo00();
        if (iOooOOoo == 0 || Math.abs(i) < this.o00ooo) {
            i = 0;
        }
        if (!zOooOo00 || Math.abs(i2) < this.o00ooo) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        if (i == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.Ooooo0o;
            if (edgeEffect == null || C3710oOOoOOO.OooO0Oo(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.OooooOO;
                if (edgeEffect2 == null || C3710oOOoOOO.OooO0Oo(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (o000OooO(this.OooooOO, i, getWidth())) {
                    this.OooooOO.onAbsorb(i);
                    i = 0;
                }
            } else {
                int i4 = -i;
                if (o000OooO(this.Ooooo0o, i4, getWidth())) {
                    this.Ooooo0o.onAbsorb(i4);
                    i = 0;
                }
            }
            iMax = i;
            i = 0;
        }
        if (i2 == 0) {
            i3 = i2;
            i2 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.OooooO0;
            if (edgeEffect3 == null || C3710oOOoOOO.OooO0Oo(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.OooooOo;
                if (edgeEffect4 == null || C3710oOOoOOO.OooO0Oo(edgeEffect4) == 0.0f) {
                    i3 = i2;
                    i2 = 0;
                } else if (o000OooO(this.OooooOo, i2, getHeight())) {
                    this.OooooOo.onAbsorb(i2);
                    i2 = 0;
                }
            } else {
                int i5 = -i2;
                if (o000OooO(this.OooooO0, i5, getHeight())) {
                    this.OooooO0.onAbsorb(i5);
                    i2 = 0;
                }
            }
            i3 = 0;
        }
        if (iMax != 0 || i2 != 0) {
            int i6 = this.oo000o;
            iMax = Math.max(-i6, Math.min(iMax, i6));
            int i7 = this.oo000o;
            i2 = Math.max(-i7, Math.min(i2, i7));
            this.o0ooOOo.OooO0O0(iMax, i2);
        }
        if (i == 0 && i3 == 0) {
            return (iMax == 0 && i2 == 0) ? false : true;
        }
        float f = i;
        float f2 = i3;
        if (!dispatchNestedPreFling(f, f2)) {
            boolean z = iOooOOoo != 0 || zOooOo00;
            dispatchNestedFling(f, f2, z);
            AbstractC0321OooOOoo abstractC0321OooOOoo = this.o00o0O;
            if (abstractC0321OooOOoo != null && abstractC0321OooOOoo.OooO00o(i, i3)) {
                return true;
            }
            if (z) {
                if (zOooOo00) {
                    iOooOOoo = (iOooOOoo == true ? 1 : 0) | 2;
                }
                OooO0o(iOooOOoo, 1);
                int i8 = this.oo000o;
                int iMax2 = Math.max(-i8, Math.min(i, i8));
                int i9 = this.oo000o;
                this.o0ooOOo.OooO0O0(iMax2, Math.max(-i9, Math.min(i3, i9)));
                return true;
            }
        }
        return false;
    }

    public void oo0o0Oo(@InterfaceC1485da View view, @InterfaceC1485da Rect rect) {
        o0O0O00(view, rect);
    }

    @InterfaceC0711Ka
    public final View ooOO() {
        AbstractC0333Oooo00o abstractC0333Oooo00oO00O0O;
        C0330OooOooO c0330OooOooO = this.o0Oo0oo;
        int i = c0330OooOooO.OooOOO0;
        if (i == -1) {
            i = 0;
        }
        int iOooO0Oo = c0330OooOooO.OooO0Oo();
        for (int i2 = i; i2 < iOooO0Oo; i2++) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO00O0O2 = o00O0O(i2);
            if (abstractC0333Oooo00oO00O0O2 == null) {
                break;
            }
            if (abstractC0333Oooo00oO00O0O2.OooO00o.hasFocusable()) {
                return abstractC0333Oooo00oO00O0O2.OooO00o;
            }
        }
        int iMin = Math.min(iOooO0Oo, i);
        do {
            iMin--;
            if (iMin < 0 || (abstractC0333Oooo00oO00O0O = o00O0O(iMin)) == null) {
                return null;
            }
        } while (!abstractC0333Oooo00oO00O0O.OooO00o.hasFocusable());
        return abstractC0333Oooo00oO00O0O.OooO00o;
    }

    public void oooo00o(int i) {
        AbstractC0317OooOOOo abstractC0317OooOOOo;
        if (this.OoooO0 || (abstractC0317OooOOOo = this.Oooo000) == null) {
            return;
        }
        abstractC0317OooOOOo.o000oo0O(this, this.o0Oo0oo, i);
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = o0OO00O(view);
        if (abstractC0333Oooo00oO0OO00O != null) {
            if (abstractC0333Oooo00oO0OO00O.OooOoo0()) {
                abstractC0333Oooo00oO0OO00O.OooO0o();
            } else if (!abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + abstractC0333Oooo00oO0OO00O + OooooO0());
            }
        } else if (o0000O0) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + OooooO0());
        }
        view.clearAnimation();
        Oooo(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.Oooo000.o000O0(this, this.o0Oo0oo, view, view2) && view2 != null) {
            o000OOO(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.Oooo000.o000OoOo(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.Oooo0O0.size();
        for (int i = 0; i < size; i++) {
            this.Oooo0O0.get(i).OooO0o0(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.Oooo != 0 || this.OoooO0) {
            this.OoooO00 = true;
        } else {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo == null || this.OoooO0) {
            return;
        }
        boolean zOooOOoo = abstractC0317OooOOOo.OooOOoo();
        boolean zOooOo00 = this.Oooo000.OooOo00();
        if (zOooOOoo || zOooOo00) {
            if (!zOooOOoo) {
                i = 0;
            }
            if (!zOooOo00) {
                i2 = 0;
            }
            o000Oo0o(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (o000Oooo(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(@InterfaceC0711Ka C0301OooOo0O c0301OooOo0O) {
        this.o000000o = c0301OooOo0O;
        C1864jG.o000OOO(this, c0301OooOo0O);
    }

    public void setAdapter(@InterfaceC0711Ka AbstractC0314OooO0oo abstractC0314OooO0oo) {
        setLayoutFrozen(false);
        o000OoOo(abstractC0314OooO0oo, false, true);
        o000Ooo(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@InterfaceC0711Ka OooOO0O oooOO0O) {
        if (oooOO0O == this.o00000) {
            return;
        }
        this.o00000 = oooOO0O;
        setChildrenDrawingOrderEnabled(oooOO0O != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.OooOoO) {
            o0000();
        }
        this.OooOoO = z;
        super.setClipToPadding(z);
        if (this.Oooo0oo) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@InterfaceC1485da C0315OooOO0o c0315OooOO0o) {
        C1827ih.OooOO0o(c0315OooOO0o);
        this.Ooooo00 = c0315OooOO0o;
        o0000();
    }

    public void setHasFixedSize(boolean z) {
        this.Oooo0o = z;
    }

    public void setItemAnimator(@InterfaceC0711Ka OooOOO0 oooOOO0) {
        OooOOO0 oooOOO1 = this.Oooooo0;
        if (oooOOO1 != null) {
            oooOOO1.OooOO0o();
            this.Oooooo0.OooOoOO(null);
        }
        this.Oooooo0 = oooOOO0;
        if (oooOOO0 != null) {
            oooOOO0.OooOoOO(this.o000000);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.OooOo0.Oooo0o(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(@InterfaceC0711Ka AbstractC0317OooOOOo abstractC0317OooOOOo) {
        if (abstractC0317OooOOOo == this.Oooo000) {
            return;
        }
        o000o0Oo();
        if (this.Oooo000 != null) {
            OooOOO0 oooOOO0 = this.Oooooo0;
            if (oooOOO0 != null) {
                oooOOO0.OooOO0o();
            }
            this.Oooo000.o000OOO(this.OooOo0);
            this.Oooo000.o000OOo0(this.OooOo0);
            this.OooOo0.OooO0Oo();
            if (this.Oooo0o0) {
                this.Oooo000.Oooo0o0(this, this.OooOo0);
            }
            this.Oooo000.o000o0oo(null);
            this.Oooo000 = null;
        } else {
            this.OooOo0.OooO0Oo();
        }
        this.OooOo.OooOOOO();
        this.Oooo000 = abstractC0317OooOOOo;
        if (abstractC0317OooOOOo != null) {
            if (abstractC0317OooOOOo.OooO0O0 != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC0317OooOOOo + " is already attached to a RecyclerView:" + abstractC0317OooOOOo.OooO0O0.OooooO0());
            }
            abstractC0317OooOOOo.o000o0oo(this);
            if (this.Oooo0o0) {
                this.Oooo000.Oooo0OO(this);
            }
        }
        this.OooOo0.OoooO00();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().OooOOOo(z);
    }

    public void setOnFlingListener(@InterfaceC0711Ka AbstractC0321OooOOoo abstractC0321OooOOoo) {
        this.o00o0O = abstractC0321OooOOoo;
    }

    @Deprecated
    public void setOnScrollListener(@InterfaceC0711Ka AbstractC0322OooOo0 abstractC0322OooOo0) {
        this.o0OO00O = abstractC0322OooOo0;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.o0ooOO0 = z;
    }

    public void setRecycledViewPool(@InterfaceC0711Ka C0324OooOo0o c0324OooOo0o) {
        this.OooOo0.Oooo0OO(c0324OooOo0o);
    }

    @Deprecated
    public void setRecyclerListener(@InterfaceC0711Ka InterfaceC0326OooOoO0 interfaceC0326OooOoO0) {
        this.Oooo00O = interfaceC0326OooOoO0;
    }

    public void setScrollState(int i) {
        if (i == this.Oooooo) {
            return;
        }
        if (o0000O0O) {
            StringBuilder sb = new StringBuilder();
            sb.append("setting scroll state to ");
            sb.append(i);
            sb.append(" from ");
            sb.append(this.Oooooo);
            new Exception();
        }
        this.Oooooo = i;
        if (i != 2) {
            o000o0o0();
        }
        o000oOoO(i);
    }

    public void setScrollingTouchSlop(int i) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i == 0) {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else if (i != 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("setScrollingTouchSlop(): bad argument constant ");
            sb.append(i);
            sb.append("; using default value");
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else {
            scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
        this.o00Ooo = scaledTouchSlop;
    }

    public void setViewCacheExtension(@InterfaceC0711Ka Oooo000 oooo000) {
        this.OooOo0.Oooo0o0(oooo000);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().OooOOo(i);
    }

    @Override // android.view.View, com.ninja.engine.InterfaceC5335v9
    public void stopNestedScroll() {
        getScrollingChildHelper().OooOo00();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.OoooO0) {
            OooOoO("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.OoooO0 = true;
                this.OoooO0O = true;
                o000o0Oo();
                return;
            }
            this.OoooO0 = false;
            if (this.OoooO00 && this.Oooo000 != null && this.OooOooo != null) {
                requestLayout();
            }
            this.OoooO00 = false;
        }
    }

    public RecyclerView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C0596Gj.OooO00o.OooO0oO);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0317OooOOOo abstractC0317OooOOOo = this.Oooo000;
        if (abstractC0317OooOOOo != null) {
            return abstractC0317OooOOOo.OoooO0(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + OooooO0());
    }

    public RecyclerView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo00 = new C0325OooOoO();
        this.OooOo0 = new OooOo();
        this.OooOoO0 = new C0309OooOooO();
        this.OooOoOO = new OooO00o();
        this.OooOoo0 = new Rect();
        this.OooOoo = new Rect();
        this.OooOooO = new RectF();
        this.Oooo00o = new ArrayList();
        this.Oooo0 = new ArrayList<>();
        this.Oooo0O0 = new ArrayList<>();
        this.Oooo = 0;
        this.OoooOOo = false;
        this.OoooOo0 = false;
        this.OoooOoO = 0;
        this.OoooOoo = 0;
        this.Ooooo00 = o000OOO;
        this.Oooooo0 = new C0286OooO0oo();
        this.Oooooo = 0;
        this.OoooooO = -1;
        this.o00oO0o = Float.MIN_VALUE;
        this.o00oO0O = Float.MIN_VALUE;
        this.o0ooOO0 = true;
        this.o0ooOOo = new RunnableC0332Oooo00O();
        this.o0OOO0o = o0000OoO ? new RunnableC0291OooOO0o.OooO0O0() : null;
        this.o0Oo0oo = new C0330OooOooO();
        this.o0O0O00 = false;
        this.o000OOo = false;
        this.o000000 = new OooOOO();
        this.o000000O = false;
        this.o00000O0 = new int[2];
        this.o00000OO = new int[2];
        this.o00000Oo = new int[2];
        this.o00000o0 = new int[2];
        this.o0000Ooo = new ArrayList();
        this.o00000oO = new OooO0O0();
        this.o0000 = 0;
        this.o0000O00 = 0;
        this.o0000oo = new C0311OooO0Oo();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o00Ooo = viewConfiguration.getScaledTouchSlop();
        this.o00oO0o = C2179nG.OooO0o(viewConfiguration, context);
        this.o00oO0O = C2179nG.OooOO0O(viewConfiguration, context);
        this.o00ooo = viewConfiguration.getScaledMinimumFlingVelocity();
        this.oo000o = viewConfiguration.getScaledMaximumFlingVelocity();
        this.OooOOoo = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.Oooooo0.OooOoOO(this.o000000);
        o00000o0();
        o00000oO();
        o0000Ooo();
        if (C1864jG.OoooOOo(this) == 0) {
            C1864jG.o000o0O(this, 1);
        }
        this.o000oOoO = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C0301OooOo0O(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0596Gj.C0597OooO0Oo.OooO00o, i, 0);
        C1864jG.o0OoO0o(this, context, C0596Gj.C0597OooO0Oo.OooO00o, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(C0596Gj.C0597OooO0Oo.OooOO0);
        if (typedArrayObtainStyledAttributes.getInt(C0596Gj.C0597OooO0Oo.OooO0Oo, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.OooOoO = typedArrayObtainStyledAttributes.getBoolean(C0596Gj.C0597OooO0Oo.OooO0OO, true);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(C0596Gj.C0597OooO0Oo.OooO0o0, false);
        this.Oooo0oO = z;
        if (z) {
            o00000oo((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(C0596Gj.C0597OooO0Oo.OooO0oo), typedArrayObtainStyledAttributes.getDrawable(C0596Gj.C0597OooO0Oo.OooO), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(C0596Gj.C0597OooO0Oo.OooO0o), typedArrayObtainStyledAttributes.getDrawable(C0596Gj.C0597OooO0Oo.OooO0oO));
        }
        typedArrayObtainStyledAttributes.recycle();
        Oooo0o0(context, string, attributeSet, i, 0);
        int[] iArr = o0000O;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        C1864jG.o0OoO0o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        boolean z2 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
        C5423wg.OooO0oo(this, true);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOOo, reason: case insensitive filesystem */
    public static abstract class AbstractC0317OooOOOo {
        public boolean OooO;
        public C0284OooO0o0 OooO00o;
        public RecyclerView OooO0O0;
        public final C0306OooOoo.OooO0O0 OooO0OO;
        public final C0306OooOoo.OooO0O0 OooO0Oo;
        public C0306OooOoo OooO0o;
        public C0306OooOoo OooO0o0;

        @InterfaceC0711Ka
        public AbstractC0328OooOoo OooO0oO;
        public boolean OooO0oo;
        public boolean OooOO0;
        public boolean OooOO0O;
        public boolean OooOO0o;
        public boolean OooOOO;
        public int OooOOO0;
        public int OooOOOO;
        public int OooOOOo;
        public int OooOOo;
        public int OooOOo0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOOo$OooO00o */
        public class OooO00o implements C0306OooOoo.OooO0O0 {
            public OooO00o() {
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public View OooO00o(int i) {
                return AbstractC0317OooOOOo.this.OoooOO0(i);
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public int OooO0O0(View view) {
                return AbstractC0317OooOOOo.this.OooooO0(view) - ((ViewGroup.MarginLayoutParams) ((C0320OooOOo0) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public int OooO0OO() {
                return AbstractC0317OooOOOo.this.o00oO0o();
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public int OooO0Oo() {
                return AbstractC0317OooOOOo.this.o000000() - AbstractC0317OooOOOo.this.o00oO0O();
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public int OooO0o0(View view) {
                return AbstractC0317OooOOOo.this.Oooooo0(view) + ((ViewGroup.MarginLayoutParams) ((C0320OooOOo0) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOOo$OooO0O0 */
        public class OooO0O0 implements C0306OooOoo.OooO0O0 {
            public OooO0O0() {
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public View OooO00o(int i) {
                return AbstractC0317OooOOOo.this.OoooOO0(i);
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public int OooO0O0(View view) {
                return AbstractC0317OooOOOo.this.Oooooo(view) - ((ViewGroup.MarginLayoutParams) ((C0320OooOOo0) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public int OooO0OO() {
                return AbstractC0317OooOOOo.this.o0ooOOo();
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public int OooO0Oo() {
                return AbstractC0317OooOOOo.this.Ooooooo() - AbstractC0317OooOOOo.this.o00ooo();
            }

            @Override // androidx.recyclerview.widget.C0306OooOoo.OooO0O0
            public int OooO0o0(View view) {
                return AbstractC0317OooOOOo.this.Ooooo00(view) + ((ViewGroup.MarginLayoutParams) ((C0320OooOOo0) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOOo$OooO0OO */
        public interface OooO0OO {
            void OooO00o(int i, int i2);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$OooOOOo$OooO0Oo, reason: case insensitive filesystem */
        public static class C0318OooO0Oo {
            public int OooO00o;
            public int OooO0O0;
            public boolean OooO0OO;
            public boolean OooO0Oo;
        }

        public AbstractC0317OooOOOo() {
            OooO00o oooO00o = new OooO00o();
            this.OooO0OO = oooO00o;
            OooO0O0 oooO0O0 = new OooO0O0();
            this.OooO0Oo = oooO0O0;
            this.OooO0o0 = new C0306OooOoo(oooO00o);
            this.OooO0o = new C0306OooOoo(oooO0O0);
            this.OooO0oo = false;
            this.OooO = false;
            this.OooOO0 = false;
            this.OooOO0O = true;
            this.OooOO0o = true;
        }

        public static int OooOo0O(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int OoooOOO(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 >= 0) {
                    i2 = 1073741824;
                } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else {
                if (i4 != -1) {
                    if (i4 == -2) {
                        i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? Integer.MIN_VALUE : 0;
                    } else {
                        i2 = 0;
                        i4 = 0;
                    }
                }
                i4 = iMax;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        /* JADX WARN: Code duplicated, block: B:5:0x000c  */
        /* JADX WARN: Code duplicated, block: B:6:0x000f  */
        @Deprecated
        public static int OoooOOo(int i, int i2, int i3, boolean z) {
            int i4 = i - i2;
            int i5 = 0;
            int iMax = Math.max(0, i4);
            if (z) {
                if (i3 >= 0) {
                    i5 = 1073741824;
                } else {
                    i3 = 0;
                }
            } else if (i3 >= 0) {
                i5 = 1073741824;
            } else {
                if (i3 == -1) {
                    i5 = 1073741824;
                } else if (i3 == -2) {
                    i5 = Integer.MIN_VALUE;
                } else {
                    i3 = 0;
                }
                i3 = iMax;
            }
            return View.MeasureSpec.makeMeasureSpec(i3, i5);
        }

        public static boolean o0000(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public static C0318OooO0Oo o0OOO0o(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
            C0318OooO0Oo c0318OooO0Oo = new C0318OooO0Oo();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0596Gj.C0597OooO0Oo.OooO00o, i, i2);
            c0318OooO0Oo.OooO00o = typedArrayObtainStyledAttributes.getInt(C0596Gj.C0597OooO0Oo.OooO0O0, 1);
            c0318OooO0Oo.OooO0O0 = typedArrayObtainStyledAttributes.getInt(C0596Gj.C0597OooO0Oo.OooOO0o, 1);
            c0318OooO0Oo.OooO0OO = typedArrayObtainStyledAttributes.getBoolean(C0596Gj.C0597OooO0Oo.OooOO0O, false);
            c0318OooO0Oo.OooO0Oo = typedArrayObtainStyledAttributes.getBoolean(C0596Gj.C0597OooO0Oo.OooOOO0, false);
            typedArrayObtainStyledAttributes.recycle();
            return c0318OooO0Oo;
        }

        @SuppressLint({"UnknownNullness"})
        public void OooO(View view, int i) {
            OooOO0o(view, i, true);
        }

        public int OooO0o() {
            RecyclerView recyclerView = this.OooO0O0;
            AbstractC0314OooO0oo adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.OooO0oO();
            }
            return 0;
        }

        @SuppressLint({"UnknownNullness"})
        public void OooO0oo(View view) {
            OooO(view, -1);
        }

        @SuppressLint({"UnknownNullness"})
        public void OooOO0(View view) {
            OooOO0O(view, -1);
        }

        @SuppressLint({"UnknownNullness"})
        public void OooOO0O(View view, int i) {
            OooOO0o(view, i, false);
        }

        public final void OooOO0o(View view, int i, boolean z) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (z || abstractC0333Oooo00oO0OO00O.OooOoO()) {
                this.OooO0O0.OooOoO0.OooO0O0(abstractC0333Oooo00oO0OO00O);
            } else {
                this.OooO0O0.OooOoO0.OooOOOo(abstractC0333Oooo00oO0OO00O);
            }
            C0320OooOOo0 c0320OooOOo0 = (C0320OooOOo0) view.getLayoutParams();
            if (abstractC0333Oooo00oO0OO00O.OoooO00() || abstractC0333Oooo00oO0OO00O.OooOoOO()) {
                if (abstractC0333Oooo00oO0OO00O.OooOoOO()) {
                    abstractC0333Oooo00oO0OO00O.Oooo();
                } else {
                    abstractC0333Oooo00oO0OO00O.OooO0o0();
                }
                this.OooO00o.OooO0OO(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.OooO0O0) {
                int iOooOOO0 = this.OooO00o.OooOOO0(view);
                if (i == -1) {
                    i = this.OooO00o.OooO0oO();
                }
                if (iOooOOO0 == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.OooO0O0.indexOfChild(view) + this.OooO0O0.OooooO0());
                }
                if (iOooOOO0 != i) {
                    this.OooO0O0.Oooo000.o0000O(iOooOOO0, i);
                }
            } else {
                this.OooO00o.OooO00o(view, i, false);
                c0320OooOOo0.OooO0OO = true;
                AbstractC0328OooOoo abstractC0328OooOoo = this.OooO0oO;
                if (abstractC0328OooOoo != null && abstractC0328OooOoo.OooO()) {
                    this.OooO0oO.OooOO0o(view);
                }
            }
            if (c0320OooOOo0.OooO0Oo) {
                if (RecyclerView.o0000O0O) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("consuming pending invalidate on child ");
                    sb.append(c0320OooOOo0.OooO00o);
                }
                abstractC0333Oooo00oO0OO00O.OooO00o.invalidate();
                c0320OooOOo0.OooO0Oo = false;
            }
        }

        @SuppressLint({"UnknownNullness"})
        public void OooOOO(String str) {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                recyclerView.OooOoO(str);
            }
        }

        public void OooOOO0(String str) {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                recyclerView.OooOoO0(str);
            }
        }

        public void OooOOOO(@InterfaceC1485da View view) {
            OooOOOo(view, -1);
        }

        public void OooOOOo(@InterfaceC1485da View view, int i) {
            OooOOo0(view, i, (C0320OooOOo0) view.getLayoutParams());
        }

        public void OooOOo(@InterfaceC1485da View view, @InterfaceC1485da Rect rect) {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.o000000O(view));
            }
        }

        public void OooOOo0(@InterfaceC1485da View view, int i, C0320OooOOo0 c0320OooOOo0) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (abstractC0333Oooo00oO0OO00O.OooOoO()) {
                this.OooO0O0.OooOoO0.OooO0O0(abstractC0333Oooo00oO0OO00O);
            } else {
                this.OooO0O0.OooOoO0.OooOOOo(abstractC0333Oooo00oO0OO00O);
            }
            this.OooO00o.OooO0OO(view, i, c0320OooOOo0, abstractC0333Oooo00oO0OO00O.OooOoO());
        }

        public boolean OooOOoo() {
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        public void OooOo(int i, OooO0OO oooO0OO) {
        }

        public boolean OooOo0(C0320OooOOo0 c0320OooOOo0) {
            return c0320OooOOo0 != null;
        }

        public boolean OooOo00() {
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        public void OooOo0o(int i, int i2, C0330OooOooO c0330OooOooO, OooO0OO oooO0OO) {
        }

        public int OooOoO(@InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public int OooOoO0(@InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public int OooOoOO(@InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public int OooOoo(@InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public int OooOoo0(@InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public int OooOooO(@InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public void OooOooo(@InterfaceC1485da OooOo oooOo) {
            for (int iO000oOoO = o000oOoO() - 1; iO000oOoO >= 0; iO000oOoO--) {
                o000o000(oooOo, iO000oOoO, OoooOO0(iO000oOoO));
            }
        }

        @SuppressLint({"UnknownNullness"})
        public abstract C0320OooOOo0 Oooo();

        public void Oooo0(int i) {
            Oooo0O0(i, OoooOO0(i));
        }

        public void Oooo000(@InterfaceC1485da View view, @InterfaceC1485da OooOo oooOo) {
            o000o000(oooOo, this.OooO00o.OooOOO0(view), view);
        }

        public void Oooo00O(int i, @InterfaceC1485da OooOo oooOo) {
            o000o000(oooOo, i, OoooOO0(i));
        }

        public void Oooo00o(@InterfaceC1485da View view) {
            int iOooOOO0 = this.OooO00o.OooOOO0(view);
            if (iOooOOO0 >= 0) {
                Oooo0O0(iOooOOO0, view);
            }
        }

        public final void Oooo0O0(int i, @InterfaceC1485da View view) {
            this.OooO00o.OooO0Oo(i);
        }

        public void Oooo0OO(RecyclerView recyclerView) {
            this.OooO = true;
            o0000Oo0(recyclerView);
        }

        @SuppressLint({"UnknownNullness"})
        public void Oooo0o(View view) {
            OooOOO0 oooOOO0 = this.OooO0O0.Oooooo0;
            if (oooOOO0 != null) {
                oooOOO0.OooOO0O(RecyclerView.o0OO00O(view));
            }
        }

        public void Oooo0o0(RecyclerView recyclerView, OooOo oooOo) {
            this.OooO = false;
            o0000OoO(recyclerView, oooOo);
        }

        @InterfaceC0711Ka
        public View Oooo0oO(@InterfaceC1485da View view) {
            View viewOooooo0;
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView == null || (viewOooooo0 = recyclerView.Oooooo0(view)) == null || this.OooO00o.OooOOO(viewOooooo0)) {
                return null;
            }
            return viewOooooo0;
        }

        @InterfaceC0711Ka
        public View Oooo0oo(int i) {
            int iO000oOoO = o000oOoO();
            for (int i2 = 0; i2 < iO000oOoO; i2++) {
                View viewOoooOO0 = OoooOO0(i2);
                AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(viewOoooOO0);
                if (abstractC0333Oooo00oO0OO00O != null && abstractC0333Oooo00oO0OO00O.OooOOOo() == i && !abstractC0333Oooo00oO0OO00O.Oooo0oO() && (this.OooO0O0.o0Oo0oo.OooOO0() || !abstractC0333Oooo00oO0OO00O.OooOoO())) {
                    return viewOoooOO0;
                }
            }
            return null;
        }

        public int OoooO(@InterfaceC1485da View view) {
            return ((C0320OooOOo0) view.getLayoutParams()).OooO0O0.bottom;
        }

        @SuppressLint({"UnknownNullness"})
        public C0320OooOOo0 OoooO0(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof C0320OooOOo0) {
                return new C0320OooOOo0((C0320OooOOo0) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0320OooOOo0((ViewGroup.MarginLayoutParams) layoutParams) : new C0320OooOOo0(layoutParams);
        }

        @SuppressLint({"UnknownNullness"})
        public C0320OooOOo0 OoooO00(Context context, AttributeSet attributeSet) {
            return new C0320OooOOo0(context, attributeSet);
        }

        public int OoooO0O() {
            return -1;
        }

        @InterfaceC0711Ka
        public View OoooOO0(int i) {
            C0284OooO0o0 c0284OooO0o0 = this.OooO00o;
            if (c0284OooO0o0 != null) {
                return c0284OooO0o0.OooO0o(i);
            }
            return null;
        }

        public final int[] OoooOo0(View view, Rect rect) {
            int iO00oO0o = o00oO0o();
            int iO0ooOOo = o0ooOOo();
            int iO000000 = o000000() - o00oO0O();
            int iOoooooo = Ooooooo() - o00ooo();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iO00oO0o;
            int iMin = Math.min(0, i);
            int i2 = top - iO0ooOOo;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iO000000;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iOoooooo);
            if (o00O0O() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        public boolean OoooOoO() {
            RecyclerView recyclerView = this.OooO0O0;
            return recyclerView != null && recyclerView.OooOoO;
        }

        public int OoooOoo(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return -1;
        }

        public int Ooooo00(@InterfaceC1485da View view) {
            return view.getBottom() + OoooO(view);
        }

        public void Ooooo0o(@InterfaceC1485da View view, @InterfaceC1485da Rect rect) {
            RecyclerView.o0O0O00(view, rect);
        }

        public int OooooO0(@InterfaceC1485da View view) {
            return view.getLeft() - o00Oo0(view);
        }

        public int OooooOO(@InterfaceC1485da View view) {
            Rect rect = ((C0320OooOOo0) view.getLayoutParams()).OooO0O0;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int OooooOo(@InterfaceC1485da View view) {
            Rect rect = ((C0320OooOOo0) view.getLayoutParams()).OooO0O0;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int Oooooo(@InterfaceC1485da View view) {
            return view.getTop() - o0O0O00(view);
        }

        public int Oooooo0(@InterfaceC1485da View view) {
            return view.getRight() + o0Oo0oo(view);
        }

        @InterfaceC0711Ka
        public View OoooooO() {
            View focusedChild;
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.OooO00o.OooOOO(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        @InterfaceC5553yi
        public int Ooooooo() {
            return this.OooOOo;
        }

        public void o000(@InterfaceC1485da RecyclerView recyclerView) {
        }

        public boolean o00000() {
            RecyclerView recyclerView = this.OooO0O0;
            return recyclerView != null && recyclerView.hasFocus();
        }

        @InterfaceC5553yi
        public int o000000() {
            return this.OooOOo0;
        }

        public int o000000O() {
            return this.OooOOOO;
        }

        public boolean o000000o() {
            int iO000oOoO = o000oOoO();
            for (int i = 0; i < iO000oOoO; i++) {
                ViewGroup.LayoutParams layoutParams = OoooOO0(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean o00000O() {
            return this.OooO;
        }

        public void o00000O0(@InterfaceC1485da View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.OooO0O0;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.OooO0O0.OooooO0());
            }
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            abstractC0333Oooo00oO0OO00O.OooO0O0(128);
            this.OooO0O0.OooOoO0.OooOOo0(abstractC0333Oooo00oO0OO00O);
        }

        public boolean o00000OO() {
            return this.OooOO0;
        }

        public boolean o00000Oo() {
            RecyclerView recyclerView = this.OooO0O0;
            return recyclerView != null && recyclerView.isFocused();
        }

        public final boolean o00000o0(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iO00oO0o = o00oO0o();
            int iO0ooOOo = o0ooOOo();
            int iO000000 = o000000() - o00oO0O();
            int iOoooooo = Ooooooo() - o00ooo();
            Rect rect = this.OooO0O0.OooOoo0;
            Ooooo0o(focusedChild, rect);
            return rect.left - i < iO000000 && rect.right - i > iO00oO0o && rect.top - i2 < iOoooooo && rect.bottom - i2 > iO0ooOOo;
        }

        public boolean o00000oO(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return false;
        }

        public boolean o00000oo() {
            return this.OooOO0O;
        }

        public void o0000O(int i, int i2) {
            View viewOoooOO0 = OoooOO0(i);
            if (viewOoooOO0 != null) {
                Oooo0(i);
                OooOOOo(viewOoooOO0, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.OooO0O0.toString());
            }
        }

        public void o0000O0(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
            C0320OooOOo0 c0320OooOOo0 = (C0320OooOOo0) view.getLayoutParams();
            Rect rect = c0320OooOOo0.OooO0O0;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin);
        }

        public boolean o0000O00() {
            AbstractC0328OooOoo abstractC0328OooOoo = this.OooO0oO;
            return abstractC0328OooOoo != null && abstractC0328OooOoo.OooO();
        }

        public void o0000O0O(@InterfaceC1485da View view, int i, int i2) {
            C0320OooOOo0 c0320OooOOo0 = (C0320OooOOo0) view.getLayoutParams();
            Rect rectO000000O = this.OooO0O0.o000000O(view);
            int i3 = i + rectO000000O.left + rectO000000O.right;
            int i4 = i2 + rectO000000O.top + rectO000000O.bottom;
            int iOoooOOO = OoooOOO(o000000(), o000000O(), o00oO0o() + o00oO0O() + i3, ((ViewGroup.MarginLayoutParams) c0320OooOOo0).width, OooOOoo());
            int iOoooOOO2 = OoooOOO(Ooooooo(), o0OoOo0(), o0ooOOo() + o00ooo() + i4, ((ViewGroup.MarginLayoutParams) c0320OooOOo0).height, OooOo00());
            if (o000oOoo(view, iOoooOOO, iOoooOOO2, c0320OooOOo0)) {
                view.measure(iOoooOOO, iOoooOOO2);
            }
        }

        public void o0000OO(@InterfaceC5553yi int i) {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                recyclerView.o0000Oo(i);
            }
        }

        public void o0000OO0(@InterfaceC5553yi int i) {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                recyclerView.o0000Oo0(i);
            }
        }

        public void o0000OOO(@InterfaceC0711Ka AbstractC0314OooO0oo abstractC0314OooO0oo, @InterfaceC0711Ka AbstractC0314OooO0oo abstractC0314OooO0oo2) {
        }

        public boolean o0000OOo(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        @Deprecated
        public void o0000Oo(RecyclerView recyclerView) {
        }

        @InterfaceC2877o0o000O0
        public void o0000Oo0(RecyclerView recyclerView) {
        }

        @InterfaceC2877o0o000O0
        @SuppressLint({"UnknownNullness"})
        public void o0000OoO(RecyclerView recyclerView, OooOo oooOo) {
            o0000Oo(recyclerView);
        }

        public final boolean o0000Ooo() {
            return this.OooOO0o;
        }

        public void o0000o(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            if (this.OooO0O0.canScrollVertically(-1) || this.OooO0O0.canScrollHorizontally(-1)) {
                c2247o0000OOO.OooO00o(8192);
                c2247o0000OOO.oooo00o(true);
            }
            if (this.OooO0O0.canScrollVertically(1) || this.OooO0O0.canScrollHorizontally(1)) {
                c2247o0000OOO.OooO00o(4096);
                c2247o0000OOO.oooo00o(true);
            }
            c2247o0000OOO.o0000oo0(C2247o0000OOO.OooO0o.OooO0oo(o0OO00O(oooOo, c0330OooOooO), OoooOoo(oooOo, c0330OooOooO), o00000oO(oooOo, c0330OooOooO), oo0o0Oo(oooOo, c0330OooOooO)));
        }

        @InterfaceC0711Ka
        public View o0000o0(@InterfaceC1485da View view, int i, @InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return null;
        }

        public void o0000o0O(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.OooO0O0;
            o0000o0o(recyclerView.OooOo0, recyclerView.o0Oo0oo, accessibilityEvent);
        }

        public void o0000o0o(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.OooO0O0.canScrollVertically(-1) && !this.OooO0O0.canScrollHorizontally(-1) && !this.OooO0O0.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            AbstractC0314OooO0oo abstractC0314OooO0oo = this.OooO0O0.OooOooo;
            if (abstractC0314OooO0oo != null) {
                accessibilityEvent.setItemCount(abstractC0314OooO0oo.OooO0oO());
            }
        }

        public void o0000oO(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
            Rect rect = ((C0320OooOOo0) view.getLayoutParams()).OooO0O0;
            view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
        }

        public void o0000oO0(C2247o0000OOO c2247o0000OOO) {
            RecyclerView recyclerView = this.OooO0O0;
            o0000o(recyclerView.OooOo0, recyclerView.o0Oo0oo, c2247o0000OOO);
        }

        public void o0000oOO(View view, C2247o0000OOO c2247o0000OOO) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (abstractC0333Oooo00oO0OO00O == null || abstractC0333Oooo00oO0OO00O.OooOoO() || this.OooO00o.OooOOO(abstractC0333Oooo00oO0OO00O.OooO00o)) {
                return;
            }
            RecyclerView recyclerView = this.OooO0O0;
            o0000oOo(recyclerView.OooOo0, recyclerView.o0Oo0oo, view, c2247o0000OOO);
        }

        public boolean o0000oo(@InterfaceC1485da View view, boolean z, boolean z2) {
            boolean z3 = this.OooO0o0.OooO0O0(view, 24579) && this.OooO0o.OooO0O0(view, 24579);
            return z ? z3 : !z3;
        }

        @InterfaceC0711Ka
        public View o0000oo0(@InterfaceC1485da View view, int i) {
            return null;
        }

        public void o0000ooO(@InterfaceC1485da RecyclerView recyclerView, int i, int i2) {
        }

        public boolean o000O(@InterfaceC1485da View view, int i, @InterfaceC0711Ka Bundle bundle) {
            RecyclerView recyclerView = this.OooO0O0;
            return o000OO00(recyclerView.OooOo0, recyclerView.o0Oo0oo, view, i, bundle);
        }

        public boolean o000O0(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da View view, @InterfaceC0711Ka View view2) {
            return o000O00O(recyclerView, view, view2);
        }

        public void o000O00(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO, int i, int i2) {
            this.OooO0O0.Oooo0o(i, i2);
        }

        public void o000O000(@InterfaceC1485da RecyclerView recyclerView, int i, int i2, int i3) {
        }

        @Deprecated
        public boolean o000O00O(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da View view, @InterfaceC0711Ka View view2) {
            return o0000O00() || recyclerView.o0000O0();
        }

        @SuppressLint({"UnknownNullness"})
        public void o000O0O(OooOo oooOo, C0330OooOooO c0330OooOooO) {
        }

        public void o000O0O0(int i) {
        }

        @SuppressLint({"UnknownNullness"})
        public void o000O0Oo(Parcelable parcelable) {
        }

        public void o000O0o(@InterfaceC1485da RecyclerView recyclerView, int i, int i2) {
        }

        public void o000O0o0(AbstractC0328OooOoo abstractC0328OooOoo) {
            if (this.OooO0oO == abstractC0328OooOoo) {
                this.OooO0oO = null;
            }
        }

        public boolean o000O0oO(int i, @InterfaceC0711Ka Bundle bundle) {
            RecyclerView recyclerView = this.OooO0O0;
            return o000O0oo(recyclerView.OooOo0, recyclerView.o0Oo0oo, i, bundle);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r9
          0x0067: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0084, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean o000O0oo(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO, int i, @InterfaceC0711Ka Bundle bundle) {
            int iO0ooOOo;
            int iO00oO0o;
            int i2;
            int i3;
            if (this.OooO0O0 == null) {
                return false;
            }
            int iOoooooo = Ooooooo();
            int iO000000 = o000000();
            Rect rect = new Rect();
            if (this.OooO0O0.getMatrix().isIdentity() && this.OooO0O0.getGlobalVisibleRect(rect)) {
                iOoooooo = rect.height();
                iO000000 = rect.width();
            }
            if (i == 4096) {
                iO0ooOOo = this.OooO0O0.canScrollVertically(1) ? (iOoooooo - o0ooOOo()) - o00ooo() : 0;
                if (this.OooO0O0.canScrollHorizontally(1)) {
                    iO00oO0o = (iO000000 - o00oO0o()) - o00oO0O();
                    i2 = iO0ooOOo;
                    i3 = iO00oO0o;
                } else {
                    i2 = iO0ooOOo;
                    i3 = 0;
                }
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                iO0ooOOo = this.OooO0O0.canScrollVertically(-1) ? -((iOoooooo - o0ooOOo()) - o00ooo()) : 0;
                if (this.OooO0O0.canScrollHorizontally(-1)) {
                    iO00oO0o = -((iO000000 - o00oO0o()) - o00oO0O());
                    i2 = iO0ooOOo;
                    i3 = iO00oO0o;
                } else {
                    i2 = iO0ooOOo;
                    i3 = 0;
                }
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.OooO0O0.o000o00o(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void o000OO(@InterfaceC1485da View view, int i, int i2) {
            C0320OooOOo0 c0320OooOOo0 = (C0320OooOOo0) view.getLayoutParams();
            Rect rectO000000O = this.OooO0O0.o000000O(view);
            int i3 = i + rectO000000O.left + rectO000000O.right;
            int i4 = i2 + rectO000000O.top + rectO000000O.bottom;
            int iOoooOOO = OoooOOO(o000000(), o000000O(), o00oO0o() + o00oO0O() + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin + i3, ((ViewGroup.MarginLayoutParams) c0320OooOOo0).width, OooOOoo());
            int iOoooOOO2 = OoooOOO(Ooooooo(), o0OoOo0(), o0ooOOo() + o00ooo() + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) c0320OooOOo0).height, OooOo00());
            if (o000oOoo(view, iOoooOOO, iOoooOOO2, c0320OooOOo0)) {
                view.measure(iOoooOOO, iOoooOOO2);
            }
        }

        public boolean o000OO00(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da View view, int i, @InterfaceC0711Ka Bundle bundle) {
            return false;
        }

        @InterfaceC0711Ka
        public Parcelable o000OO0O() {
            return null;
        }

        public void o000OO0o() {
            for (int iO000oOoO = o000oOoO() - 1; iO000oOoO >= 0; iO000oOoO--) {
                this.OooO00o.OooOOo0(iO000oOoO);
            }
        }

        public void o000OOO(@InterfaceC1485da OooOo oooOo) {
            for (int iO000oOoO = o000oOoO() - 1; iO000oOoO >= 0; iO000oOoO--) {
                if (!RecyclerView.o0OO00O(OoooOO0(iO000oOoO)).Oooo0oO()) {
                    o000Oo00(iO000oOoO, oooOo);
                }
            }
        }

        public void o000OOo(@InterfaceC1485da View view, boolean z, @InterfaceC1485da Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((C0320OooOOo0) view.getLayoutParams()).OooO0O0;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.OooO0O0 != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.OooO0O0.OooOooO;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void o000OOo0(OooOo oooOo) {
            int iOooOO0O = oooOo.OooOO0O();
            for (int i = iOooOO0O - 1; i >= 0; i--) {
                View viewOooOOOO = oooOo.OooOOOO(i);
                AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(viewOooOOOO);
                if (!abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                    abstractC0333Oooo00oO0OO00O.Oooo0OO(false);
                    if (abstractC0333Oooo00oO0OO00O.OooOoo0()) {
                        this.OooO0O0.removeDetachedView(viewOooOOOO, false);
                    }
                    OooOOO0 oooOOO0 = this.OooO0O0.Oooooo0;
                    if (oooOOO0 != null) {
                        oooOOO0.OooOO0O(abstractC0333Oooo00oO0OO00O);
                    }
                    abstractC0333Oooo00oO0OO00O.Oooo0OO(true);
                    oooOo.OooOooo(viewOooOOOO);
                }
            }
            oooOo.OooO0o();
            if (iOooOO0O > 0) {
                this.OooO0O0.invalidate();
            }
        }

        public void o000OOoO(@InterfaceC1485da View view, @InterfaceC1485da OooOo oooOo) {
            o000Oo(view);
            oooOo.Oooo00o(view);
        }

        @SuppressLint({"UnknownNullness"})
        public void o000Oo(View view) {
            this.OooO00o.OooOOOo(view);
        }

        @SuppressLint({"UnknownNullness"})
        public void o000Oo0(C0330OooOooO c0330OooOooO) {
        }

        public void o000Oo00(int i, @InterfaceC1485da OooOo oooOo) {
            View viewOoooOO0 = OoooOO0(i);
            o000OoOO(i);
            oooOo.Oooo00o(viewOoooOO0);
        }

        public boolean o000Oo0O(Runnable runnable) {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void o000Oo0o(@InterfaceC1485da View view) {
            this.OooO0O0.removeDetachedView(view, false);
        }

        public void o000OoO(@InterfaceC1485da RecyclerView recyclerView, int i, int i2) {
        }

        public void o000OoOO(int i) {
            if (OoooOO0(i) != null) {
                this.OooO00o.OooOOo0(i);
            }
        }

        public boolean o000OoOo(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da View view, @InterfaceC1485da Rect rect, boolean z) {
            return o000Ooo0(recyclerView, view, rect, z, false);
        }

        public void o000Ooo(@InterfaceC1485da RecyclerView recyclerView, int i, int i2, @InterfaceC0711Ka Object obj) {
            o000O0o(recyclerView, i, i2);
        }

        public boolean o000Ooo0(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da View view, @InterfaceC1485da Rect rect, boolean z, boolean z2) {
            int[] iArrOoooOo0 = OoooOo0(view, rect);
            int i = iArrOoooOo0[0];
            int i2 = iArrOoooOo0[1];
            if ((z2 && !o00000o0(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.o000o000(i, i2);
            }
            return true;
        }

        public void o000OooO() {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void o000Oooo() {
            this.OooO0oo = true;
        }

        @SuppressLint({"UnknownNullness"})
        public int o000o00(int i, OooOo oooOo, C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public final void o000o000(OooOo oooOo, int i, View view) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            if (abstractC0333Oooo00oO0OO00O.Oooo0oO()) {
                if (RecyclerView.o0000O0O) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("ignoring view ");
                    sb.append(abstractC0333Oooo00oO0OO00O);
                    return;
                }
                return;
            }
            if (abstractC0333Oooo00oO0OO00O.OooOo() && !abstractC0333Oooo00oO0OO00O.OooOoO() && !this.OooO0O0.OooOooo.OooOO0o()) {
                o000OoOO(i);
                oooOo.Oooo0(abstractC0333Oooo00oO0OO00O);
            } else {
                Oooo0(i);
                oooOo.Oooo0O0(view);
                this.OooO0O0.OooOoO0.OooOO0O(abstractC0333Oooo00oO0OO00O);
            }
        }

        public void o000o00O(int i) {
            boolean z = RecyclerView.o0000O0O;
        }

        @SuppressLint({"UnknownNullness"})
        public int o000o00o(int i, OooOo oooOo, C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public final void o000o0O(boolean z) {
            if (z != this.OooOO0o) {
                this.OooOO0o = z;
                this.OooOOO0 = 0;
                RecyclerView recyclerView = this.OooO0O0;
                if (recyclerView != null) {
                    recyclerView.OooOo0.OoooO00();
                }
            }
        }

        public void o000o0O0(RecyclerView recyclerView) {
            o000o0OO(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public void o000o0OO(int i, int i2) {
            this.OooOOo0 = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.OooOOOO = mode;
            if (mode == 0 && !RecyclerView.o0000Oo0) {
                this.OooOOo0 = 0;
            }
            this.OooOOo = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.OooOOOo = mode2;
            if (mode2 != 0 || RecyclerView.o0000Oo0) {
                return;
            }
            this.OooOOo = 0;
        }

        public void o000o0Oo(int i, int i2) {
            this.OooO0O0.setMeasuredDimension(i, i2);
        }

        public void o000o0o(int i, int i2) {
            int iO000oOoO = o000oOoO();
            if (iO000oOoO == 0) {
                this.OooO0O0.Oooo0o(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iO000oOoO; i7++) {
                View viewOoooOO0 = OoooOO0(i7);
                Rect rect = this.OooO0O0.OooOoo0;
                Ooooo0o(viewOoooOO0, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.OooO0O0.OooOoo0.set(i5, i6, i3, i4);
            o000o0o0(this.OooO0O0.OooOoo0, i, i2);
        }

        public void o000o0o0(Rect rect, int i, int i2) {
            o000o0Oo(OooOo0O(i, rect.width() + o00oO0o() + o00oO0O(), o00o0O()), OooOo0O(i2, rect.height() + o0ooOOo() + o00ooo(), o00Ooo()));
        }

        public void o000o0oO(boolean z) {
            this.OooOO0O = z;
        }

        public void o000o0oo(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.OooO0O0 = null;
                this.OooO00o = null;
                height = 0;
                this.OooOOo0 = 0;
            } else {
                this.OooO0O0 = recyclerView;
                this.OooO00o = recyclerView.OooOo;
                this.OooOOo0 = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.OooOOo = height;
            this.OooOOOO = 1073741824;
            this.OooOOOo = 1073741824;
        }

        public int o000oOoO() {
            C0284OooO0o0 c0284OooO0o0 = this.OooO00o;
            if (c0284OooO0o0 != null) {
                return c0284OooO0o0.OooO0oO();
            }
            return 0;
        }

        public boolean o000oOoo(View view, int i, int i2, C0320OooOOo0 c0320OooOOo0) {
            return (!view.isLayoutRequested() && this.OooOO0O && o0000(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c0320OooOOo0).width) && o0000(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c0320OooOOo0).height)) ? false : true;
        }

        public void o000oo(@InterfaceC1485da View view) {
            AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(view);
            abstractC0333Oooo00oO0OO00O.Oooo0oo();
            abstractC0333Oooo00oO0OO00O.Oooo00o();
            abstractC0333Oooo00oO0OO00O.OooO0O0(4);
        }

        public boolean o000oo0(View view, int i, int i2, C0320OooOOo0 c0320OooOOo0) {
            return (this.OooOO0O && o0000(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) c0320OooOOo0).width) && o0000(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) c0320OooOOo0).height)) ? false : true;
        }

        public boolean o000oo00() {
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        public void o000oo0O(RecyclerView recyclerView, C0330OooOooO c0330OooOooO, int i) {
        }

        @SuppressLint({"UnknownNullness"})
        public void o000oo0o(AbstractC0328OooOoo abstractC0328OooOoo) {
            AbstractC0328OooOoo abstractC0328OooOoo2 = this.OooO0oO;
            if (abstractC0328OooOoo2 != null && abstractC0328OooOoo != abstractC0328OooOoo2 && abstractC0328OooOoo2.OooO()) {
                this.OooO0oO.OooOOoo();
            }
            this.OooO0oO = abstractC0328OooOoo;
            abstractC0328OooOoo.OooOOo(this.OooO0O0, this);
        }

        public boolean o000ooO() {
            return false;
        }

        public void o000ooO0() {
            AbstractC0328OooOoo abstractC0328OooOoo = this.OooO0oO;
            if (abstractC0328OooOoo != null) {
                abstractC0328OooOoo.OooOOoo();
            }
        }

        public int o00O0O() {
            return C1864jG.Ooooo0o(this.OooO0O0);
        }

        public int o00Oo0(@InterfaceC1485da View view) {
            return ((C0320OooOOo0) view.getLayoutParams()).OooO0O0.left;
        }

        @InterfaceC5553yi
        public int o00Ooo() {
            return C1864jG.Oooooo(this.OooO0O0);
        }

        @InterfaceC5553yi
        public int o00o0O() {
            return C1864jG.OoooooO(this.OooO0O0);
        }

        @InterfaceC5553yi
        public int o00oO0O() {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        @InterfaceC5553yi
        public int o00oO0o() {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        @InterfaceC5553yi
        public int o00ooo() {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int o0O0O00(@InterfaceC1485da View view) {
            return ((C0320OooOOo0) view.getLayoutParams()).OooO0O0.top;
        }

        public int o0OO00O(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return -1;
        }

        public int o0Oo0oo(@InterfaceC1485da View view) {
            return ((C0320OooOOo0) view.getLayoutParams()).OooO0O0.right;
        }

        public void o0OoO0o(Runnable runnable) {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                C1864jG.o000O00O(recyclerView, runnable);
            }
        }

        public int o0OoOo0() {
            return this.OooOOOo;
        }

        @InterfaceC5553yi
        public int o0ooOO0() {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                return C1864jG.o00Oo0(recyclerView);
            }
            return 0;
        }

        @InterfaceC5553yi
        public int o0ooOOo() {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int o0ooOoO(@InterfaceC1485da View view) {
            return ((C0320OooOOo0) view.getLayoutParams()).OooO0Oo();
        }

        @InterfaceC5553yi
        public int oo000o() {
            RecyclerView recyclerView = this.OooO0O0;
            if (recyclerView != null) {
                return C1864jG.o00O0O(recyclerView);
            }
            return 0;
        }

        public int oo0o0Oo(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO) {
            return 0;
        }

        public int ooOO(@InterfaceC1485da View view) {
            return RecyclerView.o0OO00O(view).OooOOOO();
        }

        @Deprecated
        public void oooo00o(boolean z) {
            this.OooOO0 = z;
        }

        public void o0000oOo(@InterfaceC1485da OooOo oooOo, @InterfaceC1485da C0330OooOooO c0330OooOooO, @InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
        }
    }
}
