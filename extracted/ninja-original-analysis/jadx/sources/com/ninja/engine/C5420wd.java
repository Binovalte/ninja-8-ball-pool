package com.ninja.engine;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: renamed from: com.ninja.engine.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5420wd extends SparseArray<Parcelable> implements Parcelable {
    public static final Parcelable.Creator<C5420wd> CREATOR = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.wd$OooO00o */
    public class OooO00o implements Parcelable.ClassLoaderCreator<C5420wd> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC0711Ka
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C5420wd createFromParcel(@InterfaceC1485da Parcel parcel) {
            return new C5420wd(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C5420wd createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            return new C5420wd(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public C5420wd[] newArray(int i) {
            return new C5420wd[i];
        }
    }

    public C5420wd() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        int size = size();
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = keyAt(i2);
            parcelableArr[i2] = valueAt(i2);
        }
        parcel.writeInt(size);
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i);
    }

    public C5420wd(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader) {
        int i = parcel.readInt();
        int[] iArr = new int[i];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        for (int i2 = 0; i2 < i; i2++) {
            put(iArr[i2], parcelableArray[i2]);
        }
    }
}
