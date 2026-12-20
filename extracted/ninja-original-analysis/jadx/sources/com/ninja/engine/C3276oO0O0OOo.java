package com.ninja.engine;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public final class C3276oO0O0OOo {

    /* JADX INFO: renamed from: com.ninja.engine.oO0O0OOo$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC1485da
        @InterfaceC3578oOOO0o0
        public static Drawable OooO00o(@InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
            return Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }

        @InterfaceC3578oOOO0o0
        public static int OooO0O0(@InterfaceC1485da TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0OO(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }
    }
}
