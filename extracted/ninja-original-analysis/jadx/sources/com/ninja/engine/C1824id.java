package com.ninja.engine;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: renamed from: com.ninja.engine.id, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1824id {
    public static final String OooO00o = "\udfffd";
    public static final String OooO0O0 = "m";
    public static final ThreadLocal<C2060ld<Rect, Rect>> OooO0OO = new ThreadLocal<>();

    /* JADX INFO: renamed from: com.ninja.engine.id$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        public static boolean OooO00o(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.id$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static void OooO00o(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    public static boolean OooO00o(@InterfaceC1485da Paint paint, @InterfaceC1485da String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO00o(paint, str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float fMeasureText = paint.measureText(OooO00o);
        float fMeasureText2 = paint.measureText(OooO0O0);
        float fMeasureText3 = paint.measureText(str);
        float fMeasureText4 = 0.0f;
        if (fMeasureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (fMeasureText3 > fMeasureText2 * 2.0f) {
                return false;
            }
            int i = 0;
            while (i < length) {
                int iCharCount = Character.charCount(str.codePointAt(i)) + i;
                fMeasureText4 += paint.measureText(str, i, iCharCount);
                i = iCharCount;
            }
            if (fMeasureText3 >= fMeasureText4) {
                return false;
            }
        }
        if (fMeasureText3 != fMeasureText) {
            return true;
        }
        C2060ld<Rect, Rect> c2060ldOooO0O0 = OooO0O0();
        paint.getTextBounds(OooO00o, 0, 2, c2060ldOooO0O0.OooO00o);
        paint.getTextBounds(str, 0, length, c2060ldOooO0O0.OooO0O0);
        return !c2060ldOooO0O0.OooO00o.equals(c2060ldOooO0O0.OooO0O0);
    }

    public static C2060ld<Rect, Rect> OooO0O0() {
        ThreadLocal<C2060ld<Rect, Rect>> threadLocal = OooO0OO;
        C2060ld<Rect, Rect> c2060ld = threadLocal.get();
        if (c2060ld == null) {
            C2060ld<Rect, Rect> c2060ld2 = new C2060ld<>(new Rect(), new Rect());
            threadLocal.set(c2060ld2);
            return c2060ld2;
        }
        c2060ld.OooO00o.setEmpty();
        c2060ld.OooO0O0.setEmpty();
        return c2060ld;
    }

    public static boolean OooO0OO(@InterfaceC1485da Paint paint, @InterfaceC0711Ka EnumC2764o0OOoOo enumC2764o0OOoOo) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO0O0.OooO00o(paint, enumC2764o0OOoOo != null ? C2767o0OOoo0.OooO0O0.OooO00o(enumC2764o0OOoOo) : null);
            return true;
        }
        if (enumC2764o0OOoOo == null) {
            paint.setXfermode(null);
            return true;
        }
        PorterDuff.Mode modeOooO00o = C2767o0OOoo0.OooO00o(enumC2764o0OOoOo);
        paint.setXfermode(modeOooO00o != null ? new PorterDuffXfermode(modeOooO00o) : null);
        return modeOooO00o != null;
    }
}
