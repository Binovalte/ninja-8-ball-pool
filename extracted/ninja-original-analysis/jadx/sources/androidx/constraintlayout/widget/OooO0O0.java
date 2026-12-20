package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import com.ninja.engine.C1864jG;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class OooO0O0 {
    public static final String OooO = "TransitionLayout";
    public static final boolean OooOO0 = false;
    public boolean OooO00o;
    public String OooO0O0;
    public OooO00o OooO0OO;
    public int OooO0Oo;
    public String OooO0o;
    public float OooO0o0;
    public boolean OooO0oO;
    public int OooO0oo;

    public enum OooO00o {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public OooO0O0(OooO0O0 oooO0O0, Object obj) {
        this.OooO00o = false;
        this.OooO0O0 = oooO0O0.OooO0O0;
        this.OooO0OO = oooO0O0.OooO0OO;
        OooOo0o(obj);
    }

    public static int OooO0O0(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + 255;
    }

    public static HashMap<String, OooO0O0> OooO0Oo(HashMap<String, OooO0O0> map, View view) {
        StringBuilder sb;
        HashMap<String, OooO0O0> map2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String name : map.keySet()) {
            OooO0O0 oooO0O0 = map.get(name);
            try {
                map2.put(name, name.equals("BackgroundColor") ? new OooO0O0(oooO0O0, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())) : new OooO0O0(oooO0O0, cls.getMethod("getMap" + name, null).invoke(view, null)));
            } catch (IllegalAccessException unused) {
                sb = new StringBuilder();
                sb.append(" Custom Attribute \"");
                sb.append(name);
                sb.append("\" not found on ");
                name = cls.getName();
                sb.append(name);
            } catch (NoSuchMethodException unused2) {
                sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(name);
            } catch (InvocationTargetException unused3) {
                sb = new StringBuilder();
                sb.append(" Custom Attribute \"");
                sb.append(name);
                sb.append("\" not found on ");
                name = cls.getName();
                sb.append(name);
            }
        }
        return map2;
    }

    public static void OooOOo(View view, HashMap<String, OooO0O0> map) {
        StringBuilder sb;
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            OooO0O0 oooO0O0 = map.get(str);
            String str2 = oooO0O0.OooO00o ? str : "set" + str;
            try {
                switch (oooO0O0.OooO0OO) {
                    case INT_TYPE:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(oooO0O0.OooO0Oo));
                        break;
                    case FLOAT_TYPE:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(oooO0O0.OooO0o0));
                        break;
                    case COLOR_TYPE:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(oooO0O0.OooO0oo));
                        break;
                    case COLOR_DRAWABLE_TYPE:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(oooO0O0.OooO0oo);
                        method.invoke(view, colorDrawable);
                        break;
                    case STRING_TYPE:
                        cls.getMethod(str2, CharSequence.class).invoke(view, oooO0O0.OooO0o);
                        break;
                    case BOOLEAN_TYPE:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(oooO0O0.OooO0oO));
                        break;
                    case DIMENSION_TYPE:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(oooO0O0.OooO0o0));
                        break;
                    case REFERENCE_TYPE:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(oooO0O0.OooO0Oo));
                        break;
                }
            } catch (IllegalAccessException unused) {
                sb = new StringBuilder();
                sb.append(" Custom Attribute \"");
                sb.append(str);
                sb.append("\" not found on ");
                sb.append(cls.getName());
            } catch (NoSuchMethodException unused2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cls.getName());
                sb2.append(" must have a method ");
                sb2.append(str2);
            } catch (InvocationTargetException unused3) {
                sb = new StringBuilder();
                sb.append(" Custom Attribute \"");
                sb.append(str);
                sb.append("\" not found on ");
                sb.append(cls.getName());
            }
        }
    }

    public static void OooOOo0(Context context, XmlPullParser xmlPullParser, HashMap<String, OooO0O0> map) {
        OooO00o oooO00o;
        int resourceId;
        Object string;
        float dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), OooOO0O.OooO0OO.o0OO0oO0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string2 = null;
        Object objValueOf = null;
        OooO00o oooO00o2 = null;
        boolean z = false;
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == OooOO0O.OooO0OO.o0OO0oO) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                if (string2 != null && string2.length() > 0) {
                    string2 = Character.toUpperCase(string2.charAt(0)) + string2.substring(1);
                }
            } else if (index == OooOO0O.OooO0OO.o0OOO0) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                z = true;
            } else if (index == OooOO0O.OooO0OO.o0OO0oOO) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                oooO00o2 = OooO00o.BOOLEAN_TYPE;
            } else {
                if (index == OooOO0O.OooO0OO.o0OO0oOo) {
                    oooO00o = OooO00o.COLOR_TYPE;
                } else if (index == OooOO0O.OooO0OO.o0OOoooO) {
                    oooO00o = OooO00o.COLOR_DRAWABLE_TYPE;
                } else {
                    if (index == OooOO0O.OooO0OO.o0OO) {
                        oooO00o = OooO00o.DIMENSION_TYPE;
                        dimension = TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                    } else if (index == OooOO0O.OooO0OO.o0OO0oo0) {
                        oooO00o = OooO00o.DIMENSION_TYPE;
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                    } else if (index == OooOO0O.OooO0OO.o0OO0ooO) {
                        oooO00o = OooO00o.FLOAT_TYPE;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, Float.NaN);
                    } else {
                        if (index == OooOO0O.OooO0OO.o0OO0ooo) {
                            oooO00o = OooO00o.INT_TYPE;
                            resourceId = typedArrayObtainStyledAttributes.getInteger(index, -1);
                        } else if (index == OooOO0O.OooO0OO.o0OOO00o) {
                            oooO00o = OooO00o.STRING_TYPE;
                            string = typedArrayObtainStyledAttributes.getString(index);
                            Object obj = string;
                            oooO00o2 = oooO00o;
                            objValueOf = obj;
                        } else if (index == OooOO0O.OooO0OO.o0OOO00) {
                            oooO00o = OooO00o.REFERENCE_TYPE;
                            resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            if (resourceId == -1) {
                                resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                        }
                        string = Integer.valueOf(resourceId);
                        Object obj2 = string;
                        oooO00o2 = oooO00o;
                        objValueOf = obj2;
                    }
                    string = Float.valueOf(dimension);
                    Object obj3 = string;
                    oooO00o2 = oooO00o;
                    objValueOf = obj3;
                }
                resourceId = typedArrayObtainStyledAttributes.getColor(index, 0);
                string = Integer.valueOf(resourceId);
                Object obj4 = string;
                oooO00o2 = oooO00o;
                objValueOf = obj4;
            }
        }
        if (string2 != null && objValueOf != null) {
            map.put(string2, new OooO0O0(string2, oooO00o2, objValueOf, z));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public String OooO() {
        return this.OooO0o;
    }

    public void OooO00o(View view) {
        String str;
        StringBuilder sb;
        Class<?> cls = view.getClass();
        String str2 = this.OooO0O0;
        if (this.OooO00o) {
            str = str2;
        } else {
            str = "set" + str2;
        }
        try {
            switch (this.OooO0OO) {
                case INT_TYPE:
                case REFERENCE_TYPE:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf(this.OooO0Oo));
                    break;
                case FLOAT_TYPE:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(this.OooO0o0));
                    break;
                case COLOR_TYPE:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf(this.OooO0oo));
                    break;
                case COLOR_DRAWABLE_TYPE:
                    Method method = cls.getMethod(str, Drawable.class);
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(this.OooO0oo);
                    method.invoke(view, colorDrawable);
                    break;
                case STRING_TYPE:
                    cls.getMethod(str, CharSequence.class).invoke(view, this.OooO0o);
                    break;
                case BOOLEAN_TYPE:
                    cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(this.OooO0oO));
                    break;
                case DIMENSION_TYPE:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(this.OooO0o0));
                    break;
                default:
                    break;
            }
        } catch (IllegalAccessException unused) {
            sb = new StringBuilder();
            sb.append(" Custom Attribute \"");
            sb.append(str2);
            sb.append("\" not found on ");
            sb.append(cls.getName());
        } catch (NoSuchMethodException unused2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" must have a method ");
            sb2.append(str);
        } catch (InvocationTargetException unused3) {
            sb = new StringBuilder();
            sb.append(" Custom Attribute \"");
            sb.append(str2);
            sb.append("\" not found on ");
            sb.append(cls.getName());
        }
    }

    public boolean OooO0OO(OooO0O0 oooO0O0) {
        OooO00o oooO00o;
        if (oooO0O0 == null || (oooO00o = this.OooO0OO) != oooO0O0.OooO0OO) {
            return false;
        }
        switch (oooO00o) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                return this.OooO0Oo == oooO0O0.OooO0Oo;
            case FLOAT_TYPE:
                return this.OooO0o0 == oooO0O0.OooO0o0;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                return this.OooO0oo == oooO0O0.OooO0oo;
            case STRING_TYPE:
                return this.OooO0Oo == oooO0O0.OooO0Oo;
            case BOOLEAN_TYPE:
                return this.OooO0oO == oooO0O0.OooO0oO;
            case DIMENSION_TYPE:
                return this.OooO0o0 == oooO0O0.OooO0o0;
            default:
                return false;
        }
    }

    public float OooO0o() {
        return this.OooO0o0;
    }

    public int OooO0o0() {
        return this.OooO0oo;
    }

    public int OooO0oO() {
        return this.OooO0Oo;
    }

    public String OooO0oo() {
        return this.OooO0O0;
    }

    public OooO00o OooOO0() {
        return this.OooO0OO;
    }

    public float OooOO0O() {
        switch (this.OooO0OO) {
            case INT_TYPE:
                return this.OooO0Oo;
            case FLOAT_TYPE:
            case DIMENSION_TYPE:
                return this.OooO0o0;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case STRING_TYPE:
                throw new RuntimeException("Cannot interpolate String");
            case BOOLEAN_TYPE:
                return this.OooO0oO ? 1.0f : 0.0f;
            default:
                return Float.NaN;
        }
    }

    public void OooOO0o(float[] fArr) {
        switch (this.OooO0OO) {
            case INT_TYPE:
                fArr[0] = this.OooO0Oo;
                return;
            case FLOAT_TYPE:
                fArr[0] = this.OooO0o0;
                return;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int i = this.OooO0oo;
                int i2 = (i >> 24) & 255;
                float fPow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i2 / 255.0f;
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                fArr[0] = this.OooO0oO ? 1.0f : 0.0f;
                return;
            case DIMENSION_TYPE:
                fArr[0] = this.OooO0o0;
                return;
            default:
                return;
        }
    }

    public boolean OooOOO() {
        int iOrdinal = this.OooO0OO.ordinal();
        return (iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 7) ? false : true;
    }

    public boolean OooOOO0() {
        return this.OooO0oO;
    }

    public boolean OooOOOO() {
        return this.OooO00o;
    }

    public int OooOOOo() {
        int iOrdinal = this.OooO0OO.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }

    public void OooOOoo(int i) {
        this.OooO0oo = i;
    }

    public void OooOo(float[] fArr) {
        float f;
        switch (this.OooO0OO) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.OooO0Oo = (int) fArr[0];
                return;
            case FLOAT_TYPE:
                f = fArr[0];
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int iHSVToColor = Color.HSVToColor(fArr);
                this.OooO0oo = iHSVToColor;
                this.OooO0oo = (OooO0O0((int) (fArr[3] * 255.0f)) << 24) | (iHSVToColor & C1864jG.OooOo);
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                this.OooO0oO = ((double) fArr[0]) > 0.5d;
                return;
            case DIMENSION_TYPE:
                f = fArr[0];
                break;
            default:
                return;
        }
        this.OooO0o0 = f;
    }

    public void OooOo0(int i) {
        this.OooO0Oo = i;
    }

    public void OooOo00(float f) {
        this.OooO0o0 = f;
    }

    public void OooOo0O(String str) {
        this.OooO0o = str;
    }

    public void OooOo0o(Object obj) {
        switch (this.OooO0OO) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.OooO0Oo = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
            case DIMENSION_TYPE:
                this.OooO0o0 = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.OooO0oo = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.OooO0o = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.OooO0oO = ((Boolean) obj).booleanValue();
                break;
        }
    }

    public OooO0O0(String str, OooO00o oooO00o) {
        this.OooO00o = false;
        this.OooO0O0 = str;
        this.OooO0OO = oooO00o;
    }

    public OooO0O0(String str, OooO00o oooO00o, Object obj, boolean z) {
        this.OooO0O0 = str;
        this.OooO0OO = oooO00o;
        this.OooO00o = z;
        OooOo0o(obj);
    }
}
