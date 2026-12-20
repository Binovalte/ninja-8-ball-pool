package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.qH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5013qH {

    @InterfaceC1300am(16)
    public static final int OooO00o = 768;

    /* JADX INFO: renamed from: com.ninja.engine.qH$OooO00o */
    public class OooO00o implements InterfaceC5014OooO0Oo {
        public final /* synthetic */ boolean OooO00o;
        public final /* synthetic */ boolean OooO0O0;
        public final /* synthetic */ boolean OooO0OO;
        public final /* synthetic */ InterfaceC5014OooO0Oo OooO0Oo;

        public OooO00o(boolean z, boolean z2, boolean z3, InterfaceC5014OooO0Oo interfaceC5014OooO0Oo) {
            this.OooO00o = z;
            this.OooO0O0 = z2;
            this.OooO0OO = z3;
            this.OooO0Oo = interfaceC5014OooO0Oo;
        }

        @Override // com.ninja.engine.C5013qH.InterfaceC5014OooO0Oo
        @InterfaceC1485da
        public C2109mJ OooO00o(View view, @InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da C5015OooO0o0 c5015OooO0o0) {
            if (this.OooO00o) {
                c5015OooO0o0.OooO0Oo += c2109mJ.OooOOOO();
            }
            boolean zOooOOoo = C5013qH.OooOOoo(view);
            if (this.OooO0O0) {
                if (zOooOOoo) {
                    c5015OooO0o0.OooO0OO += c2109mJ.OooOOOo();
                } else {
                    c5015OooO0o0.OooO00o += c2109mJ.OooOOOo();
                }
            }
            if (this.OooO0OO) {
                if (zOooOOoo) {
                    c5015OooO0o0.OooO00o += c2109mJ.OooOOo0();
                } else {
                    c5015OooO0o0.OooO0OO += c2109mJ.OooOOo0();
                }
            }
            c5015OooO0o0.OooO00o(view);
            InterfaceC5014OooO0Oo interfaceC5014OooO0Oo = this.OooO0Oo;
            return interfaceC5014OooO0Oo != null ? interfaceC5014OooO0Oo.OooO00o(view, c2109mJ, c5015OooO0o0) : c2109mJ;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qH$OooO0O0 */
    public class OooO0O0 implements InterfaceC0567Fb {
        public final /* synthetic */ InterfaceC5014OooO0Oo OooO00o;
        public final /* synthetic */ C5015OooO0o0 OooO0O0;

        public OooO0O0(InterfaceC5014OooO0Oo interfaceC5014OooO0Oo, C5015OooO0o0 c5015OooO0o0) {
            this.OooO00o = interfaceC5014OooO0Oo;
            this.OooO0O0 = c5015OooO0o0;
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
            return this.OooO00o.OooO00o(view, c2109mJ, new C5015OooO0o0(this.OooO0O0));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qH$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC5014OooO0Oo {
        C2109mJ OooO00o(View view, C2109mJ c2109mJ, C5015OooO0o0 c5015OooO0o0);
    }

    /* JADX INFO: renamed from: com.ninja.engine.qH$OooO0o0, reason: case insensitive filesystem */
    public static class C5015OooO0o0 {
        public int OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        public C5015OooO0o0(int i, int i2, int i3, int i4) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = i3;
            this.OooO0Oo = i4;
        }

        public void OooO00o(View view) {
            C1864jG.o000ooO(view, this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
        }

        public C5015OooO0o0(@InterfaceC1485da C5015OooO0o0 c5015OooO0o0) {
            this.OooO00o = c5015OooO0o0.OooO00o;
            this.OooO0O0 = c5015OooO0o0.OooO0O0;
            this.OooO0OO = c5015OooO0o0.OooO0OO;
            this.OooO0Oo = c5015OooO0o0.OooO0Oo;
        }
    }

    public static float OooO(@InterfaceC1485da Context context, @InterfaceC3525oOO0oO00(unit = 0) int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static void OooO0O0(@InterfaceC0711Ka View view, @InterfaceC1485da ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    @InterfaceC1485da
    public static Rect OooO0OO(@InterfaceC1485da View view, @InterfaceC1485da View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i3 = i - iArr2[0];
        int i4 = i2 - iArr2[1];
        return new Rect(i3, i4, view2.getWidth() + i3, view2.getHeight() + i4);
    }

    @InterfaceC1485da
    public static Rect OooO0Oo(@InterfaceC1485da View view) {
        return OooO0o0(view, 0);
    }

    public static void OooO0o(@InterfaceC1485da View view, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        OooO0oO(view, attributeSet, i, i2, null);
    }

    @InterfaceC1485da
    public static Rect OooO0o0(@InterfaceC1485da View view, int i) {
        return new Rect(view.getLeft(), view.getTop() + i, view.getRight(), view.getBottom() + i);
    }

    public static void OooO0oO(@InterfaceC1485da View view, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2, @InterfaceC0711Ka InterfaceC5014OooO0Oo interfaceC5014OooO0Oo) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oOo000o0, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oO0Oo00O, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.ooOOoOo0, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oO0O000o, false);
        typedArrayObtainStyledAttributes.recycle();
        OooO0oo(view, new OooO00o(z, z2, z3, interfaceC5014OooO0Oo));
    }

    public static void OooO0oo(@InterfaceC1485da View view, @InterfaceC1485da InterfaceC5014OooO0Oo interfaceC5014OooO0Oo) {
        C1864jG.o000oo0o(view, new OooO0O0(interfaceC5014OooO0Oo, new C5015OooO0o0(C1864jG.o00Oo0(view), view.getPaddingTop(), C1864jG.o00O0O(view), view.getPaddingBottom())));
        OooOo(view);
    }

    @InterfaceC0711Ka
    public static Integer OooOO0(@InterfaceC1485da View view) {
        ColorStateList colorStateListOooO0oO = C3630oOOOoOOo.OooO0oO(view.getBackground());
        if (colorStateListOooO0oO != null) {
            return Integer.valueOf(colorStateListOooO0oO.getDefaultColor());
        }
        return null;
    }

    @InterfaceC1485da
    public static List<View> OooOO0O(@InterfaceC0711Ka View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                arrayList.add(viewGroup.getChildAt(i));
            }
        }
        return arrayList;
    }

    @InterfaceC0711Ka
    public static ViewGroup OooOO0o(@InterfaceC0711Ka View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    @InterfaceC0711Ka
    public static InputMethodManager OooOOO(@InterfaceC1485da View view) {
        return (InputMethodManager) C3284oO0O0oO.OooOOoo(view.getContext(), InputMethodManager.class);
    }

    @InterfaceC0711Ka
    public static MG OooOOO0(@InterfaceC1485da View view) {
        return OooOOOO(OooOO0o(view));
    }

    @InterfaceC0711Ka
    public static MG OooOOOO(@InterfaceC0711Ka View view) {
        if (view == null) {
            return null;
        }
        return new LG(view);
    }

    public static float OooOOOo(@InterfaceC1485da View view) {
        float fOoooO = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fOoooO += C1864jG.OoooO((View) parent);
        }
        return fOoooO;
    }

    public static void OooOOo(@InterfaceC1485da View view, boolean z) {
        QJ qjO000000O;
        if (z && (qjO000000O = C1864jG.o000000O(view)) != null) {
            qjO000000O.OooO0Oo(C2109mJ.OooOOO0.OooO0Oo());
            return;
        }
        InputMethodManager inputMethodManagerOooOOO = OooOOO(view);
        if (inputMethodManagerOooOOO != null) {
            inputMethodManagerOooOOO.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void OooOOo0(@InterfaceC1485da View view) {
        OooOOo(view, true);
    }

    public static boolean OooOOoo(View view) {
        return C1864jG.Ooooo0o(view) == 1;
    }

    public static void OooOo(@InterfaceC1485da View view) {
        if (C1864jG.o0000oo(view)) {
            C1864jG.o000O0oO(view);
        } else {
            view.addOnAttachStateChangeListener(new OooO0OO());
        }
    }

    public static PorterDuff.Mode OooOo0(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void OooOo0O(@InterfaceC0711Ka View view, @InterfaceC1485da ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            OooOo0o(view.getViewTreeObserver(), onGlobalLayoutListener);
        }
    }

    public static void OooOo0o(@InterfaceC1485da ViewTreeObserver viewTreeObserver, @InterfaceC1485da ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static void OooOoO(@InterfaceC1485da final View view, final boolean z) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.ninja.engine.pH
            @Override // java.lang.Runnable
            public final void run() {
                C5013qH.OooOoo(view, z);
            }
        });
    }

    public static void OooOoO0(@InterfaceC1485da View view) {
        OooOoO(view, true);
    }

    public static void OooOoOO(@InterfaceC1485da View view, @InterfaceC1485da Rect rect) {
        view.setLeft(rect.left);
        view.setTop(rect.top);
        view.setRight(rect.right);
        view.setBottom(rect.bottom);
    }

    public static void OooOoo(@InterfaceC1485da View view, boolean z) {
        QJ qjO000000O;
        if (!z || (qjO000000O = C1864jG.o000000O(view)) == null) {
            OooOOO(view).showSoftInput(view, 1);
        } else {
            qjO000000O.OooOO0O(C2109mJ.OooOOO0.OooO0Oo());
        }
    }

    public static void OooOoo0(@InterfaceC1485da View view) {
        OooOoo(view, true);
    }

    /* JADX INFO: renamed from: com.ninja.engine.qH$OooO0OO */
    public class OooO0OO implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@InterfaceC1485da View view) {
            view.removeOnAttachStateChangeListener(this);
            C1864jG.o000O0oO(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
