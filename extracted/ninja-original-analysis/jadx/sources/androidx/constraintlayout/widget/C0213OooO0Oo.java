package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import com.ninja.engine.AbstractC3297oO0OO00o;
import com.ninja.engine.C5002q7;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0213OooO0Oo {
    public static final boolean OooO = false;
    public static final String OooO0oo = "ConstraintLayoutStates";
    public final ConstraintLayout OooO00o;
    public OooO0o OooO0O0;
    public int OooO0OO = -1;
    public int OooO0Oo = -1;
    public SparseArray<OooO00o> OooO0o0 = new SparseArray<>();
    public SparseArray<OooO0o> OooO0o = new SparseArray<>();
    public AbstractC3297oO0OO00o OooO0oO = null;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0Oo$OooO00o */
    public static class OooO00o {
        public int OooO00o;
        public ArrayList<OooO0O0> OooO0O0 = new ArrayList<>();
        public int OooO0OO;
        public OooO0o OooO0Oo;

        public OooO00o(Context context, XmlPullParser xmlPullParser) {
            this.OooO0OO = -1;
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
                        OooO0o oooO0o = new OooO0o();
                        this.OooO0Oo = oooO0o;
                        oooO0o.Oooo00O(context, this.OooO0OO);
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

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0Oo$OooO0O0 */
    public static class OooO0O0 {
        public int OooO00o;
        public float OooO0O0;
        public float OooO0OO;
        public float OooO0Oo;
        public int OooO0o;
        public float OooO0o0;
        public OooO0o OooO0oO;

        public OooO0O0(Context context, XmlPullParser xmlPullParser) {
            this.OooO0O0 = Float.NaN;
            this.OooO0OO = Float.NaN;
            this.OooO0Oo = Float.NaN;
            this.OooO0o0 = Float.NaN;
            this.OooO0o = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), OooOO0O.OooO0OO.oO0000o0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.oO0000o) {
                    this.OooO0o = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO0o);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.OooO0o);
                    context.getResources().getResourceName(this.OooO0o);
                    if ("layout".equals(resourceTypeName)) {
                        OooO0o oooO0o = new OooO0o();
                        this.OooO0oO = oooO0o;
                        oooO0o.Oooo00O(context, this.OooO0o);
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

    public C0213OooO0Oo(Context context, ConstraintLayout constraintLayout, int i) {
        this.OooO00o = constraintLayout;
        OooO00o(context, i);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void OooO00o(Context context, int i) {
        StringBuilder sb;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            int eventType = xml.getEventType();
            OooO00o oooO00o = null;
            while (true) {
                byte b = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (!name.equals("ConstraintSet")) {
                                b = -1;
                            } else {
                                b = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b = -1;
                            } else {
                                b = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals(C5002q7.Oooo0OO)) {
                                b = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b = -1;
                            } else {
                                b = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b = -1;
                            } else {
                                b = 3;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 2) {
                        OooO00o oooO00o2 = new OooO00o(context, xml);
                        this.OooO0o0.put(oooO00o2.OooO00o, oooO00o2);
                        oooO00o = oooO00o2;
                    } else if (b == 3) {
                        OooO0O0 oooO0O0 = new OooO0O0(context, xml);
                        if (oooO00o != null) {
                            oooO00o.OooO00o(oooO0O0);
                        }
                    } else if (b == 4) {
                        OooO0OO(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException unused) {
            sb = new StringBuilder();
            sb.append("Error parsing resource: ");
            sb.append(i);
        } catch (XmlPullParserException unused2) {
            sb = new StringBuilder();
            sb.append("Error parsing resource: ");
            sb.append(i);
        }
    }

    public boolean OooO0O0(int i, float f, float f2) {
        int i2 = this.OooO0OO;
        if (i2 != i) {
            return true;
        }
        OooO00o oooO00oValueAt = i == -1 ? this.OooO0o0.valueAt(0) : this.OooO0o0.get(i2);
        int i3 = this.OooO0Oo;
        return (i3 == -1 || !oooO00oValueAt.OooO0O0.get(i3).OooO00o(f, f2)) && this.OooO0Oo != oooO00oValueAt.OooO0O0(f, f2);
    }

    public final void OooO0OO(Context context, XmlPullParser xmlPullParser) {
        OooO0o oooO0o = new OooO0o();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                oooO0o.o0OO00O(context, xmlPullParser);
                this.OooO0o.put(identifier, oooO0o);
                return;
            }
        }
    }

    public void OooO0Oo(AbstractC3297oO0OO00o abstractC3297oO0OO00o) {
        this.OooO0oO = abstractC3297oO0OO00o;
    }

    public void OooO0o0(int i, float f, float f2) {
        int iOooO0O0;
        int i2 = this.OooO0OO;
        if (i2 == i) {
            OooO00o oooO00oValueAt = i == -1 ? this.OooO0o0.valueAt(0) : this.OooO0o0.get(i2);
            int i3 = this.OooO0Oo;
            if ((i3 == -1 || !oooO00oValueAt.OooO0O0.get(i3).OooO00o(f, f2)) && this.OooO0Oo != (iOooO0O0 = oooO00oValueAt.OooO0O0(f, f2))) {
                OooO0o oooO0o = iOooO0O0 == -1 ? this.OooO0O0 : oooO00oValueAt.OooO0O0.get(iOooO0O0).OooO0oO;
                int i4 = iOooO0O0 == -1 ? oooO00oValueAt.OooO0OO : oooO00oValueAt.OooO0O0.get(iOooO0O0).OooO0o;
                if (oooO0o == null) {
                    return;
                }
                this.OooO0Oo = iOooO0O0;
                AbstractC3297oO0OO00o abstractC3297oO0OO00o = this.OooO0oO;
                if (abstractC3297oO0OO00o != null) {
                    abstractC3297oO0OO00o.OooO0O0(-1, i4);
                }
                oooO0o.OooOOo(this.OooO00o);
                AbstractC3297oO0OO00o abstractC3297oO0OO00o2 = this.OooO0oO;
                if (abstractC3297oO0OO00o2 != null) {
                    abstractC3297oO0OO00o2.OooO00o(-1, i4);
                    return;
                }
                return;
            }
            return;
        }
        this.OooO0OO = i;
        OooO00o oooO00o = this.OooO0o0.get(i);
        int iOooO0O1 = oooO00o.OooO0O0(f, f2);
        OooO0o oooO0o2 = iOooO0O1 == -1 ? oooO00o.OooO0Oo : oooO00o.OooO0O0.get(iOooO0O1).OooO0oO;
        int i5 = iOooO0O1 == -1 ? oooO00o.OooO0OO : oooO00o.OooO0O0.get(iOooO0O1).OooO0o;
        if (oooO0o2 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("NO Constraint set found ! id=");
            sb.append(i);
            sb.append(", dim =");
            sb.append(f);
            sb.append(", ");
            sb.append(f2);
            return;
        }
        this.OooO0Oo = iOooO0O1;
        AbstractC3297oO0OO00o abstractC3297oO0OO00o3 = this.OooO0oO;
        if (abstractC3297oO0OO00o3 != null) {
            abstractC3297oO0OO00o3.OooO0O0(i, i5);
        }
        oooO0o2.OooOOo(this.OooO00o);
        AbstractC3297oO0OO00o abstractC3297oO0OO00o4 = this.OooO0oO;
        if (abstractC3297oO0OO00o4 != null) {
            abstractC3297oO0OO00o4.OooO00o(i, i5);
        }
    }
}
