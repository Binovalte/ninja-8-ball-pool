package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.ooOOOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class C4551ooOOOOOo {
    public static final ThreadLocal<TypedValue> OooO00o = new ThreadLocal<>();

    @InterfaceC1485da
    public static ColorStateList OooO00o(@InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return OooO0O0(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    @InterfaceC1485da
    public static ColorStateList OooO0O0(@InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return OooO0o0(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    @InterfaceC1485da
    public static TypedValue OooO0OO() {
        ThreadLocal<TypedValue> threadLocal = OooO00o;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0Oo(@InterfaceC1485da Resources resources, @EK int i, @InterfaceC0711Ka Resources.Theme theme) {
        try {
            return OooO00o(resources, resources.getXml(i), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean OooO0o(@InterfaceC1485da Resources resources, @InterfaceC4555ooOOOOoo int i) {
        TypedValue typedValueOooO0OO = OooO0OO();
        resources.getValue(i, typedValueOooO0OO, true);
        int i2 = typedValueOooO0OO.type;
        return i2 >= 28 && i2 <= 31;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    public static ColorStateList OooO0o0(@InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i;
        int i2;
        int attributeCount;
        int i3;
        int attributeNameResource;
        int i4 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrOooO00o = new int[20];
        int i5 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i4 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayOooO0oo = OooO0oo(resources, theme, attributeSet, C4024ok.OooOO0.OooO0Oo);
                int resourceId = typedArrayOooO0oo.getResourceId(C4024ok.OooOO0.OooO0o0, -1);
                if (resourceId == -1 || OooO0o(resources, resourceId)) {
                    color = typedArrayOooO0oo.getColor(C4024ok.OooOO0.OooO0o0, -65281);
                } else {
                    try {
                        color = OooO00o(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayOooO0oo.getColor(C4024ok.OooOO0.OooO0o0, -65281);
                    }
                }
                float f = 1.0f;
                if (typedArrayOooO0oo.hasValue(C4024ok.OooOO0.OooO0o)) {
                    i = C4024ok.OooOO0.OooO0o;
                } else {
                    if (typedArrayOooO0oo.hasValue(C4024ok.OooOO0.OooO0oo)) {
                        i = C4024ok.OooOO0.OooO0oo;
                    }
                    if (Build.VERSION.SDK_INT >= 31 || !typedArrayOooO0oo.hasValue(C4024ok.OooOO0.OooO0oO)) {
                        i2 = C4024ok.OooOO0.OooO;
                    } else {
                        i2 = C4024ok.OooOO0.OooO0oO;
                    }
                    float f2 = typedArrayOooO0oo.getFloat(i2, -1.0f);
                    typedArrayOooO0oo.recycle();
                    attributeCount = attributeSet.getAttributeCount();
                    int[] iArr2 = new int[attributeCount];
                    int i6 = 0;
                    for (i3 = 0; i3 < attributeCount; i3++) {
                        attributeNameResource = attributeSet.getAttributeNameResource(i3);
                        if (attributeNameResource == 16843173 && attributeNameResource != 16843551 && attributeNameResource != C4024ok.OooO00o.OooO00o && attributeNameResource != C4024ok.OooO00o.OooOOO) {
                            int i7 = i6 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i3, false)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr2[i6] = attributeNameResource;
                            i6 = i7;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i6);
                    iArrOooO00o = C4389oo0ooo00.OooO00o(iArrOooO00o, i5, OooO0oO(color, f, f2));
                    iArr = (int[][]) C4389oo0ooo00.OooO0OO(iArr, i5, iArrTrimStateSet);
                    i5++;
                }
                f = typedArrayOooO0oo.getFloat(i, 1.0f);
                if (Build.VERSION.SDK_INT >= 31) {
                    i2 = C4024ok.OooOO0.OooO;
                } else {
                    i2 = C4024ok.OooOO0.OooO;
                }
                float f3 = typedArrayOooO0oo.getFloat(i2, -1.0f);
                typedArrayOooO0oo.recycle();
                attributeCount = attributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i8 = 0;
                while (i3 < attributeCount) {
                    attributeNameResource = attributeSet.getAttributeNameResource(i3);
                    if (attributeNameResource == 16843173) {
                    }
                }
                int[] iArrTrimStateSet2 = StateSet.trimStateSet(iArr3, i8);
                iArrOooO00o = C4389oo0ooo00.OooO00o(iArrOooO00o, i5, OooO0oO(color, f, f3));
                iArr = (int[][]) C4389oo0ooo00.OooO0OO(iArr, i5, iArrTrimStateSet2);
                i5++;
            }
            i4 = 1;
        }
        int[] iArr4 = new int[i5];
        int[][] iArr5 = new int[i5][];
        System.arraycopy(iArrOooO00o, 0, iArr4, 0, i5);
        System.arraycopy(iArr, 0, iArr5, 0, i5);
        return new ColorStateList(iArr5, iArr4);
    }

    @InterfaceC3158oO0000O
    public static int OooO0oO(@InterfaceC3158oO0000O int i, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3179oO000o0o.OooO0O0) float f2) {
        boolean z = f2 >= 0.0f && f2 <= 100.0f;
        if (f == 1.0f && !z) {
            return i;
        }
        int iOooO0o0 = B5.OooO0o0((int) ((Color.alpha(i) * f) + 0.5f), 0, 255);
        if (z) {
            C2885o0o00O0 c2885o0o00O0OooO0OO = C2885o0o00O0.OooO0OO(i);
            i = C2885o0o00O0.OooOOo0(c2885o0o00O0OooO0OO.OooOO0(), c2885o0o00O0OooO0OO.OooO(), f2);
        }
        return (i & C1864jG.OooOo) | (iOooO0o0 << 24);
    }

    public static TypedArray OooO0oo(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
