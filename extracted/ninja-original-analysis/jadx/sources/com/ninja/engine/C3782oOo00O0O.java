package com.ninja.engine;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.oOo00O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3782oOo00O0O {
    public static final String OooO00o = "CustomSupport";
    public static final boolean OooO0O0 = false;

    /* JADX INFO: renamed from: com.ninja.engine.oOo00O0O$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[androidx.constraintlayout.widget.OooO0O0.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[androidx.constraintlayout.widget.OooO0O0.OooO00o.INT_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[androidx.constraintlayout.widget.OooO0O0.OooO00o.FLOAT_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[androidx.constraintlayout.widget.OooO0O0.OooO00o.COLOR_DRAWABLE_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[androidx.constraintlayout.widget.OooO0O0.OooO00o.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[androidx.constraintlayout.widget.OooO0O0.OooO00o.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[androidx.constraintlayout.widget.OooO0O0.OooO00o.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[androidx.constraintlayout.widget.OooO0O0.OooO00o.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static int OooO00o(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + 255;
    }

    public static void OooO0O0(androidx.constraintlayout.widget.OooO0O0 oooO0O0, View view, float[] fArr) {
        StringBuilder sb;
        String str;
        Class<?> cls = view.getClass();
        String str2 = "set" + oooO0O0.OooO0oo();
        try {
            switch (OooO00o.OooO00o[oooO0O0.OooOO0().ordinal()]) {
                case 1:
                    cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 3:
                    Method method = cls.getMethod(str2, Drawable.class);
                    int iOooO00o = (OooO00o((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (OooO00o((int) (fArr[3] * 255.0f)) << 24) | (OooO00o((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | OooO00o((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iOooO00o);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf((OooO00o((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (OooO00o((int) (fArr[3] * 255.0f)) << 24) | (OooO00o((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | OooO00o((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + oooO0O0.OooO0oo());
                case 6:
                    cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(fArr[0] > 0.5f));
                    return;
                case 7:
                    cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException unused) {
            sb = new StringBuilder();
            str = "Cannot access method ";
            sb.append(str);
            sb.append(str2);
            sb.append(" on View \"");
            sb.append(C3441oO0ooO0o.OooOO0O(view));
            sb.append("\"");
        } catch (NoSuchMethodException unused2) {
            sb = new StringBuilder();
            str = "No method ";
            sb.append(str);
            sb.append(str2);
            sb.append(" on View \"");
            sb.append(C3441oO0ooO0o.OooOO0O(view));
            sb.append("\"");
        } catch (InvocationTargetException unused3) {
            sb = new StringBuilder();
            str = "Cannot invoke method ";
            sb.append(str);
            sb.append(str2);
            sb.append(" on View \"");
            sb.append(C3441oO0ooO0o.OooOO0O(view));
            sb.append("\"");
        }
    }
}
