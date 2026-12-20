package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.ninja.engine.o000OoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C2315o000OoOO implements Parcelable {

    @InterfaceC1485da
    public static final Parcelable.Creator<C2315o000OoOO> CREATOR = new OooO00o();
    public final int OooOOoo;

    @InterfaceC0711Ka
    public final Intent OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.o000OoOO$OooO00o */
    public class OooO00o implements Parcelable.Creator<C2315o000OoOO> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C2315o000OoOO createFromParcel(@InterfaceC1485da Parcel parcel) {
            return new C2315o000OoOO(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C2315o000OoOO[] newArray(int i) {
            return new C2315o000OoOO[i];
        }
    }

    public C2315o000OoOO(int i, @InterfaceC0711Ka Intent intent) {
        this.OooOOoo = i;
        this.OooOo00 = intent;
    }

    @InterfaceC1485da
    public static String OooO0oO(int i) {
        if (i != -1) {
            return i != 0 ? String.valueOf(i) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    @InterfaceC0711Ka
    public Intent OooO00o() {
        return this.OooOo00;
    }

    public int OooO0O0() {
        return this.OooOOoo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + OooO0oO(this.OooOOoo) + ", data=" + this.OooOo00 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        parcel.writeInt(this.OooOOoo);
        parcel.writeInt(this.OooOo00 == null ? 0 : 1);
        Intent intent = this.OooOo00;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }

    public C2315o000OoOO(Parcel parcel) {
        this.OooOOoo = parcel.readInt();
        this.OooOo00 = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
