package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.o00O0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C2402o00O0ooo {
    public static final boolean OooO = false;
    public static final String OooO00o = "AnimatorInflater";
    public static final int OooO0O0 = 0;
    public static final int OooO0OO = 100;
    public static final int OooO0Oo = 0;
    public static final int OooO0o = 2;
    public static final int OooO0o0 = 1;
    public static final int OooO0oO = 3;
    public static final int OooO0oo = 4;

    /* JADX INFO: renamed from: com.ninja.engine.o00O0ooo$OooO00o */
    public static class OooO00o implements TypeEvaluator<C0801Nd.OooO0O0[]> {
        public C0801Nd.OooO0O0[] OooO00o;

        public OooO00o() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C0801Nd.OooO0O0[] evaluate(float f, C0801Nd.OooO0O0[] oooO0O0Arr, C0801Nd.OooO0O0[] oooO0O0Arr2) {
            if (!C0801Nd.OooO0O0(oooO0O0Arr, oooO0O0Arr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!C0801Nd.OooO0O0(this.OooO00o, oooO0O0Arr)) {
                this.OooO00o = C0801Nd.OooO0o(oooO0O0Arr);
            }
            for (int i = 0; i < oooO0O0Arr.length; i++) {
                this.OooO00o[i].OooOO0(oooO0O0Arr[i], oooO0O0Arr2[i], f);
            }
            return this.OooO00o;
        }

        public OooO00o(C0801Nd.OooO0O0[] oooO0O0Arr) {
            this.OooO00o = oooO0O0Arr;
        }
    }

    public static boolean OooO(int i) {
        return i >= 28 && i <= 31;
    }

    public static Animator OooO00o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f) throws XmlPullParserException, IOException {
        return OooO0O0(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f);
    }

    public static Animator OooO0O0(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i, float f) throws XmlPullParserException, IOException {
        int i2;
        int depth = xmlPullParser.getDepth();
        Animator animatorOooOOO0 = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            i2 = 0;
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    animatorOooOOO0 = OooOOOO(context, resources, theme, attributeSet, f, xmlPullParser);
                } else {
                    if (name.equals("animator")) {
                        animatorOooOOO0 = OooOOO0(context, resources, theme, attributeSet, null, f, xmlPullParser);
                    } else if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.OoooOoo);
                        OooO0O0(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, C1666gC.OooOO0O(typedArrayOooOOoo, xmlPullParser, "ordering", 0, 0), f);
                        typedArrayOooOOoo.recycle();
                        animatorOooOOO0 = animatorSet2;
                    } else {
                        if (!name.equals("propertyValuesHolder")) {
                            throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                        }
                        PropertyValuesHolder[] propertyValuesHolderArrOooOOo0 = OooOOo0(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser));
                        if (propertyValuesHolderArrOooOOo0 != null && (animatorOooOOO0 instanceof ValueAnimator)) {
                            ((ValueAnimator) animatorOooOOO0).setValues(propertyValuesHolderArrOooOOo0);
                        }
                        i2 = 1;
                    }
                    if (animatorSet == null && i2 == 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(animatorOooOOO0);
                    }
                }
                if (animatorSet == null) {
                }
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorArr[i2] = (Animator) it.next();
                i2++;
            }
            if (i == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return animatorOooOOO0;
    }

    public static Keyframe OooO0OO(Keyframe keyframe, float f) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f);
        }
        return keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    public static void OooO0Oo(Keyframe[] keyframeArr, float f, int i, int i2) {
        float f2 = f / ((i2 - i) + 2);
        while (i <= i2) {
            keyframeArr[i].setFraction(keyframeArr[i - 1].getFraction() + f2);
            i++;
        }
    }

    public static PropertyValuesHolder OooO0o(TypedArray typedArray, int i, int i2, int i3, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i4 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        int i5 = z2 ? typedValuePeekValue2.type : 0;
        if (i == 4) {
            i = ((z && OooO(i4)) || (z2 && OooO(i5))) ? 3 : 0;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            C0801Nd.OooO0O0[] oooO0O0ArrOooO0Oo = C0801Nd.OooO0Oo(string);
            C0801Nd.OooO0O0[] oooO0O0ArrOooO0Oo2 = C0801Nd.OooO0Oo(string2);
            if (oooO0O0ArrOooO0Oo == null && oooO0O0ArrOooO0Oo2 == null) {
                return null;
            }
            if (oooO0O0ArrOooO0Oo == null) {
                if (oooO0O0ArrOooO0Oo2 != null) {
                    return PropertyValuesHolder.ofObject(str, new OooO00o(), oooO0O0ArrOooO0Oo2);
                }
                return null;
            }
            OooO00o oooO00o = new OooO00o();
            if (oooO0O0ArrOooO0Oo2 == null) {
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, oooO00o, oooO0O0ArrOooO0Oo);
            } else {
                if (!C0801Nd.OooO0O0(oooO0O0ArrOooO0Oo, oooO0O0ArrOooO0Oo2)) {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, oooO00o, oooO0O0ArrOooO0Oo, oooO0O0ArrOooO0Oo2);
            }
            return propertyValuesHolderOfObject;
        }
        C2551o00oo0o0 c2551o00oo0o0OooO00o = i == 3 ? C2551o00oo0o0.OooO00o() : null;
        if (z3) {
            if (z) {
                float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                if (z2) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z) {
            if (i4 == 5) {
                color2 = (int) typedArray.getDimension(i2, 0.0f);
            } else {
                color2 = OooO(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
            }
            if (z2) {
                if (i5 == 5) {
                    color3 = (int) typedArray.getDimension(i3, 0.0f);
                } else {
                    color3 = OooO(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z2) {
            if (i5 == 5) {
                color = (int) typedArray.getDimension(i3, 0.0f);
            } else {
                color = OooO(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt == null || c2551o00oo0o0OooO00o == null) {
            return propertyValuesHolderOfInt;
        }
        propertyValuesHolderOfInt.setEvaluator(c2551o00oo0o0OooO00o);
        return propertyValuesHolderOfInt;
    }

    public static void OooO0o0(Object[] objArr, String str) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Keyframe keyframe = (Keyframe) objArr[i];
            StringBuilder sb = new StringBuilder();
            sb.append("Keyframe ");
            sb.append(i);
            sb.append(": fraction ");
            Object value = "null";
            sb.append(keyframe.getFraction() < 0.0f ? "null" : Float.valueOf(keyframe.getFraction()));
            sb.append(", , value : ");
            if (keyframe.hasValue()) {
                value = keyframe.getValue();
            }
            sb.append(value);
        }
    }

    public static int OooO0oO(TypedArray typedArray, int i, int i2) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        boolean z = typedValuePeekValue != null;
        int i3 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i2);
        boolean z2 = typedValuePeekValue2 != null;
        return ((z && OooO(i3)) || (z2 && OooO(z2 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
    }

    public static int OooO0oo(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.Oooooo);
        int i = 0;
        TypedValue typedValueOooOo00 = C1666gC.OooOo00(typedArrayOooOOoo, xmlPullParser, "value", 0);
        if (typedValueOooOo00 != null && OooO(typedValueOooOo00.type)) {
            i = 3;
        }
        typedArrayOooOOoo.recycle();
        return i;
    }

    public static Animator OooOO0(Context context, @InterfaceC2405o00OO000 int i) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i) : OooOO0O(context, context.getResources(), context.getTheme(), i);
    }

    public static Animator OooOO0O(Context context, Resources resources, Resources.Theme theme, @InterfaceC2405o00OO000 int i) throws Resources.NotFoundException {
        return OooOO0o(context, resources, theme, i, 1.0f);
    }

    public static Animator OooOO0o(Context context, Resources resources, Resources.Theme theme, @InterfaceC2405o00OO000 int i, float f) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                try {
                    animation = resources.getAnimation(i);
                    Animator animatorOooO00o = OooO00o(context, resources, theme, animation, f);
                    if (animation != null) {
                        animation.close();
                    }
                    return animatorOooO00o;
                } catch (IOException e) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                    notFoundException.initCause(e);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e2) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException2.initCause(e2);
                throw notFoundException2;
            }
        } catch (Throwable th) {
            if (animation != null) {
                animation.close();
            }
            throw th;
        }
    }

    public static Keyframe OooOOO(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Keyframe keyframeOfFloat;
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.Oooooo);
        float fOooOO0 = C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue typedValueOooOo00 = C1666gC.OooOo00(typedArrayOooOOoo, xmlPullParser, "value", 0);
        boolean z = typedValueOooOo00 != null;
        if (i == 4) {
            i = (z && OooO(typedValueOooOo00.type)) ? 3 : 0;
        }
        if (!z) {
            keyframeOfFloat = i == 0 ? Keyframe.ofFloat(fOooOO0) : Keyframe.ofInt(fOooOO0);
        } else if (i != 0) {
            keyframeOfFloat = (i == 1 || i == 3) ? Keyframe.ofInt(fOooOO0, C1666gC.OooOO0O(typedArrayOooOOoo, xmlPullParser, "value", 0, 0)) : null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(fOooOO0, C1666gC.OooOO0(typedArrayOooOOoo, xmlPullParser, "value", 0, 0.0f));
        }
        int iOooOO0o = C1666gC.OooOO0o(typedArrayOooOOoo, xmlPullParser, "interpolator", 1, 0);
        if (iOooOO0o > 0) {
            keyframeOfFloat.setInterpolator(C2401o00O0oo0.OooO0O0(context, iOooOO0o));
        }
        typedArrayOooOOoo.recycle();
        return keyframeOfFloat;
    }

    public static ValueAnimator OooOOO0(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.OoooO0);
        TypedArray typedArrayOooOOoo2 = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.o00O0O);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        OooOOo(valueAnimator, typedArrayOooOOoo, typedArrayOooOOoo2, f, xmlPullParser);
        int iOooOO0o = C1666gC.OooOO0o(typedArrayOooOOoo, xmlPullParser, "interpolator", 0, 0);
        if (iOooOO0o > 0) {
            valueAnimator.setInterpolator(C2401o00O0oo0.OooO0O0(context, iOooOO0o));
        }
        typedArrayOooOOoo.recycle();
        if (typedArrayOooOOoo2 != null) {
            typedArrayOooOOoo2.recycle();
        }
        return valueAnimator;
    }

    public static ObjectAnimator OooOOOO(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        OooOOO0(context, resources, theme, attributeSet, objectAnimator, f, xmlPullParser);
        return objectAnimator;
    }

    public static PropertyValuesHolder OooOOOo(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        int size;
        PropertyValuesHolder propertyValuesHolderOfKeyframe = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i == 4) {
                    i = OooO0oo(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe keyframeOooOOO = OooOOO(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i, xmlPullParser);
                if (keyframeOooOOO != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(keyframeOooOOO);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), OooO0OO(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, OooO0OO(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i2 = 0; i2 < size; i2++) {
                Keyframe keyframe3 = keyframeArr[i2];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i2 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i3 = size - 1;
                        if (i2 == i3) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i4 = i2;
                            for (int i5 = i2 + 1; i5 < i3 && keyframeArr[i5].getFraction() < 0.0f; i5++) {
                                i4 = i5;
                            }
                            OooO0Oo(keyframeArr, keyframeArr[i4 + 1].getFraction() - keyframeArr[i2 - 1].getFraction(), i2, i4);
                        }
                    }
                }
            }
            propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i == 3) {
                propertyValuesHolderOfKeyframe.setEvaluator(C2551o00oo0o0.OooO00o());
            }
        }
        return propertyValuesHolderOfKeyframe;
    }

    public static void OooOOo(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f, XmlPullParser xmlPullParser) {
        long jOooOO0O = C1666gC.OooOO0O(typedArray, xmlPullParser, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0O0, 1, 300);
        long jOooOO0O2 = C1666gC.OooOO0O(typedArray, xmlPullParser, "startOffset", 2, 0);
        int iOooOO0O = C1666gC.OooOO0O(typedArray, xmlPullParser, "valueType", 7, 4);
        if (C1666gC.OooOOo(xmlPullParser, "valueFrom") && C1666gC.OooOOo(xmlPullParser, "valueTo")) {
            if (iOooOO0O == 4) {
                iOooOO0O = OooO0oO(typedArray, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolderOooO0o = OooO0o(typedArray, iOooOO0O, 5, 6, "");
            if (propertyValuesHolderOooO0o != null) {
                valueAnimator.setValues(propertyValuesHolderOooO0o);
            }
        }
        valueAnimator.setDuration(jOooOO0O);
        valueAnimator.setStartDelay(jOooOO0O2);
        valueAnimator.setRepeatCount(C1666gC.OooOO0O(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(C1666gC.OooOO0O(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            OooOOoo(valueAnimator, typedArray2, iOooOO0O, f, xmlPullParser);
        }
    }

    public static PropertyValuesHolder[] OooOOo0(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType == 2 && xmlPullParser.getName().equals("propertyValuesHolder")) {
                TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.Ooooo0o);
                String strOooOOO0 = C1666gC.OooOOO0(typedArrayOooOOoo, xmlPullParser, "propertyName", 3);
                int iOooOO0O = C1666gC.OooOO0O(typedArrayOooOOoo, xmlPullParser, "valueType", 2, 4);
                PropertyValuesHolder propertyValuesHolderOooOOOo = OooOOOo(context, resources, theme, xmlPullParser, strOooOOO0, iOooOO0O);
                if (propertyValuesHolderOooOOOo == null) {
                    propertyValuesHolderOooOOOo = OooO0o(typedArrayOooOOoo, iOooOO0O, 0, 1, strOooOOO0);
                }
                if (propertyValuesHolderOooOOOo != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(propertyValuesHolderOooOOOo);
                }
                typedArrayOooOOoo.recycle();
            }
            xmlPullParser.next();
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i = 0; i < size; i++) {
                propertyValuesHolderArr[i] = (PropertyValuesHolder) arrayList.get(i);
            }
        }
        return propertyValuesHolderArr;
    }

    public static void OooOOoo(ValueAnimator valueAnimator, TypedArray typedArray, int i, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String strOooOOO0 = C1666gC.OooOOO0(typedArray, xmlPullParser, "pathData", 1);
        if (strOooOOO0 == null) {
            objectAnimator.setPropertyName(C1666gC.OooOOO0(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String strOooOOO1 = C1666gC.OooOOO0(typedArray, xmlPullParser, "propertyXName", 2);
        String strOooOOO2 = C1666gC.OooOOO0(typedArray, xmlPullParser, "propertyYName", 3);
        if (i != 2) {
        }
        if (strOooOOO1 != null || strOooOOO2 != null) {
            OooOo00(C0801Nd.OooO0o0(strOooOOO0), objectAnimator, f * 0.5f, strOooOOO1, strOooOOO2);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    public static void OooOo00(Path path, ObjectAnimator objectAnimator, float f, String str, String str2) {
        int i = 1;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f2 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float length = 0.0f;
        do {
            length += pathMeasure.getLength();
            arrayList.add(Float.valueOf(length));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int iMin = Math.min(100, ((int) (length / f)) + 1);
        float[] fArr = new float[iMin];
        float[] fArr2 = new float[iMin];
        float[] fArr3 = new float[2];
        float f3 = length / (iMin - 1);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= iMin) {
                break;
            }
            pathMeasure2.getPosTan(f2 - ((Float) arrayList.get(i3)).floatValue(), fArr3, null);
            fArr[i2] = fArr3[0];
            fArr2[i2] = fArr3[1];
            f2 += f3;
            int i4 = i3 + 1;
            if (i4 < arrayList.size() && f2 > ((Float) arrayList.get(i4)).floatValue()) {
                pathMeasure2.nextContour();
                i3 = i4;
            }
            i = 1;
            i2++;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (propertyValuesHolderOfFloat == null) {
            PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[i];
            propertyValuesHolderArr[0] = propertyValuesHolderOfFloat2;
            objectAnimator.setValues(propertyValuesHolderArr);
        } else if (propertyValuesHolderOfFloat2 == null) {
            PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[i];
            propertyValuesHolderArr2[0] = propertyValuesHolderOfFloat;
            objectAnimator.setValues(propertyValuesHolderArr2);
        } else {
            PropertyValuesHolder[] propertyValuesHolderArr3 = new PropertyValuesHolder[2];
            propertyValuesHolderArr3[0] = propertyValuesHolderOfFloat;
            propertyValuesHolderArr3[i] = propertyValuesHolderOfFloat2;
            objectAnimator.setValues(propertyValuesHolderArr3);
        }
    }
}
