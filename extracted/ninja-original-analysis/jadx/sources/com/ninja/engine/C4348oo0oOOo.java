package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.oo0oOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C4348oo0oOOo {
    public static final String OooOO0o = "badge";
    public final int OooO;
    public final OooO00o OooO00o;
    public final OooO00o OooO0O0;
    public final float OooO0OO;
    public final float OooO0Oo;
    public final float OooO0o;
    public final float OooO0o0;
    public final float OooO0oO;
    public final float OooO0oo;
    public final int OooOO0;
    public int OooOO0O;

    /* JADX INFO: renamed from: com.ninja.engine.oo0oOOo$OooO00o */
    public static final class OooO00o implements Parcelable {
        public static final Parcelable.Creator<OooO00o> CREATOR = new C0135OooO00o();
        public static final int OoooOOO = -1;
        public static final int OoooOOo = -2;

        @EK
        public int OooOOoo;

        @InterfaceC5439ww
        public Integer OooOo;

        @InterfaceC3158oO0000O
        public Integer OooOo0;

        @InterfaceC3158oO0000O
        public Integer OooOo00;

        @InterfaceC5439ww
        public Integer OooOo0O;

        @InterfaceC5439ww
        public Integer OooOo0o;

        @InterfaceC5439ww
        public Integer OooOoO;

        @InterfaceC5439ww
        public Integer OooOoO0;
        public int OooOoOO;
        public int OooOoo;

        @InterfaceC0711Ka
        public String OooOoo0;
        public int OooOooO;
        public int OooOooo;

        @InterfaceC3525oOO0oO00(unit = 1)
        public Integer Oooo;

        @InterfaceC2063lg
        public int Oooo0;
        public Locale Oooo000;

        @InterfaceC0711Ka
        public CharSequence Oooo00O;

        @InterfaceC0711Ka
        public CharSequence Oooo00o;

        @InterfaceC1513dw
        public int Oooo0O0;
        public Integer Oooo0OO;

        @InterfaceC5553yi
        public Integer Oooo0o;
        public Boolean Oooo0o0;

        @InterfaceC5553yi
        public Integer Oooo0oO;

        @InterfaceC3525oOO0oO00(unit = 1)
        public Integer Oooo0oo;

        @InterfaceC3525oOO0oO00(unit = 1)
        public Integer OoooO;

        @InterfaceC3525oOO0oO00(unit = 1)
        public Integer OoooO0;

        @InterfaceC3525oOO0oO00(unit = 1)
        public Integer OoooO00;

        @InterfaceC3525oOO0oO00(unit = 1)
        public Integer OoooO0O;

        @InterfaceC3525oOO0oO00(unit = 1)
        public Integer OoooOO0;
        public Boolean o000oOoO;

        /* JADX INFO: renamed from: com.ninja.engine.oo0oOOo$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0135OooO00o implements Parcelable.Creator<OooO00o> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO00o createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new OooO00o(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO00o[] newArray(int i) {
                return new OooO00o[i];
            }
        }

        public OooO00o() {
            this.OooOoOO = 255;
            this.OooOoo = -2;
            this.OooOooO = -2;
            this.OooOooo = -2;
            this.Oooo0o0 = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            parcel.writeInt(this.OooOOoo);
            parcel.writeSerializable(this.OooOo00);
            parcel.writeSerializable(this.OooOo0);
            parcel.writeSerializable(this.OooOo0O);
            parcel.writeSerializable(this.OooOo0o);
            parcel.writeSerializable(this.OooOo);
            parcel.writeSerializable(this.OooOoO0);
            parcel.writeSerializable(this.OooOoO);
            parcel.writeInt(this.OooOoOO);
            parcel.writeString(this.OooOoo0);
            parcel.writeInt(this.OooOoo);
            parcel.writeInt(this.OooOooO);
            parcel.writeInt(this.OooOooo);
            CharSequence charSequence = this.Oooo00O;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.Oooo00o;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.Oooo0);
            parcel.writeSerializable(this.Oooo0OO);
            parcel.writeSerializable(this.Oooo0o);
            parcel.writeSerializable(this.Oooo0oO);
            parcel.writeSerializable(this.Oooo0oo);
            parcel.writeSerializable(this.Oooo);
            parcel.writeSerializable(this.OoooO00);
            parcel.writeSerializable(this.OoooO0);
            parcel.writeSerializable(this.OoooOO0);
            parcel.writeSerializable(this.OoooO0O);
            parcel.writeSerializable(this.OoooO);
            parcel.writeSerializable(this.Oooo0o0);
            parcel.writeSerializable(this.Oooo000);
            parcel.writeSerializable(this.o000oOoO);
        }

        public OooO00o(@InterfaceC1485da Parcel parcel) {
            this.OooOoOO = 255;
            this.OooOoo = -2;
            this.OooOooO = -2;
            this.OooOooo = -2;
            this.Oooo0o0 = Boolean.TRUE;
            this.OooOOoo = parcel.readInt();
            this.OooOo00 = (Integer) parcel.readSerializable();
            this.OooOo0 = (Integer) parcel.readSerializable();
            this.OooOo0O = (Integer) parcel.readSerializable();
            this.OooOo0o = (Integer) parcel.readSerializable();
            this.OooOo = (Integer) parcel.readSerializable();
            this.OooOoO0 = (Integer) parcel.readSerializable();
            this.OooOoO = (Integer) parcel.readSerializable();
            this.OooOoOO = parcel.readInt();
            this.OooOoo0 = parcel.readString();
            this.OooOoo = parcel.readInt();
            this.OooOooO = parcel.readInt();
            this.OooOooo = parcel.readInt();
            this.Oooo00O = parcel.readString();
            this.Oooo00o = parcel.readString();
            this.Oooo0 = parcel.readInt();
            this.Oooo0OO = (Integer) parcel.readSerializable();
            this.Oooo0o = (Integer) parcel.readSerializable();
            this.Oooo0oO = (Integer) parcel.readSerializable();
            this.Oooo0oo = (Integer) parcel.readSerializable();
            this.Oooo = (Integer) parcel.readSerializable();
            this.OoooO00 = (Integer) parcel.readSerializable();
            this.OoooO0 = (Integer) parcel.readSerializable();
            this.OoooOO0 = (Integer) parcel.readSerializable();
            this.OoooO0O = (Integer) parcel.readSerializable();
            this.OoooO = (Integer) parcel.readSerializable();
            this.Oooo0o0 = (Boolean) parcel.readSerializable();
            this.Oooo000 = (Locale) parcel.readSerializable();
            this.o000oOoO = (Boolean) parcel.readSerializable();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:107:0x02df  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:111:0x0303  */
    /* JADX WARN: Code duplicated, block: B:112:0x0312  */
    /* JADX WARN: Code duplicated, block: B:115:0x0327  */
    /* JADX WARN: Code duplicated, block: B:116:0x032e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0343  */
    /* JADX WARN: Code duplicated, block: B:120:0x0345  */
    /* JADX WARN: Code duplicated, block: B:123:0x035a  */
    /* JADX WARN: Code duplicated, block: B:124:0x035c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0371  */
    /* JADX WARN: Code duplicated, block: B:128:0x0378  */
    /* JADX WARN: Code duplicated, block: B:131:0x0390  */
    /* JADX WARN: Code duplicated, block: B:133:0x0396  */
    /* JADX WARN: Code duplicated, block: B:134:0x039f  */
    /* JADX WARN: Code duplicated, block: B:136:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:33:0x0101  */
    /* JADX WARN: Code duplicated, block: B:36:0x010e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0111  */
    /* JADX WARN: Code duplicated, block: B:40:0x011e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0137  */
    /* JADX WARN: Code duplicated, block: B:47:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x015f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:58:0x017d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0184  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01be  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01da  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:78:0x020d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0215  */
    /* JADX WARN: Code duplicated, block: B:82:0x021d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0228  */
    /* JADX WARN: Code duplicated, block: B:87:0x0244  */
    /* JADX WARN: Code duplicated, block: B:88:0x024e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0263  */
    /* JADX WARN: Code duplicated, block: B:92:0x0270  */
    /* JADX WARN: Code duplicated, block: B:95:0x0285  */
    /* JADX WARN: Code duplicated, block: B:96:0x0292  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a7  */
    public C4348oo0oOOo(Context context, @EK int i, @InterfaceC2615o0O00Ooo int i2, @InterfaceC5439ww int i3, @InterfaceC0711Ka OooO00o oooO00o) {
        int i4;
        CharSequence string;
        int i5;
        int i6;
        int i7;
        int i8;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int defaultColor;
        Integer numValueOf;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        int iIntValue10;
        int iIntValue11;
        int iIntValue12;
        int iIntValue13;
        int iIntValue14;
        int iIntValue15;
        int iIntValue16;
        boolean zBooleanValue;
        Locale locale;
        String string2;
        OooO00o oooO00o2 = new OooO00o();
        this.OooO0O0 = oooO00o2;
        oooO00o = oooO00o == null ? new OooO00o() : oooO00o;
        if (i != 0) {
            oooO00o.OooOOoo = i;
        }
        TypedArray typedArrayOooO0OO = OooO0OO(context, oooO00o.OooOOoo, i2, i3);
        Resources resources = context.getResources();
        this.OooO0OO = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00OoOO0, -1);
        this.OooO = context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo0Oo);
        this.OooOO0 = context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo0Ooo);
        this.OooO0Oo = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00Ooo0o, -1);
        this.OooO0o0 = typedArrayOooO0OO.getDimension(C1293ak.OooOOOO.o00Ooo0, resources.getDimension(C1293ak.OooO0o.o00O00));
        this.OooO0oO = typedArrayOooO0OO.getDimension(C1293ak.OooOOOO.o00OooOO, resources.getDimension(C1293ak.OooO0o.o00O00Oo));
        this.OooO0o = typedArrayOooO0OO.getDimension(C1293ak.OooOOOO.o00OoO, resources.getDimension(C1293ak.OooO0o.o00O00));
        this.OooO0oo = typedArrayOooO0OO.getDimension(C1293ak.OooOOOO.o00Ooo0O, resources.getDimension(C1293ak.OooO0o.o00O00Oo));
        boolean z = true;
        this.OooOO0O = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00o000O, 1);
        oooO00o2.OooOoOO = oooO00o.OooOoOO == -2 ? 255 : oooO00o.OooOoOO;
        if (oooO00o.OooOoo == -2) {
            if (typedArrayOooO0OO.hasValue(C1293ak.OooOOOO.o00o000)) {
                i4 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00o000, 0);
            } else {
                oooO00o2.OooOoo = -1;
            }
            if (oooO00o.OooOoo0 != null) {
                string2 = typedArrayOooO0OO.hasValue(C1293ak.OooOOOO.o00OoOOo) ? typedArrayOooO0OO.getString(C1293ak.OooOOOO.o00OoOOo) : string2;
                oooO00o2.Oooo00O = oooO00o.Oooo00O;
                if (oooO00o.Oooo00o == null) {
                    string = context.getString(C1293ak.OooOOO0.o00000oO);
                } else {
                    string = oooO00o.Oooo00o;
                }
                oooO00o2.Oooo00o = string;
                if (oooO00o.Oooo0 == 0) {
                    i5 = C1293ak.C1298OooOO0o.OooO00o;
                } else {
                    i5 = oooO00o.Oooo0;
                }
                oooO00o2.Oooo0 = i5;
                if (oooO00o.Oooo0O0 == 0) {
                    i6 = C1293ak.OooOOO0.o0000OOo;
                } else {
                    i6 = oooO00o.Oooo0O0;
                }
                oooO00o2.Oooo0O0 = i6;
                if (oooO00o.Oooo0o0 != null && !oooO00o.Oooo0o0.booleanValue()) {
                    z = false;
                }
                oooO00o2.Oooo0o0 = Boolean.valueOf(z);
                if (oooO00o.OooOooO == -2) {
                    i7 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00Ooooo, -2);
                } else {
                    i7 = oooO00o.OooOooO;
                }
                oooO00o2.OooOooO = i7;
                if (oooO00o.OooOooo == -2) {
                    i8 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00o0000, -2);
                } else {
                    i8 = oooO00o.OooOooo;
                }
                oooO00o2.OooOooo = i8;
                if (oooO00o.OooOo0o == null) {
                    iIntValue = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOO, C1293ak.OooOOO.o0O000);
                } else {
                    iIntValue = oooO00o.OooOo0o.intValue();
                }
                oooO00o2.OooOo0o = Integer.valueOf(iIntValue);
                if (oooO00o.OooOo == null) {
                    iIntValue2 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOOO, 0);
                } else {
                    iIntValue2 = oooO00o.OooOo.intValue();
                }
                oooO00o2.OooOo = Integer.valueOf(iIntValue2);
                if (oooO00o.OooOoO0 == null) {
                    iIntValue3 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OooO0, C1293ak.OooOOO.o0O000);
                } else {
                    iIntValue3 = oooO00o.OooOoO0.intValue();
                }
                oooO00o2.OooOoO0 = Integer.valueOf(iIntValue3);
                if (oooO00o.OooOoO == null) {
                    iIntValue4 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OooO, 0);
                } else {
                    iIntValue4 = oooO00o.OooOoO.intValue();
                }
                oooO00o2.OooOoO = Integer.valueOf(iIntValue4);
                if (oooO00o.OooOo00 == null) {
                    iIntValue5 = Oooo0O0(context, typedArrayOooO0OO, C1293ak.OooOOOO.o00OoO0);
                } else {
                    iIntValue5 = oooO00o.OooOo00.intValue();
                }
                oooO00o2.OooOo00 = Integer.valueOf(iIntValue5);
                if (oooO00o.OooOo0O == null) {
                    iIntValue6 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOo0, C1293ak.OooOOO.o0OOO00);
                } else {
                    iIntValue6 = oooO00o.OooOo0O.intValue();
                }
                oooO00o2.OooOo0O = Integer.valueOf(iIntValue6);
                if (oooO00o.OooOo0 != null) {
                    numValueOf = oooO00o.OooOo0;
                } else {
                    if (typedArrayOooO0OO.hasValue(C1293ak.OooOOOO.o00OoOo)) {
                        defaultColor = Oooo0O0(context, typedArrayOooO0OO, C1293ak.OooOOOO.o00OoOo);
                    } else {
                        defaultColor = new C4991py(context, oooO00o2.OooOo0O.intValue()).OooO().getDefaultColor();
                    }
                    numValueOf = Integer.valueOf(defaultColor);
                }
                oooO00o2.OooOo0 = numValueOf;
                if (oooO00o.Oooo0OO == null) {
                    iIntValue7 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00OoO0o, 8388661);
                } else {
                    iIntValue7 = oooO00o.Oooo0OO.intValue();
                }
                oooO00o2.Oooo0OO = Integer.valueOf(iIntValue7);
                if (oooO00o.Oooo0o == null) {
                    iIntValue8 = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00Ooo00, resources.getDimensionPixelSize(C1293ak.OooO0o.o0Oo0OoO));
                } else {
                    iIntValue8 = oooO00o.Oooo0o.intValue();
                }
                oooO00o2.Oooo0o = Integer.valueOf(iIntValue8);
                if (oooO00o.Oooo0oO == null) {
                    iIntValue9 = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00OoOoo, resources.getDimensionPixelSize(C1293ak.OooO0o.o00O00o));
                } else {
                    iIntValue9 = oooO00o.Oooo0oO.intValue();
                }
                oooO00o2.Oooo0oO = Integer.valueOf(iIntValue9);
                if (oooO00o.Oooo0oo == null) {
                    iIntValue10 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00OooOo, 0);
                } else {
                    iIntValue10 = oooO00o.Oooo0oo.intValue();
                }
                oooO00o2.Oooo0oo = Integer.valueOf(iIntValue10);
                if (oooO00o.Oooo == null) {
                    iIntValue11 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00o000o, 0);
                } else {
                    iIntValue11 = oooO00o.Oooo.intValue();
                }
                oooO00o2.Oooo = Integer.valueOf(iIntValue11);
                if (oooO00o.OoooO00 == null) {
                    iIntValue12 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o0O00o0, oooO00o2.Oooo0oo.intValue());
                } else {
                    iIntValue12 = oooO00o.OoooO00.intValue();
                }
                oooO00o2.OoooO00 = Integer.valueOf(iIntValue12);
                if (oooO00o.OoooO0 == null) {
                    iIntValue13 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.oo00oO, oooO00o2.Oooo.intValue());
                } else {
                    iIntValue13 = oooO00o.OoooO0.intValue();
                }
                oooO00o2.OoooO0 = Integer.valueOf(iIntValue13);
                if (oooO00o.OoooOO0 == null) {
                    iIntValue14 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00OoooO, 0);
                } else {
                    iIntValue14 = oooO00o.OoooOO0.intValue();
                }
                oooO00o2.OoooOO0 = Integer.valueOf(iIntValue14);
                if (oooO00o.OoooO0O == null) {
                    iIntValue15 = 0;
                } else {
                    iIntValue15 = oooO00o.OoooO0O.intValue();
                }
                oooO00o2.OoooO0O = Integer.valueOf(iIntValue15);
                if (oooO00o.OoooO == null) {
                    iIntValue16 = 0;
                } else {
                    iIntValue16 = oooO00o.OoooO.intValue();
                }
                oooO00o2.OoooO = Integer.valueOf(iIntValue16);
                if (oooO00o.o000oOoO == null) {
                    zBooleanValue = typedArrayOooO0OO.getBoolean(C1293ak.OooOOOO.o00OoO00, false);
                } else {
                    zBooleanValue = oooO00o.o000oOoO.booleanValue();
                }
                oooO00o2.o000oOoO = Boolean.valueOf(zBooleanValue);
                typedArrayOooO0OO.recycle();
                if (oooO00o.Oooo000 == null) {
                    locale = oooO00o.Oooo000;
                } else if (Build.VERSION.SDK_INT >= 24) {
                    locale = Locale.getDefault(Locale.Category.FORMAT);
                } else {
                    locale = Locale.getDefault();
                }
                oooO00o2.Oooo000 = locale;
                this.OooO00o = oooO00o;
            }
            string2 = oooO00o.OooOoo0;
            oooO00o2.OooOoo0 = string2;
            oooO00o2.Oooo00O = oooO00o.Oooo00O;
            if (oooO00o.Oooo00o == null) {
                string = context.getString(C1293ak.OooOOO0.o00000oO);
            } else {
                string = oooO00o.Oooo00o;
            }
            oooO00o2.Oooo00o = string;
            if (oooO00o.Oooo0 == 0) {
                i5 = C1293ak.C1298OooOO0o.OooO00o;
            } else {
                i5 = oooO00o.Oooo0;
            }
            oooO00o2.Oooo0 = i5;
            if (oooO00o.Oooo0O0 == 0) {
                i6 = C1293ak.OooOOO0.o0000OOo;
            } else {
                i6 = oooO00o.Oooo0O0;
            }
            oooO00o2.Oooo0O0 = i6;
            if (oooO00o.Oooo0o0 != null) {
                z = false;
            }
            oooO00o2.Oooo0o0 = Boolean.valueOf(z);
            if (oooO00o.OooOooO == -2) {
                i7 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00Ooooo, -2);
            } else {
                i7 = oooO00o.OooOooO;
            }
            oooO00o2.OooOooO = i7;
            if (oooO00o.OooOooo == -2) {
                i8 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00o0000, -2);
            } else {
                i8 = oooO00o.OooOooo;
            }
            oooO00o2.OooOooo = i8;
            if (oooO00o.OooOo0o == null) {
                iIntValue = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOO, C1293ak.OooOOO.o0O000);
            } else {
                iIntValue = oooO00o.OooOo0o.intValue();
            }
            oooO00o2.OooOo0o = Integer.valueOf(iIntValue);
            if (oooO00o.OooOo == null) {
                iIntValue2 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOOO, 0);
            } else {
                iIntValue2 = oooO00o.OooOo.intValue();
            }
            oooO00o2.OooOo = Integer.valueOf(iIntValue2);
            if (oooO00o.OooOoO0 == null) {
                iIntValue3 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OooO0, C1293ak.OooOOO.o0O000);
            } else {
                iIntValue3 = oooO00o.OooOoO0.intValue();
            }
            oooO00o2.OooOoO0 = Integer.valueOf(iIntValue3);
            if (oooO00o.OooOoO == null) {
                iIntValue4 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OooO, 0);
            } else {
                iIntValue4 = oooO00o.OooOoO.intValue();
            }
            oooO00o2.OooOoO = Integer.valueOf(iIntValue4);
            if (oooO00o.OooOo00 == null) {
                iIntValue5 = Oooo0O0(context, typedArrayOooO0OO, C1293ak.OooOOOO.o00OoO0);
            } else {
                iIntValue5 = oooO00o.OooOo00.intValue();
            }
            oooO00o2.OooOo00 = Integer.valueOf(iIntValue5);
            if (oooO00o.OooOo0O == null) {
                iIntValue6 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOo0, C1293ak.OooOOO.o0OOO00);
            } else {
                iIntValue6 = oooO00o.OooOo0O.intValue();
            }
            oooO00o2.OooOo0O = Integer.valueOf(iIntValue6);
            if (oooO00o.OooOo0 != null) {
                numValueOf = oooO00o.OooOo0;
            } else {
                if (typedArrayOooO0OO.hasValue(C1293ak.OooOOOO.o00OoOo)) {
                    defaultColor = Oooo0O0(context, typedArrayOooO0OO, C1293ak.OooOOOO.o00OoOo);
                } else {
                    defaultColor = new C4991py(context, oooO00o2.OooOo0O.intValue()).OooO().getDefaultColor();
                }
                numValueOf = Integer.valueOf(defaultColor);
            }
            oooO00o2.OooOo0 = numValueOf;
            if (oooO00o.Oooo0OO == null) {
                iIntValue7 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00OoO0o, 8388661);
            } else {
                iIntValue7 = oooO00o.Oooo0OO.intValue();
            }
            oooO00o2.Oooo0OO = Integer.valueOf(iIntValue7);
            if (oooO00o.Oooo0o == null) {
                iIntValue8 = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00Ooo00, resources.getDimensionPixelSize(C1293ak.OooO0o.o0Oo0OoO));
            } else {
                iIntValue8 = oooO00o.Oooo0o.intValue();
            }
            oooO00o2.Oooo0o = Integer.valueOf(iIntValue8);
            if (oooO00o.Oooo0oO == null) {
                iIntValue9 = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00OoOoo, resources.getDimensionPixelSize(C1293ak.OooO0o.o00O00o));
            } else {
                iIntValue9 = oooO00o.Oooo0oO.intValue();
            }
            oooO00o2.Oooo0oO = Integer.valueOf(iIntValue9);
            if (oooO00o.Oooo0oo == null) {
                iIntValue10 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00OooOo, 0);
            } else {
                iIntValue10 = oooO00o.Oooo0oo.intValue();
            }
            oooO00o2.Oooo0oo = Integer.valueOf(iIntValue10);
            if (oooO00o.Oooo == null) {
                iIntValue11 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00o000o, 0);
            } else {
                iIntValue11 = oooO00o.Oooo.intValue();
            }
            oooO00o2.Oooo = Integer.valueOf(iIntValue11);
            if (oooO00o.OoooO00 == null) {
                iIntValue12 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o0O00o0, oooO00o2.Oooo0oo.intValue());
            } else {
                iIntValue12 = oooO00o.OoooO00.intValue();
            }
            oooO00o2.OoooO00 = Integer.valueOf(iIntValue12);
            if (oooO00o.OoooO0 == null) {
                iIntValue13 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.oo00oO, oooO00o2.Oooo.intValue());
            } else {
                iIntValue13 = oooO00o.OoooO0.intValue();
            }
            oooO00o2.OoooO0 = Integer.valueOf(iIntValue13);
            if (oooO00o.OoooOO0 == null) {
                iIntValue14 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00OoooO, 0);
            } else {
                iIntValue14 = oooO00o.OoooOO0.intValue();
            }
            oooO00o2.OoooOO0 = Integer.valueOf(iIntValue14);
            if (oooO00o.OoooO0O == null) {
                iIntValue15 = 0;
            } else {
                iIntValue15 = oooO00o.OoooO0O.intValue();
            }
            oooO00o2.OoooO0O = Integer.valueOf(iIntValue15);
            if (oooO00o.OoooO == null) {
                iIntValue16 = 0;
            } else {
                iIntValue16 = oooO00o.OoooO.intValue();
            }
            oooO00o2.OoooO = Integer.valueOf(iIntValue16);
            if (oooO00o.o000oOoO == null) {
                zBooleanValue = typedArrayOooO0OO.getBoolean(C1293ak.OooOOOO.o00OoO00, false);
            } else {
                zBooleanValue = oooO00o.o000oOoO.booleanValue();
            }
            oooO00o2.o000oOoO = Boolean.valueOf(zBooleanValue);
            typedArrayOooO0OO.recycle();
            if (oooO00o.Oooo000 == null) {
                locale = oooO00o.Oooo000;
            } else if (Build.VERSION.SDK_INT >= 24) {
                locale = Locale.getDefault(Locale.Category.FORMAT);
            } else {
                locale = Locale.getDefault();
            }
            oooO00o2.Oooo000 = locale;
            this.OooO00o = oooO00o;
        }
        i4 = oooO00o.OooOoo;
        oooO00o2.OooOoo = i4;
        if (oooO00o.OooOoo0 != null) {
            if (typedArrayOooO0OO.hasValue(C1293ak.OooOOOO.o00OoOOo)) {
            }
            oooO00o2.Oooo00O = oooO00o.Oooo00O;
            if (oooO00o.Oooo00o == null) {
                string = context.getString(C1293ak.OooOOO0.o00000oO);
            } else {
                string = oooO00o.Oooo00o;
            }
            oooO00o2.Oooo00o = string;
            if (oooO00o.Oooo0 == 0) {
                i5 = C1293ak.C1298OooOO0o.OooO00o;
            } else {
                i5 = oooO00o.Oooo0;
            }
            oooO00o2.Oooo0 = i5;
            if (oooO00o.Oooo0O0 == 0) {
                i6 = C1293ak.OooOOO0.o0000OOo;
            } else {
                i6 = oooO00o.Oooo0O0;
            }
            oooO00o2.Oooo0O0 = i6;
            if (oooO00o.Oooo0o0 != null) {
                z = false;
            }
            oooO00o2.Oooo0o0 = Boolean.valueOf(z);
            if (oooO00o.OooOooO == -2) {
                i7 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00Ooooo, -2);
            } else {
                i7 = oooO00o.OooOooO;
            }
            oooO00o2.OooOooO = i7;
            if (oooO00o.OooOooo == -2) {
                i8 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00o0000, -2);
            } else {
                i8 = oooO00o.OooOooo;
            }
            oooO00o2.OooOooo = i8;
            if (oooO00o.OooOo0o == null) {
                iIntValue = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOO, C1293ak.OooOOO.o0O000);
            } else {
                iIntValue = oooO00o.OooOo0o.intValue();
            }
            oooO00o2.OooOo0o = Integer.valueOf(iIntValue);
            if (oooO00o.OooOo == null) {
                iIntValue2 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOOO, 0);
            } else {
                iIntValue2 = oooO00o.OooOo.intValue();
            }
            oooO00o2.OooOo = Integer.valueOf(iIntValue2);
            if (oooO00o.OooOoO0 == null) {
                iIntValue3 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OooO0, C1293ak.OooOOO.o0O000);
            } else {
                iIntValue3 = oooO00o.OooOoO0.intValue();
            }
            oooO00o2.OooOoO0 = Integer.valueOf(iIntValue3);
            if (oooO00o.OooOoO == null) {
                iIntValue4 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OooO, 0);
            } else {
                iIntValue4 = oooO00o.OooOoO.intValue();
            }
            oooO00o2.OooOoO = Integer.valueOf(iIntValue4);
            if (oooO00o.OooOo00 == null) {
                iIntValue5 = Oooo0O0(context, typedArrayOooO0OO, C1293ak.OooOOOO.o00OoO0);
            } else {
                iIntValue5 = oooO00o.OooOo00.intValue();
            }
            oooO00o2.OooOo00 = Integer.valueOf(iIntValue5);
            if (oooO00o.OooOo0O == null) {
                iIntValue6 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOo0, C1293ak.OooOOO.o0OOO00);
            } else {
                iIntValue6 = oooO00o.OooOo0O.intValue();
            }
            oooO00o2.OooOo0O = Integer.valueOf(iIntValue6);
            if (oooO00o.OooOo0 != null) {
                numValueOf = oooO00o.OooOo0;
            } else {
                if (typedArrayOooO0OO.hasValue(C1293ak.OooOOOO.o00OoOo)) {
                    defaultColor = Oooo0O0(context, typedArrayOooO0OO, C1293ak.OooOOOO.o00OoOo);
                } else {
                    defaultColor = new C4991py(context, oooO00o2.OooOo0O.intValue()).OooO().getDefaultColor();
                }
                numValueOf = Integer.valueOf(defaultColor);
            }
            oooO00o2.OooOo0 = numValueOf;
            if (oooO00o.Oooo0OO == null) {
                iIntValue7 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00OoO0o, 8388661);
            } else {
                iIntValue7 = oooO00o.Oooo0OO.intValue();
            }
            oooO00o2.Oooo0OO = Integer.valueOf(iIntValue7);
            if (oooO00o.Oooo0o == null) {
                iIntValue8 = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00Ooo00, resources.getDimensionPixelSize(C1293ak.OooO0o.o0Oo0OoO));
            } else {
                iIntValue8 = oooO00o.Oooo0o.intValue();
            }
            oooO00o2.Oooo0o = Integer.valueOf(iIntValue8);
            if (oooO00o.Oooo0oO == null) {
                iIntValue9 = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00OoOoo, resources.getDimensionPixelSize(C1293ak.OooO0o.o00O00o));
            } else {
                iIntValue9 = oooO00o.Oooo0oO.intValue();
            }
            oooO00o2.Oooo0oO = Integer.valueOf(iIntValue9);
            if (oooO00o.Oooo0oo == null) {
                iIntValue10 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00OooOo, 0);
            } else {
                iIntValue10 = oooO00o.Oooo0oo.intValue();
            }
            oooO00o2.Oooo0oo = Integer.valueOf(iIntValue10);
            if (oooO00o.Oooo == null) {
                iIntValue11 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00o000o, 0);
            } else {
                iIntValue11 = oooO00o.Oooo.intValue();
            }
            oooO00o2.Oooo = Integer.valueOf(iIntValue11);
            if (oooO00o.OoooO00 == null) {
                iIntValue12 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o0O00o0, oooO00o2.Oooo0oo.intValue());
            } else {
                iIntValue12 = oooO00o.OoooO00.intValue();
            }
            oooO00o2.OoooO00 = Integer.valueOf(iIntValue12);
            if (oooO00o.OoooO0 == null) {
                iIntValue13 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.oo00oO, oooO00o2.Oooo.intValue());
            } else {
                iIntValue13 = oooO00o.OoooO0.intValue();
            }
            oooO00o2.OoooO0 = Integer.valueOf(iIntValue13);
            if (oooO00o.OoooOO0 == null) {
                iIntValue14 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00OoooO, 0);
            } else {
                iIntValue14 = oooO00o.OoooOO0.intValue();
            }
            oooO00o2.OoooOO0 = Integer.valueOf(iIntValue14);
            if (oooO00o.OoooO0O == null) {
                iIntValue15 = 0;
            } else {
                iIntValue15 = oooO00o.OoooO0O.intValue();
            }
            oooO00o2.OoooO0O = Integer.valueOf(iIntValue15);
            if (oooO00o.OoooO == null) {
                iIntValue16 = 0;
            } else {
                iIntValue16 = oooO00o.OoooO.intValue();
            }
            oooO00o2.OoooO = Integer.valueOf(iIntValue16);
            if (oooO00o.o000oOoO == null) {
                zBooleanValue = typedArrayOooO0OO.getBoolean(C1293ak.OooOOOO.o00OoO00, false);
            } else {
                zBooleanValue = oooO00o.o000oOoO.booleanValue();
            }
            oooO00o2.o000oOoO = Boolean.valueOf(zBooleanValue);
            typedArrayOooO0OO.recycle();
            if (oooO00o.Oooo000 == null) {
                locale = oooO00o.Oooo000;
            } else if (Build.VERSION.SDK_INT >= 24) {
                locale = Locale.getDefault(Locale.Category.FORMAT);
            } else {
                locale = Locale.getDefault();
            }
            oooO00o2.Oooo000 = locale;
            this.OooO00o = oooO00o;
        }
        string2 = oooO00o.OooOoo0;
        oooO00o2.OooOoo0 = string2;
        oooO00o2.Oooo00O = oooO00o.Oooo00O;
        if (oooO00o.Oooo00o == null) {
            string = context.getString(C1293ak.OooOOO0.o00000oO);
        } else {
            string = oooO00o.Oooo00o;
        }
        oooO00o2.Oooo00o = string;
        if (oooO00o.Oooo0 == 0) {
            i5 = C1293ak.C1298OooOO0o.OooO00o;
        } else {
            i5 = oooO00o.Oooo0;
        }
        oooO00o2.Oooo0 = i5;
        if (oooO00o.Oooo0O0 == 0) {
            i6 = C1293ak.OooOOO0.o0000OOo;
        } else {
            i6 = oooO00o.Oooo0O0;
        }
        oooO00o2.Oooo0O0 = i6;
        if (oooO00o.Oooo0o0 != null) {
            z = false;
        }
        oooO00o2.Oooo0o0 = Boolean.valueOf(z);
        if (oooO00o.OooOooO == -2) {
            i7 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00Ooooo, -2);
        } else {
            i7 = oooO00o.OooOooO;
        }
        oooO00o2.OooOooO = i7;
        if (oooO00o.OooOooo == -2) {
            i8 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00o0000, -2);
        } else {
            i8 = oooO00o.OooOooo;
        }
        oooO00o2.OooOooo = i8;
        if (oooO00o.OooOo0o == null) {
            iIntValue = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOO, C1293ak.OooOOO.o0O000);
        } else {
            iIntValue = oooO00o.OooOo0o.intValue();
        }
        oooO00o2.OooOo0o = Integer.valueOf(iIntValue);
        if (oooO00o.OooOo == null) {
            iIntValue2 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOOO, 0);
        } else {
            iIntValue2 = oooO00o.OooOo.intValue();
        }
        oooO00o2.OooOo = Integer.valueOf(iIntValue2);
        if (oooO00o.OooOoO0 == null) {
            iIntValue3 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OooO0, C1293ak.OooOOO.o0O000);
        } else {
            iIntValue3 = oooO00o.OooOoO0.intValue();
        }
        oooO00o2.OooOoO0 = Integer.valueOf(iIntValue3);
        if (oooO00o.OooOoO == null) {
            iIntValue4 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OooO, 0);
        } else {
            iIntValue4 = oooO00o.OooOoO.intValue();
        }
        oooO00o2.OooOoO = Integer.valueOf(iIntValue4);
        if (oooO00o.OooOo00 == null) {
            iIntValue5 = Oooo0O0(context, typedArrayOooO0OO, C1293ak.OooOOOO.o00OoO0);
        } else {
            iIntValue5 = oooO00o.OooOo00.intValue();
        }
        oooO00o2.OooOo00 = Integer.valueOf(iIntValue5);
        if (oooO00o.OooOo0O == null) {
            iIntValue6 = typedArrayOooO0OO.getResourceId(C1293ak.OooOOOO.o00OoOo0, C1293ak.OooOOO.o0OOO00);
        } else {
            iIntValue6 = oooO00o.OooOo0O.intValue();
        }
        oooO00o2.OooOo0O = Integer.valueOf(iIntValue6);
        if (oooO00o.OooOo0 != null) {
            numValueOf = oooO00o.OooOo0;
        } else {
            if (typedArrayOooO0OO.hasValue(C1293ak.OooOOOO.o00OoOo)) {
                defaultColor = Oooo0O0(context, typedArrayOooO0OO, C1293ak.OooOOOO.o00OoOo);
            } else {
                defaultColor = new C4991py(context, oooO00o2.OooOo0O.intValue()).OooO().getDefaultColor();
            }
            numValueOf = Integer.valueOf(defaultColor);
        }
        oooO00o2.OooOo0 = numValueOf;
        if (oooO00o.Oooo0OO == null) {
            iIntValue7 = typedArrayOooO0OO.getInt(C1293ak.OooOOOO.o00OoO0o, 8388661);
        } else {
            iIntValue7 = oooO00o.Oooo0OO.intValue();
        }
        oooO00o2.Oooo0OO = Integer.valueOf(iIntValue7);
        if (oooO00o.Oooo0o == null) {
            iIntValue8 = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00Ooo00, resources.getDimensionPixelSize(C1293ak.OooO0o.o0Oo0OoO));
        } else {
            iIntValue8 = oooO00o.Oooo0o.intValue();
        }
        oooO00o2.Oooo0o = Integer.valueOf(iIntValue8);
        if (oooO00o.Oooo0oO == null) {
            iIntValue9 = typedArrayOooO0OO.getDimensionPixelSize(C1293ak.OooOOOO.o00OoOoo, resources.getDimensionPixelSize(C1293ak.OooO0o.o00O00o));
        } else {
            iIntValue9 = oooO00o.Oooo0oO.intValue();
        }
        oooO00o2.Oooo0oO = Integer.valueOf(iIntValue9);
        if (oooO00o.Oooo0oo == null) {
            iIntValue10 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00OooOo, 0);
        } else {
            iIntValue10 = oooO00o.Oooo0oo.intValue();
        }
        oooO00o2.Oooo0oo = Integer.valueOf(iIntValue10);
        if (oooO00o.Oooo == null) {
            iIntValue11 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00o000o, 0);
        } else {
            iIntValue11 = oooO00o.Oooo.intValue();
        }
        oooO00o2.Oooo = Integer.valueOf(iIntValue11);
        if (oooO00o.OoooO00 == null) {
            iIntValue12 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o0O00o0, oooO00o2.Oooo0oo.intValue());
        } else {
            iIntValue12 = oooO00o.OoooO00.intValue();
        }
        oooO00o2.OoooO00 = Integer.valueOf(iIntValue12);
        if (oooO00o.OoooO0 == null) {
            iIntValue13 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.oo00oO, oooO00o2.Oooo.intValue());
        } else {
            iIntValue13 = oooO00o.OoooO0.intValue();
        }
        oooO00o2.OoooO0 = Integer.valueOf(iIntValue13);
        if (oooO00o.OoooOO0 == null) {
            iIntValue14 = typedArrayOooO0OO.getDimensionPixelOffset(C1293ak.OooOOOO.o00OoooO, 0);
        } else {
            iIntValue14 = oooO00o.OoooOO0.intValue();
        }
        oooO00o2.OoooOO0 = Integer.valueOf(iIntValue14);
        if (oooO00o.OoooO0O == null) {
            iIntValue15 = 0;
        } else {
            iIntValue15 = oooO00o.OoooO0O.intValue();
        }
        oooO00o2.OoooO0O = Integer.valueOf(iIntValue15);
        if (oooO00o.OoooO == null) {
            iIntValue16 = 0;
        } else {
            iIntValue16 = oooO00o.OoooO.intValue();
        }
        oooO00o2.OoooO = Integer.valueOf(iIntValue16);
        if (oooO00o.o000oOoO == null) {
            zBooleanValue = typedArrayOooO0OO.getBoolean(C1293ak.OooOOOO.o00OoO00, false);
        } else {
            zBooleanValue = oooO00o.o000oOoO.booleanValue();
        }
        oooO00o2.o000oOoO = Boolean.valueOf(zBooleanValue);
        typedArrayOooO0OO.recycle();
        if (oooO00o.Oooo000 == null) {
            locale = oooO00o.Oooo000;
        } else if (Build.VERSION.SDK_INT >= 24) {
            locale = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            locale = Locale.getDefault();
        }
        oooO00o2.Oooo000 = locale;
        this.OooO00o = oooO00o;
    }

    public static int Oooo0O0(Context context, @InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i) {
        return C1795i5.OooO00o(context, typedArray, i).getDefaultColor();
    }

    @InterfaceC5553yi
    public int OooO() {
        return this.OooO0O0.Oooo0o.intValue();
    }

    public void OooO00o() {
        Oooooo0(-1);
    }

    public void OooO0O0() {
        OoooooO(null);
    }

    public final TypedArray OooO0OO(Context context, @EK int i, @InterfaceC2615o0O00Ooo int i2, @InterfaceC5439ww int i3) {
        AttributeSet attributeSet;
        int styleAttribute;
        if (i != 0) {
            AttributeSet attributeSetOooOO0O = C3630oOOOoOOo.OooOO0O(context, i, OooOO0o);
            styleAttribute = attributeSetOooOO0O.getStyleAttribute();
            attributeSet = attributeSetOooOO0O;
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        return Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.o00Oo, i2, styleAttribute == 0 ? i3 : styleAttribute, new int[0]);
    }

    @InterfaceC3525oOO0oO00(unit = 1)
    public int OooO0Oo() {
        return this.OooO0O0.OoooO0O.intValue();
    }

    public int OooO0o() {
        return this.OooO0O0.OooOoOO;
    }

    @InterfaceC3525oOO0oO00(unit = 1)
    public int OooO0o0() {
        return this.OooO0O0.OoooO.intValue();
    }

    @InterfaceC3158oO0000O
    public int OooO0oO() {
        return this.OooO0O0.OooOo00.intValue();
    }

    public int OooO0oo() {
        return this.OooO0O0.Oooo0OO.intValue();
    }

    public int OooOO0() {
        return this.OooO0O0.OooOo.intValue();
    }

    public int OooOO0O() {
        return this.OooO0O0.OooOo0o.intValue();
    }

    @InterfaceC3158oO0000O
    public int OooOO0o() {
        return this.OooO0O0.OooOo0.intValue();
    }

    public int OooOOO() {
        return this.OooO0O0.OooOoO.intValue();
    }

    @InterfaceC5553yi
    public int OooOOO0() {
        return this.OooO0O0.Oooo0oO.intValue();
    }

    public int OooOOOO() {
        return this.OooO0O0.OooOoO0.intValue();
    }

    @InterfaceC1513dw
    public int OooOOOo() {
        return this.OooO0O0.Oooo0O0;
    }

    public CharSequence OooOOo() {
        return this.OooO0O0.Oooo00o;
    }

    public CharSequence OooOOo0() {
        return this.OooO0O0.Oooo00O;
    }

    @InterfaceC2063lg
    public int OooOOoo() {
        return this.OooO0O0.Oooo0;
    }

    public int OooOo() {
        return this.OooO0O0.OooOooo;
    }

    @InterfaceC3525oOO0oO00(unit = 1)
    public int OooOo0() {
        return this.OooO0O0.Oooo0oo.intValue();
    }

    @InterfaceC3525oOO0oO00(unit = 1)
    public int OooOo00() {
        return this.OooO0O0.OoooO00.intValue();
    }

    @InterfaceC3525oOO0oO00(unit = 1)
    public int OooOo0O() {
        return this.OooO0O0.OoooOO0.intValue();
    }

    public int OooOo0o() {
        return this.OooO0O0.OooOooO;
    }

    public Locale OooOoO() {
        return this.OooO0O0.Oooo000;
    }

    public int OooOoO0() {
        return this.OooO0O0.OooOoo;
    }

    public OooO00o OooOoOO() {
        return this.OooO00o;
    }

    @InterfaceC5439ww
    public int OooOoo() {
        return this.OooO0O0.OooOo0O.intValue();
    }

    public String OooOoo0() {
        return this.OooO0O0.OooOoo0;
    }

    @InterfaceC3525oOO0oO00(unit = 1)
    public int OooOooO() {
        return this.OooO0O0.OoooO0.intValue();
    }

    @InterfaceC3525oOO0oO00(unit = 1)
    public int OooOooo() {
        return this.OooO0O0.Oooo.intValue();
    }

    public void Oooo(int i) {
        this.OooO00o.Oooo0OO = Integer.valueOf(i);
        this.OooO0O0.Oooo0OO = Integer.valueOf(i);
    }

    public boolean Oooo0() {
        return this.OooO0O0.Oooo0o0.booleanValue();
    }

    public boolean Oooo000() {
        return this.OooO0O0.OooOoo != -1;
    }

    public boolean Oooo00O() {
        return this.OooO0O0.OooOoo0 != null;
    }

    public boolean Oooo00o() {
        return this.OooO0O0.o000oOoO.booleanValue();
    }

    public void Oooo0OO(@InterfaceC3525oOO0oO00(unit = 1) int i) {
        this.OooO00o.OoooO0O = Integer.valueOf(i);
        this.OooO0O0.OoooO0O = Integer.valueOf(i);
    }

    public void Oooo0o(int i) {
        this.OooO00o.OooOoOO = i;
        this.OooO0O0.OooOoOO = i;
    }

    public void Oooo0o0(@InterfaceC3525oOO0oO00(unit = 1) int i) {
        this.OooO00o.OoooO = Integer.valueOf(i);
        this.OooO0O0.OoooO = Integer.valueOf(i);
    }

    public void Oooo0oO(boolean z) {
        this.OooO00o.o000oOoO = Boolean.valueOf(z);
        this.OooO0O0.o000oOoO = Boolean.valueOf(z);
    }

    public void Oooo0oo(@InterfaceC3158oO0000O int i) {
        this.OooO00o.OooOo00 = Integer.valueOf(i);
        this.OooO0O0.OooOo00 = Integer.valueOf(i);
    }

    public void OoooO(@InterfaceC3158oO0000O int i) {
        this.OooO00o.OooOo0 = Integer.valueOf(i);
        this.OooO0O0.OooOo0 = Integer.valueOf(i);
    }

    public void OoooO0(int i) {
        this.OooO00o.OooOo = Integer.valueOf(i);
        this.OooO0O0.OooOo = Integer.valueOf(i);
    }

    public void OoooO00(@InterfaceC5553yi int i) {
        this.OooO00o.Oooo0o = Integer.valueOf(i);
        this.OooO0O0.Oooo0o = Integer.valueOf(i);
    }

    public void OoooO0O(int i) {
        this.OooO00o.OooOo0o = Integer.valueOf(i);
        this.OooO0O0.OooOo0o = Integer.valueOf(i);
    }

    public void OoooOO0(@InterfaceC5553yi int i) {
        this.OooO00o.Oooo0oO = Integer.valueOf(i);
        this.OooO0O0.Oooo0oO = Integer.valueOf(i);
    }

    public void OoooOOO(int i) {
        this.OooO00o.OooOoO0 = Integer.valueOf(i);
        this.OooO0O0.OooOoO0 = Integer.valueOf(i);
    }

    public void OoooOOo(@InterfaceC1513dw int i) {
        this.OooO00o.Oooo0O0 = i;
        this.OooO0O0.Oooo0O0 = i;
    }

    public void OoooOo0(CharSequence charSequence) {
        this.OooO00o.Oooo00O = charSequence;
        this.OooO0O0.Oooo00O = charSequence;
    }

    public void OoooOoO(CharSequence charSequence) {
        this.OooO00o.Oooo00o = charSequence;
        this.OooO0O0.Oooo00o = charSequence;
    }

    public void OoooOoo(@InterfaceC2063lg int i) {
        this.OooO00o.Oooo0 = i;
        this.OooO0O0.Oooo0 = i;
    }

    public void Ooooo00(@InterfaceC3525oOO0oO00(unit = 1) int i) {
        this.OooO00o.OoooO00 = Integer.valueOf(i);
        this.OooO0O0.OoooO00 = Integer.valueOf(i);
    }

    public void Ooooo0o(@InterfaceC3525oOO0oO00(unit = 1) int i) {
        this.OooO00o.Oooo0oo = Integer.valueOf(i);
        this.OooO0O0.Oooo0oo = Integer.valueOf(i);
    }

    public void OooooO0(@InterfaceC3525oOO0oO00(unit = 1) int i) {
        this.OooO00o.OoooOO0 = Integer.valueOf(i);
        this.OooO0O0.OoooOO0 = Integer.valueOf(i);
    }

    public void OooooOO(int i) {
        this.OooO00o.OooOooO = i;
        this.OooO0O0.OooOooO = i;
    }

    public void OooooOo(int i) {
        this.OooO00o.OooOooo = i;
        this.OooO0O0.OooOooo = i;
    }

    public void Oooooo(Locale locale) {
        this.OooO00o.Oooo000 = locale;
        this.OooO0O0.Oooo000 = locale;
    }

    public void Oooooo0(int i) {
        this.OooO00o.OooOoo = i;
        this.OooO0O0.OooOoo = i;
    }

    public void OoooooO(String str) {
        this.OooO00o.OooOoo0 = str;
        this.OooO0O0.OooOoo0 = str;
    }

    public void Ooooooo(@InterfaceC5439ww int i) {
        this.OooO00o.OooOo0O = Integer.valueOf(i);
        this.OooO0O0.OooOo0O = Integer.valueOf(i);
    }

    public void o000oOoO(int i) {
        this.OooO00o.OooOoO = Integer.valueOf(i);
        this.OooO0O0.OooOoO = Integer.valueOf(i);
    }

    public void o00O0O(boolean z) {
        this.OooO00o.Oooo0o0 = Boolean.valueOf(z);
        this.OooO0O0.Oooo0o0 = Boolean.valueOf(z);
    }

    public void o0OoOo0(@InterfaceC3525oOO0oO00(unit = 1) int i) {
        this.OooO00o.OoooO0 = Integer.valueOf(i);
        this.OooO0O0.OoooO0 = Integer.valueOf(i);
    }

    public void ooOO(@InterfaceC3525oOO0oO00(unit = 1) int i) {
        this.OooO00o.Oooo = Integer.valueOf(i);
        this.OooO0O0.Oooo = Integer.valueOf(i);
    }
}
