package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.ninja.engine.Gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class InterpolatorC0590Gd implements Interpolator {
    public static final float OooO0OO = 0.002f;
    public static final int OooO0Oo = 3000;
    public static final double OooO0o0 = 1.0E-5d;
    public float[] OooO00o;
    public float[] OooO0O0;

    public InterpolatorC0590Gd(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    public final void OooO00o(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        OooO0O0(path);
    }

    public final void OooO0O0(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int iMin = Math.min(OooO0Oo, ((int) (length / 0.002f)) + 1);
        if (iMin <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.OooO00o = new float[iMin];
        this.OooO0O0 = new float[iMin];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < iMin; i2++) {
            pathMeasure.getPosTan((i2 * length) / (iMin - 1), fArr, null);
            this.OooO00o[i2] = fArr[0];
            this.OooO0O0[i2] = fArr[1];
        }
        if (Math.abs(this.OooO00o[0]) <= 1.0E-5d && Math.abs(this.OooO0O0[0]) <= 1.0E-5d) {
            int i3 = iMin - 1;
            if (Math.abs(this.OooO00o[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.OooO0O0[i3] - 1.0f) <= 1.0E-5d) {
                float f = 0.0f;
                int i4 = 0;
                while (i < iMin) {
                    float[] fArr2 = this.OooO00o;
                    int i5 = i4 + 1;
                    float f2 = fArr2[i4];
                    if (f2 < f) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                    }
                    fArr2[i] = f2;
                    i++;
                    f = f2;
                    i4 = i5;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("The Path must start at (0,0) and end at (1,1) start: ");
        sb.append(this.OooO00o[0]);
        sb.append(",");
        sb.append(this.OooO0O0[0]);
        sb.append(" end:");
        int i6 = iMin - 1;
        sb.append(this.OooO00o[i6]);
        sb.append(",");
        sb.append(this.OooO0O0[i6]);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void OooO0OO(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        OooO0O0(path);
    }

    public final void OooO0Oo(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (C1666gC.OooOOo(xmlPullParser, "pathData")) {
            String strOooOOO0 = C1666gC.OooOOO0(typedArray, xmlPullParser, "pathData", 4);
            Path pathOooO0o0 = C0801Nd.OooO0o0(strOooOOO0);
            if (pathOooO0o0 != null) {
                OooO0O0(pathOooO0o0);
                return;
            }
            throw new InflateException("The path is null, which is created from " + strOooOOO0);
        }
        if (!C1666gC.OooOOo(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        }
        if (!C1666gC.OooOOo(xmlPullParser, "controlY1")) {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
        }
        float fOooOO0 = C1666gC.OooOO0(typedArray, xmlPullParser, "controlX1", 0, 0.0f);
        float fOooOO1 = C1666gC.OooOO0(typedArray, xmlPullParser, "controlY1", 1, 0.0f);
        boolean zOooOOo = C1666gC.OooOOo(xmlPullParser, "controlX2");
        if (zOooOOo != C1666gC.OooOOo(xmlPullParser, "controlY2")) {
            throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
        }
        if (zOooOOo) {
            OooO00o(fOooOO0, fOooOO1, C1666gC.OooOO0(typedArray, xmlPullParser, "controlX2", 2, 0.0f), C1666gC.OooOO0(typedArray, xmlPullParser, "controlY2", 3, 0.0f));
        } else {
            OooO0OO(fOooOO0, fOooOO1);
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.OooO00o.length - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.OooO00o[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.OooO00o;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.OooO0O0[i];
        }
        float f5 = (f - f3) / f4;
        float[] fArr2 = this.OooO0O0;
        float f6 = fArr2[i];
        return f6 + (f5 * (fArr2[length] - f6));
    }

    public InterpolatorC0590Gd(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.oo000o);
        OooO0Oo(typedArrayOooOOoo, xmlPullParser);
        typedArrayOooOOoo.recycle();
    }
}
