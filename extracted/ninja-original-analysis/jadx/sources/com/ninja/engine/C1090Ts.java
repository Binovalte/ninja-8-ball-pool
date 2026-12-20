package com.ninja.engine;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.Ts, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1090Ts {
    public static final String OooO00o = "ShortcutXmlParser";
    public static final String OooO0O0 = "android.app.shortcuts";
    public static final String OooO0OO = "shortcut";
    public static final String OooO0Oo = "shortcutId";
    public static final Object OooO0o = new Object();
    public static volatile ArrayList<String> OooO0o0;

    public static String OooO00o(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        return attributeValue == null ? xmlPullParser.getAttributeValue(null, str) : attributeValue;
    }

    @InterfaceC1485da
    @InterfaceC1612fK
    public static List<String> OooO0O0(@InterfaceC1485da Context context) {
        if (OooO0o0 == null) {
            synchronized (OooO0o) {
                try {
                    if (OooO0o0 == null) {
                        OooO0o0 = new ArrayList<>();
                        OooO0o0.addAll(OooO0o0(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooO0o0;
    }

    @InterfaceC1485da
    public static XmlResourceParser OooO0OO(Context context, ActivityInfo activityInfo) {
        XmlResourceParser xmlResourceParserLoadXmlMetaData = activityInfo.loadXmlMetaData(context.getPackageManager(), OooO0O0);
        if (xmlResourceParserLoadXmlMetaData != null) {
            return xmlResourceParserLoadXmlMetaData;
        }
        throw new IllegalArgumentException("Failed to open android.app.shortcuts meta-data resource of " + activityInfo.name);
    }

    @PH
    @InterfaceC1485da
    public static List<String> OooO0Oo(@InterfaceC1485da XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strOooO00o;
        ArrayList arrayList = new ArrayList(1);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= 0)) {
                break;
            }
            int depth = xmlPullParser.getDepth();
            String name = xmlPullParser.getName();
            if (next == 2 && depth == 2 && OooO0OO.equals(name) && (strOooO00o = OooO00o(xmlPullParser, OooO0Oo)) != null) {
                arrayList.add(strOooO00o);
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public static Set<String> OooO0o0(@InterfaceC1485da Context context) {
        HashSet hashSet = new HashSet();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 128);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() != 0) {
            try {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    Bundle bundle = activityInfo.metaData;
                    if (bundle != null && bundle.containsKey(OooO0O0)) {
                        XmlResourceParser xmlResourceParserOooO0OO = OooO0OO(context, activityInfo);
                        try {
                            hashSet.addAll(OooO0Oo(xmlResourceParserOooO0OO));
                            if (xmlResourceParserOooO0OO != null) {
                                xmlResourceParserOooO0OO.close();
                            }
                        } catch (Throwable th) {
                            if (xmlResourceParserOooO0OO != null) {
                                try {
                                    xmlResourceParserOooO0OO.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return hashSet;
    }
}
