package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class MF extends LF {
    public static final String OooOoo = "VectorDrawableCompat";
    public static final PorterDuff.Mode OooOooO = PorterDuff.Mode.SRC_IN;
    public static final String OooOooo = "clip-path";
    public static final boolean Oooo = false;
    public static final int Oooo0 = 0;
    public static final String Oooo000 = "group";
    public static final String Oooo00O = "path";
    public static final String Oooo00o = "vector";
    public static final int Oooo0O0 = 1;
    public static final int Oooo0OO = 2;
    public static final int Oooo0o = 1;
    public static final int Oooo0o0 = 0;
    public static final int Oooo0oO = 2;
    public static final int Oooo0oo = 2048;
    public boolean OooOo;
    public PorterDuffColorFilter OooOo0;
    public C0767OooO0oo OooOo00;
    public ColorFilter OooOo0O;
    public boolean OooOo0o;
    public final float[] OooOoO;
    public Drawable.ConstantState OooOoO0;
    public final Matrix OooOoOO;
    public final Rect OooOoo0;

    @InterfaceC1300am(24)
    public static class OooO extends Drawable.ConstantState {
        public final Drawable.ConstantState OooO00o;

        public OooO(Drawable.ConstantState constantState) {
            this.OooO00o = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.OooO00o.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.OooO00o.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            MF mf = new MF();
            mf.OooOOoo = (VectorDrawable) this.OooO00o.newDrawable();
            return mf;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            MF mf = new MF();
            mf.OooOOoo = (VectorDrawable) this.OooO00o.newDrawable(resources);
            return mf;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            MF mf = new MF();
            mf.OooOOoo = (VectorDrawable) this.OooO00o.newDrawable(resources, theme);
            return mf;
        }
    }

    public static class OooO0O0 extends OooO0o {
        public OooO0O0() {
        }

        private void OooOO0(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.OooO0O0 = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.OooO00o = C0801Nd.OooO0Oo(string2);
            }
            this.OooO0OO = C1666gC.OooOO0O(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        public void OooO(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (C1666gC.OooOOo(xmlPullParser, "pathData")) {
                TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.Oooo0);
                OooOO0(typedArrayOooOOoo, xmlPullParser);
                typedArrayOooOOoo.recycle();
            }
        }

        @Override // com.ninja.engine.MF.OooO0o
        public boolean OooO0o0() {
            return true;
        }

        public OooO0O0(OooO0O0 oooO0O0) {
            super(oooO0O0);
        }
    }

    public static class OooO0OO extends OooO0o {
        public C3207oO00Oo00 OooO;
        public int[] OooO0o;
        public C3207oO00Oo00 OooO0oO;
        public float OooO0oo;
        public float OooOO0;
        public float OooOO0O;
        public float OooOO0o;
        public float OooOOO;
        public float OooOOO0;
        public Paint.Cap OooOOOO;
        public Paint.Join OooOOOo;
        public float OooOOo0;

        public OooO0OO() {
            this.OooO0oo = 0.0f;
            this.OooOO0 = 1.0f;
            this.OooOO0O = 1.0f;
            this.OooOO0o = 0.0f;
            this.OooOOO0 = 1.0f;
            this.OooOOO = 0.0f;
            this.OooOOOO = Paint.Cap.BUTT;
            this.OooOOOo = Paint.Join.MITER;
            this.OooOOo0 = 4.0f;
        }

        public final Paint.Cap OooO(int i, Paint.Cap cap) {
            if (i == 0) {
                return Paint.Cap.BUTT;
            }
            if (i != 1) {
                return i != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        @Override // com.ninja.engine.MF.AbstractC0765OooO0o0
        public boolean OooO00o() {
            return this.OooO.OooO() || this.OooO0oO.OooO();
        }

        @Override // com.ninja.engine.MF.AbstractC0765OooO0o0
        public boolean OooO0O0(int[] iArr) {
            return this.OooO0oO.OooOO0(iArr) | this.OooO.OooOO0(iArr);
        }

        @Override // com.ninja.engine.MF.OooO0o
        public boolean OooO0Oo() {
            return this.OooO0o != null;
        }

        public final Paint.Join OooOO0(int i, Paint.Join join) {
            if (i == 0) {
                return Paint.Join.MITER;
            }
            if (i != 1) {
                return i != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        public void OooOO0O(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.OooOo00);
            OooOO0o(typedArrayOooOOoo, xmlPullParser, theme);
            typedArrayOooOOoo.recycle();
        }

        public final void OooOO0o(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.OooO0o = null;
            if (C1666gC.OooOOo(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.OooO0O0 = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.OooO00o = C0801Nd.OooO0Oo(string2);
                }
                this.OooO = C1666gC.OooO(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.OooOO0O = C1666gC.OooOO0(typedArray, xmlPullParser, "fillAlpha", 12, this.OooOO0O);
                this.OooOOOO = OooO(C1666gC.OooOO0O(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.OooOOOO);
                this.OooOOOo = OooOO0(C1666gC.OooOO0O(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.OooOOOo);
                this.OooOOo0 = C1666gC.OooOO0(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.OooOOo0);
                this.OooO0oO = C1666gC.OooO(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.OooOO0 = C1666gC.OooOO0(typedArray, xmlPullParser, "strokeAlpha", 11, this.OooOO0);
                this.OooO0oo = C1666gC.OooOO0(typedArray, xmlPullParser, "strokeWidth", 4, this.OooO0oo);
                this.OooOOO0 = C1666gC.OooOO0(typedArray, xmlPullParser, "trimPathEnd", 6, this.OooOOO0);
                this.OooOOO = C1666gC.OooOO0(typedArray, xmlPullParser, "trimPathOffset", 7, this.OooOOO);
                this.OooOO0o = C1666gC.OooOO0(typedArray, xmlPullParser, "trimPathStart", 5, this.OooOO0o);
                this.OooO0OO = C1666gC.OooOO0O(typedArray, xmlPullParser, "fillType", 13, this.OooO0OO);
            }
        }

        public float getFillAlpha() {
            return this.OooOO0O;
        }

        @InterfaceC3158oO0000O
        public int getFillColor() {
            return this.OooO.OooO0o0();
        }

        public float getStrokeAlpha() {
            return this.OooOO0;
        }

        @InterfaceC3158oO0000O
        public int getStrokeColor() {
            return this.OooO0oO.OooO0o0();
        }

        public float getStrokeWidth() {
            return this.OooO0oo;
        }

        public float getTrimPathEnd() {
            return this.OooOOO0;
        }

        public float getTrimPathOffset() {
            return this.OooOOO;
        }

        public float getTrimPathStart() {
            return this.OooOO0o;
        }

        public void setFillAlpha(float f) {
            this.OooOO0O = f;
        }

        public void setFillColor(int i) {
            this.OooO.OooOO0O(i);
        }

        public void setStrokeAlpha(float f) {
            this.OooOO0 = f;
        }

        public void setStrokeColor(int i) {
            this.OooO0oO.OooOO0O(i);
        }

        public void setStrokeWidth(float f) {
            this.OooO0oo = f;
        }

        public void setTrimPathEnd(float f) {
            this.OooOOO0 = f;
        }

        public void setTrimPathOffset(float f) {
            this.OooOOO = f;
        }

        public void setTrimPathStart(float f) {
            this.OooOO0o = f;
        }

        public OooO0OO(OooO0OO oooO0OO) {
            super(oooO0OO);
            this.OooO0oo = 0.0f;
            this.OooOO0 = 1.0f;
            this.OooOO0O = 1.0f;
            this.OooOO0o = 0.0f;
            this.OooOOO0 = 1.0f;
            this.OooOOO = 0.0f;
            this.OooOOOO = Paint.Cap.BUTT;
            this.OooOOOo = Paint.Join.MITER;
            this.OooOOo0 = 4.0f;
            this.OooO0o = oooO0OO.OooO0o;
            this.OooO0oO = oooO0OO.OooO0oO;
            this.OooO0oo = oooO0OO.OooO0oo;
            this.OooOO0 = oooO0OO.OooOO0;
            this.OooO = oooO0OO.OooO;
            this.OooO0OO = oooO0OO.OooO0OO;
            this.OooOO0O = oooO0OO.OooOO0O;
            this.OooOO0o = oooO0OO.OooOO0o;
            this.OooOOO0 = oooO0OO.OooOOO0;
            this.OooOOO = oooO0OO.OooOOO;
            this.OooOOOO = oooO0OO.OooOOOO;
            this.OooOOOo = oooO0OO.OooOOOo;
            this.OooOOo0 = oooO0OO.OooOOo0;
        }

        @Override // com.ninja.engine.MF.OooO0o
        public void OooO0OO(Resources.Theme theme) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.MF$OooO0Oo, reason: case insensitive filesystem */
    public static class C0764OooO0Oo extends AbstractC0765OooO0o0 {
        public float OooO;
        public final Matrix OooO00o;
        public final ArrayList<AbstractC0765OooO0o0> OooO0O0;
        public float OooO0OO;
        public float OooO0Oo;
        public float OooO0o;
        public float OooO0o0;
        public float OooO0oO;
        public float OooO0oo;
        public final Matrix OooOO0;
        public int OooOO0O;
        public int[] OooOO0o;
        public String OooOOO0;

        public C0764OooO0Oo() {
            super();
            this.OooO00o = new Matrix();
            this.OooO0O0 = new ArrayList<>();
            this.OooO0OO = 0.0f;
            this.OooO0Oo = 0.0f;
            this.OooO0o0 = 0.0f;
            this.OooO0o = 1.0f;
            this.OooO0oO = 1.0f;
            this.OooO0oo = 0.0f;
            this.OooO = 0.0f;
            this.OooOO0 = new Matrix();
            this.OooOOO0 = null;
        }

        @Override // com.ninja.engine.MF.AbstractC0765OooO0o0
        public boolean OooO00o() {
            for (int i = 0; i < this.OooO0O0.size(); i++) {
                if (this.OooO0O0.get(i).OooO00o()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.ninja.engine.MF.AbstractC0765OooO0o0
        public boolean OooO0O0(int[] iArr) {
            boolean zOooO0O0 = false;
            for (int i = 0; i < this.OooO0O0.size(); i++) {
                zOooO0O0 |= this.OooO0O0.get(i).OooO0O0(iArr);
            }
            return zOooO0O0;
        }

        public void OooO0OO(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.OooOO0O);
            OooO0o0(typedArrayOooOOoo, xmlPullParser);
            typedArrayOooOOoo.recycle();
        }

        public final void OooO0Oo() {
            this.OooOO0.reset();
            this.OooOO0.postTranslate(-this.OooO0Oo, -this.OooO0o0);
            this.OooOO0.postScale(this.OooO0o, this.OooO0oO);
            this.OooOO0.postRotate(this.OooO0OO, 0.0f, 0.0f);
            this.OooOO0.postTranslate(this.OooO0oo + this.OooO0Oo, this.OooO + this.OooO0o0);
        }

        public final void OooO0o0(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.OooOO0o = null;
            this.OooO0OO = C1666gC.OooOO0(typedArray, xmlPullParser, AbstractC4893ooooOoo.OooO, 5, this.OooO0OO);
            this.OooO0Oo = typedArray.getFloat(1, this.OooO0Oo);
            this.OooO0o0 = typedArray.getFloat(2, this.OooO0o0);
            this.OooO0o = C1666gC.OooOO0(typedArray, xmlPullParser, "scaleX", 3, this.OooO0o);
            this.OooO0oO = C1666gC.OooOO0(typedArray, xmlPullParser, "scaleY", 4, this.OooO0oO);
            this.OooO0oo = C1666gC.OooOO0(typedArray, xmlPullParser, "translateX", 6, this.OooO0oo);
            this.OooO = C1666gC.OooOO0(typedArray, xmlPullParser, "translateY", 7, this.OooO);
            String string = typedArray.getString(0);
            if (string != null) {
                this.OooOOO0 = string;
            }
            OooO0Oo();
        }

        public String getGroupName() {
            return this.OooOOO0;
        }

        public Matrix getLocalMatrix() {
            return this.OooOO0;
        }

        public float getPivotX() {
            return this.OooO0Oo;
        }

        public float getPivotY() {
            return this.OooO0o0;
        }

        public float getRotation() {
            return this.OooO0OO;
        }

        public float getScaleX() {
            return this.OooO0o;
        }

        public float getScaleY() {
            return this.OooO0oO;
        }

        public float getTranslateX() {
            return this.OooO0oo;
        }

        public float getTranslateY() {
            return this.OooO;
        }

        public void setPivotX(float f) {
            if (f != this.OooO0Oo) {
                this.OooO0Oo = f;
                OooO0Oo();
            }
        }

        public void setPivotY(float f) {
            if (f != this.OooO0o0) {
                this.OooO0o0 = f;
                OooO0Oo();
            }
        }

        public void setRotation(float f) {
            if (f != this.OooO0OO) {
                this.OooO0OO = f;
                OooO0Oo();
            }
        }

        public void setScaleX(float f) {
            if (f != this.OooO0o) {
                this.OooO0o = f;
                OooO0Oo();
            }
        }

        public void setScaleY(float f) {
            if (f != this.OooO0oO) {
                this.OooO0oO = f;
                OooO0Oo();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.OooO0oo) {
                this.OooO0oo = f;
                OooO0Oo();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.OooO) {
                this.OooO = f;
                OooO0Oo();
            }
        }

        public C0764OooO0Oo(C0764OooO0Oo c0764OooO0Oo, C2569o00ooo0o<String, Object> c2569o00ooo0o) {
            OooO0o oooO0O0;
            super();
            this.OooO00o = new Matrix();
            this.OooO0O0 = new ArrayList<>();
            this.OooO0OO = 0.0f;
            this.OooO0Oo = 0.0f;
            this.OooO0o0 = 0.0f;
            this.OooO0o = 1.0f;
            this.OooO0oO = 1.0f;
            this.OooO0oo = 0.0f;
            this.OooO = 0.0f;
            Matrix matrix = new Matrix();
            this.OooOO0 = matrix;
            this.OooOOO0 = null;
            this.OooO0OO = c0764OooO0Oo.OooO0OO;
            this.OooO0Oo = c0764OooO0Oo.OooO0Oo;
            this.OooO0o0 = c0764OooO0Oo.OooO0o0;
            this.OooO0o = c0764OooO0Oo.OooO0o;
            this.OooO0oO = c0764OooO0Oo.OooO0oO;
            this.OooO0oo = c0764OooO0Oo.OooO0oo;
            this.OooO = c0764OooO0Oo.OooO;
            this.OooOO0o = c0764OooO0Oo.OooOO0o;
            String str = c0764OooO0Oo.OooOOO0;
            this.OooOOO0 = str;
            this.OooOO0O = c0764OooO0Oo.OooOO0O;
            if (str != null) {
                c2569o00ooo0o.put(str, this);
            }
            matrix.set(c0764OooO0Oo.OooOO0);
            ArrayList<AbstractC0765OooO0o0> arrayList = c0764OooO0Oo.OooO0O0;
            for (int i = 0; i < arrayList.size(); i++) {
                AbstractC0765OooO0o0 abstractC0765OooO0o0 = arrayList.get(i);
                if (abstractC0765OooO0o0 instanceof C0764OooO0Oo) {
                    this.OooO0O0.add(new C0764OooO0Oo((C0764OooO0Oo) abstractC0765OooO0o0, c2569o00ooo0o));
                } else {
                    if (abstractC0765OooO0o0 instanceof OooO0OO) {
                        oooO0O0 = new OooO0OO((OooO0OO) abstractC0765OooO0o0);
                    } else {
                        if (!(abstractC0765OooO0o0 instanceof OooO0O0)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        oooO0O0 = new OooO0O0((OooO0O0) abstractC0765OooO0o0);
                    }
                    this.OooO0O0.add(oooO0O0);
                    String str2 = oooO0O0.OooO0O0;
                    if (str2 != null) {
                        c2569o00ooo0o.put(str2, oooO0O0);
                    }
                }
            }
        }
    }

    public static abstract class OooO0o extends AbstractC0765OooO0o0 {
        public static final int OooO0o0 = 0;
        public C0801Nd.OooO0O0[] OooO00o;
        public String OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        public OooO0o() {
            super();
            this.OooO00o = null;
            this.OooO0OO = 0;
        }

        public boolean OooO0Oo() {
            return false;
        }

        public String OooO0o(C0801Nd.OooO0O0[] oooO0O0Arr) {
            String str = " ";
            for (int i = 0; i < oooO0O0Arr.length; i++) {
                str = str + oooO0O0Arr[i].OooO00o + ":";
                for (float f : oooO0O0Arr[i].OooO0O0) {
                    str = str + f + ",";
                }
            }
            return str;
        }

        public boolean OooO0o0() {
            return false;
        }

        public void OooO0oO(int i) {
            String str = "";
            for (int i2 = 0; i2 < i; i2++) {
                str = str + "    ";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("current path is :");
            sb.append(this.OooO0O0);
            sb.append(" pathData is ");
            sb.append(OooO0o(this.OooO00o));
        }

        public void OooO0oo(Path path) {
            path.reset();
            C0801Nd.OooO0O0[] oooO0O0Arr = this.OooO00o;
            if (oooO0O0Arr != null) {
                C0801Nd.OooO0O0.OooOO0O(oooO0O0Arr, path);
            }
        }

        public C0801Nd.OooO0O0[] getPathData() {
            return this.OooO00o;
        }

        public String getPathName() {
            return this.OooO0O0;
        }

        public void setPathData(C0801Nd.OooO0O0[] oooO0O0Arr) {
            if (C0801Nd.OooO0O0(this.OooO00o, oooO0O0Arr)) {
                C0801Nd.OooOOO0(this.OooO00o, oooO0O0Arr);
            } else {
                this.OooO00o = C0801Nd.OooO0o(oooO0O0Arr);
            }
        }

        public OooO0o(OooO0o oooO0o) {
            super();
            this.OooO00o = null;
            this.OooO0OO = 0;
            this.OooO0O0 = oooO0o.OooO0O0;
            this.OooO0Oo = oooO0o.OooO0Oo;
            this.OooO00o = C0801Nd.OooO0o(oooO0o.OooO00o);
        }

        public void OooO0OO(Resources.Theme theme) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.MF$OooO0o0, reason: case insensitive filesystem */
    public static abstract class AbstractC0765OooO0o0 {
        public AbstractC0765OooO0o0() {
        }

        public boolean OooO00o() {
            return false;
        }

        public boolean OooO0O0(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.MF$OooO0oO, reason: case insensitive filesystem */
    public static class C0766OooO0oO {
        public static final Matrix OooOOo0 = new Matrix();
        public float OooO;
        public final Path OooO00o;
        public final Path OooO0O0;
        public final Matrix OooO0OO;
        public Paint OooO0Oo;
        public PathMeasure OooO0o;
        public Paint OooO0o0;
        public int OooO0oO;
        public final C0764OooO0Oo OooO0oo;
        public float OooOO0;
        public float OooOO0O;
        public float OooOO0o;
        public String OooOOO;
        public int OooOOO0;
        public Boolean OooOOOO;
        public final C2569o00ooo0o<String, Object> OooOOOo;

        public C0766OooO0oO() {
            this.OooO0OO = new Matrix();
            this.OooO = 0.0f;
            this.OooOO0 = 0.0f;
            this.OooOO0O = 0.0f;
            this.OooOO0o = 0.0f;
            this.OooOOO0 = 255;
            this.OooOOO = null;
            this.OooOOOO = null;
            this.OooOOOo = new C2569o00ooo0o<>();
            this.OooO0oo = new C0764OooO0Oo();
            this.OooO00o = new Path();
            this.OooO0O0 = new Path();
        }

        public static float OooO00o(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public void OooO0O0(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            OooO0OO(this.OooO0oo, OooOOo0, canvas, i, i2, colorFilter);
        }

        public final void OooO0OO(C0764OooO0Oo c0764OooO0Oo, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            c0764OooO0Oo.OooO00o.set(matrix);
            c0764OooO0Oo.OooO00o.preConcat(c0764OooO0Oo.OooOO0);
            canvas.save();
            for (int i3 = 0; i3 < c0764OooO0Oo.OooO0O0.size(); i3++) {
                AbstractC0765OooO0o0 abstractC0765OooO0o0 = c0764OooO0Oo.OooO0O0.get(i3);
                if (abstractC0765OooO0o0 instanceof C0764OooO0Oo) {
                    OooO0OO((C0764OooO0Oo) abstractC0765OooO0o0, c0764OooO0Oo.OooO00o, canvas, i, i2, colorFilter);
                } else if (abstractC0765OooO0o0 instanceof OooO0o) {
                    OooO0Oo(c0764OooO0Oo, (OooO0o) abstractC0765OooO0o0, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        public final void OooO0Oo(C0764OooO0Oo c0764OooO0Oo, OooO0o oooO0o, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.OooOO0O;
            float f2 = i2 / this.OooOO0o;
            float fMin = Math.min(f, f2);
            Matrix matrix = c0764OooO0Oo.OooO00o;
            this.OooO0OO.set(matrix);
            this.OooO0OO.postScale(f, f2);
            float fOooO0o0 = OooO0o0(matrix);
            if (fOooO0o0 == 0.0f) {
                return;
            }
            oooO0o.OooO0oo(this.OooO00o);
            Path path = this.OooO00o;
            this.OooO0O0.reset();
            if (oooO0o.OooO0o0()) {
                this.OooO0O0.setFillType(oooO0o.OooO0OO == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.OooO0O0.addPath(path, this.OooO0OO);
                canvas.clipPath(this.OooO0O0);
                return;
            }
            OooO0OO oooO0OO = (OooO0OO) oooO0o;
            float f3 = oooO0OO.OooOO0o;
            if (f3 != 0.0f || oooO0OO.OooOOO0 != 1.0f) {
                float f4 = oooO0OO.OooOOO;
                float f5 = (f3 + f4) % 1.0f;
                float f6 = (oooO0OO.OooOOO0 + f4) % 1.0f;
                if (this.OooO0o == null) {
                    this.OooO0o = new PathMeasure();
                }
                this.OooO0o.setPath(this.OooO00o, false);
                float length = this.OooO0o.getLength();
                float f7 = f5 * length;
                float f8 = f6 * length;
                path.reset();
                if (f7 > f8) {
                    this.OooO0o.getSegment(f7, length, path, true);
                    this.OooO0o.getSegment(0.0f, f8, path, true);
                } else {
                    this.OooO0o.getSegment(f7, f8, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.OooO0O0.addPath(path, this.OooO0OO);
            if (oooO0OO.OooO.OooOO0o()) {
                C3207oO00Oo00 c3207oO00Oo00 = oooO0OO.OooO;
                if (this.OooO0o0 == null) {
                    Paint paint = new Paint(1);
                    this.OooO0o0 = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.OooO0o0;
                if (c3207oO00Oo00.OooO0oo()) {
                    Shader shaderOooO0o = c3207oO00Oo00.OooO0o();
                    shaderOooO0o.setLocalMatrix(this.OooO0OO);
                    paint2.setShader(shaderOooO0o);
                    paint2.setAlpha(Math.round(oooO0OO.OooOO0O * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(MF.OooO00o(c3207oO00Oo00.OooO0o0(), oooO0OO.OooOO0O));
                }
                paint2.setColorFilter(colorFilter);
                this.OooO0O0.setFillType(oooO0OO.OooO0OO == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.OooO0O0, paint2);
            }
            if (oooO0OO.OooO0oO.OooOO0o()) {
                C3207oO00Oo00 c3207oO00Oo01 = oooO0OO.OooO0oO;
                if (this.OooO0Oo == null) {
                    Paint paint3 = new Paint(1);
                    this.OooO0Oo = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.OooO0Oo;
                Paint.Join join = oooO0OO.OooOOOo;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = oooO0OO.OooOOOO;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(oooO0OO.OooOOo0);
                if (c3207oO00Oo01.OooO0oo()) {
                    Shader shaderOooO0o2 = c3207oO00Oo01.OooO0o();
                    shaderOooO0o2.setLocalMatrix(this.OooO0OO);
                    paint4.setShader(shaderOooO0o2);
                    paint4.setAlpha(Math.round(oooO0OO.OooOO0 * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(MF.OooO00o(c3207oO00Oo01.OooO0o0(), oooO0OO.OooOO0));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(oooO0OO.OooO0oo * fMin * fOooO0o0);
                canvas.drawPath(this.OooO0O0, paint4);
            }
        }

        public boolean OooO0o() {
            if (this.OooOOOO == null) {
                this.OooOOOO = Boolean.valueOf(this.OooO0oo.OooO00o());
            }
            return this.OooOOOO.booleanValue();
        }

        public final float OooO0o0(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fOooO00o = OooO00o(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fOooO00o) / fMax;
            }
            return 0.0f;
        }

        public boolean OooO0oO(int[] iArr) {
            return this.OooO0oo.OooO0O0(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.OooOOO0;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.OooOOO0 = i;
        }

        public C0766OooO0oO(C0766OooO0oO c0766OooO0oO) {
            this.OooO0OO = new Matrix();
            this.OooO = 0.0f;
            this.OooOO0 = 0.0f;
            this.OooOO0O = 0.0f;
            this.OooOO0o = 0.0f;
            this.OooOOO0 = 255;
            this.OooOOO = null;
            this.OooOOOO = null;
            C2569o00ooo0o<String, Object> c2569o00ooo0o = new C2569o00ooo0o<>();
            this.OooOOOo = c2569o00ooo0o;
            this.OooO0oo = new C0764OooO0Oo(c0766OooO0oO.OooO0oo, c2569o00ooo0o);
            this.OooO00o = new Path(c0766OooO0oO.OooO00o);
            this.OooO0O0 = new Path(c0766OooO0oO.OooO0O0);
            this.OooO = c0766OooO0oO.OooO;
            this.OooOO0 = c0766OooO0oO.OooOO0;
            this.OooOO0O = c0766OooO0oO.OooOO0O;
            this.OooOO0o = c0766OooO0oO.OooOO0o;
            this.OooO0oO = c0766OooO0oO.OooO0oO;
            this.OooOOO0 = c0766OooO0oO.OooOOO0;
            this.OooOOO = c0766OooO0oO.OooOOO;
            String str = c0766OooO0oO.OooOOO;
            if (str != null) {
                c2569o00ooo0o.put(str, this);
            }
            this.OooOOOO = c0766OooO0oO.OooOOOO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.MF$OooO0oo, reason: case insensitive filesystem */
    public static class C0767OooO0oo extends Drawable.ConstantState {
        public PorterDuff.Mode OooO;
        public int OooO00o;
        public C0766OooO0oO OooO0O0;
        public ColorStateList OooO0OO;
        public PorterDuff.Mode OooO0Oo;
        public Bitmap OooO0o;
        public boolean OooO0o0;
        public int[] OooO0oO;
        public ColorStateList OooO0oo;
        public int OooOO0;
        public boolean OooOO0O;
        public boolean OooOO0o;
        public Paint OooOOO0;

        public C0767OooO0oo() {
            this.OooO0OO = null;
            this.OooO0Oo = MF.OooOooO;
            this.OooO0O0 = new C0766OooO0oO();
        }

        public void OooO() {
            this.OooO0oo = this.OooO0OO;
            this.OooO = this.OooO0Oo;
            this.OooOO0 = this.OooO0O0.getRootAlpha();
            this.OooOO0O = this.OooO0o0;
            this.OooOO0o = false;
        }

        public boolean OooO00o(int i, int i2) {
            return i == this.OooO0o.getWidth() && i2 == this.OooO0o.getHeight();
        }

        public boolean OooO0O0() {
            return !this.OooOO0o && this.OooO0oo == this.OooO0OO && this.OooO == this.OooO0Oo && this.OooOO0O == this.OooO0o0 && this.OooOO0 == this.OooO0O0.getRootAlpha();
        }

        public void OooO0OO(int i, int i2) {
            if (this.OooO0o == null || !OooO00o(i, i2)) {
                this.OooO0o = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.OooOO0o = true;
            }
        }

        public void OooO0Oo(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.OooO0o, (Rect) null, rect, OooO0o0(colorFilter));
        }

        public boolean OooO0o() {
            return this.OooO0O0.getRootAlpha() < 255;
        }

        public Paint OooO0o0(ColorFilter colorFilter) {
            if (!OooO0o() && colorFilter == null) {
                return null;
            }
            if (this.OooOOO0 == null) {
                Paint paint = new Paint();
                this.OooOOO0 = paint;
                paint.setFilterBitmap(true);
            }
            this.OooOOO0.setAlpha(this.OooO0O0.getRootAlpha());
            this.OooOOO0.setColorFilter(colorFilter);
            return this.OooOOO0;
        }

        public boolean OooO0oO() {
            return this.OooO0O0.OooO0o();
        }

        public boolean OooO0oo(int[] iArr) {
            boolean zOooO0oO = this.OooO0O0.OooO0oO(iArr);
            this.OooOO0o |= zOooO0oO;
            return zOooO0oO;
        }

        public void OooOO0(int i, int i2) {
            this.OooO0o.eraseColor(0);
            this.OooO0O0.OooO0O0(new Canvas(this.OooO0o), i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.OooO00o;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable() {
            return new MF(this);
        }

        public C0767OooO0oo(C0767OooO0oo c0767OooO0oo) {
            this.OooO0OO = null;
            this.OooO0Oo = MF.OooOooO;
            if (c0767OooO0oo != null) {
                this.OooO00o = c0767OooO0oo.OooO00o;
                C0766OooO0oO c0766OooO0oO = new C0766OooO0oO(c0767OooO0oo.OooO0O0);
                this.OooO0O0 = c0766OooO0oO;
                if (c0767OooO0oo.OooO0O0.OooO0o0 != null) {
                    c0766OooO0oO.OooO0o0 = new Paint(c0767OooO0oo.OooO0O0.OooO0o0);
                }
                if (c0767OooO0oo.OooO0O0.OooO0Oo != null) {
                    this.OooO0O0.OooO0Oo = new Paint(c0767OooO0oo.OooO0O0.OooO0Oo);
                }
                this.OooO0OO = c0767OooO0oo.OooO0OO;
                this.OooO0Oo = c0767OooO0oo.OooO0Oo;
                this.OooO0o0 = c0767OooO0oo.OooO0o0;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable(Resources resources) {
            return new MF(this);
        }
    }

    public MF() {
        this.OooOo = true;
        this.OooOoO = new float[9];
        this.OooOoOO = new Matrix();
        this.OooOoo0 = new Rect();
        this.OooOo00 = new C0767OooO0oo();
    }

    public static int OooO00o(int i, float f) {
        return (i & C1864jG.OooOo) | (((int) (Color.alpha(i) * f)) << 24);
    }

    public static MF OooO0o(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        MF mf = new MF();
        mf.inflate(resources, xmlPullParser, attributeSet, theme);
        return mf;
    }

    @InterfaceC0711Ka
    public static MF OooO0o0(@InterfaceC1485da Resources resources, @InterfaceC3612oOOOo00 int i, @InterfaceC0711Ka Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            MF mf = new MF();
            mf.OooOOoo = C0752Lm.OooO0oO(resources, i, theme);
            mf.OooOoO0 = new OooO(mf.OooOOoo.getConstantState());
            return mf;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return OooO0o(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    public static PorterDuff.Mode OooOO0O(int i, PorterDuff.Mode mode) {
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

    public final void OooO(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        int i2;
        C0767OooO0oo c0767OooO0oo = this.OooOo00;
        C0766OooO0oO c0766OooO0oO = c0767OooO0oo.OooO0O0;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0766OooO0oO.OooO0oo);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C0764OooO0Oo c0764OooO0Oo = (C0764OooO0Oo) arrayDeque.peek();
                if ("path".equals(name)) {
                    OooO0OO oooO0OO = new OooO0OO();
                    oooO0OO.OooOO0O(resources, attributeSet, theme, xmlPullParser);
                    c0764OooO0Oo.OooO0O0.add(oooO0OO);
                    if (oooO0OO.getPathName() != null) {
                        c0766OooO0oO.OooOOOo.put(oooO0OO.getPathName(), oooO0OO);
                    }
                    c0767OooO0oo.OooO00o = oooO0OO.OooO0Oo | c0767OooO0oo.OooO00o;
                    z = false;
                } else {
                    if (OooOooo.equals(name)) {
                        OooO0O0 oooO0O0 = new OooO0O0();
                        oooO0O0.OooO(resources, attributeSet, theme, xmlPullParser);
                        c0764OooO0Oo.OooO0O0.add(oooO0O0);
                        if (oooO0O0.getPathName() != null) {
                            c0766OooO0oO.OooOOOo.put(oooO0O0.getPathName(), oooO0O0);
                        }
                        i = c0767OooO0oo.OooO00o;
                        i2 = oooO0O0.OooO0Oo;
                    } else if ("group".equals(name)) {
                        C0764OooO0Oo c0764OooO0Oo2 = new C0764OooO0Oo();
                        c0764OooO0Oo2.OooO0OO(resources, attributeSet, theme, xmlPullParser);
                        c0764OooO0Oo.OooO0O0.add(c0764OooO0Oo2);
                        arrayDeque.push(c0764OooO0Oo2);
                        if (c0764OooO0Oo2.getGroupName() != null) {
                            c0766OooO0oO.OooOOOo.put(c0764OooO0Oo2.getGroupName(), c0764OooO0Oo2);
                        }
                        i = c0767OooO0oo.OooO00o;
                        i2 = c0764OooO0Oo2.OooOO0O;
                    }
                    c0767OooO0oo.OooO00o = i2 | i;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public float OooO0oO() {
        C0766OooO0oO c0766OooO0oO;
        C0767OooO0oo c0767OooO0oo = this.OooOo00;
        if (c0767OooO0oo == null || (c0766OooO0oO = c0767OooO0oo.OooO0O0) == null) {
            return 1.0f;
        }
        float f = c0766OooO0oO.OooO;
        if (f == 0.0f) {
            return 1.0f;
        }
        float f2 = c0766OooO0oO.OooOO0;
        if (f2 == 0.0f) {
            return 1.0f;
        }
        float f3 = c0766OooO0oO.OooOO0o;
        if (f3 == 0.0f) {
            return 1.0f;
        }
        float f4 = c0766OooO0oO.OooOO0O;
        if (f4 == 0.0f) {
            return 1.0f;
        }
        return Math.min(f4 / f, f3 / f2);
    }

    public Object OooO0oo(String str) {
        return this.OooOo00.OooO0O0.OooOOOo.get(str);
    }

    public final boolean OooOO0() {
        return isAutoMirrored() && C3603oOOOOoO.OooO0o(this) == 1;
    }

    public final void OooOO0o(C0764OooO0Oo c0764OooO0Oo, int i) {
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + "    ";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("current group is :");
        sb.append(c0764OooO0Oo.getGroupName());
        sb.append(" rotation is ");
        sb.append(c0764OooO0Oo.OooO0OO);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("matrix is :");
        sb2.append(c0764OooO0Oo.getLocalMatrix().toString());
        for (int i3 = 0; i3 < c0764OooO0Oo.OooO0O0.size(); i3++) {
            AbstractC0765OooO0o0 abstractC0765OooO0o0 = c0764OooO0Oo.OooO0O0.get(i3);
            if (abstractC0765OooO0o0 instanceof C0764OooO0Oo) {
                OooOO0o((C0764OooO0Oo) abstractC0765OooO0o0, i + 1);
            } else {
                ((OooO0o) abstractC0765OooO0o0).OooO0oO(i + 1);
            }
        }
    }

    public final void OooOOO(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        C0767OooO0oo c0767OooO0oo = this.OooOo00;
        C0766OooO0oO c0766OooO0oO = c0767OooO0oo.OooO0O0;
        c0767OooO0oo.OooO0Oo = OooOO0O(C1666gC.OooOO0O(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListOooO0oO = C1666gC.OooO0oO(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListOooO0oO != null) {
            c0767OooO0oo.OooO0OO = colorStateListOooO0oO;
        }
        c0767OooO0oo.OooO0o0 = C1666gC.OooO0o0(typedArray, xmlPullParser, "autoMirrored", 5, c0767OooO0oo.OooO0o0);
        c0766OooO0oO.OooOO0O = C1666gC.OooOO0(typedArray, xmlPullParser, "viewportWidth", 7, c0766OooO0oO.OooOO0O);
        float fOooOO0 = C1666gC.OooOO0(typedArray, xmlPullParser, "viewportHeight", 8, c0766OooO0oO.OooOO0o);
        c0766OooO0oO.OooOO0o = fOooOO0;
        if (c0766OooO0oO.OooOO0O <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fOooOO0 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c0766OooO0oO.OooO = typedArray.getDimension(3, c0766OooO0oO.OooO);
        float dimension = typedArray.getDimension(2, c0766OooO0oO.OooOO0);
        c0766OooO0oO.OooOO0 = dimension;
        if (c0766OooO0oO.OooO <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c0766OooO0oO.setAlpha(C1666gC.OooOO0(typedArray, xmlPullParser, "alpha", 4, c0766OooO0oO.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            c0766OooO0oO.OooOOO = string;
            c0766OooO0oO.OooOOOo.put(string, c0766OooO0oO);
        }
    }

    public void OooOOO0(boolean z) {
        this.OooOo = z;
    }

    public PorterDuffColorFilter OooOOOO(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.OooOOoo;
        if (drawable == null) {
            return false;
        }
        C3603oOOOOoO.OooO0O0(drawable);
        return false;
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.OooOoo0);
        if (this.OooOoo0.width() <= 0 || this.OooOoo0.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.OooOo0O;
        if (colorFilter == null) {
            colorFilter = this.OooOo0;
        }
        canvas.getMatrix(this.OooOoOO);
        this.OooOoOO.getValues(this.OooOoO);
        float fAbs = Math.abs(this.OooOoO[0]);
        float fAbs2 = Math.abs(this.OooOoO[4]);
        float fAbs3 = Math.abs(this.OooOoO[1]);
        float fAbs4 = Math.abs(this.OooOoO[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.OooOoo0.width() * fAbs);
        int iHeight = (int) (this.OooOoo0.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.OooOoo0;
        canvas.translate(rect.left, rect.top);
        if (OooOO0()) {
            canvas.translate(this.OooOoo0.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.OooOoo0.offsetTo(0, 0);
        this.OooOo00.OooO0OO(iMin, iMin2);
        if (!this.OooOo) {
            this.OooOo00.OooOO0(iMin, iMin2);
        } else if (!this.OooOo00.OooO0O0()) {
            this.OooOo00.OooOO0(iMin, iMin2);
            this.OooOo00.OooO();
        }
        this.OooOo00.OooO0Oo(canvas, colorFilter, this.OooOoo0);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? C3603oOOOOoO.OooO0Oo(drawable) : this.OooOo00.OooO0O0.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.OooOo00.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? C3603oOOOOoO.OooO0o0(drawable) : this.OooOo0O;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.OooOOoo != null && Build.VERSION.SDK_INT >= 24) {
            return new OooO(this.OooOOoo.getConstantState());
        }
        this.OooOo00.OooO00o = getChangingConfigurations();
        return this.OooOo00;
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.OooOo00.OooO0O0.OooOO0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.OooOo00.OooO0O0.OooO;
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? C3603oOOOOoO.OooO0oo(drawable) : this.OooOo00.OooO0o0;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0767OooO0oo c0767OooO0oo;
        ColorStateList colorStateList;
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((c0767OooO0oo = this.OooOo00) != null && (c0767OooO0oo.OooO0oO() || ((colorStateList = this.OooOo00.OooO0OO) != null && colorStateList.isStateful())));
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.OooOo0o && super.mutate() == this) {
            this.OooOo00 = new C0767OooO0oo(this.OooOo00);
            this.OooOo0o = true;
        }
        return this;
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C0767OooO0oo c0767OooO0oo = this.OooOo00;
        ColorStateList colorStateList = c0767OooO0oo.OooO0OO;
        if (colorStateList == null || (mode = c0767OooO0oo.OooO0Oo) == null) {
            z = false;
        } else {
            this.OooOo0 = OooOOOO(this.OooOo0, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!c0767OooO0oo.OooO0oO() || !c0767OooO0oo.OooO0oo(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.OooOo00.OooO0O0.getRootAlpha() != i) {
            this.OooOo00.OooO0O0.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOO0(drawable, z);
        } else {
            this.OooOo00.OooO0o0 = z;
        }
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTint(int i) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOOO(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOOOO(drawable, colorStateList);
            return;
        }
        C0767OooO0oo c0767OooO0oo = this.OooOo00;
        if (c0767OooO0oo.OooO0OO != colorStateList) {
            c0767OooO0oo.OooO0OO = colorStateList;
            this.OooOo0 = OooOOOO(this.OooOo0, colorStateList, c0767OooO0oo.OooO0Oo);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOOOo(drawable, mode);
            return;
        }
        C0767OooO0oo c0767OooO0oo = this.OooOo00;
        if (c0767OooO0oo.OooO0Oo != mode) {
            c0767OooO0oo.OooO0Oo = mode;
            this.OooOo0 = OooOOOO(this.OooOo0, c0767OooO0oo.OooO0OO, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public MF(@InterfaceC1485da C0767OooO0oo c0767OooO0oo) {
        this.OooOo = true;
        this.OooOoO = new float[9];
        this.OooOoOO = new Matrix();
        this.OooOoo0 = new Rect();
        this.OooOo00 = c0767OooO0oo;
        this.OooOo0 = OooOOOO(this.OooOo0, c0767OooO0oo.OooO0OO, c0767OooO0oo.OooO0Oo);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooO0oO(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0767OooO0oo c0767OooO0oo = this.OooOo00;
        c0767OooO0oo.OooO0O0 = new C0766OooO0oO();
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.OooO00o);
        OooOOO(typedArrayOooOOoo, xmlPullParser, theme);
        typedArrayOooOOoo.recycle();
        c0767OooO0oo.OooO00o = getChangingConfigurations();
        c0767OooO0oo.OooOO0o = true;
        OooO(resources, xmlPullParser, attributeSet, theme);
        this.OooOo0 = OooOOOO(this.OooOo0, c0767OooO0oo.OooO0OO, c0767OooO0oo.OooO0Oo);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.OooOo0O = colorFilter;
            invalidateSelf();
        }
    }
}
