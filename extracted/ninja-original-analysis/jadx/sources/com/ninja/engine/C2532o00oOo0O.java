package com.ninja.engine;

import android.content.Context;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: renamed from: com.ninja.engine.o00oOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C2532o00oOo0O {
    public static final String OooO00o = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
    public static final String OooO0O0 = "application_locales";
    public static final String OooO0OO = "locales";
    public static final String OooO0Oo = "AppLocalesStorageHelper";
    public static final Object OooO0o = new Object();
    public static final boolean OooO0o0 = false;

    public static void OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
        synchronized (OooO0o) {
            if (str.equals("")) {
                context.deleteFile(OooO00o);
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(OooO00o, 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument(InterfaceC4889ooooOoO.OooO00o, Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, OooO0OO);
                    xmlSerializerNewSerializer.attribute(null, OooO0O0, str);
                    xmlSerializerNewSerializer.endTag(null, OooO0OO);
                    xmlSerializerNewSerializer.endDocument();
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (Exception unused2) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused4) {
                String.format("Storing App Locales : FileNotFoundException: Cannot open file %s for writing ", OooO00o);
            }
        }
    }

    @InterfaceC1485da
    public static String OooO0O0(@InterfaceC1485da Context context) {
        String attributeValue;
        synchronized (OooO0o) {
            attributeValue = "";
            try {
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput(OooO00o);
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, InterfaceC4889ooooOoO.OooO00o);
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals(OooO0OO)) {
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, OooO0O0);
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException | XmlPullParserException unused2) {
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    } catch (Throwable th) {
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                    if (attributeValue.isEmpty()) {
                        context.deleteFile(OooO00o);
                    }
                } catch (FileNotFoundException unused4) {
                    return "";
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return attributeValue;
    }
}
