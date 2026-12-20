package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.ninja.engine.gC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C1666gC {
    public static final String OooO00o = "http://schemas.android.com/apk/res/android";

    public static C3207oO00Oo00 OooO(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC0711Ka Resources.Theme theme, @InterfaceC1485da String str, @InterfaceC5575yw int i, @InterfaceC3158oO0000O int i2) {
        if (OooOOo(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return C3207oO00Oo00.OooO0O0(typedValue.data);
            }
            C3207oO00Oo00 c3207oO00Oo00OooO0oO = C3207oO00Oo00.OooO0oO(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            if (c3207oO00Oo00OooO0oO != null) {
                return c3207oO00Oo00OooO0oO;
            }
        }
        return C3207oO00Oo00.OooO0O0(i2);
    }

    public static int OooO00o(@InterfaceC1485da Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    public static boolean OooO0O0(@InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, @InterfaceC5575yw int i2, boolean z) {
        return typedArray.getBoolean(i, typedArray.getBoolean(i2, z));
    }

    @InterfaceC0711Ka
    public static Drawable OooO0OO(@InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, @InterfaceC5575yw int i2) {
        Drawable drawable = typedArray.getDrawable(i);
        return drawable == null ? typedArray.getDrawable(i2) : drawable;
    }

    public static int OooO0Oo(@InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, @InterfaceC5575yw int i2, int i3) {
        return typedArray.getInt(i, typedArray.getInt(i2, i3));
    }

    @InterfaceC3158oO0000O
    public static int OooO0o(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da String str, @InterfaceC5575yw int i, @InterfaceC3158oO0000O int i2) {
        return !OooOOo(xmlPullParser, str) ? i2 : typedArray.getColor(i, i2);
    }

    public static boolean OooO0o0(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da String str, @InterfaceC5575yw int i, boolean z) {
        return !OooOOo(xmlPullParser, str) ? z : typedArray.getBoolean(i, z);
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0oO(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC0711Ka Resources.Theme theme, @InterfaceC1485da String str, @InterfaceC5575yw int i) {
        if (!OooOOo(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        int i2 = typedValue.type;
        if (i2 != 2) {
            return (i2 < 28 || i2 > 31) ? C4551ooOOOOOo.OooO0Oo(typedArray.getResources(), typedArray.getResourceId(i, 0), theme) : OooO0oo(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i + ": " + typedValue);
    }

    @InterfaceC1485da
    public static ColorStateList OooO0oo(@InterfaceC1485da TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    public static float OooOO0(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da String str, @InterfaceC5575yw int i, float f) {
        return !OooOOo(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
    }

    public static int OooOO0O(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da String str, @InterfaceC5575yw int i, int i2) {
        return !OooOOo(xmlPullParser, str) ? i2 : typedArray.getInt(i, i2);
    }

    @InterfaceC2408o00OO0O
    public static int OooOO0o(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da String str, @InterfaceC5575yw int i, @InterfaceC2408o00OO0O int i2) {
        return !OooOOo(xmlPullParser, str) ? i2 : typedArray.getResourceId(i, i2);
    }

    @InterfaceC2408o00OO0O
    public static int OooOOO(@InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, @InterfaceC5575yw int i2, @InterfaceC2408o00OO0O int i3) {
        return typedArray.getResourceId(i, typedArray.getResourceId(i2, i3));
    }

    @InterfaceC0711Ka
    public static String OooOOO0(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da String str, @InterfaceC5575yw int i) {
        if (OooOOo(xmlPullParser, str)) {
            return typedArray.getString(i);
        }
        return null;
    }

    @InterfaceC0711Ka
    public static String OooOOOO(@InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, @InterfaceC5575yw int i2) {
        String string = typedArray.getString(i);
        return string == null ? typedArray.getString(i2) : string;
    }

    @InterfaceC0711Ka
    public static CharSequence OooOOOo(@InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, @InterfaceC5575yw int i2) {
        CharSequence text = typedArray.getText(i);
        return text == null ? typedArray.getText(i2) : text;
    }

    public static boolean OooOOo(@InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    @InterfaceC0711Ka
    public static CharSequence[] OooOOo0(@InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i, @InterfaceC5575yw int i2) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        return textArray == null ? typedArray.getTextArray(i2) : textArray;
    }

    @InterfaceC1485da
    public static TypedArray OooOOoo(@InterfaceC1485da Resources resources, @InterfaceC0711Ka Resources.Theme theme, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC1485da int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    @InterfaceC0711Ka
    public static TypedValue OooOo00(@InterfaceC1485da TypedArray typedArray, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da String str, int i) {
        if (OooOOo(xmlPullParser, str)) {
            return typedArray.peekValue(i);
        }
        return null;
    }
}
