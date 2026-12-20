package com.google.android.material.bottomsheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.B5;
import com.ninja.engine.C0668Iq;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2667o0O0oOO0;
import com.ninja.engine.C3145oG;
import com.ninja.engine.C3179oO000o0o;
import com.ninja.engine.C3348oO0OooO0;
import com.ninja.engine.C4644ooOoOO00;
import com.ninja.engine.C4659ooOoOoOO;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5203t1;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC2257o0000o;
import com.ninja.engine.InterfaceC4054oo000OO;
import com.ninja.engine.InterfaceC4936p1;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.PH;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.OooO0OO<V> implements InterfaceC4936p1 {
    public static final float o0000 = 0.5f;
    public static final int o00000 = -1;
    public static final int o000000 = 4;
    public static final int o000000O = 5;
    public static final int o000000o = 6;
    public static final int o00000O = 2;
    public static final int o00000O0 = 1;
    public static final int o00000OO = 4;
    public static final int o00000Oo = 8;
    public static final int o00000o0 = -1;
    public static final String o00000oO = "BottomSheetBehavior";

    @PH
    public static final int o00000oo = 500;
    public static final int o0000O = C1293ak.OooOOO.o0ooo0oo;
    public static final int o0000O0 = 0;
    public static final float o0000O00 = 0.1f;
    public static final int o0000O0O = -1;
    public static final int o0000Ooo = 0;
    public static final int o0000oO = -1;
    public static final int o0000oo = 500;

    @PH
    public static final int o000OO = 1;
    public static final int o000OOo = 3;
    public static final int o0O0O00 = 2;
    public static final int oo0o0Oo = 1;
    public int OooOOoo;
    public int OooOo;
    public boolean OooOo0;
    public boolean OooOo00;
    public float OooOo0O;
    public int OooOo0o;
    public int OooOoO;
    public boolean OooOoO0;
    public int OooOoOO;

    @InterfaceC0711Ka
    public ColorStateList OooOoo;
    public C1851j5 OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public int Oooo;
    public boolean Oooo0;
    public int Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public boolean Oooo0O0;
    public boolean Oooo0OO;
    public boolean Oooo0o;
    public boolean Oooo0o0;
    public boolean Oooo0oO;
    public int Oooo0oo;
    public final BottomSheetBehavior<V>.C0373OooOO0o OoooO;
    public C0668Iq OoooO0;
    public boolean OoooO00;
    public boolean OoooO0O;

    @InterfaceC0711Ka
    public ValueAnimator OoooOO0;
    public int OoooOOO;
    public int OoooOOo;
    public float OoooOo0;
    public int OoooOoO;
    public float OoooOoo;
    public boolean Ooooo00;
    public boolean Ooooo0o;
    public boolean OooooO0;
    public int OooooOO;
    public int OooooOo;
    public boolean Oooooo;

    @InterfaceC0711Ka
    public C3145oG Oooooo0;
    public int OoooooO;
    public boolean Ooooooo;
    public int o000oOoO;
    public int o00O0O;
    public int o00Oo0;

    @InterfaceC0711Ka
    public WeakReference<V> o00Ooo;

    @InterfaceC0711Ka
    public WeakReference<View> o00o0O;

    @InterfaceC0711Ka
    public C5203t1 o00oO0O;

    @InterfaceC0711Ka
    public VelocityTracker o00oO0o;

    @InterfaceC0711Ka
    public WeakReference<View> o00ooo;
    public final C3145oG.OooO0OO o0OO00O;

    @InterfaceC0711Ka
    public Map<View, Integer> o0OOO0o;

    @PH
    public final SparseIntArray o0Oo0oo;
    public float o0OoOo0;
    public int o0ooOO0;
    public int o0ooOOo;
    public boolean o0ooOoO;

    @InterfaceC1485da
    public final ArrayList<AbstractC0371OooO0oO> oo000o;
    public int ooOO;

    public static class OooO extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooO> CREATOR = new OooO00o();
        public boolean OooOo;
        public final int OooOo0;
        public int OooOo0O;
        public boolean OooOo0o;
        public boolean OooOoO0;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooO> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC0711Ka
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new OooO(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                return new OooO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooO[] newArray(int i) {
                return new OooO[i];
            }
        }

        public OooO(@InterfaceC1485da Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOo0);
            parcel.writeInt(this.OooOo0O);
            parcel.writeInt(this.OooOo0o ? 1 : 0);
            parcel.writeInt(this.OooOo ? 1 : 0);
            parcel.writeInt(this.OooOoO0 ? 1 : 0);
        }

        public OooO(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = parcel.readInt();
            this.OooOo0O = parcel.readInt();
            this.OooOo0o = parcel.readInt() == 1;
            this.OooOo = parcel.readInt() == 1;
            this.OooOoO0 = parcel.readInt() == 1;
        }

        @Deprecated
        public OooO(Parcelable parcelable, int i) {
            super(parcelable);
            this.OooOo0 = i;
        }

        public OooO(Parcelable parcelable, @InterfaceC1485da BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.OooOo0 = bottomSheetBehavior.OooooOO;
            this.OooOo0O = bottomSheetBehavior.OooOo;
            this.OooOo0o = bottomSheetBehavior.OooOo00;
            this.OooOo = bottomSheetBehavior.Ooooo00;
            this.OooOoO0 = bottomSheetBehavior.Ooooo0o;
        }
    }

    public class OooO00o implements Runnable {
        public final /* synthetic */ View OooOOoo;
        public final /* synthetic */ int OooOo00;

        public OooO00o(View view, int i) {
            this.OooOOoo = view;
            this.OooOo00 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.o000O(this.OooOOoo, this.OooOo00, false);
        }
    }

    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.o000O00O(5);
            WeakReference<V> weakReference = BottomSheetBehavior.this.o00Ooo;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            BottomSheetBehavior.this.o00Ooo.get().requestLayout();
        }
    }

    public class OooO0OO implements ValueAnimator.AnimatorUpdateListener {
        public OooO0OO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.OooOoo0 != null) {
                BottomSheetBehavior.this.OooOoo0.o00ooo(fFloatValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$OooO0Oo, reason: case insensitive filesystem */
    public class C0369OooO0Oo implements C5013qH.InterfaceC5014OooO0Oo {
        public final /* synthetic */ boolean OooO00o;

        public C0369OooO0Oo(boolean z) {
            this.OooO00o = z;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.ninja.engine.C5013qH.InterfaceC5014OooO0Oo
        public C2109mJ OooO00o(View view, C2109mJ c2109mJ, C5013qH.C5015OooO0o0 c5015OooO0o0) {
            boolean z;
            C4659ooOoOoOO c4659ooOoOoOOOooO0o = c2109mJ.OooO0o(C2109mJ.OooOOO0.OooO());
            C4659ooOoOoOO c4659ooOoOoOOOooO0o2 = c2109mJ.OooO0o(C2109mJ.OooOOO0.OooO0o());
            BottomSheetBehavior.this.Oooo = c4659ooOoOoOOOooO0o.OooO0O0;
            boolean zOooOOoo = C5013qH.OooOOoo(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.Oooo00o) {
                BottomSheetBehavior.this.Oooo0oo = c2109mJ.OooOOOO();
                paddingBottom = c5015OooO0o0.OooO0Oo + BottomSheetBehavior.this.Oooo0oo;
            }
            if (BottomSheetBehavior.this.Oooo0) {
                paddingLeft = (zOooOOoo ? c5015OooO0o0.OooO0OO : c5015OooO0o0.OooO00o) + c4659ooOoOoOOOooO0o.OooO00o;
            }
            if (BottomSheetBehavior.this.Oooo0O0) {
                paddingRight = (zOooOOoo ? c5015OooO0o0.OooO00o : c5015OooO0o0.OooO0OO) + c4659ooOoOoOOOooO0o.OooO0OO;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z2 = true;
            if (BottomSheetBehavior.this.Oooo0o0) {
                int i = marginLayoutParams.leftMargin;
                int i2 = c4659ooOoOoOOOooO0o.OooO00o;
                if (i != i2) {
                    marginLayoutParams.leftMargin = i2;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (BottomSheetBehavior.this.Oooo0o) {
                int i3 = marginLayoutParams.rightMargin;
                int i4 = c4659ooOoOoOOOooO0o.OooO0OO;
                if (i3 != i4) {
                    marginLayoutParams.rightMargin = i4;
                    z = true;
                }
            }
            if (BottomSheetBehavior.this.Oooo0oO) {
                int i5 = marginLayoutParams.topMargin;
                int i6 = c4659ooOoOoOOOooO0o.OooO0O0;
                if (i5 != i6) {
                    marginLayoutParams.topMargin = i6;
                } else {
                    z2 = z;
                }
            } else {
                z2 = z;
            }
            if (z2) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.OooO00o) {
                BottomSheetBehavior.this.Oooo000 = c4659ooOoOoOOOooO0o2.OooO0Oo;
            }
            if (BottomSheetBehavior.this.Oooo00o || this.OooO00o) {
                BottomSheetBehavior.this.o000OOo0(false);
            }
            return c2109mJ;
        }
    }

    public class OooO0o implements InterfaceC2257o0000o {
        public final /* synthetic */ int OooO00o;

        public OooO0o(int i) {
            this.OooO00o = i;
        }

        @Override // com.ninja.engine.InterfaceC2257o0000o
        public boolean OooO00o(@InterfaceC1485da View view, @InterfaceC0711Ka InterfaceC2257o0000o.OooO00o oooO00o) {
            BottomSheetBehavior.this.OooO00o(this.OooO00o);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$OooO0o0, reason: case insensitive filesystem */
    public class C0370OooO0o0 extends C3145oG.OooO0OO {
        public long OooO00o;

        public C0370OooO0o0() {
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO00o(@InterfaceC1485da View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO0O0(@InterfaceC1485da View view, int i, int i2) {
            return B5.OooO0o0(i, BottomSheetBehavior.this.oo0o0Oo(), OooO0o0(view));
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO0o0(@InterfaceC1485da View view) {
            return BottomSheetBehavior.this.o00o0O() ? BottomSheetBehavior.this.o00Oo0 : BottomSheetBehavior.this.OoooOoO;
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0(int i) {
            if (i == 1 && BottomSheetBehavior.this.OooooO0) {
                BottomSheetBehavior.this.o000O00O(1);
            }
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0O(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.o0ooOOo(i2);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0o(@InterfaceC1485da View view, float f, float f2) {
            int i = 6;
            if (f2 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.Ooooo00 && bottomSheetBehavior.o000O0o0(view, f2)) {
                    if ((Math.abs(f) < Math.abs(f2) && f2 > BottomSheetBehavior.this.OooOo0o) || OooOOO(view)) {
                        i = 5;
                    } else if (BottomSheetBehavior.this.OooOo00 || Math.abs(view.getTop() - BottomSheetBehavior.this.oo0o0Oo()) < Math.abs(view.getTop() - BottomSheetBehavior.this.OoooOOo)) {
                        i = 3;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.OooOo00) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i2 = bottomSheetBehavior2.OoooOOo;
                        if (top < i2) {
                            if (top < Math.abs(top - bottomSheetBehavior2.OoooOoO)) {
                                i = 3;
                            } else if (BottomSheetBehavior.this.o000O0oO()) {
                                i = 4;
                            }
                        } else if (Math.abs(top - i2) >= Math.abs(top - BottomSheetBehavior.this.OoooOoO) || BottomSheetBehavior.this.o000O0oO()) {
                            i = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.OoooOOO) < Math.abs(top - BottomSheetBehavior.this.OoooOoO)) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                } else if (BottomSheetBehavior.this.OooOo00) {
                    i = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.OoooOOo) >= Math.abs(top2 - BottomSheetBehavior.this.OoooOoO) || BottomSheetBehavior.this.o000O0oO()) {
                        i = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.OooOo00) {
                i = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.OooO00o;
                if (BottomSheetBehavior.this.o000O0oO()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.o000OO0O(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.o00Oo0)) {
                        i = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.OoooOOo) {
                }
                i = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.o000O(view, i, bottomSheetBehavior4.o000O0oo());
        }

        public final boolean OooOOO(@InterfaceC1485da View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.o00Oo0 + bottomSheetBehavior.oo0o0Oo()) / 2;
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public boolean OooOOO0(@InterfaceC1485da View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.OooooOO;
            if (i2 == 1 || bottomSheetBehavior.o0ooOoO) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.o0ooOO0 == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.o00ooo;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.OooO00o = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.o00Ooo;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$OooO0oO, reason: case insensitive filesystem */
    public static abstract class AbstractC0371OooO0oO {
        public void OooO00o(@InterfaceC1485da View view) {
        }

        public abstract void OooO0O0(@InterfaceC1485da View view, float f);

        public abstract void OooO0OO(@InterfaceC1485da View view, int i);
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0372OooO0oo {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0 {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0O {
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$OooOO0o, reason: case insensitive filesystem */
    public class C0373OooOO0o {
        public int OooO00o;
        public boolean OooO0O0;
        public final Runnable OooO0OO;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$OooOO0o$OooO00o */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0373OooOO0o.this.OooO0O0 = false;
                C3145oG c3145oG = BottomSheetBehavior.this.Oooooo0;
                if (c3145oG != null && c3145oG.OooOOOO(true)) {
                    C0373OooOO0o c0373OooOO0o = C0373OooOO0o.this;
                    c0373OooOO0o.OooO0OO(c0373OooOO0o.OooO00o);
                    return;
                }
                C0373OooOO0o c0373OooOO0o2 = C0373OooOO0o.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.OooooOO == 2) {
                    bottomSheetBehavior.o000O00O(c0373OooOO0o2.OooO00o);
                }
            }
        }

        public C0373OooOO0o() {
            this.OooO0OO = new OooO00o();
        }

        public void OooO0OO(int i) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.o00Ooo;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.OooO00o = i;
            if (this.OooO0O0) {
                return;
            }
            C1864jG.o000O00O(BottomSheetBehavior.this.o00Ooo.get(), this.OooO0OO);
            this.OooO0O0 = true;
        }

        public /* synthetic */ C0373OooOO0o(BottomSheetBehavior bottomSheetBehavior, OooO00o oooO00o) {
            this();
        }
    }

    public BottomSheetBehavior() {
        this.OooOOoo = 0;
        this.OooOo00 = true;
        this.OooOo0 = false;
        this.OooOooO = -1;
        this.OooOooo = -1;
        this.OoooO = new C0373OooOO0o(this, null);
        this.OoooOo0 = 0.5f;
        this.OoooOoo = -1.0f;
        this.OooooO0 = true;
        this.OooooOO = 4;
        this.OooooOo = 4;
        this.o0OoOo0 = 0.1f;
        this.oo000o = new ArrayList<>();
        this.o0ooOOo = -1;
        this.o0Oo0oo = new SparseIntArray();
        this.o0OO00O = new C0370OooO0o0();
    }

    @InterfaceC1485da
    public static <V extends View> BottomSheetBehavior<V> o0OOO0o(@InterfaceC1485da V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.C0223OooO0oO)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.OooO0OO oooO0OOOooO0o = ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0o();
        if (oooO0OOOooO0o instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) oooO0OOOooO0o;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public void OooO00o(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.Ooooo00 && i == 5) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot set state: ");
            sb2.append(i);
            return;
        }
        int i2 = (i == 6 && this.OooOo00 && o0000Ooo(i) <= this.OoooOOO) ? 3 : i;
        WeakReference<V> weakReference = this.o00Ooo;
        if (weakReference == null || weakReference.get() == null) {
            o000O00O(i);
        } else {
            V v = this.o00Ooo.get();
            o0000Oo(v, new OooO00o(v, i2));
        }
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0OO() {
        C5203t1 c5203t1 = this.o00oO0O;
        if (c5203t1 == null) {
            return;
        }
        C2667o0O0oOO0 c2667o0O0oOO0OooO0OO = c5203t1.OooO0OO();
        if (c2667o0O0oOO0OooO0OO == null || Build.VERSION.SDK_INT < 34) {
            OooO00o(this.Ooooo00 ? 5 : 4);
        } else if (this.Ooooo00) {
            this.o00oO0O.OooO0oo(c2667o0O0oOO0OooO0OO, new OooO0O0());
        } else {
            this.o00oO0O.OooO(c2667o0O0oOO0OooO0OO, null);
            OooO00o(4);
        }
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0o() {
        C5203t1 c5203t1 = this.o00oO0O;
        if (c5203t1 == null) {
            return;
        }
        c5203t1.OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0o0(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        C5203t1 c5203t1 = this.o00oO0O;
        if (c5203t1 == null) {
            return;
        }
        c5203t1.OooOO0o(c2667o0O0oOO0);
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0oO(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        C5203t1 c5203t1 = this.o00oO0O;
        if (c5203t1 == null) {
            return;
        }
        c5203t1.OooOO0(c2667o0O0oOO0);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOOOO(@InterfaceC1485da CoordinatorLayout.C0223OooO0oO c0223OooO0oO) {
        super.OooOOOO(c0223OooO0oO);
        this.o00Ooo = null;
        this.Oooooo0 = null;
        this.o00oO0O = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOOo() {
        super.OooOOo();
        this.o00Ooo = null;
        this.Oooooo0 = null;
        this.o00oO0O = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOOoo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
        int i;
        C3145oG c3145oG;
        if (!v.isShown() || !this.OooooO0) {
            this.Oooooo = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            o0000OOo();
        }
        if (this.o00oO0o == null) {
            this.o00oO0o = VelocityTracker.obtain();
        }
        this.o00oO0o.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.o0ooOOo = (int) motionEvent.getY();
            if (this.OooooOO != 2) {
                WeakReference<View> weakReference = this.o00ooo;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.Oooo00O(view, x, this.o0ooOOo)) {
                    this.o0ooOO0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.o0ooOoO = true;
                }
            }
            this.Oooooo = this.o0ooOO0 == -1 && !coordinatorLayout.Oooo00O(v, x, this.o0ooOOo);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.o0ooOoO = false;
            this.o0ooOO0 = -1;
            if (this.Oooooo) {
                this.Oooooo = false;
                return false;
            }
        }
        if (!this.Oooooo && (c3145oG = this.Oooooo0) != null && c3145oG.OoooOOO(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.o00ooo;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.Oooooo || this.OooooOO == 1 || coordinatorLayout.Oooo00O(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.Oooooo0 == null || (i = this.o0ooOOo) == -1 || Math.abs(((float) i) - motionEvent.getY()) <= ((float) this.Oooooo0.OooOooo())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        v.measure(o0OO00O(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.OooOooO, marginLayoutParams.width), o0OO00O(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, this.OooOooo, marginLayoutParams.height));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009c A[PHI: r5 r7
      0x009c: PHI (r5v23 int) = (r5v22 int), (r5v24 int) binds: [B:34:0x00a6, B:29:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009c: PHI (r7v9 int) = (r7v7 int), (r7v2 int) binds: [B:34:0x00a6, B:29:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0103 A[LOOP:0: B:56:0x00fb->B:58:0x0103, LOOP_END] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i) {
        int iOo0o0Oo;
        int i2;
        if (C1864jG.OoooOOO(coordinatorLayout) && !C1864jG.OoooOOO(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.o00Ooo == null) {
            this.OooOoO = coordinatorLayout.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0000o0O);
            o000O0Oo(v);
            C1864jG.oo00o(v, new C4644ooOoOO00(v));
            this.o00Ooo = new WeakReference<>(v);
            this.o00oO0O = new C5203t1(v);
            C1851j5 c1851j5 = this.OooOoo0;
            if (c1851j5 != null) {
                C1864jG.o000OoOo(v, c1851j5);
                C1851j5 c1851j6 = this.OooOoo0;
                float fOoooO = this.OoooOoo;
                if (fOoooO == -1.0f) {
                    fOoooO = C1864jG.OoooO(v);
                }
                c1851j6.o00Ooo(fOoooO);
            } else {
                ColorStateList colorStateList = this.OooOoo;
                if (colorStateList != null) {
                    C1864jG.o000Ooo0(v, colorStateList);
                }
            }
            o000OO00();
            if (C1864jG.OoooOOo(v) == 0) {
                C1864jG.o000o0O(v, 1);
            }
        }
        if (this.Oooooo0 == null) {
            this.Oooooo0 = C3145oG.OooOOo0(coordinatorLayout, this.o0OO00O);
        }
        int top = v.getTop();
        coordinatorLayout.Oooo0oO(v, i);
        this.o00O0O = coordinatorLayout.getWidth();
        this.o00Oo0 = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.ooOO = height;
        int iMin = this.o00Oo0;
        int i3 = iMin - height;
        int i4 = this.Oooo;
        if (i3 < i4) {
            if (this.Oooo0OO) {
                i2 = this.OooOooo;
                if (i2 != -1) {
                    iMin = Math.min(iMin, i2);
                }
            } else {
                iMin -= i4;
                i2 = this.OooOooo;
                if (i2 != -1) {
                    iMin = Math.min(iMin, i2);
                }
            }
            this.ooOO = iMin;
        }
        this.OoooOOO = Math.max(0, this.o00Oo0 - this.ooOO);
        o0OoOo0();
        OoooooO();
        int i5 = this.OooooOO;
        if (i5 == 3) {
            iOo0o0Oo = oo0o0Oo();
        } else if (i5 == 6) {
            iOo0o0Oo = this.OoooOOo;
        } else {
            if (!this.Ooooo00 || i5 != 5) {
                if (i5 == 4) {
                    iOo0o0Oo = this.OoooOoO;
                } else if (i5 == 1 || i5 == 2) {
                    C1864jG.o0000oOO(v, top - v.getTop());
                }
                o000OO0o(this.OooooOO, false);
                this.o00ooo = new WeakReference<>(o0ooOoO(v));
                for (int i6 = 0; i6 < this.oo000o.size(); i6++) {
                    this.oo000o.get(i6).OooO00o(v);
                }
                return true;
            }
            iOo0o0Oo = this.o00Oo0;
        }
        C1864jG.o0000oOO(v, iOo0o0Oo);
        o000OO0o(this.OooooOO, false);
        this.o00ooo = new WeakReference<>(o0ooOoO(v));
        while (i6 < this.oo000o.size()) {
            this.oo000o.get(i6).OooO00o(v);
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean OooOo0o(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, float f, float f2) {
        WeakReference<View> weakReference;
        if (o0000O() && (weakReference = this.o00ooo) != null && view == weakReference.get()) {
            return this.OooooOO != 3 || super.OooOo0o(coordinatorLayout, v, view, f, f2);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOoO0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr, int i3) {
        int i4;
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.o00ooo;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!o0000O() || view == view2) {
            int top = v.getTop();
            int i5 = top - i2;
            if (i2 > 0) {
                if (i5 < oo0o0Oo()) {
                    int iOo0o0Oo = top - oo0o0Oo();
                    iArr[1] = iOo0o0Oo;
                    C1864jG.o0000oOO(v, -iOo0o0Oo);
                    i4 = 3;
                    o000O00O(i4);
                } else {
                    if (!this.OooooO0) {
                        return;
                    }
                    iArr[1] = i2;
                    C1864jG.o0000oOO(v, -i2);
                    o000O00O(1);
                }
            } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                if (i5 > this.OoooOoO && !o00o0O()) {
                    int i6 = top - this.OoooOoO;
                    iArr[1] = i6;
                    C1864jG.o0000oOO(v, -i6);
                    i4 = 4;
                    o000O00O(i4);
                } else {
                    if (!this.OooooO0) {
                        return;
                    }
                    iArr[1] = i2;
                    C1864jG.o0000oOO(v, -i2);
                    o000O00O(1);
                }
            }
            o0ooOOo(v.getTop());
            this.OoooooO = i2;
            this.Ooooooo = true;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void OooOoo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5, @InterfaceC1485da int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean Oooo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        this.OoooooO = 0;
        this.Ooooooo = false;
        return (i & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void Oooo000(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da Parcelable parcelable) {
        OooO oooO = (OooO) parcelable;
        super.Oooo000(coordinatorLayout, v, oooO.OooO00o());
        o0000Oo0(oooO);
        int i = oooO.OooOo0;
        if (i == 1 || i == 2) {
            i = 4;
        }
        this.OooooOO = i;
        this.OooooOo = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    @InterfaceC1485da
    public Parcelable Oooo00O(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v) {
        return new OooO(super.Oooo00O(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public void Oooo0OO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i) {
        WeakReference<View> weakReference;
        int i2 = 3;
        if (v.getTop() == oo0o0Oo()) {
            o000O00O(3);
            return;
        }
        if (!o0000O() || ((weakReference = this.o00ooo) != null && view == weakReference.get() && this.Ooooooo)) {
            if (this.OoooooO > 0) {
                if (!this.OooOo00 && v.getTop() > this.OoooOOo) {
                    i2 = 6;
                }
            } else if (this.Ooooo00 && o000O0o0(v, o00000oO())) {
                i2 = 5;
            } else if (this.OoooooO == 0) {
                int top = v.getTop();
                if (!this.OooOo00) {
                    int i3 = this.OoooOOo;
                    if (top < i3) {
                        if (top >= Math.abs(top - this.OoooOoO)) {
                            if (o000O0oO()) {
                                i2 = 4;
                            } else {
                                i2 = 6;
                            }
                        }
                    } else if (Math.abs(top - i3) < Math.abs(top - this.OoooOoO)) {
                        i2 = 6;
                    } else {
                        i2 = 4;
                    }
                } else if (Math.abs(top - this.OoooOOO) >= Math.abs(top - this.OoooOoO)) {
                    i2 = 4;
                }
            } else {
                if (!this.OooOo00) {
                    int top2 = v.getTop();
                    if (Math.abs(top2 - this.OoooOOo) < Math.abs(top2 - this.OoooOoO)) {
                        i2 = 6;
                    }
                }
                i2 = 4;
            }
            o000O(v, i2, false);
            this.Ooooooo = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
    public boolean Oooo0o0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.OooooOO == 1 && actionMasked == 0) {
            return true;
        }
        if (o000O0O0()) {
            this.Oooooo0.Oooo0o(motionEvent);
        }
        if (actionMasked == 0) {
            o0000OOo();
        }
        if (this.o00oO0o == null) {
            this.o00oO0o = VelocityTracker.obtain();
        }
        this.o00oO0o.addMovement(motionEvent);
        if (o000O0O0() && actionMasked == 2 && !this.Oooooo && Math.abs(this.o0ooOOo - motionEvent.getY()) > this.Oooooo0.OooOooo()) {
            this.Oooooo0.OooO0Oo(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.Oooooo;
    }

    public void Oooooo(@InterfaceC1485da AbstractC0371OooO0oO abstractC0371OooO0oO) {
        if (this.oo000o.contains(abstractC0371OooO0oO)) {
            return;
        }
        this.oo000o.add(abstractC0371OooO0oO);
    }

    public final int Oooooo0(View view, @InterfaceC1513dw int i, int i2) {
        return C1864jG.OooO0OO(view, view.getResources().getString(i), oo000o(i2));
    }

    public final void OoooooO() {
        int iO00O0O = o00O0O();
        if (this.OooOo00) {
            this.OoooOoO = Math.max(this.o00Oo0 - iO00O0O, this.OoooOOO);
        } else {
            this.OoooOoO = this.o00Oo0 - iO00O0O;
        }
    }

    @InterfaceC1300am(31)
    public final float Ooooooo(float f, @InterfaceC0711Ka RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f > 0.0f) {
                return radius / f;
            }
        }
        return 0.0f;
    }

    public int getState() {
        return this.OooooOO;
    }

    public void o000(@InterfaceC5553yi int i) {
        this.OooOooo = i;
    }

    public boolean o0000() {
        return this.OooooO0;
    }

    @InterfaceC5553yi
    public int o00000() {
        return this.OooOooO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int o000000() {
        return this.OooooOo;
    }

    public C1851j5 o000000O() {
        return this.OooOoo0;
    }

    @InterfaceC5553yi
    public int o000000o() {
        return this.OooOooo;
    }

    @PH
    public int o00000O() {
        return this.OooOoO;
    }

    public int o00000O0() {
        if (this.OooOoO0) {
            return -1;
        }
        return this.OooOo;
    }

    public int o00000OO() {
        return this.OooOOoo;
    }

    public int o00000Oo() {
        return this.OooOo0o;
    }

    public boolean o00000o0() {
        return this.Ooooo0o;
    }

    public final float o00000oO() {
        VelocityTracker velocityTracker = this.o00oO0o;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.OooOo0O);
        return this.o00oO0o.getYVelocity(this.o0ooOO0);
    }

    public final boolean o00000oo() {
        WeakReference<V> weakReference = this.o00Ooo;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        this.o00Ooo.get().getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean o0000O() {
        return true;
    }

    public boolean o0000O0() {
        return this.Ooooo00;
    }

    public final boolean o0000O00() {
        return this.OooooOO == 3 && (this.OoooO00 || o00000oo());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean o0000O0O() {
        return true;
    }

    public void o0000OO(@InterfaceC1485da AbstractC0371OooO0oO abstractC0371OooO0oO) {
        this.oo000o.remove(abstractC0371OooO0oO);
    }

    public boolean o0000OO0() {
        return this.OoooO00;
    }

    public final void o0000OOO(View view, C2247o0000OOO.OooO00o oooO00o, int i) {
        C1864jG.o000O0o0(view, oooO00o, null, oo000o(i));
    }

    public final void o0000OOo() {
        this.o0ooOO0 = -1;
        this.o0ooOOo = -1;
        VelocityTracker velocityTracker = this.o00oO0o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.o00oO0o = null;
        }
    }

    public final void o0000Oo(V v, Runnable runnable) {
        if (o000OO(v)) {
            v.post(runnable);
        } else {
            runnable.run();
        }
    }

    public final void o0000Oo0(@InterfaceC1485da OooO oooO) {
        int i = this.OooOOoo;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.OooOo = oooO.OooOo0O;
        }
        if (i == -1 || (i & 2) == 2) {
            this.OooOo00 = oooO.OooOo0o;
        }
        if (i == -1 || (i & 4) == 4) {
            this.Ooooo00 = oooO.OooOo;
        }
        if (i == -1 || (i & 8) == 8) {
            this.Ooooo0o = oooO.OooOoO0;
        }
    }

    public void o0000OoO(@InterfaceC0711Ka View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.o00o0O) == null) {
            this.o00o0O = new WeakReference<>(view);
            o0OoO0o(view, 1);
        } else {
            o00ooo(weakReference.get(), 1);
            this.o00o0O = null;
        }
    }

    public final int o0000Ooo(int i) {
        if (i == 3) {
            return oo0o0Oo();
        }
        if (i == 4) {
            return this.OoooOoO;
        }
        if (i == 5) {
            return this.o00Oo0;
        }
        if (i == 6) {
            return this.OoooOOo;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i);
    }

    public void o0000o(boolean z) {
        if (this.OooOo00 == z) {
            return;
        }
        this.OooOo00 = z;
        if (this.o00Ooo != null) {
            OoooooO();
        }
        o000O00O((this.OooOo00 && this.OooooOO == 6) ? 3 : this.OooooOO);
        o000OO0o(this.OooooOO, true);
        o000OO00();
    }

    @Deprecated
    public void o0000o0(AbstractC0371OooO0oO abstractC0371OooO0oO) {
        this.oo000o.clear();
        if (abstractC0371OooO0oO != null) {
            this.oo000o.add(abstractC0371OooO0oO);
        }
    }

    public void o0000o0O(boolean z) {
        this.OooooO0 = z;
    }

    public void o0000o0o(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.o000oOoO = i;
        o000OO0o(this.OooooOO, true);
    }

    public boolean o0000oO() {
        return this.Oooo00O;
    }

    public void o0000oO0(boolean z) {
        this.Oooo00O = z;
    }

    public void o0000oOO(@InterfaceC4054oo000OO(from = 0.0d, fromInclusive = false, to = C3348oO0OooO0.OooO00o, toInclusive = false) float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.OoooOo0 = f;
        if (this.o00Ooo != null) {
            o0OoOo0();
        }
    }

    public void o0000oOo(float f) {
        this.o0OoOo0 = f;
    }

    public boolean o0000oo() {
        return this.OooOo00;
    }

    public void o0000oo0(boolean z) {
        if (this.Ooooo00 != z) {
            this.Ooooo00 = z;
            if (!z && this.OooooOO == 5) {
                OooO00o(4);
            }
            o000OO00();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void o0000ooO(boolean z) {
        this.Ooooo00 = z;
    }

    public final void o000O(View view, int i, boolean z) {
        int iO0000Ooo = o0000Ooo(i);
        C3145oG c3145oG = this.Oooooo0;
        if (c3145oG == null || (!z ? c3145oG.OoooOOo(view, view.getLeft(), iO0000Ooo) : c3145oG.o000oOoO(view.getLeft(), iO0000Ooo))) {
            o000O00O(i);
            return;
        }
        o000O00O(2);
        o000OO0o(i, true);
        this.OoooO.OooO0OO(i);
    }

    public void o000O0(boolean z) {
        this.OooOo0 = z;
    }

    public void o000O00(boolean z) {
        this.Ooooo0o = z;
    }

    public void o000O000(@InterfaceC5553yi int i) {
        this.OooOooO = i;
    }

    public void o000O00O(int i) {
        V v;
        if (this.OooooOO == i) {
            return;
        }
        this.OooooOO = i;
        if (i == 4 || i == 3 || i == 6 || (this.Ooooo00 && i == 5)) {
            this.OooooOo = i;
        }
        WeakReference<V> weakReference = this.o00Ooo;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            o000OOO(true);
        } else if (i == 6 || i == 5 || i == 4) {
            o000OOO(false);
        }
        o000OO0o(i, true);
        for (int i2 = 0; i2 < this.oo000o.size(); i2++) {
            this.oo000o.get(i2).OooO0OO(v, i);
        }
        o000OO00();
    }

    public void o000O0O(boolean z) {
        if (this.OoooO00 != z) {
            this.OoooO00 = z;
            o000OO0o(getState(), true);
        }
    }

    public final boolean o000O0O0() {
        return this.Oooooo0 != null && (this.OooooO0 || this.OooooOO == 1);
    }

    public final void o000O0Oo(@InterfaceC1485da View view) {
        boolean z = (Build.VERSION.SDK_INT < 29 || o0000oO() || this.OooOoO0) ? false : true;
        if (this.Oooo00o || this.Oooo0 || this.Oooo0O0 || this.Oooo0o0 || this.Oooo0o || this.Oooo0oO || z) {
            C5013qH.OooO0oo(view, new C0369OooO0Oo(z));
        }
    }

    public final void o000O0o(int i, boolean z) {
        if (i == -1) {
            if (this.OooOoO0) {
                return;
            } else {
                this.OooOoO0 = true;
            }
        } else {
            if (!this.OooOoO0 && this.OooOo == i) {
                return;
            }
            this.OooOoO0 = false;
            this.OooOo = Math.max(0, i);
        }
        o000OOo0(z);
    }

    public boolean o000O0o0(@InterfaceC1485da View view, float f) {
        if (this.Ooooo0o) {
            return true;
        }
        if (o0000O0O() && view.getTop() >= this.OoooOoO) {
            return Math.abs((((float) view.getTop()) + (f * this.o0OoOo0)) - ((float) this.OoooOoO)) / ((float) o00O0O()) > 0.5f;
        }
        return false;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean o000O0oO() {
        return false;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean o000O0oo() {
        return true;
    }

    public final boolean o000OO(V v) {
        ViewParent parent = v.getParent();
        return parent != null && parent.isLayoutRequested() && C1864jG.o0000oo(v);
    }

    public final void o000OO00() {
        WeakReference<V> weakReference = this.o00Ooo;
        if (weakReference != null) {
            o0OoO0o(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.o00o0O;
        if (weakReference2 != null) {
            o0OoO0o(weakReference2.get(), 1);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean o000OO0O(long j, @InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0) float f) {
        return false;
    }

    public final void o000OO0o(int i, boolean z) {
        boolean zO0000O00;
        ValueAnimator valueAnimator;
        if (i == 2 || this.OoooO0O == (zO0000O00 = o0000O00()) || this.OooOoo0 == null) {
            return;
        }
        this.OoooO0O = zO0000O00;
        if (!z || (valueAnimator = this.OoooOO0) == null) {
            ValueAnimator valueAnimator2 = this.OoooOO0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.OoooOO0.cancel();
            }
            this.OooOoo0.o00ooo(this.OoooO0O ? ooOO() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.OoooOO0.reverse();
        } else {
            this.OoooOO0.setFloatValues(this.OooOoo0.OooOoOO(), zO0000O00 ? ooOO() : 1.0f);
            this.OoooOO0.start();
        }
    }

    public final void o000OOO(boolean z) {
        Map<View, Integer> map;
        int iIntValue;
        WeakReference<V> weakReference = this.o00Ooo;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.o0OOO0o != null) {
                    return;
                } else {
                    this.o0OOO0o = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.o00Ooo.get()) {
                    if (z) {
                        this.o0OOO0o.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.OooOo0) {
                            iIntValue = 4;
                            C1864jG.o000o0O(childAt, iIntValue);
                        }
                    } else if (this.OooOo0 && (map = this.o0OOO0o) != null && map.containsKey(childAt)) {
                        iIntValue = this.o0OOO0o.get(childAt).intValue();
                        C1864jG.o000o0O(childAt, iIntValue);
                    }
                }
            }
            if (!z) {
                this.o0OOO0o = null;
            } else if (this.OooOo0) {
                this.o00Ooo.get().sendAccessibilityEvent(8);
            }
        }
    }

    public float o000OOo() {
        return this.o0OoOo0;
    }

    public final void o000OOo0(boolean z) {
        V v;
        if (this.o00Ooo != null) {
            OoooooO();
            if (this.OooooOO != 4 || (v = this.o00Ooo.get()) == null) {
                return;
            }
            if (z) {
                OooO00o(4);
            } else {
                v.requestLayout();
            }
        }
    }

    public void o000Oo0(int i) {
        this.OooOo0o = i;
    }

    public void o000OoO(int i) {
        o000O0o(i, false);
    }

    public void o000Ooo(int i) {
        this.OooOOoo = i;
    }

    public final int o00O0O() {
        int i;
        if (this.OooOoO0) {
            return Math.min(Math.max(this.OooOoO, this.o00Oo0 - ((this.o00O0O * 9) / 16)), this.ooOO) + this.Oooo0oo;
        }
        return (this.Oooo00O || this.Oooo00o || (i = this.Oooo000) <= 0) ? this.OooOo + this.Oooo0oo : Math.max(this.OooOo, i + this.OooOoOO);
    }

    public float o00Oo0() {
        WeakReference<V> weakReference = this.o00Ooo;
        if (weakReference == null || weakReference.get() == null) {
            return -1.0f;
        }
        return o00Ooo(this.o00Ooo.get().getTop());
    }

    public final float o00Ooo(int i) {
        float f;
        float fOo0o0Oo;
        int i2 = this.OoooOoO;
        if (i > i2 || i2 == oo0o0Oo()) {
            int i3 = this.OoooOoO;
            f = i3 - i;
            fOo0o0Oo = this.o00Oo0 - i3;
        } else {
            int i4 = this.OoooOoO;
            f = i4 - i;
            fOo0o0Oo = i4 - oo0o0Oo();
        }
        return f / fOo0o0Oo;
    }

    public final boolean o00o0O() {
        return o0000O0() && o0000O0O();
    }

    public final void o00oO0O() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(ooOO(), 1.0f);
        this.OoooOO0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.OoooOO0.addUpdateListener(new OooO0OO());
    }

    public final void o00oO0o(@InterfaceC1485da Context context) {
        if (this.OoooO0 == null) {
            return;
        }
        C1851j5 c1851j5 = new C1851j5(this.OoooO0);
        this.OooOoo0 = c1851j5;
        c1851j5.OoooOoo(context);
        ColorStateList colorStateList = this.OooOoo;
        if (colorStateList != null) {
            this.OooOoo0.o00o0O(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.OooOoo0.setTint(typedValue.data);
    }

    public final void o00ooo(View view, int i) {
        if (view == null) {
            return;
        }
        C1864jG.o000O0Oo(view, 524288);
        C1864jG.o000O0Oo(view, 262144);
        C1864jG.o000O0Oo(view, 1048576);
        int i2 = this.o0Oo0oo.get(i, -1);
        if (i2 != -1) {
            C1864jG.o000O0Oo(view, i2);
            this.o0Oo0oo.delete(i);
        }
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float o0O0O00() {
        return this.OoooOo0;
    }

    public final int o0OO00O(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    @PH
    @InterfaceC0711Ka
    public C5203t1 o0Oo0oo() {
        return this.o00oO0O;
    }

    public final void o0OoO0o(View view, int i) {
        int i2;
        C2247o0000OOO.OooO00o oooO00o;
        if (view == null) {
            return;
        }
        o00ooo(view, i);
        if (!this.OooOo00 && this.OooooOO != 6) {
            this.o0Oo0oo.put(i, Oooooo0(view, C1293ak.OooOOO0.Oooo000, 6));
        }
        if (this.Ooooo00 && o0000O0O() && this.OooooOO != 5) {
            o0000OOO(view, C2247o0000OOO.OooO00o.OooOoO, 5);
        }
        int i3 = this.OooooOO;
        if (i3 == 3) {
            i2 = this.OooOo00 ? 4 : 6;
            oooO00o = C2247o0000OOO.OooO00o.OooOoO0;
        } else {
            if (i3 != 4) {
                if (i3 != 6) {
                    return;
                }
                o0000OOO(view, C2247o0000OOO.OooO00o.OooOoO0, 4);
                o0000OOO(view, C2247o0000OOO.OooO00o.OooOo, 3);
                return;
            }
            i2 = this.OooOo00 ? 3 : 6;
            oooO00o = C2247o0000OOO.OooO00o.OooOo;
        }
        o0000OOO(view, oooO00o, i2);
    }

    public final void o0OoOo0() {
        this.OoooOOo = (int) (this.o00Oo0 * (1.0f - this.OoooOo0));
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void o0ooOO0() {
        this.OoooOO0 = null;
    }

    public void o0ooOOo(int i) {
        V v = this.o00Ooo.get();
        if (v == null || this.oo000o.isEmpty()) {
            return;
        }
        float fO00Ooo = o00Ooo(i);
        for (int i2 = 0; i2 < this.oo000o.size(); i2++) {
            this.oo000o.get(i2).OooO0O0(v, fO00Ooo);
        }
    }

    @PH
    @InterfaceC0711Ka
    public View o0ooOoO(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (C1864jG.o0000OOo(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewO0ooOoO = o0ooOoO(viewGroup.getChildAt(i));
                if (viewO0ooOoO != null) {
                    return viewO0ooOoO;
                }
            }
        }
        return null;
    }

    public final InterfaceC2257o0000o oo000o(int i) {
        return new OooO0o(i);
    }

    public int oo0o0Oo() {
        if (this.OooOo00) {
            return this.OoooOOO;
        }
        return Math.max(this.o000oOoO, this.Oooo0OO ? 0 : this.Oooo);
    }

    public final float ooOO() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        if (this.OooOoo0 == null || (weakReference = this.o00Ooo) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        V v = this.o00Ooo.get();
        if (!o00000oo() || (rootWindowInsets = v.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(Ooooooo(this.OooOoo0.OoooO(), rootWindowInsets.getRoundedCorner(0)), Ooooooo(this.OooOoo0.OoooOO0(), rootWindowInsets.getRoundedCorner(1)));
    }

    public BottomSheetBehavior(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.OooOOoo = 0;
        this.OooOo00 = true;
        this.OooOo0 = false;
        this.OooOooO = -1;
        this.OooOooo = -1;
        this.OoooO = new C0373OooOO0o(this, null);
        this.OoooOo0 = 0.5f;
        this.OoooOoo = -1.0f;
        this.OooooO0 = true;
        this.OooooOO = 4;
        this.OooooOo = 4;
        this.o0OoOo0 = 0.1f;
        this.oo000o = new ArrayList<>();
        this.o0ooOOo = -1;
        this.o0Oo0oo = new SparseIntArray();
        this.o0OO00O = new C0370OooO0o0();
        this.OooOoOO = context.getResources().getDimensionPixelSize(C1293ak.OooO0o.oO0Oo);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.o00oOo);
        if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.o0ooOO)) {
            this.OooOoo = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.o0ooOO);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.o00oo0)) {
            this.OoooO0 = C0668Iq.OooO0o0(context, attributeSet, C1293ak.OooO0OO.o000, o0000O).OooOOO0();
        }
        o00oO0o(context);
        o00oO0O();
        this.OoooOoo = typedArrayObtainStyledAttributes.getDimension(C1293ak.OooOOOO.o0oOOo, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.o00oO0)) {
            o000O000(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.o00oO0, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1293ak.OooOOOO.o00oO0O0)) {
            o000(typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.o00oO0O0, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(C1293ak.OooOOOO.o00oOOoO);
        o000OoO((typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.o00oOOoO, -1) : i);
        o0000oo0(typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOOo0, false));
        o0000oO0(typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOo0o, false));
        o0000o(typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOOOO, true));
        o000O00(typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOo0O, false));
        o0000o0O(typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOO, true));
        o000Ooo(typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.o00oOo00, 0));
        o0000oOO(typedArrayObtainStyledAttributes.getFloat(C1293ak.OooOOOO.o00oOOOo, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(C1293ak.OooOOOO.o00oOOO0);
        o0000o0o((typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1293ak.OooOOOO.o00oOOO0, 0) : typedValuePeekValue2.data);
        o000Oo0(typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.o00oOooO, 500));
        this.Oooo00o = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOoOo, false);
        this.Oooo0 = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOoo0, false);
        this.Oooo0O0 = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOooo, false);
        this.Oooo0OO = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oo00O, true);
        this.Oooo0o0 = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOoO0, false);
        this.Oooo0o = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOoO, false);
        this.Oooo0oO = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oOoOO, false);
        this.OoooO00 = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.o00oo0O0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.OooOo0O = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
