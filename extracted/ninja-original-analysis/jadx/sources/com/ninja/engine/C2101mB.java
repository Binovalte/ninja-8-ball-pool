package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.mB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2101mB {
    public static final Class<?>[] OooO0O0 = {Context.class, AttributeSet.class};
    public static final C2569o00ooo0o<String, Constructor<?>> OooO0OO = new C2569o00ooo0o<>();
    public final Context OooO00o;

    public C2101mB(@InterfaceC1485da Context context) {
        this.OooO00o = context;
    }

    @InterfaceC1485da
    public static C2101mB OooO0Oo(@InterfaceC1485da Context context) {
        return new C2101mB(context);
    }

    public final Object OooO00o(AttributeSet attributeSet, Class<?> cls, String str) {
        Object objNewInstance;
        Class<? extends U> clsAsSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue == null) {
            throw new InflateException(str + " tag must have a 'class' attribute");
        }
        try {
            C2569o00ooo0o<String, Constructor<?>> c2569o00ooo0o = OooO0OO;
            synchronized (c2569o00ooo0o) {
                try {
                    Constructor<?> constructor = c2569o00ooo0o.get(attributeValue);
                    if (constructor == null && (clsAsSubclass = Class.forName(attributeValue, false, this.OooO00o.getClassLoader()).asSubclass(cls)) != 0) {
                        constructor = clsAsSubclass.getConstructor(OooO0O0);
                        constructor.setAccessible(true);
                        c2569o00ooo0o.put(attributeValue, constructor);
                    }
                    objNewInstance = constructor.newInstance(this.OooO00o, attributeSet);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return objNewInstance;
        } catch (Exception e) {
            throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e);
        }
    }

    @InterfaceC0711Ka
    public final VA OooO0O0(XmlPullParser xmlPullParser, AttributeSet attributeSet, VA va) throws XmlPullParserException, IOException {
        VA c5455xB;
        AbstractC0743Ld c0592Gf;
        int depth = xmlPullParser.getDepth();
        C5455xB c5455xB2 = va instanceof C5455xB ? (C5455xB) va : null;
        loop0: while (true) {
            c5455xB = null;
            while (true) {
                int next = xmlPullParser.next();
                if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                    break loop0;
                }
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if ("fade".equals(name)) {
                        c5455xB = new C3907oOoo00O0(this.OooO00o, attributeSet);
                    } else if ("changeBounds".equals(name)) {
                        c5455xB = new C2930o0o0OOoO(this.OooO00o, attributeSet);
                    } else if ("slide".equals(name)) {
                        c5455xB = new C0638Ht(this.OooO00o, attributeSet);
                    } else if ("explode".equals(name)) {
                        c5455xB = new C3883oOoOoO0o(this.OooO00o, attributeSet);
                    } else if ("changeImageTransform".equals(name)) {
                        c5455xB = new C2937o0o0Oo0(this.OooO00o, attributeSet);
                    } else if ("changeTransform".equals(name)) {
                        c5455xB = new C2941o0o0Oo0o(this.OooO00o, attributeSet);
                    } else if ("changeClipBounds".equals(name)) {
                        c5455xB = new C2935o0o0OOoo(this.OooO00o, attributeSet);
                    } else if (InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0o.equals(name)) {
                        c5455xB = new C2623o0O0O0O(this.OooO00o, attributeSet);
                    } else if ("changeScroll".equals(name)) {
                        c5455xB = new C2940o0o0Oo0O(this.OooO00o, attributeSet);
                    } else if ("transitionSet".equals(name)) {
                        c5455xB = new C5455xB(this.OooO00o, attributeSet);
                    } else if (C2388o00O0o00.OoooO0.equals(name)) {
                        c5455xB = (VA) OooO00o(attributeSet, VA.class, C2388o00O0o00.OoooO0);
                    } else if ("targets".equals(name)) {
                        OooO0o0(xmlPullParser, attributeSet, va);
                    } else {
                        if ("arcMotion".equals(name)) {
                            if (va == null) {
                                throw new RuntimeException("Invalid use of arcMotion element");
                            }
                            c0592Gf = new C2548o00oo0OO(this.OooO00o, attributeSet);
                        } else if ("pathMotion".equals(name)) {
                            if (va == null) {
                                throw new RuntimeException("Invalid use of pathMotion element");
                            }
                            c0592Gf = (AbstractC0743Ld) OooO00o(attributeSet, AbstractC0743Ld.class, "pathMotion");
                        } else {
                            if (!"patternPathMotion".equals(name)) {
                                throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                            }
                            if (va == null) {
                                throw new RuntimeException("Invalid use of patternPathMotion element");
                            }
                            c0592Gf = new C0592Gf(this.OooO00o, attributeSet);
                        }
                        va.o00000oo(c0592Gf);
                    }
                    if (c5455xB == null) {
                        continue;
                    } else {
                        if (!xmlPullParser.isEmptyElementTag()) {
                            OooO0O0(xmlPullParser, attributeSet, c5455xB);
                        }
                        if (c5455xB2 != null) {
                            break;
                        }
                        if (va != null) {
                            throw new InflateException("Could not add transition to another transition.");
                        }
                    }
                }
            }
            c5455xB2.o0000OO(c5455xB);
        }
        return c5455xB;
    }

    @InterfaceC0711Ka
    public final C5070rB OooO0OO(XmlPullParser xmlPullParser, AttributeSet attributeSet, @InterfaceC1485da ViewGroup viewGroup) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        C5070rB c5070rB = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("transitionManager")) {
                    c5070rB = new C5070rB();
                } else {
                    if (!name.equals(C2388o00O0o00.OoooO0) || c5070rB == null) {
                        throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                    }
                    OooO0oo(attributeSet, xmlPullParser, viewGroup, c5070rB);
                }
            }
        }
        return c5070rB;
    }

    @InterfaceC0711Ka
    public VA OooO0o(int i) {
        XmlResourceParser xml = this.OooO00o.getResources().getXml(i);
        try {
            try {
                VA vaOooO0O0 = OooO0O0(xml, Xml.asAttributeSet(xml), null);
                xml.close();
                return vaOooO0O0;
            } catch (IOException e) {
                throw new InflateException(xml.getPositionDescription() + ": " + e.getMessage(), e);
            } catch (XmlPullParserException e2) {
                throw new InflateException(e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    public final void OooO0o0(XmlPullParser xmlPullParser, AttributeSet attributeSet, @InterfaceC1485da VA va) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (!xmlPullParser.getName().equals("target")) {
                    throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                }
                TypedArray typedArrayObtainStyledAttributes = this.OooO00o.obtainStyledAttributes(attributeSet, C5501xw.OooO00o);
                int iOooOO0o = C1666gC.OooOO0o(typedArrayObtainStyledAttributes, xmlPullParser, "targetId", 1, 0);
                if (iOooOO0o != 0) {
                    va.OooO0o(iOooOO0o);
                } else {
                    int iOooOO0o2 = C1666gC.OooOO0o(typedArrayObtainStyledAttributes, xmlPullParser, "excludeId", 2, 0);
                    if (iOooOO0o2 != 0) {
                        va.Oooo0OO(iOooOO0o2, true);
                    } else {
                        String strOooOOO0 = C1666gC.OooOOO0(typedArrayObtainStyledAttributes, xmlPullParser, "targetName", 4);
                        if (strOooOOO0 != null) {
                            va.OooOO0(strOooOOO0);
                        } else {
                            String strOooOOO1 = C1666gC.OooOOO0(typedArrayObtainStyledAttributes, xmlPullParser, "excludeName", 5);
                            if (strOooOOO1 != null) {
                                va.Oooo0oO(strOooOOO1, true);
                            } else {
                                String strOooOOO2 = C1666gC.OooOOO0(typedArrayObtainStyledAttributes, xmlPullParser, "excludeClass", 3);
                                if (strOooOOO2 != null) {
                                    try {
                                        va.Oooo0o(Class.forName(strOooOOO2), true);
                                    } catch (ClassNotFoundException e) {
                                        typedArrayObtainStyledAttributes.recycle();
                                        throw new RuntimeException("Could not create " + strOooOOO2, e);
                                    }
                                } else {
                                    String strOooOOO3 = C1666gC.OooOOO0(typedArrayObtainStyledAttributes, xmlPullParser, "targetClass", 0);
                                    if (strOooOOO3 != null) {
                                        va.OooO(Class.forName(strOooOOO3));
                                    }
                                }
                            }
                        }
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    @InterfaceC0711Ka
    public C5070rB OooO0oO(int i, @InterfaceC1485da ViewGroup viewGroup) {
        XmlResourceParser xml = this.OooO00o.getResources().getXml(i);
        try {
            try {
                C5070rB c5070rBOooO0OO = OooO0OO(xml, Xml.asAttributeSet(xml), viewGroup);
                xml.close();
                return c5070rBOooO0OO;
            } catch (IOException e) {
                InflateException inflateException = new InflateException(xml.getPositionDescription() + ": " + e.getMessage());
                inflateException.initCause(e);
                throw inflateException;
            } catch (XmlPullParserException e2) {
                InflateException inflateException2 = new InflateException(e2.getMessage());
                inflateException2.initCause(e2);
                throw inflateException2;
            }
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    public final void OooO0oo(AttributeSet attributeSet, XmlPullParser xmlPullParser, @InterfaceC1485da ViewGroup viewGroup, C5070rB c5070rB) throws Resources.NotFoundException {
        VA vaOooO0o;
        TypedArray typedArrayObtainStyledAttributes = this.OooO00o.obtainStyledAttributes(attributeSet, C5501xw.OooO0O0);
        int iOooOO0o = C1666gC.OooOO0o(typedArrayObtainStyledAttributes, xmlPullParser, C2388o00O0o00.OoooO0, 2, -1);
        int iOooOO0o2 = C1666gC.OooOO0o(typedArrayObtainStyledAttributes, xmlPullParser, "fromScene", 0, -1);
        C5626zo c5626zoOooO0Oo = iOooOO0o2 < 0 ? null : C5626zo.OooO0Oo(viewGroup, iOooOO0o2, this.OooO00o);
        int iOooOO0o3 = C1666gC.OooOO0o(typedArrayObtainStyledAttributes, xmlPullParser, "toScene", 1, -1);
        C5626zo c5626zoOooO0Oo2 = iOooOO0o3 >= 0 ? C5626zo.OooO0Oo(viewGroup, iOooOO0o3, this.OooO00o) : null;
        if (iOooOO0o >= 0 && (vaOooO0o = OooO0o(iOooOO0o)) != null) {
            if (c5626zoOooO0Oo2 == null) {
                throw new RuntimeException("No toScene for transition ID " + iOooOO0o);
            }
            if (c5626zoOooO0Oo == null) {
                c5070rB.OooOOO(c5626zoOooO0Oo2, vaOooO0o);
            } else {
                c5070rB.OooOOO0(c5626zoOooO0Oo, c5626zoOooO0Oo2, vaOooO0o);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
