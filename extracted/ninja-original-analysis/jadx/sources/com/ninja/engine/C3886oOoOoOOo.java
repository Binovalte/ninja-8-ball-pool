package com.ninja.engine;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.ninja.engine.oOoOoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3886oOoOoOOo extends AbstractC0874OooOOo {
    public static final Parcelable.Creator<C3886oOoOoOOo> CREATOR = new OooO00o();

    @InterfaceC1485da
    public final C1714gt<String, Bundle> OooOo0;

    /* JADX INFO: renamed from: com.ninja.engine.oOoOoOOo$OooO00o */
    public class OooO00o implements Parcelable.ClassLoaderCreator<C3886oOoOoOOo> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        @InterfaceC0711Ka
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C3886oOoOoOOo createFromParcel(@InterfaceC1485da Parcel parcel) {
            return new C3886oOoOoOOo(parcel, null, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C3886oOoOoOOo createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            return new C3886oOoOoOOo(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public C3886oOoOoOOo[] newArray(int i) {
            return new C3886oOoOoOOo[i];
        }
    }

    public C3886oOoOoOOo(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i = parcel.readInt();
        String[] strArr = new String[i];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.OooOo0 = new C1714gt<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.OooOo0.put(strArr[i2], bundleArr[i2]);
        }
    }

    @InterfaceC1485da
    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.OooOo0 + "}";
    }

    @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        int size = this.OooOo0.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = this.OooOo0.OooO(i2);
            bundleArr[i2] = this.OooOo0.OooOOO0(i2);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public /* synthetic */ C3886oOoOoOOo(Parcel parcel, ClassLoader classLoader, OooO00o oooO00o) {
        this(parcel, classLoader);
    }

    public C3886oOoOoOOo(Parcelable parcelable) {
        super(parcelable);
        this.OooOo0 = new C1714gt<>();
    }
}
