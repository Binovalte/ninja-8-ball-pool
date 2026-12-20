package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.kv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2016kv extends C3604oOOOOoOO {
    public static final String Oooo0O0 = "StateListDrawableCompat";
    public static final boolean Oooo0OO = false;
    public boolean Oooo0;
    public OooO00o Oooo00o;

    /* JADX INFO: renamed from: com.ninja.engine.kv$OooO00o */
    public static class OooO00o extends C3604oOOOOoOO.AbstractC3605OooO0Oo {
        public int[][] Oooo0O0;

        public OooO00o(OooO00o oooO00o, C2016kv c2016kv, Resources resources) {
            super(oooO00o, c2016kv, resources);
            if (oooO00o != null) {
                this.Oooo0O0 = oooO00o.Oooo0O0;
            } else {
                this.Oooo0O0 = new int[OooO0oO()][];
            }
        }

        @Override // com.ninja.engine.C3604oOOOOoOO.AbstractC3605OooO0Oo
        public void OooOOo(int i, int i2) {
            super.OooOOo(i, i2);
            int[][] iArr = new int[i2][];
            System.arraycopy(this.Oooo0O0, 0, iArr, 0, i);
            this.Oooo0O0 = iArr;
        }

        @Override // com.ninja.engine.C3604oOOOOoOO.AbstractC3605OooO0Oo
        public void OooOo0O() {
            int[][] iArr = this.Oooo0O0;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.Oooo0O0[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.Oooo0O0 = iArr2;
        }

        public int OooOooO(int[] iArr, Drawable drawable) {
            int iOooO00o = OooO00o(drawable);
            this.Oooo0O0[iOooO00o] = iArr;
            return iOooO00o;
        }

        public int OooOooo(int[] iArr) {
            int[][] iArr2 = this.Oooo0O0;
            int iOooO = OooO();
            for (int i = 0; i < iOooO; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable() {
            return new C2016kv(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable(Resources resources) {
            return new C2016kv(this, resources);
        }
    }

    public C2016kv() {
        this(null, null);
    }

    private void OooOo(TypedArray typedArray) {
        OooO00o oooO00o = this.Oooo00o;
        oooO00o.OooO0Oo |= C3276oO0O0OOo.OooO00o.OooO0O0(typedArray);
        oooO00o.OooO = typedArray.getBoolean(C0721Kj.OooO0O0.OooOOoo, oooO00o.OooO);
        oooO00o.OooOO0o = typedArray.getBoolean(C0721Kj.OooO0O0.OooOo00, oooO00o.OooOO0o);
        oooO00o.OooOoOO = typedArray.getInt(C0721Kj.OooO0O0.OooOo0, oooO00o.OooOoOO);
        oooO00o.OooOoo0 = typedArray.getInt(C0721Kj.OooO0O0.OooOo0O, oooO00o.OooOoo0);
        oooO00o.OooOo = typedArray.getBoolean(C0721Kj.OooO0O0.OooOOo0, oooO00o.OooOo);
    }

    private void OooOo0o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        OooO00o oooO00o = this.Oooo00o;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next2 == 3) {
                return;
            }
            if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C0721Kj.OooO0O0.OooOo0o);
                int resourceId = typedArrayOooOOoo.getResourceId(C0721Kj.OooO0O0.OooOo, -1);
                Drawable drawableOooOO0 = resourceId > 0 ? C0628Hm.OooO0oo().OooOO0(context, resourceId) : null;
                typedArrayOooOOoo.recycle();
                int[] iArrOooOOOo = OooOOOo(attributeSet);
                if (drawableOooOO0 == null) {
                    do {
                        next = xmlPullParser.next();
                    } while (next == 4);
                    if (next != 2) {
                        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + C2388o00O0o00.o000oOoO);
                    }
                    drawableOooOO0 = C3276oO0O0OOo.OooO00o.OooO00o(resources, xmlPullParser, attributeSet, theme);
                }
                oooO00o.OooOooO(iArrOooOOOo, drawableOooOO0);
            }
        }
    }

    @Override // com.ninja.engine.C3604oOOOOoOO
    public void OooO(@InterfaceC1485da C3604oOOOOoOO.AbstractC3605OooO0Oo abstractC3605OooO0Oo) {
        super.OooO(abstractC3605OooO0Oo);
        if (abstractC3605OooO0Oo instanceof OooO00o) {
            this.Oooo00o = (OooO00o) abstractC3605OooO0Oo;
        }
    }

    @Override // com.ninja.engine.C3604oOOOOoOO
    public void OooO0O0() {
        super.OooO0O0();
        this.Oooo0 = false;
    }

    public void OooOOO(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.Oooo00o.OooOooO(iArr, drawable);
            onStateChange(getState());
        }
    }

    @Override // com.ninja.engine.C3604oOOOOoOO
    public OooO00o OooOOOO() {
        return new OooO00o(this.Oooo00o, this, null);
    }

    public int[] OooOOOo(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i3 = i + 1;
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
                i = i3;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    public Drawable OooOOo(int i) {
        return this.Oooo00o.OooO0oo(i);
    }

    public int OooOOo0() {
        return this.Oooo00o.OooO();
    }

    public int OooOOoo(int[] iArr) {
        return this.Oooo00o.OooOooo(iArr);
    }

    public int[] OooOo0(int i) {
        return this.Oooo00o.Oooo0O0[i];
    }

    public OooO00o OooOo00() {
        return this.Oooo00o;
    }

    public void OooOo0O(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C0721Kj.OooO0O0.OooOOOo);
        setVisible(typedArrayOooOOoo.getBoolean(C0721Kj.OooO0O0.OooOOo, true), true);
        OooOo(typedArrayOooOOoo);
        OooOOO0(resources);
        typedArrayOooOOoo.recycle();
        OooOo0o(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    @Override // com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    @InterfaceC1300am(21)
    public void applyTheme(@InterfaceC1485da Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable mutate() {
        if (!this.Oooo0 && super.mutate() == this) {
            this.Oooo00o.OooOo0O();
            this.Oooo0 = true;
        }
        return this;
    }

    @Override // com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    public boolean onStateChange(@InterfaceC1485da int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iOooOooo = this.Oooo00o.OooOooo(iArr);
        if (iOooOooo < 0) {
            iOooOooo = this.Oooo00o.OooOooo(StateSet.WILD_CARD);
        }
        return OooO0oo(iOooOooo) || zOnStateChange;
    }

    public C2016kv(@InterfaceC0711Ka OooO00o oooO00o) {
        if (oooO00o != null) {
            OooO(oooO00o);
        }
    }

    public C2016kv(OooO00o oooO00o, Resources resources) {
        OooO(new OooO00o(oooO00o, this, resources));
        onStateChange(getState());
    }
}
