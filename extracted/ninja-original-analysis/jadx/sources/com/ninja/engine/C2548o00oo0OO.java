package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.ninja.engine.o00oo0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2548o00oo0OO extends AbstractC0743Ld {
    public static final float OooO = (float) Math.tan(Math.toRadians(35.0d));
    public static final float OooO0oO = 0.0f;
    public static final float OooO0oo = 70.0f;
    public float OooO00o;
    public float OooO0O0;
    public float OooO0OO;
    public float OooO0Oo;
    public float OooO0o;
    public float OooO0o0;

    public C2548o00oo0OO() {
        this.OooO00o = 0.0f;
        this.OooO0O0 = 0.0f;
        this.OooO0OO = 70.0f;
        this.OooO0Oo = 0.0f;
        this.OooO0o0 = 0.0f;
        this.OooO0o = OooO;
    }

    public static float OooO0oo(float f) {
        if (f < 0.0f || f > 90.0f) {
            throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
        }
        return (float) Math.tan(Math.toRadians(f / 2.0f));
    }

    @Override // com.ninja.engine.AbstractC0743Ld
    @InterfaceC1485da
    public Path OooO00o(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        Path path = new Path();
        path.moveTo(f, f2);
        float f8 = f3 - f;
        float f9 = f4 - f2;
        float f10 = (f8 * f8) + (f9 * f9);
        float f11 = (f + f3) / 2.0f;
        float f12 = (f2 + f4) / 2.0f;
        float f13 = 0.25f * f10;
        boolean z = f2 > f4;
        if (Math.abs(f8) < Math.abs(f9)) {
            float fAbs = Math.abs(f10 / (f9 * 2.0f));
            if (z) {
                f6 = fAbs + f4;
                f5 = f3;
            } else {
                f6 = fAbs + f2;
                f5 = f;
            }
            f7 = this.OooO0o0;
        } else {
            float f14 = f10 / (f8 * 2.0f);
            if (z) {
                f6 = f2;
                f5 = f14 + f;
            } else {
                f5 = f3 - f14;
                f6 = f4;
            }
            f7 = this.OooO0Oo;
        }
        float f15 = f13 * f7 * f7;
        float f16 = f11 - f5;
        float f17 = f12 - f6;
        float f18 = (f16 * f16) + (f17 * f17);
        float f19 = this.OooO0o;
        float f20 = f13 * f19 * f19;
        if (f18 >= f15) {
            f15 = f18 > f20 ? f20 : 0.0f;
        }
        if (f15 != 0.0f) {
            float fSqrt = (float) Math.sqrt(f15 / f18);
            f5 = ((f5 - f11) * fSqrt) + f11;
            f6 = f12 + (fSqrt * (f6 - f12));
        }
        path.cubicTo((f + f5) / 2.0f, (f2 + f6) / 2.0f, (f5 + f3) / 2.0f, (f6 + f4) / 2.0f, f3, f4);
        return path;
    }

    public float OooO0O0() {
        return this.OooO0OO;
    }

    public float OooO0OO() {
        return this.OooO00o;
    }

    public float OooO0Oo() {
        return this.OooO0O0;
    }

    public void OooO0o(float f) {
        this.OooO00o = f;
        this.OooO0Oo = OooO0oo(f);
    }

    public void OooO0o0(float f) {
        this.OooO0OO = f;
        this.OooO0o = OooO0oo(f);
    }

    public void OooO0oO(float f) {
        this.OooO0O0 = f;
        this.OooO0o0 = OooO0oo(f);
    }

    public C2548o00oo0OO(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooO00o = 0.0f;
        this.OooO0O0 = 0.0f;
        this.OooO0OO = 70.0f;
        this.OooO0Oo = 0.0f;
        this.OooO0o0 = 0.0f;
        this.OooO0o = OooO;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooOO0);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        OooO0oO(C1666gC.OooOO0(typedArrayObtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        OooO0o(C1666gC.OooOO0(typedArrayObtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        OooO0o0(C1666gC.OooOO0(typedArrayObtainStyledAttributes, xmlPullParser, "maximumAngle", 2, 70.0f));
        typedArrayObtainStyledAttributes.recycle();
    }
}
