package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.ninja.engine.OooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public abstract class AbstractC0874OooOOo implements Parcelable {
    public final Parcelable OooOOoo;
    public static final AbstractC0874OooOOo OooOo00 = new OooO00o();
    public static final Parcelable.Creator<AbstractC0874OooOOo> CREATOR = new OooO0O0();

    /* JADX INFO: renamed from: com.ninja.engine.OooOOo$OooO00o */
    public class OooO00o extends AbstractC0874OooOOo {
        public OooO00o() {
            super((OooO00o) null);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOOo$OooO0O0 */
    public class OooO0O0 implements Parcelable.ClassLoaderCreator<AbstractC0874OooOOo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public AbstractC0874OooOOo createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public AbstractC0874OooOOo createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC0874OooOOo.OooOo00;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public AbstractC0874OooOOo[] newArray(int i) {
            return new AbstractC0874OooOOo[i];
        }
    }

    public AbstractC0874OooOOo() {
        this.OooOOoo = null;
    }

    @InterfaceC0711Ka
    public final Parcelable OooO00o() {
        return this.OooOOoo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.OooOOoo, i);
    }

    public AbstractC0874OooOOo(@InterfaceC1485da Parcel parcel) {
        this(parcel, null);
    }

    public AbstractC0874OooOOo(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.OooOOoo = parcelable == null ? OooOo00 : parcelable;
    }

    public AbstractC0874OooOOo(@InterfaceC1485da Parcelable parcelable) {
        if (parcelable == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        this.OooOOoo = parcelable == OooOo00 ? null : parcelable;
    }

    public /* synthetic */ AbstractC0874OooOOo(OooO00o oooO00o) {
        this();
    }
}
