package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: renamed from: com.ninja.engine.py, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C4991py {
    public static final String OooOOo = "TextAppearance";
    public static final int OooOOoo = 1;
    public static final int OooOo0 = 3;
    public static final int OooOo00 = 2;
    public final float OooO;

    @InterfaceC0711Ka
    public final ColorStateList OooO00o;

    @InterfaceC0711Ka
    public final ColorStateList OooO0O0;

    @InterfaceC0711Ka
    public final ColorStateList OooO0OO;

    @InterfaceC0711Ka
    public final String OooO0Oo;
    public final int OooO0o;
    public final int OooO0o0;
    public final boolean OooO0oO;
    public final float OooO0oo;
    public final float OooOO0;
    public final boolean OooOO0O;
    public final float OooOO0o;
    public float OooOOO;

    @InterfaceC0711Ka
    public ColorStateList OooOOO0;

    @InterfaceC4166oo00oO0
    public final int OooOOOO;
    public boolean OooOOOo = false;
    public Typeface OooOOo0;

    /* JADX INFO: renamed from: com.ninja.engine.py$OooO00o */
    public class OooO00o extends C0752Lm.OooO0o {
        public final /* synthetic */ AbstractC5136ry OooO00o;

        public OooO00o(AbstractC5136ry abstractC5136ry) {
            this.OooO00o = abstractC5136ry;
        }

        @Override // com.ninja.engine.C0752Lm.OooO0o
        /* JADX INFO: renamed from: OooO */
        public void OooO0oO(@InterfaceC1485da Typeface typeface) {
            C4991py c4991py = C4991py.this;
            c4991py.OooOOo0 = Typeface.create(typeface, c4991py.OooO0o0);
            C4991py.this.OooOOOo = true;
            this.OooO00o.OooO0O0(C4991py.this.OooOOo0, false);
        }

        @Override // com.ninja.engine.C0752Lm.OooO0o
        /* JADX INFO: renamed from: OooO0oo */
        public void OooO0o(int i) {
            C4991py.this.OooOOOo = true;
            this.OooO00o.OooO00o(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.py$OooO0O0 */
    public class OooO0O0 extends AbstractC5136ry {
        public final /* synthetic */ Context OooO00o;
        public final /* synthetic */ TextPaint OooO0O0;
        public final /* synthetic */ AbstractC5136ry OooO0OO;

        public OooO0O0(Context context, TextPaint textPaint, AbstractC5136ry abstractC5136ry) {
            this.OooO00o = context;
            this.OooO0O0 = textPaint;
            this.OooO0OO = abstractC5136ry;
        }

        @Override // com.ninja.engine.AbstractC5136ry
        public void OooO00o(int i) {
            this.OooO0OO.OooO00o(i);
        }

        @Override // com.ninja.engine.AbstractC5136ry
        public void OooO0O0(@InterfaceC1485da Typeface typeface, boolean z) {
            C4991py.this.OooOOOo(this.OooO00o, this.OooO0O0, typeface);
            this.OooO0OO.OooO0O0(typeface, z);
        }
    }

    public C4991py(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C1293ak.OooOOOO.oo00oo);
        OooOO0o(typedArrayObtainStyledAttributes.getDimension(C1293ak.OooOOOO.oo00ooO0, 0.0f));
        OooOO0O(C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oo00ooo));
        this.OooO00o = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oo00oooO);
        this.OooO0O0 = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oo00oooo);
        this.OooO0o0 = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oo00ooOo, 0);
        this.OooO0o = typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oo00ooO, 1);
        int iOooO0oO = C1795i5.OooO0oO(typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oo0O00O0, C1293ak.OooOOOO.oo0O000o);
        this.OooOOOO = typedArrayObtainStyledAttributes.getResourceId(iOooO0oO, 0);
        this.OooO0Oo = typedArrayObtainStyledAttributes.getString(iOooO0oO);
        this.OooO0oO = typedArrayObtainStyledAttributes.getBoolean(C1293ak.OooOOOO.oo0O00OO, false);
        this.OooO0OO = C1795i5.OooO00o(context, typedArrayObtainStyledAttributes, C1293ak.OooOOOO.oo0);
        this.OooO0oo = typedArrayObtainStyledAttributes.getFloat(C1293ak.OooOOOO.oo0O0000, 0.0f);
        this.OooO = typedArrayObtainStyledAttributes.getFloat(C1293ak.OooOOOO.oo0O000, 0.0f);
        this.OooOO0 = typedArrayObtainStyledAttributes.getFloat(C1293ak.OooOOOO.oo0O000O, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, C1293ak.OooOOOO.oOOOOo);
        this.OooOO0O = typedArrayObtainStyledAttributes2.hasValue(C1293ak.OooOOOO.oOOOOoO0);
        this.OooOO0o = typedArrayObtainStyledAttributes2.getFloat(C1293ak.OooOOOO.oOOOOoO0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @InterfaceC0711Ka
    public ColorStateList OooO() {
        return this.OooOOO0;
    }

    public final void OooO0Oo() {
        Typeface typeface;
        String str;
        if (this.OooOOo0 == null && (str = this.OooO0Oo) != null) {
            this.OooOOo0 = Typeface.create(str, this.OooO0o0);
        }
        if (this.OooOOo0 == null) {
            int i = this.OooO0o;
            if (i == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i != 2) {
                typeface = i != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            this.OooOOo0 = typeface;
            this.OooOOo0 = Typeface.create(this.OooOOo0, this.OooO0o0);
        }
    }

    @PH
    @InterfaceC1485da
    public Typeface OooO0o(@InterfaceC1485da Context context) {
        if (this.OooOOOo) {
            return this.OooOOo0;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceOooOO0 = C0752Lm.OooOO0(context, this.OooOOOO);
                this.OooOOo0 = typefaceOooOO0;
                if (typefaceOooOO0 != null) {
                    this.OooOOo0 = Typeface.create(typefaceOooOO0, this.OooO0o0);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception unused2) {
                StringBuilder sb = new StringBuilder();
                sb.append("Error loading font ");
                sb.append(this.OooO0Oo);
            }
        }
        OooO0Oo();
        this.OooOOOo = true;
        return this.OooOOo0;
    }

    public Typeface OooO0o0() {
        OooO0Oo();
        return this.OooOOo0;
    }

    public void OooO0oO(@InterfaceC1485da Context context, @InterfaceC1485da TextPaint textPaint, @InterfaceC1485da AbstractC5136ry abstractC5136ry) {
        OooOOOo(context, textPaint, OooO0o0());
        OooO0oo(context, new OooO0O0(context, textPaint, abstractC5136ry));
    }

    public void OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da AbstractC5136ry abstractC5136ry) {
        if (OooOOO0(context)) {
            OooO0o(context);
        } else {
            OooO0Oo();
        }
        int i = this.OooOOOO;
        if (i == 0) {
            this.OooOOOo = true;
        }
        if (this.OooOOOo) {
            abstractC5136ry.OooO0O0(this.OooOOo0, true);
            return;
        }
        try {
            C0752Lm.OooOO0o(context, i, new OooO00o(abstractC5136ry), null);
        } catch (Resources.NotFoundException unused) {
            this.OooOOOo = true;
            abstractC5136ry.OooO00o(1);
        } catch (Exception unused2) {
            StringBuilder sb = new StringBuilder();
            sb.append("Error loading font ");
            sb.append(this.OooO0Oo);
            this.OooOOOo = true;
            abstractC5136ry.OooO00o(-3);
        }
    }

    public float OooOO0() {
        return this.OooOOO;
    }

    public void OooOO0O(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOOO0 = colorStateList;
    }

    public void OooOO0o(float f) {
        this.OooOOO = f;
    }

    public void OooOOO(@InterfaceC1485da Context context, @InterfaceC1485da TextPaint textPaint, @InterfaceC1485da AbstractC5136ry abstractC5136ry) {
        OooOOOO(context, textPaint, abstractC5136ry);
        ColorStateList colorStateList = this.OooOOO0;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : C1864jG.OooOoO0);
        float f = this.OooOO0;
        float f2 = this.OooO0oo;
        float f3 = this.OooO;
        ColorStateList colorStateList2 = this.OooO0OO;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final boolean OooOOO0(Context context) {
        if (C5055qy.OooO0O0()) {
            return true;
        }
        int i = this.OooOOOO;
        return (i != 0 ? C0752Lm.OooO0Oo(context, i) : null) != null;
    }

    public void OooOOOO(@InterfaceC1485da Context context, @InterfaceC1485da TextPaint textPaint, @InterfaceC1485da AbstractC5136ry abstractC5136ry) {
        if (OooOOO0(context)) {
            OooOOOo(context, textPaint, OooO0o(context));
        } else {
            OooO0oO(context, textPaint, abstractC5136ry);
        }
    }

    public void OooOOOo(@InterfaceC1485da Context context, @InterfaceC1485da TextPaint textPaint, @InterfaceC1485da Typeface typeface) {
        Typeface typefaceOooO00o = IC.OooO00o(context, typeface);
        if (typefaceOooO00o != null) {
            typeface = typefaceOooO00o;
        }
        textPaint.setTypeface(typeface);
        int i = this.OooO0o0 & (~typeface.getStyle());
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.OooOOO);
        if (this.OooOO0O) {
            textPaint.setLetterSpacing(this.OooOO0o);
        }
    }
}
