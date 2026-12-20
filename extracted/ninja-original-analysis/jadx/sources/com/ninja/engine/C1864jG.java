package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ninja.engine.jG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C1864jG {
    public static final int OooO = 8;
    public static final String OooO00o = "ViewCompat";

    @Deprecated
    public static final int OooO0O0 = 0;

    @Deprecated
    public static final int OooO0OO = 1;

    @Deprecated
    public static final int OooO0Oo = 2;
    public static final int OooO0o = 1;
    public static final int OooO0o0 = 0;
    public static final int OooO0oO = 2;
    public static final int OooO0oo = 4;

    @Deprecated
    public static final int OooOO0 = 0;

    @Deprecated
    public static final int OooOO0O = 1;

    @Deprecated
    public static final int OooOO0o = 2;
    public static final int OooOOO = 0;

    @Deprecated
    public static final int OooOOO0 = 4;
    public static final int OooOOOO = 1;
    public static final int OooOOOo = 2;

    @Deprecated
    public static final int OooOOo = 1;

    @Deprecated
    public static final int OooOOo0 = 0;

    @Deprecated
    public static final int OooOOoo = 2;

    @Deprecated
    public static final int OooOo = 16777215;

    @Deprecated
    public static final int OooOo0 = 1;

    @Deprecated
    public static final int OooOo00 = 0;

    @Deprecated
    public static final int OooOo0O = 2;

    @Deprecated
    public static final int OooOo0o = 3;

    @Deprecated
    public static final int OooOoO = 16;

    @Deprecated
    public static final int OooOoO0 = -16777216;

    @Deprecated
    public static final int OooOoOO = 16777216;
    public static final int OooOoo = 1;
    public static final int OooOoo0 = 0;
    public static final int OooOooO = 2;
    public static final int OooOooo = 0;
    public static WeakHashMap<View, String> Oooo = null;
    public static final int Oooo0 = 4;
    public static final int Oooo000 = 1;
    public static final int Oooo00O = 1;
    public static final int Oooo00o = 2;
    public static final int Oooo0O0 = 8;
    public static final int Oooo0OO = 16;
    public static Method Oooo0o = null;
    public static final int Oooo0o0 = 32;
    public static Method Oooo0oO = null;
    public static boolean Oooo0oo = false;
    public static boolean OoooO = false;
    public static Method OoooO0;
    public static WeakHashMap<View, SG> OoooO00;
    public static Field OoooO0O;
    public static ThreadLocal<Rect> OoooOO0;
    public static final int[] o000oOoO = {C4024ok.C4026OooO0o0.OooO0O0, C4024ok.C4026OooO0o0.OooO0OO, C4024ok.C4026OooO0o0.OooOOO, C4024ok.C4026OooO0o0.OooOoO0, C4024ok.C4026OooO0o0.OooOoo0, C4024ok.C4026OooO0o0.OooOoo, C4024ok.C4026OooO0o0.OooOooO, C4024ok.C4026OooO0o0.OooOooo, C4024ok.C4026OooO0o0.Oooo000, C4024ok.C4026OooO0o0.Oooo00O, C4024ok.C4026OooO0o0.OooO0Oo, C4024ok.C4026OooO0o0.OooO0o0, C4024ok.C4026OooO0o0.OooO0o, C4024ok.C4026OooO0o0.OooO0oO, C4024ok.C4026OooO0o0.OooO0oo, C4024ok.C4026OooO0o0.OooO, C4024ok.C4026OooO0o0.OooOO0, C4024ok.C4026OooO0o0.OooOO0O, C4024ok.C4026OooO0o0.OooOO0o, C4024ok.C4026OooO0o0.OooOOO0, C4024ok.C4026OooO0o0.OooOOOO, C4024ok.C4026OooO0o0.OooOOOo, C4024ok.C4026OooO0o0.OooOOo0, C4024ok.C4026OooO0o0.OooOOo, C4024ok.C4026OooO0o0.OooOOoo, C4024ok.C4026OooO0o0.OooOo00, C4024ok.C4026OooO0o0.OooOo0, C4024ok.C4026OooO0o0.OooOo0O, C4024ok.C4026OooO0o0.OooOo0o, C4024ok.C4026OooO0o0.OooOo, C4024ok.C4026OooO0o0.OooOoO, C4024ok.C4026OooO0o0.OooOoOO};
    public static final InterfaceC1194Yb OoooOOO = new InterfaceC1194Yb() { // from class: com.ninja.engine.iG
        @Override // com.ninja.engine.InterfaceC1194Yb
        public final C3257oO00ooo0 OooO00o(C3257oO00ooo0 c3257oO00ooo0) {
            return C1864jG.o0000o0o(c3257oO00ooo0);
        }
    };
    public static final ViewTreeObserverOnGlobalLayoutListenerC1866OooO0o0 OoooOOo = new ViewTreeObserverOnGlobalLayoutListenerC1866OooO0o0();

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO */
    @InterfaceC1300am(23)
    public static class OooO {
        private OooO() {
        }

        @InterfaceC0711Ka
        public static C2109mJ OooO00o(@InterfaceC1485da View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C2109mJ c2109mJOooo0OO = C2109mJ.Oooo0OO(rootWindowInsets);
            c2109mJOooo0OO.Oooo00o(c2109mJOooo0OO);
            c2109mJOooo0OO.OooO0Oo(view.getRootView());
            return c2109mJOooo0OO;
        }

        public static int OooO0O0(@InterfaceC1485da View view) {
            return view.getScrollIndicators();
        }

        public static void OooO0OO(@InterfaceC1485da View view, int i) {
            view.setScrollIndicators(i);
        }

        public static void OooO0Oo(@InterfaceC1485da View view, int i, int i2) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO00o */
    public class OooO00o extends OooO0o<Boolean> {
        public OooO00o(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        @InterfaceC1300am(28)
        /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
        public void OooO0Oo(@InterfaceC1485da View view, Boolean bool) {
            C1869OooOO0o.OooOO0(view, bool.booleanValue());
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        @InterfaceC1300am(28)
        /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
        public Boolean OooO0OO(@InterfaceC1485da View view) {
            return Boolean.valueOf(C1869OooOO0o.OooO0Oo(view));
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public boolean OooO0oO(Boolean bool, Boolean bool2) {
            return !OooO00o(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO0O0 */
    public class OooO0O0 extends OooO0o<CharSequence> {
        public OooO0O0(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        @InterfaceC1300am(28)
        /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
        public void OooO0Oo(View view, CharSequence charSequence) {
            C1869OooOO0o.OooO0oo(view, charSequence);
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        @InterfaceC1300am(28)
        /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
        public CharSequence OooO0OO(View view) {
            return C1869OooOO0o.OooO0O0(view);
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public boolean OooO0oO(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO0OO */
    public class OooO0OO extends OooO0o<CharSequence> {
        public OooO0OO(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        @InterfaceC1300am(30)
        /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
        public void OooO0Oo(View view, CharSequence charSequence) {
            OooOOO.OooO0o(view, charSequence);
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        @InterfaceC1300am(30)
        /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
        public CharSequence OooO0OO(View view) {
            return OooOOO.OooO0O0(view);
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public boolean OooO0oO(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO0Oo, reason: case insensitive filesystem */
    public class C1865OooO0Oo extends OooO0o<Boolean> {
        public C1865OooO0Oo(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        @InterfaceC1300am(28)
        /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
        public void OooO0Oo(View view, Boolean bool) {
            C1869OooOO0o.OooO0oO(view, bool.booleanValue());
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        @InterfaceC1300am(28)
        /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
        public Boolean OooO0OO(View view) {
            return Boolean.valueOf(C1869OooOO0o.OooO0OO(view));
        }

        @Override // com.ninja.engine.C1864jG.OooO0o
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public boolean OooO0oO(Boolean bool, Boolean bool2) {
            return !OooO00o(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO0o */
    public static abstract class OooO0o<T> {
        public final int OooO00o;
        public final Class<T> OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;

        public OooO0o(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        public boolean OooO00o(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        public final boolean OooO0O0() {
            return Build.VERSION.SDK_INT >= this.OooO0OO;
        }

        public abstract T OooO0OO(View view);

        public abstract void OooO0Oo(View view, T t);

        public void OooO0o(View view, T t) {
            if (OooO0O0()) {
                OooO0Oo(view, t);
            } else if (OooO0oO(OooO0o0(view), t)) {
                C1864jG.OooOoo(view);
                view.setTag(this.OooO00o, t);
                C1864jG.o0000o(view, this.OooO0Oo);
            }
        }

        public T OooO0o0(View view) {
            if (OooO0O0()) {
                return OooO0OO(view);
            }
            T t = (T) view.getTag(this.OooO00o);
            if (this.OooO0O0.isInstance(t)) {
                return t;
            }
            return null;
        }

        public boolean OooO0oO(T t, T t2) {
            return !t2.equals(t);
        }

        public OooO0o(int i, Class<T> cls, int i2, int i3) {
            this.OooO00o = i;
            this.OooO0O0 = cls;
            this.OooO0Oo = i2;
            this.OooO0OO = i3;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(20)
    public static class C1867OooO0oO {
        private C1867OooO0oO() {
        }

        public static WindowInsets OooO00o(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        public static WindowInsets OooO0O0(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        public static void OooO0OO(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1300am(21)
    public static class C1868OooO0oo {

        /* JADX INFO: renamed from: com.ninja.engine.jG$OooO0oo$OooO00o */
        public class OooO00o implements View.OnApplyWindowInsetsListener {
            public C2109mJ OooO00o = null;
            public final /* synthetic */ View OooO0O0;
            public final /* synthetic */ InterfaceC0567Fb OooO0OO;

            public OooO00o(View view, InterfaceC0567Fb interfaceC0567Fb) {
                this.OooO0O0 = view;
                this.OooO0OO = interfaceC0567Fb;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C2109mJ c2109mJOooo0o0 = C2109mJ.Oooo0o0(windowInsets, view);
                int i = Build.VERSION.SDK_INT;
                if (i < 30) {
                    C1868OooO0oo.OooO00o(windowInsets, this.OooO0O0);
                    if (c2109mJOooo0o0.equals(this.OooO00o)) {
                        return this.OooO0OO.OooO00o(view, c2109mJOooo0o0).Oooo0O0();
                    }
                }
                this.OooO00o = c2109mJOooo0o0;
                C2109mJ c2109mJOooO00o = this.OooO0OO.OooO00o(view, c2109mJOooo0o0);
                if (i >= 30) {
                    return c2109mJOooO00o.Oooo0O0();
                }
                C1864jG.o000O0oO(view);
                return c2109mJOooO00o.Oooo0O0();
            }
        }

        private C1868OooO0oo() {
        }

        public static float OooO(View view) {
            return view.getElevation();
        }

        public static void OooO00o(@InterfaceC1485da WindowInsets windowInsets, @InterfaceC1485da View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(C4024ok.C4026OooO0o0.oo000o);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static C2109mJ OooO0O0(@InterfaceC1485da View view, @InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da Rect rect) {
            WindowInsets windowInsetsOooo0O0 = c2109mJ.Oooo0O0();
            if (windowInsetsOooo0O0 != null) {
                return C2109mJ.Oooo0o0(view.computeSystemWindowInsets(windowInsetsOooo0O0, rect), view);
            }
            rect.setEmpty();
            return c2109mJ;
        }

        public static boolean OooO0OO(@InterfaceC1485da View view, float f, float f2, boolean z) {
            return view.dispatchNestedFling(f, f2, z);
        }

        public static boolean OooO0Oo(@InterfaceC1485da View view, float f, float f2) {
            return view.dispatchNestedPreFling(f, f2);
        }

        public static boolean OooO0o(View view, int i, int i2, int i3, int i4, int[] iArr) {
            return view.dispatchNestedScroll(i, i2, i3, i4, iArr);
        }

        public static boolean OooO0o0(View view, int i, int i2, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        }

        public static ColorStateList OooO0oO(View view) {
            return view.getBackgroundTintList();
        }

        public static PorterDuff.Mode OooO0oo(View view) {
            return view.getBackgroundTintMode();
        }

        @InterfaceC0711Ka
        public static C2109mJ OooOO0(@InterfaceC1485da View view) {
            return C2109mJ.OooO00o.OooO00o(view);
        }

        public static String OooOO0O(View view) {
            return view.getTransitionName();
        }

        public static float OooOO0o(View view) {
            return view.getTranslationZ();
        }

        public static boolean OooOOO(View view) {
            return view.hasNestedScrollingParent();
        }

        public static float OooOOO0(@InterfaceC1485da View view) {
            return view.getZ();
        }

        public static boolean OooOOOO(View view) {
            return view.isImportantForAccessibility();
        }

        public static boolean OooOOOo(View view) {
            return view.isNestedScrollingEnabled();
        }

        public static void OooOOo(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        public static void OooOOo0(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        public static void OooOOoo(View view, float f) {
            view.setElevation(f);
        }

        public static void OooOo(@InterfaceC1485da View view, float f) {
            view.setZ(f);
        }

        public static void OooOo0(@InterfaceC1485da View view, @InterfaceC0711Ka InterfaceC0567Fb interfaceC0567Fb) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(C4024ok.C4026OooO0o0.Ooooooo, interfaceC0567Fb);
            }
            if (interfaceC0567Fb == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(C4024ok.C4026OooO0o0.oo000o));
            } else {
                view.setOnApplyWindowInsetsListener(new OooO00o(view, interfaceC0567Fb));
            }
        }

        public static void OooOo00(View view, boolean z) {
            view.setNestedScrollingEnabled(z);
        }

        public static void OooOo0O(View view, String str) {
            view.setTransitionName(str);
        }

        public static void OooOo0o(View view, float f) {
            view.setTranslationZ(f);
        }

        public static void OooOoO(View view) {
            view.stopNestedScroll();
        }

        public static boolean OooOoO0(View view, int i) {
            return view.startNestedScroll(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOO0 */
    @InterfaceC1300am(24)
    public static class OooOO0 {
        private OooOO0() {
        }

        public static void OooO00o(@InterfaceC1485da View view) {
            view.cancelDragAndDrop();
        }

        public static void OooO0O0(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        public static void OooO0OO(View view) {
            view.dispatchStartTemporaryDetach();
        }

        public static void OooO0Oo(@InterfaceC1485da View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        public static void OooO0o(@InterfaceC1485da View view, @InterfaceC1485da View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }

        public static boolean OooO0o0(@InterfaceC1485da View view, @InterfaceC0711Ka ClipData clipData, @InterfaceC1485da View.DragShadowBuilder dragShadowBuilder, @InterfaceC0711Ka Object obj, int i) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOO0O */
    @InterfaceC1300am(26)
    public static class OooOO0O {
        private OooOO0O() {
        }

        public static View OooO(@InterfaceC1485da View view, View view2, int i) {
            return view.keyboardNavigationClusterSearch(view2, i);
        }

        public static void OooO00o(@InterfaceC1485da View view, Collection<View> collection, int i) {
            view.addKeyboardNavigationClusters(collection, i);
        }

        public static AutofillId OooO0O0(View view) {
            return view.getAutofillId();
        }

        public static int OooO0OO(View view) {
            return view.getImportantForAutofill();
        }

        public static int OooO0Oo(@InterfaceC1485da View view) {
            return view.getNextClusterForwardId();
        }

        public static boolean OooO0o(@InterfaceC1485da View view) {
            return view.isFocusedByDefault();
        }

        public static boolean OooO0o0(@InterfaceC1485da View view) {
            return view.hasExplicitFocusable();
        }

        public static boolean OooO0oO(View view) {
            return view.isImportantForAutofill();
        }

        public static boolean OooO0oo(@InterfaceC1485da View view) {
            return view.isKeyboardNavigationCluster();
        }

        public static boolean OooOO0(@InterfaceC1485da View view) {
            return view.restoreDefaultFocus();
        }

        public static void OooOO0O(@InterfaceC1485da View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        public static void OooOO0o(@InterfaceC1485da View view, boolean z) {
            view.setFocusedByDefault(z);
        }

        public static void OooOOO(@InterfaceC1485da View view, boolean z) {
            view.setKeyboardNavigationCluster(z);
        }

        public static void OooOOO0(View view, int i) {
            view.setImportantForAutofill(i);
        }

        public static void OooOOOO(View view, int i) {
            view.setNextClusterForwardId(i);
        }

        public static void OooOOOo(@InterfaceC1485da View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1300am(28)
    public static class C1869OooOO0o {
        private C1869OooOO0o() {
        }

        public static void OooO(View view, C2678o0O0oo0o c2678o0O0oo0o) {
            view.setAutofillId(c2678o0O0oo0o == null ? null : c2678o0O0oo0o.OooO00o());
        }

        public static void OooO00o(@InterfaceC1485da View view, @InterfaceC1485da final InterfaceC1874OooOo0 interfaceC1874OooOo0) {
            C1714gt c1714gt = (C1714gt) view.getTag(C4024ok.C4026OooO0o0.o00ooo);
            if (c1714gt == null) {
                c1714gt = new C1714gt();
                view.setTag(C4024ok.C4026OooO0o0.o00ooo, c1714gt);
            }
            Objects.requireNonNull(interfaceC1874OooOo0);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: com.ninja.engine.kG
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return interfaceC1874OooOo0.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            c1714gt.put(interfaceC1874OooOo0, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        public static CharSequence OooO0O0(View view) {
            return view.getAccessibilityPaneTitle();
        }

        public static boolean OooO0OO(View view) {
            return view.isAccessibilityHeading();
        }

        public static boolean OooO0Oo(View view) {
            return view.isScreenReaderFocusable();
        }

        public static <T> T OooO0o(View view, int i) {
            return (T) view.requireViewById(i);
        }

        public static void OooO0o0(@InterfaceC1485da View view, @InterfaceC1485da InterfaceC1874OooOo0 interfaceC1874OooOo0) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            C1714gt c1714gt = (C1714gt) view.getTag(C4024ok.C4026OooO0o0.o00ooo);
            if (c1714gt == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c1714gt.get(interfaceC1874OooOo0)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        public static void OooO0oO(View view, boolean z) {
            view.setAccessibilityHeading(z);
        }

        public static void OooO0oo(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void OooOO0(View view, boolean z) {
            view.setScreenReaderFocusable(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOOO */
    @InterfaceC1300am(30)
    public static class OooOOO {
        private OooOOO() {
        }

        public static int OooO00o(View view) {
            return view.getImportantForContentCapture();
        }

        public static CharSequence OooO0O0(View view) {
            return view.getStateDescription();
        }

        @InterfaceC0711Ka
        public static QJ OooO0OO(@InterfaceC1485da View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return QJ.OooOO0o(windowInsetsController);
            }
            return null;
        }

        public static boolean OooO0Oo(View view) {
            return view.isImportantForContentCapture();
        }

        public static void OooO0o(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }

        public static void OooO0o0(View view, int i) {
            view.setImportantForContentCapture(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOOO0 */
    @InterfaceC1300am(29)
    public static class OooOOO0 {
        private OooOOO0() {
        }

        public static View.AccessibilityDelegate OooO00o(View view) {
            return view.getAccessibilityDelegate();
        }

        public static ContentCaptureSession OooO0O0(View view) {
            return view.getContentCaptureSession();
        }

        public static List<Rect> OooO0OO(View view) {
            return view.getSystemGestureExclusionRects();
        }

        public static void OooO0Oo(@InterfaceC1485da View view, @InterfaceC1485da Context context, @InterfaceC1485da int[] iArr, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC1485da TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }

        public static void OooO0o(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }

        public static void OooO0o0(View view, C3774oOo000Oo c3774oOo000Oo) {
            view.setContentCaptureSession(c3774oOo000Oo == null ? null : c3774oOo000Oo.OooO0o());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOOOO */
    @InterfaceC1300am(31)
    public static final class OooOOOO {
        private OooOOOO() {
        }

        @InterfaceC0711Ka
        public static String[] OooO00o(@InterfaceC1485da View view) {
            return view.getReceiveContentMimeTypes();
        }

        @InterfaceC0711Ka
        public static C3257oO00ooo0 OooO0O0(@InterfaceC1485da View view, @InterfaceC1485da C3257oO00ooo0 c3257oO00ooo0) {
            ContentInfo contentInfoOooOO0o = c3257oO00ooo0.OooOO0o();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoOooOO0o);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoOooOO0o ? c3257oO00ooo0 : C3257oO00ooo0.OooOOO0(contentInfoPerformReceiveContent);
        }

        public static void OooO0OO(@InterfaceC1485da View view, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka InterfaceC1163Xb interfaceC1163Xb) {
            if (interfaceC1163Xb == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new OooOo00(interfaceC1163Xb));
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOOOo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1870OooOOOo {
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOOo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1871OooOOo {
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOOo0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1872OooOOo0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOOoo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1873OooOOoo {
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOo */
    public static class OooOo {
        public static final ArrayList<WeakReference<View>> OooO0Oo = new ArrayList<>();

        @InterfaceC0711Ka
        public WeakHashMap<View, Boolean> OooO00o = null;
        public SparseArray<WeakReference<View>> OooO0O0 = null;
        public WeakReference<KeyEvent> OooO0OO = null;

        public static void OooO(View view) {
            synchronized (OooO0Oo) {
                int i = 0;
                while (true) {
                    try {
                        ArrayList<WeakReference<View>> arrayList = OooO0Oo;
                        if (i >= arrayList.size()) {
                            return;
                        }
                        if (arrayList.get(i).get() == view) {
                            arrayList.remove(i);
                            return;
                        }
                        i++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public static OooOo OooO00o(View view) {
            OooOo oooOo = (OooOo) view.getTag(C4024ok.C4026OooO0o0.o00o0O);
            if (oooOo != null) {
                return oooOo;
            }
            OooOo oooOo2 = new OooOo();
            view.setTag(C4024ok.C4026OooO0o0.o00o0O, oooOo2);
            return oooOo2;
        }

        public static void OooO0oo(View view) {
            ArrayList<WeakReference<View>> arrayList = OooO0Oo;
            synchronized (arrayList) {
                try {
                    Iterator<WeakReference<View>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next().get() == view) {
                            return;
                        }
                    }
                    OooO0Oo.add(new WeakReference<>(view));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean OooO0O0(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                OooO0oO();
            }
            View viewOooO0OO = OooO0OO(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewOooO0OO != null && !KeyEvent.isModifierKey(keyCode)) {
                    OooO0Oo().put(keyCode, new WeakReference<>(viewOooO0OO));
                }
            }
            return viewOooO0OO != null;
        }

        @InterfaceC0711Ka
        public final View OooO0OO(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.OooO00o;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewOooO0OO = OooO0OO(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewOooO0OO != null) {
                            return viewOooO0OO;
                        }
                    }
                }
                if (OooO0o0(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        public final SparseArray<WeakReference<View>> OooO0Oo() {
            if (this.OooO0O0 == null) {
                this.OooO0O0 = new SparseArray<>();
            }
            return this.OooO0O0;
        }

        public boolean OooO0o(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.OooO0OO;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.OooO0OO = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayOooO0Oo = OooO0Oo();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayOooO0Oo.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayOooO0Oo.valueAt(iIndexOfKey);
                sparseArrayOooO0Oo.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayOooO0Oo.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && view.isAttachedToWindow()) {
                OooO0o0(view, keyEvent);
            }
            return true;
        }

        public final boolean OooO0o0(@InterfaceC1485da View view, @InterfaceC1485da KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C4024ok.C4026OooO0o0.o00ooo);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((InterfaceC1874OooOo0) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        public final void OooO0oO() {
            WeakHashMap<View, Boolean> weakHashMap = this.OooO00o;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = OooO0Oo;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.OooO00o == null) {
                        this.OooO00o = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = OooO0Oo;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.OooO00o.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.OooO00o.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOo0, reason: case insensitive filesystem */
    public interface InterfaceC1874OooOo0 {
        boolean onUnhandledKeyEvent(@InterfaceC1485da View view, @InterfaceC1485da KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOo00 */
    @InterfaceC1300am(31)
    public static final class OooOo00 implements OnReceiveContentListener {

        @InterfaceC1485da
        public final InterfaceC1163Xb OooO00o;

        public OooOo00(@InterfaceC1485da InterfaceC1163Xb interfaceC1163Xb) {
            this.OooO00o = interfaceC1163Xb;
        }

        @Override // android.view.OnReceiveContentListener
        @InterfaceC0711Ka
        public ContentInfo onReceiveContent(@InterfaceC1485da View view, @InterfaceC1485da ContentInfo contentInfo) {
            C3257oO00ooo0 c3257oO00ooo0OooOOO0 = C3257oO00ooo0.OooOOO0(contentInfo);
            C3257oO00ooo0 c3257oO00ooo0OooO00o = this.OooO00o.OooO00o(view, c3257oO00ooo0OooOOO0);
            if (c3257oO00ooo0OooO00o == null) {
                return null;
            }
            return c3257oO00ooo0OooO00o == c3257oO00ooo0OooOOO0 ? contentInfo : c3257oO00ooo0OooO00o.OooOO0o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOo0O, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1875OooOo0O {
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooOo0o, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1876OooOo0o {
    }

    @Deprecated
    public C1864jG() {
    }

    @InterfaceC0698Jl(expression = "view.canScrollHorizontally(direction)")
    @Deprecated
    public static boolean OooO(View view, int i) {
        return view.canScrollHorizontally(i);
    }

    public static OooO0o<Boolean> OooO0O0() {
        return new C1865OooO0Oo(C4024ok.C4026OooO0o0.Oooooo, Boolean.class, 28);
    }

    public static int OooO0OO(@InterfaceC1485da View view, @InterfaceC1485da CharSequence charSequence, @InterfaceC1485da InterfaceC2257o0000o interfaceC2257o0000o) {
        int iOooo0oO = Oooo0oO(view, charSequence);
        if (iOooo0oO != -1) {
            OooO0Oo(view, new C2247o0000OOO.OooO00o(iOooo0oO, charSequence, interfaceC2257o0000o));
        }
        return iOooo0oO;
    }

    public static void OooO0Oo(@InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO.OooO00o oooO00o) {
        OooOoo(view);
        o000OO0O(oooO00o.OooO0O0(), view);
        Oooo0OO(view).add(oooO00o);
        o0000o(view, 0);
    }

    public static void OooO0o(@InterfaceC1485da View view, @InterfaceC1485da InterfaceC1874OooOo0 interfaceC1874OooOo0) {
        if (Build.VERSION.SDK_INT >= 28) {
            C1869OooOO0o.OooO00o(view, interfaceC1874OooOo0);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(C4024ok.C4026OooO0o0.o00ooo);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(C4024ok.C4026OooO0o0.o00ooo, arrayList);
        }
        arrayList.add(interfaceC1874OooOo0);
        if (arrayList.size() == 1) {
            OooOo.OooO0oo(view);
        }
    }

    public static void OooO0o0(@InterfaceC1485da View view, @InterfaceC1485da Collection<View> collection, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooOO0O.OooO00o(view, collection, i);
        }
    }

    @InterfaceC1485da
    @Deprecated
    public static SG OooO0oO(@InterfaceC1485da View view) {
        if (OoooO00 == null) {
            OoooO00 = new WeakHashMap<>();
        }
        SG sg = OoooO00.get(view);
        if (sg != null) {
            return sg;
        }
        SG sg2 = new SG(view);
        OoooO00.put(view, sg2);
        return sg2;
    }

    public static void OooO0oo() {
        try {
            Oooo0o = View.class.getDeclaredMethod("dispatchStartTemporaryDetach", null);
            Oooo0oO = View.class.getDeclaredMethod("dispatchFinishTemporaryDetach", null);
        } catch (NoSuchMethodException unused) {
        }
        Oooo0oo = true;
    }

    @InterfaceC0698Jl(expression = "view.canScrollVertically(direction)")
    @Deprecated
    public static boolean OooOO0(View view, int i) {
        return view.canScrollVertically(i);
    }

    public static void OooOO0O(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooOO0.OooO00o(view);
        }
    }

    @Deprecated
    public static int OooOO0o(int i, int i2) {
        return View.combineMeasuredStates(i, i2);
    }

    public static void OooOOO(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            o00O0OOo(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                o00O0OOo((View) parent);
            }
        }
    }

    public static void OooOOO0(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            o00O0OOo(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                o00O0OOo((View) parent);
            }
        }
    }

    @InterfaceC1485da
    public static C2109mJ OooOOOO(@InterfaceC1485da View view, @InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da Rect rect) {
        return C1868OooO0oo.OooO0O0(view, c2109mJ, rect);
    }

    @InterfaceC1485da
    public static C2109mJ OooOOOo(@InterfaceC1485da View view, @InterfaceC1485da C2109mJ c2109mJ) {
        WindowInsets windowInsetsOooo0O0 = c2109mJ.Oooo0O0();
        if (windowInsetsOooo0O0 != null) {
            WindowInsets windowInsetsOooO00o = C1867OooO0oO.OooO00o(view, windowInsetsOooo0O0);
            if (!windowInsetsOooO00o.equals(windowInsetsOooo0O0)) {
                return C2109mJ.Oooo0o0(windowInsetsOooO00o, view);
            }
        }
        return c2109mJ;
    }

    public static boolean OooOOo(@InterfaceC1485da View view, float f, float f2, boolean z) {
        return C1868OooO0oo.OooO0OO(view, f, f2, z);
    }

    public static void OooOOo0(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooOO0.OooO0O0(view);
            return;
        }
        if (!Oooo0oo) {
            OooO0oo();
        }
        Method method = Oooo0oO;
        if (method == null) {
            view.onFinishTemporaryDetach();
        } else {
            try {
                method.invoke(view, null);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean OooOOoo(@InterfaceC1485da View view, float f, float f2) {
        return C1868OooO0oo.OooO0Oo(view, f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean OooOo(@InterfaceC1485da View view, int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr, int i5) {
        if (view instanceof InterfaceC5211t9) {
            return ((InterfaceC5211t9) view).OooO00o(i, i2, i3, i4, iArr, i5);
        }
        if (i5 == 0) {
            return OooOo0o(view, i, i2, i3, i4, iArr);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean OooOo0(@InterfaceC1485da View view, int i, int i2, @InterfaceC0711Ka int[] iArr, @InterfaceC0711Ka int[] iArr2, int i3) {
        if (view instanceof InterfaceC5211t9) {
            return ((InterfaceC5211t9) view).OooO0O0(i, i2, iArr, iArr2, i3);
        }
        if (i3 == 0) {
            return OooOo00(view, i, i2, iArr, iArr2);
        }
        return false;
    }

    public static boolean OooOo00(@InterfaceC1485da View view, int i, int i2, @InterfaceC0711Ka int[] iArr, @InterfaceC0711Ka int[] iArr2) {
        return C1868OooO0oo.OooO0o0(view, i, i2, iArr, iArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void OooOo0O(@InterfaceC1485da View view, int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr, int i5, @InterfaceC1485da int[] iArr2) {
        if (view instanceof InterfaceC5269u9) {
            ((InterfaceC5269u9) view).OooO0OO(i, i2, i3, i4, iArr, i5, iArr2);
        } else {
            OooOo(view, i, i2, i3, i4, iArr, i5);
        }
    }

    public static boolean OooOo0o(@InterfaceC1485da View view, int i, int i2, int i3, int i4, @InterfaceC0711Ka int[] iArr) {
        return C1868OooO0oo.OooO0o(view, i, i2, i3, i4, iArr);
    }

    @XD
    public static boolean OooOoO(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return OooOo.OooO00o(view).OooO0O0(view, keyEvent);
    }

    public static void OooOoO0(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooOO0.OooO0OO(view);
            return;
        }
        if (!Oooo0oo) {
            OooO0oo();
        }
        Method method = Oooo0o;
        if (method == null) {
            view.onStartTemporaryDetach();
        } else {
            try {
                method.invoke(view, null);
            } catch (Exception unused) {
            }
        }
    }

    @XD
    public static boolean OooOoOO(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return OooOo.OooO00o(view).OooO0o(keyEvent);
    }

    public static void OooOoo(@InterfaceC1485da View view) {
        C0918OoooOOo c0918OoooOOoOooOooo = OooOooo(view);
        if (c0918OoooOOoOooOooo == null) {
            c0918OoooOOoOooOooo = new C0918OoooOOo();
        }
        o000OOO(view, c0918OoooOOoOooOooo);
    }

    public static void OooOoo0(@InterfaceC1485da View view) {
        OooOoo(view);
    }

    @Deprecated
    public static int OooOooO() {
        return View.generateViewId();
    }

    @InterfaceC0711Ka
    public static C0918OoooOOo OooOooo(@InterfaceC1485da View view) {
        View.AccessibilityDelegate accessibilityDelegateOooo000 = Oooo000(view);
        if (accessibilityDelegateOooo000 == null) {
            return null;
        }
        return accessibilityDelegateOooo000 instanceof C0918OoooOOo.OooO00o ? ((C0918OoooOOo.OooO00o) accessibilityDelegateOooo000).OooO00o : new C0918OoooOOo(accessibilityDelegateOooo000);
    }

    @InterfaceC0711Ka
    public static PorterDuff.Mode Oooo(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooO0oo(view);
    }

    @InterfaceC0711Ka
    public static C2262o0000o0 Oooo0(@InterfaceC1485da View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = view.getAccessibilityNodeProvider();
        if (accessibilityNodeProvider != null) {
            return new C2262o0000o0(accessibilityNodeProvider);
        }
        return null;
    }

    @InterfaceC0711Ka
    public static View.AccessibilityDelegate Oooo000(@InterfaceC1485da View view) {
        return Build.VERSION.SDK_INT >= 29 ? OooOOO0.OooO00o(view) : Oooo00O(view);
    }

    @InterfaceC0711Ka
    public static View.AccessibilityDelegate Oooo00O(@InterfaceC1485da View view) {
        if (OoooO) {
            return null;
        }
        if (OoooO0O == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                OoooO0O = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                OoooO = true;
                return null;
            }
        }
        try {
            Object obj = OoooO0O.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            OoooO = true;
            return null;
        }
    }

    @InterfaceC0698Jl(expression = "view.getAccessibilityLiveRegion()")
    @Deprecated
    public static int Oooo00o(@InterfaceC1485da View view) {
        return view.getAccessibilityLiveRegion();
    }

    @XD
    @InterfaceC0711Ka
    public static CharSequence Oooo0O0(@InterfaceC1485da View view) {
        return o000O000().OooO0o0(view);
    }

    public static List<C2247o0000OOO.OooO00o> Oooo0OO(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(C4024ok.C4026OooO0o0.OooooOo);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(C4024ok.C4026OooO0o0.OooooOo, arrayList2);
        return arrayList2;
    }

    @InterfaceC0711Ka
    public static C2678o0O0oo0o Oooo0o(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2678o0O0oo0o.OooO0O0(OooOO0O.OooO0O0(view));
        }
        return null;
    }

    @InterfaceC0698Jl(expression = "view.getAlpha()")
    @Deprecated
    public static float Oooo0o0(View view) {
        return view.getAlpha();
    }

    public static int Oooo0oO(View view, @InterfaceC1485da CharSequence charSequence) {
        List<C2247o0000OOO.OooO00o> listOooo0OO = Oooo0OO(view);
        for (int i = 0; i < listOooo0OO.size(); i++) {
            if (TextUtils.equals(charSequence, listOooo0OO.get(i).OooO0OO())) {
                return listOooo0OO.get(i).OooO0O0();
            }
        }
        int i2 = 0;
        int i3 = -1;
        while (true) {
            int[] iArr = o000oOoO;
            if (i2 >= iArr.length || i3 != -1) {
                break;
            }
            int i4 = iArr[i2];
            boolean z = true;
            for (int i5 = 0; i5 < listOooo0OO.size(); i5++) {
                z &= listOooo0OO.get(i5).OooO0O0() != i4;
            }
            if (z) {
                i3 = i4;
            }
            i2++;
        }
        return i3;
    }

    @InterfaceC0711Ka
    public static ColorStateList Oooo0oo(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooO0oO(view);
    }

    public static float OoooO(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooO(view);
    }

    @InterfaceC0711Ka
    public static C3774oOo000Oo OoooO0(@InterfaceC1485da View view) {
        ContentCaptureSession contentCaptureSessionOooO0O0;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionOooO0O0 = OooOOO0.OooO0O0(view)) == null) {
            return null;
        }
        return C3774oOo000Oo.OooO0oO(contentCaptureSessionOooO0O0, view);
    }

    @InterfaceC0698Jl(expression = "view.getClipBounds()")
    @InterfaceC0711Ka
    @Deprecated
    public static Rect OoooO00(@InterfaceC1485da View view) {
        return view.getClipBounds();
    }

    @InterfaceC0698Jl(expression = "view.getDisplay()")
    @InterfaceC0711Ka
    @Deprecated
    public static Display OoooO0O(@InterfaceC1485da View view) {
        return view.getDisplay();
    }

    public static Rect OoooOO0() {
        if (OoooOO0 == null) {
            OoooOO0 = new ThreadLocal<>();
        }
        Rect rect = OoooOO0.get();
        if (rect == null) {
            rect = new Rect();
            OoooOO0.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    @InterfaceC0698Jl(expression = "view.getFitsSystemWindows()")
    @Deprecated
    public static boolean OoooOOO(@InterfaceC1485da View view) {
        return view.getFitsSystemWindows();
    }

    @InterfaceC0698Jl(expression = "view.getImportantForAccessibility()")
    @Deprecated
    public static int OoooOOo(@InterfaceC1485da View view) {
        return view.getImportantForAccessibility();
    }

    @SuppressLint({"InlinedApi"})
    public static int OoooOo0(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooOO0O.OooO0OO(view);
        }
        return 0;
    }

    public static int OoooOoO(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return OooOOO.OooO00o(view);
        }
        return 0;
    }

    @InterfaceC0698Jl(expression = "view.getLabelFor()")
    @Deprecated
    public static int OoooOoo(@InterfaceC1485da View view) {
        return view.getLabelFor();
    }

    @InterfaceC0698Jl(expression = "view.getLayerType()")
    @Deprecated
    public static int Ooooo00(View view) {
        return view.getLayerType();
    }

    @InterfaceC0698Jl(expression = "view.getLayoutDirection()")
    @Deprecated
    public static int Ooooo0o(@InterfaceC1485da View view) {
        return view.getLayoutDirection();
    }

    @InterfaceC0698Jl(expression = "view.getMatrix()")
    @InterfaceC0711Ka
    @Deprecated
    public static Matrix OooooO0(View view) {
        return view.getMatrix();
    }

    @InterfaceC0698Jl(expression = "view.getMeasuredHeightAndState()")
    @Deprecated
    public static int OooooOO(View view) {
        return view.getMeasuredHeightAndState();
    }

    @InterfaceC0698Jl(expression = "view.getMeasuredState()")
    @Deprecated
    public static int OooooOo(View view) {
        return view.getMeasuredState();
    }

    @InterfaceC0698Jl(expression = "view.getMinimumHeight()")
    @Deprecated
    public static int Oooooo(@InterfaceC1485da View view) {
        return view.getMinimumHeight();
    }

    @InterfaceC0698Jl(expression = "view.getMeasuredWidthAndState()")
    @Deprecated
    public static int Oooooo0(View view) {
        return view.getMeasuredWidthAndState();
    }

    @InterfaceC0698Jl(expression = "view.getMinimumWidth()")
    @Deprecated
    public static int OoooooO(@InterfaceC1485da View view) {
        return view.getMinimumWidth();
    }

    public static int Ooooooo(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooOO0O.OooO0Oo(view);
        }
        return -1;
    }

    @InterfaceC0698Jl(expression = "view.setRotationY(value)")
    @Deprecated
    public static void o00(View view, float f) {
        view.setRotationY(f);
    }

    @InterfaceC0698Jl(expression = "v.onPopulateAccessibilityEvent(event)")
    @Deprecated
    public static void o000(View view, AccessibilityEvent accessibilityEvent) {
        view.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    @InterfaceC0698Jl(expression = "view.hasTransientState()")
    @Deprecated
    public static boolean o0000(@InterfaceC1485da View view) {
        return view.hasTransientState();
    }

    @InterfaceC0698Jl(expression = "view.getX()")
    @Deprecated
    public static float o00000(View view) {
        return view.getX();
    }

    public static float o000000(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooOO0o(view);
    }

    @InterfaceC0711Ka
    @Deprecated
    public static QJ o000000O(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return OooOOO.OooO0OO(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return HI.OooO00o(window, view);
                }
                return null;
            }
        }
        return null;
    }

    @InterfaceC0698Jl(expression = "view.getWindowSystemUiVisibility()")
    @Deprecated
    public static int o000000o(@InterfaceC1485da View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float o00000O(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooOOO0(view);
    }

    @InterfaceC0698Jl(expression = "view.getY()")
    @Deprecated
    public static float o00000O0(View view) {
        return view.getY();
    }

    public static boolean o00000OO(@InterfaceC1485da View view) {
        return Oooo000(view) != null;
    }

    public static boolean o00000Oo(@InterfaceC1485da View view) {
        return Build.VERSION.SDK_INT >= 26 ? OooOO0O.OooO0o0(view) : view.hasFocusable();
    }

    public static boolean o00000o0(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooOOO(view);
    }

    @InterfaceC0698Jl(expression = "view.hasOnClickListeners()")
    @Deprecated
    public static boolean o00000oO(@InterfaceC1485da View view) {
        return view.hasOnClickListeners();
    }

    @InterfaceC0698Jl(expression = "view.hasOverlappingRendering()")
    @Deprecated
    public static boolean o00000oo(@InterfaceC1485da View view) {
        return view.hasOverlappingRendering();
    }

    @InterfaceC0698Jl(expression = "view.isInLayout()")
    @Deprecated
    public static boolean o0000O(@InterfaceC1485da View view) {
        return view.isInLayout();
    }

    public static boolean o0000O0(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooOOOO(view);
    }

    @XD
    public static boolean o0000O00(@InterfaceC1485da View view) {
        Boolean boolOooO0o0 = OooO0O0().OooO0o0(view);
        return boolOooO0o0 != null && boolOooO0o0.booleanValue();
    }

    public static boolean o0000O0O(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooOO0O.OooO0oO(view);
        }
        return true;
    }

    @InterfaceC0698Jl(expression = "view.isLaidOut()")
    @Deprecated
    public static boolean o0000OO(@InterfaceC1485da View view) {
        return view.isLaidOut();
    }

    public static boolean o0000OO0(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooOO0O.OooO0oo(view);
        }
        return false;
    }

    @InterfaceC0698Jl(expression = "view.isLayoutDirectionResolved()")
    @Deprecated
    public static boolean o0000OOO(@InterfaceC1485da View view) {
        return view.isLayoutDirectionResolved();
    }

    public static boolean o0000OOo(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooOOOo(view);
    }

    @InterfaceC0698Jl(expression = "view.isPaddingRelative()")
    @Deprecated
    public static boolean o0000Oo(@InterfaceC1485da View view) {
        return view.isPaddingRelative();
    }

    @InterfaceC0698Jl(expression = "view.isOpaque()")
    @Deprecated
    public static boolean o0000Oo0(View view) {
        return view.isOpaque();
    }

    @XD
    public static boolean o0000OoO(@InterfaceC1485da View view) {
        Boolean boolOooO0o0 = o000OO0o().OooO0o0(view);
        return boolOooO0o0 != null && boolOooO0o0.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean o0000Ooo(@InterfaceC1485da View view, int i) {
        if (view instanceof InterfaceC5211t9) {
            ((InterfaceC5211t9) view).OooO0Oo(i);
            return false;
        }
        if (i == 0) {
            return o00000o0(view);
        }
        return false;
    }

    public static void o0000o(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = Oooo0O0(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(Oooo0O0(view));
                    o000o0OO(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError unused) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(view.getParent().getClass().getSimpleName());
                        sb.append(" does not fully implement ViewParent");
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(Oooo0O0(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    @InterfaceC0698Jl(expression = "view.jumpDrawablesToCurrentState()")
    @Deprecated
    public static void o0000o0(View view) {
        view.jumpDrawablesToCurrentState();
    }

    @InterfaceC0711Ka
    public static View o0000o0O(@InterfaceC1485da View view, @InterfaceC0711Ka View view2, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooOO0O.OooO(view, view2, i);
        }
        return null;
    }

    public static boolean o0000oO(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooOO0O.OooO0o(view);
        }
        return false;
    }

    public static void o0000oO0(@InterfaceC1485da View view, int i) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i);
            return;
        }
        Rect rectOoooOO0 = OoooOO0();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectOoooOO0.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectOoooOO0.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z = false;
        }
        OooOOO0(view, i);
        if (z && rectOoooOO0.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectOoooOO0);
        }
    }

    public static void o0000oOO(@InterfaceC1485da View view, int i) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i);
            return;
        }
        Rect rectOoooOO0 = OoooOO0();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectOoooOO0.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectOoooOO0.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z = false;
        }
        OooOOO(view, i);
        if (z && rectOoooOO0.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectOoooOO0);
        }
    }

    @InterfaceC1485da
    public static C2109mJ o0000oOo(@InterfaceC1485da View view, @InterfaceC1485da C2109mJ c2109mJ) {
        WindowInsets windowInsetsOooo0O0 = c2109mJ.Oooo0O0();
        if (windowInsetsOooo0O0 != null) {
            WindowInsets windowInsetsOooO0O0 = C1867OooO0oO.OooO0O0(view, windowInsetsOooo0O0);
            if (!windowInsetsOooO0O0.equals(windowInsetsOooo0O0)) {
                return C2109mJ.Oooo0o0(windowInsetsOooO0O0, view);
            }
        }
        return c2109mJ;
    }

    @InterfaceC0698Jl(expression = "view.isAttachedToWindow()")
    @Deprecated
    public static boolean o0000oo(@InterfaceC1485da View view) {
        return view.isAttachedToWindow();
    }

    @InterfaceC0698Jl(expression = "v.onInitializeAccessibilityEvent(event)")
    @Deprecated
    public static void o0000oo0(View view, AccessibilityEvent accessibilityEvent) {
        view.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @InterfaceC0698Jl(expression = "v.onInitializeAccessibilityNodeInfo(info.unwrap())")
    @Deprecated
    public static void o0000ooO(@InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
        view.onInitializeAccessibilityNodeInfo(c2247o0000OOO.o000ooo());
    }

    @Deprecated
    public static int o000O(int i, int i2, int i3) {
        return View.resolveSizeAndState(i, i2, i3);
    }

    @InterfaceC0698Jl(expression = "view.postOnAnimationDelayed(action, delayMillis)")
    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void o000O0(@InterfaceC1485da View view, @InterfaceC1485da Runnable runnable, long j) {
        view.postOnAnimationDelayed(runnable, j);
    }

    @InterfaceC0698Jl(expression = "view.postInvalidateOnAnimation(left, top, right, bottom)")
    @Deprecated
    public static void o000O00(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        view.postInvalidateOnAnimation(i, i2, i3, i4);
    }

    public static OooO0o<CharSequence> o000O000() {
        return new OooO0O0(C4024ok.C4026OooO0o0.OoooooO, CharSequence.class, 8, 28);
    }

    @InterfaceC0698Jl(expression = "view.postOnAnimation(action)")
    @Deprecated
    public static void o000O00O(@InterfaceC1485da View view, @InterfaceC1485da Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @InterfaceC0711Ka
    public static C3257oO00ooo0 o000O0O(@InterfaceC1485da View view, @InterfaceC1485da C3257oO00ooo0 c3257oO00ooo0) {
        if (Log.isLoggable(OooO00o, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("performReceiveContent: ");
            sb.append(c3257oO00ooo0);
            sb.append(", view=");
            sb.append(view.getClass().getSimpleName());
            sb.append("[");
            sb.append(view.getId());
            sb.append("]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return OooOOOO.OooO0O0(view, c3257oO00ooo0);
        }
        InterfaceC1163Xb interfaceC1163Xb = (InterfaceC1163Xb) view.getTag(C4024ok.C4026OooO0o0.o0OoOo0);
        if (interfaceC1163Xb == null) {
            return o000oOoO(view).OooO00o(c3257oO00ooo0);
        }
        C3257oO00ooo0 c3257oO00ooo0OooO00o = interfaceC1163Xb.OooO00o(view, c3257oO00ooo0);
        if (c3257oO00ooo0OooO00o == null) {
            return null;
        }
        return o000oOoO(view).OooO00o(c3257oO00ooo0OooO00o);
    }

    public static void o000O0O0(@InterfaceC1485da View view, @InterfaceC1485da InterfaceC1874OooOo0 interfaceC1874OooOo0) {
        if (Build.VERSION.SDK_INT >= 28) {
            C1869OooOO0o.OooO0o0(view, interfaceC1874OooOo0);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(C4024ok.C4026OooO0o0.o00ooo);
        if (arrayList != null) {
            arrayList.remove(interfaceC1874OooOo0);
            if (arrayList.size() == 0) {
                OooOo.OooO(view);
            }
        }
    }

    public static void o000O0Oo(@InterfaceC1485da View view, int i) {
        o000OO0O(i, view);
        o0000o(view, 0);
    }

    public static boolean o000O0o(@InterfaceC1485da View view, int i) {
        int iOooO00o = C4418ooO00o0.OooO00o(i);
        if (iOooO00o == -1) {
            return false;
        }
        return view.performHapticFeedback(iOooO00o);
    }

    public static void o000O0o0(@InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO.OooO00o oooO00o, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka InterfaceC2257o0000o interfaceC2257o0000o) {
        if (interfaceC2257o0000o == null && charSequence == null) {
            o000O0Oo(view, oooO00o.OooO0O0());
        } else {
            OooO0Oo(view, oooO00o.OooO00o(charSequence, interfaceC2257o0000o));
        }
    }

    public static void o000O0oO(@InterfaceC1485da View view) {
        C1867OooO0oO.OooO0OO(view);
    }

    @InterfaceC1485da
    public static <T extends View> T o000O0oo(@InterfaceC1485da View view, @InterfaceC4558ooOOOoO int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) C1869OooOO0o.OooO0o(view, i);
        }
        T t = (T) view.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    }

    public static boolean o000OO(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return OooOOO.OooO0Oo(view);
        }
        return false;
    }

    public static boolean o000OO00(@InterfaceC1485da View view) {
        return Build.VERSION.SDK_INT >= 26 ? OooOO0O.OooOO0(view) : view.requestFocus();
    }

    public static void o000OO0O(int i, View view) {
        List<C2247o0000OOO.OooO00o> listOooo0OO = Oooo0OO(view);
        for (int i2 = 0; i2 < listOooo0OO.size(); i2++) {
            if (listOooo0OO.get(i2).OooO0O0() == i) {
                listOooo0OO.remove(i2);
                return;
            }
        }
    }

    public static OooO0o<Boolean> o000OO0o() {
        return new OooO00o(C4024ok.C4026OooO0o0.o00O0O, Boolean.class, 28);
    }

    public static void o000OOO(@InterfaceC1485da View view, @InterfaceC0711Ka C0918OoooOOo c0918OoooOOo) {
        if (c0918OoooOOo == null && (Oooo000(view) instanceof C0918OoooOOo.OooO00o)) {
            c0918OoooOOo = new C0918OoooOOo();
        }
        o000o0OO(view);
        view.setAccessibilityDelegate(c0918OoooOOo == null ? null : c0918OoooOOo.OooO0Oo());
    }

    @InterfaceC0698Jl(expression = "view.getTranslationY()")
    @Deprecated
    public static float o000OOo(View view) {
        return view.getTranslationY();
    }

    @XD
    public static void o000OOo0(@InterfaceC1485da View view, boolean z) {
        OooO0O0().OooO0o(view, Boolean.valueOf(z));
    }

    @InterfaceC0698Jl(expression = "view.setAccessibilityLiveRegion(mode)")
    @Deprecated
    public static void o000OOoO(@InterfaceC1485da View view, int i) {
        view.setAccessibilityLiveRegion(i);
    }

    public static void o000Oo(@InterfaceC1485da View view, @InterfaceC0711Ka String... strArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooOO0O.OooOO0O(view, strArr);
        }
    }

    @InterfaceC0698Jl(expression = "view.postInvalidateOnAnimation()")
    @Deprecated
    public static void o000Oo0(@InterfaceC1485da View view) {
        view.postInvalidateOnAnimation();
    }

    @XD
    public static void o000Oo00(@InterfaceC1485da View view, @InterfaceC0711Ka CharSequence charSequence) {
        o000O000().OooO0o(view, charSequence);
        if (charSequence != null) {
            OoooOOo.OooO00o(view);
        } else {
            OoooOOo.OooO0Oo(view);
        }
    }

    @InterfaceC0698Jl(expression = "view.setActivated(activated)")
    @Deprecated
    public static void o000Oo0O(View view, boolean z) {
        view.setActivated(z);
    }

    @InterfaceC0698Jl(expression = "view.setAlpha(value)")
    @Deprecated
    public static void o000Oo0o(View view, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        view.setAlpha(f);
    }

    @InterfaceC0698Jl(expression = "view.performAccessibilityAction(action, arguments)")
    @Deprecated
    public static boolean o000OoO(@InterfaceC1485da View view, int i, @InterfaceC0711Ka Bundle bundle) {
        return view.performAccessibilityAction(i, bundle);
    }

    public static void o000OoOO(@InterfaceC1485da View view, @InterfaceC0711Ka C2678o0O0oo0o c2678o0O0oo0o) {
        if (Build.VERSION.SDK_INT >= 28) {
            C1869OooOO0o.OooO(view, c2678o0O0oo0o);
        }
    }

    @InterfaceC0698Jl(expression = "view.setBackground(background)")
    @Deprecated
    public static void o000OoOo(@InterfaceC1485da View view, @InterfaceC0711Ka Drawable drawable) {
        view.setBackground(drawable);
    }

    public static boolean o000Ooo(@InterfaceC1485da View view, int i, int i2) {
        int iOooO00o = C4418ooO00o0.OooO00o(i);
        if (iOooO00o == -1) {
            return false;
        }
        return view.performHapticFeedback(iOooO00o, i2);
    }

    public static void o000Ooo0(@InterfaceC1485da View view, @InterfaceC0711Ka ColorStateList colorStateList) {
        int i = Build.VERSION.SDK_INT;
        C1868OooO0oo.OooOOo0(view, colorStateList);
        if (i == 21) {
            Drawable background = view.getBackground();
            boolean z = (C1868OooO0oo.OooO0oO(view) == null && C1868OooO0oo.OooO0oo(view) == null) ? false : true;
            if (background == null || !z) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    public static void o000OooO(@InterfaceC1485da View view, @InterfaceC0711Ka PorterDuff.Mode mode) {
        int i = Build.VERSION.SDK_INT;
        C1868OooO0oo.OooOOo(view, mode);
        if (i == 21) {
            Drawable background = view.getBackground();
            boolean z = (C1868OooO0oo.OooO0oO(view) == null && C1868OooO0oo.OooO0oo(view) == null) ? false : true;
            if (background == null || !z) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    @Deprecated
    public static void o000Oooo(ViewGroup viewGroup, boolean z) {
        if (OoooO0 == null) {
            try {
                OoooO0 = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            OoooO0.setAccessible(true);
        }
        try {
            OoooO0.invoke(viewGroup, Boolean.valueOf(z));
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
        }
    }

    public static void o000o00(@InterfaceC1485da View view, @InterfaceC0711Ka C3774oOo000Oo c3774oOo000Oo) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooOOO0.OooO0o0(view, c3774oOo000Oo);
        }
    }

    @InterfaceC0698Jl(expression = "view.setClipBounds(clipBounds)")
    @Deprecated
    public static void o000o000(@InterfaceC1485da View view, @InterfaceC0711Ka Rect rect) {
        view.setClipBounds(rect);
    }

    public static void o000o00O(@InterfaceC1485da View view, float f) {
        C1868OooO0oo.OooOOoo(view, f);
    }

    @InterfaceC0698Jl(expression = "view.setFitsSystemWindows(fitSystemWindows)")
    @Deprecated
    public static void o000o00o(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    @XD
    @InterfaceC0698Jl(expression = "view.setImportantForAccessibility(mode)")
    @Deprecated
    public static void o000o0O(@InterfaceC1485da View view, int i) {
        view.setImportantForAccessibility(i);
    }

    @InterfaceC0698Jl(expression = "view.setHasTransientState(hasTransientState)")
    @Deprecated
    public static void o000o0O0(@InterfaceC1485da View view, boolean z) {
        view.setHasTransientState(z);
    }

    public static void o000o0OO(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static void o000o0Oo(@InterfaceC1485da View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooOO0O.OooOOO0(view, i);
        }
    }

    public static void o000o0o(@InterfaceC1485da View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooOO0O.OooOOO(view, z);
        }
    }

    public static void o000o0o0(@InterfaceC1485da View view, int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            OooOOO.OooO0o0(view, i);
        }
    }

    @InterfaceC0698Jl(expression = "view.setLabelFor(labeledId)")
    @Deprecated
    public static void o000o0oO(@InterfaceC1485da View view, @InterfaceC4558ooOOOoO int i) {
        view.setLabelFor(i);
    }

    @InterfaceC0698Jl(expression = "view.setLayerPaint(paint)")
    @Deprecated
    public static void o000o0oo(@InterfaceC1485da View view, @InterfaceC0711Ka Paint paint) {
        view.setLayerPaint(paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1194Yb o000oOoO(@InterfaceC1485da View view) {
        return view instanceof InterfaceC1194Yb ? (InterfaceC1194Yb) view : OoooOOO;
    }

    @InterfaceC0698Jl(expression = "view.setLayerType(layerType, paint)")
    @Deprecated
    public static void o000oOoo(View view, int i, Paint paint) {
        view.setLayerType(i, paint);
    }

    public static void o000oo(@InterfaceC1485da View view, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka InterfaceC1163Xb interfaceC1163Xb) {
        if (Build.VERSION.SDK_INT >= 31) {
            OooOOOO.OooO0OO(view, strArr, interfaceC1163Xb);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z = false;
        if (interfaceC1163Xb != null) {
            C1827ih.OooO0O0(strArr != null, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (str.startsWith("*")) {
                    z = true;
                    break;
                }
            }
            C1827ih.OooO0O0(!z, "A MIME type set here must not start with *: " + Arrays.toString(strArr));
        }
        view.setTag(C4024ok.C4026OooO0o0.ooOO, strArr);
        view.setTag(C4024ok.C4026OooO0o0.o0OoOo0, interfaceC1163Xb);
    }

    public static void o000oo0(@InterfaceC1485da View view, boolean z) {
        C1868OooO0oo.OooOo00(view, z);
    }

    @InterfaceC0698Jl(expression = "view.setLayoutDirection(layoutDirection)")
    @Deprecated
    public static void o000oo00(@InterfaceC1485da View view, int i) {
        view.setLayoutDirection(i);
    }

    public static void o000oo0O(@InterfaceC1485da View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooOO0O.OooOOOO(view, i);
        }
    }

    public static void o000oo0o(@InterfaceC1485da View view, @InterfaceC0711Ka InterfaceC0567Fb interfaceC0567Fb) {
        C1868OooO0oo.OooOo0(view, interfaceC0567Fb);
    }

    @InterfaceC0698Jl(expression = "view.setPaddingRelative(start, top, end, bottom)")
    @Deprecated
    public static void o000ooO(@InterfaceC1485da View view, @InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC5553yi int i3, @InterfaceC5553yi int i4) {
        view.setPaddingRelative(i, i2, i3, i4);
    }

    @InterfaceC0698Jl(expression = "view.setOverScrollMode(overScrollMode)")
    @Deprecated
    public static void o000ooO0(View view, int i) {
        view.setOverScrollMode(i);
    }

    @InterfaceC0698Jl(expression = "view.setPivotX(value)")
    @Deprecated
    public static void o000ooOO(View view, float f) {
        view.setPivotX(f);
    }

    public static void o000ooo(@InterfaceC1485da View view, @InterfaceC0711Ka C5118rg c5118rg) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooOO0.OooO0Oo(view, C1738hG.OooO00o(c5118rg != null ? c5118rg.OooO0O0() : null));
        }
    }

    @InterfaceC0698Jl(expression = "view.setPivotY(value)")
    @Deprecated
    public static void o000ooo0(View view, float f) {
        view.setPivotY(f);
    }

    @InterfaceC0698Jl(expression = "view.setRotation(value)")
    @Deprecated
    public static void o000oooO(View view, float f) {
        view.setRotation(f);
    }

    @InterfaceC0698Jl(expression = "view.setRotationX(value)")
    @Deprecated
    public static void o000oooo(View view, float f) {
        view.setRotationX(f);
    }

    @InterfaceC0698Jl(expression = "view.setX(value)")
    @Deprecated
    public static void o00O0(View view, float f) {
        view.setX(f);
    }

    public static void o00O00(@InterfaceC1485da View view, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO.OooO0Oo(view, i, i2);
        }
    }

    @XD
    public static void o00O000(@InterfaceC1485da View view, boolean z) {
        o000OO0o().OooO0o(view, Boolean.valueOf(z));
    }

    @InterfaceC0698Jl(expression = "view.setSaveFromParentEnabled(enabled)")
    @Deprecated
    public static void o00O0000(View view, boolean z) {
        view.setSaveFromParentEnabled(z);
    }

    public static void o00O000o(@InterfaceC1485da View view, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO.OooO0OO(view, i);
        }
    }

    @XD
    public static void o00O00O(@InterfaceC1485da View view, @InterfaceC0711Ka CharSequence charSequence) {
        oo0o0O0().OooO0o(view, charSequence);
    }

    public static void o00O00OO(@InterfaceC1485da View view, @InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooOO0O.OooOOOo(view, charSequence);
        }
    }

    public static void o00O00Oo(@InterfaceC1485da View view, @InterfaceC0711Ka String str) {
        C1868OooO0oo.OooOo0O(view, str);
    }

    @InterfaceC0698Jl(expression = "view.setTranslationY(value)")
    @Deprecated
    public static void o00O00o(View view, float f) {
        view.setTranslationY(f);
    }

    @InterfaceC0698Jl(expression = "view.setTranslationX(value)")
    @Deprecated
    public static void o00O00o0(View view, float f) {
        view.setTranslationX(f);
    }

    public static void o00O00oO(@InterfaceC1485da View view, float f) {
        C1868OooO0oo.OooOo0o(view, f);
    }

    @InterfaceC0698Jl(expression = "view.getPaddingEnd()")
    @InterfaceC5553yi
    @Deprecated
    public static int o00O0O(@InterfaceC1485da View view) {
        return view.getPaddingEnd();
    }

    public static void o00O0O0(@InterfaceC1485da View view, float f) {
        C1868OooO0oo.OooOo(view, f);
    }

    @InterfaceC0698Jl(expression = "view.setY(value)")
    @Deprecated
    public static void o00O0O00(View view, float f) {
        view.setY(f);
    }

    public static boolean o00O0O0O(@InterfaceC1485da View view, @InterfaceC0711Ka ClipData clipData, @InterfaceC1485da View.DragShadowBuilder dragShadowBuilder, @InterfaceC0711Ka Object obj, int i) {
        return Build.VERSION.SDK_INT >= 24 ? OooOO0.OooO0o0(view, clipData, dragShadowBuilder, obj, i) : view.startDrag(clipData, dragShadowBuilder, obj, i);
    }

    public static boolean o00O0O0o(@InterfaceC1485da View view, int i) {
        return C1868OooO0oo.OooOoO0(view, i);
    }

    public static void o00O0OO(@InterfaceC1485da View view) {
        C1868OooO0oo.OooOoO(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean o00O0OO0(@InterfaceC1485da View view, int i, int i2) {
        if (view instanceof InterfaceC5211t9) {
            return ((InterfaceC5211t9) view).OooO0o(i, i2);
        }
        if (i2 == 0) {
            return o00O0O0o(view, i);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o00O0OOO(@InterfaceC1485da View view, int i) {
        if (view instanceof InterfaceC5211t9) {
            ((InterfaceC5211t9) view).OooO0oO(i);
        } else if (i == 0) {
            o00O0OO(view);
        }
    }

    public static void o00O0OOo(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static void o00O0Oo0(@InterfaceC1485da View view, @InterfaceC1485da View.DragShadowBuilder dragShadowBuilder) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooOO0.OooO0o(view, dragShadowBuilder);
        }
    }

    @InterfaceC0698Jl(expression = "view.getPaddingStart()")
    @InterfaceC5553yi
    @Deprecated
    public static int o00Oo0(@InterfaceC1485da View view) {
        return view.getPaddingStart();
    }

    @InterfaceC0698Jl(expression = "view.getParentForAccessibility()")
    @InterfaceC0711Ka
    @Deprecated
    public static ViewParent o00Ooo(@InterfaceC1485da View view) {
        return view.getParentForAccessibility();
    }

    @InterfaceC0698Jl(expression = "view.getPivotX()")
    @Deprecated
    public static float o00o0O(View view) {
        return view.getPivotX();
    }

    @InterfaceC0698Jl(expression = "view.getRotationX()")
    @Deprecated
    public static float o00oO0O(View view) {
        return view.getRotationX();
    }

    @InterfaceC0698Jl(expression = "view.getRotation()")
    @Deprecated
    public static float o00oO0o(View view) {
        return view.getRotation();
    }

    @InterfaceC0698Jl(expression = "view.setScaleY(value)")
    @Deprecated
    public static void o00oOoo(View view, float f) {
        view.setScaleY(f);
    }

    @InterfaceC0698Jl(expression = "view.getPivotY()")
    @Deprecated
    public static float o00ooo(View view) {
        return view.getPivotY();
    }

    @InterfaceC0698Jl(expression = "view.getTranslationX()")
    @Deprecated
    public static float o0O0O00(View view) {
        return view.getTranslationX();
    }

    @InterfaceC0698Jl(expression = "view.setScaleX(value)")
    @Deprecated
    public static void o0O0ooO(View view, float f) {
        view.setScaleX(f);
    }

    @InterfaceC1485da
    public static List<Rect> o0OO00O(@InterfaceC1485da View view) {
        return Build.VERSION.SDK_INT >= 29 ? OooOOO0.OooO0OO(view) : Collections.emptyList();
    }

    public static int o0OOO0o(@InterfaceC1485da View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO.OooO0O0(view);
        }
        return 0;
    }

    @XD
    @InterfaceC0711Ka
    public static CharSequence o0Oo0oo(@InterfaceC1485da View view) {
        return oo0o0O0().OooO0o0(view);
    }

    public static void o0OoO0o(@InterfaceC1485da View view, @InterfaceC1485da @SuppressLint({"ContextFirst"}) Context context, @InterfaceC1485da int[] iArr, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC1485da TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooOOO0.OooO0Oo(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    @InterfaceC0711Ka
    public static String[] o0OoOo0(@InterfaceC1485da View view) {
        return Build.VERSION.SDK_INT >= 31 ? OooOOOO.OooO00o(view) : (String[]) view.getTag(C4024ok.C4026OooO0o0.ooOO);
    }

    @InterfaceC0698Jl(expression = "view.getRotationY()")
    @Deprecated
    public static float o0ooOO0(View view) {
        return view.getRotationY();
    }

    @InterfaceC0698Jl(expression = "view.getScaleX()")
    @Deprecated
    public static float o0ooOOo(View view) {
        return view.getScaleX();
    }

    @InterfaceC0698Jl(expression = "view.getScaleY()")
    @Deprecated
    public static float o0ooOoO(View view) {
        return view.getScaleY();
    }

    public static void oOO00O(@InterfaceC1485da View view, @InterfaceC1485da List<Rect> list) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooOOO0.OooO0o(view, list);
        }
    }

    @InterfaceC0711Ka
    public static C2109mJ oo000o(@InterfaceC1485da View view) {
        return Build.VERSION.SDK_INT >= 23 ? OooO.OooO00o(view) : C1868OooO0oo.OooOO0(view);
    }

    public static void oo00o(@InterfaceC1485da View view, @InterfaceC0711Ka LI.OooO0O0 oooO0O0) {
        LI.OooO0oo(view, oooO0O0);
    }

    public static OooO0o<CharSequence> oo0o0O0() {
        return new OooO0OO(C4024ok.C4026OooO0o0.o00Oo0, CharSequence.class, 64, 30);
    }

    @InterfaceC0711Ka
    public static String oo0o0Oo(@InterfaceC1485da View view) {
        return C1868OooO0oo.OooOO0O(view);
    }

    @InterfaceC0698Jl(expression = "view.getOverScrollMode()")
    @Deprecated
    public static int ooOO(View view) {
        return view.getOverScrollMode();
    }

    public static void oooo00o(@InterfaceC1485da View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooOO0O.OooOO0o(view, z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jG$OooO0o0, reason: case insensitive filesystem */
    public static class ViewTreeObserverOnGlobalLayoutListenerC1866OooO0o0 implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
        public final WeakHashMap<View, Boolean> OooOOoo = new WeakHashMap<>();

        public void OooO00o(View view) {
            this.OooOOoo.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                OooO0OO(view);
            }
        }

        public final void OooO0O0(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            boolean z = key.isShown() && key.getWindowVisibility() == 0;
            if (zBooleanValue != z) {
                C1864jG.o0000o(key, z ? 16 : 32);
                entry.setValue(Boolean.valueOf(z));
            }
        }

        public final void OooO0OO(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        public void OooO0Oo(View view) {
            this.OooOOoo.remove(view);
            view.removeOnAttachStateChangeListener(this);
            OooO0o0(view);
        }

        public final void OooO0o0(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator<Map.Entry<View, Boolean>> it = this.OooOOoo.entrySet().iterator();
                while (it.hasNext()) {
                    OooO0O0(it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            OooO0OO(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ C3257oO00ooo0 o0000o0o(C3257oO00ooo0 c3257oO00ooo0) {
        return c3257oO00ooo0;
    }
}
