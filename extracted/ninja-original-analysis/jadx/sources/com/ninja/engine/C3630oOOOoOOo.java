package com.ninja.engine;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C3630oOOOoOOo {
    public static final int OooO00o = -1;
    public static final int OooO0O0 = -1;
    public static final int OooO0OO = -1;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoOOo$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(@InterfaceC1485da Outline outline, @InterfaceC1485da Path path) {
            outline.setConvexPath(path);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoOOo$OooO0O0 */
    @InterfaceC1300am(30)
    public static class OooO0O0 {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(@InterfaceC1485da Outline outline, @InterfaceC1485da Path path) {
            outline.setPath(path);
        }
    }

    public static int OooO(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Drawable drawable2) {
        int intrinsicWidth = drawable2.getIntrinsicWidth();
        return intrinsicWidth != -1 ? intrinsicWidth : drawable.getIntrinsicWidth();
    }

    @InterfaceC0711Ka
    public static Drawable OooO00o(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2) {
        return OooO0O0(drawable, drawable2, -1, -1);
    }

    @InterfaceC0711Ka
    public static Drawable OooO0O0(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC5553yi int i, @InterfaceC5553yi int i2) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        boolean z = (i == -1 || i2 == -1) ? false : true;
        if (i == -1) {
            i = OooO(drawable, drawable2);
        }
        if (i2 == -1) {
            i2 = OooO0oo(drawable, drawable2);
        }
        if (i > drawable.getIntrinsicWidth() || i2 > drawable.getIntrinsicHeight()) {
            float f = i / i2;
            if (f >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i2 = (int) (intrinsicWidth / f);
                i = intrinsicWidth;
            } else {
                i2 = drawable.getIntrinsicHeight();
                i = (int) (f * i2);
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
            layerDrawable.setLayerSize(1, i, i2);
            layerDrawable.setLayerGravity(1, 17);
            return layerDrawable;
        }
        if (z) {
            drawable2 = new C5307uo(drawable2, i, i2);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{drawable, drawable2});
        int iMax = Math.max((drawable.getIntrinsicWidth() - i) / 2, 0);
        int iMax2 = Math.max((drawable.getIntrinsicHeight() - i2) / 2, 0);
        layerDrawable2.setLayerInset(1, iMax, iMax2, iMax, iMax2);
        return layerDrawable2;
    }

    @InterfaceC0711Ka
    public static Drawable OooO0OO(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka ColorStateList colorStateList, @InterfaceC0711Ka PorterDuff.Mode mode) {
        return OooO0o0(drawable, colorStateList, mode, false);
    }

    @InterfaceC0711Ka
    public static Drawable OooO0Oo(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka ColorStateList colorStateList, @InterfaceC0711Ka PorterDuff.Mode mode) {
        return OooO0o0(drawable, colorStateList, mode, Build.VERSION.SDK_INT < 23);
    }

    @InterfaceC1485da
    public static int[] OooO0o(@InterfaceC1485da int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            if (i2 == 16842912) {
                return iArr;
            }
            if (i2 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    @InterfaceC0711Ka
    public static Drawable OooO0o0(@InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka ColorStateList colorStateList, @InterfaceC0711Ka PorterDuff.Mode mode, boolean z) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList != null) {
            drawable = C3603oOOOOoO.OooOOo(drawable).mutate();
            if (mode != null) {
                C3603oOOOOoO.OooOOOo(drawable, mode);
            }
        } else if (z) {
            drawable.mutate();
        }
        return drawable;
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0oO(@InterfaceC0711Ka Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !C3622oOOOo0oo.OooO00o(drawable)) {
            return null;
        }
        return C3624oOOOoO00.OooO00o(drawable).getColorStateList();
    }

    public static int OooO0oo(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Drawable drawable2) {
        int intrinsicHeight = drawable2.getIntrinsicHeight();
        return intrinsicHeight != -1 ? intrinsicHeight : drawable.getIntrinsicHeight();
    }

    @InterfaceC1485da
    public static int[] OooOO0(@InterfaceC1485da int[] iArr) {
        int[] iArr2 = new int[iArr.length];
        int i = 0;
        for (int i2 : iArr) {
            if (i2 != 16842912) {
                iArr2[i] = i2;
                i++;
            }
        }
        return iArr2;
    }

    @InterfaceC1485da
    public static AttributeSet OooOO0O(@InterfaceC1485da Context context, @EK int i, @InterfaceC1485da CharSequence charSequence) {
        int next;
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (TextUtils.equals(xml.getName(), charSequence)) {
                return Xml.asAttributeSet(xml);
            }
            throw new XmlPullParserException("Must have a <" + ((Object) charSequence) + "> start tag");
        } catch (IOException e) {
            e = e;
            Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
            notFoundException.initCause(e);
            throw notFoundException;
        } catch (XmlPullParserException e2) {
            e = e2;
            Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
            notFoundException2.initCause(e);
            throw notFoundException2;
        }
    }

    public static void OooOO0o(@InterfaceC1485da Outline outline, @InterfaceC1485da Path path) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            OooO0O0.OooO00o(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                OooO00o.OooO00o(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            OooO00o.OooO00o(outline, path);
        }
    }

    public static void OooOOO(@InterfaceC1485da Drawable drawable, @InterfaceC3158oO0000O int i) {
        boolean z = i != 0;
        if (Build.VERSION.SDK_INT == 21) {
            if (z) {
                drawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                return;
            } else {
                drawable.setColorFilter(null);
                return;
            }
        }
        if (z) {
            C3603oOOOOoO.OooOOO(drawable, i);
        } else {
            C3603oOOOOoO.OooOOOO(drawable, null);
        }
    }

    @TargetApi(21)
    public static void OooOOO0(@InterfaceC0711Ka RippleDrawable rippleDrawable, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            rippleDrawable.setRadius(i);
            return;
        }
        try {
            RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE).invoke(rippleDrawable, Integer.valueOf(i));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw new IllegalStateException("Couldn't set RippleDrawable radius", e);
        }
    }

    @InterfaceC0711Ka
    public static PorterDuffColorFilter OooOOOO(@InterfaceC1485da Drawable drawable, @InterfaceC0711Ka ColorStateList colorStateList, @InterfaceC0711Ka PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }
}
