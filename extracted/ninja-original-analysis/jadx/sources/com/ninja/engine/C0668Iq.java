package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: renamed from: com.ninja.engine.Iq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0668Iq {
    public static final InterfaceC3335oO0OoO00 OooOOO0 = new C5490xl(0.5f);
    public C3723oOOoOoO0 OooO;
    public C3334oO0OoO0 OooO00o;
    public C3334oO0OoO0 OooO0O0;
    public C3334oO0OoO0 OooO0OO;
    public C3334oO0OoO0 OooO0Oo;
    public InterfaceC3335oO0OoO00 OooO0o;
    public InterfaceC3335oO0OoO00 OooO0o0;
    public InterfaceC3335oO0OoO00 OooO0oO;
    public InterfaceC3335oO0OoO00 OooO0oo;
    public C3723oOOoOoO0 OooOO0;
    public C3723oOOoOoO0 OooOO0O;
    public C3723oOOoOoO0 OooOO0o;

    /* JADX INFO: renamed from: com.ninja.engine.Iq$OooO0O0 */
    public static final class OooO0O0 {

        @InterfaceC1485da
        public C3723oOOoOoO0 OooO;

        @InterfaceC1485da
        public C3334oO0OoO0 OooO00o;

        @InterfaceC1485da
        public C3334oO0OoO0 OooO0O0;

        @InterfaceC1485da
        public C3334oO0OoO0 OooO0OO;

        @InterfaceC1485da
        public C3334oO0OoO0 OooO0Oo;

        @InterfaceC1485da
        public InterfaceC3335oO0OoO00 OooO0o;

        @InterfaceC1485da
        public InterfaceC3335oO0OoO00 OooO0o0;

        @InterfaceC1485da
        public InterfaceC3335oO0OoO00 OooO0oO;

        @InterfaceC1485da
        public InterfaceC3335oO0OoO00 OooO0oo;

        @InterfaceC1485da
        public C3723oOOoOoO0 OooOO0;

        @InterfaceC1485da
        public C3723oOOoOoO0 OooOO0O;

        @InterfaceC1485da
        public C3723oOOoOoO0 OooOO0o;

        public OooO0O0() {
            this.OooO00o = C1952k5.OooO0O0();
            this.OooO0O0 = C1952k5.OooO0O0();
            this.OooO0OO = C1952k5.OooO0O0();
            this.OooO0Oo = C1952k5.OooO0O0();
            this.OooO0o0 = new C0876OooOOoo(0.0f);
            this.OooO0o = new C0876OooOOoo(0.0f);
            this.OooO0oO = new C0876OooOOoo(0.0f);
            this.OooO0oo = new C0876OooOOoo(0.0f);
            this.OooO = C1952k5.OooO0OO();
            this.OooOO0 = C1952k5.OooO0OO();
            this.OooOO0O = C1952k5.OooO0OO();
            this.OooOO0o = C1952k5.OooO0OO();
        }

        public static float OooOOO(C3334oO0OoO0 c3334oO0OoO0) {
            if (c3334oO0OoO0 instanceof C5625zn) {
                return ((C5625zn) c3334oO0OoO0).OooO00o;
            }
            if (c3334oO0OoO0 instanceof C3395oO0oO0O0) {
                return ((C3395oO0oO0O0) c3334oO0OoO0).OooO00o;
            }
            return -1.0f;
        }

        @InterfaceC1485da
        public C0668Iq OooOOO0() {
            return new C0668Iq(this);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOOOO(@InterfaceC3525oOO0oO00 float f) {
            return Oooo0OO(f).Oooo(f).OooOoo(f).OooOo(f);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOOOo(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            return Oooo0o0(interfaceC3335oO0OoO00).OoooO00(interfaceC3335oO0OoO00).OooOooO(interfaceC3335oO0OoO00).OooOoO0(interfaceC3335oO0OoO00);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOOo(@InterfaceC1485da C3334oO0OoO0 c3334oO0OoO0) {
            return Oooo0O0(c3334oO0OoO0).Oooo0oo(c3334oO0OoO0).OooOoo0(c3334oO0OoO0).OooOo0o(c3334oO0OoO0);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOOo0(int i, @InterfaceC3525oOO0oO00 float f) {
            return OooOOo(C1952k5.OooO00o(i)).OooOOOO(f);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOOoo(@InterfaceC1485da C3723oOOoOoO0 c3723oOOoOoO0) {
            return OooOooo(c3723oOOoOoO0).Oooo00O(c3723oOOoOoO0).Oooo000(c3723oOOoOoO0).OooOo00(c3723oOOoOoO0);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOo(@InterfaceC3525oOO0oO00 float f) {
            this.OooO0oo = new C0876OooOOoo(f);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOo0(int i, @InterfaceC3525oOO0oO00 float f) {
            return OooOo0o(C1952k5.OooO00o(i)).OooOo(f);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOo00(@InterfaceC1485da C3723oOOoOoO0 c3723oOOoOoO0) {
            this.OooOO0O = c3723oOOoOoO0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOo0O(int i, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            return OooOo0o(C1952k5.OooO00o(i)).OooOoO0(interfaceC3335oO0OoO00);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOo0o(@InterfaceC1485da C3334oO0OoO0 c3334oO0OoO0) {
            this.OooO0Oo = c3334oO0OoO0;
            float fOooOOO = OooOOO(c3334oO0OoO0);
            if (fOooOOO != -1.0f) {
                OooOo(fOooOOO);
            }
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOoO(int i, @InterfaceC3525oOO0oO00 float f) {
            return OooOoo0(C1952k5.OooO00o(i)).OooOoo(f);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOoO0(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            this.OooO0oo = interfaceC3335oO0OoO00;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOoOO(int i, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            return OooOoo0(C1952k5.OooO00o(i)).OooOooO(interfaceC3335oO0OoO00);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOoo(@InterfaceC3525oOO0oO00 float f) {
            this.OooO0oO = new C0876OooOOoo(f);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOoo0(@InterfaceC1485da C3334oO0OoO0 c3334oO0OoO0) {
            this.OooO0OO = c3334oO0OoO0;
            float fOooOOO = OooOOO(c3334oO0OoO0);
            if (fOooOOO != -1.0f) {
                OooOoo(fOooOOO);
            }
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOooO(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            this.OooO0oO = interfaceC3335oO0OoO00;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooOooo(@InterfaceC1485da C3723oOOoOoO0 c3723oOOoOoO0) {
            this.OooOO0o = c3723oOOoOoO0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo(@InterfaceC3525oOO0oO00 float f) {
            this.OooO0o = new C0876OooOOoo(f);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo0(int i, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            return Oooo0O0(C1952k5.OooO00o(i)).Oooo0o0(interfaceC3335oO0OoO00);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo000(@InterfaceC1485da C3723oOOoOoO0 c3723oOOoOoO0) {
            this.OooOO0 = c3723oOOoOoO0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo00O(@InterfaceC1485da C3723oOOoOoO0 c3723oOOoOoO0) {
            this.OooO = c3723oOOoOoO0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo00o(int i, @InterfaceC3525oOO0oO00 float f) {
            return Oooo0O0(C1952k5.OooO00o(i)).Oooo0OO(f);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo0O0(@InterfaceC1485da C3334oO0OoO0 c3334oO0OoO0) {
            this.OooO00o = c3334oO0OoO0;
            float fOooOOO = OooOOO(c3334oO0OoO0);
            if (fOooOOO != -1.0f) {
                Oooo0OO(fOooOOO);
            }
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo0OO(@InterfaceC3525oOO0oO00 float f) {
            this.OooO0o0 = new C0876OooOOoo(f);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo0o(int i, @InterfaceC3525oOO0oO00 float f) {
            return Oooo0oo(C1952k5.OooO00o(i)).Oooo(f);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo0o0(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            this.OooO0o0 = interfaceC3335oO0OoO00;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo0oO(int i, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            return Oooo0oo(C1952k5.OooO00o(i)).OoooO00(interfaceC3335oO0OoO00);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 Oooo0oo(@InterfaceC1485da C3334oO0OoO0 c3334oO0OoO0) {
            this.OooO0O0 = c3334oO0OoO0;
            float fOooOOO = OooOOO(c3334oO0OoO0);
            if (fOooOOO != -1.0f) {
                Oooo(fOooOOO);
            }
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OoooO00(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
            this.OooO0o = interfaceC3335oO0OoO00;
            return this;
        }

        public OooO0O0(@InterfaceC1485da C0668Iq c0668Iq) {
            this.OooO00o = C1952k5.OooO0O0();
            this.OooO0O0 = C1952k5.OooO0O0();
            this.OooO0OO = C1952k5.OooO0O0();
            this.OooO0Oo = C1952k5.OooO0O0();
            this.OooO0o0 = new C0876OooOOoo(0.0f);
            this.OooO0o = new C0876OooOOoo(0.0f);
            this.OooO0oO = new C0876OooOOoo(0.0f);
            this.OooO0oo = new C0876OooOOoo(0.0f);
            this.OooO = C1952k5.OooO0OO();
            this.OooOO0 = C1952k5.OooO0OO();
            this.OooOO0O = C1952k5.OooO0OO();
            this.OooOO0o = C1952k5.OooO0OO();
            this.OooO00o = c0668Iq.OooO00o;
            this.OooO0O0 = c0668Iq.OooO0O0;
            this.OooO0OO = c0668Iq.OooO0OO;
            this.OooO0Oo = c0668Iq.OooO0Oo;
            this.OooO0o0 = c0668Iq.OooO0o0;
            this.OooO0o = c0668Iq.OooO0o;
            this.OooO0oO = c0668Iq.OooO0oO;
            this.OooO0oo = c0668Iq.OooO0oo;
            this.OooO = c0668Iq.OooO;
            this.OooOO0 = c0668Iq.OooOO0;
            this.OooOO0O = c0668Iq.OooOO0O;
            this.OooOO0o = c0668Iq.OooOO0o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Iq$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public interface OooO0OO {
        @InterfaceC1485da
        InterfaceC3335oO0OoO00 OooO00o(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00);
    }

    public C0668Iq() {
        this.OooO00o = C1952k5.OooO0O0();
        this.OooO0O0 = C1952k5.OooO0O0();
        this.OooO0OO = C1952k5.OooO0O0();
        this.OooO0Oo = C1952k5.OooO0O0();
        this.OooO0o0 = new C0876OooOOoo(0.0f);
        this.OooO0o = new C0876OooOOoo(0.0f);
        this.OooO0oO = new C0876OooOOoo(0.0f);
        this.OooO0oo = new C0876OooOOoo(0.0f);
        this.OooO = C1952k5.OooO0OO();
        this.OooOO0 = C1952k5.OooO0OO();
        this.OooOO0O = C1952k5.OooO0OO();
        this.OooOO0o = C1952k5.OooO0OO();
    }

    @InterfaceC1485da
    public static OooO0O0 OooO00o() {
        return new OooO0O0();
    }

    @InterfaceC1485da
    public static OooO0O0 OooO0O0(Context context, @InterfaceC5439ww int i, @InterfaceC5439ww int i2) {
        return OooO0OO(context, i, i2, 0);
    }

    @InterfaceC1485da
    public static OooO0O0 OooO0OO(Context context, @InterfaceC5439ww int i, @InterfaceC5439ww int i2, int i3) {
        return OooO0Oo(context, i, i2, new C0876OooOOoo(i3));
    }

    @InterfaceC1485da
    public static OooO0O0 OooO0Oo(Context context, @InterfaceC5439ww int i, @InterfaceC5439ww int i2, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C1293ak.OooOOOO.oOoo0o0O);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oOoo0o0o, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oOoo0oOO, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oOoo0oOo, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oOoo0oO0, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oOoo0o, i3);
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00OooOOO0 = OooOOO0(typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOoo0oo0, interfaceC3335oO0OoO00);
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00OooOOO1 = OooOOO0(typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOoo, interfaceC3335oO0OoO00OooOOO0);
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00OooOOO2 = OooOOO0(typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOooO000, interfaceC3335oO0OoO00OooOOO0);
            InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00OooOOO3 = OooOOO0(typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOoo0ooo, interfaceC3335oO0OoO00OooOOO0);
            return new OooO0O0().Oooo0(i4, interfaceC3335oO0OoO00OooOOO1).Oooo0oO(i5, interfaceC3335oO0OoO00OooOOO2).OooOoOO(i6, interfaceC3335oO0OoO00OooOOO3).OooOo0O(i7, OooOOO0(typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oOoo0ooO, interfaceC3335oO0OoO00OooOOO0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @InterfaceC1485da
    public static OooO0O0 OooO0o(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2, int i3) {
        return OooO0oO(context, attributeSet, i, i2, new C0876OooOOoo(i3));
    }

    @InterfaceC1485da
    public static OooO0O0 OooO0o0(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        return OooO0o(context, attributeSet, i, i2, 0);
    }

    @InterfaceC1485da
    public static OooO0O0 OooO0oO(@InterfaceC1485da Context context, AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oOOOO0o0, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOOOO0o, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOOOO0oO, 0);
        typedArrayObtainStyledAttributes.recycle();
        return OooO0Oo(context, resourceId, resourceId2, interfaceC3335oO0OoO00);
    }

    @InterfaceC1485da
    public static InterfaceC3335oO0OoO00 OooOOO0(TypedArray typedArray, int i, @InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return interfaceC3335oO0OoO00;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new C0876OooOOoo(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new C5490xl(typedValuePeekValue.getFraction(1.0f, 1.0f)) : interfaceC3335oO0OoO00;
    }

    @InterfaceC1485da
    public C3334oO0OoO0 OooO() {
        return this.OooO0Oo;
    }

    @InterfaceC1485da
    public C3723oOOoOoO0 OooO0oo() {
        return this.OooOO0O;
    }

    @InterfaceC1485da
    public InterfaceC3335oO0OoO00 OooOO0() {
        return this.OooO0oo;
    }

    @InterfaceC1485da
    public C3334oO0OoO0 OooOO0O() {
        return this.OooO0OO;
    }

    @InterfaceC1485da
    public InterfaceC3335oO0OoO00 OooOO0o() {
        return this.OooO0oO;
    }

    @InterfaceC1485da
    public C3723oOOoOoO0 OooOOO() {
        return this.OooOO0o;
    }

    @InterfaceC1485da
    public C3723oOOoOoO0 OooOOOO() {
        return this.OooOO0;
    }

    @InterfaceC1485da
    public C3723oOOoOoO0 OooOOOo() {
        return this.OooO;
    }

    @InterfaceC1485da
    public InterfaceC3335oO0OoO00 OooOOo() {
        return this.OooO0o0;
    }

    @InterfaceC1485da
    public C3334oO0OoO0 OooOOo0() {
        return this.OooO00o;
    }

    @InterfaceC1485da
    public C3334oO0OoO0 OooOOoo() {
        return this.OooO0O0;
    }

    @InterfaceC1485da
    public C0668Iq OooOo(@InterfaceC1485da InterfaceC3335oO0OoO00 interfaceC3335oO0OoO00) {
        return OooOo0O().OooOOOo(interfaceC3335oO0OoO00).OooOOO0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooOo0(@InterfaceC1485da RectF rectF) {
        boolean z = this.OooOO0o.getClass().equals(C3723oOOoOoO0.class) && this.OooOO0.getClass().equals(C3723oOOoOoO0.class) && this.OooO.getClass().equals(C3723oOOoOoO0.class) && this.OooOO0O.getClass().equals(C3723oOOoOoO0.class);
        float fOooO00o = this.OooO0o0.OooO00o(rectF);
        return z && ((this.OooO0o.OooO00o(rectF) > fOooO00o ? 1 : (this.OooO0o.OooO00o(rectF) == fOooO00o ? 0 : -1)) == 0 && (this.OooO0oo.OooO00o(rectF) > fOooO00o ? 1 : (this.OooO0oo.OooO00o(rectF) == fOooO00o ? 0 : -1)) == 0 && (this.OooO0oO.OooO00o(rectF) > fOooO00o ? 1 : (this.OooO0oO.OooO00o(rectF) == fOooO00o ? 0 : -1)) == 0) && ((this.OooO0O0 instanceof C5625zn) && (this.OooO00o instanceof C5625zn) && (this.OooO0OO instanceof C5625zn) && (this.OooO0Oo instanceof C5625zn));
    }

    @InterfaceC1485da
    public InterfaceC3335oO0OoO00 OooOo00() {
        return this.OooO0o;
    }

    @InterfaceC1485da
    public OooO0O0 OooOo0O() {
        return new OooO0O0(this);
    }

    @InterfaceC1485da
    public C0668Iq OooOo0o(float f) {
        return OooOo0O().OooOOOO(f).OooOOO0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public C0668Iq OooOoO0(@InterfaceC1485da OooO0OO oooO0OO) {
        return OooOo0O().Oooo0o0(oooO0OO.OooO00o(OooOOo())).OoooO00(oooO0OO.OooO00o(OooOo00())).OooOoO0(oooO0OO.OooO00o(OooOO0())).OooOooO(oooO0OO.OooO00o(OooOO0o())).OooOOO0();
    }

    public C0668Iq(@InterfaceC1485da OooO0O0 oooO0O0) {
        this.OooO00o = oooO0O0.OooO00o;
        this.OooO0O0 = oooO0O0.OooO0O0;
        this.OooO0OO = oooO0O0.OooO0OO;
        this.OooO0Oo = oooO0O0.OooO0Oo;
        this.OooO0o0 = oooO0O0.OooO0o0;
        this.OooO0o = oooO0O0.OooO0o;
        this.OooO0oO = oooO0O0.OooO0oO;
        this.OooO0oo = oooO0O0.OooO0oo;
        this.OooO = oooO0O0.OooO;
        this.OooOO0 = oooO0O0.OooOO0;
        this.OooOO0O = oooO0O0.OooOO0O;
        this.OooOO0o = oooO0O0.OooOO0o;
    }
}
