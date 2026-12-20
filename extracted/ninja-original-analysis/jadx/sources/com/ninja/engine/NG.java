package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NG extends ViewGroup {
    public static final int o0000 = 1;
    public static final int o000000 = 16;
    public static final int o000000O = 400;
    public static final int o00000O = -1;
    public static final int o00000OO = 2;
    public static final int o00000Oo = 0;
    public static final int o00000o0 = 1;
    public static final int o00000oo = 0;
    public static final int o0000O00 = 2;
    public static final int o0000Ooo = 2;
    public static final int o000OOo = 25;
    public static final int o0O0O00 = 600;
    public static final boolean o0OO00O = false;
    public static final String o0OOO0o = "ViewPager";
    public static final boolean o0Oo0oo = false;
    public static final int oo0o0Oo = 1;
    public int OooOOoo;
    public int OooOo;
    public final OooO0o OooOo0;
    public final ArrayList<OooO0o> OooOo00;
    public final Rect OooOo0O;
    public AbstractC1626fd OooOo0o;
    public Parcelable OooOoO;
    public int OooOoO0;
    public ClassLoader OooOoOO;
    public boolean OooOoo;
    public Scroller OooOoo0;
    public C0797OooOO0o OooOooO;
    public int OooOooo;
    public int Oooo;
    public float Oooo0;
    public Drawable Oooo000;
    public int Oooo00O;
    public int Oooo00o;
    public float Oooo0O0;
    public int Oooo0OO;
    public boolean Oooo0o;
    public int Oooo0o0;
    public boolean Oooo0oO;
    public boolean Oooo0oo;
    public int OoooO;
    public boolean OoooO0;
    public boolean OoooO00;
    public int OoooO0O;
    public int OoooOO0;
    public float OoooOOO;
    public float OoooOOo;
    public float OoooOo0;
    public int OoooOoO;
    public VelocityTracker OoooOoo;
    public int Ooooo00;
    public int Ooooo0o;
    public int OooooO0;
    public int OooooOO;
    public boolean OooooOo;
    public EdgeEffect Oooooo;
    public long Oooooo0;
    public EdgeEffect OoooooO;
    public boolean Ooooooo;
    public float o000oOoO;
    public int o00O0O;
    public List<OooOO0> o00Oo0;
    public OooOO0 o00Ooo;
    public OooOO0 o00o0O;
    public int o00oO0O;
    public int o00oO0o;
    public List<OooO> o00ooo;
    public boolean o0OoOo0;
    public ArrayList<View> o0ooOO0;
    public final Runnable o0ooOOo;
    public int o0ooOoO;
    public OooOO0O oo000o;
    public boolean ooOO;
    public static final int[] o000000o = {android.R.attr.layout_gravity};
    public static final Comparator<OooO0o> o00000 = new OooO00o();
    public static final Interpolator o00000O0 = new OooO0O0();
    public static final OooOOOO o00000oO = new OooOOOO();

    public interface OooO {
        void OooO0Oo(@InterfaceC1485da NG ng, @InterfaceC0711Ka AbstractC1626fd abstractC1626fd, @InterfaceC0711Ka AbstractC1626fd abstractC1626fd2);
    }

    public static class OooO00o implements Comparator<OooO0o> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(OooO0o oooO0o, OooO0o oooO0o2) {
            return oooO0o.OooO0O0 - oooO0o2.OooO0O0;
        }
    }

    public static class OooO0O0 implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NG.this.setScrollState(0);
            NG.this.Oooo0O0();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.NG$OooO0Oo, reason: case insensitive filesystem */
    public class C0793OooO0Oo implements InterfaceC0567Fb {
        public final Rect OooO00o = new Rect();

        public C0793OooO0Oo() {
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
            C2109mJ c2109mJO0000oOo = C1864jG.o0000oOo(view, c2109mJ);
            if (c2109mJO0000oOo.OooOoOO()) {
                return c2109mJO0000oOo;
            }
            Rect rect = this.OooO00o;
            rect.left = c2109mJO0000oOo.OooOOOo();
            rect.top = c2109mJO0000oOo.OooOOo();
            rect.right = c2109mJO0000oOo.OooOOo0();
            rect.bottom = c2109mJO0000oOo.OooOOOO();
            int childCount = NG.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                C2109mJ c2109mJOooOOOo = C1864jG.OooOOOo(NG.this.getChildAt(i), c2109mJO0000oOo);
                rect.left = Math.min(c2109mJOooOOOo.OooOOOo(), rect.left);
                rect.top = Math.min(c2109mJOooOOOo.OooOOo(), rect.top);
                rect.right = Math.min(c2109mJOooOOOo.OooOOo0(), rect.right);
                rect.bottom = Math.min(c2109mJOooOOOo.OooOOOO(), rect.bottom);
            }
            return c2109mJO0000oOo.OooOooO(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public static class OooO0o {
        public Object OooO00o;
        public int OooO0O0;
        public boolean OooO0OO;
        public float OooO0Oo;
        public float OooO0o0;
    }

    /* JADX INFO: renamed from: com.ninja.engine.NG$OooO0o0, reason: case insensitive filesystem */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface InterfaceC0794OooO0o0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.NG$OooO0oO, reason: case insensitive filesystem */
    public static class C0795OooO0oO extends ViewGroup.LayoutParams {
        public boolean OooO00o;
        public int OooO0O0;
        public float OooO0OO;
        public boolean OooO0Oo;
        public int OooO0o;
        public int OooO0o0;

        public C0795OooO0oO() {
            super(-1, -1);
            this.OooO0OO = 0.0f;
        }

        public C0795OooO0oO(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO0OO = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NG.o000000o);
            this.OooO0O0 = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.NG$OooO0oo, reason: case insensitive filesystem */
    public class C0796OooO0oo extends C0918OoooOOo {
        public C0796OooO0oo() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0o(View view, AccessibilityEvent accessibilityEvent) {
            AbstractC1626fd abstractC1626fd;
            super.OooO0o(view, accessibilityEvent);
            accessibilityEvent.setClassName(NG.class.getName());
            accessibilityEvent.setScrollable(OooOOO());
            if (accessibilityEvent.getEventType() != 4096 || (abstractC1626fd = NG.this.OooOo0o) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC1626fd.OooO0o0());
            accessibilityEvent.setFromIndex(NG.this.OooOo);
            accessibilityEvent.setToIndex(NG.this.OooOo);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o0000oOO(NG.class.getName());
            c2247o0000OOO.oooo00o(OooOOO());
            if (NG.this.canScrollHorizontally(1)) {
                c2247o0000OOO.OooO00o(4096);
            }
            if (NG.this.canScrollHorizontally(-1)) {
                c2247o0000OOO.OooO00o(8192);
            }
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooOO0(View view, int i, Bundle bundle) {
            NG ng;
            int i2;
            if (super.OooOO0(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !NG.this.canScrollHorizontally(-1)) {
                    return false;
                }
                ng = NG.this;
                i2 = ng.OooOo - 1;
            } else {
                if (!NG.this.canScrollHorizontally(1)) {
                    return false;
                }
                ng = NG.this;
                i2 = ng.OooOo + 1;
            }
            ng.setCurrentItem(i2);
            return true;
        }

        public final boolean OooOOO() {
            AbstractC1626fd abstractC1626fd = NG.this.OooOo0o;
            return abstractC1626fd != null && abstractC1626fd.OooO0o0() > 1;
        }
    }

    public interface OooOO0 {
        void OooO00o(int i, float f, @InterfaceC5553yi int i2);

        void OooO0O0(int i);

        void OooO0OO(int i);
    }

    public interface OooOO0O {
        void OooO00o(@InterfaceC1485da View view, float f);
    }

    /* JADX INFO: renamed from: com.ninja.engine.NG$OooOO0o, reason: case insensitive filesystem */
    public class C0797OooOO0o extends DataSetObserver {
        public C0797OooOO0o() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            NG.this.OooOO0();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            NG.this.OooOO0();
        }
    }

    public static class OooOOO0 extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooOOO0> CREATOR = new OooO00o();
        public int OooOo0;
        public Parcelable OooOo0O;
        public ClassLoader OooOo0o;

        public static class OooO00o implements Parcelable.ClassLoaderCreator<OooOOO0> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooOOO0 createFromParcel(Parcel parcel) {
                return new OooOOO0(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooOOO0 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new OooOOO0(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooOOO0[] newArray(int i) {
                return new OooOOO0[i];
            }
        }

        public OooOOO0(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.OooOo0 = parcel.readInt();
            this.OooOo0O = parcel.readParcelable(classLoader);
            this.OooOo0o = classLoader;
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.OooOo0 + "}";
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOo0);
            parcel.writeParcelable(this.OooOo0O, i);
        }

        public OooOOO0(@InterfaceC1485da Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class OooOOOO implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C0795OooO0oO c0795OooO0oO = (C0795OooO0oO) view.getLayoutParams();
            C0795OooO0oO c0795OooO0oO2 = (C0795OooO0oO) view2.getLayoutParams();
            boolean z = c0795OooO0oO.OooO00o;
            if (z != c0795OooO0oO2.OooO00o) {
                return z ? 1 : -1;
            }
            return c0795OooO0oO.OooO0o0 - c0795OooO0oO2.OooO0o0;
        }
    }

    public NG(@InterfaceC1485da Context context) {
        super(context);
        this.OooOo00 = new ArrayList<>();
        this.OooOo0 = new OooO0o();
        this.OooOo0O = new Rect();
        this.OooOoO0 = -1;
        this.OooOoO = null;
        this.OooOoOO = null;
        this.Oooo0 = -3.4028235E38f;
        this.Oooo0O0 = Float.MAX_VALUE;
        this.Oooo = 1;
        this.OoooOoO = -1;
        this.Ooooooo = true;
        this.o0OoOo0 = false;
        this.o0ooOOo = new OooO0OO();
        this.o0ooOoO = 0;
        OooOoO();
    }

    public static boolean OooOoOO(@InterfaceC1485da View view) {
        return view.getClass().getAnnotation(InterfaceC0794OooO0o0.class) != null;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.Oooo0oO != z) {
            this.Oooo0oO = z;
        }
    }

    public final void OooO(boolean z) {
        boolean z2 = this.o0ooOoO == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.OooOoo0.isFinished()) {
                this.OooOoo0.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.OooOoo0.getCurrX();
                int currY = this.OooOoo0.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        Oooo00o(currX);
                    }
                }
            }
        }
        this.Oooo0oo = false;
        for (int i = 0; i < this.OooOo00.size(); i++) {
            OooO0o oooO0o = this.OooOo00.get(i);
            if (oooO0o.OooO0OO) {
                oooO0o.OooO0OO = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                C1864jG.o000O00O(this, this.o0ooOOo);
            } else {
                this.o0ooOOo.run();
            }
        }
    }

    public OooO0o OooO00o(int i, int i2) {
        OooO0o oooO0o = new OooO0o();
        oooO0o.OooO0O0 = i;
        oooO0o.OooO00o = this.OooOo0o.OooOO0(this, i);
        oooO0o.OooO0Oo = this.OooOo0o.OooO0oo(i);
        if (i2 < 0 || i2 >= this.OooOo00.size()) {
            this.OooOo00.add(oooO0o);
        } else {
            this.OooOo00.add(i2, oooO0o);
        }
        return oooO0o;
    }

    public void OooO0O0(@InterfaceC1485da OooO oooO) {
        if (this.o00ooo == null) {
            this.o00ooo = new ArrayList();
        }
        this.o00ooo.add(oooO);
    }

    public void OooO0OO(@InterfaceC1485da OooOO0 oooOO0) {
        if (this.o00Oo0 == null) {
            this.o00Oo0 = new ArrayList();
        }
        this.o00Oo0.add(oooOO0);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    public boolean OooO0Oo(int i) {
        boolean zOooo00O;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("arrowScroll tried to find focus based on non-child current focused view ");
                    sb2.append(sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            if (i == 17) {
                int i2 = OooOo0(this.OooOo0O, viewFindNextFocus).left;
                int i3 = OooOo0(this.OooOo0O, viewFindFocus).left;
                if (viewFindFocus != null && i2 >= i3) {
                    zOooo00O = Oooo000();
                }
            } else if (i == 66) {
                int i4 = OooOo0(this.OooOo0O, viewFindNextFocus).left;
                int i5 = OooOo0(this.OooOo0O, viewFindFocus).left;
                if (viewFindFocus != null && i4 <= i5) {
                    zOooo00O = Oooo00O();
                }
            } else {
                zOooo00O = false;
            }
            zOooo00O = viewFindNextFocus.requestFocus();
        } else if (i == 17 || i == 1) {
            zOooo00O = Oooo000();
        } else if (i == 66 || i == 2) {
            zOooo00O = Oooo00O();
        } else {
            zOooo00O = false;
        }
        if (zOooo00O) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zOooo00O;
    }

    public final void OooO0o(OooO0o oooO0o, int i, OooO0o oooO0o2) {
        int i2;
        int i3;
        OooO0o oooO0o3;
        OooO0o oooO0o4;
        int iOooO0o0 = this.OooOo0o.OooO0o0();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.OooOooo / clientWidth : 0.0f;
        if (oooO0o2 != null) {
            int i4 = oooO0o2.OooO0O0;
            int i5 = oooO0o.OooO0O0;
            if (i4 < i5) {
                float fOooO0oo = oooO0o2.OooO0o0 + oooO0o2.OooO0Oo + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= oooO0o.OooO0O0 && i7 < this.OooOo00.size()) {
                    while (true) {
                        oooO0o4 = this.OooOo00.get(i7);
                        if (i6 <= oooO0o4.OooO0O0 || i7 >= this.OooOo00.size() - 1) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    while (i6 < oooO0o4.OooO0O0) {
                        fOooO0oo += this.OooOo0o.OooO0oo(i6) + f;
                        i6++;
                    }
                    oooO0o4.OooO0o0 = fOooO0oo;
                    fOooO0oo += oooO0o4.OooO0Oo + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.OooOo00.size() - 1;
                float fOooO0oo2 = oooO0o2.OooO0o0;
                while (true) {
                    i4--;
                    if (i4 < oooO0o.OooO0O0 || size < 0) {
                        break;
                    }
                    while (true) {
                        oooO0o3 = this.OooOo00.get(size);
                        if (i4 >= oooO0o3.OooO0O0 || size <= 0) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    while (i4 > oooO0o3.OooO0O0) {
                        fOooO0oo2 -= this.OooOo0o.OooO0oo(i4) + f;
                        i4--;
                    }
                    fOooO0oo2 -= oooO0o3.OooO0Oo + f;
                    oooO0o3.OooO0o0 = fOooO0oo2;
                }
            }
        }
        int size2 = this.OooOo00.size();
        float fOooO0oo3 = oooO0o.OooO0o0;
        int i8 = oooO0o.OooO0O0;
        int i9 = i8 - 1;
        this.Oooo0 = i8 == 0 ? fOooO0oo3 : -3.4028235E38f;
        int i10 = iOooO0o0 - 1;
        this.Oooo0O0 = i8 == i10 ? (oooO0o.OooO0Oo + fOooO0oo3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            OooO0o oooO0o5 = this.OooOo00.get(i11);
            while (true) {
                i3 = oooO0o5.OooO0O0;
                if (i9 <= i3) {
                    break;
                }
                fOooO0oo3 -= this.OooOo0o.OooO0oo(i9) + f;
                i9--;
            }
            fOooO0oo3 -= oooO0o5.OooO0Oo + f;
            oooO0o5.OooO0o0 = fOooO0oo3;
            if (i3 == 0) {
                this.Oooo0 = fOooO0oo3;
            }
            i11--;
            i9--;
        }
        float fOooO0oo4 = oooO0o.OooO0o0 + oooO0o.OooO0Oo + f;
        int i12 = oooO0o.OooO0O0 + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            OooO0o oooO0o6 = this.OooOo00.get(i13);
            while (true) {
                i2 = oooO0o6.OooO0O0;
                if (i12 >= i2) {
                    break;
                }
                fOooO0oo4 += this.OooOo0o.OooO0oo(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.Oooo0O0 = (oooO0o6.OooO0Oo + fOooO0oo4) - 1.0f;
            }
            oooO0o6.OooO0o0 = fOooO0oo4;
            fOooO0oo4 += oooO0o6.OooO0Oo + f;
            i13++;
            i12++;
        }
        this.o0OoOo0 = false;
    }

    public boolean OooO0o0() {
        if (this.OoooO00) {
            return false;
        }
        this.OooooOo = true;
        setScrollState(1);
        this.o000oOoO = 0.0f;
        this.OoooOOo = 0.0f;
        VelocityTracker velocityTracker = this.OoooOoo;
        if (velocityTracker == null) {
            this.OoooOoo = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.OoooOoo.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.Oooooo0 = jUptimeMillis;
        return true;
    }

    public boolean OooO0oO(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && OooO0oO(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public void OooO0oo() {
        List<OooOO0> list = this.o00Oo0;
        if (list != null) {
            list.clear();
        }
    }

    public void OooOO0() {
        int iOooO0o0 = this.OooOo0o.OooO0o0();
        this.OooOOoo = iOooO0o0;
        boolean z = this.OooOo00.size() < (this.Oooo * 2) + 1 && this.OooOo00.size() < iOooO0o0;
        int iMax = this.OooOo;
        int i = 0;
        boolean z2 = false;
        while (i < this.OooOo00.size()) {
            OooO0o oooO0o = this.OooOo00.get(i);
            int iOooO0o = this.OooOo0o.OooO0o(oooO0o.OooO00o);
            if (iOooO0o != -1) {
                if (iOooO0o == -2) {
                    this.OooOo00.remove(i);
                    i--;
                    if (!z2) {
                        this.OooOo0o.OooOo00(this);
                        z2 = true;
                    }
                    this.OooOo0o.OooO0O0(this, oooO0o.OooO0O0, oooO0o.OooO00o);
                    int i2 = this.OooOo;
                    if (i2 == oooO0o.OooO0O0) {
                        iMax = Math.max(0, Math.min(i2, iOooO0o0 - 1));
                    }
                } else {
                    int i3 = oooO0o.OooO0O0;
                    if (i3 != iOooO0o) {
                        if (i3 == this.OooOo) {
                            iMax = iOooO0o;
                        }
                        oooO0o.OooO0O0 = iOooO0o;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.OooOo0o.OooO0Oo(this);
        }
        Collections.sort(this.OooOo00, o00000);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C0795OooO0oO c0795OooO0oO = (C0795OooO0oO) getChildAt(i4).getLayoutParams();
                if (!c0795OooO0oO.OooO00o) {
                    c0795OooO0oO.OooO0OO = 0.0f;
                }
            }
            OoooO(iMax, false, true);
            requestLayout();
        }
    }

    public final int OooOO0O(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.OooooO0 || Math.abs(i2) <= this.Ooooo00) {
            i += (int) (f + (i >= this.OooOo ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.OooOo00.size() <= 0) {
            return i;
        }
        OooO0o oooO0o = this.OooOo00.get(0);
        ArrayList<OooO0o> arrayList = this.OooOo00;
        return Math.max(oooO0o.OooO0O0, Math.min(i, arrayList.get(arrayList.size() - 1).OooO0O0));
    }

    public final void OooOO0o(int i, float f, int i2) {
        OooOO0 oooOO0 = this.o00Ooo;
        if (oooOO0 != null) {
            oooOO0.OooO00o(i, f, i2);
        }
        List<OooOO0> list = this.o00Oo0;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                OooOO0 oooOO1 = this.o00Oo0.get(i3);
                if (oooOO1 != null) {
                    oooOO1.OooO00o(i, f, i2);
                }
            }
        }
        OooOO0 oooOO2 = this.o00o0O;
        if (oooOO2 != null) {
            oooOO2.OooO00o(i, f, i2);
        }
    }

    public final void OooOOO(int i) {
        OooOO0 oooOO0 = this.o00Ooo;
        if (oooOO0 != null) {
            oooOO0.OooO0O0(i);
        }
        List<OooOO0> list = this.o00Oo0;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OooOO0 oooOO1 = this.o00Oo0.get(i2);
                if (oooOO1 != null) {
                    oooOO1.OooO0O0(i);
                }
            }
        }
        OooOO0 oooOO2 = this.o00o0O;
        if (oooOO2 != null) {
            oooOO2.OooO0O0(i);
        }
    }

    public final void OooOOO0(int i) {
        OooOO0 oooOO0 = this.o00Ooo;
        if (oooOO0 != null) {
            oooOO0.OooO0OO(i);
        }
        List<OooOO0> list = this.o00Oo0;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OooOO0 oooOO1 = this.o00Oo0.get(i2);
                if (oooOO1 != null) {
                    oooOO1.OooO0OO(i);
                }
            }
        }
        OooOO0 oooOO2 = this.o00o0O;
        if (oooOO2 != null) {
            oooOO2.OooO0OO(i);
        }
    }

    public float OooOOOO(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public final void OooOOOo(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.o00oO0o : 0, null);
        }
    }

    public void OooOOo() {
        if (!this.OooooOo) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.OooOo0o != null) {
            VelocityTracker velocityTracker = this.OoooOoo;
            velocityTracker.computeCurrentVelocity(1000, this.Ooooo0o);
            int xVelocity = (int) velocityTracker.getXVelocity(this.OoooOoO);
            this.Oooo0oo = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            OooO0o oooO0oOooOo = OooOo();
            OoooOO0(OooOO0O(oooO0oOooOo.OooO0O0, ((scrollX / clientWidth) - oooO0oOooOo.OooO0o0) / oooO0oOooOo.OooO0Oo, xVelocity, (int) (this.o000oOoO - this.OoooOOo)), true, true, xVelocity);
        }
        OooOOo0();
        this.OooooOo = false;
    }

    public final void OooOOo0() {
        this.OoooO00 = false;
        this.OoooO0 = false;
        VelocityTracker velocityTracker = this.OoooOoo;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.OoooOoo = null;
        }
    }

    public boolean OooOOoo(@InterfaceC1485da KeyEvent keyEvent) {
        int i;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return OooO0Oo(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return OooO0Oo(1);
                        }
                    }
                } else {
                    if (keyEvent.hasModifiers(2)) {
                        return Oooo00O();
                    }
                    i = 66;
                }
            } else {
                if (keyEvent.hasModifiers(2)) {
                    return Oooo000();
                }
                i = 17;
            }
            return OooO0Oo(i);
        }
        return false;
    }

    public final OooO0o OooOo() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.OooOooo / clientWidth : 0.0f;
        OooO0o oooO0o = null;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        while (i3 < this.OooOo00.size()) {
            OooO0o oooO0o2 = this.OooOo00.get(i3);
            if (!z && oooO0o2.OooO0O0 != (i = i2 + 1)) {
                oooO0o2 = this.OooOo0;
                oooO0o2.OooO0o0 = f + f3 + f2;
                oooO0o2.OooO0O0 = i;
                oooO0o2.OooO0Oo = this.OooOo0o.OooO0oo(i);
                i3--;
            }
            OooO0o oooO0o3 = oooO0o2;
            f = oooO0o3.OooO0o0;
            float f4 = oooO0o3.OooO0Oo + f + f2;
            if (!z && scrollX < f) {
                return oooO0o;
            }
            if (scrollX < f4 || i3 == this.OooOo00.size() - 1) {
                return oooO0o3;
            }
            int i4 = oooO0o3.OooO0O0;
            float f5 = oooO0o3.OooO0Oo;
            i3++;
            z = false;
            i2 = i4;
            f3 = f5;
            oooO0o = oooO0o3;
        }
        return oooO0o;
    }

    public final Rect OooOo0(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        int bottom = view.getBottom();
        while (true) {
            rect.bottom = bottom;
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup) || parent == this) {
                break;
            }
            view = (ViewGroup) parent;
            rect.left += view.getLeft();
            rect.right += view.getRight();
            rect.top += view.getTop();
            bottom = rect.bottom + view.getBottom();
        }
        return rect;
    }

    public void OooOo00(float f) {
        if (!this.OooooOo) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.OooOo0o == null) {
            return;
        }
        this.o000oOoO += f;
        float scrollX = getScrollX() - f;
        float clientWidth = getClientWidth();
        float f2 = this.Oooo0 * clientWidth;
        float f3 = this.Oooo0O0 * clientWidth;
        OooO0o oooO0o = this.OooOo00.get(0);
        ArrayList<OooO0o> arrayList = this.OooOo00;
        OooO0o oooO0o2 = arrayList.get(arrayList.size() - 1);
        if (oooO0o.OooO0O0 != 0) {
            f2 = oooO0o.OooO0o0 * clientWidth;
        }
        if (oooO0o2.OooO0O0 != this.OooOo0o.OooO0o0() - 1) {
            f3 = oooO0o2.OooO0o0 * clientWidth;
        }
        if (scrollX < f2) {
            scrollX = f2;
        } else if (scrollX > f3) {
            scrollX = f3;
        }
        int i = (int) scrollX;
        this.o000oOoO += scrollX - i;
        scrollTo(i, getScrollY());
        Oooo00o(i);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.Oooooo0, SystemClock.uptimeMillis(), 2, this.o000oOoO, 0.0f, 0);
        this.OoooOoo.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    public OooO0o OooOo0O(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return OooOo0o(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public OooO0o OooOo0o(View view) {
        for (int i = 0; i < this.OooOo00.size(); i++) {
            OooO0o oooO0o = this.OooOo00.get(i);
            if (this.OooOo0o.OooOO0O(view, oooO0o.OooO00o)) {
                return oooO0o;
            }
        }
        return null;
    }

    public void OooOoO() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.OooOoo0 = new Scroller(context, o00000O0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.OoooOO0 = viewConfiguration.getScaledPagingTouchSlop();
        this.Ooooo00 = (int) (400.0f * f);
        this.Ooooo0o = viewConfiguration.getScaledMaximumFlingVelocity();
        this.Oooooo = new EdgeEffect(context);
        this.OoooooO = new EdgeEffect(context);
        this.OooooO0 = (int) (25.0f * f);
        this.OooooOO = (int) (2.0f * f);
        this.OoooO0O = (int) (f * 16.0f);
        C1864jG.o000OOO(this, new C0796OooO0oo());
        if (C1864jG.OoooOOo(this) == 0) {
            C1864jG.o000o0O(this, 1);
        }
        C1864jG.o000oo0o(this, new C0793OooO0Oo());
    }

    public OooO0o OooOoO0(int i) {
        for (int i2 = 0; i2 < this.OooOo00.size(); i2++) {
            OooO0o oooO0o = this.OooOo00.get(i2);
            if (oooO0o.OooO0O0 == i) {
                return oooO0o;
            }
        }
        return null;
    }

    public final boolean OooOoo(float f, float f2) {
        return (f < ((float) this.OoooO) && f2 > 0.0f) || (f > ((float) (getWidth() - this.OoooO)) && f2 < 0.0f);
    }

    public boolean OooOoo0() {
        return this.OooooOo;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    @InterfaceC2877o0o000O0
    public void OooOooO(int i, float f, int i2) {
        int iMax;
        int width;
        int left;
        if (this.o00O0O > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                C0795OooO0oO c0795OooO0oO = (C0795OooO0oO) childAt.getLayoutParams();
                if (c0795OooO0oO.OooO00o) {
                    int i4 = c0795OooO0oO.OooO0O0 & 7;
                    if (i4 != 1) {
                        if (i4 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i4 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i5 = iMax;
                    width = paddingLeft;
                    paddingLeft = i5;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        OooOO0o(i, f, i2);
        if (this.oo000o != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt2 = getChildAt(i6);
                if (!((C0795OooO0oO) childAt2.getLayoutParams()).OooO00o) {
                    this.oo000o.OooO00o(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.ooOO = true;
    }

    public final void OooOooo(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.OoooOoO) {
            int i = actionIndex == 0 ? 1 : 0;
            this.o000oOoO = motionEvent.getX(i);
            this.OoooOoO = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.OoooOoo;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final void Oooo(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final boolean Oooo0(float f) {
        boolean z;
        boolean z2;
        float f2 = this.o000oOoO - f;
        this.o000oOoO = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.Oooo0 * clientWidth;
        float f4 = this.Oooo0O0 * clientWidth;
        boolean z3 = false;
        OooO0o oooO0o = this.OooOo00.get(0);
        ArrayList<OooO0o> arrayList = this.OooOo00;
        OooO0o oooO0o2 = arrayList.get(arrayList.size() - 1);
        if (oooO0o.OooO0O0 != 0) {
            f3 = oooO0o.OooO0o0 * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (oooO0o2.OooO0O0 != this.OooOo0o.OooO0o0() - 1) {
            f4 = oooO0o2.OooO0o0 * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.Oooooo.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.OoooooO.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.o000oOoO += scrollX - i;
        scrollTo(i, getScrollY());
        Oooo00o(i);
        return z3;
    }

    public boolean Oooo000() {
        int i = this.OooOo;
        if (i <= 0) {
            return false;
        }
        OoooO0O(i - 1, true);
        return true;
    }

    public boolean Oooo00O() {
        AbstractC1626fd abstractC1626fd = this.OooOo0o;
        if (abstractC1626fd == null || this.OooOo >= abstractC1626fd.OooO0o0() - 1) {
            return false;
        }
        OoooO0O(this.OooOo + 1, true);
        return true;
    }

    public final boolean Oooo00o(int i) {
        if (this.OooOo00.size() == 0) {
            if (this.Ooooooo) {
                return false;
            }
            this.ooOO = false;
            OooOooO(0, 0.0f, 0);
            if (this.ooOO) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        OooO0o oooO0oOooOo = OooOo();
        int clientWidth = getClientWidth();
        int i2 = this.OooOooo;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = oooO0oOooOo.OooO0O0;
        float f2 = ((i / f) - oooO0oOooOo.OooO0o0) / (oooO0oOooOo.OooO0Oo + (i2 / f));
        this.ooOO = false;
        OooOooO(i4, f2, (int) (i3 * f2));
        if (this.ooOO) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public void Oooo0O0() {
        Oooo0OO(this.OooOo);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c2 A[PHI: r7 r10 r15
      0x00c2: PHI (r7v9 int) = (r7v5 int), (r7v4 int), (r7v10 int) binds: [B:64:0x00e7, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r10v12 int) = (r10v1 int), (r10v8 int), (r10v13 int) binds: [B:64:0x00e7, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r15v10 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00e7, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb A[PHI: r7 r10 r15
      0x00cb: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v10 int) binds: [B:64:0x00e7, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v13 int) binds: [B:64:0x00e7, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00e7, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    public void Oooo0OO(int i) {
        OooO0o oooO0oOooOoO0;
        String hexString;
        OooO0o oooO0oOooO00o;
        OooO0o oooO0oOooOo0o;
        OooO0o oooO0o;
        int i2 = this.OooOo;
        if (i2 != i) {
            oooO0oOooOoO0 = OooOoO0(i2);
            this.OooOo = i;
        } else {
            oooO0oOooOoO0 = null;
        }
        if (this.OooOo0o == null) {
            OoooOoo();
            return;
        }
        if (this.Oooo0oo) {
            OoooOoo();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.OooOo0o.OooOo00(this);
        int i3 = this.Oooo;
        int iMax = Math.max(0, this.OooOo - i3);
        int iOooO0o0 = this.OooOo0o.OooO0o0();
        int iMin = Math.min(iOooO0o0 - 1, this.OooOo + i3);
        if (iOooO0o0 != this.OooOOoo) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.OooOOoo + ", found: " + iOooO0o0 + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.OooOo0o.getClass());
        }
        int i4 = 0;
        while (true) {
            if (i4 < this.OooOo00.size()) {
                oooO0oOooO00o = this.OooOo00.get(i4);
                int i5 = oooO0oOooO00o.OooO0O0;
                int i6 = this.OooOo;
                if (i5 >= i6) {
                    if (i5 != i6) {
                        break;
                    } else {
                        break;
                    }
                }
                i4++;
            }
            oooO0oOooO00o = null;
            break;
        }
        if (oooO0oOooO00o == null && iOooO0o0 > 0) {
            oooO0oOooO00o = OooO00o(this.OooOo, i4);
        }
        if (oooO0oOooO00o != null) {
            int i7 = i4 - 1;
            OooO0o oooO0o2 = i7 >= 0 ? this.OooOo00.get(i7) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - oooO0oOooO00o.OooO0Oo) + (getPaddingLeft() / clientWidth);
            float f = 0.0f;
            for (int i8 = this.OooOo - 1; i8 >= 0; i8--) {
                if (f < paddingLeft || i8 >= iMax) {
                    if (oooO0o2 == null || i8 != oooO0o2.OooO0O0) {
                        f += OooO00o(i8, i7 + 1).OooO0Oo;
                        i4++;
                        if (i7 >= 0) {
                            oooO0o = this.OooOo00.get(i7);
                        } else {
                            oooO0o = null;
                        }
                    } else {
                        f += oooO0o2.OooO0Oo;
                        i7--;
                        if (i7 >= 0) {
                            oooO0o = this.OooOo00.get(i7);
                        } else {
                            oooO0o = null;
                        }
                    }
                    oooO0o2 = oooO0o;
                } else {
                    if (oooO0o2 == null) {
                        break;
                    }
                    if (i8 == oooO0o2.OooO0O0 && !oooO0o2.OooO0OO) {
                        this.OooOo00.remove(i7);
                        this.OooOo0o.OooO0O0(this, i8, oooO0o2.OooO00o);
                        i7--;
                        i4--;
                        if (i7 >= 0) {
                            oooO0o = this.OooOo00.get(i7);
                        } else {
                            oooO0o = null;
                        }
                        oooO0o2 = oooO0o;
                    }
                }
            }
            float f2 = oooO0oOooO00o.OooO0Oo;
            int i9 = i4 + 1;
            if (f2 < 2.0f) {
                OooO0o oooO0o3 = i9 < this.OooOo00.size() ? this.OooOo00.get(i9) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i10 = this.OooOo;
                while (true) {
                    i10++;
                    if (i10 >= iOooO0o0) {
                        break;
                    }
                    if (f2 >= paddingRight && i10 > iMin) {
                        if (oooO0o3 == null) {
                            break;
                        }
                        if (i10 == oooO0o3.OooO0O0 && !oooO0o3.OooO0OO) {
                            this.OooOo00.remove(i9);
                            this.OooOo0o.OooO0O0(this, i10, oooO0o3.OooO00o);
                            if (i9 < this.OooOo00.size()) {
                            }
                        }
                    } else if (oooO0o3 == null || i10 != oooO0o3.OooO0O0) {
                        OooO0o oooO0oOooO00o2 = OooO00o(i10, i9);
                        i9++;
                        f2 += oooO0oOooO00o2.OooO0Oo;
                        oooO0o3 = i9 < this.OooOo00.size() ? this.OooOo00.get(i9) : null;
                    } else {
                        f2 += oooO0o3.OooO0Oo;
                        i9++;
                        if (i9 < this.OooOo00.size()) {
                        }
                    }
                }
            }
            OooO0o(oooO0oOooO00o, i4, oooO0oOooOoO0);
            this.OooOo0o.OooOOo0(this, this.OooOo, oooO0oOooO00o.OooO00o);
        }
        this.OooOo0o.OooO0Oo(this);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C0795OooO0oO c0795OooO0oO = (C0795OooO0oO) childAt.getLayoutParams();
            c0795OooO0oO.OooO0o = i11;
            if (!c0795OooO0oO.OooO00o && c0795OooO0oO.OooO0OO == 0.0f && (oooO0oOooOo0o = OooOo0o(childAt)) != null) {
                c0795OooO0oO.OooO0OO = oooO0oOooOo0o.OooO0Oo;
                c0795OooO0oO.OooO0o0 = oooO0oOooOo0o.OooO0O0;
            }
        }
        OoooOoo();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            OooO0o oooO0oOooOo0O = viewFindFocus != null ? OooOo0O(viewFindFocus) : null;
            if (oooO0oOooOo0O == null || oooO0oOooOo0O.OooO0O0 != this.OooOo) {
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    View childAt2 = getChildAt(i12);
                    OooO0o oooO0oOooOo0o2 = OooOo0o(childAt2);
                    if (oooO0oOooOo0o2 != null && oooO0oOooOo0o2.OooO0O0 == this.OooOo && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public final void Oooo0o() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0795OooO0oO) getChildAt(i).getLayoutParams()).OooO00o) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    public final void Oooo0o0(int i, int i2, int i3, int i4) {
        int iMin;
        if (i2 <= 0 || this.OooOo00.isEmpty()) {
            OooO0o oooO0oOooOoO0 = OooOoO0(this.OooOo);
            iMin = (int) ((oooO0oOooOoO0 != null ? Math.min(oooO0oOooOoO0.OooO0o0, this.Oooo0O0) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (iMin == getScrollX()) {
                return;
            } else {
                OooO(false);
            }
        } else if (!this.OooOoo0.isFinished()) {
            this.OooOoo0.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            iMin = (int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3));
        }
        scrollTo(iMin, getScrollY());
    }

    public void Oooo0oO(@InterfaceC1485da OooO oooO) {
        List<OooO> list = this.o00ooo;
        if (list != null) {
            list.remove(oooO);
        }
    }

    public void Oooo0oo(@InterfaceC1485da OooOO0 oooOO0) {
        List<OooOO0> list = this.o00Oo0;
        if (list != null) {
            list.remove(oooOO0);
        }
    }

    public void OoooO(int i, boolean z, boolean z2) {
        OoooOO0(i, z, z2, 0);
    }

    public final void OoooO0(int i, boolean z, int i2, boolean z2) {
        OooO0o oooO0oOooOoO0 = OooOoO0(i);
        int clientWidth = oooO0oOooOoO0 != null ? (int) (getClientWidth() * Math.max(this.Oooo0, Math.min(oooO0oOooOoO0.OooO0o0, this.Oooo0O0))) : 0;
        if (z) {
            OoooOoO(clientWidth, 0, i2);
            if (z2) {
                OooOOO0(i);
                return;
            }
            return;
        }
        if (z2) {
            OooOOO0(i);
        }
        OooO(false);
        scrollTo(clientWidth, 0);
        Oooo00o(clientWidth);
    }

    public final boolean OoooO00() {
        this.OoooOoO = -1;
        OooOOo0();
        this.Oooooo.onRelease();
        this.OoooooO.onRelease();
        return this.Oooooo.isFinished() || this.OoooooO.isFinished();
    }

    public void OoooO0O(int i, boolean z) {
        this.Oooo0oo = false;
        OoooO(i, z, false);
    }

    public void OoooOO0(int i, boolean z, boolean z2, int i2) {
        AbstractC1626fd abstractC1626fd = this.OooOo0o;
        if (abstractC1626fd == null || abstractC1626fd.OooO0o0() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.OooOo == i && this.OooOo00.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.OooOo0o.OooO0o0()) {
            i = this.OooOo0o.OooO0o0() - 1;
        }
        int i3 = this.Oooo;
        int i4 = this.OooOo;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < this.OooOo00.size(); i5++) {
                this.OooOo00.get(i5).OooO0OO = true;
            }
        }
        boolean z3 = this.OooOo != i;
        if (!this.Ooooooo) {
            Oooo0OO(i);
            OoooO0(i, z, i2, z3);
        } else {
            this.OooOo = i;
            if (z3) {
                OooOOO0(i);
            }
            requestLayout();
        }
    }

    public void OoooOOO(boolean z, @InterfaceC0711Ka OooOO0O oooOO0O) {
        OoooOOo(z, oooOO0O, 2);
    }

    public void OoooOOo(boolean z, @InterfaceC0711Ka OooOO0O oooOO0O, int i) {
        boolean z2 = oooOO0O != null;
        boolean z3 = z2 != (this.oo000o != null);
        this.oo000o = oooOO0O;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.o00oO0O = z ? 2 : 1;
            this.o00oO0o = i;
        } else {
            this.o00oO0O = 0;
        }
        if (z3) {
            Oooo0O0();
        }
    }

    public void OoooOo0(int i, int i2) {
        OoooOoO(i, i2, 0);
    }

    public void OoooOoO(int i, int i2, int i3) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.OooOoo0;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.OooOoo ? this.OooOoo0.getCurrX() : this.OooOoo0.getStartX();
            this.OooOoo0.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            OooO(false);
            Oooo0O0();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fOooOOOO = f2 + (OooOOOO(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fOooOOOO / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i5) / ((f * this.OooOo0o.OooO0oo(this.OooOo)) + this.OooOooo)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.OooOoo = false;
        this.OooOoo0.startScroll(i4, scrollY, i5, i6, iMin);
        C1864jG.o000Oo0(this);
    }

    public final void OoooOoo() {
        if (this.o00oO0O != 0) {
            ArrayList<View> arrayList = this.o0ooOO0;
            if (arrayList == null) {
                this.o0ooOO0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.o0ooOO0.add(getChildAt(i));
            }
            Collections.sort(this.o0ooOO0, o00000oO);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        OooO0o oooO0oOooOo0o;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (oooO0oOooOo0o = OooOo0o(childAt)) != null && oooO0oOooOo0o.OooO0O0 == this.OooOo) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        OooO0o oooO0oOooOo0o;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (oooO0oOooOo0o = OooOo0o(childAt)) != null && oooO0oOooOo0o.OooO0O0 == this.OooOo) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0795OooO0oO c0795OooO0oO = (C0795OooO0oO) layoutParams;
        boolean zOooOoOO = c0795OooO0oO.OooO00o | OooOoOO(view);
        c0795OooO0oO.OooO00o = zOooOoOO;
        if (!this.Oooo0o) {
            super.addView(view, i, layoutParams);
        } else {
            if (zOooOoOO) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c0795OooO0oO.OooO0Oo = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.OooOo0o == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.Oooo0));
        }
        return i > 0 && scrollX < ((int) (((float) clientWidth) * this.Oooo0O0));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0795OooO0oO) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.OooOoo = true;
        if (this.OooOoo0.isFinished() || !this.OooOoo0.computeScrollOffset()) {
            OooO(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.OooOoo0.getCurrX();
        int currY = this.OooOoo0.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!Oooo00o(currX)) {
                this.OooOoo0.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C1864jG.o000Oo0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || OooOOoo(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        OooO0o oooO0oOooOo0o;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (oooO0oOooOo0o = OooOo0o(childAt)) != null && oooO0oOooOo0o.OooO0O0 == this.OooOo && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC1626fd abstractC1626fd;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC1626fd = this.OooOo0o) != null && abstractC1626fd.OooO0o0() > 1)) {
            if (!this.Oooooo.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.Oooo0 * width);
                this.Oooooo.setSize(height, width);
                zDraw = this.Oooooo.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.OoooooO.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.Oooo0O0 + 1.0f)) * width2);
                this.OoooooO.setSize(height2, width2);
                zDraw |= this.OoooooO.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.Oooooo.finish();
            this.OoooooO.finish();
        }
        if (zDraw) {
            C1864jG.o000Oo0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.Oooo000;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0795OooO0oO();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0795OooO0oO(getContext(), attributeSet);
    }

    @InterfaceC0711Ka
    public AbstractC1626fd getAdapter() {
        return this.OooOo0o;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.o00oO0O == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0795OooO0oO) this.o0ooOO0.get(i2).getLayoutParams()).OooO0o;
    }

    public int getCurrentItem() {
        return this.OooOo;
    }

    public int getOffscreenPageLimit() {
        return this.Oooo;
    }

    public int getPageMargin() {
        return this.OooOooo;
    }

    public OooOO0 o000oOoO(OooOO0 oooOO0) {
        OooOO0 oooOO1 = this.o00o0O;
        this.o00o0O = oooOO0;
        return oooOO1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Ooooooo = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.o0ooOOo);
        Scroller scroller = this.OooOoo0;
        if (scroller != null && !scroller.isFinished()) {
            this.OooOoo0.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.OooOooo <= 0 || this.Oooo000 == null || this.OooOo00.size() <= 0 || this.OooOo0o == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f2 = width;
        float f3 = this.OooOooo / f2;
        int i2 = 0;
        OooO0o oooO0o = this.OooOo00.get(0);
        float f4 = oooO0o.OooO0o0;
        int size = this.OooOo00.size();
        int i3 = oooO0o.OooO0O0;
        int i4 = this.OooOo00.get(size - 1).OooO0O0;
        while (i3 < i4) {
            while (true) {
                i = oooO0o.OooO0O0;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                oooO0o = this.OooOo00.get(i2);
            }
            if (i3 == i) {
                float f5 = oooO0o.OooO0o0;
                float f6 = oooO0o.OooO0Oo;
                f = (f5 + f6) * f2;
                f4 = f5 + f6 + f3;
            } else {
                float fOooO0oo = this.OooOo0o.OooO0oo(i3);
                f = (f4 + fOooO0oo) * f2;
                f4 += fOooO0oo + f3;
            }
            if (this.OooOooo + f > scrollX) {
                this.Oooo000.setBounds(Math.round(f), this.Oooo00O, Math.round(this.OooOooo + f), this.Oooo00o);
                this.Oooo000.draw(canvas);
            }
            if (f > scrollX + width) {
                return;
            }
            i3++;
            f3 = f3;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            OoooO00();
            return false;
        }
        if (action != 0) {
            if (this.OoooO00) {
                return true;
            }
            if (this.OoooO0) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.OoooOOo = x;
            this.o000oOoO = x;
            float y = motionEvent.getY();
            this.OoooOo0 = y;
            this.OoooOOO = y;
            this.OoooOoO = motionEvent.getPointerId(0);
            this.OoooO0 = false;
            this.OooOoo = true;
            this.OooOoo0.computeScrollOffset();
            if (this.o0ooOoO != 2 || Math.abs(this.OooOoo0.getFinalX() - this.OooOoo0.getCurrX()) <= this.OooooOO) {
                OooO(false);
                this.OoooO00 = false;
            } else {
                this.OooOoo0.abortAnimation();
                this.Oooo0oo = false;
                Oooo0O0();
                this.OoooO00 = true;
                Oooo(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.OoooOoO;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.o000oOoO;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.OoooOo0);
                if (f != 0.0f && !OooOoo(this.o000oOoO, f) && OooO0oO(this, false, (int) f, (int) x2, (int) y2)) {
                    this.o000oOoO = x2;
                    this.OoooOOO = y2;
                    this.OoooO0 = true;
                    return false;
                }
                int i2 = this.OoooOO0;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    this.OoooO00 = true;
                    Oooo(true);
                    setScrollState(1);
                    float f2 = this.OoooOOo;
                    float f3 = this.OoooOO0;
                    this.o000oOoO = f > 0.0f ? f2 + f3 : f2 - f3;
                    this.OoooOOO = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i2) {
                    this.OoooO0 = true;
                }
                if (this.OoooO00 && Oooo0(x2)) {
                    C1864jG.o000Oo0(this);
                }
            }
        } else if (action == 6) {
            OooOooo(motionEvent);
        }
        if (this.OoooOoo == null) {
            this.OoooOoo = VelocityTracker.obtain();
        }
        this.OoooOoo.addMovement(motionEvent);
        return this.OoooO00;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        OooO0o oooO0oOooOo0o;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0795OooO0oO c0795OooO0oO = (C0795OooO0oO) childAt.getLayoutParams();
                if (c0795OooO0oO.OooO00o) {
                    int i9 = c0795OooO0oO.OooO0O0;
                    int i10 = i9 & 7;
                    int i11 = i9 & C2517o00oO00O.OooOOOO;
                    if (i10 != 1) {
                        if (i10 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i11 != 16) {
                            if (i11 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i12 = paddingLeft + scrollX;
                            childAt.layout(i12, paddingTop, childAt.getMeasuredWidth() + i12, paddingTop + childAt.getMeasuredHeight());
                            i7++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i13 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i13;
                        int i14 = paddingLeft + scrollX;
                        childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i15 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i15;
                    if (i11 != 16) {
                        if (i11 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i11 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i16 = paddingLeft + scrollX;
                        childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i17 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i17;
                    int i18 = paddingLeft + scrollX;
                    childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, paddingTop + childAt.getMeasuredHeight());
                    i7++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i19 = (i5 - paddingLeft) - paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                C0795OooO0oO c0795OooO0oO2 = (C0795OooO0oO) childAt2.getLayoutParams();
                if (!c0795OooO0oO2.OooO00o && (oooO0oOooOo0o = OooOo0o(childAt2)) != null) {
                    float f = i19;
                    int i21 = ((int) (oooO0oOooOo0o.OooO0o0 * f)) + paddingLeft;
                    if (c0795OooO0oO2.OooO0Oo) {
                        c0795OooO0oO2.OooO0Oo = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c0795OooO0oO2.OooO0OO), 1073741824), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i21, paddingTop, childAt2.getMeasuredWidth() + i21, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.Oooo00O = paddingTop;
        this.Oooo00o = i6 - paddingBottom;
        this.o00O0O = i7;
        if (this.Ooooooo) {
            z2 = false;
            OoooO0(this.OooOo, false, 0, false);
        } else {
            z2 = false;
        }
        this.Ooooooo = z2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae A[SYNTHETIC] */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C0795OooO0oO c0795OooO0oO;
        C0795OooO0oO c0795OooO0oO2;
        int i3;
        int i4;
        int i5;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.OoooO = Math.min(measuredWidth / 10, this.OoooO0O);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            boolean z = true;
            int i7 = 1073741824;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (c0795OooO0oO2 = (C0795OooO0oO) childAt.getLayoutParams()) != null && c0795OooO0oO2.OooO00o) {
                int i8 = c0795OooO0oO2.OooO0O0;
                int i9 = i8 & 7;
                int i10 = i8 & C2517o00oO00O.OooOOOO;
                boolean z2 = i10 == 48 || i10 == 80;
                if (i9 != 3 && i9 != 5) {
                    z = false;
                }
                int i11 = Integer.MIN_VALUE;
                if (z2) {
                    i11 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                    i4 = ((ViewGroup.LayoutParams) c0795OooO0oO2).width;
                    if (i4 != -2) {
                        if (i4 == -1) {
                            i4 = paddingLeft;
                        }
                        i11 = 1073741824;
                    } else {
                        i4 = paddingLeft;
                    }
                    i5 = ((ViewGroup.LayoutParams) c0795OooO0oO2).height;
                    if (i5 != -2) {
                        i5 = measuredHeight;
                        i7 = i3;
                    } else if (i5 == -1) {
                        i5 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                    if (z2) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i4 = ((ViewGroup.LayoutParams) c0795OooO0oO2).width;
                if (i4 != -2) {
                    if (i4 == -1) {
                        i4 = paddingLeft;
                    }
                    i11 = 1073741824;
                } else {
                    i4 = paddingLeft;
                }
                i5 = ((ViewGroup.LayoutParams) c0795OooO0oO2).height;
                if (i5 != -2) {
                    i5 = measuredHeight;
                    i7 = i3;
                } else if (i5 == -1) {
                    i5 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i6++;
        }
        this.Oooo0OO = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.Oooo0o0 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.Oooo0o = true;
        Oooo0O0();
        this.Oooo0o = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c0795OooO0oO = (C0795OooO0oO) childAt2.getLayoutParams()) == null || !c0795OooO0oO.OooO00o)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0795OooO0oO.OooO0OO), 1073741824), this.Oooo0o0);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        OooO0o oooO0oOooOo0o;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (oooO0oOooOo0o = OooOo0o(childAt)) != null && oooO0oOooOo0o.OooO0O0 == this.OooOo && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof OooOOO0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooOOO0 oooOOO0 = (OooOOO0) parcelable;
        super.onRestoreInstanceState(oooOOO0.OooO00o());
        AbstractC1626fd abstractC1626fd = this.OooOo0o;
        if (abstractC1626fd != null) {
            abstractC1626fd.OooOOO(oooOOO0.OooOo0O, oooOOO0.OooOo0o);
            OoooO(oooOOO0.OooOo0, false, true);
        } else {
            this.OooOoO0 = oooOOO0.OooOo0;
            this.OooOoO = oooOOO0.OooOo0O;
            this.OooOoOO = oooOOO0.OooOo0o;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        OooOOO0 oooOOO0 = new OooOOO0(super.onSaveInstanceState());
        oooOOO0.OooOo0 = this.OooOo;
        AbstractC1626fd abstractC1626fd = this.OooOo0o;
        if (abstractC1626fd != null) {
            oooOOO0.OooOo0O = abstractC1626fd.OooOOOO();
        }
        return oooOOO0;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.OooOooo;
            Oooo0o0(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0152  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC1626fd abstractC1626fd;
        int pointerId;
        if (this.OooooOo) {
            return true;
        }
        boolean zOoooO00 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC1626fd = this.OooOo0o) == null || abstractC1626fd.OooO0o0() == 0) {
            return false;
        }
        if (this.OoooOoo == null) {
            this.OoooOoo = VelocityTracker.obtain();
        }
        this.OoooOoo.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.OoooO00) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.OoooOoO);
                        if (iFindPointerIndex == -1) {
                            zOoooO00 = OoooO00();
                        } else {
                            float x = motionEvent.getX(iFindPointerIndex);
                            float fAbs = Math.abs(x - this.o000oOoO);
                            float y = motionEvent.getY(iFindPointerIndex);
                            float fAbs2 = Math.abs(y - this.OoooOOO);
                            if (fAbs > this.OoooOO0 && fAbs > fAbs2) {
                                this.OoooO00 = true;
                                Oooo(true);
                                float f = this.OoooOOo;
                                this.o000oOoO = x - f > 0.0f ? f + this.OoooOO0 : f - this.OoooOO0;
                                this.OoooOOO = y;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.OoooO00) {
                        zOoooO00 = Oooo0(motionEvent.getX(motionEvent.findPointerIndex(this.OoooOoO)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.o000oOoO = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        OooOooo(motionEvent);
                        this.o000oOoO = motionEvent.getX(motionEvent.findPointerIndex(this.OoooOoO));
                    }
                } else if (this.OoooO00) {
                    OoooO0(this.OooOo, true, 0, false);
                    zOoooO00 = OoooO00();
                }
            } else if (this.OoooO00) {
                VelocityTracker velocityTracker = this.OoooOoo;
                velocityTracker.computeCurrentVelocity(1000, this.Ooooo0o);
                int xVelocity = (int) velocityTracker.getXVelocity(this.OoooOoO);
                this.Oooo0oo = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                OooO0o oooO0oOooOo = OooOo();
                float f2 = clientWidth;
                OoooOO0(OooOO0O(oooO0oOooOo.OooO0O0, ((scrollX / f2) - oooO0oOooOo.OooO0o0) / (oooO0oOooOo.OooO0Oo + (this.OooOooo / f2)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.OoooOoO)) - this.OoooOOo)), true, true, xVelocity);
                zOoooO00 = OoooO00();
            }
            if (zOoooO00) {
                C1864jG.o000Oo0(this);
            }
            return true;
        }
        this.OooOoo0.abortAnimation();
        this.Oooo0oo = false;
        Oooo0O0();
        float x2 = motionEvent.getX();
        this.OoooOOo = x2;
        this.o000oOoO = x2;
        float y2 = motionEvent.getY();
        this.OoooOo0 = y2;
        this.OoooOOO = y2;
        pointerId = motionEvent.getPointerId(0);
        this.OoooOoO = pointerId;
        if (zOoooO00) {
            C1864jG.o000Oo0(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.Oooo0o) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(@InterfaceC0711Ka AbstractC1626fd abstractC1626fd) {
        AbstractC1626fd abstractC1626fd2 = this.OooOo0o;
        if (abstractC1626fd2 != null) {
            abstractC1626fd2.OooOOo(null);
            this.OooOo0o.OooOo00(this);
            for (int i = 0; i < this.OooOo00.size(); i++) {
                OooO0o oooO0o = this.OooOo00.get(i);
                this.OooOo0o.OooO0O0(this, oooO0o.OooO0O0, oooO0o.OooO00o);
            }
            this.OooOo0o.OooO0Oo(this);
            this.OooOo00.clear();
            Oooo0o();
            this.OooOo = 0;
            scrollTo(0, 0);
        }
        AbstractC1626fd abstractC1626fd3 = this.OooOo0o;
        this.OooOo0o = abstractC1626fd;
        this.OooOOoo = 0;
        if (abstractC1626fd != null) {
            if (this.OooOooO == null) {
                this.OooOooO = new C0797OooOO0o();
            }
            this.OooOo0o.OooOOo(this.OooOooO);
            this.Oooo0oo = false;
            boolean z = this.Ooooooo;
            this.Ooooooo = true;
            this.OooOOoo = this.OooOo0o.OooO0o0();
            if (this.OooOoO0 >= 0) {
                this.OooOo0o.OooOOO(this.OooOoO, this.OooOoOO);
                OoooO(this.OooOoO0, false, true);
                this.OooOoO0 = -1;
                this.OooOoO = null;
                this.OooOoOO = null;
            } else if (z) {
                requestLayout();
            } else {
                Oooo0O0();
            }
        }
        List<OooO> list = this.o00ooo;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.o00ooo.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.o00ooo.get(i2).OooO0Oo(this, abstractC1626fd3, abstractC1626fd);
        }
    }

    public void setCurrentItem(int i) {
        this.Oooo0oo = false;
        OoooO(i, !this.Ooooooo, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("Requested offscreen page limit ");
            sb.append(i);
            sb.append(" too small; defaulting to ");
            sb.append(1);
            i = 1;
        }
        if (i != this.Oooo) {
            this.Oooo = i;
            Oooo0O0();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(OooOO0 oooOO0) {
        this.o00Ooo = oooOO0;
    }

    public void setPageMargin(int i) {
        int i2 = this.OooOooo;
        this.OooOooo = i;
        int width = getWidth();
        Oooo0o0(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(@InterfaceC3612oOOOo00 int i) {
        setPageMarginDrawable(C3284oO0O0oO.OooOO0o(getContext(), i));
    }

    public void setScrollState(int i) {
        if (this.o0ooOoO == i) {
            return;
        }
        this.o0ooOoO = i;
        if (this.oo000o != null) {
            OooOOOo(i != 0);
        }
        OooOOO(i);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.Oooo000;
    }

    public NG(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo00 = new ArrayList<>();
        this.OooOo0 = new OooO0o();
        this.OooOo0O = new Rect();
        this.OooOoO0 = -1;
        this.OooOoO = null;
        this.OooOoOO = null;
        this.Oooo0 = -3.4028235E38f;
        this.Oooo0O0 = Float.MAX_VALUE;
        this.Oooo = 1;
        this.OoooOoO = -1;
        this.Ooooooo = true;
        this.o0OoOo0 = false;
        this.o0ooOOo = new OooO0OO();
        this.o0ooOoO = 0;
        OooOoO();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setPageMarginDrawable(@InterfaceC0711Ka Drawable drawable) {
        this.Oooo000 = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public static class OooOOO implements OooOO0 {
        @Override // com.ninja.engine.NG.OooOO0
        public void OooO0O0(int i) {
        }

        @Override // com.ninja.engine.NG.OooOO0
        public void OooO0OO(int i) {
        }

        @Override // com.ninja.engine.NG.OooOO0
        public void OooO00o(int i, float f, int i2) {
        }
    }
}
