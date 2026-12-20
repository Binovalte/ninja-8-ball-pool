package com.ninja.engine;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.oo0oo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class C4364oo0oo000 {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;

    /* JADX INFO: renamed from: com.ninja.engine.oo0oo000$OooO00o */
    public static final class OooO00o {
        public final int[] OooO00o;
        public final float[] OooO0O0;

        public OooO00o(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
            this.OooO00o = new int[]{i, i2};
            this.OooO0O0 = new float[]{0.0f, 1.0f};
        }

        public OooO00o(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC3158oO0000O int i3) {
            this.OooO00o = new int[]{i, i2, i3};
            this.OooO0O0 = new float[]{0.0f, 0.5f, 1.0f};
        }

        public OooO00o(@InterfaceC1485da List<Integer> list, @InterfaceC1485da List<Float> list2) {
            int size = list.size();
            this.OooO00o = new int[size];
            this.OooO0O0 = new float[size];
            for (int i = 0; i < size; i++) {
                this.OooO00o[i] = list.get(i).intValue();
                this.OooO0O0[i] = list2.get(i).floatValue();
            }
        }
    }

    public static OooO00o OooO00o(@InterfaceC0711Ka OooO00o oooO00o, @InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, boolean z, @InterfaceC3158oO0000O int i3) {
        if (oooO00o != null) {
            return oooO00o;
        }
        return z ? new OooO00o(i, i3, i2) : new OooO00o(i, i2);
    }

    public static Shader OooO0O0(@InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return OooO0OO(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static Shader OooO0OO(@InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C4024ok.OooOO0.OooOooO);
        float fOooOO0 = C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "startX", C4024ok.OooOO0.Oooo0o, 0.0f);
        float fOooOO1 = C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "startY", C4024ok.OooOO0.Oooo0oO, 0.0f);
        float fOooOO2 = C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "endX", C4024ok.OooOO0.Oooo0oo, 0.0f);
        float fOooOO3 = C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "endY", C4024ok.OooOO0.Oooo, 0.0f);
        float fOooOO4 = C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "centerX", C4024ok.OooOO0.Oooo00o, 0.0f);
        float fOooOO5 = C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "centerY", C4024ok.OooOO0.Oooo0, 0.0f);
        int iOooOO0O = C1666gC.OooOO0O(typedArrayOooOOoo, xmlPullParser, "type", C4024ok.OooOO0.Oooo00O, 0);
        int iOooO0o = C1666gC.OooO0o(typedArrayOooOOoo, xmlPullParser, "startColor", C4024ok.OooOO0.OooOooo, 0);
        boolean zOooOOo = C1666gC.OooOOo(xmlPullParser, "centerColor");
        int iOooO0o2 = C1666gC.OooO0o(typedArrayOooOOoo, xmlPullParser, "centerColor", C4024ok.OooOO0.Oooo0o0, 0);
        int iOooO0o3 = C1666gC.OooO0o(typedArrayOooOOoo, xmlPullParser, "endColor", C4024ok.OooOO0.Oooo000, 0);
        int iOooOO0O2 = C1666gC.OooOO0O(typedArrayOooOOoo, xmlPullParser, "tileMode", C4024ok.OooOO0.Oooo0OO, 0);
        float fOooOO6 = C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "gradientRadius", C4024ok.OooOO0.Oooo0O0, 0.0f);
        typedArrayOooOOoo.recycle();
        OooO00o OooO00o2 = OooO00o(OooO0Oo(resources, xmlPullParser, attributeSet, theme), iOooO0o, iOooO0o3, zOooOOo, iOooO0o2);
        if (iOooOO0O != 1) {
            return iOooOO0O != 2 ? new LinearGradient(fOooOO0, fOooOO1, fOooOO2, fOooOO3, OooO00o2.OooO00o, OooO00o2.OooO0O0, OooO0o0(iOooOO0O2)) : new SweepGradient(fOooOO4, fOooOO5, OooO00o2.OooO00o, OooO00o2.OooO0O0);
        }
        if (fOooOO6 > 0.0f) {
            return new RadialGradient(fOooOO4, fOooOO5, fOooOO6, OooO00o2.OooO00o, OooO00o2.OooO0O0, OooO0o0(iOooOO0O2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    public static OooO00o OooO0Oo(@InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C4024ok.OooOO0.OoooO00);
                boolean zHasValue = typedArrayOooOOoo.hasValue(C4024ok.OooOO0.OoooO0);
                boolean zHasValue2 = typedArrayOooOOoo.hasValue(C4024ok.OooOO0.OoooO0O);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayOooOOoo.getColor(C4024ok.OooOO0.OoooO0, 0);
                float f = typedArrayOooOOoo.getFloat(C4024ok.OooOO0.OoooO0O, 0.0f);
                typedArrayOooOOoo.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f));
            }
        }
        if (arrayList2.size() > 0) {
            return new OooO00o(arrayList2, arrayList);
        }
        return null;
    }

    public static Shader.TileMode OooO0o0(int i) {
        if (i != 1) {
            return i != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }
}
