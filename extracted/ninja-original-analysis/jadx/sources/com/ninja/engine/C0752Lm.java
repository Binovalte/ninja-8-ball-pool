package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.Lm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0752Lm {
    public static final String OooO00o = "ResourcesCompat";
    public static final ThreadLocal<TypedValue> OooO0O0 = new ThreadLocal<>();

    @InterfaceC4385oo0ooo("sColorStateCacheLock")
    public static final WeakHashMap<C0754OooO0o0, SparseArray<C0753OooO0Oo>> OooO0OO = new WeakHashMap<>(0);
    public static final Object OooO0Oo = new Object();

    @InterfaceC2408o00OO0O
    public static final int OooO0o0 = 0;

    /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static Drawable OooO00o(Resources resources, int i, Resources.Theme theme) {
            return resources.getDrawable(i, theme);
        }

        public static Drawable OooO0O0(Resources resources, int i, int i2, Resources.Theme theme) {
            return resources.getDrawableForDensity(i, i2, theme);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO0O0 */
    @InterfaceC1300am(23)
    public static class OooO0O0 {
        public static int OooO00o(Resources resources, int i, Resources.Theme theme) {
            return resources.getColor(i, theme);
        }

        @InterfaceC1485da
        public static ColorStateList OooO0O0(@InterfaceC1485da Resources resources, @InterfaceC4555ooOOOOoo int i, @InterfaceC0711Ka Resources.Theme theme) {
            return resources.getColorStateList(i, theme);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO0OO */
    @InterfaceC1300am(29)
    public static class OooO0OO {
        public static float OooO00o(@InterfaceC1485da Resources resources, @InterfaceC3522oOO0o0oo int i) {
            return resources.getFloat(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO0Oo, reason: case insensitive filesystem */
    public static class C0753OooO0Oo {
        public final ColorStateList OooO00o;
        public final Configuration OooO0O0;
        public final int OooO0OO;

        public C0753OooO0Oo(@InterfaceC1485da ColorStateList colorStateList, @InterfaceC1485da Configuration configuration, @InterfaceC0711Ka Resources.Theme theme) {
            this.OooO00o = colorStateList;
            this.OooO0O0 = configuration;
            this.OooO0OO = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO0o */
    public static abstract class OooO0o {
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @InterfaceC1485da
        public static Handler OooO0o0(@InterfaceC0711Ka Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
        public abstract void OooO0oO(@InterfaceC1485da Typeface typeface);

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public final void OooO0OO(final int i, @InterfaceC0711Ka Handler handler) {
            OooO0o0(handler).post(new Runnable() { // from class: com.ninja.engine.Nm
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0o(i);
                }
            });
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public final void OooO0Oo(@InterfaceC1485da final Typeface typeface, @InterfaceC0711Ka Handler handler) {
            OooO0o0(handler).post(new Runnable() { // from class: com.ninja.engine.Mm
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0oO(typeface);
                }
            });
        }

        /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
        public abstract void OooO0o(int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO0o0, reason: case insensitive filesystem */
    public static final class C0754OooO0o0 {
        public final Resources OooO00o;
        public final Resources.Theme OooO0O0;

        public C0754OooO0o0(@InterfaceC1485da Resources resources, @InterfaceC0711Ka Resources.Theme theme) {
            this.OooO00o = resources;
            this.OooO0O0 = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0754OooO0o0.class != obj.getClass()) {
                return false;
            }
            C0754OooO0o0 c0754OooO0o0 = (C0754OooO0o0) obj;
            return this.OooO00o.equals(c0754OooO0o0.OooO00o) && C5360vb.OooO00o(this.OooO0O0, c0754OooO0o0.OooO0O0);
        }

        public int hashCode() {
            return C5360vb.OooO0O0(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO0oO, reason: case insensitive filesystem */
    public static final class C0755OooO0oO {

        /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO0oO$OooO00o */
        @InterfaceC1300am(23)
        public static class OooO00o {
            public static final Object OooO00o = new Object();
            public static Method OooO0O0;
            public static boolean OooO0OO;

            @SuppressLint({"BanUncheckedReflection"})
            public static void OooO00o(@InterfaceC1485da Resources.Theme theme) {
                synchronized (OooO00o) {
                    if (!OooO0OO) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            OooO0O0 = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException unused) {
                        }
                        OooO0OO = true;
                    }
                    Method method = OooO0O0;
                    if (method != null) {
                        try {
                            method.invoke(theme, null);
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                            OooO0O0 = null;
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.Lm$OooO0oO$OooO0O0 */
        @InterfaceC1300am(29)
        public static class OooO0O0 {
            public static void OooO00o(@InterfaceC1485da Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void OooO00o(@InterfaceC1485da Resources.Theme theme) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                OooO0O0.OooO00o(theme);
            } else if (i >= 23) {
                OooO00o.OooO00o(theme);
            }
        }
    }

    public static float OooO(@InterfaceC1485da Resources resources, @InterfaceC3522oOO0o0oo int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            return OooO0OO.OooO00o(resources, i);
        }
        TypedValue typedValueOooOOO0 = OooOOO0();
        resources.getValue(i, typedValueOooOOO0, true);
        if (typedValueOooOOO0.type == 4) {
            return typedValueOooOOO0.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i) + " type #0x" + Integer.toHexString(typedValueOooOOO0.type) + " is not valid");
    }

    public static void OooO00o(@InterfaceC1485da C0754OooO0o0 c0754OooO0o0, @InterfaceC4555ooOOOOoo int i, @InterfaceC1485da ColorStateList colorStateList, @InterfaceC0711Ka Resources.Theme theme) {
        synchronized (OooO0Oo) {
            try {
                WeakHashMap<C0754OooO0o0, SparseArray<C0753OooO0Oo>> weakHashMap = OooO0OO;
                SparseArray<C0753OooO0Oo> sparseArray = weakHashMap.get(c0754OooO0o0);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(c0754OooO0o0, sparseArray);
                }
                sparseArray.append(i, new C0753OooO0Oo(colorStateList, c0754OooO0o0.OooO00o.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void OooO0O0(@InterfaceC1485da Resources.Theme theme) {
        synchronized (OooO0Oo) {
            try {
                Iterator<C0754OooO0o0> it = OooO0OO.keySet().iterator();
                while (it.hasNext()) {
                    C0754OooO0o0 next = it.next();
                    if (next != null && theme.equals(next.OooO0O0)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.OooO0OO == r5.hashCode()) goto L22;
     */
    @InterfaceC0711Ka
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList OooO0OO(@InterfaceC1485da C0754OooO0o0 c0754OooO0o0, @InterfaceC4555ooOOOOoo int i) {
        C0753OooO0Oo c0753OooO0Oo;
        synchronized (OooO0Oo) {
            try {
                SparseArray<C0753OooO0Oo> sparseArray = OooO0OO.get(c0754OooO0o0);
                if (sparseArray != null && sparseArray.size() > 0 && (c0753OooO0Oo = sparseArray.get(i)) != null) {
                    if (c0753OooO0Oo.OooO0O0.equals(c0754OooO0o0.OooO00o.getConfiguration())) {
                        Resources.Theme theme = c0754OooO0o0.OooO0O0;
                        if (theme != null || c0753OooO0Oo.OooO0OO != 0) {
                            if (theme != null) {
                            }
                        }
                        return c0753OooO0Oo.OooO00o;
                    }
                    sparseArray.remove(i);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0711Ka
    public static Typeface OooO0Oo(@InterfaceC1485da Context context, @InterfaceC4166oo00oO0 int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return OooOOOo(context, i, new TypedValue(), 0, null, null, false, true);
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0o(@InterfaceC1485da Resources resources, @InterfaceC4555ooOOOOoo int i, @InterfaceC0711Ka Resources.Theme theme) throws Resources.NotFoundException {
        C0754OooO0o0 c0754OooO0o0 = new C0754OooO0o0(resources, theme);
        ColorStateList colorStateListOooO0OO = OooO0OO(c0754OooO0o0, i);
        if (colorStateListOooO0OO != null) {
            return colorStateListOooO0OO;
        }
        ColorStateList colorStateListOooOOO = OooOOO(resources, i, theme);
        if (colorStateListOooOOO == null) {
            return Build.VERSION.SDK_INT >= 23 ? OooO0O0.OooO0O0(resources, i, theme) : resources.getColorStateList(i);
        }
        OooO00o(c0754OooO0o0, i, colorStateListOooOOO, theme);
        return colorStateListOooOOO;
    }

    @InterfaceC3158oO0000O
    public static int OooO0o0(@InterfaceC1485da Resources resources, @InterfaceC4555ooOOOOoo int i, @InterfaceC0711Ka Resources.Theme theme) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 23 ? OooO0O0.OooO00o(resources, i, theme) : resources.getColor(i);
    }

    @InterfaceC0711Ka
    public static Drawable OooO0oO(@InterfaceC1485da Resources resources, @InterfaceC3612oOOOo00 int i, @InterfaceC0711Ka Resources.Theme theme) throws Resources.NotFoundException {
        return OooO00o.OooO00o(resources, i, theme);
    }

    @InterfaceC0711Ka
    public static Drawable OooO0oo(@InterfaceC1485da Resources resources, @InterfaceC3612oOOOo00 int i, int i2, @InterfaceC0711Ka Resources.Theme theme) throws Resources.NotFoundException {
        return OooO00o.OooO0O0(resources, i, i2, theme);
    }

    @InterfaceC0711Ka
    public static Typeface OooOO0(@InterfaceC1485da Context context, @InterfaceC4166oo00oO0 int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return OooOOOo(context, i, new TypedValue(), 0, null, null, false, false);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public static Typeface OooOO0O(@InterfaceC1485da Context context, @InterfaceC4166oo00oO0 int i, @InterfaceC1485da TypedValue typedValue, int i2, @InterfaceC0711Ka OooO0o oooO0o) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return OooOOOo(context, i, typedValue, i2, oooO0o, null, true, false);
    }

    public static void OooOO0o(@InterfaceC1485da Context context, @InterfaceC4166oo00oO0 int i, @InterfaceC1485da OooO0o oooO0o, @InterfaceC0711Ka Handler handler) throws Resources.NotFoundException {
        C1827ih.OooOO0o(oooO0o);
        if (context.isRestricted()) {
            oooO0o.OooO0OO(-4, handler);
        } else {
            OooOOOo(context, i, new TypedValue(), 0, oooO0o, handler, false, false);
        }
    }

    @InterfaceC0711Ka
    public static ColorStateList OooOOO(Resources resources, int i, @InterfaceC0711Ka Resources.Theme theme) {
        if (OooOOOO(resources, i)) {
            return null;
        }
        try {
            return C4551ooOOOOOo.OooO00o(resources, resources.getXml(i), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    @InterfaceC1485da
    public static TypedValue OooOOO0() {
        ThreadLocal<TypedValue> threadLocal = OooO0O0;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static boolean OooOOOO(@InterfaceC1485da Resources resources, @InterfaceC4555ooOOOOoo int i) {
        TypedValue typedValueOooOOO0 = OooOOO0();
        resources.getValue(i, typedValueOooOOO0, true);
        int i2 = typedValueOooOOO0.type;
        return i2 >= 28 && i2 <= 31;
    }

    public static Typeface OooOOOo(@InterfaceC1485da Context context, int i, @InterfaceC1485da TypedValue typedValue, int i2, @InterfaceC0711Ka OooO0o oooO0o, @InterfaceC0711Ka Handler handler, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceOooOOo0 = OooOOo0(context, resources, typedValue, i, i2, oooO0o, handler, z, z2);
        if (typefaceOooOOo0 != null || oooO0o != null || z2) {
            return typefaceOooOOo0;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    public static Typeface OooOOo0(@InterfaceC1485da Context context, Resources resources, @InterfaceC1485da TypedValue typedValue, int i, int i2, @InterfaceC0711Ka OooO0o oooO0o, @InterfaceC0711Ka Handler handler, boolean z, boolean z2) {
        StringBuilder sb;
        String str;
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (oooO0o != null) {
                oooO0o.OooO0OO(-3, handler);
            }
            return null;
        }
        Typeface typefaceOooOO0o = C5338vC.OooOO0o(resources, i, string, typedValue.assetCookie, i2);
        if (typefaceOooOO0o != null) {
            if (oooO0o != null) {
                oooO0o.OooO0Oo(typefaceOooOO0o, handler);
            }
            return typefaceOooOO0o;
        }
        if (z2) {
            return null;
        }
        try {
            if (string.toLowerCase().endsWith(androidx.appcompat.widget.OooO0O0.OooOoO0)) {
                C4167oo00oO0O.OooO0O0 OooO0O1 = C4167oo00oO0O.OooO0O0(resources.getXml(i), resources);
                if (OooO0O1 != null) {
                    return C5338vC.OooO0oO(context, OooO0O1, resources, i, string, typedValue.assetCookie, i2, oooO0o, handler, z);
                }
                if (oooO0o != null) {
                    oooO0o.OooO0OO(-3, handler);
                }
                return null;
            }
            Typeface typefaceOooO = C5338vC.OooO(context, resources, i, string, typedValue.assetCookie, i2);
            if (oooO0o != null) {
                if (typefaceOooO != null) {
                    oooO0o.OooO0Oo(typefaceOooO, handler);
                } else {
                    oooO0o.OooO0OO(-3, handler);
                }
            }
            return typefaceOooO;
        } catch (IOException unused) {
            sb = new StringBuilder();
            str = "Failed to read xml resource ";
            sb.append(str);
            sb.append(string);
            if (oooO0o != null) {
                oooO0o.OooO0OO(-3, handler);
            }
            return null;
        } catch (XmlPullParserException unused2) {
            sb = new StringBuilder();
            str = "Failed to parse xml resource ";
            sb.append(str);
            sb.append(string);
            if (oooO0o != null) {
                oooO0o.OooO0OO(-3, handler);
            }
            return null;
        }
    }
}
