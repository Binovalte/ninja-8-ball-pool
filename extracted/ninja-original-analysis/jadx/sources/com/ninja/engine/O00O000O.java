package com.ninja.engine;

import android.util.AttributeSet;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class O00O000O {

    @InterfaceC1485da
    public final Deque<WeakReference<XmlPullParser>> OooO00o = new ArrayDeque();

    public static boolean OooO0O0(@InterfaceC0711Ka XmlPullParser xmlPullParser) {
        if (xmlPullParser == null) {
            return true;
        }
        try {
            return xmlPullParser.getEventType() == 3 || xmlPullParser.getEventType() == 1;
        } catch (XmlPullParserException unused) {
            return true;
        }
    }

    @InterfaceC0711Ka
    public static XmlPullParser OooO0OO(@InterfaceC1485da Deque<WeakReference<XmlPullParser>> deque) {
        while (!deque.isEmpty()) {
            XmlPullParser xmlPullParser = deque.peek().get();
            if (!OooO0O0(xmlPullParser)) {
                return xmlPullParser;
            }
            deque.pop();
        }
        return null;
    }

    public static boolean OooO0Oo(@InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC0711Ka XmlPullParser xmlPullParser2) {
        if (xmlPullParser2 == null || xmlPullParser == xmlPullParser2) {
            return false;
        }
        try {
            if (xmlPullParser2.getEventType() == 2) {
                return C5002q7.Oooo0o.equals(xmlPullParser2.getName());
            }
            return false;
        } catch (XmlPullParserException unused) {
            return false;
        }
    }

    public boolean OooO00o(@InterfaceC1485da AttributeSet attributeSet) {
        if (!(attributeSet instanceof XmlPullParser)) {
            return false;
        }
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        if (xmlPullParser.getDepth() != 1) {
            return false;
        }
        XmlPullParser xmlPullParserOooO0OO = OooO0OO(this.OooO00o);
        this.OooO00o.push(new WeakReference<>(xmlPullParser));
        return OooO0Oo(xmlPullParser, xmlPullParserOooO0OO);
    }
}
