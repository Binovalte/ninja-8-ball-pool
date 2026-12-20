package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.WE;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0383OooO0Oo implements com.google.android.material.datepicker.OooO00o.OooO0OO {
    public static final Parcelable.Creator<C0383OooO0Oo> CREATOR = new OooO00o();
    public final long OooOOoo;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0Oo$OooO00o */
    public class OooO00o implements Parcelable.Creator<C0383OooO0Oo> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C0383OooO0Oo createFromParcel(@InterfaceC1485da Parcel parcel) {
            return new C0383OooO0Oo(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C0383OooO0Oo[] newArray(int i) {
            return new C0383OooO0Oo[i];
        }
    }

    public C0383OooO0Oo(long j) {
        this.OooOOoo = j;
    }

    @InterfaceC1485da
    public static C0383OooO0Oo OooO00o(long j) {
        return new C0383OooO0Oo(j);
    }

    @InterfaceC1485da
    public static C0383OooO0Oo OooO0O0() {
        return OooO00o(WE.OooOo0O().getTimeInMillis());
    }

    @Override // com.google.android.material.datepicker.OooO00o.OooO0OO
    public boolean OooOOo0(long j) {
        return j <= this.OooOOoo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0383OooO0Oo) && this.OooOOoo == ((C0383OooO0Oo) obj).OooOOoo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.OooOOoo)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        parcel.writeLong(this.OooOOoo);
    }

    public /* synthetic */ C0383OooO0Oo(long j, OooO00o oooO00o) {
        this(j);
    }
}
