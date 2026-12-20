package com.ninja.engine;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.oo00oO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C4167oo00oO0O {
    public static final int OooO00o = 400;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 0;
    public static final int OooO0Oo = 1;
    public static final int OooO0o = 500;
    public static final int OooO0o0 = -1;

    /* JADX INFO: renamed from: com.ninja.engine.oo00oO0O$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        public static int OooO00o(TypedArray typedArray, int i) {
            return typedArray.getType(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oO0O$OooO0O0 */
    public interface OooO0O0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oO0O$OooO0OO */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oO0O$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4168OooO0Oo implements OooO0O0 {

        @InterfaceC1485da
        public final C4169OooO0o0[] OooO00o;

        public C4168OooO0Oo(@InterfaceC1485da C4169OooO0o0[] c4169OooO0o0Arr) {
            this.OooO00o = c4169OooO0o0Arr;
        }

        @InterfaceC1485da
        public C4169OooO0o0[] OooO00o() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oO0O$OooO0o */
    public static final class OooO0o implements OooO0O0 {

        @InterfaceC1485da
        public final C4153oo00Ooo OooO00o;

        @InterfaceC0711Ka
        public final C4153oo00Ooo OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;

        @InterfaceC0711Ka
        public final String OooO0o0;

        public OooO0o(@InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, int i, int i2) {
            this(c4153oo00Ooo, null, i, i2, null);
        }

        @InterfaceC0711Ka
        public C4153oo00Ooo OooO00o() {
            return this.OooO0O0;
        }

        public int OooO0O0() {
            return this.OooO0Oo;
        }

        @InterfaceC1485da
        public C4153oo00Ooo OooO0OO() {
            return this.OooO00o;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @InterfaceC0711Ka
        public String OooO0Oo() {
            return this.OooO0o0;
        }

        public int OooO0o0() {
            return this.OooO0OO;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        public OooO0o(@InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, @InterfaceC0711Ka C4153oo00Ooo c4153oo00Ooo2, int i, int i2, @InterfaceC0711Ka String str) {
            this.OooO00o = c4153oo00Ooo;
            this.OooO0O0 = c4153oo00Ooo2;
            this.OooO0Oo = i;
            this.OooO0OO = i2;
            this.OooO0o0 = str;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oO0O$OooO0o0, reason: case insensitive filesystem */
    public static final class C4169OooO0o0 {

        @InterfaceC1485da
        public final String OooO00o;
        public final int OooO0O0;
        public final boolean OooO0OO;
        public final String OooO0Oo;
        public final int OooO0o;
        public final int OooO0o0;

        public C4169OooO0o0(@InterfaceC1485da String str, int i, boolean z, @InterfaceC0711Ka String str2, int i2, int i3) {
            this.OooO00o = str;
            this.OooO0O0 = i;
            this.OooO0OO = z;
            this.OooO0Oo = str2;
            this.OooO0o0 = i2;
            this.OooO0o = i3;
        }

        @InterfaceC1485da
        public String OooO00o() {
            return this.OooO00o;
        }

        public int OooO0O0() {
            return this.OooO0o;
        }

        public int OooO0OO() {
            return this.OooO0o0;
        }

        @InterfaceC0711Ka
        public String OooO0Oo() {
            return this.OooO0Oo;
        }

        public boolean OooO0o() {
            return this.OooO0OO;
        }

        public int OooO0o0() {
            return this.OooO0O0;
        }
    }

    public static int OooO00o(TypedArray typedArray, int i) {
        return OooO00o.OooO00o(typedArray, i);
    }

    @InterfaceC0711Ka
    public static OooO0O0 OooO0O0(@InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return OooO0Oo(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    @InterfaceC1485da
    public static List<List<byte[]>> OooO0OO(@InterfaceC1485da Resources resources, @InterfaceC2575o00oooo int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (OooO00o(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(OooO0oo(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(OooO0oo(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    @InterfaceC0711Ka
    public static OooO0O0 OooO0Oo(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return OooO0o0(xmlPullParser, resources);
        }
        OooO0oO(xmlPullParser);
        return null;
    }

    public static C4169OooO0o0 OooO0o(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C4024ok.OooOO0.OooOOoo);
        int i = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(C4024ok.OooOO0.OooOoo0) ? C4024ok.OooOO0.OooOoo0 : C4024ok.OooOO0.OooOo0, 400);
        boolean z = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(C4024ok.OooOO0.OooOoO) ? C4024ok.OooOO0.OooOoO : C4024ok.OooOO0.OooOo0O, 0);
        int i2 = typedArrayObtainAttributes.hasValue(C4024ok.OooOO0.OooOoo) ? C4024ok.OooOO0.OooOoo : C4024ok.OooOO0.OooOo0o;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(C4024ok.OooOO0.OooOoOO) ? C4024ok.OooOO0.OooOoOO : C4024ok.OooOO0.OooOo);
        int i3 = typedArrayObtainAttributes.getInt(i2, 0);
        int i4 = typedArrayObtainAttributes.hasValue(C4024ok.OooOO0.OooOoO0) ? C4024ok.OooOO0.OooOoO0 : C4024ok.OooOO0.OooOo00;
        int resourceId = typedArrayObtainAttributes.getResourceId(i4, 0);
        String string2 = typedArrayObtainAttributes.getString(i4);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            OooO0oO(xmlPullParser);
        }
        return new C4169OooO0o0(string2, i, z, string, i3, resourceId);
    }

    @InterfaceC0711Ka
    public static OooO0O0 OooO0o0(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C4024ok.OooOO0.OooOO0);
        String string = typedArrayObtainAttributes.getString(C4024ok.OooOO0.OooOO0O);
        String string2 = typedArrayObtainAttributes.getString(C4024ok.OooOO0.OooOOOo);
        String string3 = typedArrayObtainAttributes.getString(C4024ok.OooOO0.OooOOo0);
        String string4 = typedArrayObtainAttributes.getString(C4024ok.OooOO0.OooOOO0);
        int resourceId = typedArrayObtainAttributes.getResourceId(C4024ok.OooOO0.OooOO0o, 0);
        int integer = typedArrayObtainAttributes.getInteger(C4024ok.OooOO0.OooOOO, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(C4024ok.OooOO0.OooOOOO, 500);
        String string5 = typedArrayObtainAttributes.getString(C4024ok.OooOO0.OooOOo);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                OooO0oO(xmlPullParser);
            }
            List<List<byte[]>> listOooO0OO = OooO0OO(resources, resourceId);
            return new OooO0o(new C4153oo00Ooo(string, string2, string3, listOooO0OO), string4 != null ? new C4153oo00Ooo(string, string2, string4, listOooO0OO) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(OooO0o(xmlPullParser, resources));
                } else {
                    OooO0oO(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C4168OooO0Oo((C4169OooO0o0[]) arrayList.toArray(new C4169OooO0o0[0]));
    }

    public static void OooO0oO(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static List<byte[]> OooO0oo(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
