package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.ninja.engine.A9;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.C0447Ag;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2136mk;
import com.ninja.engine.C2517o00oO00O;
import com.ninja.engine.C3284oO0O0oO;
import com.ninja.engine.C3348oO0OooO0;
import com.ninja.engine.C3528oOO0oOO;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C5342vG;
import com.ninja.engine.C5360vb;
import com.ninja.engine.InterfaceC0567Fb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2615o0O00Ooo;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4054oo000OO;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.InterfaceC5453x9;
import com.ninja.engine.InterfaceC5519y9;
import com.ninja.engine.PH;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC5453x9, InterfaceC5519y9 {
    public static final int Oooo = 1;
    public static final String Oooo0o = "CoordinatorLayout";
    public static final String Oooo0oO;
    public static final int Oooo0oo = 0;
    public static final int OoooO = 1;
    public static final ThreadLocal<Map<String, Constructor<OooO0OO>>> OoooO0;
    public static final Class<?>[] OoooO00;
    public static final int OoooO0O = 0;
    public static final int OoooOO0 = 2;
    public static final C0447Ag.OooO00o<Rect> OoooOOO;
    public static final Comparator<View> o000oOoO;
    public final List<View> OooOOoo;
    public final int[] OooOo;
    public final List<View> OooOo0;
    public final C3528oOO0oOO<View> OooOo00;
    public final List<View> OooOo0O;
    public Paint OooOo0o;
    public boolean OooOoO;
    public final int[] OooOoO0;
    public boolean OooOoOO;
    public View OooOoo;
    public int[] OooOoo0;
    public View OooOooO;
    public ViewTreeObserverOnPreDrawListenerC0224OooO0oo OooOooo;
    public Drawable Oooo0;
    public boolean Oooo000;
    public C2109mJ Oooo00O;
    public boolean Oooo00o;
    public ViewGroup.OnHierarchyChangeListener Oooo0O0;
    public InterfaceC0567Fb Oooo0OO;
    public final A9 Oooo0o0;

    public static class OooO extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooO> CREATOR = new OooO00o();
        public SparseArray<Parcelable> OooOo0;

        public static class OooO00o implements Parcelable.ClassLoaderCreator<OooO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO createFromParcel(Parcel parcel) {
                return new OooO(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new OooO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooO[] newArray(int i) {
                return new OooO[i];
            }
        }

        public OooO(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i = parcel.readInt();
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.OooOo0 = new SparseArray<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.OooOo0.append(iArr[i2], parcelableArray[i2]);
            }
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.OooOo0;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.OooOo0.keyAt(i2);
                parcelableArr[i2] = this.OooOo0.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }

        public OooO(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public class OooO00o implements InterfaceC0567Fb {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
            return CoordinatorLayout.this.Ooooo00(c2109mJ);
        }
    }

    public interface OooO0O0 {
        @InterfaceC1485da
        OooO0OO getBehavior();
    }

    public static abstract class OooO0OO<V extends View> {
        public OooO0OO() {
        }

        @InterfaceC0711Ka
        public static Object OooOO0o(@InterfaceC1485da View view) {
            return ((C0223OooO0oO) view.getLayoutParams()).OooOOo;
        }

        public static void Oooo0o(@InterfaceC1485da View view, @InterfaceC0711Ka Object obj) {
            ((C0223OooO0oO) view.getLayoutParams()).OooOOo = obj;
        }

        public boolean OooO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da Rect rect) {
            return false;
        }

        public boolean OooO0oo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v) {
            return OooOO0O(coordinatorLayout, v) > 0.0f;
        }

        @InterfaceC3158oO0000O
        public int OooOO0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v) {
            return C1864jG.OooOoO0;
        }

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public float OooOO0O(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v) {
            return 0.0f;
        }

        public boolean OooOOO0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view) {
            return false;
        }

        public void OooOOOO(@InterfaceC1485da C0223OooO0oO c0223OooO0oO) {
        }

        public boolean OooOOOo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view) {
            return false;
        }

        public void OooOOo() {
        }

        public void OooOOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view) {
        }

        public boolean OooOOoo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
            return false;
        }

        @Deprecated
        public void OooOo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr) {
        }

        public boolean OooOo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i, int i2, int i3, int i4) {
            return false;
        }

        public boolean OooOo00(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, int i) {
            return false;
        }

        public boolean OooOo0O(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, float f, float f2, boolean z) {
            return false;
        }

        public boolean OooOo0o(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, float f, float f2) {
            return false;
        }

        @Deprecated
        public void OooOoO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        }

        public void OooOoO0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr, int i3) {
            if (i3 == 0) {
                OooOo(coordinatorLayout, v, view, i, i2, iArr);
            }
        }

        @Deprecated
        public void OooOoOO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                OooOoO(coordinatorLayout, v, view, i, i2, i3, i4);
            }
        }

        @Deprecated
        public void OooOoo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i) {
        }

        public void OooOoo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5, @InterfaceC1485da int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
            OooOoOO(coordinatorLayout, v, view, i, i2, i3, i4, i5);
        }

        public void OooOooO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
            if (i2 == 0) {
                OooOoo(coordinatorLayout, v, view, view2, i);
            }
        }

        public boolean OooOooo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da Rect rect, boolean z) {
            return false;
        }

        public boolean Oooo0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
            if (i2 == 0) {
                return Oooo00o(coordinatorLayout, v, view, view2, i);
            }
            return false;
        }

        public void Oooo000(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da Parcelable parcelable) {
        }

        @InterfaceC0711Ka
        public Parcelable Oooo00O(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean Oooo00o(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, @InterfaceC1485da View view2, int i) {
            return false;
        }

        @Deprecated
        public void Oooo0O0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view) {
        }

        public void Oooo0OO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da View view, int i) {
            if (i == 0) {
                Oooo0O0(coordinatorLayout, v, view);
            }
        }

        public boolean Oooo0o0(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da MotionEvent motionEvent) {
            return false;
        }

        public OooO0OO(Context context, AttributeSet attributeSet) {
        }

        @InterfaceC1485da
        public C2109mJ OooOOO(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da V v, @InterfaceC1485da C2109mJ c2109mJ) {
            return c2109mJ;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$OooO0Oo, reason: case insensitive filesystem */
    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface InterfaceC0221OooO0Oo {
        Class<? extends OooO0OO> value();
    }

    public class OooO0o implements ViewGroup.OnHierarchyChangeListener {
        public OooO0o() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.Oooo0O0;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.Oooo0o(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.Oooo0O0;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0222OooO0o0 {
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$OooO0oO, reason: case insensitive filesystem */
    public static class C0223OooO0oO extends ViewGroup.MarginLayoutParams {
        public int OooO;
        public OooO0OO OooO00o;
        public boolean OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public int OooO0oo;
        public int OooOO0;
        public View OooOO0O;
        public View OooOO0o;
        public boolean OooOOO;
        public boolean OooOOO0;
        public boolean OooOOOO;
        public boolean OooOOOo;
        public Object OooOOo;
        public final Rect OooOOo0;

        public C0223OooO0oO(int i, int i2) {
            super(i, i2);
            this.OooO0O0 = false;
            this.OooO0OO = 0;
            this.OooO0Oo = 0;
            this.OooO0o0 = -1;
            this.OooO0o = -1;
            this.OooO0oO = 0;
            this.OooO0oo = 0;
            this.OooOOo0 = new Rect();
        }

        public void OooO() {
            this.OooOO0o = null;
            this.OooOO0O = null;
        }

        public boolean OooO00o() {
            return this.OooOO0O == null && this.OooO0o != -1;
        }

        public boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, View view2) {
            OooO0OO oooO0OO;
            return view2 == this.OooOO0o || OooOo0(view2, C1864jG.Ooooo0o(coordinatorLayout)) || ((oooO0OO = this.OooO00o) != null && oooO0OO.OooOOO0(coordinatorLayout, view, view2));
        }

        public boolean OooO0OO() {
            if (this.OooO00o == null) {
                this.OooOOO0 = false;
            }
            return this.OooOOO0;
        }

        public View OooO0Oo(CoordinatorLayout coordinatorLayout, View view) {
            if (this.OooO0o == -1) {
                this.OooOO0o = null;
                this.OooOO0O = null;
                return null;
            }
            if (this.OooOO0O == null || !OooOo0O(view, coordinatorLayout)) {
                OooOOOO(view, coordinatorLayout);
            }
            return this.OooOO0O;
        }

        @InterfaceC0711Ka
        public OooO0OO OooO0o() {
            return this.OooO00o;
        }

        @InterfaceC4558ooOOOoO
        public int OooO0o0() {
            return this.OooO0o;
        }

        public boolean OooO0oO() {
            return this.OooOOOo;
        }

        public Rect OooO0oo() {
            return this.OooOOo0;
        }

        public boolean OooOO0(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.OooOOO0;
            if (z) {
                return true;
            }
            OooO0OO oooO0OO = this.OooO00o;
            boolean zOooO0oo = (oooO0OO != null ? oooO0OO.OooO0oo(coordinatorLayout, view) : false) | z;
            this.OooOOO0 = zOooO0oo;
            return zOooO0oo;
        }

        public boolean OooOO0O(int i) {
            if (i == 0) {
                return this.OooOOO;
            }
            if (i != 1) {
                return false;
            }
            return this.OooOOOO;
        }

        public void OooOO0o() {
            this.OooOOOo = false;
        }

        public void OooOOO() {
            this.OooOOO0 = false;
        }

        public void OooOOO0(int i) {
            OooOo00(i, false);
        }

        public final void OooOOOO(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.OooO0o);
            this.OooOO0O = viewFindViewById;
            if (viewFindViewById != null) {
                if (viewFindViewById != coordinatorLayout) {
                    for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                viewFindViewById = parent;
                            }
                        } else if (!coordinatorLayout.isInEditMode()) {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.OooOO0o = viewFindViewById;
                    return;
                }
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (!coordinatorLayout.isInEditMode()) {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.OooO0o) + " to anchor view " + view);
            }
            this.OooOO0o = null;
            this.OooOO0O = null;
        }

        public void OooOOOo(@InterfaceC4558ooOOOoO int i) {
            OooO();
            this.OooO0o = i;
        }

        public void OooOOo(boolean z) {
            this.OooOOOo = z;
        }

        public void OooOOo0(@InterfaceC0711Ka OooO0OO oooO0OO) {
            OooO0OO oooO0OO2 = this.OooO00o;
            if (oooO0OO2 != oooO0OO) {
                if (oooO0OO2 != null) {
                    oooO0OO2.OooOOo();
                }
                this.OooO00o = oooO0OO;
                this.OooOOo = null;
                this.OooO0O0 = true;
                if (oooO0OO != null) {
                    oooO0OO.OooOOOO(this);
                }
            }
        }

        public void OooOOoo(Rect rect) {
            this.OooOOo0.set(rect);
        }

        public final boolean OooOo0(View view, int i) {
            int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(((C0223OooO0oO) view.getLayoutParams()).OooO0oO, i);
            return iOooO0Oo != 0 && (C4373oo0oo0oo.OooO0Oo(this.OooO0oo, i) & iOooO0Oo) == iOooO0Oo;
        }

        public void OooOo00(int i, boolean z) {
            if (i == 0) {
                this.OooOOO = z;
            } else {
                if (i != 1) {
                    return;
                }
                this.OooOOOO = z;
            }
        }

        public final boolean OooOo0O(View view, CoordinatorLayout coordinatorLayout) {
            if (this.OooOO0O.getId() != this.OooO0o) {
                return false;
            }
            View view2 = this.OooOO0O;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.OooOO0o = null;
                    this.OooOO0O = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.OooOO0o = view2;
            return true;
        }

        public C0223OooO0oO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO0O0 = false;
            this.OooO0OO = 0;
            this.OooO0Oo = 0;
            this.OooO0o0 = -1;
            this.OooO0o = -1;
            this.OooO0oO = 0;
            this.OooO0oo = 0;
            this.OooOOo0 = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2136mk.OooOO0.OooOO0);
            this.OooO0OO = typedArrayObtainStyledAttributes.getInteger(C2136mk.OooOO0.OooOO0O, 0);
            this.OooO0o = typedArrayObtainStyledAttributes.getResourceId(C2136mk.OooOO0.OooOO0o, -1);
            this.OooO0Oo = typedArrayObtainStyledAttributes.getInteger(C2136mk.OooOO0.OooOOO0, 0);
            this.OooO0o0 = typedArrayObtainStyledAttributes.getInteger(C2136mk.OooOO0.OooOOo0, -1);
            this.OooO0oO = typedArrayObtainStyledAttributes.getInt(C2136mk.OooOO0.OooOOOo, 0);
            this.OooO0oo = typedArrayObtainStyledAttributes.getInt(C2136mk.OooOO0.OooOOOO, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C2136mk.OooOO0.OooOOO);
            this.OooO0O0 = zHasValue;
            if (zHasValue) {
                this.OooO00o = CoordinatorLayout.Oooo(context, attributeSet, typedArrayObtainStyledAttributes.getString(C2136mk.OooOO0.OooOOO));
            }
            typedArrayObtainStyledAttributes.recycle();
            OooO0OO oooO0OO = this.OooO00o;
            if (oooO0OO != null) {
                oooO0OO.OooOOOO(this);
            }
        }

        public C0223OooO0oO(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO0O0 = false;
            this.OooO0OO = 0;
            this.OooO0Oo = 0;
            this.OooO0o0 = -1;
            this.OooO0o = -1;
            this.OooO0oO = 0;
            this.OooO0oo = 0;
            this.OooOOo0 = new Rect();
        }

        public C0223OooO0oO(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.OooO0O0 = false;
            this.OooO0OO = 0;
            this.OooO0Oo = 0;
            this.OooO0o0 = -1;
            this.OooO0o = -1;
            this.OooO0oO = 0;
            this.OooO0oo = 0;
            this.OooOOo0 = new Rect();
        }

        public C0223OooO0oO(C0223OooO0oO c0223OooO0oO) {
            super((ViewGroup.MarginLayoutParams) c0223OooO0oO);
            this.OooO0O0 = false;
            this.OooO0OO = 0;
            this.OooO0Oo = 0;
            this.OooO0o0 = -1;
            this.OooO0o = -1;
            this.OooO0oO = 0;
            this.OooO0oo = 0;
            this.OooOOo0 = new Rect();
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$OooO0oo, reason: case insensitive filesystem */
    public class ViewTreeObserverOnPreDrawListenerC0224OooO0oo implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC0224OooO0oo() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.Oooo0o(0);
            return true;
        }
    }

    public static class OooOO0 implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fO00000O = C1864jG.o00000O(view);
            float fO00000O2 = C1864jG.o00000O(view2);
            if (fO00000O > fO00000O2) {
                return -1;
            }
            return fO00000O < fO00000O2 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        Oooo0oO = r0 != null ? r0.getName() : null;
        o000oOoO = new OooOO0();
        OoooO00 = new Class[]{Context.class, AttributeSet.class};
        OoooO0 = new ThreadLocal<>();
        OoooOOO = new C0447Ag.OooO0OO(12);
    }

    public CoordinatorLayout(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @InterfaceC1485da
    public static Rect OooO0o0() {
        Rect rectOooO0O0 = OoooOOO.OooO0O0();
        return rectOooO0O0 == null ? new Rect() : rectOooO0O0;
    }

    private static int OooO0oO(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        return i > i3 ? i3 : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OooO0OO Oooo(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = Oooo0oO;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<OooO0OO>>> threadLocal = OoooO0;
            Map<String, Constructor<OooO0OO>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<OooO0OO> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(OoooO00);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    public static void OoooO(@InterfaceC1485da Rect rect) {
        rect.setEmpty();
        OoooOOO.OooO00o(rect);
    }

    public static int OoooOOO(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    public static int OoooOOo(int i) {
        if ((i & 7) == 0) {
            i |= C4373oo0oo0oo.OooO0O0;
        }
        return (i & C2517o00oO00O.OooOOOO) == 0 ? i | 48 : i;
    }

    public static int OoooOo0(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    @Override // com.ninja.engine.InterfaceC5519y9
    public void OooO(@InterfaceC1485da View view, int i, int i2, int i3, int i4, int i5, @InterfaceC1485da int[] iArr) {
        OooO0OO oooO0OOOooO0o;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) childAt.getLayoutParams();
                if (c0223OooO0oO.OooOO0O(i5) && (oooO0OOOooO0o = c0223OooO0oO.OooO0o()) != null) {
                    int[] iArr2 = this.OooOo;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    oooO0OOOooO0o.OooOoo0(this, childAt, view, i, i2, i3, i4, i5, iArr2);
                    int[] iArr3 = this.OooOo;
                    iMax = i3 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i4 > 0 ? Math.max(iMax2, this.OooOo[1]) : Math.min(iMax2, this.OooOo[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            Oooo0o(1);
        }
    }

    public void OooO0o() {
        if (this.OooOoOO) {
            if (this.OooOooo == null) {
                this.OooOooo = new ViewTreeObserverOnPreDrawListenerC0224OooO0oo();
            }
            getViewTreeObserver().addOnPreDrawListener(this.OooOooo);
        }
        this.Oooo000 = true;
    }

    public final void OooO0oo(C0223OooO0oO c0223OooO0oO, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    public final C2109mJ OooOO0(C2109mJ c2109mJ) {
        OooO0OO oooO0OOOooO0o;
        if (c2109mJ.OooOoOO()) {
            return c2109mJ;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (C1864jG.OoooOOO(childAt) && (oooO0OOOooO0o = ((C0223OooO0oO) childAt.getLayoutParams()).OooO0o()) != null) {
                c2109mJ = oooO0OOOooO0o.OooOOO(this, childAt, c2109mJ);
                if (c2109mJ.OooOoOO()) {
                    break;
                }
            }
        }
        return c2109mJ;
    }

    public void OooOO0O(@InterfaceC1485da View view) {
        List listOooO0oO = this.OooOo00.OooO0oO(view);
        if (listOooO0oO == null || listOooO0oO.isEmpty()) {
            return;
        }
        for (int i = 0; i < listOooO0oO.size(); i++) {
            View view2 = (View) listOooO0oO.get(i);
            OooO0OO oooO0OOOooO0o = ((C0223OooO0oO) view2.getLayoutParams()).OooO0o();
            if (oooO0OOOooO0o != null) {
                oooO0OOOooO0o.OooOOOo(this, view2, view);
            }
        }
    }

    public boolean OooOO0o(@InterfaceC1485da View view, @InterfaceC1485da View view2) {
        boolean z = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect rectOooO0o0 = OooO0o0();
        OooOOo0(view, view.getParent() != this, rectOooO0o0);
        Rect rectOooO0o1 = OooO0o0();
        OooOOo0(view2, view2.getParent() != this, rectOooO0o1);
        try {
            if (rectOooO0o0.left <= rectOooO0o1.right && rectOooO0o0.top <= rectOooO0o1.bottom && rectOooO0o0.right >= rectOooO0o1.left && rectOooO0o0.bottom >= rectOooO0o1.top) {
                z = true;
            }
            return z;
        } finally {
            OoooO(rectOooO0o0);
            OoooO(rectOooO0o1);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOO, reason: merged with bridge method [inline-methods] */
    public C0223OooO0oO generateDefaultLayoutParams() {
        return new C0223OooO0oO(-2, -2);
    }

    public void OooOOO0() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (Oooo000(getChildAt(i))) {
                z = true;
                break;
            }
        }
        if (z != this.Oooo000) {
            if (z) {
                OooO0o();
            } else {
                OoooOO0();
            }
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOOO, reason: merged with bridge method [inline-methods] */
    public C0223OooO0oO generateLayoutParams(AttributeSet attributeSet) {
        return new C0223OooO0oO(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public C0223OooO0oO generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0223OooO0oO) {
            return new C0223OooO0oO((C0223OooO0oO) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0223OooO0oO((ViewGroup.MarginLayoutParams) layoutParams) : new C0223OooO0oO(layoutParams);
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOOo(View view, int i, int i2, int i3, int i4, int i5) {
        OooO(view, i, i2, i3, i4, 0, this.OooOoO0);
    }

    public void OooOOo0(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            OooOoO0(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public boolean OooOOoo(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) childAt.getLayoutParams();
                OooO0OO oooO0OOOooO0o = c0223OooO0oO.OooO0o();
                if (oooO0OOOooO0o != null) {
                    boolean zOooo0 = oooO0OOOooO0o.Oooo0(this, childAt, view, view2, i, i2);
                    z |= zOooo0;
                    c0223OooO0oO.OooOo00(i2, zOooo0);
                } else {
                    c0223OooO0oO.OooOo00(i2, false);
                }
            }
        }
        return z;
    }

    @InterfaceC1485da
    public List<View> OooOo(@InterfaceC1485da View view) {
        List listOooO0oO = this.OooOo00.OooO0oO(view);
        this.OooOo0O.clear();
        if (listOooO0oO != null) {
            this.OooOo0O.addAll(listOooO0oO);
        }
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo0(View view, int i) {
        this.Oooo0o0.OooO0o0(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) childAt.getLayoutParams();
            if (c0223OooO0oO.OooOO0O(i)) {
                OooO0OO oooO0OOOooO0o = c0223OooO0oO.OooO0o();
                if (oooO0OOOooO0o != null) {
                    oooO0OOOooO0o.Oooo0OO(this, childAt, view, i);
                }
                c0223OooO0oO.OooOOO0(i);
                c0223OooO0oO.OooOO0o();
            }
        }
        this.OooOooO = null;
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo00(View view, View view2, int i, int i2) {
        OooO0OO oooO0OOOooO0o;
        this.Oooo0o0.OooO0OO(view, view2, i, i2);
        this.OooOooO = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) childAt.getLayoutParams();
            if (c0223OooO0oO.OooOO0O(i2) && (oooO0OOOooO0o = c0223OooO0oO.OooO0o()) != null) {
                oooO0OOOooO0o.OooOooO(this, childAt, view, view2, i, i2);
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC5453x9
    public void OooOo0O(View view, int i, int i2, int[] iArr, int i3) {
        OooO0OO oooO0OOOooO0o;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) childAt.getLayoutParams();
                if (c0223OooO0oO.OooOO0O(i3) && (oooO0OOOooO0o = c0223OooO0oO.OooO0o()) != null) {
                    int[] iArr2 = this.OooOo;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    oooO0OOOooO0o.OooOoO0(this, childAt, view, i, i2, iArr2, i3);
                    int[] iArr3 = this.OooOo;
                    iMax = i > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.OooOo;
                    iMax2 = i2 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            Oooo0o(1);
        }
    }

    @InterfaceC1485da
    public List<View> OooOo0o(@InterfaceC1485da View view) {
        List<View> listOooO0oo = this.OooOo00.OooO0oo(view);
        this.OooOo0O.clear();
        if (listOooO0oo != null) {
            this.OooOo0O.addAll(listOooO0oo);
        }
        return this.OooOo0O;
    }

    public void OooOoO(View view, int i, Rect rect, Rect rect2) {
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        OooOoOO(view, i, rect, rect2, c0223OooO0oO, measuredWidth, measuredHeight);
        OooO0oo(c0223OooO0oO, rect2, measuredWidth, measuredHeight);
    }

    public void OooOoO0(View view, Rect rect) {
        C5342vG.OooO00o(this, view, rect);
    }

    public final void OooOoOO(View view, int i, Rect rect, Rect rect2, C0223OooO0oO c0223OooO0oO, int i2, int i3) {
        int iWidth;
        int iHeight;
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(OoooOOO(c0223OooO0oO.OooO0OO), i);
        int iOooO0Oo2 = C4373oo0oo0oo.OooO0Oo(OoooOOo(c0223OooO0oO.OooO0Oo), i);
        int i4 = iOooO0Oo & 7;
        int i5 = iOooO0Oo & C2517o00oO00O.OooOOOO;
        int i6 = iOooO0Oo2 & 7;
        int i7 = iOooO0Oo2 & C2517o00oO00O.OooOOOO;
        if (i6 != 1) {
            iWidth = i6 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i7 != 16) {
            iHeight = i7 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i4 == 1) {
            iWidth -= i2 / 2;
        } else if (i4 != 5) {
            iWidth -= i2;
        }
        if (i5 == 16) {
            iHeight -= i3 / 2;
        } else if (i5 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    public void OooOoo(View view, Rect rect) {
        rect.set(((C0223OooO0oO) view.getLayoutParams()).OooO0oo());
    }

    public final int OooOoo0(int i) {
        int[] iArr = this.OooOoo0;
        if (iArr == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Keyline index ");
        sb2.append(i);
        sb2.append(" out of range for ");
        sb2.append(this);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0223OooO0oO OooOooO(View view) {
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        if (!c0223OooO0oO.OooO0O0) {
            if (view instanceof OooO0O0) {
                c0223OooO0oO.OooOOo0(((OooO0O0) view).getBehavior());
            } else {
                InterfaceC0221OooO0Oo interfaceC0221OooO0Oo = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    interfaceC0221OooO0Oo = (InterfaceC0221OooO0Oo) superclass.getAnnotation(InterfaceC0221OooO0Oo.class);
                    if (interfaceC0221OooO0Oo != null) {
                        break;
                    }
                }
                if (interfaceC0221OooO0Oo != null) {
                    try {
                        c0223OooO0oO.OooOOo0(interfaceC0221OooO0Oo.value().getDeclaredConstructor(null).newInstance(null));
                    } catch (Exception unused) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Default behavior class ");
                        sb.append(interfaceC0221OooO0Oo.value().getName());
                        sb.append(" could not be instantiated. Did you forget a default constructor?");
                    }
                }
            }
            c0223OooO0oO.OooO0O0 = true;
        }
        return c0223OooO0oO;
    }

    public final void OooOooo(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = o000oOoO;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    public final void Oooo0(View view, View view2, int i) {
        Rect rectOooO0o0 = OooO0o0();
        Rect rectOooO0o1 = OooO0o0();
        try {
            OooOoO0(view2, rectOooO0o0);
            OooOoO(view, i, rectOooO0o0, rectOooO0o1);
            view.layout(rectOooO0o1.left, rectOooO0o1.top, rectOooO0o1.right, rectOooO0o1.bottom);
        } finally {
            OoooO(rectOooO0o0);
            OoooO(rectOooO0o1);
        }
    }

    public final boolean Oooo000(View view) {
        return this.OooOo00.OooOO0(view);
    }

    public boolean Oooo00O(@InterfaceC1485da View view, int i, int i2) {
        Rect rectOooO0o0 = OooO0o0();
        OooOoO0(view, rectOooO0o0);
        try {
            return rectOooO0o0.contains(i, i2);
        } finally {
            OoooO(rectOooO0o0);
        }
    }

    public final void Oooo00o(View view, int i) {
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        Rect rectOooO0o0 = OooO0o0();
        rectOooO0o0.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).bottomMargin);
        if (this.Oooo00O != null && C1864jG.OoooOOO(this) && !C1864jG.OoooOOO(view)) {
            rectOooO0o0.left += this.Oooo00O.OooOOOo();
            rectOooO0o0.top += this.Oooo00O.OooOOo();
            rectOooO0o0.right -= this.Oooo00O.OooOOo0();
            rectOooO0o0.bottom -= this.Oooo00O.OooOOOO();
        }
        Rect rectOooO0o1 = OooO0o0();
        C4373oo0oo0oo.OooO0O0(OoooOOo(c0223OooO0oO.OooO0OO), view.getMeasuredWidth(), view.getMeasuredHeight(), rectOooO0o0, rectOooO0o1, i);
        view.layout(rectOooO0o1.left, rectOooO0o1.top, rectOooO0o1.right, rectOooO0o1.bottom);
        OoooO(rectOooO0o0);
        OoooO(rectOooO0o1);
    }

    public final void Oooo0O0(View view, int i, int i2) {
        int i3;
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(OoooOo0(c0223OooO0oO.OooO0OO), i2);
        int i4 = iOooO0Oo & 7;
        int i5 = iOooO0Oo & C2517o00oO00O.OooOOOO;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int iOooOoo0 = OooOoo0(i) - measuredWidth;
        if (i4 == 1) {
            iOooOoo0 += measuredWidth / 2;
        } else if (i4 == 5) {
            iOooOoo0 += measuredWidth;
        }
        if (i5 != 16) {
            i3 = i5 != 80 ? 0 : measuredHeight;
        } else {
            i3 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO).leftMargin, Math.min(iOooOoo0, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO).topMargin, Math.min(i3, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    public final void Oooo0OO(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int i3;
        int i4;
        int height;
        int i5;
        int i6;
        int i7;
        if (C1864jG.o0000OO(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
            OooO0OO oooO0OOOooO0o = c0223OooO0oO.OooO0o();
            Rect rectOooO0o0 = OooO0o0();
            Rect rectOooO0o1 = OooO0o0();
            rectOooO0o1.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (oooO0OOOooO0o == null || !oooO0OOOooO0o.OooO(this, view, rectOooO0o0)) {
                rectOooO0o0.set(rectOooO0o1);
            } else if (!rectOooO0o1.contains(rectOooO0o0)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectOooO0o0.toShortString() + " | Bounds:" + rectOooO0o1.toShortString());
            }
            OoooO(rectOooO0o1);
            if (rectOooO0o0.isEmpty()) {
                OoooO(rectOooO0o0);
                return;
            }
            int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(c0223OooO0oO.OooO0oo, i);
            boolean z3 = true;
            if ((iOooO0Oo & 48) != 48 || (i6 = (rectOooO0o0.top - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).topMargin) - c0223OooO0oO.OooOO0) >= (i7 = rect.top)) {
                z = false;
            } else {
                OoooOoo(view, i7 - i6);
                z = true;
            }
            if ((iOooO0Oo & 80) == 80 && (height = ((getHeight() - rectOooO0o0.bottom) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).bottomMargin) + c0223OooO0oO.OooOO0) < (i5 = rect.bottom)) {
                OoooOoo(view, height - i5);
                z = true;
            }
            if (!z) {
                OoooOoo(view, 0);
            }
            if ((iOooO0Oo & 3) != 3 || (i3 = (rectOooO0o0.left - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).leftMargin) - c0223OooO0oO.OooO) >= (i4 = rect.left)) {
                z2 = false;
            } else {
                OoooOoO(view, i4 - i3);
                z2 = true;
            }
            if ((iOooO0Oo & 5) != 5 || (width = ((getWidth() - rectOooO0o0.right) - ((ViewGroup.MarginLayoutParams) c0223OooO0oO).rightMargin) + c0223OooO0oO.OooO) >= (i2 = rect.right)) {
                z3 = z2;
            } else {
                OoooOoO(view, width - i2);
            }
            if (!z3) {
                OoooOoO(view, 0);
            }
            OoooO(rectOooO0o0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    public final void Oooo0o(int i) {
        int i2;
        OooO0OO oooO0OOOooO0o;
        boolean zOooOOOo;
        int iOoooo0o = C1864jG.Ooooo0o(this);
        int size = this.OooOOoo.size();
        Rect rectOooO0o0 = OooO0o0();
        Rect rectOooO0o1 = OooO0o0();
        Rect rectOooO0o2 = OooO0o0();
        for (int i3 = 0; i3 < size; i3++) {
            View view = this.OooOOoo.get(i3);
            C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (c0223OooO0oO.OooOO0o == this.OooOOoo.get(i4)) {
                        Oooo0o0(view, iOoooo0o);
                    }
                }
                OooOOo0(view, true, rectOooO0o1);
                if (c0223OooO0oO.OooO0oO != 0 && !rectOooO0o1.isEmpty()) {
                    int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(c0223OooO0oO.OooO0oO, iOoooo0o);
                    int i5 = iOooO0Oo & C2517o00oO00O.OooOOOO;
                    if (i5 == 48) {
                        rectOooO0o0.top = Math.max(rectOooO0o0.top, rectOooO0o1.bottom);
                    } else if (i5 == 80) {
                        rectOooO0o0.bottom = Math.max(rectOooO0o0.bottom, getHeight() - rectOooO0o1.top);
                    }
                    int i6 = iOooO0Oo & 7;
                    if (i6 == 3) {
                        rectOooO0o0.left = Math.max(rectOooO0o0.left, rectOooO0o1.right);
                    } else if (i6 == 5) {
                        rectOooO0o0.right = Math.max(rectOooO0o0.right, getWidth() - rectOooO0o1.left);
                    }
                }
                if (c0223OooO0oO.OooO0oo != 0 && view.getVisibility() == 0) {
                    Oooo0OO(view, rectOooO0o0, iOoooo0o);
                }
                if (i != 2) {
                    OooOoo(view, rectOooO0o2);
                    if (!rectOooO0o2.equals(rectOooO0o1)) {
                        OoooO0O(view, rectOooO0o1);
                        for (i2 = i3 + 1; i2 < size; i2++) {
                            View view2 = this.OooOOoo.get(i2);
                            C0223OooO0oO c0223OooO0oO2 = (C0223OooO0oO) view2.getLayoutParams();
                            oooO0OOOooO0o = c0223OooO0oO2.OooO0o();
                            if (oooO0OOOooO0o == null && oooO0OOOooO0o.OooOOO0(this, view2, view)) {
                                if (i == 0 && c0223OooO0oO2.OooO0oO()) {
                                    c0223OooO0oO2.OooOO0o();
                                } else {
                                    if (i != 2) {
                                        zOooOOOo = oooO0OOOooO0o.OooOOOo(this, view2, view);
                                    } else {
                                        oooO0OOOooO0o.OooOOo0(this, view2, view);
                                        zOooOOOo = true;
                                    }
                                    if (i == 1) {
                                        c0223OooO0oO2.OooOOo(zOooOOOo);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i2 < size) {
                        View view3 = this.OooOOoo.get(i2);
                        C0223OooO0oO c0223OooO0oO3 = (C0223OooO0oO) view3.getLayoutParams();
                        oooO0OOOooO0o = c0223OooO0oO3.OooO0o();
                        if (oooO0OOOooO0o == null) {
                        }
                    }
                }
            }
        }
        OoooO(rectOooO0o0);
        OoooO(rectOooO0o1);
        OoooO(rectOooO0o2);
    }

    public void Oooo0o0(View view, int i) {
        OooO0OO oooO0OOOooO0o;
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        if (c0223OooO0oO.OooOO0O != null) {
            Rect rectOooO0o0 = OooO0o0();
            Rect rectOooO0o1 = OooO0o0();
            Rect rectOooO0o2 = OooO0o0();
            OooOoO0(c0223OooO0oO.OooOO0O, rectOooO0o0);
            OooOOo0(view, false, rectOooO0o1);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            OooOoOO(view, i, rectOooO0o0, rectOooO0o2, c0223OooO0oO, measuredWidth, measuredHeight);
            boolean z = (rectOooO0o2.left == rectOooO0o1.left && rectOooO0o2.top == rectOooO0o1.top) ? false : true;
            OooO0oo(c0223OooO0oO, rectOooO0o2, measuredWidth, measuredHeight);
            int i2 = rectOooO0o2.left - rectOooO0o1.left;
            int i3 = rectOooO0o2.top - rectOooO0o1.top;
            if (i2 != 0) {
                C1864jG.o0000oO0(view, i2);
            }
            if (i3 != 0) {
                C1864jG.o0000oOO(view, i3);
            }
            if (z && (oooO0OOOooO0o = c0223OooO0oO.OooO0o()) != null) {
                oooO0OOOooO0o.OooOOOo(this, view, c0223OooO0oO.OooOO0O);
            }
            OoooO(rectOooO0o0);
            OoooO(rectOooO0o1);
            OoooO(rectOooO0o2);
        }
    }

    public void Oooo0oO(@InterfaceC1485da View view, int i) {
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        if (c0223OooO0oO.OooO00o()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = c0223OooO0oO.OooOO0O;
        if (view2 != null) {
            Oooo0(view, view2, i);
            return;
        }
        int i2 = c0223OooO0oO.OooO0o0;
        if (i2 >= 0) {
            Oooo0O0(view, i2, i);
        } else {
            Oooo00o(view, i);
        }
    }

    public void Oooo0oo(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    public final void OoooO0() {
        this.OooOOoo.clear();
        this.OooOo00.OooO0OO();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0223OooO0oO c0223OooO0oOOooOooO = OooOooO(childAt);
            c0223OooO0oOOooOooO.OooO0Oo(this, childAt);
            this.OooOo00.OooO0O0(childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (c0223OooO0oOOooOooO.OooO0O0(this, childAt, childAt2)) {
                        if (!this.OooOo00.OooO0Oo(childAt2)) {
                            this.OooOo00.OooO0O0(childAt2);
                        }
                        this.OooOo00.OooO00o(childAt2, childAt);
                    }
                }
            }
        }
        this.OooOOoo.addAll(this.OooOo00.OooO());
        Collections.reverse(this.OooOOoo);
    }

    public final boolean OoooO00(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.OooOo0;
        OooOooo(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zOooOOoo = false;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
            OooO0OO oooO0OOOooO0o = c0223OooO0oO.OooO0o();
            if (!(zOooOOoo || z) || actionMasked == 0) {
                if (!zOooOOoo && oooO0OOOooO0o != null) {
                    if (i == 0) {
                        zOooOOoo = oooO0OOOooO0o.OooOOoo(this, view, motionEvent);
                    } else if (i == 1) {
                        zOooOOoo = oooO0OOOooO0o.Oooo0o0(this, view, motionEvent);
                    }
                    if (zOooOOoo) {
                        this.OooOoo = view;
                    }
                }
                boolean zOooO0OO = c0223OooO0oO.OooO0OO();
                boolean zOooOO0 = c0223OooO0oO.OooOO0(this, view);
                z = zOooOO0 && !zOooO0OO;
                if (zOooOO0 && !z) {
                    break;
                }
            } else if (oooO0OOOooO0o != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    oooO0OOOooO0o.OooOOoo(this, view, motionEventObtain);
                } else if (i == 1) {
                    oooO0OOOooO0o.Oooo0o0(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zOooOOoo;
    }

    public void OoooO0O(View view, Rect rect) {
        ((C0223OooO0oO) view.getLayoutParams()).OooOOoo(rect);
    }

    public void OoooOO0() {
        if (this.OooOoOO && this.OooOooo != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.OooOooo);
        }
        this.Oooo000 = false;
    }

    public final void OoooOoO(View view, int i) {
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        int i2 = c0223OooO0oO.OooO;
        if (i2 != i) {
            C1864jG.o0000oO0(view, i - i2);
            c0223OooO0oO.OooO = i;
        }
    }

    public final void OoooOoo(View view, int i) {
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        int i2 = c0223OooO0oO.OooOO0;
        if (i2 != i) {
            C1864jG.o0000oOO(view, i - i2);
            c0223OooO0oO.OooOO0 = i;
        }
    }

    public final C2109mJ Ooooo00(C2109mJ c2109mJ) {
        if (C5360vb.OooO00o(this.Oooo00O, c2109mJ)) {
            return c2109mJ;
        }
        this.Oooo00O = c2109mJ;
        boolean z = false;
        boolean z2 = c2109mJ != null && c2109mJ.OooOOo() > 0;
        this.Oooo00o = z2;
        if (!z2 && getBackground() == null) {
            z = true;
        }
        setWillNotDraw(z);
        C2109mJ c2109mJOooOO0 = OooOO0(c2109mJ);
        requestLayout();
        return c2109mJOooOO0;
    }

    public final void Ooooo0o() {
        if (!C1864jG.OoooOOO(this)) {
            C1864jG.o000oo0o(this, null);
            return;
        }
        if (this.Oooo0OO == null) {
            this.Oooo0OO = new OooO00o();
        }
        C1864jG.o000oo0o(this, this.Oooo0OO);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0223OooO0oO) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) view.getLayoutParams();
        OooO0OO oooO0OO = c0223OooO0oO.OooO00o;
        if (oooO0OO != null) {
            float fOooOO0O = oooO0OO.OooOO0O(this, view);
            if (fOooOO0O > 0.0f) {
                if (this.OooOo0o == null) {
                    this.OooOo0o = new Paint();
                }
                this.OooOo0o.setColor(c0223OooO0oO.OooO00o.OooOO0(this, view));
                this.OooOo0o.setAlpha(OooO0oO(Math.round(fOooOO0O * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.OooOo0o);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.Oooo0;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @PH
    public final List<View> getDependencySortedChildren() {
        OoooO0();
        return Collections.unmodifiableList(this.OooOOoo);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public final C2109mJ getLastWindowInsets() {
        return this.Oooo00O;
    }

    @Override // android.view.ViewGroup, com.ninja.engine.InterfaceC5589z9
    public int getNestedScrollAxes() {
        return this.Oooo0o0.OooO00o();
    }

    @InterfaceC0711Ka
    public Drawable getStatusBarBackground() {
        return this.Oooo0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    public final void o000oOoO(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            OooO0OO oooO0OOOooO0o = ((C0223OooO0oO) childAt.getLayoutParams()).OooO0o();
            if (oooO0OOOooO0o != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    oooO0OOOooO0o.OooOOoo(this, childAt, motionEventObtain);
                } else {
                    oooO0OOOooO0o.Oooo0o0(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((C0223OooO0oO) getChildAt(i2).getLayoutParams()).OooOOO();
        }
        this.OooOoo = null;
        this.OooOoO = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o000oOoO(false);
        if (this.Oooo000) {
            if (this.OooOooo == null) {
                this.OooOooo = new ViewTreeObserverOnPreDrawListenerC0224OooO0oo();
            }
            getViewTreeObserver().addOnPreDrawListener(this.OooOooo);
        }
        if (this.Oooo00O == null && C1864jG.OoooOOO(this)) {
            C1864jG.o000O0oO(this);
        }
        this.OooOoOO = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o000oOoO(false);
        if (this.Oooo000 && this.OooOooo != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.OooOooo);
        }
        View view = this.OooOooO;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.OooOoOO = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.Oooo00o || this.Oooo0 == null) {
            return;
        }
        C2109mJ c2109mJ = this.Oooo00O;
        int iOooOOo = c2109mJ != null ? c2109mJ.OooOOo() : 0;
        if (iOooOOo > 0) {
            this.Oooo0.setBounds(0, 0, getWidth(), iOooOOo);
            this.Oooo0.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            o000oOoO(true);
        }
        boolean zOoooO00 = OoooO00(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            o000oOoO(true);
        }
        return zOoooO00;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        OooO0OO oooO0OOOooO0o;
        int iOoooo0o = C1864jG.Ooooo0o(this);
        int size = this.OooOOoo.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.OooOOoo.get(i5);
            if (view.getVisibility() != 8 && ((oooO0OOOooO0o = ((C0223OooO0oO) view.getLayoutParams()).OooO0o()) == null || !oooO0OOOooO0o.OooOo00(this, view, iOoooo0o))) {
                Oooo0oO(view, iOoooo0o);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        OooO0OO oooO0OOOooO0o;
        C0223OooO0oO c0223OooO0oO;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        OoooO0();
        OooOOO0();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int iOoooo0o = C1864jG.Ooooo0o(this);
        boolean z = iOoooo0o == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i10 = paddingLeft + paddingRight;
        int i11 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z2 = this.Oooo00O != null && C1864jG.OoooOOO(this);
        int size3 = this.OooOOoo.size();
        int i12 = suggestedMinimumWidth;
        int i13 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i14 = 0;
        while (i14 < size3) {
            View view = this.OooOOoo.get(i14);
            if (view.getVisibility() == 8) {
                i8 = i14;
                i5 = size3;
                i6 = paddingLeft;
            } else {
                C0223OooO0oO c0223OooO0oO2 = (C0223OooO0oO) view.getLayoutParams();
                int i15 = c0223OooO0oO2.OooO0o0;
                if (i15 < 0 || mode == 0) {
                    i3 = iCombineMeasuredStates;
                } else {
                    int iOooOoo0 = OooOoo0(i15);
                    int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(OoooOo0(c0223OooO0oO2.OooO0OO), iOoooo0o) & 7;
                    i3 = iCombineMeasuredStates;
                    if ((iOooO0Oo == 3 && !z) || (iOooO0Oo == 5 && z)) {
                        iMax = Math.max(0, (size - paddingRight) - iOooOoo0);
                    } else if ((iOooO0Oo == 5 && !z) || (iOooO0Oo == 3 && z)) {
                        iMax = Math.max(0, iOooOoo0 - paddingLeft);
                    }
                    if (z2 || C1864jG.OoooOOO(view)) {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    } else {
                        int iOooOOOo = this.Oooo00O.OooOOOo() + this.Oooo00O.OooOOo0();
                        int iOooOOo = this.Oooo00O.OooOOo() + this.Oooo00O.OooOOOO();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iOooOOOo, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iOooOOo, mode2);
                    }
                    oooO0OOOooO0o = c0223OooO0oO2.OooO0o();
                    if (oooO0OOOooO0o != null) {
                        c0223OooO0oO = c0223OooO0oO2;
                        i7 = i3;
                        i8 = i14;
                        i4 = i13;
                        i6 = paddingLeft;
                        i9 = i12;
                        i5 = size3;
                        if (!oooO0OOOooO0o.OooOo0(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                        }
                        C0223OooO0oO c0223OooO0oO3 = c0223OooO0oO;
                        int iMax2 = Math.max(i9, i10 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO3).leftMargin + ((ViewGroup.MarginLayoutParams) c0223OooO0oO3).rightMargin);
                        int iMax3 = Math.max(i4, i11 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO3).topMargin + ((ViewGroup.MarginLayoutParams) c0223OooO0oO3).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i7, view.getMeasuredState());
                        i12 = iMax2;
                        i13 = iMax3;
                    } else {
                        c0223OooO0oO = c0223OooO0oO2;
                        i4 = i13;
                        i5 = size3;
                        i6 = paddingLeft;
                        i7 = i3;
                        i8 = i14;
                        i9 = i12;
                    }
                    Oooo0oo(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    C0223OooO0oO c0223OooO0oO4 = c0223OooO0oO;
                    int iMax4 = Math.max(i9, i10 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO4).leftMargin + ((ViewGroup.MarginLayoutParams) c0223OooO0oO4).rightMargin);
                    int iMax5 = Math.max(i4, i11 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO4).topMargin + ((ViewGroup.MarginLayoutParams) c0223OooO0oO4).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i7, view.getMeasuredState());
                    i12 = iMax4;
                    i13 = iMax5;
                }
                iMax = 0;
                if (z2) {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                } else {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                }
                oooO0OOOooO0o = c0223OooO0oO2.OooO0o();
                if (oooO0OOOooO0o != null) {
                    c0223OooO0oO = c0223OooO0oO2;
                    i7 = i3;
                    i8 = i14;
                    i4 = i13;
                    i6 = paddingLeft;
                    i9 = i12;
                    i5 = size3;
                    if (!oooO0OOOooO0o.OooOo0(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                    }
                    C0223OooO0oO c0223OooO0oO5 = c0223OooO0oO;
                    int iMax6 = Math.max(i9, i10 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO5).leftMargin + ((ViewGroup.MarginLayoutParams) c0223OooO0oO5).rightMargin);
                    int iMax7 = Math.max(i4, i11 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO5).topMargin + ((ViewGroup.MarginLayoutParams) c0223OooO0oO5).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i7, view.getMeasuredState());
                    i12 = iMax6;
                    i13 = iMax7;
                } else {
                    c0223OooO0oO = c0223OooO0oO2;
                    i4 = i13;
                    i5 = size3;
                    i6 = paddingLeft;
                    i7 = i3;
                    i8 = i14;
                    i9 = i12;
                }
                Oooo0oo(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                C0223OooO0oO c0223OooO0oO6 = c0223OooO0oO;
                int iMax8 = Math.max(i9, i10 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO6).leftMargin + ((ViewGroup.MarginLayoutParams) c0223OooO0oO6).rightMargin);
                int iMax9 = Math.max(i4, i11 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0223OooO0oO6).topMargin + ((ViewGroup.MarginLayoutParams) c0223OooO0oO6).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i7, view.getMeasuredState());
                i12 = iMax8;
                i13 = iMax9;
            }
            i14 = i8 + 1;
            paddingLeft = i6;
            size3 = i5;
        }
        int i16 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i12, i, (-16777216) & i16), View.resolveSizeAndState(i13, i2, i16 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        OooO0OO oooO0OOOooO0o;
        int childCount = getChildCount();
        boolean zOooOo0O = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) childAt.getLayoutParams();
                if (c0223OooO0oO.OooOO0O(0) && (oooO0OOOooO0o = c0223OooO0oO.OooO0o()) != null) {
                    zOooOo0O |= oooO0OOOooO0o.OooOo0O(this, childAt, view, f, f2, z);
                }
            }
        }
        if (zOooOo0O) {
            Oooo0o(1);
        }
        return zOooOo0O;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onNestedPreFling(View view, float f, float f2) {
        OooO0OO oooO0OOOooO0o;
        int childCount = getChildCount();
        boolean zOooOo0o = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0223OooO0oO c0223OooO0oO = (C0223OooO0oO) childAt.getLayoutParams();
                if (c0223OooO0oO.OooOO0O(0) && (oooO0OOOooO0o = c0223OooO0oO.OooO0o()) != null) {
                    zOooOo0o |= oooO0OOOooO0o.OooOo0o(this, childAt, view, f, f2);
                }
            }
        }
        return zOooOo0o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        OooOo0O(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        OooOOo(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onNestedScrollAccepted(View view, View view2, int i) {
        OooOo00(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof OooO)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooO oooO = (OooO) parcelable;
        super.onRestoreInstanceState(oooO.OooO00o());
        SparseArray<Parcelable> sparseArray = oooO.OooOo0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            OooO0OO oooO0OOOooO0o = OooOooO(childAt).OooO0o();
            if (id != -1 && oooO0OOOooO0o != null && (parcelable2 = sparseArray.get(id)) != null) {
                oooO0OOOooO0o.Oooo000(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOooo00O;
        OooO oooO = new OooO(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            OooO0OO oooO0OOOooO0o = ((C0223OooO0oO) childAt.getLayoutParams()).OooO0o();
            if (id != -1 && oooO0OOOooO0o != null && (parcelableOooo00O = oooO0OOOooO0o.Oooo00O(this, childAt)) != null) {
                sparseArray.append(id, parcelableOooo00O);
            }
        }
        oooO.OooOo0 = sparseArray;
        return oooO;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return OooOOoo(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.ninja.engine.InterfaceC5589z9
    public void onStopNestedScroll(View view) {
        OooOo0(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOoooO00;
        boolean zOooo0o0;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.OooOoo == null) {
            zOoooO00 = OoooO00(motionEvent, 1);
            if (!zOoooO00) {
                zOooo0o0 = false;
            }
            motionEventObtain = null;
            if (this.OooOoo == null) {
                zOooo0o0 |= super.onTouchEvent(motionEvent);
            } else if (zOoooO00) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                o000oOoO(false);
            }
            return zOooo0o0;
        }
        zOoooO00 = false;
        OooO0OO oooO0OOOooO0o = ((C0223OooO0oO) this.OooOoo.getLayoutParams()).OooO0o();
        if (oooO0OOOooO0o != null) {
            zOooo0o0 = oooO0OOOooO0o.Oooo0o0(this, this.OooOoo, motionEvent);
        } else {
            zOooo0o0 = false;
        }
        motionEventObtain = null;
        if (this.OooOoo == null) {
            zOooo0o0 |= super.onTouchEvent(motionEvent);
        } else if (zOoooO00) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            o000oOoO(false);
        } else {
            o000oOoO(false);
        }
        return zOooo0o0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        OooO0OO oooO0OOOooO0o = ((C0223OooO0oO) view.getLayoutParams()).OooO0o();
        if (oooO0OOOooO0o == null || !oooO0OOOooO0o.OooOooo(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.OooOoO) {
            return;
        }
        o000oOoO(false);
        this.OooOoO = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        Ooooo0o();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.Oooo0O0 = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(@InterfaceC0711Ka Drawable drawable) {
        Drawable drawable2 = this.Oooo0;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.Oooo0 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.Oooo0.setState(getDrawableState());
                }
                C3603oOOOOoO.OooOOO0(this.Oooo0, C1864jG.Ooooo0o(this));
                this.Oooo0.setVisible(getVisibility() == 0, false);
                this.Oooo0.setCallback(this);
            }
            C1864jG.o000Oo0(this);
        }
    }

    public void setStatusBarBackgroundColor(@InterfaceC3158oO0000O int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        setStatusBarBackground(i != 0 ? C3284oO0O0oO.OooOO0o(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.Oooo0;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.Oooo0.setVisible(z, false);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.Oooo0;
    }

    public CoordinatorLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C2136mk.OooO00o.OooO0O0);
    }

    public CoordinatorLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new ArrayList();
        this.OooOo00 = new C3528oOO0oOO<>();
        this.OooOo0 = new ArrayList();
        this.OooOo0O = new ArrayList();
        this.OooOo = new int[2];
        this.OooOoO0 = new int[2];
        this.Oooo0o0 = new A9(this);
        int[] iArr = C2136mk.OooOO0.OooO0oO;
        TypedArray typedArrayObtainStyledAttributes = i == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, C2136mk.OooO.OooO0oo) : context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            int[] iArr2 = C2136mk.OooOO0.OooO0oO;
            if (i == 0) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes, 0, C2136mk.OooO.OooO0oo);
            } else {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes, i, 0);
            }
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C2136mk.OooOO0.OooO0oo, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.OooOoo0 = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.OooOoo0.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr3 = this.OooOoo0;
                iArr3[i2] = (int) (iArr3[i2] * f);
            }
        }
        this.Oooo0 = typedArrayObtainStyledAttributes.getDrawable(C2136mk.OooOO0.OooO);
        typedArrayObtainStyledAttributes.recycle();
        Ooooo0o();
        super.setOnHierarchyChangeListener(new OooO0o());
        if (C1864jG.OoooOOo(this) == 0) {
            C1864jG.o000o0O(this, 1);
        }
    }
}
