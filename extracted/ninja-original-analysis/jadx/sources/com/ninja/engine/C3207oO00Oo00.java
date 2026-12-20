package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.oO00Oo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class C3207oO00Oo00 {
    public static final String OooO0Oo = "ComplexColorCompat";
    public final Shader OooO00o;
    public final ColorStateList OooO0O0;
    public int OooO0OO;

    public C3207oO00Oo00(Shader shader, ColorStateList colorStateList, @InterfaceC3158oO0000O int i) {
        this.OooO00o = shader;
        this.OooO0O0 = colorStateList;
        this.OooO0OO = i;
    }

    @InterfaceC1485da
    public static C3207oO00Oo00 OooO00o(@InterfaceC1485da Resources resources, @InterfaceC4555ooOOOOoo int i, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.hashCode();
        if (name.equals("gradient")) {
            return OooO0Oo(C4364oo0oo000.OooO0OO(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return OooO0OO(C4551ooOOOOOo.OooO0O0(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    public static C3207oO00Oo00 OooO0O0(@InterfaceC3158oO0000O int i) {
        return new C3207oO00Oo00(null, null, i);
    }

    public static C3207oO00Oo00 OooO0OO(@InterfaceC1485da ColorStateList colorStateList) {
        return new C3207oO00Oo00(null, colorStateList, colorStateList.getDefaultColor());
    }

    public static C3207oO00Oo00 OooO0Oo(@InterfaceC1485da Shader shader) {
        return new C3207oO00Oo00(shader, null, 0);
    }

    @InterfaceC0711Ka
    public static C3207oO00Oo00 OooO0oO(@InterfaceC1485da Resources resources, @InterfaceC4555ooOOOOoo int i, @InterfaceC0711Ka Resources.Theme theme) {
        try {
            return OooO00o(resources, i, theme);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean OooO() {
        ColorStateList colorStateList;
        return this.OooO00o == null && (colorStateList = this.OooO0O0) != null && colorStateList.isStateful();
    }

    @InterfaceC0711Ka
    public Shader OooO0o() {
        return this.OooO00o;
    }

    @InterfaceC3158oO0000O
    public int OooO0o0() {
        return this.OooO0OO;
    }

    public boolean OooO0oo() {
        return this.OooO00o != null;
    }

    public boolean OooOO0(int[] iArr) {
        if (OooO()) {
            ColorStateList colorStateList = this.OooO0O0;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.OooO0OO) {
                this.OooO0OO = colorForState;
                return true;
            }
        }
        return false;
    }

    public void OooOO0O(@InterfaceC3158oO0000O int i) {
        this.OooO0OO = i;
    }

    public boolean OooOO0o() {
        return OooO0oo() || this.OooO0OO != 0;
    }
}
