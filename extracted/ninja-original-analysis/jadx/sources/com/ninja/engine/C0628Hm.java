package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.Hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class C0628Hm {
    public static final boolean OooO = false;
    public static final String OooO0oo = "ResourceManagerInternal";
    public static final String OooOO0O = "appcompat_skip_skip";
    public static final String OooOO0o = "android.graphics.drawable.VectorDrawable";
    public static C0628Hm OooOOO0;
    public WeakHashMap<Context, C2015ku<ColorStateList>> OooO00o;
    public C1714gt<String, InterfaceC0630OooO0o0> OooO0O0;
    public C2015ku<String> OooO0OO;
    public final WeakHashMap<Context, C4579ooOOoO00<WeakReference<Drawable.ConstantState>>> OooO0Oo = new WeakHashMap<>(0);
    public boolean OooO0o;
    public TypedValue OooO0o0;
    public OooO0o OooO0oO;
    public static final PorterDuff.Mode OooOO0 = PorterDuff.Mode.SRC_IN;
    public static final OooO0OO OooOOO = new OooO0OO(6);

    /* JADX INFO: renamed from: com.ninja.engine.Hm$OooO00o */
    public static class OooO00o implements InterfaceC0630OooO0o0 {
        @Override // com.ninja.engine.C0628Hm.InterfaceC0630OooO0o0
        public Drawable OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) {
            try {
                return C2388o00O0o00.OooOoo(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Hm$OooO0O0 */
    public static class OooO0O0 implements InterfaceC0630OooO0o0 {
        @Override // com.ninja.engine.C0628Hm.InterfaceC0630OooO0o0
        public Drawable OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) {
            try {
                return C2393o00O0o0o.OooO0o(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Hm$OooO0OO */
    public static class OooO0OO extends K<Integer, PorterDuffColorFilter> {
        public OooO0OO(int i) {
            super(i);
        }

        public static int OooOOoo(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        public PorterDuffColorFilter OooOo0(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return OooOO0(Integer.valueOf(OooOOoo(i, mode)), porterDuffColorFilter);
        }

        public PorterDuffColorFilter OooOo00(int i, PorterDuff.Mode mode) {
            return OooO0o(Integer.valueOf(OooOOoo(i, mode)));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Hm$OooO0Oo, reason: case insensitive filesystem */
    public static class C0629OooO0Oo implements InterfaceC0630OooO0o0 {
        @Override // com.ninja.engine.C0628Hm.InterfaceC0630OooO0o0
        public Drawable OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) C0629OooO0Oo.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    C3276oO0O0OOo.OooO00o.OooO0OO(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Hm$OooO0o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public interface OooO0o {
        boolean OooO00o(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC1485da Drawable drawable);

        @InterfaceC0711Ka
        PorterDuff.Mode OooO0O0(int i);

        @InterfaceC0711Ka
        Drawable OooO0OO(@InterfaceC1485da C0628Hm c0628Hm, @InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i);

        @InterfaceC0711Ka
        ColorStateList OooO0Oo(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i);

        boolean OooO0o0(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC1485da Drawable drawable);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Hm$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC0630OooO0o0 {
        Drawable OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Hm$OooO0oO, reason: case insensitive filesystem */
    public static class C0631OooO0oO implements InterfaceC0630OooO0o0 {
        @Override // com.ninja.engine.C0628Hm.InterfaceC0630OooO0o0
        public Drawable OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) {
            try {
                return MF.OooO0o(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static long OooO0o0(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    public static PorterDuffColorFilter OooO0oO(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return OooOO0o(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized C0628Hm OooO0oo() {
        try {
            if (OooOOO0 == null) {
                C0628Hm c0628Hm = new C0628Hm();
                OooOOO0 = c0628Hm;
                OooOOOo(c0628Hm);
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooOOO0;
    }

    public static synchronized PorterDuffColorFilter OooOO0o(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterOooOo00;
        OooO0OO oooO0OO = OooOOO;
        porterDuffColorFilterOooOo00 = oooO0OO.OooOo00(i, mode);
        if (porterDuffColorFilterOooOo00 == null) {
            porterDuffColorFilterOooOo00 = new PorterDuffColorFilter(i, mode);
            oooO0OO.OooOo0(i, mode, porterDuffColorFilterOooOo00);
        }
        return porterDuffColorFilterOooOo00;
    }

    public static void OooOOOo(@InterfaceC1485da C0628Hm c0628Hm) {
        if (Build.VERSION.SDK_INT < 24) {
            c0628Hm.OooO00o(MF.Oooo00o, new C0631OooO0oO());
            c0628Hm.OooO00o(C2393o00O0o0o.OooOoo0, new OooO0O0());
            c0628Hm.OooO00o("animated-selector", new OooO00o());
            c0628Hm.OooO00o("drawable", new C0629OooO0Oo());
        }
    }

    public static boolean OooOOo0(@InterfaceC1485da Drawable drawable) {
        return (drawable instanceof MF) || OooOO0o.equals(drawable.getClass().getName());
    }

    public static void OooOo0o(Drawable drawable, Qz qz, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = qz.OooO0Oo;
            if (z || qz.OooO0OO) {
                drawable.setColorFilter(OooO0oO(z ? qz.OooO00o : null, qz.OooO0OO ? qz.OooO0O0 : OooOO0, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
            }
        }
    }

    public final synchronized Drawable OooO(@InterfaceC1485da Context context, long j) {
        C4579ooOOoO00<WeakReference<Drawable.ConstantState>> c4579ooOOoO00 = this.OooO0Oo.get(context);
        if (c4579ooOOoO00 == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceOooOO0 = c4579ooOOoO00.OooOO0(j);
        if (weakReferenceOooOO0 != null) {
            Drawable.ConstantState constantState = weakReferenceOooOO0.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c4579ooOOoO00.OooOo0o(j);
        }
        return null;
    }

    public final void OooO00o(@InterfaceC1485da String str, @InterfaceC1485da InterfaceC0630OooO0o0 interfaceC0630OooO0o0) {
        if (this.OooO0O0 == null) {
            this.OooO0O0 = new C1714gt<>();
        }
        this.OooO0O0.put(str, interfaceC0630OooO0o0);
    }

    public final synchronized boolean OooO0O0(@InterfaceC1485da Context context, long j, @InterfaceC1485da Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C4579ooOOoO00<WeakReference<Drawable.ConstantState>> c4579ooOOoO00 = this.OooO0Oo.get(context);
            if (c4579ooOOoO00 == null) {
                c4579ooOOoO00 = new C4579ooOOoO00<>();
                this.OooO0Oo.put(context, c4579ooOOoO00);
            }
            c4579ooOOoO00.OooOo00(j, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void OooO0OO(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC1485da ColorStateList colorStateList) {
        if (this.OooO00o == null) {
            this.OooO00o = new WeakHashMap<>();
        }
        C2015ku<ColorStateList> c2015ku = this.OooO00o.get(context);
        if (c2015ku == null) {
            c2015ku = new C2015ku<>();
            this.OooO00o.put(context, c2015ku);
        }
        c2015ku.OooO0OO(i, colorStateList);
    }

    public final void OooO0Oo(@InterfaceC1485da Context context) {
        if (this.OooO0o) {
            return;
        }
        this.OooO0o = true;
        Drawable drawableOooOO0 = OooOO0(context, C0721Kj.OooO00o.OooO00o);
        if (drawableOooOO0 == null || !OooOOo0(drawableOooOO0)) {
            this.OooO0o = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    public final Drawable OooO0o(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        if (this.OooO0o0 == null) {
            this.OooO0o0 = new TypedValue();
        }
        TypedValue typedValue = this.OooO0o0;
        context.getResources().getValue(i, typedValue, true);
        long jOooO0o0 = OooO0o0(typedValue);
        Drawable drawableOooO = OooO(context, jOooO0o0);
        if (drawableOooO != null) {
            return drawableOooO;
        }
        OooO0o oooO0o = this.OooO0oO;
        Drawable drawableOooO0OO = oooO0o == null ? null : oooO0o.OooO0OO(this, context, i);
        if (drawableOooO0OO != null) {
            drawableOooO0OO.setChangingConfigurations(typedValue.changingConfigurations);
            OooO0O0(context, jOooO0o0, drawableOooO0OO);
        }
        return drawableOooO0OO;
    }

    public synchronized Drawable OooOO0(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        return OooOO0O(context, i, false);
    }

    public synchronized Drawable OooOO0O(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, boolean z) {
        Drawable drawableOooOOo;
        try {
            OooO0Oo(context);
            drawableOooOOo = OooOOo(context, i);
            if (drawableOooOOo == null) {
                drawableOooOOo = OooO0o(context, i);
            }
            if (drawableOooOOo == null) {
                drawableOooOOo = C3284oO0O0oO.OooOO0o(context, i);
            }
            if (drawableOooOOo != null) {
                drawableOooOOo = OooOo0O(context, i, z, drawableOooOOo);
            }
            if (drawableOooOOo != null) {
                C3627oOOOoOO.OooO0O0(drawableOooOOo);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableOooOOo;
    }

    public final ColorStateList OooOOO(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        C2015ku<ColorStateList> c2015ku;
        WeakHashMap<Context, C2015ku<ColorStateList>> weakHashMap = this.OooO00o;
        if (weakHashMap == null || (c2015ku = weakHashMap.get(context)) == null) {
            return null;
        }
        return c2015ku.OooOO0(i);
    }

    public synchronized ColorStateList OooOOO0(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        ColorStateList colorStateListOooOOO;
        colorStateListOooOOO = OooOOO(context, i);
        if (colorStateListOooOOO == null) {
            OooO0o oooO0o = this.OooO0oO;
            colorStateListOooOOO = oooO0o == null ? null : oooO0o.OooO0Oo(context, i);
            if (colorStateListOooOOO != null) {
                OooO0OO(context, i, colorStateListOooOOO);
            }
        }
        return colorStateListOooOOO;
    }

    public PorterDuff.Mode OooOOOO(int i) {
        OooO0o oooO0o = this.OooO0oO;
        if (oooO0o == null) {
            return null;
        }
        return oooO0o.OooO0O0(i);
    }

    public final Drawable OooOOo(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        int next;
        C1714gt<String, InterfaceC0630OooO0o0> c1714gt = this.OooO0O0;
        if (c1714gt == null || c1714gt.isEmpty()) {
            return null;
        }
        C2015ku<String> c2015ku = this.OooO0OO;
        if (c2015ku != null) {
            String strOooOO0 = c2015ku.OooOO0(i);
            if (OooOO0O.equals(strOooOO0) || (strOooOO0 != null && this.OooO0O0.get(strOooOO0) == null)) {
                return null;
            }
        } else {
            this.OooO0OO = new C2015ku<>();
        }
        if (this.OooO0o0 == null) {
            this.OooO0o0 = new TypedValue();
        }
        TypedValue typedValue = this.OooO0o0;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long jOooO0o0 = OooO0o0(typedValue);
        Drawable drawableOooO = OooO(context, jOooO0o0);
        if (drawableOooO != null) {
            return drawableOooO;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(androidx.appcompat.widget.OooO0O0.OooOoO0)) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.OooO0OO.OooO0OO(i, name);
                InterfaceC0630OooO0o0 interfaceC0630OooO0o0 = this.OooO0O0.get(name);
                if (interfaceC0630OooO0o0 != null) {
                    drawableOooO = interfaceC0630OooO0o0.OooO00o(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableOooO != null) {
                    drawableOooO.setChangingConfigurations(typedValue.changingConfigurations);
                    OooO0O0(context, jOooO0o0, drawableOooO);
                }
            } catch (Exception unused) {
            }
        }
        if (drawableOooO == null) {
            this.OooO0OO.OooO0OO(i, OooOO0O);
        }
        return drawableOooO;
    }

    public synchronized void OooOOoo(@InterfaceC1485da Context context) {
        C4579ooOOoO00<WeakReference<Drawable.ConstantState>> c4579ooOOoO00 = this.OooO0Oo.get(context);
        if (c4579ooOOoO00 != null) {
            c4579ooOOoO00.OooO0Oo();
        }
    }

    public boolean OooOo(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC1485da Drawable drawable) {
        OooO0o oooO0o = this.OooO0oO;
        return oooO0o != null && oooO0o.OooO00o(context, i, drawable);
    }

    public synchronized void OooOo0(OooO0o oooO0o) {
        this.OooO0oO = oooO0o;
    }

    public synchronized Drawable OooOo00(@InterfaceC1485da Context context, @InterfaceC1485da NF nf, @InterfaceC3612oOOOo00 int i) {
        try {
            Drawable drawableOooOOo = OooOOo(context, i);
            if (drawableOooOOo == null) {
                drawableOooOOo = nf.OooO00o(i);
            }
            if (drawableOooOOo == null) {
                return null;
            }
            return OooOo0O(context, i, false, drawableOooOOo);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable OooOo0O(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, boolean z, @InterfaceC1485da Drawable drawable) {
        ColorStateList colorStateListOooOOO0 = OooOOO0(context, i);
        if (colorStateListOooOOO0 != null) {
            Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(drawable.mutate());
            C3603oOOOOoO.OooOOOO(drawableOooOOo, colorStateListOooOOO0);
            PorterDuff.Mode modeOooOOOO = OooOOOO(i);
            if (modeOooOOOO == null) {
                return drawableOooOOo;
            }
            C3603oOOOOoO.OooOOOo(drawableOooOOo, modeOooOOOO);
            return drawableOooOOo;
        }
        OooO0o oooO0o = this.OooO0oO;
        if ((oooO0o == null || !oooO0o.OooO0o0(context, i, drawable)) && !OooOo(context, i, drawable) && z) {
            return null;
        }
        return drawable;
    }
}
