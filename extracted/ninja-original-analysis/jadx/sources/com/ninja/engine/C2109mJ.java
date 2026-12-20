package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.mJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2109mJ {
    public static final String OooO0O0 = "WindowInsetsCompat";

    @InterfaceC1485da
    public static final C2109mJ OooO0OO;
    public final C2114OooOO0o OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO */
    @InterfaceC1300am(28)
    public static class OooO extends C2113OooO0oo {
        public OooO(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da WindowInsets windowInsets) {
            super(c2109mJ, windowInsets);
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C2109mJ OooO00o() {
            return C2109mJ.Oooo0OO(this.OooO0OO.consumeDisplayCutout());
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC0711Ka
        public C3554oOOO0 OooO0o() {
            return C3554oOOO0.OooOO0(this.OooO0OO.getDisplayCutout());
        }

        @Override // com.ninja.engine.C2109mJ.C2112OooO0oO, com.ninja.engine.C2109mJ.C2114OooOO0o
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OooO)) {
                return false;
            }
            OooO oooO = (OooO) obj;
            return Objects.equals(this.OooO0OO, oooO.OooO0OO) && Objects.equals(this.OooO0oO, oooO.OooO0oO);
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public int hashCode() {
            return this.OooO0OO.hashCode();
        }

        public OooO(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da OooO oooO) {
            super(c2109mJ, oooO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO00o */
    @InterfaceC1300am(21)
    @SuppressLint({"SoonBlockedPrivateApi"})
    public static class OooO00o {
        public static Field OooO00o;
        public static Field OooO0O0;
        public static Field OooO0OO;
        public static boolean OooO0Oo;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                OooO00o = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                OooO0O0 = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                OooO0OO = declaredField3;
                declaredField3.setAccessible(true);
                OooO0Oo = true;
            } catch (ReflectiveOperationException e) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to get visible insets from AttachInfo ");
                sb.append(e.getMessage());
            }
        }

        @InterfaceC0711Ka
        public static C2109mJ OooO00o(@InterfaceC1485da View view) {
            if (OooO0Oo && view.isAttachedToWindow()) {
                try {
                    Object obj = OooO00o.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) OooO0O0.get(obj);
                        Rect rect2 = (Rect) OooO0OO.get(obj);
                        if (rect != null && rect2 != null) {
                            C2109mJ c2109mJOooO00o = new OooO0O0().OooO0o(C4659ooOoOoOO.OooO0o0(rect)).OooO0oo(C4659ooOoOoOO.OooO0o0(rect2)).OooO00o();
                            c2109mJOooO00o.Oooo00o(c2109mJOooO00o);
                            c2109mJOooO00o.OooO0Oo(view.getRootView());
                            return c2109mJOooO00o;
                        }
                    }
                } catch (IllegalAccessException e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to get insets from AttachInfo. ");
                    sb.append(e.getMessage());
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO0O0 */
    public static final class OooO0O0 {
        public final OooO0o OooO00o;

        public OooO0O0() {
            int i = Build.VERSION.SDK_INT;
            this.OooO00o = i >= 30 ? new C2111OooO0o0() : i >= 29 ? new C2110OooO0Oo() : new OooO0OO();
        }

        @InterfaceC1485da
        @Deprecated
        public OooO0O0 OooO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO00o.OooOO0(c4659ooOoOoOO);
            return this;
        }

        @InterfaceC1485da
        public C2109mJ OooO00o() {
            return this.OooO00o.OooO0O0();
        }

        @InterfaceC1485da
        public OooO0O0 OooO0O0(@InterfaceC0711Ka C3554oOOO0 c3554oOOO0) {
            this.OooO00o.OooO0OO(c3554oOOO0);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0OO(int i, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO00o.OooO0Oo(i, c4659ooOoOoOO);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0Oo(int i, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO00o.OooO0o0(i, c4659ooOoOoOO);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public OooO0O0 OooO0o(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO00o.OooO0oO(c4659ooOoOoOO);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public OooO0O0 OooO0o0(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO00o.OooO0o(c4659ooOoOoOO);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public OooO0O0 OooO0oO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO00o.OooO0oo(c4659ooOoOoOO);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public OooO0O0 OooO0oo(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO00o.OooO(c4659ooOoOoOO);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOO0(int i, boolean z) {
            this.OooO00o.OooOO0O(i, z);
            return this;
        }

        public OooO0O0(@InterfaceC1485da C2109mJ c2109mJ) {
            int i = Build.VERSION.SDK_INT;
            this.OooO00o = i >= 30 ? new C2111OooO0o0(c2109mJ) : i >= 29 ? new C2110OooO0Oo(c2109mJ) : new OooO0OO(c2109mJ);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO0OO */
    @InterfaceC1300am(api = 20)
    public static class OooO0OO extends OooO0o {
        public static boolean OooO0o = false;
        public static Field OooO0o0 = null;
        public static Constructor<WindowInsets> OooO0oO = null;
        public static boolean OooO0oo = false;
        public WindowInsets OooO0OO;
        public C4659ooOoOoOO OooO0Oo;

        public OooO0OO() {
            this.OooO0OO = OooOO0o();
        }

        @InterfaceC0711Ka
        private static WindowInsets OooOO0o() {
            if (!OooO0o) {
                try {
                    OooO0o0 = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                OooO0o = true;
            }
            Field field = OooO0o0;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!OooO0oo) {
                try {
                    OooO0oO = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                OooO0oo = true;
            }
            Constructor<WindowInsets> constructor = OooO0oO;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            WindowInsets windowInsets = this.OooO0OO;
            if (windowInsets != null) {
                this.OooO0OO = windowInsets.replaceSystemWindowInsets(c4659ooOoOoOO.OooO00o, c4659ooOoOoOO.OooO0O0, c4659ooOoOoOO.OooO0OO, c4659ooOoOoOO.OooO0Oo);
            }
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        @InterfaceC1485da
        public C2109mJ OooO0O0() {
            OooO00o();
            C2109mJ c2109mJOooo0OO = C2109mJ.Oooo0OO(this.OooO0OO);
            c2109mJOooo0OO.Oooo000(this.OooO0O0);
            c2109mJOooo0OO.Oooo0(this.OooO0Oo);
            return c2109mJOooo0OO;
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO0oO(@InterfaceC0711Ka C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0Oo = c4659ooOoOoOO;
        }

        public OooO0OO(@InterfaceC1485da C2109mJ c2109mJ) {
            super(c2109mJ);
            this.OooO0OO = c2109mJ.Oooo0O0();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(api = 29)
    public static class C2110OooO0Oo extends OooO0o {
        public final WindowInsets.Builder OooO0OO;

        public C2110OooO0Oo() {
            this.OooO0OO = C5347vJ.OooO00o();
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0OO.setSystemWindowInsets(c4659ooOoOoOO.OooO0oo());
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        @InterfaceC1485da
        public C2109mJ OooO0O0() {
            OooO00o();
            C2109mJ c2109mJOooo0OO = C2109mJ.Oooo0OO(this.OooO0OO.build());
            c2109mJOooo0OO.Oooo000(this.OooO0O0);
            return c2109mJOooo0OO;
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO0OO(@InterfaceC0711Ka C3554oOOO0 c3554oOOO0) {
            this.OooO0OO.setDisplayCutout(c3554oOOO0 != null ? c3554oOOO0.OooO() : null);
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO0o(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0OO.setMandatorySystemGestureInsets(c4659ooOoOoOO.OooO0oo());
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO0oO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0OO.setStableInsets(c4659ooOoOoOO.OooO0oo());
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO0oo(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0OO.setSystemGestureInsets(c4659ooOoOoOO.OooO0oo());
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooOO0(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0OO.setTappableElementInsets(c4659ooOoOoOO.OooO0oo());
        }

        public C2110OooO0Oo(@InterfaceC1485da C2109mJ c2109mJ) {
            super(c2109mJ);
            WindowInsets windowInsetsOooo0O0 = c2109mJ.Oooo0O0();
            this.OooO0OO = windowInsetsOooo0O0 != null ? C5279uJ.OooO00o(windowInsetsOooo0O0) : C5347vJ.OooO00o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO0o */
    public static class OooO0o {
        public final C2109mJ OooO00o;
        public C4659ooOoOoOO[] OooO0O0;

        public OooO0o() {
            this(new C2109mJ((C2109mJ) null));
        }

        public final void OooO00o() {
            C4659ooOoOoOO[] c4659ooOoOoOOArr = this.OooO0O0;
            if (c4659ooOoOoOOArr != null) {
                C4659ooOoOoOO c4659ooOoOoOOOooO0o = c4659ooOoOoOOArr[OooOOO0.OooO0o0(1)];
                C4659ooOoOoOO c4659ooOoOoOOOooO0o2 = this.OooO0O0[OooOOO0.OooO0o0(2)];
                if (c4659ooOoOoOOOooO0o2 == null) {
                    c4659ooOoOoOOOooO0o2 = this.OooO00o.OooO0o(2);
                }
                if (c4659ooOoOoOOOooO0o == null) {
                    c4659ooOoOoOOOooO0o = this.OooO00o.OooO0o(1);
                }
                OooO(C4659ooOoOoOO.OooO0O0(c4659ooOoOoOOOooO0o, c4659ooOoOoOOOooO0o2));
                C4659ooOoOoOO c4659ooOoOoOO = this.OooO0O0[OooOOO0.OooO0o0(16)];
                if (c4659ooOoOoOO != null) {
                    OooO0oo(c4659ooOoOoOO);
                }
                C4659ooOoOoOO c4659ooOoOoOO2 = this.OooO0O0[OooOOO0.OooO0o0(32)];
                if (c4659ooOoOoOO2 != null) {
                    OooO0o(c4659ooOoOoOO2);
                }
                C4659ooOoOoOO c4659ooOoOoOO3 = this.OooO0O0[OooOOO0.OooO0o0(64)];
                if (c4659ooOoOoOO3 != null) {
                    OooOO0(c4659ooOoOoOO3);
                }
            }
        }

        @InterfaceC1485da
        public C2109mJ OooO0O0() {
            OooO00o();
            return this.OooO00o;
        }

        public void OooO0Oo(int i, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            if (this.OooO0O0 == null) {
                this.OooO0O0 = new C4659ooOoOoOO[9];
            }
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    this.OooO0O0[OooOOO0.OooO0o0(i2)] = c4659ooOoOoOO;
                }
            }
        }

        public void OooO0o0(int i, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            if (i == 8) {
                throw new IllegalArgumentException("Ignoring visibility inset not available for IME");
            }
        }

        public OooO0o(@InterfaceC1485da C2109mJ c2109mJ) {
            this.OooO00o = c2109mJ;
        }

        public void OooO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
        }

        public void OooO0OO(@InterfaceC0711Ka C3554oOOO0 c3554oOOO0) {
        }

        public void OooO0o(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
        }

        public void OooO0oO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
        }

        public void OooO0oo(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
        }

        public void OooOO0(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
        }

        public void OooOO0O(int i, boolean z) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(30)
    public static class C2111OooO0o0 extends C2110OooO0Oo {
        public C2111OooO0o0() {
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO0Oo(int i, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0OO.setInsets(OooOOO.OooO00o(i), c4659ooOoOoOO.OooO0oo());
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooO0o0(int i, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0OO.setInsetsIgnoringVisibility(OooOOO.OooO00o(i), c4659ooOoOoOO.OooO0oo());
        }

        @Override // com.ninja.engine.C2109mJ.OooO0o
        public void OooOO0O(int i, boolean z) {
            this.OooO0OO.setVisible(OooOOO.OooO00o(i), z);
        }

        public C2111OooO0o0(@InterfaceC1485da C2109mJ c2109mJ) {
            super(c2109mJ);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(20)
    public static class C2112OooO0oO extends C2114OooOO0o {
        public static Method OooO = null;
        public static boolean OooO0oo = false;
        public static Class<?> OooOO0;
        public static Field OooOO0O;
        public static Field OooOO0o;

        @InterfaceC1485da
        public final WindowInsets OooO0OO;
        public C4659ooOoOoOO[] OooO0Oo;
        public C2109mJ OooO0o;
        public C4659ooOoOoOO OooO0o0;
        public C4659ooOoOoOO OooO0oO;

        public C2112OooO0oO(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da WindowInsets windowInsets) {
            super(c2109mJ);
            this.OooO0o0 = null;
            this.OooO0OO = windowInsets;
        }

        private C4659ooOoOoOO OooOo() {
            C2109mJ c2109mJ = this.OooO0o;
            return c2109mJ != null ? c2109mJ.OooOOO0() : C4659ooOoOoOO.OooO0o0;
        }

        @InterfaceC1485da
        @SuppressLint({"WrongConstant"})
        private C4659ooOoOoOO OooOo0O(int i, boolean z) {
            C4659ooOoOoOO c4659ooOoOoOOOooO0O0 = C4659ooOoOoOO.OooO0o0;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    c4659ooOoOoOOOooO0O0 = C4659ooOoOoOO.OooO0O0(c4659ooOoOoOOOooO0O0, OooOo0o(i2, z));
                }
            }
            return c4659ooOoOoOOOooO0O0;
        }

        @InterfaceC0711Ka
        private C4659ooOoOoOO OooOoO0(@InterfaceC1485da View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!OooO0oo) {
                OooOoOO();
            }
            Method method = OooO;
            if (method != null && OooOO0 != null && OooOO0O != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) OooOO0O.get(OooOO0o.get(objInvoke));
                    if (rect != null) {
                        return C4659ooOoOoOO.OooO0o0(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to get visible insets. (Reflection error). ");
                    sb.append(e.getMessage());
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void OooOoOO() {
            try {
                OooO = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                OooOO0 = cls;
                OooOO0O = cls.getDeclaredField("mVisibleInsets");
                OooOO0o = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                OooOO0O.setAccessible(true);
                OooOO0o.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to get visible insets. (Reflection error). ");
                sb.append(e.getMessage());
            }
            OooO0oo = true;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public void OooO0Oo(@InterfaceC1485da View view) {
            C4659ooOoOoOO c4659ooOoOoOOOooOoO0 = OooOoO0(view);
            if (c4659ooOoOoOOOooOoO0 == null) {
                c4659ooOoOoOOOooOoO0 = C4659ooOoOoOO.OooO0o0;
            }
            OooOOoo(c4659ooOoOoOOOooOoO0);
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public void OooO0o0(@InterfaceC1485da C2109mJ c2109mJ) {
            c2109mJ.Oooo00o(this.OooO0o);
            c2109mJ.Oooo00O(this.OooO0oO);
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C4659ooOoOoOO OooO0oO(int i) {
            return OooOo0O(i, false);
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C4659ooOoOoOO OooO0oo(int i) {
            return OooOo0O(i, true);
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public final C4659ooOoOoOO OooOO0o() {
            if (this.OooO0o0 == null) {
                this.OooO0o0 = C4659ooOoOoOO.OooO0Oo(this.OooO0OO.getSystemWindowInsetLeft(), this.OooO0OO.getSystemWindowInsetTop(), this.OooO0OO.getSystemWindowInsetRight(), this.OooO0OO.getSystemWindowInsetBottom());
            }
            return this.OooO0o0;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C2109mJ OooOOO(int i, int i2, int i3, int i4) {
            OooO0O0 oooO0O0 = new OooO0O0(C2109mJ.Oooo0OO(this.OooO0OO));
            oooO0O0.OooO0oo(C2109mJ.OooOoO(OooOO0o(), i, i2, i3, i4));
            oooO0O0.OooO0o(C2109mJ.OooOoO(OooOO0(), i, i2, i3, i4));
            return oooO0O0.OooO00o();
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public boolean OooOOOo() {
            return this.OooO0OO.isRound();
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public void OooOOo(C4659ooOoOoOO[] c4659ooOoOoOOArr) {
            this.OooO0Oo = c4659ooOoOoOOArr;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @SuppressLint({"WrongConstant"})
        public boolean OooOOo0(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0 && !OooOoO(i2)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public void OooOOoo(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooO0oO = c4659ooOoOoOO;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public void OooOo00(@InterfaceC0711Ka C2109mJ c2109mJ) {
            this.OooO0o = c2109mJ;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooOo0o(int i, boolean z) {
            C4659ooOoOoOO c4659ooOoOoOOOooOOO0;
            int i2;
            if (i == 1) {
                return z ? C4659ooOoOoOO.OooO0Oo(0, Math.max(OooOo().OooO0O0, OooOO0o().OooO0O0), 0, 0) : C4659ooOoOoOO.OooO0Oo(0, OooOO0o().OooO0O0, 0, 0);
            }
            if (i == 2) {
                if (z) {
                    C4659ooOoOoOO c4659ooOoOoOOOooOo = OooOo();
                    C4659ooOoOoOO c4659ooOoOoOOOooOO0 = OooOO0();
                    return C4659ooOoOoOO.OooO0Oo(Math.max(c4659ooOoOoOOOooOo.OooO00o, c4659ooOoOoOOOooOO0.OooO00o), 0, Math.max(c4659ooOoOoOOOooOo.OooO0OO, c4659ooOoOoOOOooOO0.OooO0OO), Math.max(c4659ooOoOoOOOooOo.OooO0Oo, c4659ooOoOoOOOooOO0.OooO0Oo));
                }
                C4659ooOoOoOO c4659ooOoOoOOOooOO0o = OooOO0o();
                C2109mJ c2109mJ = this.OooO0o;
                c4659ooOoOoOOOooOOO0 = c2109mJ != null ? c2109mJ.OooOOO0() : null;
                int iMin = c4659ooOoOoOOOooOO0o.OooO0Oo;
                if (c4659ooOoOoOOOooOOO0 != null) {
                    iMin = Math.min(iMin, c4659ooOoOoOOOooOOO0.OooO0Oo);
                }
                return C4659ooOoOoOO.OooO0Oo(c4659ooOoOoOOOooOO0o.OooO00o, 0, c4659ooOoOoOOOooOO0o.OooO0OO, iMin);
            }
            if (i != 8) {
                if (i == 16) {
                    return OooOO0O();
                }
                if (i == 32) {
                    return OooO();
                }
                if (i == 64) {
                    return OooOOO0();
                }
                if (i != 128) {
                    return C4659ooOoOoOO.OooO0o0;
                }
                C2109mJ c2109mJ2 = this.OooO0o;
                C3554oOOO0 c3554oOOO0OooO0o0 = c2109mJ2 != null ? c2109mJ2.OooO0o0() : OooO0o();
                return c3554oOOO0OooO0o0 != null ? C4659ooOoOoOO.OooO0Oo(c3554oOOO0OooO0o0.OooO0o0(), c3554oOOO0OooO0o0.OooO0oO(), c3554oOOO0OooO0o0.OooO0o(), c3554oOOO0OooO0o0.OooO0Oo()) : C4659ooOoOoOO.OooO0o0;
            }
            C4659ooOoOoOO[] c4659ooOoOoOOArr = this.OooO0Oo;
            c4659ooOoOoOOOooOOO0 = c4659ooOoOoOOArr != null ? c4659ooOoOoOOArr[OooOOO0.OooO0o0(8)] : null;
            if (c4659ooOoOoOOOooOOO0 != null) {
                return c4659ooOoOoOOOooOOO0;
            }
            C4659ooOoOoOO c4659ooOoOoOOOooOO0o2 = OooOO0o();
            C4659ooOoOoOO c4659ooOoOoOOOooOo2 = OooOo();
            int i3 = c4659ooOoOoOOOooOO0o2.OooO0Oo;
            if (i3 > c4659ooOoOoOOOooOo2.OooO0Oo) {
                return C4659ooOoOoOO.OooO0Oo(0, 0, 0, i3);
            }
            C4659ooOoOoOO c4659ooOoOoOO = this.OooO0oO;
            return (c4659ooOoOoOO == null || c4659ooOoOoOO.equals(C4659ooOoOoOO.OooO0o0) || (i2 = this.OooO0oO.OooO0Oo) <= c4659ooOoOoOOOooOo2.OooO0Oo) ? C4659ooOoOoOO.OooO0o0 : C4659ooOoOoOO.OooO0Oo(0, 0, 0, i2);
        }

        public boolean OooOoO(int i) {
            if (i != 1 && i != 2) {
                if (i == 4) {
                    return false;
                }
                if (i != 8 && i != 128) {
                    return true;
                }
            }
            return !OooOo0o(i, false).equals(C4659ooOoOoOO.OooO0o0);
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.OooO0oO, ((C2112OooO0oO) obj).OooO0oO);
            }
            return false;
        }

        public C2112OooO0oO(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da C2112OooO0oO c2112OooO0oO) {
            this(c2109mJ, new WindowInsets(c2112OooO0oO.OooO0OO));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1300am(21)
    public static class C2113OooO0oo extends C2112OooO0oO {
        public C4659ooOoOoOO OooOOO0;

        public C2113OooO0oo(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da WindowInsets windowInsets) {
            super(c2109mJ, windowInsets);
            this.OooOOO0 = null;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C2109mJ OooO0O0() {
            return C2109mJ.Oooo0OO(this.OooO0OO.consumeStableInsets());
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C2109mJ OooO0OO() {
            return C2109mJ.Oooo0OO(this.OooO0OO.consumeSystemWindowInsets());
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public final C4659ooOoOoOO OooOO0() {
            if (this.OooOOO0 == null) {
                this.OooOOO0 = C4659ooOoOoOO.OooO0Oo(this.OooO0OO.getStableInsetLeft(), this.OooO0OO.getStableInsetTop(), this.OooO0OO.getStableInsetRight(), this.OooO0OO.getStableInsetBottom());
            }
            return this.OooOOO0;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public boolean OooOOOO() {
            return this.OooO0OO.isConsumed();
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        public void OooOo0(@InterfaceC0711Ka C4659ooOoOoOO c4659ooOoOoOO) {
            this.OooOOO0 = c4659ooOoOoOO;
        }

        public C2113OooO0oo(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da C2113OooO0oo c2113OooO0oo) {
            super(c2109mJ, c2113OooO0oo);
            this.OooOOO0 = null;
            this.OooOOO0 = c2113OooO0oo.OooOOO0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooOO0 */
    @InterfaceC1300am(29)
    public static class OooOO0 extends OooO {
        public C4659ooOoOoOO OooOOO;
        public C4659ooOoOoOO OooOOOO;
        public C4659ooOoOoOO OooOOOo;

        public OooOO0(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da WindowInsets windowInsets) {
            super(c2109mJ, windowInsets);
            this.OooOOO = null;
            this.OooOOOO = null;
            this.OooOOOo = null;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C4659ooOoOoOO OooO() {
            if (this.OooOOOO == null) {
                this.OooOOOO = C4659ooOoOoOO.OooO0oO(this.OooO0OO.getMandatorySystemGestureInsets());
            }
            return this.OooOOOO;
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C4659ooOoOoOO OooOO0O() {
            if (this.OooOOO == null) {
                this.OooOOO = C4659ooOoOoOO.OooO0oO(this.OooO0OO.getSystemGestureInsets());
            }
            return this.OooOOO;
        }

        @Override // com.ninja.engine.C2109mJ.C2112OooO0oO, com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C2109mJ OooOOO(int i, int i2, int i3, int i4) {
            return C2109mJ.Oooo0OO(this.OooO0OO.inset(i, i2, i3, i4));
        }

        @Override // com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C4659ooOoOoOO OooOOO0() {
            if (this.OooOOOo == null) {
                this.OooOOOo = C4659ooOoOoOO.OooO0oO(this.OooO0OO.getTappableElementInsets());
            }
            return this.OooOOOo;
        }

        public OooOO0(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da OooOO0 oooOO0) {
            super(c2109mJ, oooOO0);
            this.OooOOO = null;
            this.OooOOOO = null;
            this.OooOOOo = null;
        }

        @Override // com.ninja.engine.C2109mJ.C2113OooO0oo, com.ninja.engine.C2109mJ.C2114OooOO0o
        public void OooOo0(@InterfaceC0711Ka C4659ooOoOoOO c4659ooOoOoOO) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooOO0O */
    @InterfaceC1300am(30)
    public static class OooOO0O extends OooOO0 {

        @InterfaceC1485da
        public static final C2109mJ OooOOo0 = C2109mJ.Oooo0OO(WindowInsets.CONSUMED);

        public OooOO0O(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da WindowInsets windowInsets) {
            super(c2109mJ, windowInsets);
        }

        @Override // com.ninja.engine.C2109mJ.C2112OooO0oO, com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C4659ooOoOoOO OooO0oO(int i) {
            return C4659ooOoOoOO.OooO0oO(this.OooO0OO.getInsets(OooOOO.OooO00o(i)));
        }

        @Override // com.ninja.engine.C2109mJ.C2112OooO0oO, com.ninja.engine.C2109mJ.C2114OooOO0o
        @InterfaceC1485da
        public C4659ooOoOoOO OooO0oo(int i) {
            return C4659ooOoOoOO.OooO0oO(this.OooO0OO.getInsetsIgnoringVisibility(OooOOO.OooO00o(i)));
        }

        @Override // com.ninja.engine.C2109mJ.C2112OooO0oO, com.ninja.engine.C2109mJ.C2114OooOO0o
        public boolean OooOOo0(int i) {
            return this.OooO0OO.isVisible(OooOOO.OooO00o(i));
        }

        public OooOO0O(@InterfaceC1485da C2109mJ c2109mJ, @InterfaceC1485da OooOO0O oooOO0O) {
            super(c2109mJ, oooOO0O);
        }

        @Override // com.ninja.engine.C2109mJ.C2112OooO0oO, com.ninja.engine.C2109mJ.C2114OooOO0o
        public final void OooO0Oo(@InterfaceC1485da View view) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooOOO */
    @InterfaceC1300am(30)
    public static final class OooOOO {
        private OooOOO() {
        }

        public static int OooO00o(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooOOO0 */
    public static final class OooOOO0 {
        public static final int OooO = 128;
        public static final int OooO00o = 1;
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = 2;
        public static final int OooO0Oo = 4;
        public static final int OooO0o = 16;
        public static final int OooO0o0 = 8;
        public static final int OooO0oO = 32;
        public static final int OooO0oo = 64;
        public static final int OooOO0 = 256;
        public static final int OooOO0O = 9;
        public static final int OooOO0o = 256;

        /* JADX INFO: renamed from: com.ninja.engine.mJ$OooOOO0$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }

        public static int OooO() {
            return 7;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @SuppressLint({"WrongConstant"})
        public static int OooO00o() {
            return -1;
        }

        public static int OooO0O0() {
            return 4;
        }

        public static int OooO0OO() {
            return 128;
        }

        public static int OooO0Oo() {
            return 8;
        }

        public static int OooO0o() {
            return 32;
        }

        public static int OooO0o0(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }

        public static int OooO0oO() {
            return 2;
        }

        public static int OooO0oo() {
            return 1;
        }

        public static int OooOO0() {
            return 16;
        }

        public static int OooOO0O() {
            return 64;
        }
    }

    static {
        OooO0OO = Build.VERSION.SDK_INT >= 30 ? OooOO0O.OooOOo0 : C2114OooOO0o.OooO0O0;
    }

    @InterfaceC1300am(20)
    public C2109mJ(@InterfaceC1485da WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        this.OooO00o = i >= 30 ? new OooOO0O(this, windowInsets) : i >= 29 ? new OooOO0(this, windowInsets) : i >= 28 ? new OooO(this, windowInsets) : new C2113OooO0oo(this, windowInsets);
    }

    public static C4659ooOoOoOO OooOoO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, c4659ooOoOoOO.OooO00o - i);
        int iMax2 = Math.max(0, c4659ooOoOoOO.OooO0O0 - i2);
        int iMax3 = Math.max(0, c4659ooOoOoOO.OooO0OO - i3);
        int iMax4 = Math.max(0, c4659ooOoOoOO.OooO0Oo - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? c4659ooOoOoOO : C4659ooOoOoOO.OooO0Oo(iMax, iMax2, iMax3, iMax4);
    }

    @InterfaceC1300am(20)
    @InterfaceC1485da
    public static C2109mJ Oooo0OO(@InterfaceC1485da WindowInsets windowInsets) {
        return Oooo0o0(windowInsets, null);
    }

    @InterfaceC1300am(20)
    @InterfaceC1485da
    public static C2109mJ Oooo0o0(@InterfaceC1485da WindowInsets windowInsets, @InterfaceC0711Ka View view) {
        C2109mJ c2109mJ = new C2109mJ((WindowInsets) C1827ih.OooOO0o(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            c2109mJ.Oooo00o(C1864jG.oo000o(view));
            c2109mJ.OooO0Oo(view.getRootView());
        }
        return c2109mJ;
    }

    @Deprecated
    public int OooO() {
        return this.OooO00o.OooOO0().OooO0Oo;
    }

    @InterfaceC1485da
    @Deprecated
    public C2109mJ OooO00o() {
        return this.OooO00o.OooO00o();
    }

    @InterfaceC1485da
    @Deprecated
    public C2109mJ OooO0O0() {
        return this.OooO00o.OooO0O0();
    }

    @InterfaceC1485da
    @Deprecated
    public C2109mJ OooO0OO() {
        return this.OooO00o.OooO0OO();
    }

    public void OooO0Oo(@InterfaceC1485da View view) {
        this.OooO00o.OooO0Oo(view);
    }

    @InterfaceC1485da
    public C4659ooOoOoOO OooO0o(int i) {
        return this.OooO00o.OooO0oO(i);
    }

    @InterfaceC0711Ka
    public C3554oOOO0 OooO0o0() {
        return this.OooO00o.OooO0o();
    }

    @InterfaceC1485da
    public C4659ooOoOoOO OooO0oO(int i) {
        return this.OooO00o.OooO0oo(i);
    }

    @InterfaceC1485da
    @Deprecated
    public C4659ooOoOoOO OooO0oo() {
        return this.OooO00o.OooO();
    }

    @Deprecated
    public int OooOO0() {
        return this.OooO00o.OooOO0().OooO00o;
    }

    @Deprecated
    public int OooOO0O() {
        return this.OooO00o.OooOO0().OooO0OO;
    }

    @Deprecated
    public int OooOO0o() {
        return this.OooO00o.OooOO0().OooO0O0;
    }

    @InterfaceC1485da
    @Deprecated
    public C4659ooOoOoOO OooOOO() {
        return this.OooO00o.OooOO0O();
    }

    @InterfaceC1485da
    @Deprecated
    public C4659ooOoOoOO OooOOO0() {
        return this.OooO00o.OooOO0();
    }

    @Deprecated
    public int OooOOOO() {
        return this.OooO00o.OooOO0o().OooO0Oo;
    }

    @Deprecated
    public int OooOOOo() {
        return this.OooO00o.OooOO0o().OooO00o;
    }

    @Deprecated
    public int OooOOo() {
        return this.OooO00o.OooOO0o().OooO0O0;
    }

    @Deprecated
    public int OooOOo0() {
        return this.OooO00o.OooOO0o().OooO0OO;
    }

    @InterfaceC1485da
    @Deprecated
    public C4659ooOoOoOO OooOOoo() {
        return this.OooO00o.OooOO0o();
    }

    @InterfaceC1485da
    public C2109mJ OooOo(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC4663ooOoOooO(from = 0) int i3, @InterfaceC4663ooOoOooO(from = 0) int i4) {
        return this.OooO00o.OooOOO(i, i2, i3, i4);
    }

    public boolean OooOo0() {
        C4659ooOoOoOO c4659ooOoOoOOOooO0o = OooO0o(OooOOO0.OooO00o());
        C4659ooOoOoOO c4659ooOoOoOO = C4659ooOoOoOO.OooO0o0;
        return (c4659ooOoOoOOOooO0o.equals(c4659ooOoOoOO) && OooO0oO(OooOOO0.OooO00o() ^ OooOOO0.OooO0Oo()).equals(c4659ooOoOoOO) && OooO0o0() == null) ? false : true;
    }

    @InterfaceC1485da
    @Deprecated
    public C4659ooOoOoOO OooOo00() {
        return this.OooO00o.OooOOO0();
    }

    @Deprecated
    public boolean OooOo0O() {
        return !this.OooO00o.OooOO0().equals(C4659ooOoOoOO.OooO0o0);
    }

    @Deprecated
    public boolean OooOo0o() {
        return !this.OooO00o.OooOO0o().equals(C4659ooOoOoOO.OooO0o0);
    }

    @InterfaceC1485da
    public C2109mJ OooOoO0(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
        return OooOo(c4659ooOoOoOO.OooO00o, c4659ooOoOoOO.OooO0O0, c4659ooOoOoOO.OooO0OO, c4659ooOoOoOO.OooO0Oo);
    }

    public boolean OooOoOO() {
        return this.OooO00o.OooOOOO();
    }

    public boolean OooOoo(int i) {
        return this.OooO00o.OooOOo0(i);
    }

    public boolean OooOoo0() {
        return this.OooO00o.OooOOOo();
    }

    @InterfaceC1485da
    @Deprecated
    public C2109mJ OooOooO(int i, int i2, int i3, int i4) {
        return new OooO0O0(this).OooO0oo(C4659ooOoOoOO.OooO0Oo(i, i2, i3, i4)).OooO00o();
    }

    @InterfaceC1485da
    @Deprecated
    public C2109mJ OooOooo(@InterfaceC1485da Rect rect) {
        return new OooO0O0(this).OooO0oo(C4659ooOoOoOO.OooO0o0(rect)).OooO00o();
    }

    public void Oooo0(@InterfaceC0711Ka C4659ooOoOoOO c4659ooOoOoOO) {
        this.OooO00o.OooOo0(c4659ooOoOoOO);
    }

    public void Oooo000(C4659ooOoOoOO[] c4659ooOoOoOOArr) {
        this.OooO00o.OooOOo(c4659ooOoOoOOArr);
    }

    public void Oooo00O(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
        this.OooO00o.OooOOoo(c4659ooOoOoOO);
    }

    public void Oooo00o(@InterfaceC0711Ka C2109mJ c2109mJ) {
        this.OooO00o.OooOo00(c2109mJ);
    }

    @InterfaceC1300am(20)
    @InterfaceC0711Ka
    public WindowInsets Oooo0O0() {
        C2114OooOO0o c2114OooOO0o = this.OooO00o;
        if (c2114OooOO0o instanceof C2112OooO0oO) {
            return ((C2112OooO0oO) c2114OooOO0o).OooO0OO;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2109mJ) {
            return C5360vb.OooO00o(this.OooO00o, ((C2109mJ) obj).OooO00o);
        }
        return false;
    }

    public int hashCode() {
        C2114OooOO0o c2114OooOO0o = this.OooO00o;
        if (c2114OooOO0o == null) {
            return 0;
        }
        return c2114OooOO0o.hashCode();
    }

    public C2109mJ(@InterfaceC0711Ka C2109mJ c2109mJ) {
        if (c2109mJ == null) {
            this.OooO00o = new C2114OooOO0o(this);
            return;
        }
        C2114OooOO0o c2114OooOO0o = c2109mJ.OooO00o;
        int i = Build.VERSION.SDK_INT;
        this.OooO00o = (i < 30 || !(c2114OooOO0o instanceof OooOO0O)) ? (i < 29 || !(c2114OooOO0o instanceof OooOO0)) ? (i < 28 || !(c2114OooOO0o instanceof OooO)) ? c2114OooOO0o instanceof C2113OooO0oo ? new C2113OooO0oo(this, (C2113OooO0oo) c2114OooOO0o) : c2114OooOO0o instanceof C2112OooO0oO ? new C2112OooO0oO(this, (C2112OooO0oO) c2114OooOO0o) : new C2114OooOO0o(this) : new OooO(this, (OooO) c2114OooOO0o) : new OooOO0(this, (OooOO0) c2114OooOO0o) : new OooOO0O(this, (OooOO0O) c2114OooOO0o);
        c2114OooOO0o.OooO0o0(this);
    }

    /* JADX INFO: renamed from: com.ninja.engine.mJ$OooOO0o, reason: case insensitive filesystem */
    public static class C2114OooOO0o {

        @InterfaceC1485da
        public static final C2109mJ OooO0O0 = new OooO0O0().OooO00o().OooO00o().OooO0O0().OooO0OO();
        public final C2109mJ OooO00o;

        public C2114OooOO0o(@InterfaceC1485da C2109mJ c2109mJ) {
            this.OooO00o = c2109mJ;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooO() {
            return OooOO0o();
        }

        @InterfaceC1485da
        public C2109mJ OooO00o() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public C2109mJ OooO0O0() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public C2109mJ OooO0OO() {
            return this.OooO00o;
        }

        @InterfaceC0711Ka
        public C3554oOOO0 OooO0o() {
            return null;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooO0oO(int i) {
            return C4659ooOoOoOO.OooO0o0;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooO0oo(int i) {
            if ((i & 8) == 0) {
                return C4659ooOoOoOO.OooO0o0;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooOO0() {
            return C4659ooOoOoOO.OooO0o0;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooOO0O() {
            return OooOO0o();
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooOO0o() {
            return C4659ooOoOoOO.OooO0o0;
        }

        @InterfaceC1485da
        public C2109mJ OooOOO(int i, int i2, int i3, int i4) {
            return OooO0O0;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooOOO0() {
            return OooOO0o();
        }

        public boolean OooOOOO() {
            return false;
        }

        public boolean OooOOOo() {
            return false;
        }

        public boolean OooOOo0(int i) {
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2114OooOO0o)) {
                return false;
            }
            C2114OooOO0o c2114OooOO0o = (C2114OooOO0o) obj;
            return OooOOOo() == c2114OooOO0o.OooOOOo() && OooOOOO() == c2114OooOO0o.OooOOOO() && C5360vb.OooO00o(OooOO0o(), c2114OooOO0o.OooOO0o()) && C5360vb.OooO00o(OooOO0(), c2114OooOO0o.OooOO0()) && C5360vb.OooO00o(OooO0o(), c2114OooOO0o.OooO0o());
        }

        public int hashCode() {
            return C5360vb.OooO0O0(Boolean.valueOf(OooOOOo()), Boolean.valueOf(OooOOOO()), OooOO0o(), OooOO0(), OooO0o());
        }

        public void OooO0Oo(@InterfaceC1485da View view) {
        }

        public void OooO0o0(@InterfaceC1485da C2109mJ c2109mJ) {
        }

        public void OooOOo(C4659ooOoOoOO[] c4659ooOoOoOOArr) {
        }

        public void OooOOoo(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO) {
        }

        public void OooOo0(C4659ooOoOoOO c4659ooOoOoOO) {
        }

        public void OooOo00(@InterfaceC0711Ka C2109mJ c2109mJ) {
        }
    }
}
