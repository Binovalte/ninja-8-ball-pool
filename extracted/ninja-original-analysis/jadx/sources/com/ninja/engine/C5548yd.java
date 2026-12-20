package com.ninja.engine;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;

/* JADX INFO: renamed from: com.ninja.engine.yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5548yd extends SparseIntArray implements Parcelable {
    public static final Parcelable.Creator<C5548yd> CREATOR = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.yd$OooO00o */
    public class OooO00o implements Parcelable.Creator<C5548yd> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C5548yd createFromParcel(@InterfaceC1485da Parcel parcel) {
            int i = parcel.readInt();
            C5548yd c5548yd = new C5548yd(i);
            int[] iArr = new int[i];
            int[] iArr2 = new int[i];
            parcel.readIntArray(iArr);
            parcel.readIntArray(iArr2);
            for (int i2 = 0; i2 < i; i2++) {
                c5548yd.put(iArr[i2], iArr2[i2]);
            }
            return c5548yd;
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C5548yd[] newArray(int i) {
            return new C5548yd[i];
        }
    }

    public C5548yd() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        int[] iArr = new int[size()];
        int[] iArr2 = new int[size()];
        for (int i2 = 0; i2 < size(); i2++) {
            iArr[i2] = keyAt(i2);
            iArr2[i2] = valueAt(i2);
        }
        parcel.writeInt(size());
        parcel.writeIntArray(iArr);
        parcel.writeIntArray(iArr2);
    }

    public C5548yd(int i) {
        super(i);
    }

    public C5548yd(@InterfaceC1485da SparseIntArray sparseIntArray) {
        for (int i = 0; i < sparseIntArray.size(); i++) {
            put(sparseIntArray.keyAt(i), sparseIntArray.valueAt(i));
        }
    }
}
