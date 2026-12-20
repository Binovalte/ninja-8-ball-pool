package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.ninja.engine.Gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0592Gf extends AbstractC0743Ld {
    public Path OooO00o;

    @InterfaceC1485da
    public final Path OooO0O0;
    public final Matrix OooO0OO;

    public C0592Gf() {
        Path path = new Path();
        this.OooO0O0 = path;
        this.OooO0OO = new Matrix();
        path.lineTo(1.0f, 0.0f);
        this.OooO00o = path;
    }

    public static float OooO0O0(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    @Override // com.ninja.engine.AbstractC0743Ld
    @InterfaceC1485da
    public Path OooO00o(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float fOooO0O0 = OooO0O0(f5, f6);
        double dAtan2 = Math.atan2(f6, f5);
        this.OooO0OO.setScale(fOooO0O0, fOooO0O0);
        this.OooO0OO.postRotate((float) Math.toDegrees(dAtan2));
        this.OooO0OO.postTranslate(f, f2);
        Path path = new Path();
        this.OooO0O0.transform(this.OooO0OO, path);
        return path;
    }

    @InterfaceC1485da
    public Path OooO0OO() {
        return this.OooO00o;
    }

    public void OooO0Oo(@InterfaceC1485da Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f = fArr[0];
        float f2 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f3 = fArr[0];
        float f4 = fArr[1];
        if (f3 == f && f4 == f2) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.OooO0OO.setTranslate(-f3, -f4);
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fOooO0O0 = 1.0f / OooO0O0(f5, f6);
        this.OooO0OO.postScale(fOooO0O0, fOooO0O0);
        this.OooO0OO.postRotate((float) Math.toDegrees(-Math.atan2(f6, f5)));
        path.transform(this.OooO0OO, this.OooO0O0);
        this.OooO00o = path;
    }

    public C0592Gf(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        this.OooO0O0 = new Path();
        this.OooO0OO = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooOO0O);
        try {
            String strOooOOO0 = C1666gC.OooOOO0(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (strOooOOO0 == null) {
                throw new RuntimeException("pathData must be supplied for patternPathMotion");
            }
            OooO0Oo(C0801Nd.OooO0o0(strOooOOO0));
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public C0592Gf(@InterfaceC1485da Path path) {
        this.OooO0O0 = new Path();
        this.OooO0OO = new Matrix();
        OooO0Oo(path);
    }
}
