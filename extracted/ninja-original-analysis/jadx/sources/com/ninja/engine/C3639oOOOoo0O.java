package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3639oOOOoo0O extends ViewGroup implements InterfaceC4968pc {
    public static final String OooooO0 = "DrawerLayout";
    public static final int OooooOo = 0;
    public static final int Oooooo = 2;
    public static final int Oooooo0 = 1;
    public static final int OoooooO = 0;
    public static final int Ooooooo = 1;
    public static final int o00O0O = 64;
    public static final int o00Oo0 = -1728053248;
    public static final int o00Ooo = 160;
    public static final int o00o0O = 400;
    public static final float o00oO0o = 1.0f;
    public static final boolean o00ooo = false;
    public static boolean o0OOO0o = false;
    public static final int o0OoOo0 = 2;
    public static final boolean o0ooOO0;
    public static final boolean o0ooOOo;
    public static final String o0ooOoO = "androidx.drawerlayout.widget.DrawerLayout";
    public static final boolean oo000o = true;
    public static final int ooOO = 3;
    public final C3640OooO0Oo OooOOoo;
    public Paint OooOo;
    public int OooOo0;
    public float OooOo00;
    public int OooOo0O;
    public float OooOo0o;
    public final C3145oG OooOoO;
    public final C3145oG OooOoO0;
    public final OooO OooOoOO;
    public int OooOoo;
    public final OooO OooOoo0;
    public boolean OooOooO;
    public boolean OooOooo;
    public Drawable Oooo;
    public int Oooo0;
    public int Oooo000;
    public int Oooo00O;
    public int Oooo00o;
    public boolean Oooo0O0;

    @InterfaceC0711Ka
    public InterfaceC3641OooO0o0 Oooo0OO;
    public float Oooo0o;
    public List<InterfaceC3641OooO0o0> Oooo0o0;
    public float Oooo0oO;
    public Drawable Oooo0oo;
    public Object OoooO;
    public CharSequence OoooO0;
    public Drawable OoooO00;
    public CharSequence OoooO0O;
    public boolean OoooOO0;
    public Drawable OoooOOO;
    public Drawable OoooOOo;
    public Drawable OoooOo0;
    public final ArrayList<View> OoooOoO;
    public Rect OoooOoo;
    public Matrix Ooooo00;
    public final InterfaceC2257o0000o Ooooo0o;
    public Drawable o000oOoO;
    public static final int[] OooooOO = {android.R.attr.colorPrimaryDark};
    public static final int[] o00oO0O = {android.R.attr.layout_gravity};

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO */
    public class OooO extends C3145oG.OooO0OO {
        public final int OooO00o;
        public C3145oG OooO0O0;
        public final Runnable OooO0OO = new OooO00o();

        /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO$OooO00o */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OooO.this.OooOOOO();
            }
        }

        public OooO(int i) {
            this.OooO00o = i;
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooO(View view, int i) {
            ((OooO0o) view.getLayoutParams()).OooO0OO = false;
            OooOOO();
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO00o(View view, int i, int i2) {
            int width;
            int width2;
            if (C3639oOOOoo0O.this.OooO0OO(view, 3)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = C3639oOOOoo0O.this.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i, width));
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO0O0(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public int OooO0Oo(View view) {
            if (C3639oOOOoo0O.this.OooOooo(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooO0o(int i, int i2) {
            C3639oOOOoo0O c3639oOOOoo0O;
            int i3;
            if ((i & 1) == 1) {
                c3639oOOOoo0O = C3639oOOOoo0O.this;
                i3 = 3;
            } else {
                c3639oOOOoo0O = C3639oOOOoo0O.this;
                i3 = 5;
            }
            View viewOooOOO = c3639oOOOoo0O.OooOOO(i3);
            if (viewOooOOO == null || C3639oOOOoo0O.this.OooOOo(viewOooOOO) != 0) {
                return;
            }
            this.OooO0O0.OooO0Oo(viewOooOOO, i2);
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public boolean OooO0oO(int i) {
            return false;
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooO0oo(int i, int i2) {
            C3639oOOOoo0O.this.postDelayed(this.OooO0OO, 160L);
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0(int i) {
            C3639oOOOoo0O.this.Ooooo00(i, this.OooO0O0.OooOoO());
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0O(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (C3639oOOOoo0O.this.OooO0OO(view, 3) ? i + width : C3639oOOOoo0O.this.getWidth() - i) / width;
            C3639oOOOoo0O.this.OoooOo0(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            C3639oOOOoo0O.this.invalidate();
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public void OooOO0o(View view, float f, float f2) {
            int i;
            float fOooOo0 = C3639oOOOoo0O.this.OooOo0(view);
            int width = view.getWidth();
            if (C3639oOOOoo0O.this.OooO0OO(view, 3)) {
                i = (f > 0.0f || (f == 0.0f && fOooOo0 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = C3639oOOOoo0O.this.getWidth();
                if (f < 0.0f || (f == 0.0f && fOooOo0 > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.OooO0O0.o000oOoO(i, view.getTop());
            C3639oOOOoo0O.this.invalidate();
        }

        public final void OooOOO() {
            View viewOooOOO = C3639oOOOoo0O.this.OooOOO(this.OooO00o == 3 ? 5 : 3);
            if (viewOooOOO != null) {
                C3639oOOOoo0O.this.OooO0o(viewOooOOO);
            }
        }

        @Override // com.ninja.engine.C3145oG.OooO0OO
        public boolean OooOOO0(View view, int i) {
            return C3639oOOOoo0O.this.OooOooo(view) && C3639oOOOoo0O.this.OooO0OO(view, this.OooO00o) && C3639oOOOoo0O.this.OooOOo(view) == 0;
        }

        public void OooOOOO() {
            View viewOooOOO;
            int width;
            int iOooOoo0 = this.OooO0O0.OooOoo0();
            boolean z = this.OooO00o == 3;
            if (z) {
                viewOooOOO = C3639oOOOoo0O.this.OooOOO(3);
                width = (viewOooOOO != null ? -viewOooOOO.getWidth() : 0) + iOooOoo0;
            } else {
                viewOooOOO = C3639oOOOoo0O.this.OooOOO(5);
                width = C3639oOOOoo0O.this.getWidth() - iOooOoo0;
            }
            if (viewOooOOO != null) {
                if (((!z || viewOooOOO.getLeft() >= width) && (z || viewOooOOO.getLeft() <= width)) || C3639oOOOoo0O.this.OooOOo(viewOooOOO) != 0) {
                    return;
                }
                OooO0o oooO0o = (OooO0o) viewOooOOO.getLayoutParams();
                this.OooO0O0.OoooOOo(viewOooOOO, width, viewOooOOO.getTop());
                oooO0o.OooO0OO = true;
                C3639oOOOoo0O.this.invalidate();
                OooOOO();
                C3639oOOOoo0O.this.OooO0O0();
            }
        }

        public void OooOOOo() {
            C3639oOOOoo0O.this.removeCallbacks(this.OooO0OO);
        }

        public void OooOOo0(C3145oG c3145oG) {
            this.OooO0O0 = c3145oG;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO00o */
    public class OooO00o implements InterfaceC2257o0000o {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC2257o0000o
        public boolean OooO00o(@InterfaceC1485da View view, @InterfaceC0711Ka InterfaceC2257o0000o.OooO00o oooO00o) {
            if (!C3639oOOOoo0O.this.OooOooO(view) || C3639oOOOoo0O.this.OooOOo(view) == 2) {
                return false;
            }
            C3639oOOOoo0O.this.OooO0o(view);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO0O0 */
    public class OooO0O0 implements View.OnApplyWindowInsetsListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((C3639oOOOoo0O) view).OoooO0O(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO0OO */
    public class OooO0OO extends C0918OoooOOo {
        public final Rect OooO0Oo = new Rect();

        public OooO0OO() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooO(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (C3639oOOOoo0O.o0ooOO0 || C3639oOOOoo0O.OooOoOO(view)) {
                return super.OooO(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooO00o(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.OooO00o(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewOooOOOo = C3639oOOOoo0O.this.OooOOOo();
            if (viewOooOOOo == null) {
                return true;
            }
            CharSequence charSequenceOooOOoo = C3639oOOOoo0O.this.OooOOoo(C3639oOOOoo0O.this.OooOo00(viewOooOOOo));
            if (charSequenceOooOOoo == null) {
                return true;
            }
            text.add(charSequenceOooOOoo);
            return true;
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0o(View view, AccessibilityEvent accessibilityEvent) {
            super.OooO0o(view, accessibilityEvent);
            accessibilityEvent.setClassName(C3639oOOOoo0O.o0ooOoO);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            if (C3639oOOOoo0O.o0ooOO0) {
                super.OooO0oO(view, c2247o0000OOO);
            } else {
                C2247o0000OOO c2247o0000OOOO0000O00 = C2247o0000OOO.o0000O00(c2247o0000OOO);
                super.OooO0oO(view, c2247o0000OOOO0000O00);
                c2247o0000OOO.o000o0OO(view);
                Object objO00Ooo = C1864jG.o00Ooo(view);
                if (objO00Ooo instanceof View) {
                    c2247o0000OOO.o000OoOo((View) objO00Ooo);
                }
                OooOOOO(c2247o0000OOO, c2247o0000OOOO0000O00);
                c2247o0000OOOO0000O00.o0000O0();
                OooOOO(c2247o0000OOO, (ViewGroup) view);
            }
            c2247o0000OOO.o0000oOO(C3639oOOOoo0O.o0ooOoO);
            c2247o0000OOO.o000O0(false);
            c2247o0000OOO.o000O0Oo(false);
            c2247o0000OOO.o000OO(C2247o0000OOO.OooO00o.OooO0o);
            c2247o0000OOO.o000OO(C2247o0000OOO.OooO00o.OooO0oO);
        }

        public final void OooOOO(C2247o0000OOO c2247o0000OOO, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (C3639oOOOoo0O.OooOoOO(childAt)) {
                    c2247o0000OOO.OooO0OO(childAt);
                }
            }
        }

        public final void OooOOOO(C2247o0000OOO c2247o0000OOO, C2247o0000OOO c2247o0000OOO2) {
            Rect rect = this.OooO0Oo;
            c2247o0000OOO2.OooOo00(rect);
            c2247o0000OOO.o0000o0(rect);
            c2247o0000OOO.o000ooo0(c2247o0000OOO2.o0000Ooo());
            c2247o0000OOO.o000Oo(c2247o0000OOO2.OoooO0O());
            c2247o0000OOO.o0000oOO(c2247o0000OOO2.OooOoO0());
            c2247o0000OOO.o000O000(c2247o0000OOO2.OooOooO());
            c2247o0000OOO.o000O00(c2247o0000OOO2.o0OOO0o());
            c2247o0000OOO.o000O0Oo(c2247o0000OOO2.o0OO00O());
            c2247o0000OOO.o0000OOo(c2247o0000OOO2.o00o0O());
            c2247o0000OOO.o000o0O0(c2247o0000OOO2.o00000O());
            c2247o0000OOO.OooO00o(c2247o0000OOO2.OooOOOo());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3640OooO0Oo extends C0918OoooOOo {
        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            if (C3639oOOOoo0O.OooOoOO(view)) {
                return;
            }
            c2247o0000OOO.o000OoOo(null);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO0o */
    public static class OooO0o extends ViewGroup.MarginLayoutParams {
        public static final int OooO0o = 2;
        public static final int OooO0o0 = 1;
        public static final int OooO0oO = 4;
        public int OooO00o;
        public float OooO0O0;
        public boolean OooO0OO;
        public int OooO0Oo;

        public OooO0o(int i, int i2) {
            super(i, i2);
            this.OooO00o = 0;
        }

        public OooO0o(int i, int i2, int i3) {
            this(i, i2);
            this.OooO00o = i3;
        }

        public OooO0o(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO00o = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3639oOOOoo0O.o00oO0O);
            this.OooO00o = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public OooO0o(@InterfaceC1485da ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO00o = 0;
        }

        public OooO0o(@InterfaceC1485da ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.OooO00o = 0;
        }

        public OooO0o(@InterfaceC1485da OooO0o oooO0o) {
            super((ViewGroup.MarginLayoutParams) oooO0o);
            this.OooO00o = 0;
            this.OooO00o = oooO0o.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC3641OooO0o0 {
        void OooO00o(@InterfaceC1485da View view);

        void OooO0O0(@InterfaceC1485da View view);

        void OooO0OO(int i);

        void OooO0Oo(@InterfaceC1485da View view, float f);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO0oO, reason: case insensitive filesystem */
    public static class C3642OooO0oO extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<C3642OooO0oO> CREATOR = new OooO00o();
        public int OooOo;
        public int OooOo0;
        public int OooOo0O;
        public int OooOo0o;
        public int OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO0oO$OooO00o */
        public class OooO00o implements Parcelable.ClassLoaderCreator<C3642OooO0oO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C3642OooO0oO createFromParcel(Parcel parcel) {
                return new C3642OooO0oO(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C3642OooO0oO createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C3642OooO0oO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public C3642OooO0oO[] newArray(int i) {
                return new C3642OooO0oO[i];
            }
        }

        public C3642OooO0oO(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = 0;
            this.OooOo0 = parcel.readInt();
            this.OooOo0O = parcel.readInt();
            this.OooOo0o = parcel.readInt();
            this.OooOo = parcel.readInt();
            this.OooOoO0 = parcel.readInt();
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOo0);
            parcel.writeInt(this.OooOo0O);
            parcel.writeInt(this.OooOo0o);
            parcel.writeInt(this.OooOo);
            parcel.writeInt(this.OooOoO0);
        }

        public C3642OooO0oO(@InterfaceC1485da Parcelable parcelable) {
            super(parcelable);
            this.OooOo0 = 0;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        o0ooOO0 = true;
        o0ooOOo = true;
        o0OOO0o = i >= 29;
    }

    public C3639oOOOoo0O(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static boolean OooOo(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    public static String OooOo0o(int i) {
        if ((i & 3) == 3) {
            return "LEFT";
        }
        return (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    public static boolean OooOoOO(View view) {
        return (C1864jG.OoooOOo(view) == 4 || C1864jG.OoooOOo(view) == 2) ? false : true;
    }

    public void OooO(boolean z) {
        int childCount = getChildCount();
        boolean zOoooOOo = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            OooO0o oooO0o = (OooO0o) childAt.getLayoutParams();
            if (OooOooo(childAt) && (!z || oooO0o.OooO0OO)) {
                zOoooOOo |= OooO0OO(childAt, 3) ? this.OooOoO0.OoooOOo(childAt, -childAt.getWidth(), childAt.getTop()) : this.OooOoO.OoooOOo(childAt, getWidth(), childAt.getTop());
                oooO0o.OooO0OO = false;
            }
        }
        this.OooOoOO.OooOOOo();
        this.OooOoo0.OooOOOo();
        if (zOoooOOo) {
            invalidate();
        }
    }

    public void OooO00o(@InterfaceC1485da InterfaceC3641OooO0o0 interfaceC3641OooO0o0) {
        if (interfaceC3641OooO0o0 == null) {
            return;
        }
        if (this.Oooo0o0 == null) {
            this.Oooo0o0 = new ArrayList();
        }
        this.Oooo0o0.add(interfaceC3641OooO0o0);
    }

    public void OooO0O0() {
        if (this.Oooo0O0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.Oooo0O0 = true;
    }

    public boolean OooO0OO(View view, int i) {
        return (OooOo00(view) & i) == i;
    }

    public void OooO0Oo(int i) {
        OooO0o0(i, true);
    }

    public void OooO0o(@InterfaceC1485da View view) {
        OooO0oO(view, true);
    }

    public void OooO0o0(int i, boolean z) {
        View viewOooOOO = OooOOO(i);
        if (viewOooOOO != null) {
            OooO0oO(viewOooOOO, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + OooOo0o(i));
    }

    public void OooO0oO(@InterfaceC1485da View view, boolean z) {
        C3145oG c3145oG;
        int width;
        if (!OooOooo(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        OooO0o oooO0o = (OooO0o) view.getLayoutParams();
        if (this.OooOooo) {
            oooO0o.OooO0O0 = 0.0f;
            oooO0o.OooO0Oo = 0;
        } else if (z) {
            oooO0o.OooO0Oo |= 4;
            if (OooO0OO(view, 3)) {
                c3145oG = this.OooOoO0;
                width = -view.getWidth();
            } else {
                c3145oG = this.OooOoO;
                width = getWidth();
            }
            c3145oG.OoooOOo(view, width, view.getTop());
        } else {
            Oooo0O0(view, 0.0f);
            Ooooo00(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void OooO0oo() {
        OooO(false);
    }

    public void OooOO0(View view) {
        View rootView;
        OooO0o oooO0o = (OooO0o) view.getLayoutParams();
        if ((oooO0o.OooO0Oo & 1) == 1) {
            oooO0o.OooO0Oo = 0;
            List<InterfaceC3641OooO0o0> list = this.Oooo0o0;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.Oooo0o0.get(size).OooO0O0(view);
                }
            }
            OoooOoo(view, false);
            OoooOoO(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    public void OooOO0O(View view) {
        OooO0o oooO0o = (OooO0o) view.getLayoutParams();
        if ((oooO0o.OooO0Oo & 1) == 0) {
            oooO0o.OooO0Oo = 1;
            List<InterfaceC3641OooO0o0> list = this.Oooo0o0;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.Oooo0o0.get(size).OooO00o(view);
                }
            }
            OoooOoo(view, true);
            OoooOoO(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void OooOO0o(View view, float f) {
        List<InterfaceC3641OooO0o0> list = this.Oooo0o0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.Oooo0o0.get(size).OooO0Oo(view, f);
            }
        }
    }

    public View OooOOO(int i) {
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(i, C1864jG.Ooooo0o(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((OooOo00(childAt) & 7) == iOooO0Oo) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean OooOOO0(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventOooOo0O = OooOo0O(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventOooOo0O);
            motionEventOooOo0O.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    public View OooOOOO() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((OooO0o) childAt.getLayoutParams()).OooO0Oo & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View OooOOOo() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (OooOooo(childAt) && Oooo00O(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int OooOOo(@InterfaceC1485da View view) {
        if (OooOooo(view)) {
            return OooOOo0(((OooO0o) view.getLayoutParams()).OooO00o);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public int OooOOo0(int i) {
        int iOoooo0o = C1864jG.Ooooo0o(this);
        if (i == 3) {
            int i2 = this.Oooo000;
            if (i2 != 3) {
                return i2;
            }
            int i3 = iOoooo0o == 0 ? this.Oooo00o : this.Oooo0;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.Oooo00O;
            if (i4 != 3) {
                return i4;
            }
            int i5 = iOoooo0o == 0 ? this.Oooo0 : this.Oooo00o;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.Oooo00o;
            if (i6 != 3) {
                return i6;
            }
            int i7 = iOoooo0o == 0 ? this.Oooo000 : this.Oooo00O;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.Oooo0;
        if (i8 != 3) {
            return i8;
        }
        int i9 = iOoooo0o == 0 ? this.Oooo00O : this.Oooo000;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    @InterfaceC0711Ka
    public CharSequence OooOOoo(int i) {
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(i, C1864jG.Ooooo0o(this));
        if (iOooO0Oo == 3) {
            return this.OoooO0;
        }
        if (iOooO0Oo == 5) {
            return this.OoooO0O;
        }
        return null;
    }

    public float OooOo0(View view) {
        return ((OooO0o) view.getLayoutParams()).OooO0O0;
    }

    public int OooOo00(View view) {
        return C4373oo0oo0oo.OooO0Oo(((OooO0o) view.getLayoutParams()).OooO00o, C1864jG.Ooooo0o(this));
    }

    public final MotionEvent OooOo0O(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.Ooooo00 == null) {
                this.Ooooo00 = new Matrix();
            }
            matrix.invert(this.Ooooo00);
            motionEventObtain.transform(this.Ooooo00);
        }
        return motionEventObtain;
    }

    public final boolean OooOoO() {
        return OooOOOo() != null;
    }

    public final boolean OooOoO0() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((OooO0o) getChildAt(i).getLayoutParams()).OooO0OO) {
                return true;
            }
        }
        return false;
    }

    public boolean OooOoo(int i) {
        View viewOooOOO = OooOOO(i);
        if (viewOooOOO != null) {
            return OooOooO(viewOooOOO);
        }
        return false;
    }

    public boolean OooOoo0(View view) {
        return ((OooO0o) view.getLayoutParams()).OooO00o == 0;
    }

    public boolean OooOooO(@InterfaceC1485da View view) {
        if (OooOooo(view)) {
            return (((OooO0o) view.getLayoutParams()).OooO0Oo & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean OooOooo(View view) {
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(((OooO0o) view.getLayoutParams()).OooO00o, C1864jG.Ooooo0o(view));
        return ((iOooO0Oo & 3) == 0 && (iOooO0Oo & 5) == 0) ? false : true;
    }

    public final Drawable Oooo() {
        int iOoooo0o = C1864jG.Ooooo0o(this);
        if (iOoooo0o == 0) {
            Drawable drawable = this.o000oOoO;
            if (drawable != null) {
                Oooo0(drawable, iOoooo0o);
                return this.o000oOoO;
            }
        } else {
            Drawable drawable2 = this.OoooOOO;
            if (drawable2 != null) {
                Oooo0(drawable2, iOoooo0o);
                return this.OoooOOO;
            }
        }
        return this.OoooOOo;
    }

    public final void Oooo0(Drawable drawable, int i) {
        if (drawable == null || !C3603oOOOOoO.OooO0oo(drawable)) {
            return;
        }
        C3603oOOOOoO.OooOOO0(drawable, i);
    }

    public boolean Oooo000(int i) {
        View viewOooOOO = OooOOO(i);
        if (viewOooOOO != null) {
            return Oooo00O(viewOooOOO);
        }
        return false;
    }

    public boolean Oooo00O(@InterfaceC1485da View view) {
        if (OooOooo(view)) {
            return ((OooO0o) view.getLayoutParams()).OooO0O0 > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public final boolean Oooo00o(float f, float f2, View view) {
        if (this.OoooOoo == null) {
            this.OoooOoo = new Rect();
        }
        view.getHitRect(this.OoooOoo);
        return this.OoooOoo.contains((int) f, (int) f2);
    }

    public void Oooo0O0(View view, float f) {
        float fOooOo0 = OooOo0(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (fOooOo0 * width));
        if (!OooO0OO(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        OoooOo0(view, f);
    }

    public void Oooo0OO(int i) {
        Oooo0o0(i, true);
    }

    public void Oooo0o(@InterfaceC1485da View view) {
        Oooo0oO(view, true);
    }

    public void Oooo0o0(int i, boolean z) {
        View viewOooOOO = OooOOO(i);
        if (viewOooOOO != null) {
            Oooo0oO(viewOooOOO, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + OooOo0o(i));
    }

    public void Oooo0oO(@InterfaceC1485da View view, boolean z) {
        if (!OooOooo(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        OooO0o oooO0o = (OooO0o) view.getLayoutParams();
        if (this.OooOooo) {
            oooO0o.OooO0O0 = 1.0f;
            oooO0o.OooO0Oo = 1;
            OoooOoo(view, true);
            OoooOoO(view);
        } else if (z) {
            oooO0o.OooO0Oo |= 2;
            if (OooO0OO(view, 3)) {
                this.OooOoO0.OoooOOo(view, 0, view.getTop());
            } else {
                this.OooOoO.OoooOOo(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            Oooo0O0(view, 1.0f);
            Ooooo00(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void Oooo0oo(@InterfaceC1485da InterfaceC3641OooO0o0 interfaceC3641OooO0o0) {
        List<InterfaceC3641OooO0o0> list;
        if (interfaceC3641OooO0o0 == null || (list = this.Oooo0o0) == null) {
            return;
        }
        list.remove(interfaceC3641OooO0o0);
    }

    public void OoooO(int i, int i2) {
        View viewOooOOO;
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(i2, C1864jG.Ooooo0o(this));
        if (i2 == 3) {
            this.Oooo000 = i;
        } else if (i2 == 5) {
            this.Oooo00O = i;
        } else if (i2 == 8388611) {
            this.Oooo00o = i;
        } else if (i2 == 8388613) {
            this.Oooo0 = i;
        }
        if (i != 0) {
            (iOooO0Oo == 3 ? this.OooOoO0 : this.OooOoO).OooO0OO();
        }
        if (i != 1) {
            if (i == 2 && (viewOooOOO = OooOOO(iOooO0Oo)) != null) {
                Oooo0o(viewOooOOO);
                return;
            }
            return;
        }
        View viewOooOOO2 = OooOOO(iOooO0Oo);
        if (viewOooOOO2 != null) {
            OooO0o(viewOooOOO2);
        }
    }

    public final void OoooO0() {
        if (o0ooOOo) {
            return;
        }
        this.Oooo = Oooo();
        this.OoooO00 = OoooO00();
    }

    public final Drawable OoooO00() {
        int iOoooo0o = C1864jG.Ooooo0o(this);
        if (iOoooo0o == 0) {
            Drawable drawable = this.OoooOOO;
            if (drawable != null) {
                Oooo0(drawable, iOoooo0o);
                return this.OoooOOO;
            }
        } else {
            Drawable drawable2 = this.o000oOoO;
            if (drawable2 != null) {
                Oooo0(drawable2, iOoooo0o);
                return this.o000oOoO;
            }
        }
        return this.OoooOo0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OoooO0O(Object obj, boolean z) {
        this.OoooO = obj;
        this.OoooOO0 = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    public void OoooOO0(int i, @InterfaceC1485da View view) {
        if (OooOooo(view)) {
            OoooO(i, ((OooO0o) view.getLayoutParams()).OooO00o);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void OoooOOO(Drawable drawable, int i) {
        if (o0ooOOo) {
            return;
        }
        if ((i & C4373oo0oo0oo.OooO0O0) == 8388611) {
            this.o000oOoO = drawable;
        } else if ((i & 8388613) == 8388613) {
            this.OoooOOO = drawable;
        } else if ((i & 3) == 3) {
            this.OoooOOo = drawable;
        } else if ((i & 5) != 5) {
            return;
        } else {
            this.OoooOo0 = drawable;
        }
        OoooO0();
        invalidate();
    }

    public void OoooOOo(int i, @InterfaceC0711Ka CharSequence charSequence) {
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(i, C1864jG.Ooooo0o(this));
        if (iOooO0Oo == 3) {
            this.OoooO0 = charSequence;
        } else if (iOooO0Oo == 5) {
            this.OoooO0O = charSequence;
        }
    }

    public void OoooOo0(View view, float f) {
        OooO0o oooO0o = (OooO0o) view.getLayoutParams();
        if (f == oooO0o.OooO0O0) {
            return;
        }
        oooO0o.OooO0O0 = f;
        OooOO0o(view, f);
    }

    public final void OoooOoO(View view) {
        C2247o0000OOO.OooO00o oooO00o = C2247o0000OOO.OooO00o.OooOoO;
        C1864jG.o000O0Oo(view, oooO00o.OooO0O0());
        if (!OooOooO(view) || OooOOo(view) == 2) {
            return;
        }
        C1864jG.o000O0o0(view, oooO00o, null, this.Ooooo0o);
    }

    public final void OoooOoo(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C1864jG.o000o0O(childAt, ((z || OooOooo(childAt)) && !(z && childAt == view)) ? 4 : 1);
        }
    }

    public void Ooooo00(int i, View view) {
        int i2;
        int iOooo000 = this.OooOoO0.Oooo000();
        int iOooo001 = this.OooOoO.Oooo000();
        if (iOooo000 == 1 || iOooo001 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (iOooo000 != 2 && iOooo001 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f = ((OooO0o) view.getLayoutParams()).OooO0O0;
            if (f == 0.0f) {
                OooOO0(view);
            } else if (f == 1.0f) {
                OooOO0O(view);
            }
        }
        if (i2 != this.OooOoo) {
            this.OooOoo = i2;
            List<InterfaceC3641OooO0o0> list = this.Oooo0o0;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.Oooo0o0.get(size).OooO0OO(i2);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (!OooOooo(childAt)) {
                this.OoooOoO.add(childAt);
            } else if (OooOooO(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
        }
        if (!z) {
            int size = this.OoooOoO.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = this.OoooOoO.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.OoooOoO.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        C1864jG.o000o0O(view, (OooOOOO() != null || OooOooo(view)) ? 4 : 1);
        if (o0ooOO0) {
            return;
        }
        C1864jG.o000OOO(view, this.OooOOoo);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof OooO0o) && super.checkLayoutParams(layoutParams);
    }

    @Override // com.ninja.engine.InterfaceC4968pc
    public void close() {
        OooO0Oo(C4373oo0oo0oo.OooO0O0);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((OooO0o) getChildAt(i).getLayoutParams()).OooO0O0);
        }
        this.OooOo0o = fMax;
        boolean zOooOOOO = this.OooOoO0.OooOOOO(true);
        boolean zOooOOOO2 = this.OooOoO.OooOOOO(true);
        if (zOooOOOO || zOooOOOO2) {
            C1864jG.o000Oo0(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.OooOo0o <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (Oooo00o(x, y, childAt) && !OooOoo0(childAt) && OooOOO0(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Drawable drawable;
        int height = getHeight();
        boolean zOooOoo0 = OooOoo0(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i = 0;
        if (zOooOoo0) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && OooOo(childAt) && OooOooo(childAt) && childAt.getHeight() >= height) {
                    if (OooO0OO(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.OooOo0o;
        if (f <= 0.0f || !zOooOoo0) {
            if (this.Oooo != null && OooO0OO(view, 3)) {
                int intrinsicWidth = this.Oooo.getIntrinsicWidth();
                int right2 = view.getRight();
                float fMax = Math.max(0.0f, Math.min(right2 / this.OooOoO0.OooOoo0(), 1.0f));
                this.Oooo.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
                this.Oooo.setAlpha((int) (fMax * 255.0f));
                drawable = this.Oooo;
            } else if (this.OoooO00 != null && OooO0OO(view, 5)) {
                int intrinsicWidth2 = this.OoooO00.getIntrinsicWidth();
                int left2 = view.getLeft();
                float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.OooOoO.OooOoo0(), 1.0f));
                this.OoooO00.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
                this.OoooO00.setAlpha((int) (fMax2 * 255.0f));
                drawable = this.OoooO00;
            }
            drawable.draw(canvas);
        } else {
            int i4 = this.OooOo0O;
            this.OooOo.setColor((i4 & C1864jG.OooOo) | (((int) ((((-16777216) & i4) >>> 24) * f)) << 24));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.OooOo);
        }
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new OooO0o(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new OooO0o(getContext(), attributeSet);
    }

    public float getDrawerElevation() {
        if (o0ooOOo) {
            return this.OooOo00;
        }
        return 0.0f;
    }

    @InterfaceC0711Ka
    public Drawable getStatusBarBackgroundDrawable() {
        return this.Oooo0oo;
    }

    @Override // com.ninja.engine.InterfaceC4968pc
    public boolean isOpen() {
        return OooOoo(C4373oo0oo0oo.OooO0O0);
    }

    public void o000oOoO(@InterfaceC3612oOOOo00 int i, int i2) {
        OoooOOO(C3284oO0O0oO.OooOO0o(getContext(), i), i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.OooOooo = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.OooOooo = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.OoooOO0 || this.Oooo0oo == null) {
            return;
        }
        Object obj = this.OoooO;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.Oooo0oo.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.Oooo0oo.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewOooOo0O;
        int actionMasked = motionEvent.getActionMasked();
        boolean zOoooOOO = this.OooOoO0.OoooOOO(motionEvent) | this.OooOoO.OoooOOO(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                OooO(true);
                this.Oooo0O0 = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    OooO(true);
                    this.Oooo0O0 = false;
                }
            } else if (this.OooOoO0.OooO0o(3)) {
                this.OooOoOO.OooOOOo();
                this.OooOoo0.OooOOOo();
            }
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.Oooo0o = x;
            this.Oooo0oO = y;
            z = this.OooOo0o > 0.0f && (viewOooOo0O = this.OooOoO0.OooOo0O((int) x, (int) y)) != null && OooOoo0(viewOooOo0O);
            this.Oooo0O0 = false;
        }
        return zOoooOOO || z || OooOoO0() || this.Oooo0O0;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !OooOoO()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewOooOOOo = OooOOOo();
        if (viewOooOOOo != null && OooOOo(viewOooOOOo) == 0) {
            OooO0oo();
        }
        return viewOooOOOo != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        int i5;
        int measuredHeight;
        int i6;
        int i7;
        this.OooOooO = true;
        int i8 = i3 - i;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                OooO0o oooO0o = (OooO0o) childAt.getLayoutParams();
                if (OooOoo0(childAt)) {
                    int i10 = ((ViewGroup.MarginLayoutParams) oooO0o).leftMargin;
                    childAt.layout(i10, ((ViewGroup.MarginLayoutParams) oooO0o).topMargin, childAt.getMeasuredWidth() + i10, ((ViewGroup.MarginLayoutParams) oooO0o).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (OooO0OO(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (oooO0o.OooO0O0 * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        int i11 = i8 - ((int) (oooO0o.OooO0O0 * f3));
                        f = (i8 - i11) / f3;
                        i5 = i11;
                    }
                    boolean z2 = f != oooO0o.OooO0O0;
                    int i12 = oooO0o.OooO00o & C2517o00oO00O.OooOOOO;
                    if (i12 != 16) {
                        if (i12 != 80) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) oooO0o).topMargin;
                            i6 = measuredWidth + i5;
                            i7 = measuredHeight2 + measuredHeight;
                        } else {
                            int i13 = i4 - i2;
                            measuredHeight = (i13 - ((ViewGroup.MarginLayoutParams) oooO0o).bottomMargin) - childAt.getMeasuredHeight();
                            i6 = measuredWidth + i5;
                            i7 = i13 - ((ViewGroup.MarginLayoutParams) oooO0o).bottomMargin;
                        }
                        childAt.layout(i5, measuredHeight, i6, i7);
                    } else {
                        int i14 = i4 - i2;
                        int i15 = (i14 - measuredHeight2) / 2;
                        int i16 = ((ViewGroup.MarginLayoutParams) oooO0o).topMargin;
                        if (i15 < i16) {
                            i15 = i16;
                        } else {
                            int i17 = i15 + measuredHeight2;
                            int i18 = ((ViewGroup.MarginLayoutParams) oooO0o).bottomMargin;
                            if (i17 > i14 - i18) {
                                i15 = (i14 - i18) - measuredHeight2;
                            }
                        }
                        childAt.layout(i5, i15, measuredWidth + i5, measuredHeight2 + i15);
                    }
                    if (z2) {
                        OoooOo0(childAt, f);
                    }
                    int i19 = oooO0o.OooO0O0 > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i19) {
                        childAt.setVisibility(i19);
                    }
                }
            }
        }
        if (o0OOO0o && (rootWindowInsets = getRootWindowInsets()) != null) {
            C4659ooOoOoOO c4659ooOoOoOOOooOOO = C2109mJ.Oooo0OO(rootWindowInsets).OooOOO();
            C3145oG c3145oG = this.OooOoO0;
            c3145oG.OoooO0O(Math.max(c3145oG.OooOoOO(), c4659ooOoOoOOOooOOO.OooO00o));
            C3145oG c3145oG2 = this.OooOoO;
            c3145oG2.OoooO0O(Math.max(c3145oG2.OooOoOO(), c4659ooOoOoOOOooOOO.OooO0OO));
        }
        this.OooOooO = false;
        this.OooOooo = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z = this.OoooO != null && C1864jG.OoooOOO(this);
        int iOoooo0o = C1864jG.Ooooo0o(this);
        int childCount = getChildCount();
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                OooO0o oooO0o = (OooO0o) childAt.getLayoutParams();
                if (z) {
                    int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(oooO0o.OooO00o, iOoooo0o);
                    boolean zOoooOOO = C1864jG.OoooOOO(childAt);
                    WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.OoooO;
                    if (zOoooOOO) {
                        if (iOooO0Oo == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iOooO0Oo == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        if (iOooO0Oo == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iOooO0Oo == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) oooO0o).leftMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) oooO0o).topMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) oooO0o).rightMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) oooO0o).bottomMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom();
                    }
                }
                if (OooOoo0(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) oooO0o).leftMargin) - ((ViewGroup.MarginLayoutParams) oooO0o).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) oooO0o).topMargin) - ((ViewGroup.MarginLayoutParams) oooO0o).bottomMargin, 1073741824));
                } else {
                    if (!OooOooo(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (o0ooOOo) {
                        float fOoooO = C1864jG.OoooO(childAt);
                        float f = this.OooOo00;
                        if (fOoooO != f) {
                            C1864jG.o000o00O(childAt, f);
                        }
                    }
                    int iOooOo00 = OooOo00(childAt) & 7;
                    boolean z4 = iOooOo00 == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + OooOo0o(iOooOo00) + " but this " + OooooO0 + " already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.OooOo0 + ((ViewGroup.MarginLayoutParams) oooO0o).leftMargin + ((ViewGroup.MarginLayoutParams) oooO0o).rightMargin, ((ViewGroup.MarginLayoutParams) oooO0o).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) oooO0o).topMargin + ((ViewGroup.MarginLayoutParams) oooO0o).bottomMargin, ((ViewGroup.MarginLayoutParams) oooO0o).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewOooOOO;
        if (!(parcelable instanceof C3642OooO0oO)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3642OooO0oO c3642OooO0oO = (C3642OooO0oO) parcelable;
        super.onRestoreInstanceState(c3642OooO0oO.OooO00o());
        int i = c3642OooO0oO.OooOo0;
        if (i != 0 && (viewOooOOO = OooOOO(i)) != null) {
            Oooo0o(viewOooOOO);
        }
        int i2 = c3642OooO0oO.OooOo0O;
        if (i2 != 3) {
            OoooO(i2, 3);
        }
        int i3 = c3642OooO0oO.OooOo0o;
        if (i3 != 3) {
            OoooO(i3, 5);
        }
        int i4 = c3642OooO0oO.OooOo;
        if (i4 != 3) {
            OoooO(i4, C4373oo0oo0oo.OooO0O0);
        }
        int i5 = c3642OooO0oO.OooOoO0;
        if (i5 != 3) {
            OoooO(i5, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        OoooO0();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C3642OooO0oO c3642OooO0oO = new C3642OooO0oO(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            OooO0o oooO0o = (OooO0o) getChildAt(i).getLayoutParams();
            int i2 = oooO0o.OooO0Oo;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                c3642OooO0oO.OooOo0 = oooO0o.OooO00o;
                break;
            }
        }
        c3642OooO0oO.OooOo0O = this.Oooo000;
        c3642OooO0oO.OooOo0o = this.Oooo00O;
        c3642OooO0oO.OooOo = this.Oooo00o;
        c3642OooO0oO.OooOoO0 = this.Oooo0;
        return c3642OooO0oO;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewOooOOOO;
        this.OooOoO0.Oooo0o(motionEvent);
        this.OooOoO.Oooo0o(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                View viewOooOo0O = this.OooOoO0.OooOo0O((int) x, (int) y);
                if (viewOooOo0O != null && OooOoo0(viewOooOo0O)) {
                    float f = x - this.Oooo0o;
                    float f2 = y - this.Oooo0oO;
                    int iOooOooo = this.OooOoO0.OooOooo();
                    z = (f * f) + (f2 * f2) >= ((float) (iOooOooo * iOooOooo)) || (viewOooOOOO = OooOOOO()) == null || OooOOo(viewOooOOOO) == 2;
                }
                OooO(z);
            } else if (action == 3) {
                OooO(true);
            }
            return true;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        this.Oooo0o = x2;
        this.Oooo0oO = y2;
        this.Oooo0O0 = false;
        return true;
    }

    @Override // com.ninja.engine.InterfaceC4968pc
    public void open() {
        Oooo0OO(C4373oo0oo0oo.OooO0O0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            OooO(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.OooOooO) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.OooOo00 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (OooOooo(childAt)) {
                C1864jG.o000o00O(childAt, this.OooOo00);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC3641OooO0o0 interfaceC3641OooO0o0) {
        InterfaceC3641OooO0o0 interfaceC3641OooO0o1 = this.Oooo0OO;
        if (interfaceC3641OooO0o1 != null) {
            Oooo0oo(interfaceC3641OooO0o1);
        }
        if (interfaceC3641OooO0o0 != null) {
            OooO00o(interfaceC3641OooO0o0);
        }
        this.Oooo0OO = interfaceC3641OooO0o0;
    }

    public void setDrawerLockMode(int i) {
        OoooO(i, 3);
        OoooO(i, 5);
    }

    public void setScrimColor(@InterfaceC3158oO0000O int i) {
        this.OooOo0O = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.Oooo0oo = i != 0 ? C3284oO0O0oO.OooOO0o(getContext(), i) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@InterfaceC3158oO0000O int i) {
        this.Oooo0oo = new ColorDrawable(i);
        invalidate();
    }

    public C3639oOOOoo0O(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1694gj.OooO00o.OooO0O0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof OooO0o) {
            return new OooO0o((OooO0o) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new OooO0o((ViewGroup.MarginLayoutParams) layoutParams) : new OooO0o(layoutParams);
    }

    public void setStatusBarBackground(@InterfaceC0711Ka Drawable drawable) {
        this.Oooo0oo = drawable;
        invalidate();
    }

    public C3639oOOOoo0O(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new C3640OooO0Oo();
        this.OooOo0O = -1728053248;
        this.OooOo = new Paint();
        this.OooOooo = true;
        this.Oooo000 = 3;
        this.Oooo00O = 3;
        this.Oooo00o = 3;
        this.Oooo0 = 3;
        this.o000oOoO = null;
        this.OoooOOO = null;
        this.OoooOOo = null;
        this.OoooOo0 = null;
        this.Ooooo0o = new OooO00o();
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.OooOo0 = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        OooO oooO = new OooO(3);
        this.OooOoOO = oooO;
        OooO oooO2 = new OooO(5);
        this.OooOoo0 = oooO2;
        C3145oG c3145oGOooOOOo = C3145oG.OooOOOo(this, 1.0f, oooO);
        this.OooOoO0 = c3145oGOooOOOo;
        c3145oGOooOOOo.OoooO(1);
        c3145oGOooOOOo.OoooOO0(f2);
        oooO.OooOOo0(c3145oGOooOOOo);
        C3145oG c3145oGOooOOOo2 = C3145oG.OooOOOo(this, 1.0f, oooO2);
        this.OooOoO = c3145oGOooOOOo2;
        c3145oGOooOOOo2.OoooO(2);
        c3145oGOooOOOo2.OoooOO0(f2);
        oooO2.OooOOo0(c3145oGOooOOOo2);
        setFocusableInTouchMode(true);
        C1864jG.o000o0O(this, 1);
        C1864jG.o000OOO(this, new OooO0OO());
        setMotionEventSplittingEnabled(false);
        if (C1864jG.OoooOOO(this)) {
            setOnApplyWindowInsetsListener(new OooO0O0());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(OooooOO);
            try {
                this.Oooo0oo = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C1694gj.OooOO0.OooO0oO, i, 0);
        try {
            this.OooOo00 = typedArrayObtainStyledAttributes2.hasValue(C1694gj.OooOO0.OooO0oo) ? typedArrayObtainStyledAttributes2.getDimension(C1694gj.OooOO0.OooO0oo, 0.0f) : getResources().getDimension(C1694gj.OooO0OO.OooO0oo);
            typedArrayObtainStyledAttributes2.recycle();
            this.OoooOoO = new ArrayList<>();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo0O$OooO0oo, reason: case insensitive filesystem */
    public static abstract class AbstractC3643OooO0oo implements InterfaceC3641OooO0o0 {
        @Override // com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
        public void OooO00o(View view) {
        }

        @Override // com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
        public void OooO0O0(View view) {
        }

        @Override // com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
        public void OooO0OO(int i) {
        }

        @Override // com.ninja.engine.C3639oOOOoo0O.InterfaceC3641OooO0o0
        public void OooO0Oo(View view, float f) {
        }
    }
}
