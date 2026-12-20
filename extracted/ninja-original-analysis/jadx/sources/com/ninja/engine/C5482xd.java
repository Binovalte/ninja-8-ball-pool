package com.ninja.engine;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: com.ninja.engine.xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5482xd extends SparseBooleanArray implements Parcelable {
    public static final Parcelable.Creator<C5482xd> CREATOR = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.xd$OooO00o */
    public class OooO00o implements Parcelable.Creator<C5482xd> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C5482xd createFromParcel(@InterfaceC1485da Parcel parcel) {
            int i = parcel.readInt();
            C5482xd c5482xd = new C5482xd(i);
            int[] iArr = new int[i];
            boolean[] zArr = new boolean[i];
            parcel.readIntArray(iArr);
            parcel.readBooleanArray(zArr);
            for (int i2 = 0; i2 < i; i2++) {
                c5482xd.put(iArr[i2], zArr[i2]);
            }
            return c5482xd;
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C5482xd[] newArray(int i) {
            return new C5482xd[i];
        }
    }

    public C5482xd() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        int[] iArr = new int[size()];
        boolean[] zArr = new boolean[size()];
        for (int i2 = 0; i2 < size(); i2++) {
            iArr[i2] = keyAt(i2);
            zArr[i2] = valueAt(i2);
        }
        parcel.writeInt(size());
        parcel.writeIntArray(iArr);
        parcel.writeBooleanArray(zArr);
    }

    public C5482xd(int i) {
        super(i);
    }

    public C5482xd(@InterfaceC1485da SparseBooleanArray sparseBooleanArray) {
        super(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            put(sparseBooleanArray.keyAt(i), sparseBooleanArray.valueAt(i));
        }
    }
}
