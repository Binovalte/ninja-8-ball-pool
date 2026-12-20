package com.ninja.engine;

import android.content.res.Resources;
import android.os.Build;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.Om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0850Om {
    public static boolean OooO = false;
    public static final String OooO00o = "ResourcesFlusher";
    public static Field OooO0O0;
    public static boolean OooO0OO;
    public static Class<?> OooO0Oo;
    public static Field OooO0o;
    public static boolean OooO0o0;
    public static boolean OooO0oO;
    public static Field OooO0oo;

    public static void OooO00o(@InterfaceC1485da Resources resources) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        if (i >= 24) {
            OooO0Oo(resources);
        } else if (i >= 23) {
            OooO0OO(resources);
        } else {
            OooO0O0(resources);
        }
    }

    @InterfaceC1300am(21)
    public static void OooO0O0(@InterfaceC1485da Resources resources) {
        Map map;
        if (!OooO0OO) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                OooO0O0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            OooO0OO = true;
        }
        Field field = OooO0O0;
        if (field != null) {
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException unused2) {
                map = null;
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    @InterfaceC1300am(23)
    public static void OooO0OO(@InterfaceC1485da Resources resources) {
        Object obj;
        if (!OooO0OO) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                OooO0O0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            OooO0OO = true;
        }
        Field field = OooO0O0;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException unused2) {
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        OooO0o0(obj);
    }

    @InterfaceC1300am(24)
    public static void OooO0Oo(@InterfaceC1485da Resources resources) {
        Object obj;
        if (!OooO) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                OooO0oo = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            OooO = true;
        }
        Field field = OooO0oo;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException unused2) {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!OooO0OO) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                OooO0O0 = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            OooO0OO = true;
        }
        Field field2 = OooO0O0;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException unused4) {
            }
        }
        if (obj2 != null) {
            OooO0o0(obj2);
        }
    }

    public static void OooO0o0(@InterfaceC1485da Object obj) {
        LongSparseArray longSparseArray;
        if (!OooO0o0) {
            try {
                OooO0Oo = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException unused) {
            }
            OooO0o0 = true;
        }
        Class<?> cls = OooO0Oo;
        if (cls == null) {
            return;
        }
        if (!OooO0oO) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                OooO0o = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
            }
            OooO0oO = true;
        }
        Field field = OooO0o;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException unused3) {
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
