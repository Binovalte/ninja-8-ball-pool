package com.ninja.engine;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.zz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5637zz implements Parcelable {
    public static final Parcelable.Creator<C5637zz> CREATOR = new OooO00o();
    public static final String OooOoO = "%02d";
    public static final String OooOoOO = "%d";
    public final F5 OooOOoo;
    public int OooOo;
    public final int OooOo0;
    public final F5 OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public int OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.zz$OooO00o */
    public class OooO00o implements Parcelable.Creator<C5637zz> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C5637zz createFromParcel(Parcel parcel) {
            return new C5637zz(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C5637zz[] newArray(int i) {
            return new C5637zz[i];
        }
    }

    public C5637zz() {
        this(0);
    }

    @InterfaceC0711Ka
    public static String OooO00o(Resources resources, CharSequence charSequence) {
        return OooO0O0(resources, charSequence, OooOoO);
    }

    @InterfaceC0711Ka
    public static String OooO0O0(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static int OooOO0o(int i) {
        return i >= 12 ? 1 : 0;
    }

    public F5 OooO() {
        return this.OooOo00;
    }

    @InterfaceC1513dw
    public int OooO0oO() {
        return this.OooOo0 == 1 ? C1293ak.OooOOO0.o00oO0O : C1293ak.OooOOO0.o0ooOOo;
    }

    public int OooO0oo() {
        if (this.OooOo0 == 1) {
            return this.OooOo0O % 24;
        }
        int i = this.OooOo0O;
        if (i % 12 == 0) {
            return 12;
        }
        return this.OooOoO0 == 1 ? i - 12 : i;
    }

    public F5 OooOO0O() {
        return this.OooOOoo;
    }

    public void OooOOO0(int i) {
        if (this.OooOo0 == 1) {
            this.OooOo0O = i;
        } else {
            this.OooOo0O = (i % 12) + (this.OooOoO0 != 1 ? 0 : 12);
        }
    }

    public void OooOOo(int i) {
        this.OooOoO0 = OooOO0o(i);
        this.OooOo0O = i;
    }

    public void OooOo(@InterfaceC4663ooOoOooO(from = 0, to = 59) int i) {
        this.OooOo0o = i % 60;
    }

    public void OooOoO0(int i) {
        int i2;
        if (i != this.OooOoO0) {
            this.OooOoO0 = i;
            int i3 = this.OooOo0O;
            if (i3 < 12 && i == 1) {
                i2 = i3 + 12;
            } else if (i3 < 12 || i != 0) {
                return;
            } else {
                i2 = i3 - 12;
            }
            this.OooOo0O = i2;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5637zz)) {
            return false;
        }
        C5637zz c5637zz = (C5637zz) obj;
        return this.OooOo0O == c5637zz.OooOo0O && this.OooOo0o == c5637zz.OooOo0o && this.OooOo0 == c5637zz.OooOo0 && this.OooOo == c5637zz.OooOo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.OooOo0), Integer.valueOf(this.OooOo0O), Integer.valueOf(this.OooOo0o), Integer.valueOf(this.OooOo)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.OooOo0O);
        parcel.writeInt(this.OooOo0o);
        parcel.writeInt(this.OooOo);
        parcel.writeInt(this.OooOo0);
    }

    public C5637zz(int i) {
        this(0, 0, 10, i);
    }

    public C5637zz(int i, int i2, int i3, int i4) {
        this.OooOo0O = i;
        this.OooOo0o = i2;
        this.OooOo = i3;
        this.OooOo0 = i4;
        this.OooOoO0 = OooOO0o(i);
        this.OooOOoo = new F5(59);
        this.OooOo00 = new F5(i4 == 1 ? 23 : 12);
    }

    public C5637zz(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
