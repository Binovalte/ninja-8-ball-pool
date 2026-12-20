package com.ninja.engine;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.ninja.engine.ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C5294ud {

    /* JADX INFO: renamed from: com.ninja.engine.ud$OooO00o */
    public static class OooO00o<T> implements Parcelable.ClassLoaderCreator<T> {
        public final InterfaceC5362vd<T> OooO00o;

        public OooO00o(InterfaceC5362vd<T> interfaceC5362vd) {
            this.OooO00o = interfaceC5362vd;
        }

        @Override // android.os.Parcelable.Creator
        public T createFromParcel(Parcel parcel) {
            return this.OooO00o.createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public T[] newArray(int i) {
            return this.OooO00o.newArray(i);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public T createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return this.OooO00o.createFromParcel(parcel, classLoader);
        }
    }

    @Deprecated
    public static <T> Parcelable.Creator<T> OooO00o(InterfaceC5362vd<T> interfaceC5362vd) {
        return new OooO00o(interfaceC5362vd);
    }
}
