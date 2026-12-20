package com.ninja.engine;

import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C3627oOOOoOO {
    public static final int[] OooO00o = {android.R.attr.state_checked};
    public static final int[] OooO0O0 = new int[0];
    public static final Rect OooO0OO = new Rect();

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoOO$OooO00o */
    public static class OooO00o {
        public static final boolean OooO00o;
        public static final Method OooO0O0;
        public static final Field OooO0OO;
        public static final Field OooO0Oo;
        public static final Field OooO0o;
        public static final Field OooO0o0;

        /* JADX WARN: Code duplicated, block: B:26:0x0056  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
                try {
                    field = cls.getField("left");
                    try {
                        field2 = cls.getField("top");
                        try {
                            field3 = cls.getField("right");
                            try {
                                field4 = cls.getField("bottom");
                                z = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z = false;
                        if (z) {
                            OooO0O0 = method;
                            OooO0OO = field;
                            OooO0Oo = field2;
                            OooO0o0 = field3;
                            OooO0o = field4;
                            OooO00o = true;
                            return;
                        }
                        OooO0O0 = null;
                        OooO0OO = null;
                        OooO0Oo = null;
                        OooO0o0 = null;
                        OooO0o = null;
                        OooO00o = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z = false;
                        if (z) {
                            OooO0O0 = method;
                            OooO0OO = field;
                            OooO0Oo = field2;
                            OooO0o0 = field3;
                            OooO0o = field4;
                            OooO00o = true;
                            return;
                        }
                        OooO0O0 = null;
                        OooO0OO = null;
                        OooO0Oo = null;
                        OooO0o0 = null;
                        OooO0o = null;
                        OooO00o = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z = false;
                        if (z) {
                            OooO0O0 = method;
                            OooO0OO = field;
                            OooO0Oo = field2;
                            OooO0o0 = field3;
                            OooO0o = field4;
                            OooO00o = true;
                            return;
                        }
                        OooO0O0 = null;
                        OooO0OO = null;
                        OooO0Oo = null;
                        OooO0o0 = null;
                        OooO0o = null;
                        OooO00o = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        OooO0O0 = method;
                        OooO0OO = field;
                        OooO0Oo = field2;
                        OooO0o0 = field3;
                        OooO0o = field4;
                        OooO00o = true;
                        return;
                    }
                    OooO0O0 = null;
                    OooO0OO = null;
                    OooO0Oo = null;
                    OooO0o0 = null;
                    OooO0o = null;
                    OooO00o = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        OooO0O0 = method;
                        OooO0OO = field;
                        OooO0Oo = field2;
                        OooO0o0 = field3;
                        OooO0o = field4;
                        OooO00o = true;
                        return;
                    }
                    OooO0O0 = null;
                    OooO0OO = null;
                    OooO0Oo = null;
                    OooO0o0 = null;
                    OooO0o = null;
                    OooO00o = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        OooO0O0 = method;
                        OooO0OO = field;
                        OooO0Oo = field2;
                        OooO0o0 = field3;
                        OooO0o = field4;
                        OooO00o = true;
                        return;
                    }
                    OooO0O0 = null;
                    OooO0OO = null;
                    OooO0Oo = null;
                    OooO0o0 = null;
                    OooO0o = null;
                    OooO00o = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z) {
                OooO0O0 = method;
                OooO0OO = field;
                OooO0Oo = field2;
                OooO0o0 = field3;
                OooO0o = field4;
                OooO00o = true;
                return;
            }
            OooO0O0 = null;
            OooO0OO = null;
            OooO0Oo = null;
            OooO0o0 = null;
            OooO0o = null;
            OooO00o = false;
        }

        @InterfaceC1485da
        public static Rect OooO00o(@InterfaceC1485da Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && OooO00o) {
                try {
                    Object objInvoke = OooO0O0.invoke(drawable, null);
                    if (objInvoke != null) {
                        return new Rect(OooO0OO.getInt(objInvoke), OooO0Oo.getInt(objInvoke), OooO0o0.getInt(objInvoke), OooO0o.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return C3627oOOOoOO.OooO0OO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoOO$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        @InterfaceC3578oOOO0o0
        public static Insets OooO00o(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    @Deprecated
    public static boolean OooO00o(@InterfaceC1485da Drawable drawable) {
        return true;
    }

    public static void OooO0O0(@InterfaceC1485da Drawable drawable) {
        String name = drawable.getClass().getName();
        int i = Build.VERSION.SDK_INT;
        if (!(i == 21 && C0628Hm.OooOO0o.equals(name)) && (i < 29 || i >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name))) {
            return;
        }
        OooO0OO(drawable);
    }

    public static void OooO0OO(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(OooO00o);
        } else {
            drawable.setState(OooO0O0);
        }
        drawable.setState(state);
    }

    @InterfaceC1485da
    public static Rect OooO0Oo(@InterfaceC1485da Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return OooO00o.OooO00o(C3603oOOOOoO.OooOOo0(drawable));
        }
        Insets insetsOooO00o = OooO0O0.OooO00o(drawable);
        return new Rect(insetsOooO00o.left, insetsOooO00o.top, insetsOooO00o.right, insetsOooO00o.bottom);
    }

    public static PorterDuff.Mode OooO0o0(int i, PorterDuff.Mode mode) {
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
}
