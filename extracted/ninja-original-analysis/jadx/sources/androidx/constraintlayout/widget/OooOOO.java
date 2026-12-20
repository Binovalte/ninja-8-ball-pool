package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import com.ninja.engine.AbstractC3297oO0OO00o;
import com.ninja.engine.C5002q7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class OooOOO {
    public static final String OooO0o = "ConstraintLayoutStates";
    public static final boolean OooO0oO = false;
    public int OooO00o = -1;
    public int OooO0O0 = -1;
    public int OooO0OO = -1;
    public SparseArray<OooO00o> OooO0Oo = new SparseArray<>();
    public AbstractC3297oO0OO00o OooO0o0 = null;

    public static class OooO00o {
        public int OooO00o;
        public ArrayList<OooO0O0> OooO0O0 = new ArrayList<>();
        public int OooO0OO;
        public boolean OooO0Oo;

        public OooO00o(Context context, XmlPullParser xmlPullParser) {
            this.OooO0OO = -1;
            this.OooO0Oo = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), OooOO0O.OooO0OO.o0ooO0Oo);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o0ooO0o0) {
                    this.OooO00o = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO00o);
                } else if (index == OooOO0O.OooO0OO.o0ooO0o) {
                    this.OooO0OO = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO0OO);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.OooO0OO);
                    context.getResources().getResourceName(this.OooO0OO);
                    if ("layout".equals(resourceTypeName)) {
                        this.OooO0Oo = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void OooO00o(OooO0O0 oooO0O0) {
            this.OooO0O0.add(oooO0O0);
        }

        public int OooO0O0(float f, float f2) {
            for (int i = 0; i < this.OooO0O0.size(); i++) {
                if (this.OooO0O0.get(i).OooO00o(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    public static class OooO0O0 {
        public int OooO00o;
        public float OooO0O0;
        public float OooO0OO;
        public float OooO0Oo;
        public int OooO0o;
        public float OooO0o0;
        public boolean OooO0oO;

        public OooO0O0(Context context, XmlPullParser xmlPullParser) {
            this.OooO0O0 = Float.NaN;
            this.OooO0OO = Float.NaN;
            this.OooO0Oo = Float.NaN;
            this.OooO0o0 = Float.NaN;
            this.OooO0o = -1;
            this.OooO0oO = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), OooOO0O.OooO0OO.oO0000o0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.oO0000o) {
                    this.OooO0o = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO0o);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.OooO0o);
                    context.getResources().getResourceName(this.OooO0o);
                    if ("layout".equals(resourceTypeName)) {
                        this.OooO0oO = true;
                    }
                } else if (index == OooOO0O.OooO0OO.oO0000oO) {
                    this.OooO0o0 = typedArrayObtainStyledAttributes.getDimension(index, this.OooO0o0);
                } else if (index == OooOO0O.OooO0OO.oO0000oo) {
                    this.OooO0OO = typedArrayObtainStyledAttributes.getDimension(index, this.OooO0OO);
                } else if (index == OooOO0O.OooO0OO.oO000) {
                    this.OooO0Oo = typedArrayObtainStyledAttributes.getDimension(index, this.OooO0Oo);
                } else if (index == OooOO0O.OooO0OO.oO000O0) {
                    this.OooO0O0 = typedArrayObtainStyledAttributes.getDimension(index, this.OooO0O0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public boolean OooO00o(float f, float f2) {
            if (!Float.isNaN(this.OooO0O0) && f < this.OooO0O0) {
                return false;
            }
            if (!Float.isNaN(this.OooO0OO) && f2 < this.OooO0OO) {
                return false;
            }
            if (Float.isNaN(this.OooO0Oo) || f <= this.OooO0Oo) {
                return Float.isNaN(this.OooO0o0) || f2 <= this.OooO0o0;
            }
            return false;
        }
    }

    public OooOOO(Context context, XmlPullParser xmlPullParser) {
        OooO0O0(context, xmlPullParser);
    }

    public int OooO00o(int i, int i2, float f, float f2) {
        OooO00o oooO00o = this.OooO0Oo.get(i2);
        if (oooO00o == null) {
            return i2;
        }
        if (f == -1.0f || f2 == -1.0f) {
            if (oooO00o.OooO0OO == i) {
                return i;
            }
            Iterator<OooO0O0> it = oooO00o.OooO0O0.iterator();
            while (it.hasNext()) {
                if (i == it.next().OooO0o) {
                    return i;
                }
            }
            return oooO00o.OooO0OO;
        }
        OooO0O0 oooO0O0 = null;
        for (OooO0O0 oooO0O1 : oooO00o.OooO0O0) {
            if (oooO0O1.OooO00o(f, f2)) {
                if (i == oooO0O1.OooO0o) {
                    return i;
                }
                oooO0O0 = oooO0O1;
            }
        }
        return oooO0O0 != null ? oooO0O0.OooO0o : oooO00o.OooO0OO;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void OooO0O0(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), OooOO0O.OooO0OO.o0ooO0oO);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == OooOO0O.OooO0OO.o0ooO0oo) {
                this.OooO00o = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO00o);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            OooO00o oooO00o = null;
            while (true) {
                byte b = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals(C5002q7.Oooo0OO)) {
                                b = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b = 3;
                            } else {
                                b = -1;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 2) {
                        oooO00o = new OooO00o(context, xmlPullParser);
                        this.OooO0Oo.put(oooO00o.OooO00o, oooO00o);
                    } else if (b == 3) {
                        OooO0O0 oooO0O0 = new OooO0O0(context, xmlPullParser);
                        if (oooO00o != null) {
                            oooO00o.OooO00o(oooO0O0);
                        }
                    }
                } else if (eventType == 3 && C5002q7.Oooo0OO.equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public boolean OooO0OO(int i, float f, float f2) {
        int i2 = this.OooO0O0;
        if (i2 != i) {
            return true;
        }
        OooO00o oooO00oValueAt = i == -1 ? this.OooO0Oo.valueAt(0) : this.OooO0Oo.get(i2);
        int i3 = this.OooO0OO;
        return (i3 == -1 || !oooO00oValueAt.OooO0O0.get(i3).OooO00o(f, f2)) && this.OooO0OO != oooO00oValueAt.OooO0O0(f, f2);
    }

    public void OooO0Oo(AbstractC3297oO0OO00o abstractC3297oO0OO00o) {
        this.OooO0o0 = abstractC3297oO0OO00o;
    }

    public int OooO0o(int i, int i2, float f, float f2) {
        int iOooO0O0;
        if (i != i2) {
            OooO00o oooO00o = this.OooO0Oo.get(i2);
            if (oooO00o == null) {
                return -1;
            }
            int iOooO0O1 = oooO00o.OooO0O0(f, f2);
            return iOooO0O1 == -1 ? oooO00o.OooO0OO : oooO00o.OooO0O0.get(iOooO0O1).OooO0o;
        }
        OooO00o oooO00oValueAt = i2 == -1 ? this.OooO0Oo.valueAt(0) : this.OooO0Oo.get(this.OooO0O0);
        if (oooO00oValueAt == null) {
            return -1;
        }
        if ((this.OooO0OO == -1 || !oooO00oValueAt.OooO0O0.get(i).OooO00o(f, f2)) && i != (iOooO0O0 = oooO00oValueAt.OooO0O0(f, f2))) {
            return iOooO0O0 == -1 ? oooO00oValueAt.OooO0OO : oooO00oValueAt.OooO0O0.get(iOooO0O0).OooO0o;
        }
        return i;
    }

    public int OooO0o0(int i, int i2, int i3) {
        return OooO0o(-1, i, i2, i3);
    }
}
